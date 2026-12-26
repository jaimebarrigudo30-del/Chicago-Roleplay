package com.blackcity.ui;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import bc.ok;
import ch.qos.logback.core.joran.util.beans.BeanUtil;
import com.imperiocity.tools.InteragirPorta;
import com.sampmobilerp.game.SAMP;
import com.sampmobilerp.game.ui.UI;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class h {
    public static long a = 0;
    public static String c = "E";
    public static Activity e;
    public static FrameLayout f;
    public static b g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static long o;
    public static int r;
    public static int s;
    public static boolean t;
    public static final float[] b = new float[16];
    public static final Handler d = new Handler(Looper.getMainLooper());
    public static String k = "";
    public static String l = "";
    public static String m = "mao";
    public static String n = "/entrar";
    public static float p = 1.0f;
    public static Typeface q = Typeface.DEFAULT_BOLD;
    public static final Runnable u = new a();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            UI ui;
            if (h.a == 0) {
                return;
            }
            if (h.r() == 1) {
                long unused = h.a = 0L;
                Log.i("BCUI", "carona: entrou andando (G)");
                return;
            }
            if (SystemClock.uptimeMillis() < h.a) {
                h.d.postDelayed(this, 250L);
                return;
            }
            long unused2 = h.a = 0L;
            try {
                SAMP samp = (SAMP) h.e;
                if (samp != null && (ui = samp.ui) != null) {
                    ui._chatSend("/carona");
                }
                Log.i("BCUI", "carona: não sentou em 3,5 s -> /carona");
            } catch (Throwable th) {
                Log.w("BCUI", "carona enviar: " + th);
            }
        }
    }

    public static final class b extends View {
        public int a;
        public boolean b;
        public float c;
        public float d;
        public float e;
        public boolean f;
        public ValueAnimator g;
        public ValueAnimator h;
        public ValueAnimator i;
        public final Paint j;
        public final Paint k;
        public final Paint l;
        public final Paint m;
        public final Paint n;
        public final Paint o;
        public final Paint p;
        public final Paint q;
        public final Paint r;
        public final Path s;
        public final RectF t;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                b.this.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b bVar = b.this;
                if (!bVar.b && bVar.c <= 0.001f) {
                    b.this.setVisibility(8);
                }
                b.this.invalidate();
            }
        }

        /* renamed from: com.blackcity.ui.h$b$b, reason: collision with other inner class name */
        public class C0021b implements ValueAnimator.AnimatorUpdateListener {
            public C0021b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                b.this.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b.this.invalidate();
            }
        }

        public class c implements ValueAnimator.AnimatorUpdateListener {
            public c() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                b.this.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b.this.invalidate();
            }
        }

        public b(Context context) {
            super(context);
            this.a = 40;
            this.c = 0.0f;
            this.j = new Paint(1);
            Paint paint = new Paint(1);
            this.k = paint;
            Paint paint2 = new Paint(1);
            this.l = paint2;
            Paint paint3 = new Paint(1);
            this.m = paint3;
            Paint paint4 = new Paint(1);
            this.n = paint4;
            Paint paint5 = new Paint(1);
            this.o = paint5;
            Paint paint6 = new Paint(1);
            this.p = paint6;
            Paint paint7 = new Paint(1);
            this.q = paint7;
            Paint paint8 = new Paint(1);
            this.r = paint8;
            this.s = new Path();
            this.t = new RectF();
            setFocusable(false);
            setFocusableInTouchMode(false);
            setClickable(true);
            setWillNotDraw(false);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint.Cap cap = Paint.Cap.ROUND;
            paint.setStrokeCap(cap);
            Paint.Join join = Paint.Join.ROUND;
            paint.setStrokeJoin(join);
            paint.setColor(-1);
            paint2.setStyle(style);
            paint2.setStrokeCap(cap);
            paint2.setStrokeJoin(join);
            paint2.setColor(-1728053248);
            paint3.setStyle(Paint.Style.FILL);
            paint3.setColor(-1);
            paint4.setStyle(style);
            paint4.setColor(-2500135);
            paint5.setTypeface(h.q);
            paint5.setColor(-1);
            Paint.Align align = Paint.Align.CENTER;
            paint5.setTextAlign(align);
            paint5.setShadowLayer(h.p * 2.5f, 0.0f, h.p * 0.6f, ViewCompat.MEASURED_STATE_MASK);
            paint6.setTypeface(h.q);
            paint6.setColor(-637534209);
            paint6.setTextAlign(align);
            paint6.setShadowLayer(h.p * 2.0f, 0.0f, h.p * 0.5f, ViewCompat.MEASURED_STATE_MASK);
            paint7.setColor(-1945696503);
            paint8.setColor(-419430401);
        }

        public void e(boolean z) {
            this.f = z;
            if (z) {
                ValueAnimator valueAnimator = this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.d = 1.0f;
            } else {
                i();
            }
            invalidate();
        }

        public final void f(Canvas canvas, float f, float f2, float f3) {
            String str;
            int i;
            str = h.m == null ? "mao" : h.m;
            this.s.reset();
            str.hashCode();
            switch (str) {
                case "elevador":
                    float f4 = f3 * 0.8f;
                    float f5 = f2 - f3;
                    float f6 = f2 + f3;
                    this.t.set(f - f4, f5, f4 + f, f6);
                    float f7 = f3 * 0.15f;
                    this.s.addRoundRect(this.t, f7, f7, Path.Direction.CW);
                    this.s.moveTo(f, f5);
                    this.s.lineTo(f, f6);
                    g(canvas);
                    this.s.reset();
                    float f8 = f3 * 0.62f;
                    float f9 = 0.18f * f3;
                    float f10 = f2 - f9;
                    this.s.moveTo(f - f8, f10);
                    float f11 = f3 * 0.4f;
                    float f12 = f3 * 0.5f;
                    this.s.lineTo(f - f11, f2 - f12);
                    this.s.lineTo(f - f9, f10);
                    float f13 = f + f9;
                    float f14 = f9 + f2;
                    this.s.moveTo(f13, f14);
                    this.s.lineTo(f11 + f, f2 + f12);
                    this.s.lineTo(f + f8, f14);
                    g(canvas);
                    break;
                case "tv":
                    this.t.set(f - f3, f2 - (f3 * 0.62f), f + f3, (f3 * 0.55f) + f2);
                    float f15 = f3 * 0.12f;
                    this.s.addRoundRect(this.t, f15, f15, Path.Direction.CW);
                    float f16 = f3 * 0.4f;
                    float f17 = f2 + (f3 * 0.85f);
                    this.s.moveTo(f - f16, f17);
                    this.s.lineTo(f + f16, f17);
                    g(canvas);
                    break;
                case "cama":
                    float f18 = f - f3;
                    this.s.moveTo(f18, f2 - (f3 * 0.6f));
                    float f19 = (0.75f * f3) + f2;
                    this.s.lineTo(f18, f19);
                    float f20 = 0.25f * f3;
                    float f21 = f2 + f20;
                    this.s.moveTo(f18, f21);
                    float f22 = f + f3;
                    this.s.lineTo(f22, f21);
                    this.s.lineTo(f22, f19);
                    float f23 = f2 - (f3 * 0.05f);
                    this.s.moveTo(f18, f23);
                    this.s.lineTo((f3 * 0.95f) + f, f23);
                    float f24 = f3 * 0.1f;
                    this.s.quadTo((1.05f * f3) + f, f2 + f24, f22, f21);
                    g(canvas);
                    this.t.set(f - (f3 * 0.8f), f2 - (f3 * 0.45f), f - f20, f2 - f24);
                    this.s.reset();
                    float f25 = f3 * 0.12f;
                    this.s.addRoundRect(this.t, f25, f25, Path.Direction.CW);
                    g(canvas);
                    break;
                case "heli":
                    float f26 = f2 - (0.7f * f3);
                    this.s.moveTo(f - f3, f26);
                    float f27 = f + f3;
                    this.s.lineTo(f27, f26);
                    this.s.moveTo(f, f26);
                    float f28 = f3 * 0.35f;
                    float f29 = f2 - f28;
                    this.s.lineTo(f, f29);
                    g(canvas);
                    this.s.reset();
                    float f30 = (0.25f * f3) + f;
                    this.t.set(f - (f3 * 0.6f), f29, f30, f28 + f2);
                    this.s.addOval(this.t, Path.Direction.CW);
                    this.s.moveTo(f30, f2);
                    this.s.lineTo(f27, f2 - (f3 * 0.1f));
                    float f31 = f2 + (f3 * 0.62f);
                    this.s.moveTo(f - (f3 * 0.5f), f31);
                    this.s.lineTo(f + (f3 * 0.2f), f31);
                    g(canvas);
                    break;
                case "sair":
                case "porta":
                    boolean zEquals = str.equals("sair");
                    float f32 = f - (f3 * 0.55f);
                    float f33 = f3 * 0.95f;
                    float f34 = f2 - f33;
                    float f35 = (f3 * 0.45f) + f;
                    float f36 = f2 + f33;
                    if (zEquals) {
                        f32 = f - f33;
                        f35 = f + (f3 * 0.05f);
                    }
                    float f37 = 0.25f * f3;
                    this.s.moveTo(f35, f34 + f37);
                    this.s.lineTo(f35, f34);
                    this.s.lineTo(f32, f34);
                    this.s.lineTo(f32, f36);
                    this.s.lineTo(f35, f36);
                    this.s.lineTo(f35, f36 - f37);
                    g(canvas);
                    this.s.reset();
                    this.s.moveTo(f32, f34);
                    float f38 = (f3 * 0.62f) + f32;
                    float f39 = 0.22f * f3;
                    this.s.lineTo(f38, f34 + f39);
                    this.s.lineTo(f38, f36 - f39);
                    this.s.lineTo(f32, f36);
                    g(canvas);
                    float f40 = f3 * 0.05f;
                    canvas.drawCircle(f32 + (0.47f * f3), f2 + f40, 0.09f * f3, this.m);
                    this.s.reset();
                    if (zEquals) {
                        this.s.moveTo(f40 + f, f2);
                        float f41 = (1.0f * f3) + f;
                        this.s.lineTo(f41, f2);
                        float f42 = f + (0.68f * f3);
                        float f43 = 0.32f * f3;
                        this.s.moveTo(f42, f2 - f43);
                        this.s.lineTo(f41, f2);
                        this.s.lineTo(f42, f2 + f43);
                    } else {
                        this.s.moveTo((1.05f * f3) + f, f2);
                        float f44 = (f3 * 0.1f) + f;
                        this.s.lineTo(f44, f2);
                        float f45 = f + (f3 * 0.42f);
                        float f46 = 0.32f * f3;
                        this.s.moveTo(f45, f2 - f46);
                        this.s.lineTo(f44, f2);
                        this.s.lineTo(f45, f2 + f46);
                    }
                    g(canvas);
                    break;
                case "bomba":
                    float f47 = f3 * 0.85f;
                    float f48 = (f3 * 0.2f) + f;
                    this.t.set(f - f47, f2 - (0.9f * f3), f48, (f3 * 0.95f) + f2);
                    float f49 = f3 * 0.12f;
                    this.s.addRoundRect(this.t, f49, f49, Path.Direction.CW);
                    float f50 = f3 * 0.62f;
                    float f51 = f3 * 0.55f;
                    float f52 = f2 - f51;
                    this.s.moveTo(f - f50, f52);
                    this.s.lineTo(f - (0.03f * f3), f52);
                    this.s.moveTo(f48, f2 - (0.3f * f3));
                    float f53 = f50 + f;
                    this.s.lineTo(f53, f2 - (f3 * 0.05f));
                    this.s.lineTo(f53, f2 + f51);
                    float f54 = f2 + (f3 * 0.8f);
                    this.s.quadTo(f53, f54, f + f47, f54);
                    g(canvas);
                    break;
                case "carro":
                    float f55 = f - f3;
                    float f56 = f3 * 0.35f;
                    float f57 = f2 + f56;
                    this.s.moveTo(f55, f57);
                    this.s.lineTo(f55, f2 - (f3 * 0.05f));
                    float f58 = f3 * 0.6f;
                    float f59 = f2 - (f3 * 0.12f);
                    this.s.lineTo(f - f58, f59);
                    float f60 = f2 - f58;
                    this.s.lineTo(f - f56, f60);
                    this.s.lineTo((f3 * 0.4f) + f, f60);
                    this.s.lineTo((0.7f * f3) + f, f59);
                    float f61 = f + f3;
                    this.s.lineTo(f61, f2 - (0.02f * f3));
                    this.s.lineTo(f61, f57);
                    this.s.close();
                    g(canvas);
                    float f62 = f3 * 0.5f;
                    float f63 = f2 + (f3 * 0.42f);
                    float f64 = f3 * 0.2f;
                    canvas.drawCircle(f - f62, f63, f64, this.m);
                    canvas.drawCircle(f + f62, f63, f64, this.m);
                    break;
                case "chave":
                    float f65 = f3 * 0.45f;
                    this.s.addCircle(f - f65, f2 - f65, f3 * 0.42f, Path.Direction.CW);
                    g(canvas);
                    this.s.reset();
                    float f66 = f3 * 0.15f;
                    this.s.moveTo(f - f66, f2 - f66);
                    float f67 = f3 * 0.85f;
                    this.s.lineTo(f + f67, f2 + f67);
                    g(canvas);
                    break;
                case "dinheiro":
                    float f68 = 0.58f * f3;
                    this.t.set(f - f3, f2 - f68, f + f3, f68 + f2);
                    Path path = this.s;
                    RectF rectF = this.t;
                    float f69 = 0.14f * f3;
                    Path.Direction direction = Path.Direction.CW;
                    path.addRoundRect(rectF, f69, f69, direction);
                    g(canvas);
                    this.s.reset();
                    this.s.addCircle(f, f2, 0.3f * f3, direction);
                    g(canvas);
                    float f70 = 0.68f * f3;
                    float f71 = 0.08f * f3;
                    canvas.drawCircle(f - f70, f2, f71, this.m);
                    canvas.drawCircle(f + f70, f2, f71, this.m);
                    break;
                case "cadeira":
                    float f72 = f - (f3 * 0.45f);
                    this.s.moveTo(f72, f2 - f3);
                    float f73 = f2 + f3;
                    this.s.lineTo(f72, f73);
                    float f74 = f2 + (f3 * 0.1f);
                    this.s.moveTo(f72, f74);
                    float f75 = f + (f3 * 0.55f);
                    this.s.lineTo(f75, f74);
                    this.s.lineTo(f75, f73);
                    g(canvas);
                    break;
                default:
                    float f76 = 0.24f * f3;
                    float f77 = f3 * 0.15f;
                    this.k.setStrokeWidth(Math.max(2.0f, f77));
                    this.l.setStrokeWidth(this.k.getStrokeWidth() + (h.p * 2.0f));
                    float f78 = f2 + f77;
                    float[] fArr = {-1.5f, -0.5f, 0.5f, 1.5f};
                    float[] fArr2 = {1.25f, 1.6f, 1.5f, 1.15f};
                    for (i = 0; i < 4; i++) {
                        float f79 = (((fArr[i] * f76) * 0.95f) + f) - (f76 * 0.15f);
                        this.s.moveTo(f79, f78);
                        this.s.lineTo(f79, f78 - ((fArr2[i] * f3) * 0.62f));
                    }
                    float f80 = f - (2.0f * f76);
                    float f81 = (f3 * 0.05f) + f78;
                    this.s.moveTo(f80, f81);
                    this.s.lineTo(f - (3.0f * f76), f78 - (f3 * 0.35f));
                    this.s.moveTo(f80, f81);
                    float f82 = f2 + (f3 * 0.95f);
                    this.s.quadTo(f - (1.7f * f76), f82, f, f82);
                    this.s.quadTo((1.6f * f76) + f, f82, f + (f76 * 1.25f), f78);
                    g(canvas);
                    break;
            }
        }

        public final void g(Canvas canvas) {
            canvas.drawPath(this.s, this.l);
            canvas.drawPath(this.s, this.k);
        }

        public void h(boolean z) {
            if (z == this.b) {
                return;
            }
            this.b = z;
            ValueAnimator valueAnimator = this.g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z) {
                setVisibility(0);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.c, 1.0f);
                this.g = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(180L);
                i();
                j(true);
            } else {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.c, 0.0f);
                this.g = valueAnimatorOfFloat2;
                valueAnimatorOfFloat2.setDuration(140L);
                j(false);
                this.f = false;
            }
            this.g.addUpdateListener(new a());
            this.g.start();
        }

        public void i() {
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float[] fArr = new float[2];
            fArr[0] = 1.0f;
            fArr[1] = this.f ? 1.0f : 0.0f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
            this.h = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(420L);
            this.h.addUpdateListener(new c());
            this.h.start();
        }

        public final void j(boolean z) {
            ValueAnimator valueAnimator = this.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i = null;
            }
            this.e = 0.0f;
            if (z) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.i = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(1700L);
                this.i.setRepeatCount(-1);
                this.i.setRepeatMode(2);
                this.i.setInterpolator(new LinearInterpolator());
                this.i.addUpdateListener(new C0021b());
                this.i.start();
            }
        }

        public void k() {
            invalidate();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            if (!("porta".equals(h.m) && InteragirPorta.desenhar(this, canvas, this.a, this.c)) && this.c > 0.001f) {
                float width = getWidth() / 2.0f;
                int i = this.a;
                float f = i;
                float f2 = i;
                float f3 = this.c * (this.f ? 0.92f : 1.0f);
                canvas.save();
                canvas.scale(f3, f3, width, (f2 * 0.6f) + f);
                float f4 = f2 * 1.15f;
                this.j.setShader(new RadialGradient(width, f, f4, new int[]{1711276032, 855638016, 0}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
                canvas.drawCircle(width, f, f4, this.j);
                float fMax = Math.max(this.d, (this.e * 0.28f) + 0.22f);
                float f5 = 0.9f * f2;
                this.n.setStrokeWidth(Math.max(1.0f, h.p * 6.5f));
                this.n.setAlpha((int) (40.0f * fMax));
                canvas.drawCircle(width, f, f5, this.n);
                this.n.setStrokeWidth(Math.max(1.0f, h.p * 3.4f));
                this.n.setAlpha((int) (90.0f * fMax));
                canvas.drawCircle(width, f, f5, this.n);
                this.n.setStrokeWidth(Math.max(1.0f, h.p * 1.9f));
                this.n.setAlpha((int) (Math.min(1.0f, fMax * 1.35f) * 255.0f));
                canvas.drawCircle(width, f, f5, this.n);
                float f6 = 0.52f * f2;
                float f7 = 0.17f * f6;
                this.l.setStrokeWidth(Math.max(2.0f, f7) + (h.p * 2.0f));
                this.k.setStrokeWidth(Math.max(2.0f, f7));
                f(canvas, width, f, f6);
                String upperCase = h.k == null ? "" : h.k.toUpperCase(Locale.ROOT);
                this.o.setTextSize(0.5f * f2);
                this.p.setTextSize(0.36f * f2);
                String strSubstring = h.l != null ? h.l : "";
                if (this.p.measureText(strSubstring) > getWidth() * 0.96f) {
                    while (strSubstring.length() > 3) {
                        if (this.p.measureText(strSubstring + "…") <= getWidth() * 0.96f) {
                            break;
                        } else {
                            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                        }
                    }
                    strSubstring = strSubstring + "…";
                }
                float f8 = f + f2 + (0.55f * f2);
                float fMax2 = Math.max(this.o.measureText(upperCase), strSubstring.isEmpty() ? 0.0f : this.p.measureText(strSubstring)) + (0.7f * f2);
                float f9 = (strSubstring.isEmpty() ? 0.72f : 1.12f) * f2;
                float f10 = fMax2 / 2.0f;
                float f11 = f8 - f6;
                this.t.set(width - f10, f11, f10 + width, f11 + f9);
                float f12 = f9 / 2.0f;
                canvas.drawRoundRect(this.t, f12, f12, this.q);
                canvas.drawText(upperCase, width, f8, this.o);
                if (!strSubstring.isEmpty()) {
                    canvas.drawText(strSubstring, width, f8 + (0.42f * f2), this.p);
                }
                if (h.A()) {
                    float f13 = 0.3f * f2;
                    float f14 = f2 * 0.78f;
                    float f15 = width + f14;
                    float f16 = f - f14;
                    this.t.set(f15 - f13, f16 - f13, f15 + f13, f16 + f13);
                    float f17 = 0.35f * f13;
                    canvas.drawRoundRect(this.t, f17, f17, this.r);
                    this.o.setTextSize(1.25f * f13);
                    int color = this.o.getColor();
                    this.o.setColor(-16052976);
                    this.o.clearShadowLayer();
                    canvas.drawText(h.c, f15, f16 + (f13 * 0.45f), this.o);
                    this.o.setColor(color);
                    this.o.setShadowLayer(h.p * 2.5f, 0.0f, h.p * 0.6f, ViewCompat.MEASURED_STATE_MASK);
                }
                canvas.restore();
            }
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!this.b) {
                return false;
            }
            float width = getWidth() / 2.0f;
            float f = this.a;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    if (this.f) {
                        e(false);
                        h.s();
                    }
                    return true;
                }
                if (actionMasked != 3) {
                    return this.f;
                }
                if (this.f) {
                    e(false);
                }
                return true;
            }
            float x = motionEvent.getX() - width;
            float y = motionEvent.getY() - f;
            float f2 = (x * x) + (y * y);
            int i = this.a;
            boolean z = f2 <= (((float) (i * i)) * 1.35f) * 1.35f;
            boolean z2 = motionEvent.getY() > f && motionEvent.getY() < ((float) getHeight()) && Math.abs(x) < ((float) getWidth()) * 0.42f;
            if (!z && !z2) {
                return false;
            }
            e(true);
            return true;
        }
    }

    public static boolean A() {
        try {
            Activity activity = e;
            if (activity != null) {
                return activity.getResources().getConfiguration().keyboard == 2;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void B() {
        b bVar = g;
        if (bVar == null || bVar.getVisibility() != 0 || PainelVeiculo.f0() == t) {
            return;
        }
        n();
    }

    public static void C(boolean z) {
        if (z == i) {
            return;
        }
        i = z;
        n();
    }

    public static void n() {
        if (g == null) {
            return;
        }
        boolean z = i && j;
        boolean zF0 = PainelVeiculo.f0();
        if (zF0 != t) {
            t = zF0;
            o();
        }
        g.h(z);
    }

    public static void o() {
        int i2;
        if (g == null || (i2 = r) <= 0) {
            return;
        }
        int iRound = Math.round((i2 * 21.0f) / 640.0f);
        float f2 = iRound;
        int iRound2 = Math.round(4.6f * f2);
        int iRound3 = Math.round((f2 * 2.0f) + (1.5f * f2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g.getLayoutParams();
        layoutParams.width = iRound2;
        layoutParams.height = iRound3;
        layoutParams.leftMargin = Math.round(((r * 497.0f) / 640.0f) - (iRound2 / 2.0f));
        layoutParams.topMargin = Math.round(((s * 229.0f) / 448.0f) - f2);
        b bVar = g;
        bVar.a = iRound;
        bVar.setLayoutParams(layoutParams);
    }

    public static void p(SAMP samp) {
        if (samp.ui == null) {
            return;
        }
        if (a == 0 || SystemClock.uptimeMillis() >= a) {
            samp.ui._sendButtonPanelKey(10);
            a = SystemClock.uptimeMillis() + 3500;
            Handler handler = d;
            Runnable runnable = u;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 250L);
        }
    }

    public static void q(JSONObject jSONObject) {
        if (jSONObject.has("it")) {
            k = jSONObject.optString("it", "").trim();
            l = jSONObject.optString(BeanUtil.PREFIX_GETTER_IS, "");
            m = jSONObject.optString("ii", "mao");
            String strOptString = jSONObject.optString("ia", "");
            if (!strOptString.startsWith("/")) {
                strOptString = "/entrar";
            }
            n = strOptString;
            try {
                c = ok.j((!"/carona".equals(strOptString) || Ajustes.M()) ? "interagir" : "carona");
            } catch (Throwable unused) {
                c = ExifInterface.LONGITUDE_EAST;
            }
            j = !r0.isEmpty();
            b bVar = g;
            if (bVar != null) {
                bVar.k();
            }
            n();
        }
    }

    public static int r() {
        try {
            if (PainelVeiculo.i0()) {
                float[] fArr = b;
                if (PainelVeiculo.nLer(fArr) && fArr[0] != 0.0f) {
                    return fArr[1] != 0.0f ? 1 : 0;
                }
            }
        } catch (Throwable unused) {
        }
        return -1;
    }

    public static void s() {
        Activity activity;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - o < 650 || (activity = e) == null) {
            return;
        }
        o = jUptimeMillis;
        try {
            SAMP samp = (SAMP) activity;
            if ("/carona".equals(n)) {
                p(samp);
            } else {
                UI ui = samp.ui;
                if (ui != null) {
                    ui._chatSend(n);
                }
            }
            Log.i("BCUI", "interagir: " + k + " -> " + n);
        } catch (Throwable th) {
            Log.w("BCUI", "interagir enviar: " + th);
        }
        b bVar = g;
        if (bVar != null) {
            bVar.i();
        }
    }

    public static void t(Activity activity) {
        if (h || activity == null) {
            return;
        }
        try {
            e = activity;
            p = activity.getResources().getDisplayMetrics().density;
            try {
                q = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
            } catch (Throwable unused) {
                q = Typeface.create("sans-serif-condensed", 1);
            }
            FrameLayout frameLayout = new FrameLayout(activity);
            f = frameLayout;
            frameLayout.setClickable(false);
            f.setFocusable(false);
            f.setFocusableInTouchMode(false);
            f.setClipChildren(false);
            b bVar = new b(activity);
            g = bVar;
            bVar.setVisibility(8);
            f.addView(g, new FrameLayout.LayoutParams(1, 1, 51));
            activity.addContentView(f, new ViewGroup.LayoutParams(-1, -1));
            h = true;
            int i2 = activity.getResources().getDisplayMetrics().widthPixels;
            int i3 = activity.getResources().getDisplayMetrics().heightPixels;
            x(Math.max(i2, i3), Math.min(i2, i3));
            Log.i("BCUI", "botão de interagir pronto");
        } catch (Throwable th) {
            Log.e("BCUI", "o botão de interagir não ligou", th);
        }
    }

    public static void u() {
        try {
            c = ok.j((!"/carona".equals(n) || Ajustes.M()) ? "interagir" : "carona");
            b bVar = g;
            if (bVar != null) {
                bVar.postInvalidate();
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean v() {
        b bVar = g;
        return bVar != null && bVar.b && bVar.getVisibility() == 0;
    }

    public static void w() {
        k = "";
        j = false;
        a = 0L;
        d.removeCallbacks(u);
        n();
    }

    public static void x(int i2, int i3) {
        if (!h || i2 <= 0 || i3 <= 0) {
            return;
        }
        r = i2;
        s = i3;
        o();
    }

    public static boolean y(KeyEvent keyEvent) {
        Activity activity;
        SAMP samp;
        UI ui;
        b bVar;
        try {
            int keyCode = keyEvent.getKeyCode();
            if ((keyCode == 33 || keyCode == 34) && v() && (activity = e) != null && (ui = (samp = (SAMP) activity).ui) != null && !ui.getKeyboardState() && !samp.ui.getDialogState()) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    b bVar2 = g;
                    if (bVar2 != null) {
                        bVar2.e(true);
                    }
                    s();
                } else if (keyEvent.getAction() == 1 && (bVar = g) != null) {
                    bVar.e(false);
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean z(boolean z, boolean z2, boolean z3) {
        Activity activity;
        SAMP samp;
        UI ui;
        b bVar;
        try {
            if (v() && (activity = e) != null && (ui = (samp = (SAMP) activity).ui) != null && !ui.getKeyboardState() && !samp.ui.getDialogState()) {
                if (z2) {
                    b bVar2 = g;
                    if (bVar2 != null) {
                        bVar2.e(true);
                    }
                    s();
                } else if (z3 && (bVar = g) != null) {
                    bVar.e(false);
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
