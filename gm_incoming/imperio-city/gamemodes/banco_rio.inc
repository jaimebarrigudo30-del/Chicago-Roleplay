// Banco experimental: somente nos dois pontos enviados, sem modificar portas.
// Dados no mesmo DB usado pelos saldos de negocios. Transferencia somente online.
#define BANCO_MENU_IC (9520)
#define BANCO_DEPOSITO_IC (9521)
#define BANCO_SAQUE_IC (9522)
#define BANCO_DESTINO_IC (9523)
#define BANCO_TRANSFERENCIA_IC (9524)
#define BANCO_LIMITE_IC (2000000000)
new BancoDialogoIC[MAX_PLAYERS], BancoAlvoIC[MAX_PLAYERS], BancoAlvoNomeIC[MAX_PLAYERS][25];

stock BancoLimparIC(playerid) {
    BancoDialogoIC[playerid]=0; BancoAlvoIC[playerid]=INVALID_PLAYER_ID; BancoAlvoNomeIC[playerid][0]=EOS; return 1;
}
stock BancoIniciarIC() {
    CreateDynamic3DTextLabel("{FFFFFF}BANCO\nUse /interagir",0xFFFFFFFF,19.6441,2011.5805,1012.4,10.0,INVALID_PLAYER_ID,INVALID_VEHICLE_ID,0,20050,7);
    CreateDynamic3DTextLabel("{FFFFFF}BANCO\nUse /interagir",0xFFFFFFFF,6.6821,2011.5805,1012.4,10.0,INVALID_PLAYER_ID,INVALID_VEHICLE_ID,0,20050,7);
    return 1;
}
stock bool:BancoProximoIC(playerid) {
    if(!IsPlayerConnected(playerid) || !VerificarLogin[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO || FeridoAtivoIC[playerid] || IsPlayerInAnyVehicle(playerid)) return false;
    if(GetPlayerInterior(playerid)!=7 || GetPlayerVirtualWorld(playerid)!=20050) return false;
    return IsPlayerInRangeOfPoint(playerid,2.5,19.6441,2011.5805,1012.0000) || IsPlayerInRangeOfPoint(playerid,2.5,6.6821,2011.5805,1012.0000);
}
stock BancoLerIC(const nome[], &saldo) {
    new n[64], sql[180];saldo=0;
    if(!NegocioDBOkIC || !NegocioNomeSQLIC(nome,n,sizeof n)) return 0;
    format(sql,sizeof sql,"SELECT saldo FROM contas_bancarias WHERE nome=%s",n);
    new DBResult:r=db_query(NegocioDBIC,sql); if(!r) return 0;
    if(db_num_rows(r)>0) saldo=db_get_field_int(r,0); db_free_result(r);
    return saldo>=0 && saldo<=BANCO_LIMITE_IC;
}
stock BancoEscreverIC(const nome[], saldo) {
    new n[64],sql[200];
    if(saldo<0 || saldo>BANCO_LIMITE_IC || !NegocioNomeSQLIC(nome,n,sizeof n)) return 0;
    format(sql,sizeof sql,"INSERT OR REPLACE INTO contas_bancarias(nome,saldo) VALUES(%s,%d)",n,saldo);
    return NegocioSQLIC(sql);
}
stock BancoEscreverCarteiraIC(const nome[], saldo) {
    new n[64],sql[200];
    if(saldo<0 || saldo>BANCO_LIMITE_IC || !NegocioNomeSQLIC(nome,n,sizeof n)) return 0;
    format(sql,sizeof sql,"INSERT OR REPLACE INTO saldos(nome,saldo) VALUES(%s,%d)",n,saldo);
    return NegocioSQLIC(sql);
}
// Result: 1 committed, 0 technical failure, -1 insufficient, -2 limit/invalid.
// Op 1 deposit, 2 withdraw, 3 transfer. Never call with untrusted wallet/name.
stock BancoTransacaoIC(op,const nome[],const destino[],carteira,valor,&novaCarteira,&novoSaldo,&saldoDestino) {
    if(!NegocioDBOkIC || !nome[0] || valor<1 || valor>BANCO_LIMITE_IC || carteira<0 || carteira>BANCO_LIMITE_IC || op<1 || op>3) return -2;
    if(op==3 && (!destino[0] || !strcmp(nome,destino,true))) return -2;
    if(!NegocioSQLIC("BEGIN IMMEDIATE TRANSACTION")) return 0;
    new saldo,alvo=0,ret=0;
    if(!BancoLerIC(nome,saldo) || (op==3 && !BancoLerIC(destino,alvo))) {NegocioSQLIC("ROLLBACK");return 0;}
    novaCarteira=carteira;novoSaldo=saldo;saldoDestino=alvo;
    if(op==1) {
        if(carteira<valor) ret=-1;
        else if(saldo>BANCO_LIMITE_IC-valor) ret=-2;
        else { novaCarteira-=valor;novoSaldo+=valor; }
    } else if(op==2) {
        if(saldo<valor) ret=-1;
        else if(carteira>BANCO_LIMITE_IC-valor) ret=-2;
        else { novaCarteira+=valor;novoSaldo-=valor; }
    } else {
        if(saldo<valor) ret=-1;
        else if(alvo>BANCO_LIMITE_IC-valor) ret=-2;
        else {novoSaldo-=valor;saldoDestino+=valor;}
    }
    if(ret<0) {NegocioSQLIC("ROLLBACK");return ret;}
    if(!BancoEscreverIC(nome,novoSaldo) || (op!=3 && !BancoEscreverCarteiraIC(nome,novaCarteira)) || (op==3 && !BancoEscreverIC(destino,saldoDestino))) {NegocioSQLIC("ROLLBACK");return 0;}
    if(!NegocioSQLIC("COMMIT")) {NegocioSQLIC("ROLLBACK");return 0;}
    return 1;
}
stock BancoNumeroIC(const s[], &out) {
    new n=strlen(s);if(n<1 || n>10) return 0;out=0;
    for(new i=0;i<n;i++) {
        if(s[i]<'0' || s[i]>'9') return 0;
        new d=s[i]-'0';if(out>(BANCO_LIMITE_IC-d)/10) return 0;out=out*10+d;
    }
    return 1;
}
stock BancoAbrirIC(playerid) {
    if(!BancoProximoIC(playerid)) return SCM(playerid,-1,"| BANCO | Fique a pe perto de um caixa do banco.");
    new saldo,nome[25],titulo[128];GetPlayerName(playerid,nome,sizeof nome);
    if(!BancoLerIC(nome,saldo)) return SCM(playerid,-1,"| BANCO | Falha ao consultar. Nenhum valor foi alterado.");
    format(titulo,sizeof titulo,"Banco - saldo R$ %d",saldo);
    BancoDialogoIC[playerid]=BANCO_MENU_IC;
    return ShowPlayerDialog(playerid,BANCO_MENU_IC,DIALOG_STYLE_LIST,titulo,"Consultar saldo\nDepositar\nSacar\nTransferir para jogador online","Escolher","Fechar");
}
CMD:interagir(playerid,params[]) {
    #pragma unused params
    BancoLimparIC(playerid);
    if(BancoProximoIC(playerid)) return BancoAbrirIC(playerid);
    return SCM(playerid,-1,"| INTERAGIR | Nenhuma interacao disponivel neste ponto.");
}
stock BancoRespostaIC(playerid,dialogid,response,listitem,const inputtext[]) {
    if(BancoDialogoIC[playerid]!=dialogid) return 1;
    BancoDialogoIC[playerid]=0;
    if(!response) {BancoLimparIC(playerid);return 1;}
    if(!BancoProximoIC(playerid)) {BancoLimparIC(playerid);return SCM(playerid,-1,"| BANCO | Voce se afastou do caixa; operacao cancelada.");}
    if(dialogid==BANCO_MENU_IC) {
        if(listitem==0) return BancoAbrirIC(playerid);
        new prox=0;
        switch(listitem) {case 1:prox=BANCO_DEPOSITO_IC;case 2:prox=BANCO_SAQUE_IC;case 3:prox=BANCO_DESTINO_IC;default:return 1;}
        BancoDialogoIC[playerid]=prox;
        return ShowPlayerDialog(playerid,prox,DIALOG_STYLE_INPUT,"Banco",prox==BANCO_DESTINO_IC ? ("Digite o ID do jogador online:") : ("Digite a quantia em reais:"),"Continuar","Cancelar");
    }
    if(dialogid==BANCO_DESTINO_IC) {
        new alvo;
        if(!BancoNumeroIC(inputtext,alvo) || alvo<0 || alvo>=MAX_PLAYERS || alvo==playerid || !IsPlayerConnected(alvo) || !VerificarLogin[alvo]) {
            BancoLimparIC(playerid);return SCM(playerid,-1,"| BANCO | ID invalido ou jogador nao esta online e logado.");
        }
        BancoAlvoIC[playerid]=alvo;GetPlayerName(alvo,BancoAlvoNomeIC[playerid],25);
        BancoDialogoIC[playerid]=BANCO_TRANSFERENCIA_IC;
        return ShowPlayerDialog(playerid,BANCO_TRANSFERENCIA_IC,DIALOG_STYLE_INPUT,"Transferir","Digite a quantia em reais:","Confirmar","Cancelar");
    }
    new valor, nome[25],destino[25],op;
    if(!BancoNumeroIC(inputtext,valor) || valor<1) {BancoLimparIC(playerid);return SCM(playerid,-1,"| BANCO | Quantia invalida. Nada foi alterado.");}
    GetPlayerName(playerid,nome,sizeof nome);
    if(dialogid==BANCO_DEPOSITO_IC) op=1;
    else if(dialogid==BANCO_SAQUE_IC) op=2;
    else if(dialogid==BANCO_TRANSFERENCIA_IC) {
        op=3;new alvo=BancoAlvoIC[playerid];
        if(alvo<0 || alvo>=MAX_PLAYERS || !IsPlayerConnected(alvo) || !VerificarLogin[alvo]) {BancoLimparIC(playerid);return SCM(playerid,-1,"| BANCO | Destinatario saiu. Nada foi alterado.");}
        GetPlayerName(alvo,destino,sizeof destino);
        if(strcmp(destino,BancoAlvoNomeIC[playerid],false)) {BancoLimparIC(playerid);return SCM(playerid,-1,"| BANCO | Destinatario mudou. Nada foi alterado.");}
    } else { BancoLimparIC(playerid);return 1; }
    new carteira,saldo,outra,alvo=BancoAlvoIC[playerid],resultado=BancoTransacaoIC(op,nome,destino,GetPlayerMoney(playerid),valor,carteira,saldo,outra);
    BancoLimparIC(playerid);
    if(resultado==-1) return SCM(playerid,-1,"| BANCO | Saldo insuficiente. Nada foi alterado.");
    if(resultado==-2) return SCM(playerid,-1,"| BANCO | Valor invalido ou limite excedido. Nada foi alterado.");
    if(resultado!=1) return SCM(playerid,-1,"| BANCO | Falha ao gravar. Nada foi confirmado.");
    if(op!=3) {ResetPlayerMoney(playerid);GivePlayerMoney(playerid,carteira);}
    new texto[140];format(texto,sizeof texto,"| BANCO | Operacao concluida. Saldo bancario: R$ %d.",saldo);SCM(playerid,-1,texto);
    if(op==3 && IsPlayerConnected(alvo) && VerificarLogin[alvo]) {format(texto,sizeof texto,"| BANCO | %s transferiu R$ %d para sua conta.",nome,valor);SCM(alvo,-1,texto);}
    return 1;
}
