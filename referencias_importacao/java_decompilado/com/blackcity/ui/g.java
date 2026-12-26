package com.blackcity.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import bc.ah;
import bc.gj;
import bc.vj;
import bc.xh;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.blackcity.ui.a;
import com.bumptech.glide.load.Key;
import com.imperiocity.tools.ArmasHUD;
import com.imperiocity.tools.ConfigNovo;
import com.imperiocity.tools.HudOriginal;
import com.imperiocity.tools.InteragirPorta;
import com.sampmobilerp.game.SAMP;
import com.sampmobilerp.game.ui.UI;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.schabi.newpipe.extractor.stream.Stream;
import org.slf4j.Marker;

/* loaded from: classes.dex */
public abstract class g {
    public static LinearLayout A;
    public static final View[] B;
    public static int B0;
    public static final ImageView[] C;
    public static long C0;
    public static final View[] D;
    public static int D0;
    public static final TextView[] E;
    public static int E0;
    public static final View[] F;
    public static final ImageView[] G;
    public static boolean G0;
    public static final View[] H;
    public static LinearLayout H0;
    public static FrameLayout I;
    public static FrameLayout I0;
    public static FrameLayout J;
    public static int J0;
    public static ImageView K;
    public static int K0;
    public static ImageView L;
    public static long L0;
    public static FrameLayout M0;
    public static ImageView N;
    public static ImageView N0;
    public static TextView O;
    public static ImageView O0;
    public static TextView P;
    public static TextView P0;
    public static TextView Q;
    public static boolean Q0;
    public static TextView R;
    public static ObjectAnimator R0;
    public static TextView S;
    public static long S0;
    public static TextView T;
    public static boolean T0;
    public static TextView U;
    public static LinearLayout U0;
    public static TextView V;
    public static TextView W;
    public static TextView X;
    public static ImageView Y;
    public static ImageView Z;
    public static ImageView a0;
    public static final String[][] b;
    public static LinearLayout b0;
    public static boolean b1;
    public static LinearLayout c0;
    public static final String[][] d;
    public static LinearLayout d0;
    public static LinearLayout e0;
    public static boolean e1;
    public static c0 f0;
    public static Activity i;
    public static boolean j;
    public static boolean j1;
    public static boolean k1;
    public static boolean m0;
    public static FrameLayout n;
    public static boolean n1;
    public static View o;
    public static boolean o0;
    public static View p;
    public static ImageView q;
    public static int q1;
    public static ImageView r;
    public static ImageView s;
    public static boolean t;
    public static TextView u;
    public static LinearLayout v;
    public static LinearLayout w;
    public static LinearLayout x;
    public static LinearLayout y;
    public static LinearLayout z;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final int[] c = {1, 2, 4, 32};
    public static final int[] e = {0, 0};
    public static final String[][] f = {new String[]{"adm", "ADM"}, new String[]{"vip", "VIP"}, new String[]{"policial", "POLÍCIA"}, new String[]{"medico", "SOCORRO"}, new String[]{"mineiro", "MINA"}, new String[]{"mecanico", "OFICINA"}, new String[]{"entregador", "ENTREGAS"}, new String[]{"cozinheiro", "COZINHA"}, new String[]{"vendedor", "VENDAS"}, new String[]{"reporter", "JORNAL"}, new String[]{"instrutor", "AUTOESCOLA"}, new String[]{"exercito", "QUARTEL"}, new String[]{"prefeito", "PREFEITURA"}, new String[]{"leiloeiro", "LEILÃO"}};
    public static String g = "";
    public static final ArrayList h = new ArrayList();
    public static float k = 1.0f;
    public static Typeface l = Typeface.DEFAULT_BOLD;
    public static String m = "";
    public static int M = 0;
    public static final String[] g0 = {"vida.png", "colete.png", "fome.png", "sede.png"};
    public static final int[] h0 = {-1754827, -3547662, -14220, -8406808};
    public static final int[] i0 = {-45747, -7358490, -23990, -10832641};
    public static final LinearLayout[] j0 = new LinearLayout[4];
    public static final ImageView[] k0 = new ImageView[4];
    public static final c0[] l0 = new c0[4];
    public static boolean n0 = true;
    public static int p0 = Integer.MIN_VALUE;
    public static int q0 = -1;
    public static int r0 = -1;
    public static int s0 = 0;
    public static int t0 = 0;
    public static int u0 = 0;
    public static int v0 = 0;
    public static int w0 = -1;
    public static int x0 = 0;
    public static final int[] y0 = {-1, -1, -1, -1};
    public static final int[] z0 = {-1, -1, -1, -1};
    public static String A0 = "";
    public static int F0 = -1;
    public static final LinearLayout[] V0 = new LinearLayout[6];
    public static final View[] W0 = new View[6];
    public static final TextView[] X0 = new TextView[6];
    public static final ObjectAnimator[] Y0 = new ObjectAnimator[6];
    public static int Z0 = -1;
    public static int a1 = -1;
    public static final Runnable c1 = new w();
    public static final Runnable d1 = new x();
    public static final Runnable f1 = new y();
    public static final Runnable g1 = new b();
    public static final Runnable h1 = new e();
    public static final Runnable i1 = new RunnableC0020g();
    public static final Runnable l1 = new j();
    public static final Runnable m1 = new l();
    public static final Runnable o1 = new o();
    public static int p1 = -1;
    public static final Runnable r1 = new p();
    public static final Runnable s1 = new s();

    public class a implements a.h {
        @Override // com.blackcity.ui.a.h
        public void a(String str, int i) {
            g.p1(str, i);
        }
    }

    public class a0 implements View.OnLayoutChangeListener {

        public class a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ int b;

