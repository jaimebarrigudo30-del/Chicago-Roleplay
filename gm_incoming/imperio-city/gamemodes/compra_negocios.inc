// Compra de negocios - SQLite guarda dono e saldo do comprador na MESMA transacao.
// Por seguranca, esta versao nao implementa venda, transferencia ou renda automatica.

stock NegocioSQLIC(const sql[])
{
    if(!NegocioDBOkIC) return 0;
    new DBResult:r=db_query(NegocioDBIC,sql);
    if(!r) return 0;
    db_free_result(r); return 1;
}
stock NegocioIniciarDBIC()
{
    // Nao recriar banco vazio se o marcador mostra que havia dados antes.
    if(fexist("imperio_negocios_ativo.flag") && !fexist("imperio_negocios.db"))
    { print("[NEGOCIO] Banco ausente; restaure o backup do banco e das contas.");return 0; }
    NegocioDBIC=db_open("imperio_negocios.db");
    if(!NegocioDBIC) return 0;
    NegocioDBOkIC=true;
    if(!NegocioSQLIC("PRAGMA synchronous=FULL") ||
       !NegocioSQLIC("CREATE TABLE IF NOT EXISTS propriedades (tipo INTEGER NOT NULL, indice INTEGER NOT NULL, dono TEXT NOT NULL, assinatura TEXT NOT NULL, PRIMARY KEY(tipo,indice))") ||
       !NegocioSQLIC("CREATE TABLE IF NOT EXISTS saldos (nome TEXT PRIMARY KEY NOT NULL, saldo INTEGER NOT NULL)") ||
       !NegocioSQLIC("CREATE TABLE IF NOT EXISTS contas_bancarias (nome TEXT PRIMARY KEY NOT NULL, saldo INTEGER NOT NULL CHECK(saldo>=0 AND saldo<=2000000000))"))
    { NegocioDBOkIC=false; return 0; }
    if(!fexist("imperio_negocios_ativo.flag"))
    {
        new File:marcador=fopen("imperio_negocios_ativo.flag",io_write);
        if(!marcador) {NegocioDBOkIC=false;return 0;}
        if(!fwrite(marcador,"Banco de negocios ativo. Nao remova.\r\n")) {fclose(marcador);NegocioDBOkIC=false;return 0;}
        if(!fclose(marcador)) {NegocioDBOkIC=false;return 0;}
    }
    return 1;
}
stock NegocioFecharDBIC()
{
    if(NegocioDBIC) db_close(NegocioDBIC);
    NegocioDBIC=DB:0; NegocioDBOkIC=false; return 1;
}
stock NegocioNomeSQLIC(const nome[], destino[], tamanho)
{
    new pos=0;
    if(tamanho<4 || !nome[0]) return 0;
    destino[pos++]='\'';
    for(new i=0; nome[i]; i++)
    {
        if(pos+3>=tamanho) return 0;
        if(nome[i]=='\'') destino[pos++]='\'';
        destino[pos++]=nome[i];
    }
    destino[pos++]='\''; destino[pos]=EOS; return 1;
}
// Vincula o registro ao modelo e coordenadas para impedir troca de dono por reutilizacao de indice.
stock NegocioAssinaturaIC(tipo, indice, destino[], tamanho)
{
    if(tipo==0 && indice>=0 && indice<sizeof FixaIC)
        return format(destino,tamanho,"%d|%.4f|%.4f|%.4f",FixaIC[indice][FTipo],FixaIC[indice][FX],FixaIC[indice][FY],FixaIC[indice][FZ]);
    if(tipo==1 && indice>=0 && indice<MAX_PORTAS_IC)
        return format(destino,tamanho,"%d|%.4f|%.4f|%.4f",PortaModelo[indice],PortaX[indice],PortaY[indice],PortaZ[indice]);
    return 0;
}
// -1 = erro; 0 = nao existe registro; 1 = encontrado.
stock NegocioLerDonoDBIC(tipo, indice, destino[], tamanho)
{
    if(!NegocioDBOkIC) return -1;
    new sql[128]; format(sql,sizeof sql,"SELECT dono,assinatura FROM propriedades WHERE tipo=%d AND indice=%d",tipo,indice);
    new DBResult:r=db_query(NegocioDBIC,sql);
    if(!r) return -1;
    if(!db_num_rows(r)) { db_free_result(r); return 0; }
    new esperada[96],guardada[96];
    NegocioAssinaturaIC(tipo,indice,esperada,sizeof esperada);
    db_get_field(r,0,destino,tamanho); db_get_field(r,1,guardada,sizeof guardada); db_free_result(r);
    if(strcmp(esperada,guardada)) {printf("[NEGOCIO] ERRO: coordenadas/modelo divergentes tipo=%d indice=%d",tipo,indice);return -1;}
    return 1;
}
stock NegocioLerSaldoDBIC(const nome[], &saldo)
{
    if(!NegocioDBOkIC) return -1;
    new n[64],sql[160]; if(!NegocioNomeSQLIC(nome,n,sizeof n)) return -1;
    format(sql,sizeof sql,"SELECT saldo FROM saldos WHERE nome=%s",n);
    new DBResult:r=db_query(NegocioDBIC,sql);
    if(!r) return -1;
    if(!db_num_rows(r)) {db_free_result(r);return 0;}
    saldo=db_get_field_int(r,0); db_free_result(r); return 1;
}
// Somente contas com saldo neste banco foram migradas; para as demais, INI continua valendo.
stock NegocioSalvarSaldoIC(playerid)
{
    new nome[25],n[64],sql[160]; GetPlayerName(playerid,nome,sizeof nome);
    if(!NegocioDBOkIC || !NegocioNomeSQLIC(nome,n,sizeof n)) return 0;
    format(sql,sizeof sql,"UPDATE saldos SET saldo=%d WHERE nome=%s",GetPlayerMoney(playerid),n);
    return NegocioSQLIC(sql);
}
// Insere propriedade e saldo descontado juntos. A chave primaria impede duas compras.
stock NegocioRegistrarCompraDBIC(tipo, indice, const nome[], saldoApos)
{
    new n[64],sql[320],assinatura[96],assSQL[200];
    if(!NegocioDBOkIC || saldoApos<0 || !NegocioNomeSQLIC(nome,n,sizeof n)) return 0;
    if(!NegocioAssinaturaIC(tipo,indice,assinatura,sizeof assinatura) || !NegocioNomeSQLIC(assinatura,assSQL,sizeof assSQL)) return 0;
    if(!NegocioSQLIC("BEGIN IMMEDIATE")) return 0;
    format(sql,sizeof sql,"INSERT INTO propriedades(tipo,indice,dono,assinatura) VALUES(%d,%d,%s,%s)",tipo,indice,n,assSQL);
    if(!NegocioSQLIC(sql)) {NegocioSQLIC("ROLLBACK");return 0;}
    format(sql,sizeof sql,"INSERT OR REPLACE INTO saldos(nome,saldo) VALUES(%s,%d)",n,saldoApos);
    if(!NegocioSQLIC(sql)) {NegocioSQLIC("ROLLBACK");return 0;}
    if(!NegocioSQLIC("COMMIT")) {NegocioSQLIC("ROLLBACK");return 0;}
    return 1;
}
stock bool:PortaEhNegocioIC(indice)
{
    if(indice<0 || indice>=MAX_PORTAS_IC || !PortaExiste[indice]) return false;
    return EhNomeNegocioIC(PortaNomeIC[indice]) || EhNomeNegocioIC(ModeloIC[PortaModelo[indice]][NomeModelo]);
}
stock bool:FixaEhNegocioIC(indice)
{
    if(indice<0 || indice>=sizeof FixaIC || !FixaAtivaIC[indice]) return false;
    return EhNomeNegocioIC(TipoFixoIC[FixaIC[indice][FTipo]][FixNome]);
}
// Se um ponto comprado sumir ou for trocado externamente, nao o atribuir a outro lugar.
stock NegocioValidarCatalogoIC()
{
    new DBResult:r=db_query(NegocioDBIC,"SELECT tipo,indice FROM propriedades");
    if(!r) return 0;
    new tipo,indice,dono[25];
    for(new i=0,n=db_num_rows(r);i<n;i++)
    {
        tipo=db_get_field_int(r,0); indice=db_get_field_int(r,1);
        if((tipo==0 && !FixaEhNegocioIC(indice)) || (tipo==1 && !PortaEhNegocioIC(indice)) || (tipo!=0 && tipo!=1) || NegocioLerDonoDBIC(tipo,indice,dono,sizeof dono)!=1)
        { printf("[NEGOCIO] Loja comprada ausente ou modificada: tipo=%d indice=%d",tipo,indice);db_free_result(r);return 0; }
        db_next_row(r);
    }
    db_free_result(r);return 1;
}
stock NegocioEncontrarPertoIC(playerid, &tipo, &indice)
{
    if(GetPlayerInterior(playerid)!=0 || GetPlayerVirtualWorld(playerid)!=0 || IsPlayerInAnyVehicle(playerid)) return 0;
    for(new i=0;i<MAX_PORTAS_IC;i++) if(PortaEhNegocioIC(i) && IsPlayerInRangeOfPoint(playerid,4.0,PortaX[i],PortaY[i],PortaZ[i])) {tipo=1;indice=i;return 1;}
    for(new i=0;i<sizeof FixaIC;i++) if(FixaEhNegocioIC(i) && IsPlayerInRangeOfPoint(playerid,4.0,FixaIC[i][FX],FixaIC[i][FY],FixaIC[i][FZ])) {tipo=0;indice=i;return 1;}
    return 0;
}
stock NegocioAtualizarTextoIC(tipo,indice)
{
    new texto[180];
    if(tipo==0)
    {
        if(!FixaEhNegocioIC(indice)) return 0;
        new t=FixaIC[indice][FTipo];
        FormatarLegendaNegocioIC(texto,sizeof texto,TipoFixoIC[t][FixNome],PRECO_NEGOCIO_IC,FixaDonoNegocioIC[indice]);
        Update3DTextLabelText(FixaTextoNegocioIC[indice],0xFFFFFFFF,texto);
    }
    else
    {
        if(!PortaEhNegocioIC(indice)) return 0;
        new nome[33];
        if(!strcmp(PortaNomeIC[indice],"Loja de comida",true) || !strcmp(PortaNomeIC[indice],"Loja de comidas",true)) format(nome,sizeof nome,"Lanchonete");
        else format(nome,sizeof nome,"%s",PortaNomeIC[indice]);
        FormatarLegendaNegocioIC(texto,sizeof texto,nome,PRECO_NEGOCIO_IC,PortaDonoIC[indice]);
        Update3DTextLabelText(PortaTextoEntrada[indice],0xFFFFFFFF,texto);
    }
    return 1;
}
CMD:comprarloja(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    new tipo,indice;
    if(!NegocioEncontrarPertoIC(playerid,tipo,indice)) return SCM(playerid,-1,"| LOJA | Fique a pe em frente a uma loja para comprar.");
    if((tipo==0 && TemProprietarioNegocioIC(FixaDonoNegocioIC[indice])) || (tipo==1 && TemProprietarioNegocioIC(PortaDonoIC[indice]))) return SCM(playerid,-1,"| LOJA | Esta loja ja tem proprietario.");
    if(GetPlayerMoney(playerid)<PRECO_NEGOCIO_IC) return SCM(playerid,-1,"| LOJA | Voce precisa de R$ 1 500 000 em dinheiro.");
    NegocioTipoPendenteIC[playerid]=tipo; NegocioIndicePendenteIC[playerid]=indice;
    return ShowPlayerDialog(playerid,D_COMPRAR_NEGOCIO_IC,DIALOG_STYLE_MSGBOX,"Comprar loja","Comprar esta loja por R$ 1 500 000?\nO valor sera descontado do dinheiro que voce carrega.","Comprar","Cancelar");
}
stock NegocioConfirmarCompraIC(playerid,response)
{
    new tipo=NegocioTipoPendenteIC[playerid], indice=NegocioIndicePendenteIC[playerid], pertoTipo,pertoIndice;
    NegocioIndicePendenteIC[playerid]=-1;
    if(!response || !VerificarLogin[playerid] || indice<0) return 1;
    if(!NegocioEncontrarPertoIC(playerid,pertoTipo,pertoIndice) || pertoTipo!=tipo || pertoIndice!=indice) return SCM(playerid,-1,"| LOJA | Voce se afastou da loja.");
    if((tipo==0 && TemProprietarioNegocioIC(FixaDonoNegocioIC[indice])) || (tipo==1 && TemProprietarioNegocioIC(PortaDonoIC[indice]))) return SCM(playerid,-1,"| LOJA | Esta loja ja tem proprietario.");
    new saldo=GetPlayerMoney(playerid), nome[25]; GetPlayerName(playerid,nome,sizeof nome);
    if(saldo<PRECO_NEGOCIO_IC) return SCM(playerid,-1,"| LOJA | Dinheiro insuficiente.");
    if(!nome[0] || !strcmp(nome,"Ninguem",true)) return SCM(playerid,-1,"| LOJA | Nome de conta nao pode ser usado como proprietario.");
    new conta[80]; format(conta,sizeof conta,PASTA_CONTAS,nome);
    if(!DOF2_FileExists(conta)) return SCM(playerid,-1,"| LOJA | Conta nao encontrada. Informe a administracao.");
    if(!NegocioRegistrarCompraDBIC(tipo,indice,nome,saldo-PRECO_NEGOCIO_IC)) return SCM(playerid,-1,"| LOJA | Compra nao concluida. Informe a administracao.");
    GivePlayerMoney(playerid,-PRECO_NEGOCIO_IC);
    if(tipo==0) format(FixaDonoNegocioIC[indice],sizeof(FixaDonoNegocioIC[]),"%s",nome);
    else format(PortaDonoIC[indice],sizeof(PortaDonoIC[]),"%s",nome);
    NegocioAtualizarTextoIC(tipo,indice);
    printf("[NEGOCIO] %s comprou tipo=%d indice=%d por %d.",nome,tipo,indice,PRECO_NEGOCIO_IC);
    return SCM(playerid,-1,"| LOJA | Compra concluida. Voce agora e o proprietario.");
}
