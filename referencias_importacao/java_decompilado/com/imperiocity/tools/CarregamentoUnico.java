package com.imperiocity.tools;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.imperio.city.R;

/* loaded from: classes34.dex */
public final class CarregamentoUnico {
    private static final int BACKGROUND = 2131165293;
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final int SURFACE = 2131296574;
    private static final String TAG = "ICCarregamentoUnico";
    private static final String VIEW_TAG = "imperio_carregamento_unico";

    private static final class AguardarQuadro implements Runnable {
        final Activity activity;
        final long start = SystemClock.uptimeMillis();
        int bons = 0;
        boolean done = false;

        /* renamed from: com.imperiocity.tools.CarregamentoUnico$AguardarQuadro$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AguardarQuadro.this.done) {
                    return;
                }
                AguardarQuadro.this.done = true;
                CarregamentoUnico.retirar(AguardarQuadro.this.activity);
            }
        }

        AguardarQuadro(Activity activity) {
            this.activity = activity;
        }

        void iniciar() {
            CarregamentoUnico.MAIN.postDelayed(new Runnable() { // from class: com.imperiocity.tools.CarregamentoUnico.AguardarQuadro.1
                @Override // java.lang.Runnable
                public void run() {
                    if (AguardarQuadro.this.done) {
                        return;
                    }
                    AguardarQuadro.this.done = true;
                    Log.w(CarregamentoUnico.TAG, "tempo maximo: liberando tela");
                    CarregamentoUnico.retirar(AguardarQuadro.this.activity);
                }
            }, 20000L);
            CarregamentoUnico.MAIN.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.done || this.activity.isFinishing() || this.activity.isDestroyed()) {
                return;
            }
            if (SystemClock.uptimeMillis() - this.start > 20000) {
                this.done = true;
                Log.w(CarregamentoUnico.TAG, "tempo maximo: liberando tela");
                CarregamentoUnico.retirar(this.activity);
                return;
            }
            View viewFindViewById = this.activity.findViewById(R.id.main_sv);
            if (!(viewFindViewById instanceof SurfaceView) || !((SurfaceView) viewFindViewById).getHolder().getSurface().isValid()) {
                CarregamentoUnico.MAIN.postDelayed(this, 300L);
                return;
            }
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(64, 36, Bitmap.Config.ARGB_8888);
            try {
                PixelCopy.request((SurfaceView) viewFindViewById, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.imperiocity.tools.CarregamentoUnico.AguardarQuadro.3
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public void onPixelCopyFinished(int i) {
                        boolean z;
                        if (AguardarQuadro.this.done) {
                            bitmapCreateBitmap.recycle();
                            return;
                        }
                        if (i == 0) {
                            int[] iArr = new int[2304];
                            bitmapCreateBitmap.getPixels(iArr, 0, 64, 0, 0, 64, 36);
                            int i2 = 0;
                            for (int i3 = 0; i3 < 2304; i3++) {
                                int i4 = iArr[i3];
                                if (((i4 >> 16) & 255) > 20 || ((i4 >> 8) & 255) > 20 || (i4 & 255) > 20) {
                                    i2++;
                                }
                            }
                            z = i2 > 115;
                        } else {
                            z = false;
                        }
                        bitmapCreateBitmap.recycle();
                        AguardarQuadro.this.bons = z ? AguardarQuadro.this.bons + 1 : 0;
                        if (AguardarQuadro.this.bons < 2) {
                            CarregamentoUnico.MAIN.postDelayed(AguardarQuadro.this, 300L);
                            return;
                        }
                        AguardarQuadro.this.done = true;
                        Log.i(CarregamentoUnico.TAG, "quadros visiveis detectados");
                        CarregamentoUnico.retirar(AguardarQuadro.this.activity);
                    }
                }, CarregamentoUnico.MAIN);
            } catch (Throwable th) {
                bitmapCreateBitmap.recycle();
                Log.w(CarregamentoUnico.TAG, "PixelCopy indisponivel", th);
                CarregamentoUnico.MAIN.postDelayed(this, 500L);
            }
        }
    }

    private CarregamentoUnico() {
    }

    public static void iniciar(Activity activity) {
        try {
            View viewCriar = CarregamentoAnimado.criar(activity);
            viewCriar.setTag(VIEW_TAG);
            viewCriar.setClickable(true);
            activity.addContentView(viewCriar, new FrameLayout.LayoutParams(-1, -1));
            Log.i(TAG, "quadro de carregamento animado instalado");
        } catch (Throwable th) {
            Log.e(TAG, "erro criando quadro de carregamento", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void retirar(Activity activity) {
        try {
            View viewFindViewWithTag = activity.getWindow().getDecorView().findViewWithTag(VIEW_TAG);
            if (viewFindViewWithTag == null || !(viewFindViewWithTag.getParent() instanceof ViewGroup)) {
                return;
            }
            ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
        } catch (Throwable th) {
            Log.e(TAG, "erro removendo carregamento", th);
        }
    }

    public static void terminou(final Activity activity) {
        try {
            activity.runOnUiThread(new Runnable() { // from class: com.imperiocity.tools.CarregamentoUnico.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        new AguardarQuadro(activity).iniciar();
                    } catch (Throwable th) {
                        Log.e(CarregamentoUnico.TAG, "erro ao aguardar quadro", th);
                        CarregamentoUnico.retirar(activity);
                    }
                }
            });
        } catch (Throwable th) {
            Log.e(TAG, "erro no callback", th);
        }
    }
}