            public a(int i, int i2) {
                this.a = i;
                this.b = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.c1(this.a, this.b);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 <= 0 || i10 <= 0) {
                return;
            }
            if (i9 == g.D0 && i10 == g.E0) {
                return;
            }
            int unused = g.D0 = i9;
            int unused2 = g.E0 = i10;
            g.a.post(new a(i9, i10));
        }
    }

    public class b implements Runnable {

        public class a extends AnimatorListenerAdapter {
            public a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                g.U.setVisibility(8);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.U == null) {
                return;
            }
            g.U.animate().alpha(0.0f).setStartDelay(0L).setDuration(300L).setListener(new a()).start();
        }
    }

    public class b0 implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.p1("mapa", 0);
        }
    }

    public class c implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                Log.i("BCVoz", "TAP mic (down), ptt=" + Voz.q());
                long unused = g.S0 = SystemClock.uptimeMillis();
                boolean unused2 = g.T0 = false;
                g.a.postDelayed(g.h1, 600L);
                if (Voz.q()) {
                    Voz.s();
                }
                view.setScaleX(0.94f);
                view.setScaleY(0.94f);
                return true;
            }
            if (actionMasked != 1 && actionMasked != 3) {
                return true;
            }
            g.a.removeCallbacks(g.h1);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            if (Voz.q()) {
                Voz.r();
            } else if (!g.T0 && SystemClock.uptimeMillis() - g.S0 < 600) {
                Log.i("BCVoz", "TAP mic (toque): chamando Voz.alternar()");
                if (!g.j1) {
                    boolean unused3 = g.n1 = true;
                    g.b1();
                    g.a.removeCallbacks(g.o1);
                    g.a.postDelayed(g.o1, 4000L);
                }
                Voz.n();
            }
            return true;
        }
    }

    public static final class c0 extends View {
        public final Paint a;
        public final Paint b;
        public final Paint c;
        public final RectF d;
        public float e;
        public float f;
        public ValueAnimator g;
        public final Paint h;
        public float i;
        public float j;
        public int k;
        public ValueAnimator l;
        public ValueAnimator m;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                c0.this.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        }

        public class b implements ValueAnimator.AnimatorUpdateListener {
            public b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                c0.this.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c0.this.invalidate();
            }
        }

        public class c implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ boolean a;

            public c(boolean z) {
                this.a = z;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - fFloatValue;
                c0.this.i = f;
                c0.this.j = this.a ? fFloatValue : -1.0f;
                if (!this.a) {
                    c0.this.setTranslationX(((float) Math.sin(fFloatValue * 3.141592653589793d * 6.0d)) * g.k * 2.2f * f);
                }
                c0.this.invalidate();
            }
        }

        public class d extends AnimatorListenerAdapter {
            public d() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                c0.this.i = 0.0f;
                c0.this.j = -1.0f;
                c0.this.setTranslationX(0.0f);
                c0.this.invalidate();
            }
        }

        public c0(Context context, int i) {
            super(context);
            Paint paint = new Paint(1);
            this.a = paint;
            Paint paint2 = new Paint(1);
            this.b = paint2;
            Paint paint3 = new Paint(1);
            this.c = paint3;
            this.d = new RectF();
            this.e = -1.0f;
            this.h = new Paint(1);
            this.j = -1.0f;
            this.k = -1;
            paint.setColor(-1728053248);
            paint2.setColor(i);
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setStrokeWidth(Math.max(1.0f, g.k * 0.6f));
            paint3.setColor(872415231);
            setFocusable(false);
            setFocusableInTouchMode(false);
            setClickable(false);
        }

        public void d(int i) {
            if (this.b.getColor() != i) {
                this.b.setColor(i);
                invalidate();
            }
        }

        public final void e(boolean z) {
            this.k = z ? -1 : -19641;
            ValueAnimator valueAnimator = this.l;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.l = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(z ? 650L : 420L);
            this.l.addUpdateListener(new c(z));
            this.l.addListener(new d());
            this.l.start();
        }

        public void f(boolean z) {
            ValueAnimator valueAnimator = this.m;
            if (z == (valueAnimator != null)) {
                return;
            }
            if (!z) {
                valueAnimator.cancel();
                this.m = null;
                setAlpha(1.0f);
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.35f);
            this.m = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(450L);
            this.m.setRepeatMode(2);
            this.m.setRepeatCount(-1);
            this.m.addUpdateListener(new a());
            this.m.start();
        }

        public void g(float f, boolean z) {
            float fMax = Math.max(0.0f, Math.min(1.0f, f));
            if (Math.abs(fMax - this.e) < 0.003f) {
                return;
            }
            float f2 = this.e;
            float f3 = f2 < 0.0f ? fMax : this.f;
            boolean z2 = f2 >= 0.0f && fMax > f2 + 0.003f;
            boolean z3 = f2 >= 0.0f && fMax < f2 - 0.003f;
            this.e = fMax;
            if (z && (z2 || z3)) {
                e(z2);
            }
            ValueAnimator valueAnimator = this.g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (!z || f3 == fMax) {
                this.f = fMax;
                invalidate();
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, fMax);
            this.g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(350L);
            this.g.addUpdateListener(new b());
            this.g.start();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            float f = height / 2.0f;
            this.d.set(0.0f, 0.0f, width, height);
            canvas.drawRoundRect(this.d, f, f, this.a);
            float f2 = this.f;
            if (f2 > 0.0f) {
                this.d.set(0.0f, 0.0f, Math.max(height, f2 * width), height);
                canvas.drawRoundRect(this.d, f, f, this.b);
                if (this.i > 0.0f) {
                    this.h.setShader(null);
                    this.h.setColor((this.k & ViewCompat.MEASURED_SIZE_MASK) | (((int) (this.i * 150.0f)) << 24));
                    canvas.drawRoundRect(this.d, f, f, this.h);
                    if (this.j >= 0.0f) {
                        float fMax = Math.max(height, this.f * width);
                        float f3 = this.j * fMax;
                        float f4 = 3.0f * height;
                        this.h.setShader(new LinearGradient(f3 - f4, 0.0f, f3 + f4, 0.0f, new int[]{ViewCompat.MEASURED_SIZE_MASK, -855638017, ViewCompat.MEASURED_SIZE_MASK}, (float[]) null, Shader.TileMode.CLAMP));
                        canvas.save();
                        canvas.clipRect(0.0f, 0.0f, fMax, height);
                        canvas.drawRoundRect(this.d, f, f, this.h);
                        canvas.restore();
                        this.h.setShader(null);
                    }
                }
            }
            this.d.set(0.0f, 0.0f, width, height);
            canvas.drawRoundRect(this.d, f, f, this.c);
        }
    }

    public class d implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = !Voz.q();
            Voz.x(z);
            g.P0.setText(z ? "SEGURAR" : "ABERTO");
            int unused = g.J0 = z ? 1 : 0;
            try {
                Ajustes.G("microfone", z ? "1" : "0");
            } catch (Throwable unused2) {
            }
            g.m0(z ? "Voz: segure o botão pra falar" : "Voz: microfone aberto", 1);
        }
    }

    public class e implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            boolean unused = g.T0 = true;
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g.k1(this.a);
            } catch (Throwable th) {
                Log.w("BCUI", "vozSala: " + th);
            }
        }
    }

    /* renamed from: com.blackcity.ui.g$g, reason: collision with other inner class name */
    public class RunnableC0020g implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (g.Z0 != g.a1) {
                int unused = g.a1 = g.Z0;
                g.A0("/hud voz " + g.a1);
            }
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ boolean a;

        public h(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean z = true;
                boolean z2 = this.a && g.J0 != 2;
                if (g.H0 != null) {
                    g.H0.setVisibility(z2 ? 0 : 8);
                }
                if (!z2 && g.U0 != null) {
                    g.U0.setVisibility(8);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("botão do MIC ");
                sb.append(z2 ? "NA TELA" : "escondido");
                sb.append(" (direito=");
                sb.append(this.a);
                sb.append(", modo=");
                sb.append(g.J0);
                sb.append(", camada=");
                if (g.I0 == null || g.I0.getVisibility() != 0) {
                    z = false;
                }
                sb.append(z);
                sb.append(")");
                Log.i("BCVoz", sb.toString());
            } catch (Throwable unused) {
            }
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ int a;

        public i(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int unused = g.J0 = Math.max(0, Math.min(2, this.a));
                if (g.J0 != 2) {
                    if (Voz.q() != (g.J0 == 1)) {
                        Voz.x(g.J0 == 1);
                    }
                }
                if (g.P0 != null) {
                    g.P0.setText(g.J0 == 1 ? "SEGURAR" : "ABERTO");
                }
                g.s1(g.Q0);
            } catch (Throwable th) {
                Log.w("BCUI", "micPreferencia: " + th);
            }
        }
    }

    public class j implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            g.X0();
        }
    }

    public class k implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            g.p1("mapa", 0);
        }
    }

    public class l implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (!g.j || g.r0 < 3 || Voz.E()) {
                return;
            }
            Log.i("BCVoz", "token de voz não veio pelo /hud vz: repetindo o /hud pronto");
            StringBuilder sb = new StringBuilder();
            sb.append("/hud pronto ");
            sb.append(PainelVeiculo.i0() ? ExifInterface.GPS_MEASUREMENT_3D : ExifInterface.GPS_MEASUREMENT_2D);
            sb.append(Stream.ID_UNKNOWN);
            sb.append(2);
            g.A0(sb.toString());
        }
    }

    public class m implements Runnable {
        public final /* synthetic */ boolean a;

        public m(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean unused = g.j1 = this.a;
                boolean unused2 = g.n1 = false;
                g.a.removeCallbacks(g.o1);
                if (!this.a) {
                    boolean unused3 = g.k1 = false;
                }
                g.b1();
                g.B0();
            } catch (Throwable unused4) {
            }
        }
    }

    public class n implements Runnable {
        public final /* synthetic */ boolean a;

        public n(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean unused = g.k1 = this.a;
                g.b1();
                g.B0();
            } catch (Throwable unused2) {
            }
        }
    }

    public class o implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            boolean unused = g.n1 = false;
            g.b1();
        }
    }

    public class p implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (g.p1 >= 0) {
                g.z0(g.p1);
            }
        }
    }

    public class q implements View.OnTouchListener {
        public final /* synthetic */ View a;

        public q(View view) {
            this.a = view;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.a.animate().scaleX(0.86f).scaleY(0.86f).setDuration(80L).setListener(null).start();
                return false;
            }
            if (actionMasked != 1 && actionMasked != 3) {
                return false;
            }
            this.a.animate().scaleX(1.0f).scaleY(1.0f).setDuration(140L).setListener(null).start();
            return false;
        }
    }

    public class r implements View.OnClickListener {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;

        public r(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.p1(this.a, this.b);
        }
    }

    public class s implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (g.G0 && g.J != null && g.J.getVisibility() == 0) {
                    int[] iArrZ = HudEditor.z();
                    int i = 0;
                    if (iArrZ != null) {
                        i = iArrZ[0];
                    }
                    if (i != g.M) {
                        Drawable drawableI0 = g.I0(g.i, "armas/" + i + ".png");
                        if (drawableI0 != null) {
                            g.K.setImageDrawable(drawableI0);
                            int unused = g.M = i;
                        }
                    }
                }
            } catch (Throwable th) {
                Log.w("BCUI", "HUD arma: " + th);
            }
            g.a.postDelayed(this, 200L);
        }
    }

    public class t implements Runnable {
        public final /* synthetic */ TextView a;

        public t(TextView textView) {
            this.a = textView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.n != null) {
                g.n.removeView(this.a);
            }
        }
    }

    public class u implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.p1("celular", 0);
        }
    }

    public class v implements Runnable {
        public final /* synthetic */ boolean a;

        public v(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (g.J != null) {
                    g.J.setVisibility(8);
                }
                if (g.r != null) {
                    g.V0(g.r, this.a);
                }
                if (g.u != null) {
                    g.V0(g.u, this.a);
                }
            } catch (Throwable th) {
                Log.w("BCUI", "zona segura: " + th);
            }
        }
    }

    public class w implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (g.B0 >= 3) {
                return;
            }
            g.c0();
            boolean unused = g.e1 = false;
            StringBuilder sb = new StringBuilder();
            sb.append("/hud pronto ");
            sb.append(PainelVeiculo.i0() ? ExifInterface.GPS_MEASUREMENT_3D : ExifInterface.GPS_MEASUREMENT_2D);
            sb.append(Stream.ID_UNKNOWN);
            sb.append(2);
            g.A0(sb.toString());
            g.a.removeCallbacks(g.d1);
            g.a.postDelayed(g.d1, 6000L);
        }
    }

    public class x implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (g.e1) {
                return;
            }
            g.c1.run();
        }
    }

    public class y implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                g.i0();
                com.blackcity.ui.h.B();
                boolean z = false;
                com.blackcity.ui.a.q(!PainelVeiculo.f0());
                Activity activity = g.i;
                if (g.G0 && !PainelVeiculo.f0()) {
                    z = true;
                }
                com.blackcity.ui.b.j(activity, z);
                Activity unused = g.i;
                boolean unused2 = g.G0;
                HudEditor.e0();
                if (g.G0) {
                    g.i1();
                }
            } catch (Throwable th) {
                Log.w("BCUI", "HUD: " + th);
            }
            g.a.postDelayed(this, 400L);
        }
    }

    public class z implements Runnable {
        public final /* synthetic */ JSONObject a;

        public z(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.l0(this.a);
        }
    }

    static {
        String[][] strArr = {new String[]{"presente.png", "PRÊMIOS", "recompensas"}, new String[]{"passe.png", "PASSE IMPÉRIO", "passe"}, new String[]{"loja.png", "LOJA", "loja"}, new String[]{"mochila.png", "MOCHILA", "mochila"}};
        b = strArr;
        String[][] strArr2 = {new String[]{"dancas.png", "DANÇAS", "animacoes"}, new String[]{"camera.png", "CÂMERA", "camera"}};
        d = strArr2;
        B = new View[strArr.length];
        C = new ImageView[strArr.length];
        D = new View[strArr.length];
        E = new TextView[strArr.length];
        F = new View[strArr2.length];
        G = new ImageView[strArr2.length];
        H = new View[strArr2.length];
    }

    public static void A0(String str) {
        Activity activity = i;
        if (activity == null) {
            return;
        }
        try {
            UI ui = ((SAMP) activity).ui;
            if (ui != null) {
                ui._chatSend(str);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "HUD enviar: " + th);
        }
    }

    public static void B0() {
        Z0 = !j1 ? 0 : k1 ? 2 : 1;
        Handler handler = a;
        Runnable runnable = i1;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 250L);
    }

    public static String C0() {
        StringBuilder sb = new StringBuilder();
        sb.append(m0 ? "r" : "-");
        sb.append(n0 ? "v" : "-");
        sb.append(o0 ? "o" : "-");
        sb.append(Ponte.N() ? "c" : "-");
        sb.append(G0 ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : "-");
        sb.append(" nv");
        sb.append(r0);
        sb.append(Voz.E() ? " mic" : " -");
        sb.append(" m");
        sb.append(J0);
        sb.append(" b");
        LinearLayout linearLayout = H0;
        int i2 = 0;
        sb.append((linearLayout == null || linearLayout.getVisibility() != 0) ? 0 : 1);
        FrameLayout frameLayout = I0;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            i2 = 1;
        }
        sb.append(i2);
        sb.append(" mm");
        sb.append(Minimapa.P() ? 1 : 0);
        return sb.toString();
    }

    public static void D0(View view, String str, int i2) {
        try {
            if (n != null && view != null && i != null && view.getWidth() != 0) {
                TextView textView = new TextView(i);
                textView.setText(str);
                textView.setTextColor(i2);
                textView.setTypeface(l);
                textView.setTextSize(0, Math.max(12.0f, view.getHeight() * 0.95f));
                float f2 = k;
                textView.setShadowLayer(2.0f * f2, 0.0f, f2 * 0.6f, -872415232);
                m1(textView);
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr);
                n.getLocationOnScreen(iArr2);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 51);
                layoutParams.leftMargin = ((iArr[0] - iArr2[0]) + view.getWidth()) - ((int) (k * 6.0f));
                layoutParams.topMargin = (iArr[1] - iArr2[1]) - ((int) (view.getHeight() * 0.6f));
                n.addView(textView, layoutParams);
                textView.setScaleX(0.6f);
                textView.setScaleY(0.6f);
                textView.animate().translationY((-k) * 26.0f).scaleX(1.1f).scaleY(1.1f).alpha(0.0f).setDuration(1100L).setInterpolator(new DecelerateInterpolator()).withEndAction(new t(textView)).start();
            }
        } catch (Throwable unused) {
        }
    }

    public static Drawable E0(float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1290595045, -1291319286});
        gradientDrawable.setCornerRadius(f2);
        gradientDrawable.setStroke(Math.max(1, h1(1.0f)), -2132030079);
        return gradientDrawable;
    }

    public static Drawable F0(int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{1088018905, 450484697, 14277081});
        gradientDrawable.setGradientRadius(Math.max(1.0f, i2 / 2.0f));
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1289870804, -1509159404, -1291187182});
        gradientDrawable2.setShape(1);
        gradientDrawable2.setStroke(Math.max(1, Math.round(k * 1.6f)), -2500135);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        int iH1 = h1(3.0f);
        layerDrawable.setLayerInset(1, iH1, iH1, iH1, iH1);
        return layerDrawable;
    }

    public static Drawable G0(float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-434233046, -435549426, -435878650});
        gradientDrawable.setCornerRadius(f2);
        gradientDrawable.setStroke(Math.max(1, Math.round(k * 1.4f)), -420754047);
        return gradientDrawable;
    }

    public static Drawable H0() {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{2048795180, 1795952148, -2146825198});
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke(Math.max(1, Math.round(k * 1.2f)), 872415231);
        return gradientDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Drawable I0(Context context, String str) {
        Bitmap bitmapDecodeStream;
        if (!str.matches("armas/([0-9]|1[0-8]|2[1-9]|3[0-9]|4[0-6])[.]png")) {
            File file = new File(context.getExternalFilesDir(null), "bc_hud/" + str);
            if (file.isFile()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
                    try {
                        fileInputStream.close();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            } else {
                bitmapDecodeStream = null;
            }
        }
        if (bitmapDecodeStream == null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("bc_hud/" + str);
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    inputStreamOpen.close();
                    throw th2;
                }
            } catch (Throwable unused2) {
                Log.w("BCUI", "HUD sem o ícone " + str);
            }
        }
        if (bitmapDecodeStream == null) {
            return null;
        }
        return new BitmapDrawable(context.getResources(), bitmapDecodeStream);
    }

    public static void J0() {
        int i2;
        if (!j || (i2 = D0) <= 0) {
            return;
        }
        c1(i2, E0);
    }

    public static void K0(Activity activity) {
        if (j || activity == null) {
            return;
        }
        try {
            i = activity;
            k = activity.getResources().getDisplayMetrics().density;
            try {
                l = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
            } catch (Throwable unused) {
                l = Typeface.create("sans-serif-condensed", 1);
            }
            try {
                m = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName;
            } catch (Throwable unused2) {
                m = "";
            }
            if (m == null) {
                m = "";
            }
            t0(activity);
            Minimapa.b0(activity, new k());
            PainelVeiculo.c0(activity);
            VelocimetroImperio.install(activity);
            ToqueBotoes.j(activity);
            Analogico.h(activity);
            com.blackcity.ui.h.t(activity);
            Armas.B(activity);
            VooBotoes.g(activity);
            TecladoMouse.Q(activity);
            TelaoMundo.j0(activity);
            Voz.w(activity);
            activity.addContentView(n, new ViewGroup.LayoutParams(-1, -1));
            BcHud.ligar(activity);
            try {
                ImageView imageView = new ImageView(activity);
                s = imageView;
                imageView.setImageDrawable(I0(activity, I0(activity, "cel_celular.png") == null ? "celular.png" : "cel_celular.png"));
                s.setScaleType(ImageView.ScaleType.FIT_CENTER);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(-1290924008);
                gradientDrawable.setStroke(Math.max(1, h1(1.2f)), -856895872);
                s.setBackground(gradientDrawable);
                int iH1 = h1(7.0f);
                s.setPadding(iH1, iH1, iH1, iH1);
                s.setContentDescription("CELULAR");
                s.setVisibility(8);
                s.setOnClickListener(new u());
                int iH12 = h1(44.0f);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iH12, iH12, 53);
                layoutParams.topMargin = h1(8.0f);
                layoutParams.rightMargin = h1(10.0f);
                FrameLayout frameLayout = new FrameLayout(activity);
                frameLayout.setClickable(false);
                frameLayout.addView(s, layoutParams);
                activity.addContentView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            } catch (Throwable th) {
                Log.w("BCUI", "celular reserva: " + th);
            }
            View view = I0;
            if (view != null) {
                activity.addContentView(view, new ViewGroup.LayoutParams(-1, -1));
            }
            j = true;
            a1();
            Handler handler = a;
            handler.postDelayed(f1, 400L);
            HudEditor.a0(activity);
            HudEditor.y(activity);
            B0 = 0;
            handler.postDelayed(c1, 1500L);
            Log.i("BCUI", "HUD do Rio ligada (" + b.length + " ícones no topo, " + d.length + " na esquerda)");
        } catch (Throwable th2) {
            Log.e("BCUI", "a HUD não ligou", th2);
        }
    }

    public static int L0(int i2, int i3, int i4) {
        return Math.max(i3, Math.min(i4, i2));
    }

    public static boolean M0(String str) {
        int iX0;
        JSONObject jSONObject;
        String strNormalizar = InteragirPorta.normalizar(str);
        if (strNormalizar == null || (iX0 = x0(strNormalizar)) < 0) {
            return false;
        }
        String strS0 = s0(strNormalizar.substring(iX0).trim());
        try {
            jSONObject = new JSONObject(strS0);
        } catch (Throwable unused) {
            Log.w("BCUI", "HUD: linha que não abre: " + strS0);
        }
        if (SomCombate.f(jSONObject)) {
            return true;
        }
        a.post(new z(jSONObject));
        return true;
    }

    public static void N0(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.leftMargin == i2) {
                return;
            }
            marginLayoutParams.leftMargin = i2;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void O0(View view, int i2, int i3) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.leftMargin = i2;
        layoutParams.rightMargin = i3;
        view.setLayoutParams(layoutParams);
    }

    public static Bitmap P0(int i2, boolean z2) {
        Bitmap bitmapQ0 = Q0(i2);
        if (!z2) {
            return bitmapQ0;
        }
        Canvas canvas = new Canvas(bitmapQ0);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        float width = bitmapQ0.getWidth();
        paint.setStrokeWidth(0.13f * width);
        paint.setColor(-872415232);
        float f2 = width * 0.22f;
        float f3 = width * 0.16f;
        float f4 = width * 0.8f;
        float f5 = width * 0.86f;
        canvas.drawLine(f2, f3, f4, f5, paint);
        paint.setStrokeWidth(width * 0.065f);
        paint.setColor(i2 | ViewCompat.MEASURED_STATE_MASK);
        canvas.drawLine(f2, f3, f4, f5, paint);
        return bitmapQ0;
    }

    public static Bitmap Q0(int i2) {
        int iH1 = h1(44.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iH1, iH1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(i2);
        float f2 = iH1;
        float f3 = f2 / 2.0f;
        float f4 = f2 * 0.13f;
        paint.setStyle(Paint.Style.FILL);
        float f5 = (0.28f * f2) / 2.0f;
        float f6 = (0.4f * f2) + f4;
        canvas.drawRoundRect(new RectF(f3 - f5, f4, f3 + f5, f6), f5, f5, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(0.06f * f2);
        paint.setStrokeCap(Paint.Cap.ROUND);
        float f7 = 0.24f * f2;
        float f8 = f6 + f7;
        canvas.drawArc(new RectF(f3 - f7, f6 - f7, f7 + f3, f8), 0.0f, 180.0f, false, paint);
        float f9 = f8 + f4;
        canvas.drawLine(f3, f8, f3, f9, paint);
        float f10 = f2 * 0.15f;
        canvas.drawLine(f3 - f10, f9, f3 + f10, f9, paint);
        return bitmapCreateBitmap;
    }

    public static void R0(int i2) {
        a.post(new i(i2));
    }

    public static String S0(long j2) {
        String string = Long.toString(Math.abs(j2));
        StringBuilder sb = new StringBuilder(string.length() + 4);
        if (j2 < 0) {
            sb.append('-');
        }
        for (int i2 = 0; i2 < string.length(); i2++) {
            if (i2 > 0 && (string.length() - i2) % 3 == 0) {
                sb.append(CoreConstants.DOT);
            }
            sb.append(string.charAt(i2));
        }
        return sb.toString();
    }

    public static void T0() {
        View view = p;
        if (view != null) {
            if (Minimapa.P()) {
            }
            view.setVisibility(8);
        }
    }

    public static void U0(String str) {
        if (str == null) {
            str = "";
        }
        if (str.equals(g) || A == null || i == null) {
            return;
        }
        g = str;
        Iterator it = h.iterator();
        while (it.hasNext()) {
            A.removeView((View) it.next());
        }
        h.clear();
        if (str.isEmpty()) {
            return;
        }
        String[] strArrSplit = str.split(",");
        for (int i2 = 0; i2 < strArrSplit.length && i2 < 4; i2++) {
            String strTrim = strArrSplit[i2].trim();
            if (!strTrim.isEmpty()) {
                LinearLayout linearLayout = new LinearLayout(i);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.setClipChildren(false);
                m1(linearLayout);
                FrameLayout frameLayout = new FrameLayout(i);
                frameLayout.setClipChildren(false);
                m1(frameLayout);
                ImageView imageView = new ImageView(i);
                imageView.setImageDrawable(I0(i, "cargo_" + strTrim + ".png"));
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                frameLayout.addView(imageView, new FrameLayout.LayoutParams(1, 1, 17));
                boolean z2 = strTrim.equals("adm") || strTrim.equals("vip");
                TextView textViewO1 = o1(i, l1(strTrim), z2 ? -14276 : -1);
                textViewO1.setLetterSpacing(0.06f);
                linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(1, 1));
                linearLayout.addView(textViewO1, new LinearLayout.LayoutParams(-2, -2));
                r0(linearLayout, frameLayout, "cargo_" + strTrim, 0);
                linearLayout.setTag(new Object[]{frameLayout, imageView, textViewO1, Boolean.valueOf(z2)});
                LinearLayout linearLayout2 = A;
                ArrayList arrayList = h;
                linearLayout2.addView(linearLayout, arrayList.size(), new LinearLayout.LayoutParams(-2, -2));
                arrayList.add(linearLayout);
                if (z2) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 1.0f, 0.72f);
                    objectAnimatorOfFloat.setDuration(1100L);
                    objectAnimatorOfFloat.setRepeatMode(2);
                    objectAnimatorOfFloat.setRepeatCount(-1);
                    objectAnimatorOfFloat.start();
                }
            }
        }
        int i3 = E0;
        if (i3 > 0) {
            c1(D0, i3);
        }
        Log.i("BCUI", "HUD cargos: " + str);
    }

    public static void V0(View view, boolean z2) {
        int i2 = z2 ? 0 : 8;
        if (view == null || view.getVisibility() == i2) {
            return;
        }
        view.setVisibility(i2);
    }

    public static String W0() {
        return A0;
    }

    public static void X0() {
        if (!j || r0 < 3 || Voz.E()) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i2 = K0;
        if (i2 < 4) {
            long j2 = L0;
            if (j2 == 0 || jUptimeMillis - j2 >= 30000) {
                K0 = i2 + 1;
                L0 = jUptimeMillis;
                Log.i("BCVoz", "nível " + r0 + " sem token de voz: pedindo (" + K0 + ")");
                A0("/hud vz");
                Handler handler = a;
                Runnable runnable = m1;
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, 6000L);
            }
        }
    }

    public static void Y0() {
        if (!j || r0 < 3 || Voz.E()) {
            return;
        }
        Handler handler = a;
        Runnable runnable = l1;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 4000L);
    }

    public static void Z0(int i2) {
        for (int i3 = 0; i3 < b.length; i3++) {
            o0(D[i3], c[i3], i2);
        }
        for (int i4 = 0; i4 < d.length; i4++) {
            o0(H[i4], e[i4], i2);
        }
    }

    public static void a(String str) {
        p1(str, 0);
    }

    public static void a1() {
        StringBuilder sb;
        String strS0;
        int i2;
        int[] iArr;
        int i3;
        if (n == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "R$ ");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-13648049), 0, 2, 33);
        int i4 = p0;
        spannableStringBuilder.append((CharSequence) S0(i4 == Integer.MIN_VALUE ? 0L : i4));
        q1(P, spannableStringBuilder);
        q1(Q, S0(Math.max(0, q0)));
        q1(R, "NV " + Math.max(1, r0));
        TextView textView = S;
        if (t0 > 0) {
            sb = new StringBuilder();
            sb.append(S0(s0));
            sb.append("/");
            strS0 = S0(t0);
        } else {
            sb = new StringBuilder();
            sb.append(S0(s0));
            strS0 = " XP";
        }
        sb.append(strS0);
        q1(textView, sb.toString());
        c0 c0Var = f0;
        int i5 = t0;
        c0Var.g(i5 > 0 ? s0 / i5 : 0.0f, true);
        V0(T, v0 != 0);
        int i6 = 0;
        boolean z2 = false;
        while (i6 < 4) {
            boolean z3 = i6 < 2 || y0[i6] >= 0;
            LinearLayout[] linearLayoutArr = j0;
            if (z3 != (linearLayoutArr[i6].getVisibility() == 0)) {
                linearLayoutArr[i6].setVisibility(z3 ? 0 : 8);
                z2 = true;
            }
            int[] iArr2 = y0;
            int i7 = iArr2[i6];
            if (i7 >= 0) {
                if (i6 < 2 && (i3 = (iArr = z0)[i6]) >= 0 && i7 != i3 && j) {
                    LinearLayout linearLayout = linearLayoutArr[i6];
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iArr2[i6] > iArr[i6] ? Marker.ANY_NON_NULL_MARKER : "");
                    sb2.append(iArr2[i6] - iArr[i6]);
                    D0(linearLayout, sb2.toString(), iArr2[i6] > iArr[i6] ? i6 == 0 ? -11731078 : -8399617 : -17044);
                }
                z0[i6] = iArr2[i6];
                c0[] c0VarArr = l0;
                c0VarArr[i6].g(iArr2[i6] / 100.0f, true);
                if (i6 == 0) {
                    c0VarArr[0].d(iArr2[0] <= 30 ? -4776932 : h0[0]);
                    c0 c0Var2 = c0VarArr[0];
                    int i8 = iArr2[0];
                    c0Var2.f(i8 > 0 && i8 <= 30);
                }
            } else if (i6 < 2) {
                l0[i6].g(i6 == 0 ? 1.0f : 0.0f, false);
            }
            i6++;
        }
        if (z2 && (i2 = D0) > 0) {
            c1(i2, E0);
        }
        V0(I, u0 > 0);
        int i9 = u0;
        if (i9 > 0 && i != null) {
            String str = i9 >= 5 ? "procurado3.png" : i9 >= 3 ? "procurado2.png" : "procurado.png";
            if (!str.equals(N.getTag())) {
                Drawable drawableI0 = I0(i, str);
                if (drawableI0 != null) {
                    N.setImageDrawable(drawableI0);
                }
                N.setTag(str);
            }
        }
        ImageView imageView = r;
        if (imageView != null) {
            V0(imageView, t);
        }
        TextView textView2 = u;
        if (textView2 != null) {
            V0(textView2, t);
        }
        q1(O, String.valueOf(Math.max(0, Math.min(6, u0))));
        i1();
        Z0(0);
        HudOriginal.update();
        ArmasHUD.render();
    }

    public static void b() {
        p1("celular", 16);
    }

    public static void b1() {
        ImageView imageView = O0;
        if (imageView == null || N0 == null) {
            return;
        }
        boolean z2 = j1;
        boolean z3 = k1 && z2;
        imageView.setImageBitmap(P0(z3 ? -8588632 : z2 ? -4590129 : -637572502, (z2 || n1) ? false : true));
        ObjectAnimator objectAnimator = R0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            R0 = null;
        }
        N0.setRotation(0.0f);
        N0.setScaleX(1.0f);
        N0.setScaleY(1.0f);
        N0.setAlpha(1.0f);
        boolean z4 = z2 || n1;
        N0.setVisibility(z4 ? 0 : 8);
        if (z4) {
            if (z3) {
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(N0, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 1.14f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 1.14f));
                R0 = objectAnimatorOfPropertyValuesHolder;
                objectAnimatorOfPropertyValuesHolder.setDuration(320L);
            } else {
                ImageView imageView2 = N0;
                Property property = View.ALPHA;
                float[] fArr = new float[2];
                fArr[0] = n1 ? 0.15f : 0.35f;
                fArr[1] = 1.0f;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, fArr);
                R0 = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(n1 ? 260L : 1100L);
            }
            R0.setRepeatMode(2);
            R0.setRepeatCount(-1);
            R0.start();
        }
    }

    public static /* synthetic */ int c0() {
        int i2 = B0;
        B0 = i2 + 1;
        return i2;
    }

    public static void c1(int i2, int i3) {
        float f2;
        if (n != null && i2 > 0 && i3 > 0) {
            float f3 = i3;
            float f4 = f3 / 100.0f;
            int iL0 = L0(Math.round(0.078f * f3), h1(28.0f), h1(56.0f));
            float f5 = iL0;
            int iRound = Math.round(f5 * 0.62f);
            float fMax = Math.max(f4 * 1.9f, k * 7.5f);
            int i4 = 0;
            int i5 = 0;
            while (i5 < b.length) {
                View[] viewArr = B;
                j0(viewArr[i5], iL0, iL0);
                viewArr[i5].setBackground(null);
                TextView[] textViewArr = E;
                textViewArr[i5].setVisibility(8);
                j0(C[i5], iL0, iL0);
                int iMax = Math.max(h1(6.0f), Math.round(0.24f * f5));
                j0(D[i5], iMax, iMax);
                textViewArr[i5].setTextSize(0, fMax);
                View view = (View) viewArr[i5].getParent();
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                layoutParams.leftMargin = i5 == 0 ? 0 : iRound;
                view.setLayoutParams(layoutParams);
                i5++;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) v.getLayoutParams();
            float f6 = 0.04f * f3;
            layoutParams2.topMargin = Math.round(f6);
            float f7 = i2;
            layoutParams2.rightMargin = Math.round(0.066f * f7);
            v.setLayoutParams(layoutParams2);
            LinearLayout linearLayout = A;
            if (linearLayout != null) {
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams3.topMargin = Math.round(f5 + f6 + (0.02f * f3));
                layoutParams3.rightMargin = Math.round(0.135f * f7);
                A.setLayoutParams(layoutParams3);
            }
            int iL02 = L0(Math.round(0.095f * f3), h1(30.0f), h1(66.0f));
            int i6 = 0;
            while (i6 < d.length) {
                View[] viewArr2 = F;
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) viewArr2[i6].getLayoutParams();
                layoutParams4.width = iL02;
                layoutParams4.height = iL02;
                layoutParams4.topMargin = i6 == 0 ? i4 : Math.round(f6);
                viewArr2[i6].setLayoutParams(layoutParams4);
                viewArr2[i6].setBackground(F0(iL02));
                float f8 = iL02;
                float f9 = 0.7f * f8;
                j0(G[i6], Math.round(f9), Math.round(f9));
                int iMax2 = Math.max(h1(6.0f), Math.round(f8 * 0.26f));
                j0(H[i6], iMax2, iMax2);
                i6++;
                i4 = 0;
            }
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) w.getLayoutParams();
            layoutParams5.leftMargin = Math.round(0.052f * f7);
            layoutParams5.topMargin = Math.round(0.47f * f3);
            w.setLayoutParams(layoutParams5);
            f1(i2, i3);
            int iRound2 = Math.round(f7 * 0.08f);
            int iRound3 = Math.round(0.175f * f3);
            int iRound4 = Math.round(0.13f * f3);
            Minimapa.f0(iRound2, iRound3, iRound4);
            com.blackcity.ui.a.x(i2, i3, iRound2, iRound3, iRound4);
            PainelVeiculo.n0(i2, i3);
            com.blackcity.ui.h.x(i2, i3);
            Analogico.i(i2, i3);
            View view2 = p;
            if (Minimapa.P()) {
            }
            view2.setVisibility(8);
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) p.getLayoutParams();
            int i7 = iRound4 * 2;
            layoutParams6.height = i7;
            layoutParams6.width = i7;
            layoutParams6.leftMargin = iRound2 - iRound4;
            layoutParams6.topMargin = iRound3 - iRound4;
            p.setLayoutParams(layoutParams6);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(-16052460);
            float f10 = 0.006f * f3;
            gradientDrawable.setStroke(Math.max(2, Math.round(f10)), -12723094);
            p.setBackground(gradientDrawable);
            int iRound5 = Math.round(0.075f * f3);
            int iRound6 = Math.round(0.06f * f3);
            FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) q.getLayoutParams();
            layoutParams7.height = iRound5;
            layoutParams7.width = iRound5;
            float f11 = iRound2;
            float f12 = iRound4;
            float f13 = iRound5 / 2.0f;
            layoutParams7.leftMargin = Math.max(0, Math.round((f11 - (0.8f * f12)) - f13));
            float f14 = iRound3;
            layoutParams7.topMargin = Math.round((f14 + (f12 * 0.62f)) - f13);
            q.setLayoutParams(layoutParams7);
            FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) r.getLayoutParams();
            layoutParams8.height = iRound6;
            layoutParams8.width = iRound6;
            float f15 = f12 * 0.72f;
            float f16 = iRound6;
            float f17 = f16 / 2.0f;
            layoutParams8.leftMargin = Math.round((f11 + f15) - f17);
            layoutParams8.topMargin = Math.round((f14 + f15) - f17);
            r.setLayoutParams(layoutParams8);
            TextView textView = u;
            if (textView != null) {
                float f18 = 0.36f * f16;
                f2 = f10;
                textView.setTextSize(0, Math.max(h1(8.0f), f18));
                FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) u.getLayoutParams();
                layoutParams9.leftMargin = layoutParams8.leftMargin + iRound6 + Math.round(f16 * 0.12f);
                layoutParams9.topMargin = Math.round((layoutParams8.topMargin + f17) - (f18 * 0.62f));
                u.setLayoutParams(layoutParams9);
            } else {
                f2 = f10;
            }
            View view3 = o;
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams10.leftMargin = Math.round(0.01f * f7);
                layoutParams10.topMargin = Math.round(0.05f * f3);
                layoutParams10.width = Math.round(0.14f * f7);
                layoutParams10.height = Math.round(0.25f * f3);
                o.setLayoutParams(layoutParams10);
            }
            z0(iRound3 + iRound4 + Math.round(0.07f * f3));
            d1(iL0, iRound, fMax);
            int iRound7 = Math.round(0.234375f * f7 * (f7 / f3 > 1.9f ? 0.35f : 0.4f));
            int iMin = Math.min(iRound7, L0(Math.round(0.115f * f3), h1(26.0f), h1(52.0f)));
            float f19 = iMin;
            int iRound8 = Math.round(1.8f * f19);
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) J.getLayoutParams();
            layoutParams11.width = iRound8;
            layoutParams11.height = iMin;
            float f20 = iRound7 / 2.0f;
            layoutParams11.leftMargin = Math.round(((0.984375f * f7) - f20) - (iRound8 / 2.0f));
            float f21 = (0.05580357f * f3) + f20;
            float f22 = f19 / 2.0f;
            layoutParams11.topMargin = Math.round(f21 - f22);
            J.setLayoutParams(layoutParams11);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(1929379840);
            gradientDrawable2.setCornerRadius(f22);
            gradientDrawable2.setStroke(Math.max(1, Math.round(k * 1.5f)), 1509949439);
            J.setBackground(gradientDrawable2);
            float f23 = 0.5f * f19;
            j0(L, Math.round(f23), Math.round(f23));
            O0(L, Math.round(f19 * 0.24f), 0);
            float f24 = 0.74f * f19;
            j0(K, Math.round(f24), Math.round(f24));
            O0(K, 0, Math.round(f19 * 0.2f));
            int iL03 = L0(Math.round(f3 * 0.08f), h1(22.0f), h1(44.0f));
            FrameLayout.LayoutParams layoutParams12 = (FrameLayout.LayoutParams) I.getLayoutParams();
            layoutParams12.width = iL03;
            layoutParams12.height = iL03;
            layoutParams12.leftMargin = Math.round(0.112f * f7);
            layoutParams12.topMargin = Math.round(0.03f * f3);
            I.setLayoutParams(layoutParams12);
            O.setTextSize(0, iL03 * 0.46f);
            float fMax2 = Math.max(f4 * 3.0f, k * 10.0f);
            int iRound9 = Math.round(1.25f * fMax2);
            P.setTextSize(0, fMax2);
            Q.setTextSize(0, fMax2);
            S.setTextSize(0, 0.78f * fMax2);
            T.setTextSize(0, 0.85f * fMax2);
            R.setTextSize(0, 0.82f * fMax2);
            float f25 = 0.45f * fMax2;
            float f26 = 0.08f * fMax2;
            R.setPadding(Math.round(f25), Math.round(f26), Math.round(f25), Math.round(f26));
            j0(Y, iRound9, iRound9);
            j0(Z, iRound9, iRound9);
            int iRound10 = Math.round(0.055f * f7);
            int iMax3 = Math.max(h1(3.0f), Math.round(f4 * 0.9f));
            LinearLayout.LayoutParams layoutParams13 = (LinearLayout.LayoutParams) f0.getLayoutParams();
            layoutParams13.width = iRound10;
            layoutParams13.height = iMax3;
            layoutParams13.leftMargin = Math.round(f25);
            float f27 = 0.35f * fMax2;
            layoutParams13.rightMargin = Math.round(f27);
            f0.setLayoutParams(layoutParams13);
            float f28 = fMax2 * 0.3f;
            N0(Q, Math.round(f28));
            N0(R, Math.round(f28));
            N0(T, Math.round(fMax2 * 0.4f));
            int iRound11 = Math.round(0.55f * fMax2);
            int iRound12 = Math.round(0.22f * fMax2);
            View[] viewArr3 = {b0, c0, d0};
            int i8 = 0;
            for (int i9 = 3; i8 < i9; i9 = 3) {
                viewArr3[i8].setPadding(iRound11, iRound12, iRound11, iRound12);
                viewArr3[i8].setBackground(E0(fMax2));
                LinearLayout.LayoutParams layoutParams14 = (LinearLayout.LayoutParams) viewArr3[i8].getLayoutParams();
                layoutParams14.leftMargin = i8 == 0 ? 0 : Math.round(f25);
                viewArr3[i8].setLayoutParams(layoutParams14);
                i8++;
            }
            int iMax4 = Math.max(h1(10.0f), Math.round(3.4f * f4));
            int iMax5 = Math.max(h1(3.0f), Math.round(1.05f * f4));
            int i10 = 0;
            for (int i11 = 0; i11 < 4; i11++) {
                if (j0[i11].getVisibility() == 0) {
                    i10++;
                }
            }
            int iRound13 = Math.round(((0.3f * f7) - (i10 * (iMax4 + f4))) / Math.max(1, i10));
            int i12 = 0;
            while (i12 < 4) {
                j0(k0[i12], iMax4, iMax4);
                View[] viewArr4 = l0;
                LinearLayout.LayoutParams layoutParams15 = (LinearLayout.LayoutParams) viewArr4[i12].getLayoutParams();
                layoutParams15.width = Math.max(h1(24.0f), iRound13);
                layoutParams15.height = iMax5;
                layoutParams15.leftMargin = Math.round(0.6f * f4);
                viewArr4[i12].setLayoutParams(layoutParams15);
                View[] viewArr5 = j0;
                LinearLayout.LayoutParams layoutParams16 = (LinearLayout.LayoutParams) viewArr5[i12].getLayoutParams();
                layoutParams16.leftMargin = i12 == 0 ? 0 : Math.round(1.6f * f4);
                viewArr5[i12].setLayoutParams(layoutParams16);
                i12++;
            }
            LinearLayout.LayoutParams layoutParams17 = (LinearLayout.LayoutParams) z.getLayoutParams();
            layoutParams17.topMargin = Math.round(1.3f * f4);
            z.setLayoutParams(layoutParams17);
            U.setTextSize(0, fMax2);
            U.setPadding(Math.round(0.6f * fMax2), Math.round(f27), Math.round(0.9f * fMax2), Math.round(f27));
            U.setCompoundDrawablePadding(Math.round(f25));
            LinearLayout.LayoutParams layoutParams18 = (LinearLayout.LayoutParams) U.getLayoutParams();
            layoutParams18.bottomMargin = Math.round(1.4f * f4);
            U.setLayoutParams(layoutParams18);
            FrameLayout.LayoutParams layoutParams19 = (FrameLayout.LayoutParams) x.getLayoutParams();
            layoutParams19.bottomMargin = Math.round(f3 * 0.026f);
            x.setLayoutParams(layoutParams19);
            V.setTextSize(0, fMax2 * 1.1f);
            float fMax3 = Math.max(f4 * 1.75f, k * 7.0f);
            W.setTextSize(0, fMax3);
            float f29 = fMax3 * 1.8f;
            X.setTextSize(0, f29);
            int iRound14 = Math.round(1.1f * f29);
            j0(a0, iRound14, iRound14);
            N0(X, Math.round(f29 * 0.4f));
            FrameLayout.LayoutParams layoutParams20 = (FrameLayout.LayoutParams) W.getLayoutParams();
            float f30 = f7 * 0.012f;
            layoutParams20.leftMargin = Math.round(f30);
            layoutParams20.bottomMargin = Math.round(f2);
            W.setLayoutParams(layoutParams20);
            FrameLayout.LayoutParams layoutParams21 = (FrameLayout.LayoutParams) e0.getLayoutParams();
            layoutParams21.leftMargin = Math.round(f30 + f30);
            layoutParams21.bottomMargin = Math.round(f2);
            e0.setLayoutParams(layoutParams21);
        }
        HudOriginal.scheduleRadar();
    }

    public static void d1(int i2, int i3, float f2) {
        int i4 = 0;
        while (true) {
            ArrayList arrayList = h;
            if (i4 >= arrayList.size()) {
                return;
            }
            View view = (View) arrayList.get(i4);
            Object[] objArr = (Object[]) view.getTag();
            View view2 = (View) objArr[0];
            boolean zBooleanValue = ((Boolean) objArr[3]).booleanValue();
            j0(view2, i2, i2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(-1291187182);
            float f3 = i2;
            gradientDrawable.setStroke(Math.max(2, Math.round(0.06f * f3)), zBooleanValue ? -14276 : -2500135);
            view2.setBackground(gradientDrawable);
            float f4 = f3 * 0.78f;
            j0((View) objArr[1], Math.round(f4), Math.round(f4));
            ((TextView) objArr[2]).setTextSize(0, f2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams.leftMargin = i4 == 0 ? 0 : i3;
            layoutParams.rightMargin = 0;
            view.setLayoutParams(layoutParams);
            i4++;
        }
    }

    public static void e1() {
        Activity activity = i;
        if (activity == null) {
            return;
        }
        int i2 = D0;
        if (i2 <= 0) {
            i2 = activity.getResources().getDisplayMetrics().widthPixels;
        }
        int i3 = E0;
        if (i3 <= 0) {
            i3 = i.getResources().getDisplayMetrics().heightPixels;
        }
        float f2 = i3;
        Minimapa.f0(Math.round(i2 * 0.08f), Math.round(0.175f * f2), Math.round(f2 * 0.13f));
    }

    public static void f1(int i2, int i3) {
        if (H0 == null) {
            return;
        }
        float f2 = i3;
        try {
            int iVoip = ConfigNovo.voip(L0(Math.round(0.058f * f2), h1(30.0f), h1(50.0f)), i);
            j0(M0, iVoip, iVoip);
            int iH1 = h1(6.0f) + iVoip;
            j0(N0, iH1, iH1);
            N0.setImageBitmap(k0(iH1));
            float f3 = iVoip * 0.6f;
            j0(O0, Math.round(f3), Math.round(f3));
            TextView textView = P0;
            int i4 = 0;
            if (textView != null) {
                textView.setTextSize(0, Math.max(h1(8.0f), 0.018f * f2));
                P0.setPadding(h1(7.0f), h1(2.0f), h1(7.0f), h1(2.0f));
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) H0.getLayoutParams();
            float f4 = 0.03f * f2;
            layoutParams.rightMargin = Math.round(f4);
            float f5 = 0.226f * f2;
            layoutParams.topMargin = Math.round(f5);
            H0.setLayoutParams(layoutParams);
            if (U0 != null) {
                float fMax = Math.max(h1(8.0f), 0.021f * f2);
                int iMax = Math.max(h1(6.0f), Math.round(f2 * 0.015f));
                int i5 = 0;
                while (i5 < 6) {
                    X0[i5].setTextSize(i4, fMax);
                    View[] viewArr = V0;
                    viewArr[i5].setPadding(h1(7.0f), h1(2.0f), h1(7.0f), h1(2.0f));
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) viewArr[i5].getLayoutParams();
                    layoutParams2.bottomMargin = h1(3.0f);
                    viewArr[i5].setLayoutParams(layoutParams2);
                    View[] viewArr2 = W0;
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) viewArr2[i5].getLayoutParams();
                    layoutParams3.width = iMax;
                    layoutParams3.height = iMax;
                    layoutParams3.leftMargin = h1(6.0f);
                    viewArr2[i5].setLayoutParams(layoutParams3);
                    i5++;
                    i4 = 0;
                }
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) U0.getLayoutParams();
                layoutParams4.rightMargin = Math.round(f4) + iVoip + h1(8.0f);
                layoutParams4.topMargin = Math.round(f5);
                U0.setLayoutParams(layoutParams4);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "posicionarVoz: " + th);
        }
    }

    public static void g1(int i2, boolean z2) {
        View view = W0[i2];
        if (view == null) {
            return;
        }
        if (!z2) {
            ObjectAnimator[] objectAnimatorArr = Y0;
            ObjectAnimator objectAnimator = objectAnimatorArr[i2];
            if (objectAnimator != null) {
                objectAnimator.cancel();
                objectAnimatorArr[i2] = null;
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                return;
            }
            return;
        }
        ObjectAnimator[] objectAnimatorArr2 = Y0;
        if (objectAnimatorArr2[i2] == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f, 1.6f);
            objectAnimatorOfFloat.setDuration(450L);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorArr2[i2] = objectAnimatorOfFloat;
        }
        view.animate().cancel();
        view.setScaleY(1.0f);
        if (objectAnimatorArr2[i2].isStarted()) {
            return;
        }
        objectAnimatorArr2[i2].start();
    }

    public static int h1(float f2) {
        return Math.round(f2 * k);
    }

    public static void i0() {
        if (n == null) {
            return;
        }
        boolean z2 = (!m0 || o0 || Ponte.N()) ? false : true;
        Minimapa.h0(z2);
        PainelVeiculo.u0(m0 && n0 && !Ponte.N());
        ToqueBotoes.n((Ponte.N() || TecladoMouse.N()) ? false : true);
        com.blackcity.ui.h.C(m0 && n0 && !Ponte.N());
        Analogico.k((Ponte.N() || TecladoMouse.N()) ? false : true);
        Armas.a0(z2);
        StaffMenu.o(Ponte.N());
        FrameLayout frameLayout = I0;
        if (frameLayout != null) {
            int i2 = z2 ? 0 : 8;
            if (frameLayout.getVisibility() != i2) {
                I0.setVisibility(i2);
            }
        }
        boolean z3 = m0 && n0 && !Ponte.N() && !Ajustes.y();
        ImageView imageView = s;
        if (imageView != null) {
            if (!z2 || z3) {
            }
            if (imageView.getVisibility() != 8) {
                s.setVisibility(8);
            }
        }
        if (z3 == G0) {
            return;
        }
        G0 = z3;
        n.setVisibility(z3 ? 0 : 8);
    }

    public static void i1() {
        if (X == null) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        int i2 = (calendar.get(11) * 60) + calendar.get(12);
        String string = "";
        if (!A0.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append(A0);
            if (w0 >= 0) {
                string = " (" + w0 + ")";
            }
            sb.append(string);
            sb.append("  ");
            string = sb.toString();
        }
        String str = "#" + ah.e() + "  " + string + String.format(Locale.US, "%02d.%02d.%04d, %02d:%02d", Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)));
        if (i2 == F0 && str.contentEquals(X.getText())) {
            return;
        }
        F0 = i2;
        X.setText(str);
    }

    public static void j0(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams.width == i2 && layoutParams.height == i3) {
                return;
            }
            layoutParams.width = i2;
            layoutParams.height = i3;
            view.setLayoutParams(layoutParams);
        }
    }

    public static void j1() {
        ah.d(i);
        gj.C("", 0);
        Minimapa.e0();
        PainelVeiculo.l0();
        xh.d();
        vj.g();
        com.blackcity.ui.c.E();
        StaffMenu.x();
        com.blackcity.ui.h.w();
        Armas.G();
        TelaoMundo.k0();
        Voz.C();
        K0 = 0;
        L0 = 0L;
        Handler handler = a;
        handler.removeCallbacks(m1);
        handler.removeCallbacks(l1);
        v1(false);
        if (j) {
            B0 = 0;
            p0 = Integer.MIN_VALUE;
            r0 = -1;
            Runnable runnable = c1;
            handler.removeCallbacks(runnable);
            handler.removeCallbacks(d1);
            handler.postDelayed(runnable, 1500L);
        }
    }

    public static Bitmap k0(int i2) {
        if (i2 < 2) {
            i2 = 2;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        float fMax = Math.max(1.5f, k * 1.6f);
        paint.setColor(1497162634);
        paint.setStrokeWidth(3.0f * fMax);
        float f2 = i2 / 2.0f;
        float f3 = f2 - (1.6f * fMax);
        canvas.drawCircle(f2, f2, f3, paint);
        paint.setColor(-647043168);
        paint.setStrokeWidth(fMax);
        canvas.drawCircle(f2, f2, f3, paint);
        return bitmapCreateBitmap;
    }

    public static void k1(String str) throws JSONException {
        if (U0 == null || str == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray(str);
        int iMin = Math.min(jSONArray.length(), 6);
        for (int i2 = 0; i2 < 6; i2++) {
            if (i2 < iMin) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                String strOptString = jSONObject.optString("n", "");
                boolean zOptBoolean = jSONObject.optBoolean("f", false);
                boolean zOptBoolean2 = jSONObject.optBoolean("s", false);
                TextView[] textViewArr = X0;
                TextView textView = textViewArr[i2];
                if (zOptBoolean2) {
                    strOptString = strOptString + " (voce)";
                }
                textView.setText(strOptString);
                int i3 = -15218332;
                textViewArr[i2].setTextColor(zOptBoolean ? -15218332 : -1250068);
                try {
                    GradientDrawable gradientDrawable = (GradientDrawable) W0[i2].getBackground();
                    if (!zOptBoolean) {
                        i3 = -10066330;
                    }
                    gradientDrawable.setColor(i3);
                } catch (Throwable unused) {
                }
                V0[i2].setVisibility(0);
                g1(i2, zOptBoolean);
            } else {
                V0[i2].setVisibility(8);
                g1(i2, false);
            }
        }
        U0.setVisibility(iMin <= 0 ? 8 : 0);
    }

    public static void l0(JSONObject jSONObject) {
        String str;
        ArmasHUD.receber(jSONObject);
        try {
            m0 = true;
            e1 = true;
            if (jSONObject.has("v")) {
                boolean z2 = jSONObject.optInt("v", 1) != 0;
                n0 = z2;
                o0 = (z2 || jSONObject.optInt("vo", 0) == 0) ? false : true;
            }
            if (jSONObject.has("rp")) {
                gj.G(true);
            }
            if (jSONObject.has("sm")) {
                Ponte.c0(jSONObject.optString("sm", ""), jSONObject.optInt("st", 0));
            }
            if (jSONObject.has("mv")) {
                Ponte.d0(jSONObject.optInt("mv", 100));
            }
            if (jSONObject.has(DateTokenConverter.CONVERTER_KEY)) {
                int iOptInt = jSONObject.optInt(DateTokenConverter.CONVERTER_KEY);
                int i2 = p0;
                if (i2 != Integer.MIN_VALUE && iOptInt != i2) {
                    w0(iOptInt - i2);
                }
                str = "pr";
                com.blackcity.ui.c.v(iOptInt, p0 != Integer.MIN_VALUE);
                p0 = iOptInt;
            } else {
                str = "pr";
            }
            if (jSONObject.has("bc")) {
                q0 = jSONObject.optInt("bc");
            }
            if (jSONObject.has("nv")) {
                int iOptInt2 = jSONObject.optInt("nv");
                int i3 = r0;
                if (i3 > 0 && iOptInt2 > i3) {
                    n1(iOptInt2);
                }
                r0 = iOptInt2;
            }
            if (jSONObject.has("xp")) {
                s0 = jSONObject.optInt("xp");
            }
            if (jSONObject.has("xm")) {
                t0 = jSONObject.optInt("xm");
            }
            if (jSONObject.has("hp")) {
                y0[0] = jSONObject.optInt("hp");
            }
            if (jSONObject.has("ar")) {
                y0[1] = jSONObject.optInt("ar");
            }
            if (jSONObject.has("fo")) {
                y0[2] = jSONObject.optInt("fo");
            }
            if (jSONObject.has("se")) {
                y0[3] = jSONObject.optInt("se");
            }
            if (jSONObject.has(str)) {
                u0 = jSONObject.optInt(str);
            }
            if (jSONObject.has("zs")) {
                v1(jSONObject.optInt("zs") == 1);
            }
            Minimapa.U(jSONObject);
            PainelVeiculo.W(jSONObject);
            VelocimetroImperio.data(jSONObject);
            xh.b(jSONObject);
            vj.c(jSONObject);
            com.blackcity.ui.c.r(jSONObject);
            StaffMenu.r(jSONObject);
            com.blackcity.ui.h.q(jSONObject);
            TelaoMundo.b0(jSONObject);
            if (jSONObject.has("td")) {
                SomCombate.a(jSONObject);
            }
            if (jSONObject.has("sd")) {
                SomCombate.b(jSONObject);
            }
            if (jSONObject.has("sdl")) {
                SomCombate.d(jSONObject.optInt("sdl") == 1);
            }
            if (jSONObject.has("voa")) {
                boolean z3 = true;
                if (jSONObject.optInt("voa") != 1) {
                    z3 = false;
                }
                VooBotoes.h(z3);
            }
            if (jSONObject.has("vp")) {
                v0 = jSONObject.optInt("vp");
            }
            if (jSONObject.has("id")) {
                w0 = jSONObject.optInt("id");
            }
            if (jSONObject.has("nk")) {
                String strOptString = jSONObject.optString("nk", "");
                A0 = strOptString;
                com.blackcity.ui.a.t(strOptString);
            }
            if (jSONObject.has("vz")) {
                Voz.p(jSONObject.optString("vz", ""), r0, A0);
            }
            if (jSONObject.has("nv") || jSONObject.has("vz")) {
                Y0();
            }
            if (jSONObject.has("cg") && j) {
                U0(jSONObject.optString("cg", ""));
                com.blackcity.ui.a.o(jSONObject.optString("cg", ""));
            }
            if (jSONObject.has("b")) {
                int iOptInt3 = jSONObject.optInt("b");
                int i4 = (~x0) & iOptInt3;
                x0 = iOptInt3;
                if (j) {
                    Z0(i4);
                }
                com.blackcity.ui.a.n(iOptInt3, i4);
                com.blackcity.ui.d.f(iOptInt3, i4);
            }
            if (j) {
                a1();
            }
            if (jSONObject.has("t") && j) {
                m0(jSONObject.optString("t", ""), jSONObject.optInt("tt", 0));
            }
            ah.b(i, jSONObject);
            i0();
        } catch (Throwable th) {
            Log.w("BCUI", "HUD aplicar: " + th);
        }
    }

    public static String l1(String str) {
        for (String[] strArr : f) {
            if (strArr[0].equals(str)) {
                return strArr[1];
            }
        }
        return str.toUpperCase(Locale.ROOT);
    }

    public static void m0(String str, int i2) {
        Activity activity;
        if (U == null || str == null || str.isEmpty() || (activity = i) == null) {
            return;
        }
        Drawable drawableI0 = I0(activity, i2 == 1 ? "ok.png" : i2 == 2 ? "erro.png" : "info.png");
        float textSize = U.getTextSize();
        if (drawableI0 != null) {
            float f2 = 1.3f * textSize;
            drawableI0.setBounds(0, 0, Math.round(f2), Math.round(f2));
        }
        U.setCompoundDrawables(drawableI0, null, null, null);
        U.setText(str);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-535422948, -536410359});
        gradientDrawable.setCornerRadius(1.2f * textSize);
        gradientDrawable.setStroke(Math.max(1, h1(1.0f)), i2 == 2 ? -855655059 : i2 == 1 ? -1438657958 : -1712599679);
        U.setBackground(gradientDrawable);
        Handler handler = a;
        Runnable runnable = g1;
        handler.removeCallbacks(runnable);
        U.animate().cancel();
        U.setVisibility(0);
        U.setAlpha(0.0f);
        U.setTranslationY(textSize * 0.8f);
        U.animate().alpha(1.0f).translationY(0.0f).setStartDelay(0L).setDuration(250L).setListener(null).start();
        handler.postDelayed(runnable, 2600L);
    }

    public static void m1(View view) {
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
    }

    public static void n0(String str) {
        m0(str, 2);
    }

    public static void n1(int i2) {
        TextView textView = R;
        if (textView == null) {
            return;
        }
        textView.animate().cancel();
        R.setScaleX(1.6f);
        R.setScaleY(1.6f);
        R.animate().scaleX(1.0f).scaleY(1.0f).setDuration(600L).setListener(null).start();
        m0("Você subiu para o nível " + i2 + "!", 1);
    }

    public static void o0(View view, int i2, int i3) {
        if (view == null) {
            return;
        }
        boolean z2 = (i2 == 0 || (x0 & i2) == 0) ? false : true;
        V0(view, z2);
        if (!z2 || (i2 & i3) == 0) {
            return;
        }
        ObjectAnimator[] objectAnimatorArr = {ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f, 1.55f, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 1.55f, 1.0f)};
        for (int i4 = 0; i4 < 2; i4++) {
            ObjectAnimator objectAnimator = objectAnimatorArr[i4];
            objectAnimator.setDuration(700L);
            objectAnimator.setRepeatCount(2);
            objectAnimator.start();
        }
    }

    public static TextView o1(Context context, String str, int i2) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(i2);
        textView.setTypeface(l);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        float f2 = k;
        textView.setShadowLayer(2.5f * f2, 0.0f, f2 * 0.5f, ViewCompat.MEASURED_STATE_MASK);
        m1(textView);
        return textView;
    }

    public static View p0(Context context) {
        View view = new View(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-23500);
        gradientDrawable.setStroke(Math.max(1, h1(1.0f)), -1);
        view.setBackground(gradientDrawable);
        m1(view);
        view.setVisibility(8);
        return view;
    }

    public static void p1(String str, int i2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - C0 < 700) {
            return;
        }
        C0 = jUptimeMillis;
        if (i2 != 0) {
            int i3 = x0;
            if ((i3 & i2) != 0) {
                x0 = (~i2) & i3;
                Z0(0);
            }
        }
        if ("celular".equals(str)) {
            x0 &= -17;
            com.blackcity.ui.d.n();
        }
        A0("/hud " + str);
    }

    public static LinearLayout q0(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        m1(linearLayout);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        return linearLayout;
    }

    public static void q1(TextView textView, CharSequence charSequence) {
        if (textView == null || charSequence.toString().contentEquals(textView.getText())) {
            return;
        }
        textView.setText(charSequence);
    }

    public static void r0(View view, View view2, String str, int i2) {
        view.setClickable(true);
        view.setOnTouchListener(new q(view2));
        view.setOnClickListener(new r(str, i2));
    }

    public static void r1(boolean z2) {
        a.post(new m(z2));
    }

    public static String s0(String str) {
        try {
            String str2 = new String(str.getBytes("ISO-8859-1"), Key.STRING_CHARSET_NAME);
            if (str2.indexOf(Utf8.REPLACEMENT_CODE_POINT) >= 0) {
                return str;
            }
            String str3 = new String(str2.getBytes("windows-1251"), Key.STRING_CHARSET_NAME);
            return str3.indexOf(Utf8.REPLACEMENT_CODE_POINT) >= 0 ? str2 : str3;
        } catch (Throwable unused) {
            return str;
        }
    }

    public static void s1(boolean z2) {
        Q0 = z2;
        a.post(new h(z2));
    }

    public static void t0(Activity activity) {
        String str;
        FrameLayout frameLayout = new FrameLayout(activity);
        n = frameLayout;
        m1(frameLayout);
        n.setClickable(false);
        n.setClipChildren(false);
        n.setClipToPadding(false);
        n.setVisibility(8);
        n.addOnLayoutChangeListener(new a0());
        LinearLayout linearLayout = new LinearLayout(activity);
        v = linearLayout;
        linearLayout.setOrientation(0);
        v.setClipChildren(false);
        m1(v);
        int i2 = 0;
        while (true) {
            String[][] strArr = b;
            if (i2 >= strArr.length) {
                break;
            }
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(1);
            m1(linearLayout2);
            FrameLayout frameLayout2 = new FrameLayout(activity);
            frameLayout2.setBackground(F0(h1(40.0f)));
            frameLayout2.setClipChildren(false);
            linearLayout2.setClipChildren(false);
            m1(frameLayout2);
            ImageView imageView = new ImageView(activity);
            imageView.setImageDrawable(I0(activity, strArr[i2][0]));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView, new FrameLayout.LayoutParams(1, 1, 17));
            View viewP0 = p0(activity);
            frameLayout2.addView(viewP0, new FrameLayout.LayoutParams(1, 1, 53));
            TextView textViewO1 = o1(activity, strArr[i2][1], -1);
            textViewO1.setLetterSpacing(0.06f);
            linearLayout2.addView(frameLayout2, new LinearLayout.LayoutParams(1, 1));
            linearLayout2.addView(textViewO1, new LinearLayout.LayoutParams(-2, -2));
            r0(linearLayout2, frameLayout2, strArr[i2][2], c[i2]);
            v.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
            B[i2] = frameLayout2;
            C[i2] = imageView;
            D[i2] = viewP0;
            E[i2] = textViewO1;
            i2++;
        }
        LinearLayout linearLayout3 = new LinearLayout(activity);
        A = linearLayout3;
        linearLayout3.setOrientation(0);
        A.setClipChildren(false);
        m1(A);
        n.addView(A, new FrameLayout.LayoutParams(-2, -2, 53));
        n.addView(v, new FrameLayout.LayoutParams(-2, -2, 53));
        LinearLayout linearLayout4 = new LinearLayout(activity);
        w = linearLayout4;
        linearLayout4.setOrientation(1);
        w.setClipChildren(false);
        m1(w);
        int i3 = 0;
        while (true) {
            String[][] strArr2 = d;
            if (i3 >= strArr2.length) {
                break;
            }
            FrameLayout frameLayout3 = new FrameLayout(activity);
            frameLayout3.setBackground(G0(1.0f));
            frameLayout3.setClipChildren(false);
            m1(frameLayout3);
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageDrawable(I0(activity, strArr2[i3][0]));
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView2.setContentDescription(strArr2[i3][1]);
            frameLayout3.addView(imageView2, new FrameLayout.LayoutParams(1, 1, 17));
            View viewP02 = p0(activity);
            frameLayout3.addView(viewP02, new FrameLayout.LayoutParams(1, 1, 53));
            r0(frameLayout3, frameLayout3, strArr2[i3][2], e[i3]);
            w.addView(frameLayout3, new LinearLayout.LayoutParams(1, 1));
            F[i3] = frameLayout3;
            G[i3] = imageView2;
            H[i3] = viewP02;
            i3++;
        }
        View view = new View(activity);
        o = view;
        m1(view);
        o.setOnClickListener(new b0());
        n.addView(o, new FrameLayout.LayoutParams(1, 1, 51));
        View view2 = new View(activity);
        p = view2;
        m1(view2);
        p.setClickable(false);
        p.setLayoutParams(new FrameLayout.LayoutParams(1, 1, 51));
        ImageView imageView3 = new ImageView(activity);
        q = imageView3;
        imageView3.setImageDrawable(I0(activity, "missoes.png"));
        ImageView imageView4 = q;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView4.setScaleType(scaleType);
        q.setContentDescription("MISSÕES");
        ImageView imageView5 = q;
        r0(imageView5, imageView5, "missoes", 0);
        imageView5.setVisibility(8);
        n.addView(q, new FrameLayout.LayoutParams(1, 1, 51));
        ImageView imageView6 = new ImageView(activity);
        r = imageView6;
        imageView6.setImageDrawable(I0(activity, "zona_segura.png"));
        r.setScaleType(scaleType);
        r.setVisibility(8);
        m1(r);
        n.addView(r, new FrameLayout.LayoutParams(1, 1, 51));
        TextView textViewO12 = o1(activity, "ZONA SEGURA", -9633900);
        u = textViewO12;
        textViewO12.setLetterSpacing(0.08f);
        u.setVisibility(8);
        n.addView(u, new FrameLayout.LayoutParams(-2, -2, 51));
        n.addView(w, new FrameLayout.LayoutParams(-2, -2, 51));
        v.setVisibility(8);
        A.setVisibility(8);
        w.setVisibility(8);
        com.blackcity.ui.a.u(activity, n, new a());
        xh.c(activity, n);
        vj.f(activity, n);
        com.blackcity.ui.c.C(activity, n);
        StaffMenu.v(activity);
        u0(activity);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        J = frameLayout4;
        m1(frameLayout4);
        J.setClickable(false);
        ImageView imageView7 = new ImageView(activity);
        L = imageView7;
        imageView7.setImageDrawable(I0(activity, "troca.png"));
        L.setScaleType(scaleType);
        J.addView(L, new FrameLayout.LayoutParams(1, 1, 19));
        K = new ImageView(activity);
        Drawable drawableI0 = I0(activity, "armas/0.png");
        ImageView imageView8 = K;
        if (drawableI0 == null) {
            drawableI0 = I0(activity, "arma.png");
        }
        imageView8.setImageDrawable(drawableI0);
        K.setScaleType(scaleType);
        J.addView(K, new FrameLayout.LayoutParams(1, 1, 21));
        n.addView(J, new FrameLayout.LayoutParams(1, 1, 51));
        J.setVisibility(8);
        FrameLayout frameLayout5 = new FrameLayout(activity);
        I = frameLayout5;
        m1(frameLayout5);
        ImageView imageView9 = new ImageView(activity);
        N = imageView9;
        imageView9.setImageDrawable(I0(activity, "procurado.png"));
        I.addView(N, new FrameLayout.LayoutParams(-1, -1));
        TextView textViewO13 = o1(activity, "0", -1);
        O = textViewO13;
        textViewO13.setGravity(17);
        I.addView(O, new FrameLayout.LayoutParams(-1, -1));
        I.setVisibility(8);
        n.addView(I, new FrameLayout.LayoutParams(1, 1, 51));
        LinearLayout linearLayout5 = new LinearLayout(activity);
        x = linearLayout5;
        linearLayout5.setOrientation(1);
        x.setGravity(1);
        m1(x);
        x.setClipChildren(false);
        TextView textViewO14 = o1(activity, "", -1);
        U = textViewO14;
        textViewO14.setGravity(16);
        U.setVisibility(8);
        x.addView(U, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout6 = new LinearLayout(activity);
        y = linearLayout6;
        linearLayout6.setOrientation(0);
        y.setGravity(16);
        m1(y);
        b0 = q0(activity);
        TextView textViewO15 = o1(activity, "R$ 0", -1);
        P = textViewO15;
        b0.addView(textViewO15);
        y.addView(b0);
        c0 = q0(activity);
        ImageView imageView10 = new ImageView(activity);
        Y = imageView10;
        imageView10.setImageDrawable(I0(activity, "moeda_bc.png"));
        c0.addView(Y, new LinearLayout.LayoutParams(1, 1));
        TextView textViewO16 = o1(activity, "0", -14276);
        Q = textViewO16;
        c0.addView(textViewO16);
        LinearLayout linearLayout7 = c0;
        r0(linearLayout7, linearLayout7, "moedas", 0);
        y.addView(c0);
        d0 = q0(activity);
        ImageView imageView11 = new ImageView(activity);
        Z = imageView11;
        imageView11.setImageDrawable(I0(activity, "nivel.png"));
        d0.addView(Z, new LinearLayout.LayoutParams(1, 1));
        TextView textViewO17 = o1(activity, "NV 1", -15658735);
        R = textViewO17;
        textViewO17.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-3462, -661462, -2505446});
        gradientDrawable.setCornerRadius(h1(20.0f));
        R.setBackground(gradientDrawable);
        d0.addView(R);
        c0 c0Var = new c0(activity, -14276);
        f0 = c0Var;
        d0.addView(c0Var, new LinearLayout.LayoutParams(1, 1));
        TextView textViewO18 = o1(activity, "0/0", -637534209);
        S = textViewO18;
        d0.addView(textViewO18);
        TextView textViewO19 = o1(activity, "VIP", -14276);
        T = textViewO19;
        textViewO19.setVisibility(8);
        d0.addView(T);
        y.addView(d0);
        x.addView(y, new LinearLayout.LayoutParams(-2, -2));
        y.setVisibility(8);
        LinearLayout linearLayout8 = new LinearLayout(activity);
        z = linearLayout8;
        linearLayout8.setOrientation(0);
        z.setGravity(16);
        m1(z);
        int i4 = 0;
        while (i4 < 4) {
            LinearLayout linearLayout9 = new LinearLayout(activity);
            linearLayout9.setOrientation(0);
            linearLayout9.setGravity(16);
            m1(linearLayout9);
            ImageView imageView12 = new ImageView(activity);
            imageView12.setImageDrawable(I0(activity, g0[i4]));
            imageView12.setColorFilter(i0[i4], PorterDuff.Mode.SRC_IN);
            linearLayout9.addView(imageView12, new LinearLayout.LayoutParams(1, 1));
            c0 c0Var2 = new c0(activity, h0[i4]);
            linearLayout9.addView(c0Var2, new LinearLayout.LayoutParams(1, 1));
            linearLayout9.setVisibility(i4 < 2 ? 0 : 8);
            z.addView(linearLayout9, new LinearLayout.LayoutParams(-2, -2));
            j0[i4] = linearLayout9;
            k0[i4] = imageView12;
            l0[i4] = c0Var2;
            i4++;
        }
        x.addView(z, new LinearLayout.LayoutParams(-2, -2));
        n.addView(x, new FrameLayout.LayoutParams(-2, -2, 81));
        TextView textViewO110 = o1(activity, "", -13648049);
        V = textViewO110;
        textViewO110.setAlpha(0.0f);
        n.addView(V, new FrameLayout.LayoutParams(-2, -2, 81));
        if (m.isEmpty()) {
            str = "IMPÉRIO CITY";
        } else {
            str = "IMPÉRIO CITY v" + m;
        }
        TextView textViewO111 = o1(activity, str, -2130706433);
        W = textViewO111;
        FrameLayout frameLayout6 = n;
        frameLayout6.addView(textViewO111, new FrameLayout.LayoutParams(-2, -2, 83));
        frameLayout6.removeView(textViewO111);
        LinearLayout linearLayout10 = new LinearLayout(activity);
        e0 = linearLayout10;
        linearLayout10.setOrientation(0);
        e0.setGravity(16);
        m1(e0);
        a0 = new ImageView(activity);
        Drawable drawableI02 = I0(activity, "bandeira.png");
        a0.setImageDrawable(drawableI02 != null ? drawableI02 : I0(activity, "globo.png"));
        a0.setAlpha(drawableI02 == null ? 0.6f : 1.0f);
        e0.addView(a0, new LinearLayout.LayoutParams(1, 1));
        TextView textViewO112 = o1(activity, "", -419430401);
        X = textViewO112;
        textViewO112.setTypeface(Typeface.create("sans-serif-condensed", 0));
        e0.addView(textViewO112);
        n.addView(e0, new FrameLayout.LayoutParams(-2, -2, 83));
        int i5 = activity.getResources().getDisplayMetrics().widthPixels;
        int i6 = activity.getResources().getDisplayMetrics().heightPixels;
        c1(Math.max(i5, i6), Math.min(i5, i6));
    }

    public static void t1(boolean z2) {
        a.post(new n(z2));
    }

    public static void u0(Activity activity) {
        try {
            LinearLayout linearLayout = new LinearLayout(activity);
            H0 = linearLayout;
            linearLayout.setOrientation(1);
            H0.setGravity(1);
            H0.setClipChildren(false);
            m1(H0);
            FrameLayout frameLayout = new FrameLayout(activity);
            M0 = frameLayout;
            frameLayout.setClipChildren(false);
            M0.setBackground(H0());
            m1(M0);
            ImageView imageView = new ImageView(activity);
            N0 = imageView;
            imageView.setVisibility(8);
            M0.addView(N0, new FrameLayout.LayoutParams(1, 1, 17));
            ImageView imageView2 = new ImageView(activity);
            O0 = imageView2;
            imageView2.setImageBitmap(P0(-2130706433, true));
            O0.setScaleType(ImageView.ScaleType.FIT_CENTER);
            M0.addView(O0, new FrameLayout.LayoutParams(1, 1, 17));
            M0.setOnTouchListener(new c());
            TextView textViewO1 = o1(activity, "ABERTO", -1929379841);
            P0 = textViewO1;
            textViewO1.setGravity(17);
            P0.setOnClickListener(new d());
            H0.addView(M0, new LinearLayout.LayoutParams(1, 1));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = h1(3.0f);
            LinearLayout linearLayout2 = H0;
            TextView textView = P0;
            linearLayout2.addView(textView, layoutParams);
            textView.setTextColor(0);
            textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            H0.setVisibility(8);
            FrameLayout frameLayout2 = new FrameLayout(activity);
            I0 = frameLayout2;
            frameLayout2.setClipChildren(false);
            I0.setClickable(false);
            m1(I0);
            I0.setVisibility(8);
            I0.addView(H0, new FrameLayout.LayoutParams(-2, -2, 53));
            v0(activity);
            int iMax = Math.max(0, Math.min(2, Ajustes.P("microfone")));
            J0 = iMax;
            P0.setText(iMax == 1 ? "SEGURAR" : "ABERTO");
        } catch (Throwable th) {
            Log.w("BCUI", "criarVoz: " + th);
        }
    }

    public static void u1(String str) {
        a.post(new f(str));
    }

    public static void v0(Activity activity) {
        LinearLayout linearLayout = new LinearLayout(activity);
        U0 = linearLayout;
        linearLayout.setOrientation(1);
        U0.setGravity(5);
        U0.setClipChildren(false);
        m1(U0);
        for (int i2 = 0; i2 < 6; i2++) {
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(21);
            linearLayout2.setBackground(E0(h1(14.0f)));
            m1(linearLayout2);
            TextView textViewO1 = o1(activity, "", -1);
            textViewO1.setGravity(5);
            linearLayout2.addView(textViewO1, new LinearLayout.LayoutParams(-2, -2));
            View view = new View(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(-11184811);
            view.setBackground(gradientDrawable);
            linearLayout2.addView(view, new LinearLayout.LayoutParams(1, 1));
            linearLayout2.setVisibility(8);
            U0.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
            V0[i2] = linearLayout2;
            X0[i2] = textViewO1;
            W0[i2] = view;
        }
        U0.setVisibility(8);
        FrameLayout frameLayout = I0;
        if (frameLayout == null) {
            frameLayout = n;
        }
        frameLayout.addView(U0, new FrameLayout.LayoutParams(-2, -2, 53));
    }

    public static void v1(boolean z2) {
        t = z2;
        Activity activity = i;
        if (activity == null) {
            return;
        }
        if (z2 != b1) {
            boolean zG0 = HudEditor.g0(activity, z2);
            StringBuilder sb = new StringBuilder();
            sb.append("zona segura ");
            sb.append(z2 ? "DENTRO" : "fora");
            sb.append(" (combate ");
            sb.append(z2 ? "travado" : "liberado");
            sb.append(": ");
            sb.append(zG0);
            sb.append(")");
            Log.i("BCUI", sb.toString());
            b1 = z2 && zG0;
        }
        a.post(new v(z2));
    }

    public static void w0(int i2) {
        TextView textView;
        if (com.blackcity.ui.c.B() || (textView = V) == null || i2 == 0 || x == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i2 > 0 ? Marker.ANY_NON_NULL_MARKER : "-");
        sb.append(S0(Math.abs(i2)));
        sb.append(" R$");
        textView.setText(sb.toString());
        V.setTextColor(i2 > 0 ? -13648049 : -15751);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) V.getLayoutParams();
        int i3 = E0;
        int iRound = (i3 > 0 ? Math.round(i3 * 0.026f) : 0) + x.getHeight() + h1(4.0f);
        if (layoutParams.bottomMargin != iRound) {
            layoutParams.bottomMargin = iRound;
            V.setLayoutParams(layoutParams);
        }
        V.animate().cancel();
        V.setAlpha(1.0f);
        V.setTranslationY(0.0f);
        V.animate().translationY(-Math.max(h1(18.0f), E0 * 0.05f)).alpha(0.0f).setStartDelay(350L).setDuration(1150L).setListener(null).start();
    }

    public static int x0(String str) {
        int iIndexOf;
        int length = str.length();
        int i2 = 0;
        if (length > 0 && str.charAt(0) == '[' && (iIndexOf = str.indexOf("] ")) > 0 && iIndexOf <= 12) {
            i2 = iIndexOf + 2;
        }
        while (true) {
            int i3 = i2 + 8;
            if (i3 > length || str.charAt(i2) != '{' || str.charAt(i2 + 7) != '}') {
                break;
            }
            i2 = i3;
        }
        if (str.startsWith("§HUD§", i2)) {
            return i2 + 5;
        }
        if (str.startsWith("Â§HUDÂ§", i2)) {
            return i2 + 7;
        }
        int iY0 = y0(str, i2);
        if (iY0 < 0 || !str.startsWith("HUD", iY0)) {
            return -1;
        }
        return y0(str, iY0 + 3);
    }

    public static int y0(String str, int i2) {
        int i3;
        char cCharAt;
        for (int i4 = 0; i4 < 4 && (i3 = i2 + i4) < str.length() && (cCharAt = str.charAt(i3)) >= 128; i4++) {
            if (cCharAt == 167) {
                return i3 + 1;
            }
        }
        return -1;
    }

    public static void z0(int i2) {
        try {
            if (i == null) {
                return;
            }
            if (i2 != p1) {
                p1 = i2;
                q1 = 0;
            }
            String[] strArr = {"button_extend", "menu_button_container"};
            View viewFindViewById = null;
            for (int i3 = 0; i3 < 2; i3++) {
                int identifier = i.getResources().getIdentifier(strArr[i3], "id", i.getPackageName());
                if (identifier != 0 && (viewFindViewById = i.findViewById(identifier)) != null) {
                    break;
                }
            }
            if (viewFindViewById != null && (viewFindViewById.getParent() instanceof View)) {
                View view = (View) viewFindViewById.getParent();
                if (view.getHeight() > 0 && view.getHeight() < i.getWindow().getDecorView().getHeight() / 2) {
                    viewFindViewById = view;
                }
            }
            if (viewFindViewById != null && viewFindViewById.getHeight() != 0 && viewFindViewById.isShown()) {
                viewFindViewById.getLocationOnScreen(new int[2]);
                viewFindViewById.setTranslationY(Math.max(0, i2 - Math.round(r0[1] - viewFindViewById.getTranslationY())));
                return;
            }
            int i4 = q1;
            q1 = i4 + 1;
            if (i4 < 60) {
                Handler handler = a;
                Runnable runnable = r1;
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, 500L);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "HUD menu: " + th);
        }
    }
}
