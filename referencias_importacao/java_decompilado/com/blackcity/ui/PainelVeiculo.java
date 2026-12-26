package com.blackcity.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import bc.xh;
import com.sampmobilerp.game.SAMP;
import com.sampmobilerp.game.ui.UI;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
abstract class PainelVeiculo {
    public static float A;
    public static float B;
    public static long D;
    public static boolean E;
    public static boolean F;
    public static boolean G;
    public static boolean H;
    public static boolean I;
    public static boolean J;
    public static boolean K;
    public static boolean L;
    public static boolean N;
    public static boolean P;
    public static long Q;
    public static long R;
    public static long S;
    public static int T;
    public static int U;
    public static Activity d;
    public static g e;
    public static FrameLayout.LayoutParams f;
    public static float f0;
    public static float g0;
    public static float h0;
    public static float i0;
    public static f n;
    public static float y;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final int[] b = {280, 240, 60, 500, 300, 160, 200, 90};
    public static final float[] c = {0.0f, 0.0f, 25.0f, 55.0f, 90.0f, 130.0f, 180.0f};
    public static final String[] g = {"cel_farol.png", "cel_motor.png", "cel_tranca.png", "cel_mais.png", "cel_nitro.png"};
    public static final String[] h = {"FAROL", "MOTOR", "TRANCA", "MAIS", "NITRO"};
    public static final int[] i = {-6496, -2500135, -2500135, -2500135, -9447169};
    public static final String[] j = {"/farol", "/motor", "/trancar", null, null};
    public static final d[] k = new d[5];
    public static float l = 1.0f;
    public static final e[] m = new e[2];
    public static int o = -1;
    public static int p = -1;
    public static int q = -1;
    public static int r = -1;
    public static int s = -1;
    public static int t = -999;
    public static int u = -999;
    public static int v = -999;
    public static int w = -1;
    public static float x = Float.NaN;
    public static float z = 100.0f;
    public static int C = -1;
    public static int M = -1;
    public static final float[] O = new float[20];
    public static int V = 0;
    public static int W = -1;
    public static int X = -1;
    public static int Y = -1;
    public static int Z = -1;
    public static int a0 = -1;
    public static int b0 = -1;
    public static int c0 = 1;
    public static int d0 = -1;
    public static String e0 = "";
    public static int j0 = -1;
    public static int k0 = -2;
    public static final Runnable l0 = new a();
    public static final Runnable m0 = new b();
    public static final Choreographer.FrameCallback n0 = new c();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (PainelVeiculo.n != null) {
                PainelVeiculo.n.b();
            }
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (PainelVeiculo.F && PainelVeiculo.E) {
                try {
                    PainelVeiculo.b0();
                    if (PainelVeiculo.J && PainelVeiculo.G && !PainelVeiculo.H) {
                        PainelVeiculo.g0();
                    }
                } catch (Throwable th) {
                    Log.w("BCUI", "painel sonda: " + th);
                }
                if (PainelVeiculo.H) {
                    return;
                }
                PainelVeiculo.a.postDelayed(this, 200L);
            }
        }
    }

    public class c implements Choreographer.FrameCallback {
        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            if (PainelVeiculo.H) {
                try {
                    PainelVeiculo.t0(j / 1000000);
                } catch (Throwable th) {
                    Log.w("BCUI", "painel quadro: " + th);
                }
                if (PainelVeiculo.H) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        }
    }

    public static final class d extends View {
        public final int a;
        public final Paint b;
        public final Paint c;
        public final Paint d;
        public final Paint e;
        public final Paint f;
        public Bitmap g;
        public Bitmap h;
        public final RectF i;
        public final RectF j;
        public boolean k;
        public boolean l;
        public float m;
        public float n;
        public final float o;

        public d(Context context, int i) {
            super(context);
            this.b = new Paint(1);
            Paint paint = new Paint(1);
            this.c = paint;
            this.d = new Paint(1);
            Paint paint2 = new Paint(1);
            this.e = paint2;
            this.f = new Paint(3);
            this.i = new RectF();
            this.j = new RectF();
            this.a = i;
            this.o = context.getResources().getDisplayMetrics().density;
            setFocusable(false);
            setFocusableInTouchMode(false);
            setClickable(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setTextAlign(Paint.Align.CENTER);
            try {
                paint2.setTypeface(Typeface.createFromAsset(context.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf"));
            } catch (Throwable unused) {
                this.e.setFakeBoldText(true);
            }
            this.g = PainelVeiculo.S(context, PainelVeiculo.g[i]);
            if (i == 2) {
                this.h = PainelVeiculo.S(context, "cel_aberto.png");
            }
        }

        public void a(boolean z, float f) {
            if (z != this.k) {
                this.k = z;
                this.n = 1.0f;
            }
            boolean z2 = this.l;
            float f2 = z2 ? 1.0f : 0.0f;
            float f3 = this.m;
            this.m = f3 + ((f2 - f3) * Math.min(1.0f, f / (z2 ? 0.08f : 0.25f)));
            this.n = Math.max(0.0f, this.n - (f * 4.0f));
            invalidate();
        }

        public void b() {
            if (this.l && this.a == 4) {
                PainelVeiculo.j0(false);
            }
            this.l = false;
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            Bitmap bitmap;
            float f;
            float f2;
            float f3;
            float f4;
            float width = getWidth();
            float f5 = width / 2.0f;
            if (width <= 0.0f) {
                return;
            }
            int i = PainelVeiculo.i[this.a];
            float f6 = ((this.n * 0.08f) + 1.0f) - (this.m * 0.06f);
            canvas.save();
            canvas.scale(f6, f6, f5, f5);
            Paint paint = this.b;
            int[] iArr = new int[2];
            boolean z = this.k;
            iArr[0] = z ? -1944313814 : 1797005354;
            iArr[1] = z ? -1945367020 : 1795952148;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, width, iArr, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawCircle(f5, f5, f5 - 1.0f, this.b);
            this.c.setStrokeWidth(Math.max(1.0f, this.o * 1.2f));
            this.c.setColor(this.k ? -1929379841 : 872415231);
            canvas.drawCircle(f5, f5, f5 - (this.o * 1.5f), this.c);
            if (this.a != 2 || this.k || (bitmap = this.h) == null) {
                bitmap = this.g;
            }
            if (bitmap != null) {
                float f7 = (0.56f * width) / 2.0f;
                float f8 = f5 - f7;
                float f9 = 0.02f * width;
                float f10 = f7 + f5;
                this.i.set(f8, f8 - f9, f10, f10 - f9);
                if (this.k) {
                    Paint paint2 = this.f;
                    int i2 = this.a;
                    paint2.setColorFilter(new PorterDuffColorFilter((i2 == 3 || i2 == 4) ? i : PainelVeiculo.V(i2, true), PorterDuff.Mode.SRC_IN));
                    this.f.setAlpha(89);
                    RectF rectF = this.j;
                    RectF rectF2 = this.i;
                    float f11 = rectF2.left;
                    float f12 = this.o;
                    rectF.set(f11 - (f12 * 2.0f), rectF2.top - (f12 * 2.0f), rectF2.right + (f12 * 2.0f), rectF2.bottom + (f12 * 2.0f));
                    canvas.drawBitmap(bitmap, (Rect) null, this.j, this.f);
                }
                this.f.setColorFilter(null);
                this.f.setAlpha(this.k ? 255 : 140);
                canvas.drawBitmap(bitmap, (Rect) null, this.i, this.f);
            }
            float fMax = Math.max(2.0f, 0.045f * width);
            float f13 = (0.31f * width) + f5;
            this.d.setColor(PainelVeiculo.V(this.a, this.k));
            float f14 = (0.34f * width) / 2.0f;
            this.i.set(f5 - f14, f13, f14 + f5, f13 + fMax);
            float f15 = fMax / 2.0f;
            canvas.drawRoundRect(this.i, f15, f15, this.d);
            if (this.a != 4 || this.k) {
                f = f5;
                f2 = width;
                f3 = 1.0f;
                f4 = 0.0f;
            } else {
                float f16 = PainelVeiculo.l;
                this.c.setStrokeWidth(Math.max(1.5f, this.o * 2.2f));
                float f17 = 0.12f * f5;
                float f18 = width - f17;
                this.j.set(f17, f17, f18, f18);
                if (f16 < 0.0f) {
                    this.c.setColor(i);
                    f3 = 1.0f;
                    f4 = 0.0f;
                    f = f5;
                    f2 = width;
                    canvas.drawArc(this.j, (((SystemClock.uptimeMillis() % 700) / 700.0f) * 360.0f) - 90.0f, 250.0f, false, this.c);
                } else {
                    f4 = 0.0f;
                    f = f5;
                    f2 = width;
                    f3 = 1.0f;
                    this.c.setColor(-19366);
                    canvas.drawArc(this.j, -90.0f, Math.max(0.0f, Math.min(1.0f, f16)) * 360.0f, false, this.c);
                }
            }
            if (this.m > 0.01f) {
                this.c.setColor(-6496);
                this.c.setStrokeWidth(Math.max(f3, this.o * 1.9f));
                this.c.setAlpha((int) (this.m * 255.0f));
                canvas.drawCircle(f, f, f * 0.92f, this.c);
                this.c.setAlpha(255);
            }
            canvas.restore();
            this.e.setTextSize(f2 * 0.205f);
            this.e.setColor(-521408780);
            this.e.setShadowLayer(3.0f, f4, f3, -654311424);
            canvas.drawText(PainelVeiculo.h[this.a], f, (f2 * 0.27f) + f2, this.e);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int i;
            float width = getWidth() / 2.0f;
            float x = motionEvent.getX() - width;
            float y = motionEvent.getY() - width;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if ((x * x) + (y * y) > width * width * 1.2f) {
                    return false;
                }
                this.l = true;
                if (this.a == 4) {
                    PainelVeiculo.j0(true);
                }
                invalidate();
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 3) {
                    return this.l;
                }
                if (this.l && this.a == 4) {
                    PainelVeiculo.j0(false);
                }
                this.l = false;
                return true;
            }
            if (this.l && (i = this.a) != 4) {
                PainelVeiculo.U(i);
            }
            if (this.l && this.a == 4) {
                PainelVeiculo.j0(false);
            }
            this.l = false;
            return true;
        }
    }

    public static final class e extends View {
        public final Paint a;
        public final Paint b;
        public final RectF c;

        public e(Context context) {
            super(context);
            this.a = new Paint(1);
            Paint paint = new Paint(1);
            this.b = paint;
            this.c = new RectF();
            setFocusable(false);
            setFocusableInTouchMode(false);
            setClickable(false);
            paint.setStyle(Paint.Style.STROKE);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            if (width <= 0.0f) {
                return;
            }
            this.c.set(0.5f, 0.5f, width - 0.5f, height - 0.5f);
            this.a.setColor(772278798);
            float f = height / 2.0f;
            canvas.drawRoundRect(this.c, f, f, this.a);
            this.b.setStrokeWidth(1.0f);
            this.b.setColor(452984831);
            canvas.drawRoundRect(this.c, f, f, this.b);
        }
    }

    public static final class f extends View {
        public static final String[] n = {"capo", "malas", "estrobo", "neon", "desvirar"};
        public static final String[] o = {"CAPÔ", "PORTA-MALAS", "PISCA-FAROL", "NEON", "DESVIRAR"};
        public static final String[] p = {"cel_capo.png", "cel_malas.png", "cel_pisca.png", "cel_neon.png", "cel_desvirar.png"};
        public final Bitmap[] a;
        public final Paint b;
        public final Paint c;
        public final Paint d;
        public final Paint e;
        public final Paint f;
        public final Paint g;
        public final RectF h;
        public final int[] i;
        public int j;
        public int k;
        public int l;
        public float m;

        public class a extends AnimatorListenerAdapter {
            public a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                f.this.setVisibility(8);
            }
        }

        public f(Context context) {
            super(context);
            String[] strArr = n;
            this.a = new Bitmap[strArr.length];
            this.b = new Paint(1);
            Paint paint = new Paint(1);
            this.c = paint;
            Paint paint2 = new Paint(1);
            this.d = paint2;
            this.e = new Paint(3);
            this.f = new Paint(1);
            this.g = new Paint();
            this.h = new RectF();
            this.i = new int[strArr.length];
            this.k = 1;
            this.l = -1;
            this.m = 1.0f;
            setFocusable(false);
            setFocusableInTouchMode(false);
            setClickable(true);
            paint.setStyle(Paint.Style.STROKE);
            try {
                paint2.setTypeface(Typeface.createFromAsset(context.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf"));
            } catch (Throwable unused) {
                this.d.setFakeBoldText(true);
            }
            for (int i = 0; i < n.length; i++) {
                this.a[i] = PainelVeiculo.S(context, p[i]);
            }
        }

        public void a() {
            f();
            if (this.j == 0) {
                return;
            }
            setPivotX(getWidth() * 0.9f);
            setPivotY(getHeight());
            setAlpha(0.0f);
            setScaleX(0.92f);
            setScaleY(0.92f);
            setVisibility(0);
            animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(null).start();
        }

        public void b() {
            PainelVeiculo.a.removeCallbacks(PainelVeiculo.l0);
            if (getVisibility() != 0) {
                return;
            }
            animate().alpha(0.0f).setDuration(140L).setListener(new a()).start();
        }

        public final boolean c(int i) {
            return i != 0 ? i != 1 ? i != 2 ? i == 3 && PainelVeiculo.r == 1 : PainelVeiculo.q == 1 : PainelVeiculo.p == 1 : PainelVeiculo.o == 1;
        }

        public final int d(float f) {
            int height = getHeight();
            int i = this.j;
            int i2 = this.k;
            int iFloor = (int) Math.floor((f - ((height - (i * i2)) - (this.m * 0.01f))) / i2);
            if (iFloor < 0 || iFloor >= this.j) {
                return -1;
            }
            return iFloor;
        }

        public void e(int i, float f) {
            this.k = Math.max(1, i);
            this.m = f;
        }

        public final void f() {
            this.j = 0;
            boolean z = PainelVeiculo.V == 0;
            for (int i = 0; i < n.length; i++) {
                if (((i != 0 && i != 1) || z) && ((i != 3 || (PainelVeiculo.r >= 0 && PainelVeiculo.s == 1)) && (i != 2 || z || PainelVeiculo.V == 1))) {
                    int[] iArr = this.i;
                    int i2 = this.j;
                    this.j = i2 + 1;
                    iArr[i2] = i;
                }
            }
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            if (this.j == 0) {
                f();
            }
            float width = getWidth();
            float f = this.m;
            float f2 = f * 0.02f;
            float height = getHeight() - ((this.j * this.k) + f2);
            if (width <= 0.0f || this.j == 0) {
                return;
            }
            this.h.set(0.5f, height + 0.5f, width - 0.5f, getHeight() - 0.5f);
            this.b.setColor(-1643377132);
            float f3 = 0.022f * f;
            canvas.drawRoundRect(this.h, f3, f3, this.b);
            this.c.setStrokeWidth(1.2f);
            this.c.setColor(872415231);
            canvas.drawRoundRect(this.h, f3, f3, this.c);
            this.d.setTextSize(0.019f * f);
            float f4 = 1.0f;
            this.d.setShadowLayer(2.0f, 0.0f, 1.0f, -1291845632);
            int i = 0;
            while (i < this.j) {
                int i2 = this.i[i];
                float f5 = (0.01f * f) + height + (this.k * i);
                if (i > 0) {
                    this.g.setColor(402653183);
                    canvas.drawRect(f2, f5, width - f2, f5 + f4, this.g);
                }
                if (i == this.l) {
                    this.g.setColor(536870911);
                    canvas.drawRect(2.0f, f5, width - 2.0f, f5 + this.k, this.g);
                }
                boolean zC = c(i2);
                float f6 = this.k * 0.62f;
                if (this.a[i2] != null) {
                    this.e.setAlpha(zC ? 255 : 191);
                    RectF rectF = this.h;
                    float f7 = f * 0.018f;
                    int i3 = this.k;
                    rectF.set(f7, f5 + ((i3 - f6) / 2.0f), f7 + f6, f5 + ((i3 + f6) / 2.0f));
                    canvas.drawBitmap(this.a[i2], (Rect) null, this.h, this.e);
                }
                this.d.setColor(-336530697);
                canvas.drawText(o[i2], (0.018f * f) + f6 + (0.014f * f), f5 + (this.k / 2.0f) + (0.0068f * f), this.d);
                if (i2 != 4) {
                    this.f.setColor(zC ? -13311366 : -46518);
                    canvas.drawCircle(width - (0.028f * f), f5 + (this.k / 2.0f), 0.0075f * f, this.f);
                }
                i++;
                f4 = 1.0f;
            }
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                int iD = d(motionEvent.getY());
                this.l = iD;
                if (iD < 0) {
                    return false;
                }
                invalidate();
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 3) {
                    return this.l >= 0;
                }
                this.l = -1;
                invalidate();
                return true;
            }
            if (this.l >= 0 && d(motionEvent.getY()) == this.l) {
                PainelVeiculo.Y("/carrobt " + n[this.i[this.l]]);
                PainelVeiculo.a.removeCallbacks(PainelVeiculo.l0);
                PainelVeiculo.a.postDelayed(PainelVeiculo.l0, 4000L);
            }
            this.l = -1;
            invalidate();
            return true;
        }
    }

    public static final class g extends View {
        public float a;
        public float b;
        public float c;
        public final Typeface d;
        public final Paint e;
        public final Paint f;
        public final Paint g;
        public final RectF h;
        public final Path i;
        public final HashMap j;

        public g(Context context) {
            Typeface typefaceCreate;
            super(context);
            this.e = new Paint(1);
            this.f = new Paint(1);
            this.g = new Paint(1);
            this.h = new RectF();
            this.i = new Path();
            this.j = new HashMap();
            try {
                typefaceCreate = Typeface.createFromAsset(context.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
            } catch (Throwable unused) {
                typefaceCreate = Typeface.create("sans-serif-condensed", 1);
            }
            this.d = typefaceCreate;
            this.f.setStyle(Paint.Style.STROKE);
            this.f.setStrokeCap(Paint.Cap.ROUND);
            this.f.setStrokeJoin(Paint.Join.ROUND);
            this.g.setTypeface(typefaceCreate);
            this.g.setTextAlign(Paint.Align.CENTER);
            this.g.setFakeBoldText(true);
            setFocusable(false);
            setFocusableInTouchMode(false);
            setClickable(false);
        }

        public final void a(Canvas canvas, float f, float f2, float f3, float f4, int i, float f5) {
            RectF rectF = this.h;
            float f6 = this.a;
            float f7 = this.c;
            rectF.set((f6 / 2.0f) - f, (f7 * 1.85f) - f, (f6 / 2.0f) + f, (f7 * 1.85f) + f);
            this.f.setStrokeCap(Paint.Cap.ROUND);
            this.f.setColor(i);
            this.f.setStrokeWidth(3.2f * f4);
            this.f.setAlpha(Math.round(34.0f * f5));
            canvas.drawArc(this.h, f2, f3, false, this.f);
            this.f.setStrokeWidth(1.9f * f4);
            this.f.setAlpha(Math.round(64.0f * f5));
            canvas.drawArc(this.h, f2, f3, false, this.f);
            this.f.setStrokeWidth(f4);
            this.f.setAlpha(Math.round(f5 * 255.0f));
            canvas.drawArc(this.h, f2, f3, false, this.f);
            this.f.setAlpha(255);
        }

        public final void b(Canvas canvas, float f, float f2) {
            float f3 = this.c;
            float f4 = f3 * 2.4f;
            float f5 = f3 * 0.9f;
            float f6 = f4 / 2.0f;
            float f7 = f5 / 2.0f;
            this.h.set(f - f6, f2 - f7, f6 + f, f2 + f7);
            this.e.setColor(-1509027816);
            canvas.drawRoundRect(this.h, f7, f7, this.e);
            this.f.setStrokeWidth(Math.max(1.0f, this.c * 0.016f));
            this.f.setColor(-1930637696);
            canvas.drawRoundRect(this.h, f7, f7, this.f);
            g(canvas, String.valueOf(Math.round(Math.max(0.0f, Math.min(1.0f, PainelVeiculo.f0)) * PainelVeiculo.b[2])), f - (f4 * 0.08f), f2, f5 * 0.62f, -1);
            g(canvas, "KM/H", f + (f4 * 0.26f), f2 + (0.08f * f5), f5 * 0.24f, -6496);
        }

        public final void c(Canvas canvas, float f, float f2, float f3) {
            canvas.save();
            this.i.reset();
            this.i.addCircle(f, f2, f3, Path.Direction.CW);
            canvas.clipPath(this.i);
            canvas.rotate(-PainelVeiculo.o0(), f, f2);
            float fMax = ((Math.max(-60, Math.min(60, PainelVeiculo.R())) / 60.0f) * f3) + f2;
            this.e.setColor(1497004232);
            float f4 = f3 * 2.0f;
            float f5 = f - f4;
            float f6 = f + f4;
            canvas.drawRect(f5, f2 - f4, f6, fMax, this.e);
            this.e.setColor(1501189424);
            canvas.drawRect(f5, fMax, f6, f2 + f4, this.e);
            this.f.setColor(-1275068417);
            this.f.setStrokeWidth(Math.max(1.0f, f3 * 0.02f));
            canvas.drawLine(f5, fMax, f6, fMax, this.f);
            canvas.restore();
        }

        public final void d(Canvas canvas, float f, float f2, float f3) {
            float f4 = f3 * 0.3f;
            float f5 = (2.2f * f3) / 2.0f;
            float f6 = f4 / 2.0f;
            this.h.set(f - f5, f2 - f6, f + f5, f2 + f6);
            this.e.setColor(-1727131624);
            canvas.drawRoundRect(this.h, f6, f6, this.e);
            this.f.setStrokeWidth(Math.max(1.0f, 0.014f * f3));
            this.f.setColor(-2131964288);
            canvas.drawRoundRect(this.h, f6, f6, this.f);
            String[] strArr = {"N", "NE", "L", "SE", ExifInterface.LATITUDE_SOUTH, "SO", "O", "NO"};
            canvas.save();
            canvas.clipRect(this.h);
            for (int i = -2; i <= 10; i++) {
                float fP0 = (i * 45.0f) - PainelVeiculo.p0();
                while (fP0 > 180.0f) {
                    fP0 -= 360.0f;
                }
                while (fP0 < -180.0f) {
                    fP0 += 360.0f;
                }
                if (Math.abs(fP0) <= 90.0f) {
                    g(canvas, strArr[((i % 8) + 8) % 8], f + ((fP0 / 90.0f) * f5), f2, f4 * 0.55f, Math.abs(fP0) < 12.0f ? -6496 : -1275068417);
                }
            }
            canvas.restore();
            this.f.setColor(-6496);
            this.f.setStrokeWidth(Math.max(1.5f, 0.02f * f3));
            canvas.drawLine(f, f2 - (0.62f * f4), f, f2 - (0.4f * f4), this.f);
            g(canvas, (((PainelVeiculo.p0() % 360) + 360) % 360) + "°", f, f2 + (0.95f * f4), f4 * 0.48f, -6496);
        }

        public void e(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.j.clear();
        }

        public final void f(Canvas canvas, String str, float f, float f2, float f3, int i) {
            Path pathE0 = (Path) this.j.get(str + "|" + f3);
            if (pathE0 == null) {
                pathE0 = PainelVeiculo.e0(str, f3);
                this.j.put(str + "|" + f3, pathE0);
            }
            canvas.save();
            canvas.translate(f, f2);
            this.f.setStrokeWidth(0.3f * f3);
            this.f.setColor(-1728053248);
            canvas.drawPath(pathE0, this.f);
            this.f.setStrokeWidth(f3 * 0.16f);
            this.f.setColor(i);
            canvas.drawPath(pathE0, this.f);
            canvas.restore();
        }

        public final void g(Canvas canvas, String str, float f, float f2, float f3, int i) {
            this.g.setTextSize(f3);
            this.g.setColor(i);
            canvas.drawText(str, f, f2 - ((this.g.ascent() + this.g.descent()) / 2.0f), this.g);
        }

        public final void h(Canvas canvas, float f, float f2, float f3, float f4) {
            RectF rectF = this.h;
            float f5 = this.a;
            float f6 = this.c;
            rectF.set((f5 / 2.0f) - f, (f6 * 1.85f) - f, (f5 / 2.0f) + f, (f6 * 1.85f) + f);
            this.f.setStrokeCap(Paint.Cap.ROUND);
            this.f.setStrokeWidth(2.0f + f4);
            this.f.setColor(1929379840);
            canvas.drawArc(this.h, f2, f3, false, this.f);
            this.f.setStrokeWidth(f4);
            this.f.setColor(872415231);
            canvas.drawArc(this.h, f2, f3, false, this.f);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0125  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onDraw(Canvas canvas) {
            float f;
            float fMax;
            int i;
            int i2;
            float f2;
            float f3;
            float f4;
            float f5;
            if (this.a <= 0.0f || this.c <= 0.0f) {
                return;
            }
            float fSin = (((float) Math.sin((SystemClock.uptimeMillis() / 1000.0d) * 3.141592653589793d * 2.0d * 1.6d)) * 0.5f) + 0.5f;
            float f6 = this.a / 2.0f;
            float f7 = this.c * 1.85f;
            int i3 = 10;
            int iMax = PainelVeiculo.P ? Math.max(0, Math.min(100, Math.round((PainelVeiculo.O[10] - 250.0f) / 7.5f))) : PainelVeiculo.Z;
            int i4 = PainelVeiculo.a0;
            boolean zR0 = PainelVeiculo.r0(PainelVeiculo.V);
            if (PainelVeiculo.V == 2) {
                b(canvas, f6, f7);
                return;
            }
            Paint paint = this.e;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new RadialGradient(f6, f7, this.c * 1.18f, new int[]{-1290924008, -1945235432, 1494093848}, new float[]{0.0f, 0.7f, 1.0f}, tileMode));
            canvas.drawCircle(f6, f7, this.c * 1.18f, this.e);
            this.e.setShader(null);
            this.f.setStrokeWidth(Math.max(1.0f, this.c * 0.016f));
            this.f.setColor(1943656921);
            canvas.drawCircle(f6, f7, this.c * 1.18f, this.f);
            if (PainelVeiculo.V == 3 && PainelVeiculo.o0() != -999) {
                c(canvas, f6, f7, this.c * 0.7f);
            }
            float f8 = (r0 - PainelVeiculo.Q) / 1000.0f;
            if (PainelVeiculo.L || f8 < 2.4f) {
                if (f8 < 2.0f) {
                    fMax = 1.0f;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    fMax = Math.max(0.0f, 1.0f - ((f8 - 2.0f) / 0.4f));
                }
                if (fMax <= f || PainelVeiculo.e0.length() <= 0) {
                    i = iMax;
                    f2 = f7;
                    i2 = 100;
                } else {
                    String upperCase = PainelVeiculo.e0.toUpperCase(Locale.ROOT);
                    float f9 = this.c * 0.15f;
                    this.g.setTextSize(f9);
                    float fMeasureText = this.g.measureText(upperCase);
                    float f10 = this.c;
                    if (fMeasureText > f10 * 1.35f) {
                        f9 *= (1.35f * f10) / fMeasureText;
                    }
                    this.g.setShadowLayer(f10 * 0.05f, 0.0f, 0.0f, -436207616);
                    i = iMax;
                    i2 = 100;
                    f2 = f7;
                    g(canvas, upperCase, f6, f7 - (this.c * 0.5f), f9, PainelVeiculo.T(-1, fMax));
                    this.g.clearShadowLayer();
                }
            }
            int i5 = PainelVeiculo.b[PainelVeiculo.V];
            float fMax2 = Math.max(0.0f, Math.min(1.0f, PainelVeiculo.f0));
            float f11 = this.c;
            float f12 = f11 * 0.9f;
            float f13 = f11 * 0.075f;
            h(canvas, f12, 150.0f, 240.0f, f13);
            if (fMax2 > 0.003f) {
                f3 = f6;
                a(canvas, f12, 150.0f, fMax2 * 240.0f, f13, -2500135, 1.0f);
                double radians = Math.toRadians(r24 + 150.0f);
                float fCos = f3 + (((float) Math.cos(radians)) * f12);
                float fSin2 = f2 + (((float) Math.sin(radians)) * f12);
                this.e.setShader(new RadialGradient(fCos, fSin2, this.c * 0.14f, new int[]{-218103809, -1711282528, 14277081}, new float[]{0.0f, 0.35f, 1.0f}, tileMode));
                canvas.drawCircle(fCos, fSin2, this.c * 0.14f, this.e);
                this.e.setShader(null);
            } else {
                f3 = f6;
            }
            if (i5 < 400) {
                if (i5 >= 200) {
                    i3 = 40;
                } else if (i5 >= i2) {
                    i3 = 20;
                }
                i2 = i3;
            }
            this.f.setStrokeCap(Paint.Cap.ROUND);
            float f14 = 0.0f;
            while (true) {
                f4 = i5;
                if (f14 > 0.01f + f4) {
                    break;
                }
                double radians2 = Math.toRadians(((f14 * 240.0f) / f4) + 150.0f);
                boolean z = f14 / f4 <= fMax2 + 1.0E-6f;
                this.f.setStrokeWidth(this.c * 0.028f);
                this.f.setColor(z ? -1 : 1946157055);
                float f15 = this.c;
                float f16 = 0.74f * f15;
                float f17 = f15 * 0.79f;
                canvas.drawLine((((float) Math.cos(radians2)) * f16) + f3, f2 + (((float) Math.sin(radians2)) * f16), (((float) Math.cos(radians2)) * f17) + f3, f2 + (((float) Math.sin(radians2)) * f17), this.f);
                f14 += i2;
                fSin = fSin;
            }
            float f18 = fSin;
            float f19 = this.c;
            float f20 = f19 * 1.1f;
            float f21 = f19 * 0.032f;
            if (!zR0 || i4 < 0) {
                f5 = f4;
            } else {
                boolean z2 = i4 < 15;
                float f22 = z2 ? (0.55f * f18) + 0.45f : 1.0f;
                int i6 = i4 < 25 ? -19366 : -6496;
                float f23 = f22;
                h(canvas, f20, 104.0f, 62.0f, f21);
                if (i4 > 0) {
                    int i7 = i6;
                    f5 = f4;
                    a(canvas, f20, 104.0f, (i4 * 62.0f) / 100.0f, f21, i7, f23);
                } else {
                    f5 = f4;
                }
                double radians3 = Math.toRadians(176.0d);
                f(canvas, "comb", (((float) Math.cos(radians3)) * f20) + f3, f2 + (((float) Math.sin(radians3)) * f20), this.c * 0.075f, PainelVeiculo.T(z2 ? -19366 : -419430401, f23));
            }
            int i8 = i;
            if (i8 >= 0) {
                boolean z3 = i8 < 25;
                float f24 = z3 ? (0.55f * f18) + 0.45f : 1.0f;
                int i9 = i8 < 25 ? -19366 : i8 < 50 ? -6496 : -724502;
                float f25 = f24;
                h(canvas, f20, 14.0f, 62.0f, f21);
                if (i8 > 0) {
                    a(canvas, f20, 76.0f, ((-62.0f) * i8) / 100.0f, f21, i9, f25);
                }
                double radians4 = Math.toRadians(4.0d);
                f(canvas, "lataria", (((float) Math.cos(radians4)) * f20) + f3, f2 + (((float) Math.sin(radians4)) * f20), this.c * 0.075f, PainelVeiculo.T(z3 ? -19366 : -419430401, f25));
            }
            boolean z4 = PainelVeiculo.V == 5;
            int iRound = Math.round((fMax2 * f5) / (z4 ? 1.852f : 1.0f));
            this.g.setShadowLayer(this.c * 0.09f, 0.0f, 0.0f, -1712533888);
            String strValueOf = String.valueOf(iRound);
            float f26 = this.c;
            g(canvas, strValueOf, f3, f2 - (f26 * 0.05f), f26 * 0.62f, -1);
            this.g.clearShadowLayer();
            this.g.setShadowLayer(this.c * 0.04f, 0.0f, 0.0f, -436207616);
            String str = z4 ? "NÓS" : "KM/H";
            float f27 = this.c;
            g(canvas, str, f3, f2 + (0.33f * f27), f27 * 0.13f, -6496);
            this.g.clearShadowLayer();
            if (PainelVeiculo.q0(PainelVeiculo.V)) {
                float f28 = this.c;
                float f29 = f2 + (0.66f * f28);
                float f30 = f28 * 0.21f * ((PainelVeiculo.h0 * 0.25f) + 1.0f);
                this.i.reset();
                for (int i10 = 0; i10 < 6; i10++) {
                    double radians5 = Math.toRadians((i10 * 60) - 90);
                    float fCos2 = f3 + (((float) Math.cos(radians5)) * f30);
                    float fSin3 = (((float) Math.sin(radians5)) * f30) + f29;
                    if (i10 == 0) {
                        this.i.moveTo(fCos2, fSin3);
                    } else {
                        this.i.lineTo(fCos2, fSin3);
                    }
                }
                this.i.close();
                this.e.setColor(-871756782);
                canvas.drawPath(this.i, this.e);
                this.f.setColor(-2500135);
                this.f.setStrokeWidth(this.c * 0.06f);
                this.f.setAlpha(64);
                canvas.drawPath(this.i, this.f);
                this.f.setAlpha(255);
                this.f.setStrokeWidth(Math.max(1.5f, this.c * 0.02f));
                canvas.drawPath(this.i, this.f);
                g(canvas, PainelVeiculo.j0 == 0 ? "R" : PainelVeiculo.j0 < 0 ? "N" : String.valueOf(PainelVeiculo.j0), f3, f29 + (0.04f * f30), f30 * 1.15f, PainelVeiculo.j0 == 0 ? -6496 : -1);
            } else if (PainelVeiculo.P(PainelVeiculo.V)) {
                StringBuilder sb = new StringBuilder();
                sb.append("ALT ");
                sb.append(Math.round(PainelVeiculo.P ? PainelVeiculo.O[12] : 0.0f));
                sb.append(" m");
                String string = sb.toString();
                this.g.setShadowLayer(this.c * 0.05f, 0.0f, 0.0f, -436207616);
                float f31 = this.c;
                g(canvas, string, f3, f2 + (0.6f * f31), f31 * 0.15f, -1);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(PainelVeiculo.y >= 0.0f ? "▲ " : "▼ ");
                sb2.append(String.format(Locale.US, "%.1f m/s", Float.valueOf(Math.abs(PainelVeiculo.y))));
                String string2 = sb2.toString();
                float f32 = this.c;
                g(canvas, string2, f3, f2 + (0.8f * f32), f32 * 0.12f, -6496);
                if (PainelVeiculo.V == 3 && PainelVeiculo.w >= 0) {
                    String str2 = PainelVeiculo.w == 1 ? "TREM ▼" : "TREM ▲";
                    float f33 = this.c;
                    g(canvas, str2, f3, f2 + (0.98f * f33), f33 * 0.11f, PainelVeiculo.w == 1 ? -6496 : -1275068417);
                }
                this.g.clearShadowLayer();
            }
            if ((PainelVeiculo.V == 5 || PainelVeiculo.P(PainelVeiculo.V)) && PainelVeiculo.p0() != -999) {
                float f34 = this.c;
                d(canvas, f3, f2 - (1.42f * f34), f34);
            }
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return false;
        }
    }

    public static void O() {
        if (!E || T <= 0) {
            return;
        }
        int iA0 = a0();
        float f2 = z;
        float f3 = U;
        int iRound = Math.round(Math.max(e.getResources().getDisplayMetrics().density * 30.0f, 0.066f * f3));
        float f4 = iRound;
        int iRound2 = Math.round(1.36f * f4);
        if (iA0 == C) {
            return;
        }
        C = iA0;
        float f5 = (1.22f * f2) + (0.62f * f4);
        float f6 = (1.12f * f4) + f5;
        int i2 = 0;
        float[] fArr = {-f6, -f5, f5, f6, -((1.3f * f4) + f6)};
        int i3 = 0;
        while (true) {
            View[] viewArr = k;
            if (i3 >= viewArr.length) {
                break;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.width = iRound;
            layoutParams.height = iRound2;
            float f7 = f4 / 2.0f;
            layoutParams.leftMargin = Math.round((A + fArr[i3]) - f7);
            layoutParams.topMargin = Math.round(B - f7);
            viewArr[i3].setLayoutParams(layoutParams);
            i3++;
        }
        float f8 = 1.18f * f4;
        int iRound3 = Math.round((f6 - f5) + f8);
        int iRound4 = Math.round(f8);
        while (true) {
            View[] viewArr2 = m;
            if (i2 >= viewArr2.length) {
                int iRound5 = Math.round(0.27f * f3);
                int iRound6 = Math.round(0.06f * f3);
                float fMin = Math.min(T - (0.118f * f3), A + f6 + (f4 * 0.5f));
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) n.getLayoutParams();
                layoutParams2.width = iRound5;
                layoutParams2.height = (iRound6 * 5) + Math.round(0.02f * f3);
                layoutParams2.leftMargin = Math.round(fMin - iRound5);
                layoutParams2.topMargin = Math.round((B - (f2 * 1.95f)) - layoutParams2.height);
                n.setLayoutParams(layoutParams2);
                n.e(iRound6, f3);
                return;
            }
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) viewArr2[i2].getLayoutParams();
            layoutParams3.width = iRound3;
            layoutParams3.height = iRound4;
            float f9 = A;
            layoutParams3.leftMargin = Math.round((i2 == 0 ? f9 - f6 : f9 + f5) - (0.59f * f4));
            layoutParams3.topMargin = Math.round(B - (iRound4 / 2.0f));
            viewArr2[i2].setLayoutParams(layoutParams3);
            i2++;
        }
    }

    public static boolean P(int i2) {
        return i2 == 3 || i2 == 4;
    }

    public static void Q() {
        f fVar = n;
        if (fVar == null) {
            return;
        }
        if (fVar.getVisibility() == 0) {
            n.b();
            return;
        }
        n.a();
        Handler handler = a;
        Runnable runnable = l0;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 4000L);
    }

    public static int R() {
        if (P && J) {
            float f2 = O[17];
            if (f2 > -998.0f) {
                return Math.round(f2);
            }
        }
        return u;
    }

    public static Bitmap S(Context context, String str) {
        try {
            File file = new File(context.getExternalFilesDir(null), "bc_hud/" + str);
            if (file.isFile()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    return BitmapFactory.decodeStream(fileInputStream);
                } finally {
                    fileInputStream.close();
                }
            }
        } catch (Throwable unused) {
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open("bc_hud/" + str);
            try {
                return BitmapFactory.decodeStream(inputStreamOpen);
            } finally {
                inputStreamOpen.close();
            }
        } catch (Throwable unused2) {
            Log.w("BCUI", "painel sem o ícone " + str);
            return null;
        }
    }

    public static int T(int i2, float f2) {
        return (Math.round(Color.alpha(i2) * Math.max(0.0f, Math.min(1.0f, f2))) << 24) | (16777215 & i2);
    }

    public static void U(int i2) {
        if (i2 >= 0) {
            String[] strArr = j;
            if (i2 >= strArr.length || d == null) {
                return;
            }
            String str = strArr[i2];
            if (str == null) {
                Q();
            } else {
                Y(str);
            }
        }
    }

    public static int V(int i2, boolean z2) {
        return i2 == 3 ? z2 ? -2500135 : 788529151 : i2 == 4 ? z2 ? -13311366 : -19366 : i2 == 2 ? z2 ? -46518 : -13311366 : z2 ? -13311366 : -46518;
    }

    public static void W(JSONObject jSONObject) {
        try {
            if (jSONObject.has("vh")) {
                boolean z2 = jSONObject.optInt("vh", 0) != 0;
                if (z2 != G) {
                    G = z2;
                    if (!z2 && H) {
                        Z(false);
                    }
                    if (z2 && !H && J && F) {
                        g0();
                    }
                }
            }
            if (jSONObject.has("vt")) {
                V = Math.max(0, Math.min(b.length - 1, jSONObject.optInt("vt", 0)));
            }
            if (jSONObject.has("vnm")) {
                e0 = jSONObject.optString("vnm", "");
            }
            if (jSONObject.has("vm")) {
                W = jSONObject.optInt("vm");
            }
            if (jSONObject.has("vf")) {
                X = jSONObject.optInt("vf");
            }
            if (jSONObject.has("vl")) {
                Y = jSONObject.optInt("vl");
            }
            if (jSONObject.has("vd")) {
                Z = jSONObject.optInt("vd");
            }
            if (jSONObject.has("vc")) {
                a0 = jSONObject.optInt("vc");
            }
            if (jSONObject.has("vk")) {
                d0 = jSONObject.optInt("vk");
            }
            if (jSONObject.has("vn")) {
                b0 = jSONObject.optInt("vn");
            }
            if (jSONObject.has("vmo")) {
                c0 = jSONObject.optInt("vmo");
            }
            if (jSONObject.has("vcp")) {
                o = jSONObject.optInt("vcp");
            }
            if (jSONObject.has("vpm")) {
                p = jSONObject.optInt("vpm");
            }
            if (jSONObject.has("vpf")) {
                q = jSONObject.optInt("vpf");
            }
            if (jSONObject.has("vne")) {
                r = jSONObject.optInt("vne");
            }
            if (jSONObject.has("vdo")) {
                s = jSONObject.optInt("vdo");
            }
            if (jSONObject.has("vrz")) {
                t = jSONObject.optInt("vrz");
            }
            if (jSONObject.has("vpi")) {
                u = jSONObject.optInt("vpi");
            }
            if (jSONObject.has("vro")) {
                v = jSONObject.optInt("vro");
            }
            if (jSONObject.has("vtr")) {
                w = jSONObject.optInt("vtr");
            }
        } catch (Throwable th) {
            Log.w("BCUI", "painel dados: " + th);
        }
    }

    public static void X() {
        C = -1;
        if (E) {
            O();
        }
    }

    public static void Y(String str) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - D < 450) {
            return;
        }
        D = jUptimeMillis;
        try {
            UI ui = ((SAMP) d).ui;
            if (ui != null) {
                ui._chatSend(str);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "painel comando: " + th);
        }
    }

    public static void Z(boolean z2) {
        if (!z2 && F) {
            if (I) {
                return;
            }
            I = true;
            R = SystemClock.uptimeMillis();
            return;
        }
        H = false;
        I = false;
        m0();
        e.setVisibility(8);
        h0(false, 0.0f);
        if (F) {
            Handler handler = a;
            Runnable runnable = m0;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 200L);
        }
    }

    public static int a0() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b0() {
        boolean z2;
        float[] fArr;
        try {
            fArr = O;
            fArr[19] = -999.0f;
            fArr[18] = -999.0f;
            fArr[17] = -999.0f;
            fArr[16] = -999.0f;
        } catch (Throwable unused) {
        }
        if (i0()) {
            z2 = nLer(fArr);
        }
        boolean z3 = z2 && O[0] != 0.0f;
        P = z3;
        J = z3 && O[1] != 0.0f;
        if (z2) {
            float f2 = O[19];
            if (f2 > -998.0f) {
                xh.e(f2);
            }
        }
        if (J) {
            return;
        }
        K = false;
    }

    public static void c0(Activity activity) {
        if (E || activity == null) {
            return;
        }
        try {
            d = activity;
            g gVar = new g(activity);
            e = gVar;
            gVar.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(1, 1, 51);
            f = layoutParams;
            activity.addContentView(e, layoutParams);
            int i2 = 0;
            int i3 = 0;
            while (true) {
                View[] viewArr = m;
                if (i3 >= viewArr.length) {
                    break;
                }
                View eVar = new e(activity);
                viewArr[i3] = eVar;
                eVar.setVisibility(8);
                activity.addContentView(viewArr[i3], new FrameLayout.LayoutParams(1, 1, 51));
                i3++;
            }
            while (true) {
                View[] viewArr2 = k;
                if (i2 >= viewArr2.length) {
                    f fVar = new f(activity);
                    n = fVar;
                    fVar.setVisibility(8);
                    activity.addContentView(n, new FrameLayout.LayoutParams(1, 1, 51));
                    E = true;
                    int i4 = activity.getResources().getDisplayMetrics().widthPixels;
                    int i5 = activity.getResources().getDisplayMetrics().heightPixels;
                    n0(Math.max(i4, i5), Math.min(i4, i5));
                    Log.i("BCUI", "painel do veículo pronto (nativo " + i0() + ")");
                    return;
                }
                View dVar = new d(activity, i2);
                viewArr2[i2] = dVar;
                dVar.setVisibility(8);
                activity.addContentView(viewArr2[i2], new FrameLayout.LayoutParams(1, 1, 51));
                i2++;
            }
        } catch (Throwable th) {
            Log.e("BCUI", "o painel do veículo não ligou", th);
        }
    }

    public static int d0(float f2) {
        int i2 = 1;
        for (int i3 = 2; i3 <= 6; i3++) {
            if (f2 >= c[i3]) {
                i2 = i3;
            }
        }
        return i2;
    }

    public static Path e0(String str, float f2) {
        Path path = new Path();
        RectF rectF = new RectF();
        if ("motor".equals(str)) {
            float f3 = -f2;
            float f4 = f3 * 0.7f;
            float f5 = f3 * 0.3f;
            float f6 = 0.7f * f2;
            path.addRect(f4, f5, f6, f2 * 0.5f, Path.Direction.CW);
            float f7 = 0.2f * f3;
            path.moveTo(f7, f5);
            path.lineTo(f7, f4);
            float f8 = f2 * 0.3f;
            path.lineTo(f8, f4);
            path.lineTo(f8, f5);
            path.moveTo(f6, 0.0f);
            path.lineTo(f2 * 1.0f, 0.0f);
            path.moveTo(f4, 0.0f);
            path.lineTo(f3 * 1.0f, 0.0f);
        } else if ("farol".equals(str)) {
            float f9 = -f2;
            float f10 = f9 * 0.6f;
            rectF.set(0.8f * f9, f10, f2 * 0.4f, 0.6f * f2);
            path.moveTo(f9 * 0.2f, f10);
            path.arcTo(rectF, -90.0f, 180.0f, false);
            path.close();
            for (int i2 = -1; i2 <= 1; i2++) {
                float f11 = i2 * f2 * 0.4f;
                path.moveTo(f2 * 0.55f, f11);
                path.lineTo(f2 * 1.0f, f11);
            }
        } else if ("trava".equals(str)) {
            float f12 = -f2;
            float f13 = f12 * 0.55f;
            path.addRect(f13, f12 * 0.1f, f2 * 0.55f, f2 * 0.7f, Path.Direction.CW);
            float f14 = f12 * 0.35f;
            rectF.set(f14, f13, f2 * 0.35f, f2 * 0.15f);
            path.moveTo(f14, f12 * 0.2f);
            path.arcTo(rectF, 180.0f, 180.0f, false);
        } else if ("freio".equals(str)) {
            path.addCircle(0.0f, 0.0f, 0.75f * f2, Path.Direction.CW);
        } else if ("comb".equals(str)) {
            float f15 = -f2;
            path.addRect(f15 * 0.6f, f15 * 0.8f, f2 * 0.3f, f2 * 0.8f, Path.Direction.CW);
            float f16 = f15 * 0.3f;
            path.moveTo(f2 * 0.35f, f16);
            float f17 = f2 * 0.7f;
            path.lineTo(f17, f16);
            path.lineTo(f17, f2 * 0.5f);
        } else if ("lataria".equals(str)) {
            float f18 = -f2;
            float f19 = f2 * 0.3f;
            path.moveTo(f18 * 0.9f, f19);
            float f20 = 0.2f * f18;
            path.lineTo(0.6f * f18, f20);
            float f21 = f18 * 0.5f;
            path.lineTo(f20, f21);
            path.lineTo(f2 * 0.4f, f21);
            float f22 = f2 * 0.9f;
            path.lineTo(f22, 0.0f);
            path.lineTo(f22, f19);
            path.close();
        }
        return path;
    }

    public static boolean f0() {
        return E && H && !I;
    }

    public static void g0() {
        H = true;
        I = false;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Q = jUptimeMillis;
        S = jUptimeMillis;
        L = !K;
        K = true;
        f0 = 0.0f;
        g0 = 0.0f;
        i0 = 0.0f;
        k0 = -2;
        h0 = 0.0f;
        e.setAlpha(0.0f);
        e.setVisibility(0);
        O();
        h0(true, 0.0f);
        a.removeCallbacks(m0);
        Choreographer choreographer = Choreographer.getInstance();
        Choreographer.FrameCallback frameCallback = n0;
        choreographer.removeFrameCallback(frameCallback);
        Choreographer.getInstance().postFrameCallback(frameCallback);
    }

    public static void h0(boolean z2, float f2) {
        boolean zF;
        int i2;
        int i3;
        try {
            zF = TecladoMouse.F();
        } catch (Throwable unused) {
            zF = false;
        }
        boolean z3 = (!z2 || zF || V == 2) ? false : true;
        boolean z4 = c0 != 0;
        boolean[] zArr = new boolean[5];
        zArr[0] = z3 && z4 && r0(V);
        zArr[1] = z3 && z4 && r0(V);
        zArr[2] = z3 && (i3 = s) != 0 && (z4 || i3 == 1);
        zArr[3] = z3 && z4 && ((i2 = V) == 0 || i2 == 1);
        zArr[4] = z3 && z4 && V == 0 && s0();
        int i4 = 0;
        while (true) {
            d[] dVarArr = k;
            if (i4 >= dVarArr.length) {
                break;
            }
            d dVar = dVarArr[i4];
            if (dVar != null) {
                int i5 = zArr[i4] ? 0 : 8;
                if (dVar.getVisibility() != i5) {
                    dVar.setVisibility(i5);
                    if (i5 == 8) {
                        dVar.b();
                    }
                    if (i4 == 4) {
                        k0(i5 == 0);
                    }
                }
                if (zArr[i4]) {
                    dVar.setAlpha(f2);
                }
            }
            i4++;
        }
        boolean[] zArr2 = new boolean[2];
        zArr2[0] = zArr[0] || zArr[1];
        zArr2[1] = zArr[2] || zArr[3];
        int i6 = 0;
        while (true) {
            e[] eVarArr = m;
            if (i6 >= eVarArr.length) {
                break;
            }
            e eVar = eVarArr[i6];
            if (eVar != null) {
                int i7 = zArr2[i6] ? 0 : 8;
                if (eVar.getVisibility() != i7) {
                    eVarArr[i6].setVisibility(i7);
                }
                if (zArr2[i6]) {
                    eVarArr[i6].setAlpha(f2);
                }
            }
            i6++;
        }
        f fVar = n;
        if (fVar != null) {
            if ((!zArr[3] || f2 < 0.5f) && fVar.getVisibility() == 0) {
                n.b();
            }
        }
    }

    public static boolean i0() {
        int i2 = M;
        if (i2 >= 0) {
            return (i2 & 1) != 0;
        }
        Activity activity = d;
        if (activity == null) {
            return false;
        }
        try {
            if (!N) {
                N = true;
                if (!HudEditor.T(activity)) {
                    M = 0;
                    return false;
                }
            }
            M = nIniciar();
        } catch (Throwable th) {
            Log.w("BCUI", "painel do veículo sem a ponte nativa: " + th);
            M = 0;
        }
        return (M & 1) != 0;
    }

    public static void j0(boolean z2) {
        try {
            if (i0()) {
                nNitro(z2);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "painel nitro: " + th);
        }
    }

    public static void k0(boolean z2) {
        try {
            if (i0()) {
                nNitroBotao(z2);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "painel nitro botão: " + th);
        }
    }

    public static void l0() {
        G = false;
        d0 = -1;
        e0 = "";
        b0 = -1;
        a0 = -1;
        Z = -1;
        Y = -1;
        X = -1;
        W = -1;
        s = -1;
        r = -1;
        q = -1;
        p = -1;
        o = -1;
        v = -999;
        u = -999;
        t = -999;
        w = -1;
        if (H) {
            Z(true);
        }
    }

    public static void m0() {
        try {
            Choreographer.getInstance().removeFrameCallback(n0);
        } catch (Throwable unused) {
        }
    }

    public static void n0(int i2, int i3) {
        if (!E || i2 <= 0 || i3 <= 0) {
            return;
        }
        T = i2;
        U = i3;
        float f2 = i3;
        float f3 = 0.07f * f2;
        z = f3;
        A = i2 * 0.79f;
        B = f2 * 0.69f;
        float f4 = 2.9f * f3;
        float f5 = 3.1f * f3;
        f.width = Math.round(f4);
        f.height = Math.round(f5);
        f.leftMargin = Math.round(A - (f4 / 2.0f));
        f.topMargin = Math.round(B - (1.85f * f3));
        e.e(f4, f5, f3);
        e.setLayoutParams(f);
        C = -1;
        O();
    }

    public static native int nIniciar();

    public static native boolean nLer(float[] fArr);

    public static native void nNitro(boolean z2);

    public static native void nNitroBotao(boolean z2);

    public static int o0() {
        if (P && J) {
            float f2 = O[18];
            if (f2 > -998.0f) {
                return Math.round(f2);
            }
        }
        return v;
    }

    public static int p0() {
        if (P && J) {
            float f2 = O[16];
            if (f2 > -998.0f) {
                return Math.round(f2);
            }
        }
        return t;
    }

    public static boolean q0(int i2) {
        return i2 == 0 || i2 == 1;
    }

    public static boolean r0(int i2) {
        return i2 != 2;
    }

    public static boolean s0() {
        return (P && J) ? O[13] != 0.0f : b0 == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t0(long j2) {
        float f2;
        float f3;
        float f4;
        float fAbs;
        int i2;
        boolean z2;
        float fMin = Math.min(0.05f, (j2 - S) / 1000.0f);
        S = j2;
        b0();
        if (!I && (!J || !G)) {
            Z(false);
        }
        float f5 = (j2 - Q) / 1000.0f;
        float f6 = 1.0f;
        if (I) {
            float fMin2 = Math.min(1.0f, (j2 - R) / 350.0f);
            f3 = fMin2 * fMin2 * z * 0.6f;
            f2 = 1.0f - fMin2;
            if (fMin2 >= 1.0f) {
                Z(true);
                return;
            }
        } else if (f5 < 0.45f) {
            float f7 = 1.0f - (f5 / 0.45f);
            float f8 = 1.0f - ((f7 * f7) * f7);
            f3 = (1.0f - f8) * z * 0.6f;
            f2 = f8;
        } else {
            f2 = 1.0f;
            f3 = 0.0f;
        }
        int[] iArr = b;
        int i3 = V;
        int i4 = iArr[i3];
        boolean zR0 = r0(i3);
        boolean z3 = P;
        float f9 = z3 ? O[2] : 0.0f;
        float f10 = z3 ? O[5] : 0.0f;
        boolean z4 = !z3 ? W != 1 : O[7] == 0.0f;
        float f11 = L ? (f5 - 0.25f) / 1.2f : 1.0f;
        boolean z5 = I;
        if (z5 || f11 < 0.0f || f11 >= 1.0f) {
            f4 = f3;
            if (z5 || f11 >= 0.0f) {
                float f12 = i4;
                float fMax = Math.max(0.0f, Math.min(1.0f, f9 / f12));
                float f13 = -fMin;
                float fExp = 1.0f - ((float) Math.exp(f13 / 0.08f));
                float f14 = f0;
                f0 = f14 + ((fMax - f14) * fExp);
                float f15 = i0;
                i0 = f15 + ((f9 - f15) * fExp);
                if (zR0) {
                    int i5 = V;
                    if (i5 == 3 || i5 == 4 || i5 == 5 || i5 == 6) {
                        fAbs = z4 ? (Math.abs(f10) * 0.9f) + 0.08f : 0.0f;
                        float f16 = g0;
                        g0 = f16 + ((fAbs - f16) * (1.0f - ((float) Math.exp(f13 / 0.12f))));
                    } else {
                        if (z4) {
                            int iD0 = j0;
                            if (iD0 <= 0) {
                                iD0 = d0(f9);
                            }
                            int iMax = Math.max(1, Math.min(6, iD0));
                            float[] fArr = c;
                            float f17 = fArr[iMax];
                            if (iMax < 6) {
                                f12 = fArr[iMax + 1];
                            }
                            fAbs = (Math.max(0.0f, Math.min(1.0f, (f9 - f17) / Math.max(1.0f, f12 - f17))) * 0.8f) + 0.1f;
                            if (f9 < 3.0f) {
                                fAbs = (Math.abs(f10) * 0.45f) + 0.1f;
                            } else if (Math.abs(f10) < 0.05f) {
                                fAbs *= 0.75f;
                            }
                        }
                        float f162 = g0;
                        g0 = f162 + ((fAbs - f162) * (1.0f - ((float) Math.exp(f13 / 0.12f))));
                    }
                }
            } else {
                f0 = 0.0f;
            }
        } else {
            f4 = f3;
            float fSin = (float) Math.sin(f11 * 3.141592653589793d);
            f0 = fSin;
            g0 = fSin;
            i0 = fSin * i4;
        }
        if (q0(V)) {
            boolean z6 = P;
            float f18 = z6 ? O[3] : f9;
            int iMin = -1;
            int iRound = z6 ? Math.round(O[4]) : -1;
            if (z4 && (f9 >= 1.5f || Math.abs(f10) >= 0.05f)) {
                if (iRound == 0 || f18 < -3.0f) {
                    iMin = 0;
                } else {
                    iMin = iRound > 0 ? Math.min(6, iRound) : d0(f9);
                }
            }
            if (iMin != j0) {
                j0 = iMin;
                if (k0 != -2) {
                    h0 = 1.0f;
                }
                k0 = iMin;
            }
        }
        h0 = Math.max(0.0f, h0 - (5.0f * fMin));
        if (P && fMin > 0.0f) {
            float f19 = O[12];
            if (!Float.isNaN(x)) {
                float f20 = y;
                y = f20 + ((((f19 - x) / fMin) - f20) * Math.min(1.0f, fMin / 0.4f));
            }
            x = f19;
        }
        e.setTranslationY(f4);
        e.setAlpha(f2);
        e.invalidate();
        boolean z7 = P;
        boolean z8 = !z7 ? W != 1 : O[7] == 0.0f;
        if (z7) {
            z2 = O[8] != 0.0f;
            i2 = 1;
        } else {
            i2 = 1;
            z2 = X == 1;
        }
        int i6 = Y;
        boolean z9 = i6 == i2 || (i6 < 0 && z7 && O[15] != 0.0f);
        f fVar = n;
        boolean z10 = fVar != null && fVar.getVisibility() == 0;
        if (P) {
            float[] fArr2 = O;
            if (fArr2[13] != 0.0f) {
                f6 = fArr2[14];
            }
        }
        l = f6;
        boolean[] zArr = {z2, z8, z9, z10, f6 >= 0.999f};
        if ((j2 & 1023) < 20) {
            O();
        }
        h0(true, f2);
        int i7 = 0;
        while (true) {
            d[] dVarArr = k;
            if (i7 >= dVarArr.length) {
                return;
            }
            d dVar = dVarArr[i7];
            if (dVar != null) {
                dVar.a(zArr[i7], fMin);
            }
            i7++;
        }
    }

    public static void u0(boolean z2) {
        if (!E || z2 == F) {
            return;
        }
        F = z2;
        if (z2) {
            Handler handler = a;
            Runnable runnable = m0;
            handler.removeCallbacks(runnable);
            handler.post(runnable);
            return;
        }
        a.removeCallbacks(m0);
        m0();
        H = false;
        I = false;
        e.setVisibility(8);
        h0(false, 0.0f);
    }
}
