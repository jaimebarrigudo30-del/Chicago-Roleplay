// Emprego Obra Imperio City - GM de teste. Posicoes fornecidas pelo dono.
#define OBRA_SALARIO_COMUM_IC (17)
#define OBRA_RAIO_IC (2.2)
#define OBRA_ETAPA_FORA_IC (0)
#define OBRA_ETAPA_PEGAR_IC (1)
#define OBRA_ETAPA_ENTREGAR_IC (2)
new ObraEtapaIC[MAX_PLAYERS], ObraDestinoIC[MAX_PLAYERS], ObraVagaIC[MAX_PLAYERS];
new ObraSkinAnteriorIC[MAX_PLAYERS], ObraInicioCargaIC[MAX_PLAYERS], ObraQtdIC[MAX_PLAYERS];
new ObraGanhoIC[MAX_PLAYERS];
new ObraPickupIC;
new Text3D:ObraTextoIC;

stock ObraResetIC(playerid)
{
    ObraEtapaIC[playerid]=OBRA_ETAPA_FORA_IC; ObraDestinoIC[playerid]=-1;
    ObraVagaIC[playerid]=-1; ObraSkinAnteriorIC[playerid]=-1;
    ObraInicioCargaIC[playerid]=0; ObraQtdIC[playerid]=0; ObraGanhoIC[playerid]=0;
    return 1;
}
stock ObraIniciarMapaIC()
{
    ObraPickupIC=CreatePickup(1239,1,-366.2154,-2170.8779,32.8521,0);
    ObraTextoIC=Create3DTextLabel("{FFA500}EMPREGO: OBRA\n{FFFFFF}Toque em INTERAGIR\n/sairobra para encerrar",0xFFFFFFFF,-366.2154,-2170.8779,33.35,18.0,0,0);
    if(ObraPickupIC==-1 || ObraTextoIC==Text3D:INVALID_3DTEXT_ID) print("[OBRA] Aviso: falha ao criar pickup ou texto do emprego.");
    return 1;
}
stock ObraCheckpointColetaIC(playerid)
{
    ObraEtapaIC[playerid]=OBRA_ETAPA_PEGAR_IC;
    SetPlayerCheckpoint(playerid,-304.1655,-2264.3005,33.3061,OBRA_RAIO_IC);
    SendClientMessage(playerid,0xFFB740FF,"[OBRA] Va ao checkpoint para pegar o cimento.");
    return 1;
}
stock ObraRemoverCargaIC(playerid)
{
    new vaga=ObraVagaIC[playerid];
    ObraVagaIC[playerid]=-1;
    if(vaga>=0 && vaga<MAX_PLAYER_ATTACHED_OBJECTS && IsPlayerAttachedObjectSlotUsed(playerid,vaga)) RemovePlayerAttachedObject(playerid,vaga);
    return 1;
}
stock ObraFinalizarIC(playerid,bool:avisar)
{
    if(ObraEtapaIC[playerid]==OBRA_ETAPA_FORA_IC) return 0;
    new ganhos=ObraGanhoIC[playerid], qtd=ObraQtdIC[playerid], anterior=ObraSkinAnteriorIC[playerid];
    new uniforme=(info[playerid][Genero]==2) ? 191 : 147;
    DisablePlayerCheckpoint(playerid); ObraRemoverCargaIC(playerid);
    ClearAnimations(playerid,1);
    // Nao sobrepor troca de skin feita por outro sistema durante o turno.
    if(anterior>=0 && GetPlayerSkin(playerid)==uniforme) SetPlayerSkin(playerid,anterior);
    ObraResetIC(playerid);
    if(avisar) { new txt[144]; format(txt,sizeof(txt),"[OBRA] Turno encerrado: %d entrega(s), R$ %d recebidos.",qtd,ganhos);SendClientMessage(playerid,0xFFB740FF,txt); }
    return 1;
}
stock ObraCheckpointIC(playerid)
{
    if(ObraEtapaIC[playerid]==OBRA_ETAPA_FORA_IC) return 0;
    if(!VerificarLogin[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO || FeridoAtivoIC[playerid] || GetPlayerInterior(playerid)!=0 || GetPlayerVirtualWorld(playerid)!=0 || IsPlayerInAnyVehicle(playerid)) return 1;
    if(ObraEtapaIC[playerid]==OBRA_ETAPA_PEGAR_IC)
    {
        if(!IsPlayerInRangeOfPoint(playerid,OBRA_RAIO_IC+0.7,-304.1655,-2264.3005,33.3061)) return 1;
        new vaga=-1;
        for(new i=0;i<MAX_PLAYER_ATTACHED_OBJECTS;i++) if(!IsPlayerAttachedObjectSlotUsed(playerid,i) && AceModeloIC[playerid][i+1]<=0) { vaga=i; break; }
        if(vaga<0)
        {
            SendClientMessage(playerid,0xFF7777FF,"[OBRA] Sem vaga livre para carregar o cimento. Tire um acessorio e use /obra para refazer o ponto.");
            return 1;
        }
        DisablePlayerCheckpoint(playerid);
        SetPlayerAttachedObject(playerid,vaga,19573,6,0.07,0.02,0.0,0.0,90.0,0.0,0.85,0.85,0.85);
        if(!IsPlayerAttachedObjectSlotUsed(playerid,vaga)) { ObraCheckpointColetaIC(playerid);SendClientMessage(playerid,0xFF7777FF,"[OBRA] Nao foi possivel carregar o saco; tente novamente.");return 1; }
        ObraVagaIC[playerid]=vaga; ObraInicioCargaIC[playerid]=gettime(); ObraEtapaIC[playerid]=OBRA_ETAPA_ENTREGAR_IC;
        ObraDestinoIC[playerid]=random(2);
        if(ObraDestinoIC[playerid]==0) SetPlayerCheckpoint(playerid,-320.4890,-2258.4985,38.8296,OBRA_RAIO_IC);
        else SetPlayerCheckpoint(playerid,-288.9615,-2233.2556,38.8296,OBRA_RAIO_IC);
        // Sem animacao travada: o personagem conserva os movimentos normais.
        ClearAnimations(playerid,1);
        SendClientMessage(playerid,0xFFB740FF,"[OBRA] Cimento coletado! Suba e entregue no checkpoint marcado.");
        return 1;
    }
    if(ObraEtapaIC[playerid]==OBRA_ETAPA_ENTREGAR_IC)
    {
        if(ObraDestinoIC[playerid]==0 && !IsPlayerInRangeOfPoint(playerid,OBRA_RAIO_IC+0.7,-320.4890,-2258.4985,38.8296)) return 1;
        if(ObraDestinoIC[playerid]==1 && !IsPlayerInRangeOfPoint(playerid,OBRA_RAIO_IC+0.7,-288.9615,-2233.2556,38.8296)) return 1;
        if(ObraDestinoIC[playerid]<0 || ObraDestinoIC[playerid]>1) return 1;
        if(gettime()-ObraInicioCargaIC[playerid]<3) { SendClientMessage(playerid,0xFF7777FF,"[OBRA] Entrega muito rapida. Saia e entre novamente no ponto.");return 1; }
        DisablePlayerCheckpoint(playerid); ObraRemoverCargaIC(playerid); ClearAnimations(playerid,1);
        GivePlayerMoney(playerid,OBRA_SALARIO_COMUM_IC); ObraGanhoIC[playerid]+=OBRA_SALARIO_COMUM_IC; ObraQtdIC[playerid]++;
        new txt[144]; format(txt,sizeof(txt),"[OBRA] Entrega %d concluida! Voce recebeu R$ %d. Total: R$ %d.",ObraQtdIC[playerid],OBRA_SALARIO_COMUM_IC,ObraGanhoIC[playerid]); SendClientMessage(playerid,0x77EE77FF,txt);
        ObraCheckpointColetaIC(playerid);
        return 1;
    }
    return 1;
}
// O botao so e oferecido no ponto de contratacao; coleta e entrega sao automaticas.
stock ObraAlvoProximoIC(playerid)
{
    if(!VerificarLogin[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO || FeridoAtivoIC[playerid] || IsPlayerInAnyVehicle(playerid) || GetPlayerInterior(playerid)!=0 || GetPlayerVirtualWorld(playerid)!=0) return 0;
    return ObraEtapaIC[playerid]==OBRA_ETAPA_FORA_IC && IsPlayerInRangeOfPoint(playerid,3.0,-366.2154,-2170.8779,32.8521);
}
CMD:obraacao(playerid,params[])
{
    #pragma unused params
    if(ObraAlvoProximoIC(playerid)) return cmd_obra(playerid,"");
    return SendClientMessage(playerid,0xFF7777FF,"[OBRA] Va ao ponto de emprego para iniciar.");
}
CMD:obra(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO || FeridoAtivoIC[playerid]) return SendClientMessage(playerid,0xFF7777FF,"[OBRA] Entre no jogo e esteja saudavel para trabalhar.");
    if(ObraEtapaIC[playerid]!=OBRA_ETAPA_FORA_IC)
    {
        if(ObraEtapaIC[playerid]==OBRA_ETAPA_PEGAR_IC) return ObraCheckpointColetaIC(playerid);
        return SendClientMessage(playerid,0xFFB740FF,"[OBRA] Entregue o cimento no ponto marcado ou use /sairobra.");
    }
    if(GetPlayerInterior(playerid)!=0 || GetPlayerVirtualWorld(playerid)!=0 || !IsPlayerInRangeOfPoint(playerid,3.0,-366.2154,-2170.8779,32.8521)) return SendClientMessage(playerid,0xFF7777FF,"[OBRA] Va ate o ponto de emprego da obra para iniciar.");
    if(IsPlayerInAnyVehicle(playerid)) return SendClientMessage(playerid,0xFF7777FF,"[OBRA] Saia do veiculo antes de iniciar.");
    ObraResetIC(playerid);ObraSkinAnteriorIC[playerid]=GetPlayerSkin(playerid);ObraEtapaIC[playerid]=OBRA_ETAPA_PEGAR_IC;
    SetPlayerSkin(playerid,(info[playerid][Genero]==2) ? 191 : 147);
    SendClientMessage(playerid,0xFFB740FF,"[OBRA] Turno iniciado. Cada entrega paga R$ 17. Use /sairobra para parar.");
    return ObraCheckpointColetaIC(playerid);
}
CMD:sairobra(playerid,params[])
{
    #pragma unused params
    if(ObraEtapaIC[playerid]==OBRA_ETAPA_FORA_IC) return SendClientMessage(playerid,0xFF7777FF,"[OBRA] Voce nao esta trabalhando na obra.");
    return ObraFinalizarIC(playerid,true);
}
