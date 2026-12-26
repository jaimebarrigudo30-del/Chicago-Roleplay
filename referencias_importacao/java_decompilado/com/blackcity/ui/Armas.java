package com.blackcity.ui;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import bc.ok;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import org.json.JSONObject;

/* loaded from: classes.dex */
abstract class Armas {
    public static long D;
    public static long c;
    public static Activity e;
    public static boolean f;
    public static FrameLayout k;
    public static LinearLayout l;
    public static e n;
    public static e o;
    public static f p;
    public static long q;
    public static int s;
    public static int t;
    public static boolean u;
    public static boolean v;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static int b = 0;
    public static final int[] d = {2, 3, 4, 5, 6, 7, 9, 10, 11, 12, 1, 0};
    public static boolean g = true;
    public static boolean h = true;
    public static float i = 1.0f;
    public static Typeface j = Typeface.DEFAULT_BOLD;
    public static final g[] m = new g[13];
    public static final int[] r = new int[69];
    public static int w = -1;
    public static int x = 0;
    public static final int[] y = new int[13];
    public static final int[] z = new int[13];
    public static final int[] A = new int[13];
    public static final int[] B = new int[13];
    public static int C = -1;
    public static int E = 0;
    public static float F = 0.118f;
    public static float G = 0.045f;
    public static float H = 1.0f;
    public static float I = 1.0f;
    public static final Runnable J = new b();
    public static final Bitmap[] K = new Bitmap[48];
    public static final String[] L = {"SOCO", "SOQUEIRA", "TACO DE GOLFE", "CASSETETE", "FACA", "TACO", "PÁ", "TACO DE SINUCA", "KATANA", "MOTOSSERRA", "VIBRADOR", "VIBRADOR", "VIBRADOR", "VIBRADOR", "FLORES", "BENGALA", "GRANADA", "GÁS", "MOLOTOV", "", "", "", "9MM", "9MM SILENC.", "DESERT EAGLE", "ESPINGARDA", "CANO SERRADO", "ESP. COMBATE", "UZI", "MP5", "AK-47", "M4", "TEC-9", "RIFLE", "SNIPER", "BAZUCA", "BAZUCA TERM.", "LANÇA-CHAMAS", "MINIGUN", "BOMBA", "DETONADOR", "SPRAY", "EXTINTOR", "CÂMERA", "VISÃO NOT.", "VISÃO TERM.", "PARAQUEDAS"};

    public class a extends FrameLayout {

        /* renamed from: com.blackcity.ui.Armas$a$a, reason: collision with other inner class name */
        public class RunnableC0011a implements Runnable {
            public RunnableC0011a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Armas.H();
            }
        }

