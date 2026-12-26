package com.imperiocity.tools;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes38.dex */
public final class CarregamentoAntecipado {
    private static final String TAG = "imperio_carregamento_antecipado";

    private CarregamentoAntecipado() {
    }

    public static void mostrar(final Activity activity) {
        try {
            activity.runOnUiThread(new Runnable() { // from class: com.imperiocity.tools.CarregamentoAntecipado.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (!activity.isFinishing() && activity.getWindow().getDecorView().findViewWithTag(CarregamentoAntecipado.TAG) == null) {
                            View viewCriar = CarregamentoAnimado.criar(activity);
                            viewCriar.setTag(CarregamentoAntecipado.TAG);
                            viewCriar.setClickable(true);
                            activity.addContentView(viewCriar, new FrameLayout.LayoutParams(-1, -1));
                        }
                    } catch (Throwable th) {
                        Log.e("ICPreparacao", "Nao abriu carregamento", th);
                    }
                }
            });
        } catch (Throwable th) {
            Log.e("ICPreparacao", "Nao agendou carregamento", th);
        }
    }

    public static void ocultar(final Activity activity) {
        try {
            activity.runOnUiThread(new Runnable() { // from class: com.imperiocity.tools.CarregamentoAntecipado.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        View viewFindViewWithTag = activity.getWindow().getDecorView().findViewWithTag(CarregamentoAntecipado.TAG);
                        if (viewFindViewWithTag == null || !(viewFindViewWithTag.getParent() instanceof ViewGroup)) {
                            return;
                        }
                        ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
                    } catch (Throwable th) {
                        Log.e("ICPreparacao", "Nao removeu carregamento", th);
                    }
                }
            });
        } catch (Throwable th) {
            Log.e("ICPreparacao", "Nao agendou remocao", th);
        }
    }
}
