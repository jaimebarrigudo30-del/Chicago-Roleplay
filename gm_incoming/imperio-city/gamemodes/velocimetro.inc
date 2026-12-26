// Odometro experimental: mede distancia por vida de veiculo (NAO persiste).
// Combustivel, abastecimento e mecanica de motor permanecem inalterados.
#define VELO_MAX_VEHICLE_IC (2000)
new Float:VeloMetrosIC[VELO_MAX_VEHICLE_IC];
new Float:VeloXIC[VELO_MAX_VEHICLE_IC], Float:VeloYIC[VELO_MAX_VEHICLE_IC], Float:VeloZIC[VELO_MAX_VEHICLE_IC];
new VeloAmostraIC[VELO_MAX_VEHICLE_IC], bool:VeloTemAmostraIC[VELO_MAX_VEHICLE_IC];
new VeloUltimoJogadorIC[MAX_PLAYERS];

stock VeloResetPlayerIC(playerid)
{
    VeloUltimoJogadorIC[playerid]=0;
    return 1;
}
stock VeloLimparVeiculoIC(veiculo)
{
    if(veiculo <= 0 || veiculo >= VELO_MAX_VEHICLE_IC) return 0;
    VeloMetrosIC[veiculo] = 0.0;
    VeloAmostraIC[veiculo] = 0;
    VeloTemAmostraIC[veiculo] = false;
    return 1;
}
stock VeloAmostraJogadorIC(playerid)
{
    if(!VerificarLogin[playerid]) return 0;
    new estado=GetPlayerState(playerid);
    if(estado != PLAYER_STATE_DRIVER && estado != PLAYER_STATE_PASSENGER) return 0;
    new tick=GetTickCount();
    if(tick - VeloUltimoJogadorIC[playerid] < 1000 && tick >= VeloUltimoJogadorIC[playerid]) return 0;
    VeloUltimoJogadorIC[playerid]=tick;
    new veiculo=GetPlayerVehicleID(playerid);
    if(veiculo <= 0 || veiculo >= VELO_MAX_VEHICLE_IC) return 0;
    if(estado == PLAYER_STATE_DRIVER) {
        new Float:x,Float:y,Float:z;
        if(GetVehiclePos(veiculo,x,y,z)) {
            new dif=tick - VeloAmostraIC[veiculo];
            if(VeloTemAmostraIC[veiculo] && dif > 0 && dif < 5000) {
                new Float:dx=x-VeloXIC[veiculo],Float:dy=y-VeloYIC[veiculo],Float:dz=z-VeloZIC[veiculo];
                new Float:dist=floatsqroot(dx*dx+dy*dy+dz*dz);
                // Saltos/teleportes e amostras perdidas nao viram quilometragem.
                if(dist >= 0.0 && dist <= (100.0 * dif / 1000.0) && dist < 500.0) VeloMetrosIC[veiculo] += dist;
            }
            VeloXIC[veiculo]=x;VeloYIC[veiculo]=y;VeloZIC[veiculo]=z;
            VeloAmostraIC[veiculo]=tick;VeloTemAmostraIC[veiculo]=true;
        }
    }
    // Reutiliza apenas o mesmo canal que este APK ja pediu; nunca abrir dialogos.
    if(HUD_Ativo[playerid]) {
        new pacote[80];
        format(pacote,sizeof(pacote),"%cHUD%c{\"ickm\":%d,\"icve\":%d}",167,167,floatround(VeloMetrosIC[veiculo]/1000.0,floatround_floor),veiculo);
        SendClientMessage(playerid,-1,pacote);
    }
    return 1;
}
