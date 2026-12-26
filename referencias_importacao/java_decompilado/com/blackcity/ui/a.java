package com.blackcity.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a {
    public static Activity d;
    public static FrameLayout e;
    public static h f;
    public static i g;
    public static e h;
    public static g i;
    public static boolean l;
    public static int n;
    public static int p;
    public static int q;
    public static int r;
    public static int s;
    public static int t;
    public static long w;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final String[][] b = {new String[]{"cel_presente.png", "presente.png", "recompensas"}, new String[]{"cel_passe.png", "passe.png", "passe"}, new String[]{"cel_loja.png", "loja.png", "loja"}, new String[]{"cel_mochila.png", "mochila.png", "mochila"}};
    public static final int[] c = {1, 2, 4, 32};
    public static final ArrayList j = new ArrayList();
    public static String k = "";
    public static boolean m = true;
    public static String o = "";
    public static float u = 1.0f;
    public static Typeface v = Typeface.DEFAULT_BOLD;

    /* renamed from: com.blackcity.ui.a$a, reason: collision with other inner class name */
    public class ViewOnTouchListenerC0014a implements View.OnTouchListener {
        public final /* synthetic */ f a;

        public ViewOnTouchListenerC0014a(f fVar) {
            this.a = fVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                view.animate().cancel();
                view.animate().scaleX(0.88f).scaleY(0.88f).setDuration(70L).setListener(null).start();
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 3) {
                    return true;
                }
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
                return true;
            }
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(160L).setInterpolator(new OvershootInterpolator(2.0f)).start();
            if (!a.l && a.r(view, motionEvent)) {
                a.C(this.a);
            }
            return true;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ f a;

        public b(f fVar) {
            this.a = fVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (a.l) {
                this.a.d.setVisibility(8);
            }
        }
    }

    public static final class c extends Drawable {
        public final Paint a;

        public c() {
            this.a = new Paint(1);
        }

        public /* synthetic */ c(ViewOnTouchListenerC0014a viewOnTouchListenerC0014a) {
            this();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            float fWidth = getBounds().width() / 2.0f;
            float fHeight = getBounds().height() / 2.0f;
            float fMin = Math.min(fWidth, fHeight) * 1.1f;
            this.a.setShader(new RadialGradient(fWidth, fHeight, fMin, new int[]{1037687257, 14277081}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawCircle(fWidth, fHeight, fMin, this.a);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    public static final class d extends View {
        public final Paint a;
        public final Paint b;

        public d(Context context) {
            super(context);
            this.a = new Paint(1);
            this.b = new Paint(1);
            a.B(this);
            setClickable(false);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float f = width / 2.0f;
            if (width <= 0.0f) {
                return;
            }
            Paint paint = this.b;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new RadialGradient(f, f, f, new int[]{-1711288742, 16764506}, (float[]) null, tileMode));
            canvas.drawCircle(f, f, f, this.b);
            float f2 = f * 0.7f;
            this.a.setShader(new RadialGradient(f * 0.8f, f2, f2, new int[]{-1048, -12454, -2848238}, new float[]{0.0f, 0.55f, 1.0f}, tileMode));
            canvas.drawCircle(f, f, 0.62f * f, this.a);
        }
    }

    public static final class e extends View {
        public final Paint a;
        public final Paint b;
        public final Paint c;
        public final Paint d;
        public final Paint e;
        public final Path f;
        public float g;
        public float h;
        public int i;
        public ValueAnimator j;

        /* renamed from: com.blackcity.ui.a$e$a, reason: collision with other inner class name */
        public class C0015a implements ValueAnimator.AnimatorUpdateListener {
            public C0015a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.this.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e.this.invalidate();
            }
        }

        public e(Context context) {
            super(context);
            this.a = new Paint(1);
            Paint paint = new Paint(1);
            this.b = paint;
            Paint paint2 = new Paint(1);
            this.c = paint2;
            this.d = new Paint(1);
            Paint paint3 = new Paint(1);
            this.e = paint3;
            this.f = new Path();
            a.B(this);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint2.setStyle(style);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStrokeJoin(Paint.Join.ROUND);
            paint3.setTextAlign(Paint.Align.CENTER);
            paint3.setFakeBoldText(true);
        }

        public void b(boolean z) {
            ValueAnimator valueAnimator = this.j;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float[] fArr = new float[2];
            fArr[0] = this.g;
            fArr[1] = z ? 1.0f : 0.0f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
            this.j = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(300L);
            this.j.setInterpolator(new DecelerateInterpolator());
            this.j.addUpdateListener(new C0015a());
            this.j.start();
        }

        public void c(boolean z) {
            ValueAnimator valueAnimator = this.j;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g = z ? 1.0f : 0.0f;
            invalidate();
        }

        public void d(int i) {
            if (i == this.i) {
                return;
            }
            this.i = i;
            invalidate();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float f = width / 2.0f;
            if (width <= 0.0f) {
                return;
            }
            float f2 = 1.0f - (this.h * 0.06f);
            canvas.save();
            canvas.scale(f2, f2, f, f);
            Paint paint = this.a;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, width, new int[]{-1289870804, -1509159404, -1291187182}, new float[]{0.0f, 0.55f, 1.0f}, tileMode));
            canvas.drawCircle(f, f, f - 1.0f, this.a);
            this.b.setStrokeWidth(Math.max(1.0f, a.u * 1.4f));
            this.b.setColor(-1494430080);
            canvas.drawCircle(f, f, f - (a.u * 1.5f), this.b);
            canvas.save();
            canvas.rotate(this.g * 180.0f, f, f);
            float f3 = 0.12f * width;
            this.f.reset();
            float f4 = f - (0.6f * f3);
            float f5 = 1.1f * f3;
            this.f.moveTo(f4, f - f5);
            this.f.lineTo((f3 * 0.55f) + f, f);
            this.f.lineTo(f4, f + f5);
            this.c.setStrokeWidth(0.07f * width);
            this.c.setColor(-1946157056);
            canvas.drawPath(this.f, this.c);
            this.c.setStrokeWidth(0.05f * width);
            this.c.setColor(-3120);
            canvas.drawPath(this.f, this.c);
            canvas.restore();
            canvas.restore();
            if (this.g <= 0.5f || this.i <= 0) {
                return;
            }
            float f6 = 0.21f * width;
            float f7 = width - (0.9f * f6);
            float f8 = 0.95f * f6;
            this.d.setShader(new RadialGradient(f7 - (0.2f * f6), f8 - (0.3f * f6), f6 * 1.3f, new int[]{-1048, -12454, -2848238}, new float[]{0.0f, 0.55f, 1.0f}, tileMode));
            canvas.drawCircle(f7, f8, f6, this.d);
            this.e.setColor(-12966912);
            this.e.setTypeface(a.v);
            this.e.setTextSize(1.25f * f6);
            int i = this.i;
            canvas.drawText(i > 9 ? "9+" : String.valueOf(i), f7, f8 + (f6 * 0.44f), this.e);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.h = 1.0f;
                invalidate();
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 3) {
                    return true;
                }
                this.h = 0.0f;
                invalidate();
                return true;
            }
            this.h = 0.0f;
            invalidate();
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - a.w > 350) {
                long unused = a.w = jUptimeMillis;
                a.l();
            }
            return true;
        }
    }

    public static final class f {
        public String a;
        public int b;
        public boolean c;
        public FrameLayout d;
        public View e;
        public int f;

        public f() {
        }

        public /* synthetic */ f(ViewOnTouchListenerC0014a viewOnTouchListenerC0014a) {
            this();
        }
    }

    public static final class g extends FrameLayout {
        public final ImageView a;
        public final TextView b;
        public final Paint c;
        public final Paint d;
        public final RectF e;

        /* renamed from: com.blackcity.ui.a$g$a, reason: collision with other inner class name */
        public class ViewOnTouchListenerC0016a implements View.OnTouchListener {
            public ViewOnTouchListenerC0016a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    view.animate().scaleX(0.92f).scaleY(0.92f).setDuration(70L).start();
                    k.C((Activity) view.getContext(), motionEvent);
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
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
                    k.p();
                    return true;
                }
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(160L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                if (k.D(motionEvent)) {
                    return true;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (jUptimeMillis - a.w > 600 && a.r(view, motionEvent)) {
                    long unused = a.w = jUptimeMillis;
                    if (a.f != null) {
                        h unused2 = a.f;
                        com.blackcity.ui.g.A0("/dancar");
                    }
                }
                return true;
            }
        }

        public g(Context context) {
            super(context);
            this.c = new Paint(1);
            Paint paint = new Paint(1);
            this.d = paint;
            this.e = new RectF();
            a.B(this);
            setWillNotDraw(false);
            setClipChildren(false);
            paint.setStyle(Paint.Style.STROKE);
            ImageView imageView = new ImageView(context);
            this.a = imageView;
            Drawable drawableS = a.s(context, "cel_danca.png");
            imageView.setImageDrawable(drawableS == null ? a.s(context, "dancas.png") : drawableS);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            addView(imageView, new FrameLayout.LayoutParams(1, 1, 19));
            TextView textView = new TextView(context);
            this.b = textView;
            textView.setText("DANÇAR");
            textView.setVisibility(8);
            textView.setTextColor(-1);
            textView.setTypeface(a.v);
            textView.setLetterSpacing(0.09f);
            textView.setShadowLayer(3.0f, 0.0f, 1.0f, -1291845632);
            textView.setGravity(16);
            addView(textView, new FrameLayout.LayoutParams(-2, -1, 19));
            setOnTouchListener(new ViewOnTouchListenerC0016a());
        }

        public void a(int i) {
            float f = i;
            float fRound = Math.round(0.058f * f);
            int iRound = Math.round(0.86f * fRound);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
            layoutParams.width = iRound;
            layoutParams.height = iRound;
            layoutParams.leftMargin = Math.round(fRound * 0.07f);
            this.a.setLayoutParams(layoutParams);
            this.b.setTextSize(0, 0.021f * f);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams2.leftMargin = layoutParams.leftMargin + iRound + Math.round(f * 0.004f);
            this.b.setLayoutParams(layoutParams2);
            setVisibility(a.m ? 0 : 8);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            if (width <= 0.0f) {
                return;
            }
            this.e.set(1.0f, 1.0f, width - 1.0f, height - 1.0f);
            this.c.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, height, new int[]{-1289870804, -1509159404, -1291187182}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
            float f = height / 2.0f;
            canvas.drawRoundRect(this.e, f, f, this.c);
            this.d.setStrokeWidth(Math.max(1.0f, a.u * 1.4f));
            this.d.setColor(-1628647808);
            canvas.drawRoundRect(this.e, f, f, this.d);
            super.onDraw(canvas);
        }
    }

    public interface h {
        void a(String str, int i);
    }

    public static final class i extends View {
        public final Paint a;
        public final Paint b;
        public final Paint c;
        public final Paint d;
        public final RectF e;
        public float f;
        public float g;
        public float h;
        public float i;
        public ValueAnimator j;
        public final long k;

        /* renamed from: com.blackcity.ui.a$i$a, reason: collision with other inner class name */
        public class C0017a implements ValueAnimator.AnimatorUpdateListener {
            public C0017a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                i.this.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i.this.invalidate();
            }
        }

        public class b extends AnimatorListenerAdapter {
            public final /* synthetic */ float a;

            public b(float f) {
                this.a = f;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (this.a <= 0.001f) {
                    i.this.setVisibility(8);
                }
            }
        }

        public i(Context context) {
            super(context);
            this.a = new Paint(1);
            Paint paint = new Paint(1);
            this.b = paint;
            Paint paint2 = new Paint(1);
            this.c = paint2;
            Paint paint3 = new Paint(1);
            this.d = paint3;
            this.e = new RectF();
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 1.0f;
            this.i = -1.0f;
            this.k = SystemClock.uptimeMillis();
            a.B(this);
            setClickable(false);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint2.setStyle(style);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint3.setStyle(Paint.Style.FILL);
        }

        public void b(float f, float f2, long j, long j2) {
            ValueAnimator valueAnimator = this.j;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (j2 <= 0) {
                this.h = f2;
                setVisibility(f2 <= 0.001f ? 8 : 0);
                invalidate();
                return;
            }
            setVisibility(0);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
            this.j = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setStartDelay(j);
            this.j.setDuration(j2);
            this.j.setInterpolator(new DecelerateInterpolator(1.4f));
            this.j.addUpdateListener(new C0017a());
            this.j.addListener(new b(f2));
            this.j.start();
        }

        public float c() {
            return this.h;
        }

        public void d(int i, int i2, float f) {
            this.f = i;
            this.g = i2;
            this.i = f;
            invalidate();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float fMax = Math.max(this.g, this.f * this.h);
            float f = this.g;
            if (width <= 0.0f || this.h <= 0.001f) {
                return;
            }
            float f2 = width - fMax;
            float f3 = f / 2.0f;
            this.e.set(f2 + 1.0f, 1.0f, width - 1.0f, f - 1.0f);
            Paint paint = this.a;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{-1289870804, -1509159404, -1291187182}, new float[]{0.0f, 0.55f, 1.0f}, tileMode));
            this.a.setAlpha(Math.round(Math.min(1.0f, this.h + 0.4f) * 255.0f));
            canvas.drawRoundRect(this.e, f3, f3, this.a);
            this.b.setStrokeWidth(Math.max(1.0f, a.u * 1.4f));
            this.b.setColor(-1628647808);
            canvas.drawRoundRect(this.e, f3, f3, this.b);
            this.c.setStrokeWidth(Math.max(1.0f, a.u * 1.0f));
            this.c.setColor(1308622847);
            float f4 = f2 + f3;
            float f5 = width - f3;
            canvas.drawLine(f4, a.u * 2.5f, f5, a.u * 2.5f, this.c);
            float fUptimeMillis = ((SystemClock.uptimeMillis() - this.k) % 6000) / 6000.0f;
            if (this.h >= 0.999f && fUptimeMillis < 0.35f) {
                float f6 = ((fMax - (f3 * 2.0f)) * (fUptimeMillis / 0.35f)) + f4;
                float f7 = fMax * 0.18f;
                float f8 = f6 - f7;
                float f9 = f6 + f7;
                this.c.setShader(new LinearGradient(f8, 0.0f, f9, 0.0f, new int[]{16773320, -419434296, 16773320}, (float[]) null, tileMode));
                this.c.setStrokeWidth(Math.max(1.5f, a.u * 2.0f));
                canvas.drawLine(Math.max(f4, f8), 1.0f, Math.min(f5, f9), 1.0f, this.c);
                this.c.setShader(null);
            }
            if (this.h >= 0.999f) {
                float f10 = this.i;
                if (f10 > 0.0f) {
                    float f11 = f2 + f10;
                    float f12 = 0.24f * f;
                    float f13 = f * 0.76f;
                    this.d.setShader(new LinearGradient(0.0f, f12, 0.0f, f13, new int[]{14277081, -638792064, 14277081}, (float[]) null, tileMode));
                    canvas.drawRect(f11 - (a.u * 0.8f), f12, f11 + (a.u * 0.8f), f13, this.d);
                }
            }
            if (this.h >= 0.999f) {
                postInvalidateDelayed(fUptimeMillis < 0.35f ? 33L : 400L);
            }
        }
    }

    public static void A() {
        if (d == null || o.isEmpty()) {
            return;
        }
        try {
            d.getSharedPreferences("bc_barra", 0).edit().putBoolean("rec_" + o, l).apply();
        } catch (Throwable unused) {
        }
    }

    public static void B(View view) {
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
    }

    public static void C(f fVar) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - w < 600) {
            return;
        }
        w = jUptimeMillis;
        int i2 = fVar.b;
        if (i2 != 0) {
            int i3 = n;
            if ((i3 & i2) != 0) {
                n = (~i2) & i3;
                w(0);
            }
        }
        h hVar = f;
        if (hVar != null) {
            hVar.a(fVar.a, fVar.b);
        }
    }

    public static void l() {
        z(!l, true);
    }

    public static void m(boolean z) {
        l = z;
        Iterator it = j.iterator();
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            f fVar = (f) it.next();
            fVar.d.animate().cancel();
            fVar.d.setTranslationX(0.0f);
            fVar.d.setScaleX(1.0f);
            fVar.d.setScaleY(1.0f);
            fVar.d.setAlpha(1.0f);
            FrameLayout frameLayout = fVar.d;
            if (z) {
                i2 = 8;
            }
            frameLayout.setVisibility(i2);
        }
        g.b(z ? 0.0f : 1.0f, z ? 0.0f : 1.0f, 0L, 0L);
        h.c(z);
        w(0);
    }

    public static void n(int i2, int i3) {
        n = i2;
        w(i3);
    }

    public static void o(String str) {
        String str2;
        if (e == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        if (str.equals(k)) {
            return;
        }
        k = str;
        HashMap map = new HashMap();
        Iterator it = j.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            map.put(fVar.a, Integer.valueOf(fVar.f));
        }
        for (int size = j.size() - 1; size >= 0; size--) {
            ArrayList arrayList = j;
            f fVar2 = (f) arrayList.get(size);
            if (fVar2.c) {
                e.removeView(fVar2.d);
                arrayList.remove(size);
            }
        }
        int i2 = 0;
        for (String str3 : str.split(",")) {
            String strTrim = str3.trim();
            if (!strTrim.isEmpty() && strTrim.matches("[a-z0-9_]{1,20}") && i2 < 4) {
                i2++;
                if ("adm".equals(strTrim)) {
                    str2 = "cel_adm.png";
                } else if ("vip".equals(strTrim)) {
                    str2 = "cel_vip.png";
                } else if ("vendedor".equals(strTrim)) {
                    str2 = "cel_vendas.png";
                } else {
                    str2 = "cargo_" + strTrim + ".png";
                }
                j.add(v(d, str2, "cargo_" + strTrim + ".png", "cargo_" + strTrim, 0, true));
            }
        }
        int i3 = p;
        if (i3 <= 0) {
            return;
        }
        x(i3, q, r, s, t);
        Iterator it2 = j.iterator();
        while (it2.hasNext()) {
            f fVar3 = (f) it2.next();
            Integer num = (Integer) map.get(fVar3.a);
            if (!l) {
                if (num != null) {
                    fVar3.d.setTranslationX(num.intValue() - fVar3.f);
                    fVar3.d.animate().translationX(0.0f).setDuration(240L).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
                } else {
                    fVar3.d.setScaleX(0.3f);
                    fVar3.d.setScaleY(0.3f);
                    fVar3.d.setAlpha(0.0f);
                    fVar3.d.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setStartDelay(120L).setDuration(260L).setInterpolator(new OvershootInterpolator(1.6f)).setListener(null).start();
                }
            }
        }
    }

    public static void p(View view, int i2, int i3, int i4, int i5) {
        FrameLayout.LayoutParams layoutParams;
        if (view == null || (layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.leftMargin = i2;
        layoutParams.topMargin = i3;
        layoutParams.width = i4;
        layoutParams.height = i5;
        view.setLayoutParams(layoutParams);
    }

    public static void q(boolean z) {
        m = z;
        g gVar = i;
        if (gVar == null) {
            return;
        }
        int i2 = z ? 0 : 8;
        if (gVar.getVisibility() != i2) {
            i.setVisibility(i2);
        }
    }

    public static boolean r(View view, MotionEvent motionEvent) {
        return motionEvent.getX() >= ((float) (-view.getWidth())) * 0.15f && motionEvent.getX() <= ((float) view.getWidth()) * 1.15f && motionEvent.getY() >= ((float) (-view.getHeight())) * 0.15f && motionEvent.getY() <= ((float) view.getHeight()) * 1.15f;
    }

    public static Drawable s(Context context, String str) {
        Bitmap bitmapDecodeStream;
        File file;
        try {
            file = new File(context.getExternalFilesDir(null), "bc_hud/" + str);
        } catch (Throwable unused) {
        }
        if (file.isFile()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
            } finally {
                fileInputStream.close();
            }
        } else {
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream == null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("bc_hud/" + str);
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
        if (bitmapDecodeStream == null) {
            return null;
        }
        return new BitmapDrawable(context.getResources(), bitmapDecodeStream);
    }

    public static void t(String str) {
        Activity activity;
        if (str == null || str.isEmpty() || str.equals(o) || (activity = d) == null) {
            return;
        }
        o = str;
        boolean z = false;
        try {
            z = activity.getSharedPreferences("bc_barra", 0).getBoolean("rec_" + str, false);
        } catch (Throwable unused) {
        }
        if (z != l) {
            m(z);
        }
    }

    public static void u(Activity activity, FrameLayout frameLayout, h hVar) {
        if (activity == null || frameLayout == null || e != null) {
            return;
        }
        try {
            d = activity;
            e = frameLayout;
            f = hVar;
            u = activity.getResources().getDisplayMetrics().density;
            try {
                v = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
            } catch (Throwable unused) {
                v = Typeface.create("sans-serif-condensed", 1);
            }
            i iVar = new i(activity);
            g = iVar;
            frameLayout.addView(iVar, new FrameLayout.LayoutParams(1, 1, 51));
            frameLayout.removeView(iVar);
            int i2 = 0;
            while (true) {
                String[][] strArr = b;
                if (i2 >= strArr.length) {
                    e eVar = new e(activity);
                    h = eVar;
                    frameLayout.addView(eVar, new FrameLayout.LayoutParams(1, 1, 51));
                    frameLayout.removeView(eVar);
                    g gVar = new g(activity);
                    i = gVar;
                    frameLayout.addView(gVar, new FrameLayout.LayoutParams(1, 1, 51));
                    Log.i("BCUI", "barra celestial pronta");
                    return;
                }
                ArrayList arrayList = j;
                String[] strArr2 = strArr[i2];
                arrayList.add(v(activity, strArr2[0], strArr2[1], strArr2[2], c[i2], false));
                i2++;
            }
        } catch (Throwable th) {
            Log.e("BCUI", "barra celestial não montou", th);
        }
    }

    public static f v(Context context, String str, String str2, String str3, int i2, boolean z) {
        ViewOnTouchListenerC0014a viewOnTouchListenerC0014a = null;
        f fVar = new f(viewOnTouchListenerC0014a);
        fVar.a = str3;
        fVar.b = i2;
        fVar.c = z;
        FrameLayout frameLayout = new FrameLayout(context);
        fVar.d = frameLayout;
        frameLayout.setClipChildren(false);
        B(fVar.d);
        if (z) {
            View view = new View(context);
            view.setBackground(new c(viewOnTouchListenerC0014a));
            fVar.d.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
        ImageView imageView = new ImageView(context);
        Drawable drawableS = s(context, str);
        if (drawableS == null) {
            drawableS = s(context, str2);
        }
        imageView.setImageDrawable(drawableS);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        fVar.d.addView(imageView, new FrameLayout.LayoutParams(-1, -1, 17));
        d dVar = new d(context);
        fVar.e = dVar;
        dVar.setVisibility(8);
        fVar.d.addView(fVar.e, new FrameLayout.LayoutParams(1, 1, 53));
        fVar.d.setOnTouchListener(new ViewOnTouchListenerC0014a(fVar));
        FrameLayout frameLayout2 = e;
        FrameLayout frameLayout3 = fVar.d;
        frameLayout2.addView(frameLayout3, new FrameLayout.LayoutParams(1, 1, 51));
        frameLayout2.removeView(frameLayout3);
        return fVar;
    }

    public static void w(int i2) {
        Iterator it = j.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            f fVar = (f) it.next();
            int i4 = fVar.b;
            boolean z = (i4 == 0 || (i4 & n) == 0) ? false : true;
            if (z) {
                i3++;
            }
            fVar.e.setVisibility(z ? 0 : 8);
            if (z && (fVar.b & i2) != 0) {
                fVar.e.setScaleX(1.8f);
                fVar.e.setScaleY(1.8f);
                fVar.e.animate().scaleX(1.0f).scaleY(1.0f).setDuration(600L).setInterpolator(new OvershootInterpolator(3.0f)).start();
            }
        }
        e eVar = h;
        if (eVar != null) {
            eVar.d(i3);
        }
    }

    public static void x(int i2, int i3, int i4, int i5, int i6) {
        if (e == null || i2 <= 0 || i3 <= 0) {
            return;
        }
        p = i2;
        q = i3;
        r = i4;
        s = i5;
        t = i6;
        int iRound = Math.round(i3 * 0.076f);
        int iRound2 = Math.round((p - (q * 0.02f)) - iRound);
        int iRound3 = Math.round(q * 0.02f);
        int iRound4 = Math.round(q * 0.086f);
        p(h, iRound2, ((iRound4 - iRound) / 2) + iRound3, iRound, iRound);
        int iRound5 = Math.round(q * 0.076f);
        int iRound6 = Math.round(q * 0.06f);
        int iRound7 = Math.round(q * 0.016f);
        Iterator it = j.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            if (((f) it.next()).c) {
                i7++;
            }
        }
        int iRound8 = i7 > 0 ? Math.round(q * 0.026f) : 0;
        ArrayList arrayList = j;
        int size = (iRound7 * 2) + (arrayList.size() * iRound5) + iRound8;
        int iRound9 = iRound2 - Math.round(q * 0.012f);
        int i8 = iRound9 - size;
        int iRound10 = Math.round(p * 0.75f);
        p(g, iRound9 - iRound10, iRound3, iRound10, iRound4);
        g.d(size, iRound4, iRound8 > 0 ? ((arrayList.size() - i7) * iRound5) + iRound7 + (iRound8 / 2) : -1.0f);
        int i9 = i8 + iRound7;
        Iterator it2 = arrayList.iterator();
        int i10 = i9;
        while (it2.hasNext()) {
            f fVar = (f) it2.next();
            if (fVar.c && iRound8 > 0 && i10 == ((j.size() - i7) * iRound5) + i9) {
                i10 += iRound8;
            }
            int i11 = ((iRound5 - iRound6) / 2) + i10;
            fVar.f = i11;
            p(fVar.d, i11, ((iRound4 - iRound6) / 2) + iRound3, iRound6, iRound6);
            int iMax = Math.max(y(6.0f), Math.round(iRound6 * 0.26f));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fVar.e.getLayoutParams();
            layoutParams.width = iMax;
            layoutParams.height = iMax;
            fVar.e.setLayoutParams(layoutParams);
            i10 += iRound5;
        }
        int iRound11 = Math.round(q * 0.058f);
        Math.round(q * 0.165f);
        p(i, Math.max(0, r - (iRound11 / 2)), s + t + Math.round(q * 0.16f), iRound11, iRound11);
        i.a(q);
        if (l) {
            m(true);
        }
        w(0);
    }

    public static int y(float f2) {
        return Math.round(f2 * u);
    }

    public static void z(boolean z, boolean z2) {
        if (e == null) {
            return;
        }
        l = z;
        A();
        if (!z2 || p <= 0) {
            m(z);
            return;
        }
        int size = j.size();
        float left = h.getLeft() + (h.getWidth() / 2.0f);
        long j2 = 35;
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                f fVar = (f) j.get(i2);
                fVar.d.animate().cancel();
                fVar.d.animate().translationX((left - (fVar.f + (fVar.d.getWidth() / 2.0f))) * 0.85f).scaleX(0.25f).scaleY(0.25f).alpha(0.0f).setStartDelay(((size - 1) - i2) * 35).setDuration(220L).setInterpolator(new AccelerateInterpolator(1.3f)).setListener(new b(fVar)).start();
            }
            g.b(1.0f, 0.0f, 100L, 280L);
        } else {
            g.setVisibility(0);
            i iVar = g;
            iVar.b(iVar.c(), 1.0f, 0L, 260L);
            int i3 = 0;
            while (i3 < size) {
                f fVar2 = (f) j.get(i3);
                long j3 = (((size - 1) - i3) * j2) + 60;
                if (fVar2.d.getVisibility() != 0) {
                    fVar2.d.setTranslationX((left - (fVar2.f + (Math.max(1, fVar2.d.getWidth()) / 2.0f))) * 0.85f);
                    fVar2.d.setScaleX(0.25f);
                    fVar2.d.setScaleY(0.25f);
                    fVar2.d.setAlpha(0.0f);
                    fVar2.d.setVisibility(0);
                }
                fVar2.d.animate().cancel();
                fVar2.d.animate().translationX(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setStartDelay(j3).setDuration(260L).setInterpolator(new OvershootInterpolator(1.4f)).setListener(null).start();
                i3++;
                j2 = 35;
            }
        }
        h.b(z);
        w(0);
    }
}
