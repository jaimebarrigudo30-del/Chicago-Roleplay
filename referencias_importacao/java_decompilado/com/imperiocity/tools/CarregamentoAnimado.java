package com.imperiocity.tools;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.imperio.city.R;
import java.io.InputStream;

/* loaded from: classes35.dex */
public final class CarregamentoAnimado {
    private static final int BACKGROUND = 2131165293;
    private static final String FOTO = "bc_lancador/carregamento_sem_bolinha.webp";
    private static final String TAG = "ICCarregamento";

    public static final class Bolinha extends View {
        private static final float GIRO_POR_MS = 0.45f;
        private static final long PERIODO_MS = 800;
        private static final float SWEEP = 90.0f;
        private volatile boolean anexada;
        private final RectF bounds;
        private final Paint p;

        public Bolinha(Activity activity) {
            super(activity);
            this.p = new Paint(1);
            this.bounds = new RectF();
            this.anexada = false;
            setClickable(false);
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setStrokeCap(Paint.Cap.ROUND);
        }

        @Override // android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            this.anexada = true;
            postInvalidateOnAnimation();
        }

        @Override // android.view.View
        protected void onDetachedFromWindow() {
            this.anexada = false;
            super.onDetachedFromWindow();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float width = getWidth();
            float height = getHeight();
            if (width > 4.0f && height > 4.0f) {
                float f = width * 0.5f;
                float f2 = 0.825f * height;
                float f3 = 0.0322875f * height;
                this.p.setStrokeWidth(Math.max(2.0f, height * 0.0048f));
                this.p.setColor(1442840575);
                canvas.drawCircle(f, f2, f3, this.p);
                this.p.setColor(-1);
                this.bounds.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas.drawArc(this.bounds, (SystemClock.uptimeMillis() % PERIODO_MS) * GIRO_POR_MS, SWEEP, false, this.p);
            }
            if (this.anexada) {
                postInvalidateOnAnimation();
                postInvalidateDelayed(16L);
            }
        }
    }

    private CarregamentoAnimado() {
    }

    public static View criar(Activity activity) {
        try {
            InputStream inputStreamOpen = activity.getAssets().open(FOTO);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                if (bitmapDecodeStream == null) {
                    throw new IllegalStateException("imagem de carregamento invalida");
                }
                FrameLayout frameLayout = new FrameLayout(activity);
                ImageView imageView = new ImageView(activity);
                imageView.setImageDrawable(new BitmapDrawable(activity.getResources(), bitmapDecodeStream));
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(new Bolinha(activity), new FrameLayout.LayoutParams(-1, -1));
                try {
                    frameLayout.addView(new BolinhaSuperficie(activity), new FrameLayout.LayoutParams(-1, -1));
                } catch (Throwable th) {
                }
                return frameLayout;
            } finally {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                    }
                }
            }
        } catch (Throwable th3) {
            Log.e(TAG, "Nao foi possivel animar carregamento", th3);
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(R.drawable.bc_carregando);
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            return imageView2;
        }
    }
}
