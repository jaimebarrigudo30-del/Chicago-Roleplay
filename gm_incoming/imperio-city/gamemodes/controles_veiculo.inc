// Controles para a GM de teste. ManualVehicleEngineAndLights() e global.
// Preserva a conveniencia original: motor liga ao entrar e desliga ao sair.
new CVUltimoMotorIC[MAX_PLAYERS];
stock CVResetIC(playerid) { CVUltimoMotorIC[playerid]=0; return 1; }
stock bool:CVExisteOutroMotoristaIC(veiculo, excluido) {
    for(new i=0;i<MAX_PLAYERS;i++) {
        if(i==excluido || !IsPlayerConnected(i)) continue;
        if(GetPlayerState(i)==PLAYER_STATE_DRIVER && GetPlayerVehicleID(i)==veiculo) return true;
    }
    return false;
}
stock CVAlterarIC(veiculo, qual, valor) {
    if(veiculo<=0 || veiculo>=MAX_VEHICLES || GetVehicleModel(veiculo)==0) return 0;
    new motor,farol,alarme,portas,capo,portaMalas,objetivo;
    GetVehicleParamsEx(veiculo,motor,farol,alarme,portas,capo,portaMalas,objetivo);
    if(qual==0) motor=valor; else farol=valor;
    return SetVehicleParamsEx(veiculo,motor,farol,alarme,portas,capo,portaMalas,objetivo);
}
stock CVEstadoIC(playerid, novo, anterior) {
    if(anterior==PLAYER_STATE_DRIVER) {
        new velho=CVUltimoMotorIC[playerid];CVUltimoMotorIC[playerid]=0;
        if(velho>0 && !CVExisteOutroMotoristaIC(velho,playerid)) CVAlterarIC(velho,0,VEHICLE_PARAMS_OFF);
    }
    if(novo==PLAYER_STATE_DRIVER) {
        new veiculo=GetPlayerVehicleID(playerid);
        CVUltimoMotorIC[playerid]=veiculo;
        CVAlterarIC(veiculo,0,VEHICLE_PARAMS_ON);
    }
    return 1;
}
stock CVSairIC(playerid) {
    new velho=CVUltimoMotorIC[playerid]; CVUltimoMotorIC[playerid]=0;
    if(velho>0 && !CVExisteOutroMotoristaIC(velho,playerid)) CVAlterarIC(velho,0,VEHICLE_PARAMS_OFF);
    return 1;
}
stock CVAlternarIC(playerid,qual) {
    if(!VerificarLogin[playerid] || FeridoAtivoIC[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO) return 0;
    if(GetPlayerState(playerid)!=PLAYER_STATE_DRIVER) return SCM(playerid,-1,"| VEICULO | Apenas o motorista pode usar este botao.");
    new veiculo=GetPlayerVehicleID(playerid);
    if(veiculo<=0 || veiculo>=MAX_VEHICLES || GetVehicleModel(veiculo)==0) return SCM(playerid,-1,"| VEICULO | Veiculo indisponivel.");
    new motor,farol,alarme,portas,capo,portaMalas,objetivo;
    GetVehicleParamsEx(veiculo,motor,farol,alarme,portas,capo,portaMalas,objetivo);
    new anterior=qual==0 ? motor : farol;
    new proximo=anterior==VEHICLE_PARAMS_ON ? VEHICLE_PARAMS_OFF : VEHICLE_PARAMS_ON;
    if(!CVAlterarIC(veiculo,qual,proximo)) return SCM(playerid,-1,"| VEICULO | Nao foi possivel alterar o veiculo.");
    return 1;
}
CMD:motor(playerid,params[]) {
#pragma unused params
    return CVAlternarIC(playerid,0);
}
CMD:farol(playerid,params[]) {
#pragma unused params
    return CVAlternarIC(playerid,1);
}