        public a(Context context) {
            super(context);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            int i5 = i3 - i;
            if (i5 == Armas.s && i4 - i2 == Armas.t) {
                return;
            }
            int unused = Armas.s = i5;
            int unused2 = Armas.t = i4 - i2;
            Armas.a.post(new RunnableC0011a());
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                Armas.z();
            } catch (Throwable th) {
                Log.w("BCUI", "dock de armas: " + th);
            }
            Armas.a.postDelayed(this, 100L);
        }
    }

    public class c implements View.OnTouchListener {
        public final /* synthetic */ Runnable a;

        public c(Runnable runnable) {
            this.a = runnable;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                view.animate().scaleX(0.92f).scaleY(0.92f).setDuration(70L).start();
                k.B(Armas.e, motionEvent);
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    k.x(motionEvent);
                    return true;
                }
                if (actionMasked != 3) {
                    return true;
                }
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(140L).start();
                k.p();
                return true;
            }
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(140L).start();
            if (!k.D(motionEvent) && motionEvent.getX() >= 0.0f && motionEvent.getY() >= 0.0f && motionEvent.getX() <= view.getWidth() && motionEvent.getY() <= view.getHeight()) {
                try {
                    view.performHapticFeedback(1);
                } catch (Throwable unused) {
                }
                this.a.run();
            }
            return true;
        }
    }

    public class d implements View.OnTouchListener {
        public final /* synthetic */ Runnable a;

        public d(Runnable runnable) {
            this.a = runnable;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                view.animate().scaleX(0.92f).scaleY(0.92f).setDuration(70L).start();
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 3) {
                    return true;
                }
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(140L).start();
                return true;
            }
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(140L).start();
            if (motionEvent.getX() >= 0.0f && motionEvent.getY() >= 0.0f && motionEvent.getX() <= view.getWidth() && motionEvent.getY() <= view.getHeight()) {
                try {
                    view.performHapticFeedback(1);
                } catch (Throwable unused) {
                }
                this.a.run();
            }
            return true;
        }
    }

    public static final class e extends View {
        public final boolean a;
        public int b;
        public int c;
        public boolean d;
        public boolean e;
        public boolean f;
        public float g;
        public float h;
        public ValueAnimator i;
        public final Paint j;
        public final Paint k;
        public final Paint l;
        public final Paint m;
        public final Paint n;
        public final RectF o;
        public final Path p;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                if (eVar.a) {
                    Armas.v();
                } else if (eVar.e) {
                    Armas.K();
                }
            }
        }

        public class b implements ValueAnimator.AnimatorUpdateListener {
            public b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.this.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (e.this.isShown()) {
                    e.this.invalidate();
                }
            }
        }

        public class c implements ValueAnimator.AnimatorUpdateListener {
            public c() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.this.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e.this.invalidate();
            }
        }

        public e(Context context, boolean z) {
            super(context);
            this.b = 16;
            this.e = true;
            this.j = new Paint(1);
            Paint paint = new Paint(1);
            this.k = paint;
            Paint paint2 = new Paint(1);
            this.l = paint2;
            this.m = new Paint(3);
            Paint paint3 = new Paint(1);
            this.n = paint3;
            this.o = new RectF();
            this.p = new Path();
            this.a = z;
            Armas.N(this);
            setClickable(true);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint2.setStyle(style);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setColor(-1);
            paint3.setTypeface(Armas.j);
            paint3.setColor(-1);
            paint3.setTextAlign(Paint.Align.CENTER);
            paint3.setShadowLayer(Armas.i * 2.0f, 0.0f, Armas.i * 0.6f, -436207616);
            setVisibility(8);
            Armas.W(this, new a());
        }

        public void c(int i, int i2, boolean z) {
            this.b = i;
            this.c = i2;
            this.d = z;
            invalidate();
        }

        public void d() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(380L);
            valueAnimatorOfFloat.addUpdateListener(new c());
            valueAnimatorOfFloat.start();
        }

        public void e(boolean z) {
            if (z == this.f) {
                return;
            }
            this.f = z;
            if (z) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
                this.i = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(900L);
                this.i.setRepeatCount(-1);
                this.i.addUpdateListener(new b());
                this.i.start();
                return;
            }
            ValueAnimator valueAnimator = this.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i = null;
                this.g = 0.0f;
                invalidate();
            }
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            if (width <= 0.0f || height <= 0.0f) {
                return;
            }
            float fMin = Math.min(width, height);
            float f = width / 2.0f;
            float f2 = height / 2.0f;
            float fMax = (fMin / 2.0f) - Math.max(Armas.i * 1.5f, 0.06f * fMin);
            this.o.set(f - fMax, f2 - fMax, f + fMax, f2 + fMax);
            float f3 = (this.a || this.e) ? 1.0f : 0.38f;
            Paint paint = this.j;
            RectF rectF = this.o;
            paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, new int[]{956301311, 234881023, -1509290990}, (float[]) null, Shader.TileMode.CLAMP));
            int i = (int) (255.0f * f3);
            this.j.setAlpha(i);
            canvas.drawOval(this.o, this.j);
            boolean z = (this.a && this.d) || this.f || this.h > 0.0f;
            this.k.setStrokeWidth(Armas.i * (z ? 2.2f : 1.3f));
            this.k.setColor(z ? -2500135 : (((int) (f3 * 150.0f)) << 24) | 14277081);
            canvas.drawOval(this.o, this.k);
            if (this.h > 0.0f) {
                this.k.setStrokeWidth(Armas.i * 6.0f);
                this.k.setColor((((int) (this.h * 110.0f)) << 24) | 14277081);
                canvas.drawOval(this.o, this.k);
            }
            if (this.f) {
                this.k.setStrokeWidth(Armas.i * 2.6f);
                this.k.setColor(-6232);
                canvas.drawArc(new RectF(this.o.left - (Armas.i * 2.5f), this.o.top - (Armas.i * 2.5f), this.o.right + (Armas.i * 2.5f), this.o.bottom + (Armas.i * 2.5f)), this.g, 110.0f, false, this.k);
            }
            if (this.a) {
                Bitmap bitmapW = Armas.w(getContext(), this.b);
                if (bitmapW != null) {
                    RectF rectF2 = this.o;
                    float f4 = fMax * 0.42f;
                    RectF rectF3 = new RectF(rectF2.left + f4, rectF2.top + (0.36f * fMax), rectF2.right - f4, rectF2.bottom - (0.48f * fMax));
                    Armas.t(rectF3, bitmapW.getWidth(), bitmapW.getHeight());
                    canvas.drawBitmap(bitmapW, (Rect) null, rectF3, this.m);
                }
                this.n.setTextSize(0.52f * fMax);
                canvas.drawText("x" + this.c, f, this.o.bottom - (0.18f * fMax), this.n);
            } else {
                this.l.setStrokeWidth(Math.max(2.0f, 0.16f * fMax));
                this.l.setAlpha(i);
                float f5 = fMax * 0.48f;
                canvas.drawArc(new RectF(f - f5, f2 - f5, f + f5, f2 + f5), -60.0f, 285.0f, false, this.l);
                double radians = Math.toRadians(-60.0d);
                float fCos = f + (((float) Math.cos(radians)) * f5);
                float fSin = f2 + (((float) Math.sin(radians)) * f5);
                float f6 = fMax * 0.3f;
                this.p.reset();
                this.p.moveTo((0.15f * f6) + fCos, fSin - (0.85f * f6));
                this.p.lineTo(fCos, fSin);
                this.p.lineTo(fCos + (0.9f * f6), fSin + (f6 * 0.05f));
                canvas.drawPath(this.p, this.l);
            }
            if (TecladoMouse.F()) {
                this.n.setTextSize(0.42f * fMax);
                this.n.setColor(-6232);
                String strJ = ok.j(this.a ? "granada" : "recarregar");
                RectF rectF4 = this.o;
                canvas.drawText(strJ, rectF4.right - (0.05f * fMax), rectF4.top + (fMax * 0.3f), this.n);
                this.n.setColor(-1);
            }
        }
    }

    public static final class f extends View {
        public float a;
        public ValueAnimator b;
        public final Paint c;
        public final Paint d;
        public final Paint e;
        public final Paint f;
        public final RectF g;
        public final Path h;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Armas.M();
            }
        }

        public class b implements ValueAnimator.AnimatorUpdateListener {
            public b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.this.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f.this.invalidate();
            }
        }

        public f(Context context) {
            super(context);
            this.a = 1.0f;
            this.c = new Paint(1);
            Paint paint = new Paint(1);
            this.d = paint;
            Paint paint2 = new Paint(1);
            this.e = paint2;
            Paint paint3 = new Paint(1);
            this.f = paint3;
            this.g = new RectF();
            this.h = new Path();
            Armas.N(this);
            setClickable(true);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint2.setStyle(style);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStrokeJoin(Paint.Join.ROUND);
            paint2.setColor(-1);
            paint3.setTypeface(Armas.j);
            paint3.setColor(-1);
            paint3.setTextAlign(Paint.Align.CENTER);
            paint3.setShadowLayer(Armas.i * 2.0f, 0.0f, Armas.i * 0.6f, -436207616);
            setVisibility(8);
            Armas.W(this, new a());
        }

        public void b() {
            ValueAnimator valueAnimator = this.b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1500L);
            this.b.addUpdateListener(new b());
            this.b.start();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            if (width <= 0.0f || height <= 0.0f) {
                return;
            }
            float fMin = Math.min(width, height);
            float f = width / 2.0f;
            float f2 = height / 2.0f;
            float fMax = (fMin / 2.0f) - Math.max(Armas.i * 1.5f, 0.06f * fMin);
            this.g.set(f - fMax, f2 - fMax, f + fMax, f2 + fMax);
            boolean z = this.a >= 1.0f;
            float f3 = z ? 1.0f : 0.45f;
            Paint paint = this.c;
            RectF rectF = this.g;
            paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, new int[]{956301311, 234881023, -1509290990}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawOval(this.g, this.c);
            this.d.setStrokeWidth(Armas.i * 1.3f);
            this.d.setColor((((int) (150.0f * f3)) << 24) | 14277081);
            canvas.drawOval(this.g, this.d);
            if (!z) {
                this.d.setStrokeWidth(Armas.i * 2.6f);
                this.d.setColor(-6232);
                canvas.drawArc(new RectF(this.g.left - (Armas.i * 2.5f), this.g.top - (Armas.i * 2.5f), this.g.right + (Armas.i * 2.5f), this.g.bottom + (Armas.i * 2.5f)), -90.0f, this.a * 360.0f, false, this.d);
            }
            this.e.setStrokeWidth(Math.max(2.0f, 0.13f * fMax));
            int i = (int) (f3 * 255.0f);
            this.e.setAlpha(i);
            float f4 = fMax * 0.5f;
            float f5 = f2 - (0.12f * fMax);
            float f6 = fMax * 0.2f;
            float f7 = 0.55f * f4;
            canvas.drawArc(new RectF(f - f4, f5 - f7, f + f4, f7 + f5), 200.0f, 140.0f, false, this.e);
            float f8 = 0.94f * f4;
            float f9 = f - f8;
            float f10 = f5 - (f4 * 0.19f);
            float f11 = f8 + f;
            this.h.reset();
            float f12 = 0.2f * f6;
            float f13 = f10 - f6;
            this.h.moveTo(f9 + f12, f13);
            this.h.lineTo(f9, f10);
            float f14 = (0.15f * f6) + f10;
            this.h.lineTo(f9 + f6, f14);
            this.h.moveTo(f11 - f12, f13);
            this.h.lineTo(f11, f10);
            this.h.lineTo(f11 - f6, f14);
            canvas.drawPath(this.h, this.e);
            this.f.setTextSize(0.36f * fMax);
            this.f.setAlpha(i);
            canvas.drawText("ROLAR", f, f2 + (fMax * 0.52f), this.f);
            this.f.setAlpha(255);
        }
    }

    public static final class g extends View {
        public final int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public boolean g;
        public final Paint h;
        public final Paint i;
        public final Paint j;
        public final Paint k;
        public final Paint l;
        public final Paint m;
        public final Paint n;
        public final RectF o;
        public final RectF p;
        public float q;
        public long r;
        public long s;
        public ValueAnimator t;
        public float u;
        public boolean v;
        public final Path w;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g gVar = g.this;
                if (gVar.g && Armas.T(gVar.b)) {
                    Armas.o(g.this.b);
                } else {
                    Armas.u(g.this.a);
                }
            }
        }

        public class b implements ValueAnimator.AnimatorUpdateListener {
            public b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.this.q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (jUptimeMillis - g.this.s < 33 || !g.this.isShown()) {
                    return;
                }
                g.this.s = jUptimeMillis;
                g.this.invalidate();
            }
        }

        public g(Context context, int i) {
            super(context);
            this.h = new Paint(1);
            Paint paint = new Paint(1);
            this.i = paint;
            Paint paint2 = new Paint(1);
            this.j = paint2;
            this.k = new Paint(3);
            Paint paint3 = new Paint(1);
            this.l = paint3;
            Paint paint4 = new Paint(1);
            this.m = paint4;
            this.n = new Paint(1);
            this.o = new RectF();
            this.p = new RectF();
            this.u = -1.0f;
            this.w = new Path();
            this.a = i;
            Armas.N(this);
            setClickable(true);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint2.setStyle(style);
            paint3.setTypeface(Armas.j);
            paint3.setColor(-1);
            paint3.setShadowLayer(Armas.i * 2.0f, 0.0f, Armas.i * 0.6f, -436207616);
            paint4.setTypeface(Armas.j);
            paint4.setColor(-2501950);
            paint4.setShadowLayer(Armas.i * 2.0f, 0.0f, Armas.i * 0.6f, -436207616);
            setVisibility(8);
            Armas.X(this, new a());
        }

        public final void d(Canvas canvas, RectF rectF, float f) {
            this.j.setStrokeWidth(Armas.i * 2.2f);
            this.j.setColor(-6232);
            float f2 = Armas.i * 1.2f;
            float f3 = rectF.left;
            float f4 = rectF.top;
            float f5 = f3 - f2;
            float f6 = 0.45f * f;
            canvas.drawLine(f3 - f2, f4 + f, f5, f4 + f6, this.j);
            float f7 = rectF.right;
            float f8 = rectF.bottom;
            canvas.drawLine(f7 + f2, f8 - f, f7 + f2, f8 - f6, this.j);
        }

        public final void e(Canvas canvas, RectF rectF, boolean z) {
            String str = z ? "1x" : "AUTO";
            float fMax = Math.max(Armas.i * 11.0f, rectF.height() * 0.24f);
            this.l.setTextSize(0.62f * fMax);
            float fMeasureText = this.l.measureText(str) + (0.7f * fMax);
            float f = rectF.right;
            float f2 = 0.2f * fMax;
            float f3 = rectF.top;
            float f4 = 0.45f * fMax;
            RectF rectF2 = new RectF((f - fMeasureText) + f2, f3 - f4, f + f2, (f3 - f4) + fMax);
            boolean z2 = SystemClock.uptimeMillis() - Armas.c < 900;
            this.n.setStyle(Paint.Style.FILL);
            this.n.setColor(z ? z2 ? -219361664 : -420688256 : -435549166);
            float f5 = 0.3f * fMax;
            canvas.drawRoundRect(rectF2, f5, f5, this.n);
            this.n.setStyle(Paint.Style.STROKE);
            this.n.setStrokeWidth(Math.max(1.0f, Armas.i));
            this.n.setColor(-2500135);
            canvas.drawRoundRect(rectF2, f5, f5, this.n);
            this.l.setTextAlign(Paint.Align.CENTER);
            this.l.setColor(z ? -16118766 : -1);
            canvas.drawText(str, rectF2.centerX(), rectF2.centerY() + (fMax * 0.22f), this.l);
            this.l.setColor(-1);
            if (z2) {
                postInvalidateDelayed(60L);
            }
        }

        public final void f(Canvas canvas, RectF rectF, String str) {
            float fMax = Math.max(Armas.i * 12.0f, rectF.height() * 0.3f);
            float f = rectF.left;
            float f2 = 0.25f * fMax;
            float f3 = rectF.top;
            float f4 = 0.35f * fMax;
            RectF rectF2 = new RectF(f - f2, f3 - f4, (f - f2) + fMax, (f3 - f4) + fMax);
            this.n.setStyle(Paint.Style.FILL);
            this.n.setColor(-435549166);
            canvas.drawRoundRect(rectF2, f2, f2, this.n);
            this.n.setStyle(Paint.Style.STROKE);
            this.n.setStrokeWidth(Math.max(1.0f, Armas.i));
            this.n.setColor(-2500135);
            canvas.drawRoundRect(rectF2, f2, f2, this.n);
            this.l.setTextAlign(Paint.Align.CENTER);
            this.l.setTextSize(0.62f * fMax);
            this.l.setColor(-1);
            canvas.drawText(str, rectF2.centerX(), rectF2.centerY() + (fMax * 0.22f), this.l);
        }

        public void g(int i, int i2, int i3, int i4, boolean z, int i5) {
            boolean z2 = z && !this.g;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.g = z;
            this.f = i5;
            if (z2) {
                this.r = SystemClock.uptimeMillis();
                setScaleX(0.86f);
                setScaleY(0.86f);
                animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.2f)).start();
            }
            if (z) {
                h();
            } else {
                ValueAnimator valueAnimator = this.t;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t = null;
                }
            }
            invalidate();
        }

        public final void h() {
            if (this.t != null) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(3000L);
            this.t.setRepeatCount(-1);
            this.t.addUpdateListener(new b());
            this.t.start();
        }

        @Override // android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            ValueAnimator valueAnimator = this.t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.t = null;
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            String str;
            String str2;
            float width = getWidth();
            float height = getHeight();
            if (width <= 0.0f || height <= 0.0f) {
                return;
            }
            float fMax = Math.max(Armas.i * 1.5f, height * 0.05f);
            float f = height * 0.2f;
            this.o.set(fMax, fMax, width - fMax, height - fMax);
            if (this.u != height || this.v != this.g) {
                this.u = height;
                this.v = this.g;
                Paint paint = this.h;
                RectF rectF = this.o;
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, this.g ? new int[]{1207959551, 452984831, -1291187182} : new int[]{788529151, 234881023, -1727394798}, (float[]) null, Shader.TileMode.CLAMP));
            }
            canvas.drawRoundRect(this.o, f, f, this.h);
            this.j.setShader(null);
            this.j.setStrokeWidth(Math.max(1.0f, Armas.i * 0.8f));
            this.j.setColor(this.g ? 1090519039 : 654311423);
            RectF rectF2 = this.o;
            float f2 = rectF2.left + f;
            float f3 = Armas.i + rectF2.top;
            RectF rectF3 = this.o;
            canvas.drawLine(f2, f3, rectF3.right - f, Armas.i + rectF3.top, this.j);
            if (this.g) {
                float fSin = (float) Math.sin(this.q * 3.141592653589793d);
                this.i.setShader(null);
                this.i.setStrokeWidth(Armas.i * 5.0f);
                this.i.setColor((((int) (((fSin * fSin) * 50.0f) + 40.0f)) << 24) | 14277081);
                canvas.drawRoundRect(this.o, f, f, this.i);
                this.i.setStrokeWidth(Armas.i * 2.0f);
                this.i.setColor(-2500135);
                canvas.drawRoundRect(this.o, f, f, this.i);
                d(canvas, this.o, Math.min(width, height) * 0.22f);
                long jUptimeMillis = SystemClock.uptimeMillis() - this.r;
                float f4 = jUptimeMillis < 700 ? jUptimeMillis / 700.0f : this.q;
                if (f4 < 0.35f) {
                    RectF rectF4 = this.o;
                    float fWidth = (rectF4.left + ((rectF4.width() + height) * (f4 / 0.35f))) - (height * 0.5f);
                    this.j.setStyle(Paint.Style.FILL);
                    float f5 = height * 0.35f;
                    this.j.setShader(new LinearGradient(fWidth - f5, 0.0f, fWidth + f5, 0.0f, new int[]{ViewCompat.MEASURED_SIZE_MASK, 822083583, ViewCompat.MEASURED_SIZE_MASK}, (float[]) null, Shader.TileMode.CLAMP));
                    canvas.save();
                    this.w.reset();
                    this.w.addRoundRect(this.o, f, f, Path.Direction.CW);
                    canvas.clipPath(this.w);
                    canvas.drawRect(this.o, this.j);
                    canvas.restore();
                    this.j.setShader(null);
                    this.j.setStyle(Paint.Style.STROKE);
                }
            } else {
                this.i.setShader(null);
                this.i.setStrokeWidth(Math.max(1.0f, Armas.i * 1.1f));
                this.i.setColor(1725553113);
                canvas.drawRoundRect(this.o, f, f, this.i);
            }
            Bitmap bitmapW = Armas.w(getContext(), this.b);
            boolean z = this.a == 0 || this.b <= 15;
            if (this.g) {
                float fWidth2 = this.o.width() * 0.5f;
                float fHeight = this.o.height() * 0.78f;
                RectF rectF5 = this.p;
                RectF rectF6 = this.o;
                float fWidth3 = rectF6.left + (rectF6.width() * 0.05f);
                float f6 = fHeight / 2.0f;
                float fCenterY = this.o.centerY() - f6;
                RectF rectF7 = this.o;
                rectF5.set(fWidth3, fCenterY, rectF7.left + (rectF7.width() * 0.05f) + fWidth2, this.o.centerY() + f6);
            } else {
                float fMin = Math.min(this.o.width() * 0.78f, this.o.height() * (z ? 0.78f : 0.62f));
                RectF rectF8 = this.o;
                float fCenterY2 = z ? rectF8.centerY() : (rectF8.height() * 0.4f) + rectF8.top;
                float f7 = fMin / 2.0f;
                this.p.set(this.o.centerX() - f7, fCenterY2 - f7, this.o.centerX() + f7, fCenterY2 + f7);
            }
            if (bitmapW != null) {
                Armas.t(this.p, bitmapW.getWidth(), bitmapW.getHeight());
                this.k.setAlpha(this.g ? 255 : 205);
                canvas.drawBitmap(bitmapW, (Rect) null, this.p, this.k);
            }
            if (this.g) {
                RectF rectF9 = this.o;
                float fWidth4 = rectF9.right - (rectF9.width() * 0.07f);
                if (z) {
                    this.l.setTextAlign(Paint.Align.RIGHT);
                    this.l.setTextSize(this.o.height() * 0.5f);
                    this.l.setColor(-1);
                    canvas.drawText("∞", fWidth4, this.o.centerY() + (this.o.height() * 0.18f), this.l);
                } else {
                    String string = Integer.toString(Math.max(0, this.d - this.c));
                    Paint paint2 = this.m;
                    Paint.Align align = Paint.Align.RIGHT;
                    paint2.setTextAlign(align);
                    this.m.setTextSize(this.o.height() * 0.24f);
                    float fCenterY3 = this.o.centerY() + (this.o.height() * 0.12f);
                    canvas.drawText("/" + string, fWidth4, fCenterY3, this.m);
                    float fMeasureText = this.m.measureText("/" + string);
                    int i = this.e;
                    boolean z2 = i > 0 && this.c <= Math.max(1, i / 4);
                    this.l.setTextAlign(align);
                    this.l.setTextSize(this.o.height() * 0.42f);
                    this.l.setColor(z2 ? -19641 : -1);
                    canvas.drawText(Integer.toString(this.c), (fWidth4 - fMeasureText) - (Armas.i * 1.5f), fCenterY3, this.l);
                    this.m.setTextSize(this.o.height() * 0.15f);
                    this.m.setColor(this.c == 0 ? -6232 : -1711276033);
                    if (this.c == 0) {
                        str2 = "RECARREGAR";
                    } else {
                        str2 = "PENTE " + this.e;
                    }
                    RectF rectF10 = this.o;
                    canvas.drawText(str2, fWidth4, rectF10.bottom - (rectF10.height() * 0.12f), this.m);
                    this.m.setColor(-2501950);
                }
            } else if (!z) {
                this.l.setTextAlign(Paint.Align.CENTER);
                this.l.setTextSize(this.o.height() * 0.24f);
                this.l.setColor(-637534209);
                String str3 = this.c + "|" + Math.max(0, this.d - this.c);
                float fCenterX = this.o.centerX();
                RectF rectF11 = this.o;
                canvas.drawText(str3, fCenterX, rectF11.bottom - (rectF11.height() * 0.09f), this.l);
            }
            if (this.g && Armas.T(this.b)) {
                e(canvas, this.o, Armas.Y(this.b));
            }
            if (TecladoMouse.F()) {
                RectF rectF12 = this.o;
                if (this.a == 0) {
                    str = "soco";
                } else {
                    str = "arma" + this.f;
                }
                f(canvas, rectF12, ok.j(str));
            }
        }
    }

    public static void A() {
        try {
            File file = new File(e.getExternalFilesDir(null), "bc_hud_layout.json");
            if (file.isFile()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                int i2 = 0;
                while (i2 < length) {
                    try {
                        int i3 = fileInputStream.read(bArr, i2, length - i2);
                        if (i3 < 0) {
                            break;
                        } else {
                            i2 += i3;
                        }
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                }
                fileInputStream.close();
                JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArr, Key.STRING_CHARSET_NAME)).optJSONObject("hud");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("armas") : null;
                if (jSONObjectOptJSONObject2 == null) {
                    return;
                }
                F = (float) jSONObjectOptJSONObject2.optDouble("dx", 0.11800000071525574d);
                G = (float) jSONObjectOptJSONObject2.optDouble("dy", 0.04500000178813934d);
                H = (float) jSONObjectOptJSONObject2.optDouble("esc", 1.0d);
                I = (float) jSONObjectOptJSONObject2.optDouble("alfa", 1.0d);
            }
        } catch (Throwable th2) {
            Log.w("BCUI", "dock de armas: layout salvo: " + th2);
        }
    }

    public static void B(Activity activity) {
        if (f || activity == null) {
            return;
        }
        try {
            e = activity;
            i = activity.getResources().getDisplayMetrics().density;
            try {
                j = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
            } catch (Throwable unused) {
                j = Typeface.create("sans-serif-condensed", 1);
            }
            A();
            q();
            a aVar = new a(activity);
            k = aVar;
            N(aVar);
            k.setClickable(false);
            k.setClipChildren(false);
            LinearLayout linearLayout = new LinearLayout(activity);
            l = linearLayout;
            linearLayout.setOrientation(0);
            l.setGravity(80);
            l.setClipChildren(false);
            l.setClipToPadding(false);
            N(l);
            e eVar = new e(activity, true);
            n = eVar;
            l.addView(eVar, new LinearLayout.LayoutParams(1, 1));
            for (int i2 : d) {
                g gVar = new g(activity, i2);
                m[i2] = gVar;
                l.addView(gVar, new LinearLayout.LayoutParams(1, 1));
            }
            e eVar2 = new e(activity, false);
            o = eVar2;
            l.addView(eVar2, new LinearLayout.LayoutParams(1, 1));
            f fVar = new f(activity);
            p = fVar;
            l.addView(fVar, new LinearLayout.LayoutParams(1, 1));
            k.addView(l, new FrameLayout.LayoutParams(-2, -2, 85));
            k.setVisibility(8);
            activity.addContentView(k, new ViewGroup.LayoutParams(-1, -1));
            f = true;
            int i3 = activity.getResources().getDisplayMetrics().widthPixels;
            int i4 = activity.getResources().getDisplayMetrics().heightPixels;
            s = Math.max(i3, i4);
            t = Math.min(i3, i4);
            H();
            a.postDelayed(J, 800L);
            Log.i("BCUI", "dock de armas (Free Fire) ligado");
        } catch (Throwable th) {
            Log.e("BCUI", "dock de armas não ligou", th);
        }
    }

    public static void C(boolean z2) {
        FrameLayout frameLayout = k;
        if (frameLayout == null) {
            return;
        }
        if (!z2) {
            u = false;
            frameLayout.setVisibility(8);
            z();
            return;
        }
        frameLayout.setVisibility(8);
        int[] iArr = d;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            boolean z3 = true;
            if (i2 >= length) {
                break;
            }
            int i3 = iArr[i2];
            g gVar = m[i3];
            if (i3 != 0 && !R(i3)) {
                z3 = false;
            }
            D(gVar, z3);
            i2++;
        }
        g gVar2 = m[0];
        if (gVar2 != null) {
            gVar2.g(0, 0, 0, 0, true, 0);
        }
        D(n, true);
        n.c(16, 3, false);
        D(o, true);
        D(p, true);
        J();
    }

    public static void D(View view, boolean z2) {
        int i2 = z2 ? 0 : 8;
        if (view == null || view.getVisibility() == i2) {
            return;
        }
        view.setVisibility(i2);
    }

    public static int E() {
        int i2 = C;
        return i2 >= 0 ? i2 : w;
    }

    public static String F(int i2) {
        if (i2 < 0 || i2 > 12) {
            return "";
        }
        int i3 = i2 == 0 ? 0 : y[i2];
        if (i3 >= 0) {
            String[] strArr = L;
            if (i3 < strArr.length && !strArr[i3].isEmpty()) {
                return strArr[i3];
            }
        }
        return "ARMA " + i3;
    }

    public static void G() {
        C = -1;
        E = 0;
    }

    public static void H() {
        LinearLayout linearLayout = l;
        if (linearLayout == null || s <= 0 || t <= 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.rightMargin = Math.round(s * F);
        layoutParams.bottomMargin = Math.round(t * G);
        l.setLayoutParams(layoutParams);
        l.setAlpha(I);
        J();
    }

    public static boolean I(int i2) {
        int i3;
        return i2 > 1 && i2 <= 12 && y[i2] > 15 && (i3 = B[i2]) > 0 && z[i2] * 4 <= i3;
    }

    public static void J() {
        if (l == null) {
            return;
        }
        int iZ = Z();
        float f2 = iZ;
        int iRound = Math.round(0.1f * f2);
        int iE = E();
        int[] iArr = d;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr[i2];
            g gVar = m[i3];
            boolean z2 = i3 == iE;
            P(gVar, Math.round((z2 ? 2.05f : 1.22f) * f2), z2 ? iZ : Math.round(0.8f * f2), iRound);
        }
        int iRound2 = Math.round(f2 * 0.8f);
        P(n, iRound2, iRound2, iRound);
        P(o, iRound2, iRound2, iRound);
        f fVar = p;
        if (fVar != null) {
            P(fVar, iRound2, iRound2, iRound);
        }
    }

    public static boolean K() {
        if (!u) {
            return false;
        }
        try {
            if (!nRecarregar()) {
                return true;
            }
            o.d();
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static RectF L() {
        LinearLayout linearLayout = l;
        if (linearLayout == null || linearLayout.getWidth() == 0) {
            return null;
        }
        return new RectF(l.getLeft(), l.getTop(), l.getRight(), l.getBottom());
    }

    public static boolean M() {
        f fVar;
        if (!u || (fVar = p) == null || fVar.getVisibility() != 0) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - q < 1500) {
            return true;
        }
        try {
            if (nRolar() >= 0) {
                q = jUptimeMillis;
                p.b();
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    public static void N(View view) {
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
        try {
            view.setDefaultFocusHighlightEnabled(false);
        } catch (Throwable unused) {
        }
    }

    public static int O() {
        return E();
    }

    public static void P(View view, int i2, int i3, int i4) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams.width == i2 && layoutParams.height == i3 && layoutParams.leftMargin == i4) {
            return;
        }
        layoutParams.width = i2;
        layoutParams.height = i3;
        layoutParams.leftMargin = i4;
        view.setLayoutParams(layoutParams);
    }

    public static boolean Q(int i2) {
        if (!u) {
            return false;
        }
        if (i2 == 0) {
            u(0);
            return true;
        }
        int i3 = 0;
        for (int i4 : d) {
            if (i4 != 0 && R(i4) && (i3 = i3 + 1) == i2) {
                u(i4);
                return true;
            }
        }
        return true;
    }

    public static boolean R(int i2) {
        if (i2 == 0) {
            return true;
        }
        int i3 = y[i2];
        if (i3 <= 0) {
            return false;
        }
        return i3 <= 15 || A[i2] > 0;
    }

    public static boolean S(int i2) {
        return i2 >= 0 && i2 <= 12 && R(i2);
    }

    public static boolean T(int i2) {
        return i2 == 30 || i2 == 31;
    }

    public static String U(int i2) {
        if (i2 < 0 || i2 > 12) {
            return "";
        }
        int i3 = i2 == 0 ? 0 : y[i2];
        String strF = F(i2);
        if (i3 <= 15) {
            return strF + "  ∞";
        }
        if (i2 == 8) {
            return strF + "  x" + A[i2];
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strF);
        sb.append("  ");
        int[] iArr = z;
        sb.append(iArr[i2]);
        sb.append("/");
        sb.append(Math.max(0, A[i2] - iArr[i2]));
        return sb.toString();
    }

    public static int V(int i2) {
        if (i2 < 0 || i2 > 12) {
            return 0;
        }
        return y[i2];
    }

    public static void W(View view, Runnable runnable) {
        view.setOnTouchListener(new d(runnable));
    }

    public static void X(View view, Runnable runnable) {
        view.setOnTouchListener(new c(runnable));
    }

    public static boolean Y(int i2) {
        return ((i2 == 30 ? 1 : 2) & b) != 0;
    }

    public static int Z() {
        float f2 = t * 0.105f * H;
        float f3 = i;
        return Math.round(Math.max(30.0f * f3, Math.min(f3 * 84.0f, f2)));
    }

    public static void a0(boolean z2) {
        h = z2;
    }

    public static native boolean nEscolher(int i2);

    public static native int nLer(int[] iArr);

    public static native void nModoTiro(int i2);

    public static native boolean nRecarregar();

    public static native int nRolar();

    public static void o(int i2) {
        if (T(i2)) {
            b ^= i2 == 30 ? 1 : 2;
            c = SystemClock.uptimeMillis();
            try {
                e.getSharedPreferences("bc_armas", 0).edit().putInt("tiro_unico", b).apply();
                nModoTiro(b);
            } catch (Throwable th) {
                Log.w("BCUI", "modo de tiro", th);
            }
            try {
                com.blackcity.ui.g.m0(Y(i2) ? "Tiro ÚNICO: um disparo por toque" : "Tiro AUTOMÁTICO: segure pra rajada", 0);
            } catch (Throwable unused) {
            }
            if (u) {
                p();
            }
        }
    }

    public static void p() {
        int iE = E();
        int[] iArr = d;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            int i4 = iArr[i2];
            g gVar = m[i4];
            boolean zR = R(i4);
            D(gVar, zR);
            if (zR) {
                i3++;
                gVar.g(y[i4], z[i4], A[i4], B[i4], i4 == iE, i4 == 0 ? 0 : i3);
            }
            i2++;
        }
        g gVar2 = m[0];
        if (gVar2 != null) {
            gVar2.f = 0;
        }
        boolean zR2 = R(8);
        D(n, zR2);
        if (zR2) {
            n.c(y[8], A[8], iE == 8);
        }
        if (iE < 0 || iE > 12) {
            iE = 0;
        }
        int[] iArr2 = B;
        boolean z2 = iArr2[iE] > 1 && y[iE] > 15;
        D(o, z2);
        if (z2) {
            e eVar = o;
            int i5 = z[iE];
            eVar.e = i5 < iArr2[iE] && A[iE] > i5;
            eVar.e((8 & x) != 0);
            o.invalidate();
        }
        f fVar = p;
        int i6 = y[iE];
        D(fVar, i6 >= 22 && i6 <= 34);
        for (int i7 : d) {
            g[] gVarArr = m;
            if (gVarArr[i7].getVisibility() == 0) {
                gVarArr[i7].invalidate();
            }
        }
        J();
    }

    public static void q() {
        try {
            int i2 = e.getSharedPreferences("bc_armas", 0).getInt("tiro_unico", 0) & 3;
            b = i2;
            nModoTiro(i2);
        } catch (Throwable th) {
            Log.w("BCUI", "modo de tiro", th);
        }
    }

    public static boolean r(int i2) {
        if (!u) {
            return false;
        }
        int[] iArr = new int[14];
        int i3 = 0;
        for (int i4 : d) {
            if (i4 == 0 && R(8)) {
                iArr[i3] = 8;
                i3++;
            }
            if (R(i4)) {
                iArr[i3] = i4;
                i3++;
            }
        }
        if (i3 <= 1) {
            return true;
        }
        int iE = E();
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            if (iArr[i6] == iE) {
                i5 = i6;
            }
        }
        u(iArr[(((i5 + (i2 > 0 ? 1 : -1)) % i3) + i3) % i3]);
        return true;
    }

    public static void s(float f2, float f3, float f4, float f5) {
        F = Math.max(0.0f, Math.min(0.95f, f2));
        G = Math.max(0.0f, Math.min(0.9f, f3));
        H = Math.max(0.6f, Math.min(1.6f, f4));
        I = Math.max(0.15f, Math.min(1.0f, f5));
        H();
    }

    public static void t(RectF rectF, int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        float f2 = i2;
        float f3 = i3;
        float fMin = Math.min(rectF.width() / f2, rectF.height() / f3);
        float f4 = f2 * fMin;
        float f5 = f3 * fMin;
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float f6 = f4 / 2.0f;
        float f7 = f5 / 2.0f;
        rectF.set(fCenterX - f6, fCenterY - f7, fCenterX + f6, fCenterY + f7);
    }

    public static void u(int i2) {
        if (i2 < 0 || i2 > 12 || !R(i2)) {
            return;
        }
        if (i2 != 8 && E() != 8) {
            E = i2;
        }
        try {
            if (nEscolher(i2)) {
                C = i2;
                D = SystemClock.uptimeMillis();
                if (u) {
                    p();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean v() {
        if (!u || !R(8)) {
            return u;
        }
        if (E() == 8) {
            u(R(E) ? E : 0);
            return true;
        }
        u(8);
        return true;
    }

    public static Bitmap w(Context context, int i2) {
        if (i2 < 0 || i2 >= K.length) {
            i2 = 0;
        }
        Bitmap bitmap = K[i2];
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap bitmapDecodeStream = null;
        try {
            File file = new File(context.getExternalFilesDir(null), "bc_hud/armas/" + i2 + ".png");
            if (file.isFile()) {
                bitmapDecodeStream = BitmapFactory.decodeFile(file.getPath());
            }
        } catch (Throwable unused) {
        }
        if (bitmapDecodeStream == null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("bc_hud/armas/" + i2 + ".png");
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                    inputStreamOpen.close();
                } catch (Throwable th) {
                    inputStreamOpen.close();
                    throw th;
                }
            } catch (Throwable unused2) {
            }
        }
        K[i2] = bitmapDecodeStream;
        return bitmapDecodeStream;
    }

    public static float[] x() {
        return new float[]{F, G, H, I};
    }

    public static JSONObject y() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("dx", F);
            jSONObject.put("dy", G);
            jSONObject.put("esc", H);
            jSONObject.put("alfa", I);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void z() {
        boolean z2;
        if (f && !HudEditor.b()) {
            if (g) {
                try {
                } catch (Throwable th) {
                    g = false;
                    Log.w("BCUI", "dock de armas sem a ponte nativa: " + th);
                }
                z2 = nLer(r) >= 0;
            }
            int i2 = z2 ? r[0] : -1;
            x = z2 ? r[1] : 0;
            boolean z3 = i2 != w;
            w = i2;
            int i3 = 0;
            for (int i4 = 0; i4 < 13; i4++) {
                int i5 = i4 * 5;
                int i6 = z2 ? r[i5 + 4] : 0;
                int i7 = z2 ? r[i5 + 5] : 0;
                int i8 = z2 ? r[i5 + 6] : 0;
                int i9 = z2 ? r[i5 + 7] : 0;
                int[] iArr = y;
                if (i6 != iArr[i4] || i7 != z[i4] || i8 != A[i4] || i9 != B[i4]) {
                    z3 = true;
                }
                iArr[i4] = i6;
                z[i4] = i7;
                A[i4] = i8;
                B[i4] = i9;
                if (i4 != 0 && R(i4)) {
                    i3++;
                }
            }
            boolean zF = TecladoMouse.F();
            if (zF != v) {
                v = zF;
                z3 = true;
            }
            int i10 = C;
            if (i10 >= 0 && (i10 == w || SystemClock.uptimeMillis() - D > 900)) {
                C = -1;
                z3 = true;
            }
            int i11 = x;
            boolean z4 = z2 && ((i11 & 4) != 0) && w >= 0 && i3 > 0 && !((i11 & 1) != 0) && !((i11 & 2) != 0) && h && !Ponte.N();
            if (z4 != u) {
                u = z4;
                FrameLayout frameLayout = k;
                if (z4) {
                }
                frameLayout.setVisibility(8);
                z3 = true;
            }
            if (z4 && z3) {
                p();
            } else if (z4) {
                boolean z5 = (x & 8) != 0;
                e eVar = o;
                if (z5 != eVar.f) {
                    eVar.e(z5);
                }
            }
            AmmoBridge.tick();
        }
    }
}
