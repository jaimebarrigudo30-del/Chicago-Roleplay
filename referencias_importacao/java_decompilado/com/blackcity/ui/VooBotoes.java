package com.blackcity.ui;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
abstract class VooBotoes {
    public static Activity b;
    public static FrameLayout c;
    public static b d;
    public static b e;
    public static boolean f;
    public static boolean g;
    public static boolean i;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static boolean h = true;
    public static float j = 1.0f;
    public static final Runnable k = new a();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            VooBotoes.e();
            VooBotoes.a.postDelayed(this, 300L);
        }
    }

    public static final class b extends View {
        public final boolean a;
        public boolean b;
        public final Paint c;
        public final Paint d;
        public final Paint e;
        public final Path f;

        public b(Activity activity, boolean z) {
            super(activity);
            this.c = new Paint(1);
            Paint paint = new Paint(1);
            this.d = paint;
            Paint paint2 = new Paint(1);
            this.e = paint2;
            this.f = new Path();
            this.a = z;
            setFocusable(false);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            float fMin = (Math.min(width, height) / 2.0f) - (VooBotoes.j * 2.0f);
            float f = width / 2.0f;
            float f2 = height / 2.0f;
            this.c.setShader(new RadialGradient(f, f2 - (0.3f * fMin), fMin * 1.3f, this.b ? new int[]{-219361664, -525826502} : new int[]{-1943392970, -1291187182}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawCircle(f, f2, fMin, this.c);
            this.d.setStrokeWidth(VooBotoes.j * 2.0f);
            this.d.setColor(-2500135);
            canvas.drawCircle(f, f2, fMin, this.d);
            this.e.setColor(this.b ? -16118766 : -6232);
            float f3 = fMin * 0.48f;
            this.f.reset();
            if (this.a) {
                this.f.moveTo(f, f2 - f3);
                float f4 = f2 + (0.55f * f3);
                this.f.lineTo(f + f3, f4);
                this.f.lineTo(f - f3, f4);
            } else {
                this.f.moveTo(f, f2 + f3);
                float f5 = f2 - (0.55f * f3);
                this.f.lineTo(f + f3, f5);
                this.f.lineTo(f - f3, f5);
            }
            this.f.close();
            canvas.drawPath(this.f, this.e);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            boolean z = this.b;
            if (actionMasked == 0 || actionMasked == 5) {
                this.b = true;
            } else if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                this.b = false;
            }
            if (z != this.b) {
                VooBotoes.f();
                invalidate();
            }
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e() {
        if (f) {
            boolean z = true;
            if (h) {
                try {
                } catch (Throwable unused) {
                    h = false;
                }
                if (nEstado() != 1) {
                    if (!g) {
                        z = false;
                    }
                }
            }
            if (z == i) {
                return;
            }
            i = z;
            if (!z) {
                b bVar = d;
                e.b = false;
                bVar.b = false;
                f();
            }
            c.setVisibility(z ? 0 : 8);
            if (z) {
                c.bringToFront();
            }
        }
    }

    public static void f() {
        try {
            nBotoes(d.b, e.b);
        } catch (Throwable unused) {
            h = false;
        }
    }

    public static void g(Activity activity) {
        if (f || activity == null) {
            return;
        }
        try {
            b = activity;
            j = activity.getResources().getDisplayMetrics().density;
            FrameLayout frameLayout = new FrameLayout(activity);
            c = frameLayout;
            frameLayout.setClickable(false);
            c.setFocusable(false);
            d = new b(activity, true);
            e = new b(activity, false);
            int iRound = Math.round(j * 64.0f);
            int iRound2 = Math.round(j * 10.0f);
            int iRound3 = Math.round(Math.max(activity.getResources().getDisplayMetrics().heightPixels, 1) * 0.55f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iRound, iRound, 53);
            layoutParams.rightMargin = Math.round(j * 150.0f);
            layoutParams.topMargin = (iRound3 - iRound) - (iRound2 / 2);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iRound, iRound, 53);
            layoutParams2.rightMargin = Math.round(j * 150.0f);
            layoutParams2.topMargin = (iRound3 + iRound2) - (iRound2 / 2);
            c.addView(d, layoutParams);
            c.addView(e, layoutParams2);
            c.setVisibility(8);
            activity.addContentView(c, new ViewGroup.LayoutParams(-1, -1));
            f = true;
            a.postDelayed(k, 1000L);
        } catch (Throwable th) {
            Log.e("BCUI", "botões de voo não ligaram", th);
        }
    }

    public static void h(boolean z) {
        g = z;
        e();
    }

    public static native void nBotoes(boolean z, boolean z2);

    public static native int nEstado();
}
