// IMPERIO: interface de login, nascimento, ferido e inventario. Teste primeiro.
#define D_LOGIN_IC       9500
#define D_CADASTRO_IC    9501
#define D_NASCER_IC      9502
#define D_FERIDO_IC      9503
#define D_INV_IC         9504
#define D_NASCER_NATIVE_IC 9505
#define D_FERIDO_NATIVE_IC 9506
#define N_SCOLHENDO 1
#define N_JOGANDO 2
#define N_APARECENDO 3
new EstadoNascimentoIC[MAX_PLAYERS], FeridoFimIC[MAX_PLAYERS], bool:FeridoAtivoIC[MAX_PLAYERS];
new bool:AutenticacaoPedidaIC[MAX_PLAYERS], bool:UltimaValidaIC[MAX_PLAYERS];
new UltimoInteriorIC[MAX_PLAYERS], UltimoMundoIC[MAX_PLAYERS];
new SpawnSeqIC[MAX_PLAYERS], bool:TelaNascerProntaIC[MAX_PLAYERS], bool:DestinoUltimaIC[MAX_PLAYERS];
new Float:VidaGuardadaIC[MAX_PLAYERS], Float:ColeteGuardadoIC[MAX_PLAYERS];
new Float:FeridoXIC[MAX_PLAYERS],Float:FeridoYIC[MAX_PLAYERS],Float:FeridoZIC[MAX_PLAYERS],Float:FeridoRIC[MAX_PLAYERS];
new FeridoInteriorIC[MAX_PLAYERS],FeridoMundoIC[MAX_PLAYERS];

