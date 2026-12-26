package com.imperiocity.tools;

import android.app.Activity;
import android.util.Log;
import java.lang.ref.WeakReference;

/* loaded from: classes29.dex */
public final class MapaInicialAsync {
    public static void start(Activity activity) {
        if (activity == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(activity);
        try {
            new Thread(new Runnable() { // from class: com.imperiocity.tools.MapaInicialAsync.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean yVar;
                    try {
                        PonteInit.await();
                        Activity activity2 = (Activity) weakReference.get();
                        yVar = (activity2 == null || activity2.isFinishing()) ? false : FastMap.ready(activity2);
                    } catch (Throwable th) {
                        Log.w("ImperioAbertura", "Mapa ainda nao pronto", th);
                        yVar = false;
                    }
                    Activity activity3 = (Activity) weakReference.get();
                    if (activity3 == null || activity3.isFinishing()) {
                        return;
                    }
                    try {
                        activity3.getClass().getMethod("j0", String.class).invoke(activity3, "if(window.bcMapaInicialPronto)window.bcMapaInicialPronto(" + (yVar ? "true" : "false") + ");");
                    } catch (Throwable th2) {
                        Log.w("ImperioAbertura", "Nao foi possivel atualizar estado do mapa", th2);
                    }
                }
            }, "ImperioMapaInicial").start();
        } catch (Throwable th) {
            Log.w("ImperioAbertura", "Consulta de mapa indisponivel", th);
        }
    }
}
