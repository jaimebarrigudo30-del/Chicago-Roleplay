package com.imperiocity.tools;

import android.content.Context;
import android.util.Log;
import com.imperiocity.admin.EntradaReparo;
import com.samp.mobile.game.BCConfig;
import com.samp.mobile.game.BCDados;

/* loaded from: classes38.dex */
public final class PreparacaoEmSegundoPlano {
    private static boolean pronta = false;

    private PreparacaoEmSegundoPlano() {
    }

    public static synchronized boolean consumir() {
        boolean z;
        z = pronta;
        pronta = false;
        if (z) {
            VigiaAgendamento.liberar();
        } else {
            VigiaAgendamento.cancelar();
        }
        return z;
    }

    public static synchronized void preparar(Context context) {
        pronta = false;
        VigiaAgendamento.iniciar();
        try {
            BCConfig.sincronizar(context);
            BCDados.preparar(context);
            HudTextureInstaller.install(context);
            HalloweenPatch.recuperar(context);
            JardimPatch.aplicar(context);
            SprintPatch.aplicar(context);
            RioMovimento.recuperar(context);
            RetentativaSegura.danca(context);
            if (!RioMovimento.estaAtivo(context)) {
                DancaPatch.aplicar(context);
            }
            RioMovimento.aplicar(context);
            RetentativaSegura.skin(context);
            EntradaReparo.preparar(context);
            SkinAdmin.aplicar(context);
            pronta = true;
            Log.i("ICPreparacao", "Preparacao antecipada concluida");
        } catch (Throwable th) {
            VigiaAgendamento.cancelar();
            Log.e("ICPreparacao", "Preparacao antecipada falhou; sera refeita no cliente", th);
        }
    }
}