stock AuthPedirIC(playerid, bool:primeira)
{
    format(arquivo,sizeof(arquivo),PASTA_CONTAS,PlayerName(playerid));
    EstaRegistrado[playerid] = bool:DOF2_FileExists(arquivo);
    if(EstaRegistrado[playerid])
        ShowPlayerDialog(playerid,D_LOGIN_IC,DIALOG_STYLE_PASSWORD,primeira ? "Login" : "Senha da conta",primeira ? "Autenticando sua conta. Se necessario, informe sua senha." : "Senha incorreta. Digite a senha da sua conta para tentar novamente.","Entrar","Sair");
    else
        ShowPlayerDialog(playerid,D_CADASTRO_IC,DIALOG_STYLE_PASSWORD,primeira ? "Cadastro" : "Criar conta", "Crie sua senha (5 a 19 caracteres). Guarde-a para trocar de aparelho.","Criar","Sair");
    return 1;
}
stock AuthRespostaIC(playerid,dialogid,response,inputtext[])
{
    if(VerificarLogin[playerid]) return 1;
    if(!response) { Kick(playerid); return 1; }
    new len = strlen(inputtext);
    if(len < 5 || len > 19) { SendClientMessage(playerid,0xFF5555FF,"A senha deve ter de 5 a 19 caracteres.");return AuthPedirIC(playerid,false); }
    format(arquivo,sizeof(arquivo),PASTA_CONTAS,PlayerName(playerid));
    if(dialogid == D_LOGIN_IC)
    {
        if(!DOF2_FileExists(arquivo)) return AuthPedirIC(playerid,false);
        if(strcmp(inputtext,DOF2_GetString(arquivo,"Senha"),false) != 0)
        {
            TentativasSenha[playerid]++;
            if(TentativasSenha[playerid]>=3) { SendClientMessage(playerid,0xFF5555FF,"Senha incorreta: limite de tentativas. Volte ao APK para corrigir.");Kick(playerid);return 1; }
            return AuthPedirIC(playerid,false);
        }
        VSenha[playerid] = "-1";
        return CarregarDadosPlayer(playerid);
    }
    if(dialogid == D_CADASTRO_IC)
    {
        if(DOF2_FileExists(arquivo)) return AuthPedirIC(playerid,false);
        if(inputtext[0]==' ' || !strcmp(inputtext,"(null)",true)) { SendClientMessage(playerid,0xFF5555FF,"A senha nao pode iniciar com espaco nem ser (null).");return AuthPedirIC(playerid,false); }
        for(new i=0;i<len;i++) if(inputtext[i]<32 || inputtext[i]==127) { SendClientMessage(playerid,0xFF5555FF,"Senha com caractere invalido.");return AuthPedirIC(playerid,false); }
        format(VSenha[playerid],sizeof(VSenha[]),"%s",inputtext);
        return ShowPlayerDialog(playerid,D_GENERO,DIALOG_STYLE_LIST,"Genero","1. Masculino\n2. Feminino","Proximo","");
    }
    return 1;
}
stock FechaBCUIIC(playerid) { return ShowPlayerDialog(playerid,9510,DIALOG_STYLE_MSGBOX,"BCUI","fechar|{}","",""); }
stock bool:PosSalvaValidaIC(playerid)
{
    new Float:x=info[playerid][PosX], Float:y=info[playerid][PosY], Float:z=info[playerid][PosZ];
    return (-3000.0 < x < 3000.0 && -3000.0 < y < 3000.0 && -100.0 < z < 3000.0 && (x != 0.0 || y != 0.0 || z != 0.0) && 0 <= UltimoInteriorIC[playerid] <= 255 && 0 <= UltimoMundoIC[playerid] <= 1000000);
}
stock MostrarNascerIC(playerid)
{
    if(!VerificarLogin[playerid] || FeridoAtivoIC[playerid] || EstadoNascimentoIC[playerid]!=N_SCOLHENDO) return 0;
    new corpo[680];
    format(corpo,sizeof(corpo),"nascer|{\"eco\":%d,\"padrao\":\"estacao\",\"cartoes\":[{\"id\":\"ultima\",\"livre\":%d,\"motivo\":\"Posicao indisponivel\"},{\"id\":\"estacao\",\"livre\":1},{\"id\":\"casa\",\"livre\":0,\"motivo\":\"Indisponivel\"},{\"id\":\"familia\",\"livre\":0,\"motivo\":\"Indisponivel\"},{\"id\":\"org\",\"livre\":0,\"motivo\":\"Indisponivel\"}]}",TelaNascerProntaIC[playerid] ? 0 : 1,UltimaValidaIC[playerid] ? 1 : 0);
    ShowPlayerDialog(playerid,D_NASCER_IC,DIALOG_STYLE_MSGBOX,"BCUI",corpo,"","");
    return 1;
}
stock NascerFinalizarIC(playerid,bool:ultima)
{
    if(!VerificarLogin[playerid] || FeridoAtivoIC[playerid] || EstadoNascimentoIC[playerid]!=N_SCOLHENDO) return 0;
    if(ultima && (!UltimaValidaIC[playerid] || !PosSalvaValidaIC(playerid))) return MostrarNascerIC(playerid);
    DestinoUltimaIC[playerid]=ultima;EstadoNascimentoIC[playerid]=N_APARECENDO;SpawnSeqIC[playerid]++;
    if(ultima)
    {
        SetPlayerInterior(playerid,UltimoInteriorIC[playerid]);SetPlayerVirtualWorld(playerid,UltimoMundoIC[playerid]);
        SetSpawnInfo(playerid,NO_TEAM,SkinAtual(playerid),info[playerid][PosX],info[playerid][PosY],info[playerid][PosZ],info[playerid][PosR],0,0,0,0,0,0);
    }
    else
    {
        SetPlayerInterior(playerid,0);SetPlayerVirtualWorld(playerid,0);
        SetSpawnInfo(playerid,NO_TEAM,SkinAtual(playerid),SPAWN_PRINCIPAL_X,SPAWN_PRINCIPAL_Y,SPAWN_PRINCIPAL_Z,SPAWN_PRINCIPAL_R,0,0,0,0,0,0);
    }
    FechaBCUIIC(playerid);
    TogglePlayerSpectating(playerid,0); // SA-MP chama OnPlayerSpawn ao sair do modo espectador
    return 1;
}
stock NascerNativeIC(playerid)
{
    if(!VerificarLogin[playerid] || FeridoAtivoIC[playerid] || EstadoNascimentoIC[playerid]!=N_SCOLHENDO) return 0;
    return ShowPlayerDialog(playerid,D_NASCER_NATIVE_IC,DIALOG_STYLE_LIST,"Escolha onde nascer",UltimaValidaIC[playerid] ? "Estacao\nUltima posicao" : "Estacao","Nascer","");
}
forward InterfaceAposSpawnIC(playerid,seq);
public InterfaceAposSpawnIC(playerid,seq)
{
    if(!IsPlayerConnected(playerid) || !VerificarLogin[playerid] || SpawnSeqIC[playerid]!=seq) return 1;
    if(FeridoAtivoIC[playerid]) return MostrarFeridoIC(playerid);
    if(EstadoNascimentoIC[playerid]==N_SCOLHENDO) return MostrarNascerIC(playerid);
    return 1;
}
forward FeridoFallbackIC(playerid,seq);
public FeridoFallbackIC(playerid,seq)
{
    if(IsPlayerConnected(playerid) && SpawnSeqIC[playerid]==seq && FeridoAtivoIC[playerid]) return FeridoNativeIC(playerid);
    return 1;
}
forward NascerFallbackIC(playerid,seq);
public NascerFallbackIC(playerid,seq)
{
    if(IsPlayerConnected(playerid) && SpawnSeqIC[playerid]==seq && EstadoNascimentoIC[playerid]==N_SCOLHENDO && !FeridoAtivoIC[playerid] && !TelaNascerProntaIC[playerid]) return NascerNativeIC(playerid);
    return 1;
}
stock FeridoSalvarIC(playerid)
{
    format(arquivo,sizeof(arquivo),PASTA_CONTAS,PlayerName(playerid));
    if(DOF2_FileExists(arquivo)) {
        DOF2_SetInt(arquivo,"FeridoPendenteIC",FeridoAtivoIC[playerid]?1:0);DOF2_SetInt(arquivo,"FeridoFimIC",FeridoFimIC[playerid]);
        if(FeridoAtivoIC[playerid]) {
            DOF2_SetFloat(arquivo,"FeridoXIC",FeridoXIC[playerid]);DOF2_SetFloat(arquivo,"FeridoYIC",FeridoYIC[playerid]);
            DOF2_SetFloat(arquivo,"FeridoZIC",FeridoZIC[playerid]);DOF2_SetFloat(arquivo,"FeridoRIC",FeridoRIC[playerid]);
            DOF2_SetInt(arquivo,"FeridoInteriorIC",FeridoInteriorIC[playerid]);DOF2_SetInt(arquivo,"FeridoMundoIC",FeridoMundoIC[playerid]);
        }
        DOF2_SaveFile();
    }
    return 1;
}
stock FeridoSpawnInfoIC(playerid)
{
    SetSpawnInfo(playerid,NO_TEAM,SkinAtual(playerid),FeridoXIC[playerid],FeridoYIC[playerid],FeridoZIC[playerid],FeridoRIC[playerid],0,0,0,0,0,0);
    return 1;
}
stock FeridoCapturarIC(playerid)
{
    GetPlayerPos(playerid,FeridoXIC[playerid],FeridoYIC[playerid],FeridoZIC[playerid]);
    GetPlayerFacingAngle(playerid,FeridoRIC[playerid]);
    FeridoInteriorIC[playerid]=GetPlayerInterior(playerid);FeridoMundoIC[playerid]=GetPlayerVirtualWorld(playerid);
    if(FeridoXIC[playerid] < -3000.0 || FeridoXIC[playerid] > 3000.0 || FeridoYIC[playerid] < -3000.0 || FeridoYIC[playerid] > 3000.0 || FeridoZIC[playerid] < -100.0 || FeridoZIC[playerid] > 3000.0)
    { FeridoXIC[playerid]=SPAWN_PRINCIPAL_X;FeridoYIC[playerid]=SPAWN_PRINCIPAL_Y;FeridoZIC[playerid]=SPAWN_PRINCIPAL_Z;FeridoRIC[playerid]=SPAWN_PRINCIPAL_R;FeridoInteriorIC[playerid]=0;FeridoMundoIC[playerid]=0; }
    return 1;
}
stock FeridoAplicarPoseIC(playerid)
{
    if(!IsPlayerConnected(playerid) || !VerificarLogin[playerid] || !FeridoAtivoIC[playerid]) return 0;
    if(IsPlayerInAnyVehicle(playerid)) RemovePlayerFromVehicle(playerid);
    SetPlayerInterior(playerid,FeridoInteriorIC[playerid]);SetPlayerVirtualWorld(playerid,FeridoMundoIC[playerid]);
    SetPlayerPos(playerid,FeridoXIC[playerid],FeridoYIC[playerid],FeridoZIC[playerid]);SetPlayerFacingAngle(playerid,FeridoRIC[playerid]);
    SetPlayerHealth(playerid,100.0);TogglePlayerControllable(playerid,0);
    ApplyAnimation(playerid,"CRACK","crckidle2",4.1,1,0,0,0,0,1);
    SetCameraBehindPlayer(playerid);return 1;
}
forward FeridoPrepararIC(playerid,seq);
public FeridoPrepararIC(playerid,seq)
{
    if(!IsPlayerConnected(playerid) || !VerificarLogin[playerid] || !FeridoAtivoIC[playerid] || SpawnSeqIC[playerid]!=seq) return 1;
    FeridoAplicarPoseIC(playerid);MostrarFeridoIC(playerid);return 1;
}
stock FeridoIniciarIC(playerid)
{
    if(!VerificarLogin[playerid] || FeridoAtivoIC[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO) return 0;
    ObraFinalizarIC(playerid,false);
    FeridoCapturarIC(playerid);FeridoAtivoIC[playerid]=true;FeridoFimIC[playerid]=gettime()+60;SpawnSeqIC[playerid]++;
    FeridoSpawnInfoIC(playerid);FeridoSalvarIC(playerid);SetPlayerHealth(playerid,100.0);TogglePlayerControllable(playerid,0);
    SetTimerEx("FeridoPrepararIC",450,false,"ii",playerid,SpawnSeqIC[playerid]);
    SetTimerEx("FeridoFallbackIC",75000,false,"ii",playerid,SpawnSeqIC[playerid]);
    return 1;
}
stock MostrarFeridoIC(playerid)
{
    if(!VerificarLogin[playerid] || !FeridoAtivoIC[playerid]) return 0;
    new segundos=FeridoFimIC[playerid]-gettime(), corpo[100];if(segundos<0)segundos=0;if(segundos>60)segundos=60;
    format(corpo,sizeof(corpo),"ferido|{\"seg\":%d,\"medicos\":0,\"den\":0,\"adm\":0}",segundos);
    ShowPlayerDialog(playerid,D_FERIDO_IC,DIALOG_STYLE_MSGBOX,"BCUI",corpo,"","");return 1;
}
stock FeridoNativeIC(playerid)
{
    if(!VerificarLogin[playerid] || !FeridoAtivoIC[playerid]) return 0;
    new segundos=FeridoFimIC[playerid]-gettime(), txt[150];if(segundos<0)segundos=0;
    format(txt,sizeof(txt),"Aguarde %d segundos. Quando estiver pronto toque Renascer para voltar a estacao.",segundos);
    ShowPlayerDialog(playerid,D_FERIDO_NATIVE_IC,DIALOG_STYLE_MSGBOX,"Ferido",txt,"Renascer","Atualizar");return 1;
}
stock FeridoRenascerIC(playerid)
{
    if(!VerificarLogin[playerid] || !FeridoAtivoIC[playerid]) return 0;
    if(gettime() < FeridoFimIC[playerid]) return MostrarFeridoIC(playerid);
    FeridoAtivoIC[playerid]=false;FeridoFimIC[playerid]=0;FeridoSalvarIC(playerid);
    EstadoNascimentoIC[playerid]=N_JOGANDO;SpawnSeqIC[playerid]++;
    SetPlayerInterior(playerid,0);SetPlayerVirtualWorld(playerid,0);SetPlayerPos(playerid,SPAWN_PRINCIPAL_X,SPAWN_PRINCIPAL_Y,SPAWN_PRINCIPAL_Z);
    SetPlayerFacingAngle(playerid,SPAWN_PRINCIPAL_R);ClearAnimations(playerid,1);SetPlayerHealth(playerid,100.0);SetPlayerArmour(playerid,0.0);SetCameraBehindPlayer(playerid);TogglePlayerControllable(playerid,1);
    cmd_ichud(playerid, "");FechaBCUIIC(playerid);return 1;
}
stock MostrarInventarioIC(playerid)
{
    if(!VerificarLogin[playerid] || FeridoAtivoIC[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO) return 0;
    new itens[800], equip[200], tmp[60], arma,municao;
    for(new slot=0;slot<13;slot++) { GetPlayerWeaponData(playerid,slot,arma,municao);if(arma>0 && municao>0) { format(tmp,sizeof(tmp),"%s[\"arma_%d\",%d]",itens[0]?",":"",arma,municao);strcat(itens,tmp,sizeof(itens)); } }
    for(new v=1;v<=ACESSORIO_VAGAS;v++) { if(AceModeloIC[playerid][v]>0) {
        format(tmp,sizeof(tmp),"%s[%d,%d]",equip[0]?",":"",v,AceModeloIC[playerid][v]);strcat(equip,tmp,sizeof(equip));
        format(tmp,sizeof(tmp),"%s[\"acessorio_%d\",1,1]",itens[0]?",":"",AceModeloIC[playerid][v]);strcat(itens,tmp,sizeof(itens));
    } }
    new Float:hp,Float:ar,corpo[1500];GetPlayerHealth(playerid,hp);GetPlayerArmour(playerid,ar);
    format(corpo,sizeof(corpo),"inventario|{\"id\":%d,\"nome\":\"%s\",\"nivel\":%d,\"exp\":%d,\"expmax\":%d,\"hp\":%d,\"ar\":%d,\"fo\":%d,\"itens\":[%s],\"equip\":[%s]}",playerid,PlayerName(playerid),GetPlayerScore(playerid),XPImperioIC[playerid],GetPlayerScore(playerid)*XP_POR_NIVEL_IC,floatround(hp),floatround(ar),Fome[playerid],itens,equip);
    ShowPlayerDialog(playerid,D_INV_IC,DIALOG_STYLE_MSGBOX,"BCUI",corpo,"","");return 1;
}
stock RespostaInterfaceIC(playerid,id,response,listitem,const inputtext[])
{
    if(!VerificarLogin[playerid]) return 1;
    if(id==D_NASCER_NATIVE_IC) { if(!response) return NascerNativeIC(playerid);return NascerFinalizarIC(playerid,bool:(listitem==1)); }
    if(id==D_NASCER_IC)
    {
        if(!strcmp(inputtext,"nascer|pronta")) { TelaNascerProntaIC[playerid]=true; return MostrarNascerIC(playerid); }
        if(!strcmp(inputtext,"nascer|confirmar:estacao")) return NascerFinalizarIC(playerid,false);
        if(!strcmp(inputtext,"nascer|confirmar:ultima")) return NascerFinalizarIC(playerid,true);
        if(!response || !strcmp(inputtext,"fechar|")) return NascerNativeIC(playerid);
        return MostrarNascerIC(playerid);
    }
    if(id==D_FERIDO_NATIVE_IC) { if(response && gettime()>=FeridoFimIC[playerid]) return FeridoRenascerIC(playerid);return FeridoNativeIC(playerid); }
    if(id==D_FERIDO_IC)
    {
        if(!strcmp(inputtext,"hospital|")) return FeridoRenascerIC(playerid);
        if(!response || !strcmp(inputtext,"fechar|")) return FeridoNativeIC(playerid);
        return MostrarFeridoIC(playerid);
    }
    if(id==D_INV_IC)
    {
        if(FeridoAtivoIC[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO) return 1;
        if(!response || !strcmp(inputtext,"fechar|")) return 1;
        if(!strcmp(inputtext,"inventario|inv_item|arma_",false,25))
        {
            new idarma=strval(inputtext[25]),a,m;
            for(new s=0;s<13;s++) { GetPlayerWeaponData(playerid,s,a,m);if(a==idarma && a>0 && m>0) { SetPlayerArmedWeapon(playerid,a);break; } }
        }
        else if(!strcmp(inputtext,"inventario|inv_item|acessorio_",false,30))
        {
            new modelo=strval(inputtext[30]);
            for(new v=1;v<=ACESSORIO_VAGAS;v++) if(AceModeloIC[playerid][v]==modelo && modelo>0) { RemoverVagaIC(playerid,v);SalvarAcessoriosIC(playerid);break; }
        }
        else if(!strcmp(inputtext,"inventario|tirar|",false,17))
        {
            new vaga=strval(inputtext[17]);
            if(vaga>=1 && vaga<=ACESSORIO_VAGAS && AceModeloIC[playerid][vaga]>0) { RemoverVagaIC(playerid,vaga);SalvarAcessoriosIC(playerid); }
        }
        else SendClientMessage(playerid,0xFFAA00FF,"Essa funcao da mochila ainda nao esta disponivel.");
        return MostrarInventarioIC(playerid);
    }
    return 1;
}
CMD:inventario(playerid,params[]) {
    #pragma unused params
    return MostrarInventarioIC(playerid);
}
