package com.imperiocity.tools;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* loaded from: classes40.dex */
public final class BolinhaSuperficie extends SurfaceView implements SurfaceHolder.Callback {
    private static final long QUADRO_MS = 16;
    public static volatile boolean superficieAtiva = false;
    private volatile boolean vivo;
    private volatile Worker worker;

    final class Worker implements Runnable {
        private final SurfaceHolder holder;
        private final Paint paint;
        private final RectF bounds = new RectF();
        volatile boolean rodando = true;

        Worker(SurfaceHolder surfaceHolder) {
            this.holder = surfaceHolder;
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setDither(true);
            this.paint = paint;
        }

        private void desenhar(Canvas canvas) {
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            if (width < 8 || height < 8) {
                return;
            }
            float f = height;
            float f2 = width * 0.5f;
            float f3 = 0.8204f * f;
            float f4 = 0.0322875f * f;
            this.paint.setStrokeWidth(Math.max(2.0f, f * 0.0048f));
            this.paint.setColor(1442840575);
            canvas.drawCircle(f2, f3, f4, this.paint);
            this.paint.setColor(-1);
            this.bounds.set(f2 - f4, f3 - f4, f2 + f4, f3 + f4);
            canvas.drawArc(this.bounds, (SystemClock.uptimeMillis() % 800) * 0.45f, 90.0f, false, this.paint);
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            while (BolinhaSuperficie.this.vivo && this.rodando) {
                try {
                } catch (Throwable th) {
                    if (0 != 0) {
                        this.holder.unlockCanvasAndPost(null);
                    }
                }
                if (this.holder.getSurface().isValid()) {
                    Rect surfaceFrame = this.holder.getSurfaceFrame();
                    if (surfaceFrame == null || (surfaceFrame.width() >= 8 && surfaceFrame.height() >= 8)) {
                        Canvas canvasLockCanvas = this.holder.lockCanvas();
                        if (canvasLockCanvas != null) {
                            desenhar(canvasLockCanvas);
                            BolinhaSuperficie.superficieAtiva = true;
                        }
                        if (canvasLockCanvas != null) {
                            try {
                                this.holder.unlockCanvasAndPost(canvasLockCanvas);
                            } catch (Throwable th2) {
                            }
                        }
                        BolinhaSuperficie.dormir(BolinhaSuperficie.QUADRO_MS);
                    } else {
                        BolinhaSuperficie.dormir(BolinhaSuperficie.QUADRO_MS);
                    }
                } else {
                    BolinhaSuperficie.superficieAtiva = false;
                    BolinhaSuperficie.dormir(BolinhaSuperficie.QUADRO_MS);
                }
            }
        }
    }

    public BolinhaSuperficie(Activity activity) {
        super(activity);
        this.vivo = true;
        setClickable(false);
        try {
            setZOrderMediaOverlay(true);
        } catch (Throwable th) {
        }
        try {
            setZOrderOnTop(true);
        } catch (Throwable th2) {
        }
        try {
            getHolder().setFormat(-3);
            getHolder().addCallback(this);
        } catch (Throwable th3) {
        }
        iniciarThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dormir(long j) throws InterruptedException {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e) {
        }
    }

    private void iniciarThread() {
        Worker worker = this.worker;
        if (worker == null || !worker.rodando) {
            Worker worker2 = new Worker(getHolder());
            this.worker = worker2;
            Thread thread = new Thread(worker2, "ImperioBolinha");
            thread.setDaemon(true);
            thread.start();
        }
    }

    void detach() {
        this.vivo = false;
        superficieAtiva = false;
        Worker worker = this.worker;
        if (worker != null) {
            worker.rodando = false;
            this.worker = null;
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        detach();
        super.onDetachedFromWindow();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        superficieAtiva = true;
        iniciarThread();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        superficieAtiva = true;
        iniciarThread();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        superficieAtiva = false;
    }
}
