package com.blackcity.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.io.FileInputStream;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class d {
    public static LinearLayout a = null;
    public static FrameLayout b = null;
    public static c c = null;
    public static View d = null;
    public static ImageView e = null;
    public static b f = null;
    public static TextView g = null;
    public static ObjectAnimator h = null;
    public static float i = 0.025f;
    public static float j = 0.435f;
    public static float k = 1.0f;
    public static float l = 1.0f;
    public static int m = -1;
    public static int n = -1;
    public static boolean o = true;
    public static boolean p = false;
    public static boolean q = false;
    public static int r = 0;
    public static long s = 0;
    public static float t = 1.0f;

    public class a implements View.OnTouchListener {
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
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(170L).setInterpolator(new OvershootInterpolator(2.2f)).start();
            if (!d.p && d.h(view, motionEvent)) {
                d.v();
            }
            return true;
        }
    }

    public static final class b extends View {
        public final Paint a;
        public final Paint b;

        public b(Context context) {
            super(context);
            this.a = new Paint(1);
            this.b = new Paint(1);
            d.t(this);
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

    public static final class c extends View {
        public final Paint a;
        public final Paint b;
        public final Paint c;
        public final RectF d;

        public c(Context context) {
            super(context);
            this.a = new Paint(1);
            Paint paint = new Paint(1);
            this.b = paint;
            Paint paint2 = new Paint(1);
            this.c = paint2;
            this.d = new RectF();
            d.t(this);
            setClickable(false);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint2.setStyle(style);
            paint2.setStrokeCap(Paint.Cap.ROUND);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float f = width / 2.0f;
            if (width <= 0.0f) {
                return;
            }
            Paint paint = this.a;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, width, new int[]{-1289870804, -1509159404, -1291187182}, new float[]{0.0f, 0.55f, 1.0f}, tileMode));
            canvas.drawCircle(f, f, f - 1.0f, this.a);
            float fMax = Math.max(1.2f, 0.022f * width);
            this.b.setStrokeWidth(fMax);
            this.b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, width, new int[]{-419436632, -1276326272, -1934061249}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
            canvas.drawCircle(f, f, (f - (fMax / 2.0f)) - 0.5f, this.b);
            this.c.setStrokeWidth(Math.max(1.0f, 0.014f * width));
            this.c.setColor(1090519039);
            float f2 = 0.12f * width;
            float f3 = width - f2;
            this.d.set(f2, f2, f3, f3);
            canvas.drawArc(this.d, 205.0f, 70.0f, false, this.c);
        }
    }

    /* renamed from: com.blackcity.ui.d$d, reason: collision with other inner class name */
    public static final class C0019d extends Drawable {
        public final Paint a;

        public C0019d() {
            this.a = new Paint(1);
        }

        public /* synthetic */ C0019d(a aVar) {
            this();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            float fWidth = getBounds().width() / 2.0f;
            float fHeight = getBounds().height() / 2.0f;
            float fMin = Math.min(fWidth, fHeight);
            if (fMin <= 0.0f) {
                return;
            }
            this.a.setShader(new RadialGradient(fWidth, fHeight, fMin, new int[]{14277081, 14277081, -2131964288, 14277081}, new float[]{0.0f, 0.62f, 0.78f, 1.0f}, Shader.TileMode.CLAMP));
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

    public static void e(boolean z) {
        View view = d;
        if (view == null) {
            return;
        }
        if (!z) {
            ObjectAnimator objectAnimator = h;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            h = null;
            return;
        }
        if (h != null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.3f, 0.85f);
        h = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(2200L);
        h.setRepeatMode(2);
        h.setRepeatCount(-1);
        h.start();
    }

    public static void f(int i2, int i3) {
        r = i2;
        p((i3 & 16) != 0);
    }

    public static void g(Activity activity) {
        t = activity.getResources().getDisplayMetrics().density;
        m(activity);
        LinearLayout linearLayout = new LinearLayout(activity);
        a = linearLayout;
        linearLayout.setOrientation(1);
        a.setGravity(1);
        a.setClipChildren(false);
        a.setClipToPadding(false);
        t(a);
        FrameLayout frameLayout = new FrameLayout(activity);
        b = frameLayout;
        frameLayout.setClipChildren(false);
        b.setClipToPadding(false);
        t(b);
        View view = new View(activity);
        d = view;
        view.setBackground(new C0019d(null));
        d.setClickable(false);
        d.setAlpha(0.45f);
        t(d);
        b.addView(d, new FrameLayout.LayoutParams(1, 1, 17));
        c cVar = new c(activity);
        c = cVar;
        b.addView(cVar, new FrameLayout.LayoutParams(-1, -1, 17));
        e = new ImageView(activity);
        Drawable drawableS = com.blackcity.ui.a.s(activity, "cel_celular3d.png");
        if (drawableS == null) {
            drawableS = com.blackcity.ui.a.s(activity, "cel_celular.png");
        }
        if (drawableS == null) {
            drawableS = com.blackcity.ui.a.s(activity, "celular.png");
        }
        e.setImageDrawable(drawableS);
        e.setScaleType(ImageView.ScaleType.FIT_CENTER);
        e.setClickable(false);
        t(e);
        b.addView(e, new FrameLayout.LayoutParams(1, 1, 17));
        b bVar = new b(activity);
        f = bVar;
        bVar.setVisibility(8);
        b.addView(f, new FrameLayout.LayoutParams(1, 1, 53));
        b.setContentDescription("CELULAR");
        b.setOnTouchListener(new a());
        TextView textView = new TextView(activity);
        g = textView;
        textView.setText("CELULAR");
        g.setTextColor(-1275071536);
        g.setTypeface(Typeface.DEFAULT_BOLD);
        g.setLetterSpacing(0.06f);
        g.setGravity(17);
        g.setShadowLayer(3.0f, 0.0f, 1.0f, -872415232);
        g.setIncludeFontPadding(false);
        t(g);
        a.addView(b, new LinearLayout.LayoutParams(1, 1));
        a.addView(g, new LinearLayout.LayoutParams(-2, -2));
        a.setVisibility(8);
        activity.addContentView(a, new FrameLayout.LayoutParams(-2, -2, 53));
        o = true;
        StringBuilder sb = new StringBuilder();
        sb.append("botao celular pronto (foto 3d: ");
        sb.append(drawableS != null);
        sb.append(")");
        Log.i("BCUI", sb.toString());
    }

    public static boolean h(View view, MotionEvent motionEvent) {
        return motionEvent.getX() >= ((float) (-view.getWidth())) * 0.15f && motionEvent.getX() <= ((float) view.getWidth()) * 1.15f && motionEvent.getY() >= ((float) (-view.getHeight())) * 0.15f && motionEvent.getY() <= ((float) view.getHeight()) * 1.15f;
    }

    public static void i(float f2, float f3, float f4, float f5) {
        float fMax;
        float fMax2;
        k = Math.max(0.6f, Math.min(1.6f, f4));
        l = Math.max(0.15f, Math.min(1.0f, f5));
        int i2 = n;
        if (i2 <= 0 || m <= 0) {
            fMax = 2.4f;
            fMax2 = 0.95f;
        } else {
            int iJ = j(i2);
            fMax = Math.max(0.0f, (m - iJ) / n);
            fMax2 = Math.max(0.0f, (r1 - iJ) / n);
        }
        i = Math.max(0.0f, Math.min(fMax, f2));
        j = Math.max(0.0f, Math.min(fMax2, f3));
        o = true;
        LinearLayout linearLayout = a;
        if (linearLayout == null || !(linearLayout.getContext() instanceof Activity)) {
            return;
        }
        q((Activity) a.getContext());
    }

    public static int j(int i2) {
        return Math.max(r(40.0f), Math.min(r(128.0f), Math.round(i2 * 0.1f * k)));
    }

    public static float[] k() {
        return new float[]{i, j, k, l};
    }

    public static JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("dx", i);
            jSONObject.put("dy", j);
            jSONObject.put("esc", k);
            jSONObject.put("alfa", l);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static void m(Context context) {
        try {
            File file = new File(context.getExternalFilesDir(null), "bc_hud_layout.json");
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
                JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArr, 0, i2, Key.STRING_CHARSET_NAME)).optJSONObject("hud");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("celular") : null;
                if (jSONObjectOptJSONObject2 == null) {
                    return;
                }
                i = (float) jSONObjectOptJSONObject2.optDouble("dx", 0.02500000037252903d);
                j = (float) jSONObjectOptJSONObject2.optDouble("dy", 0.4350000023841858d);
                k = Math.max(0.6f, Math.min(1.6f, (float) jSONObjectOptJSONObject2.optDouble("esc", 1.0d)));
                l = Math.max(0.15f, Math.min(1.0f, (float) jSONObjectOptJSONObject2.optDouble("alfa", 1.0d)));
            }
        } catch (Throwable th2) {
            Log.w("BCUI", "celular: layout salvo: " + th2);
        }
    }

    public static void n() {
        int i2 = r;
        if ((i2 & 16) == 0) {
            return;
        }
        r = i2 & (-17);
        p(false);
    }

    public static void o(boolean z) {
        p = z;
        LinearLayout linearLayout = a;
        if (linearLayout != null && z) {
            linearLayout.setVisibility(0);
            o = true;
            if (a.getContext() instanceof Activity) {
                q((Activity) a.getContext());
            }
        }
    }

    public static void p(boolean z) {
        b bVar = f;
        if (bVar == null) {
            return;
        }
        boolean z2 = (r & 16) != 0;
        int i2 = z2 ? 0 : 8;
        if (bVar.getVisibility() != i2) {
            f.setVisibility(i2);
        }
        if (z2 && z) {
            f.setScaleX(1.8f);
            f.setScaleY(1.8f);
            f.animate().scaleX(1.0f).scaleY(1.0f).setDuration(600L).setInterpolator(new OvershootInterpolator(3.0f)).start();
            FrameLayout frameLayout = b;
            if (frameLayout != null) {
                frameLayout.animate().cancel();
                b.setRotation(0.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(b, (Property<FrameLayout, Float>) View.ROTATION, 0.0f, -7.0f, 7.0f, -5.0f, 5.0f, -2.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(520L);
                objectAnimatorOfFloat.start();
            }
        }
    }

    public static void q(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        int width = decorView.getWidth();
        int height = decorView.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        if (!o && width == m && height == n) {
            return;
        }
        m = width;
        n = height;
        o = false;
        int iJ = j(height);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b.getLayoutParams();
        layoutParams.width = iJ;
        layoutParams.height = iJ;
        b.setLayoutParams(layoutParams);
        float f2 = iJ;
        u(d, Math.round(f2 * 1.3f));
        u(e, Math.round(1.16f * f2));
        u(f, Math.max(r(9.0f), Math.round(0.24f * f2)));
        float f3 = height;
        g.setTextSize(0, Math.max(r(8.0f), 0.017f * f3 * Math.min(1.3f, k)));
        g.setPadding(r(4.0f), Math.round(f2 * 0.06f), r(4.0f), 0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) a.getLayoutParams();
        layoutParams2.rightMargin = Math.max(0, Math.min(width - Math.max(iJ, a.getWidth()), Math.round(i * f3)));
        layoutParams2.topMargin = Math.max(0, Math.min(height - iJ, Math.round(f3 * j)));
        a.setLayoutParams(layoutParams2);
        a.setAlpha(l);
    }

    public static int r(float f2) {
        return Math.round(f2 * t);
    }

    public static RectF s() {
        FrameLayout frameLayout;
        if (a == null || (frameLayout = b) == null || frameLayout.getWidth() == 0 || a.getVisibility() != 0) {
            return null;
        }
        float left = a.getLeft() + b.getLeft();
        float top = a.getTop() + b.getTop();
        return new RectF(left, top, b.getWidth() + left, b.getHeight() + top);
    }

    public static void t(View view) {
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
        try {
            view.setDefaultFocusHighlightEnabled(false);
        } catch (Throwable unused) {
        }
    }

    public static void u(View view, int i2) {
        if (view == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams.width == i2 && layoutParams.height == i2) {
            return;
        }
        layoutParams.width = i2;
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    public static void v() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - s < 600) {
            return;
        }
        s = jUptimeMillis;
        n();
        g.b();
    }

    public static void w(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        try {
            if (a == null) {
                g(activity);
            }
            if (a == null) {
                return;
            }
            int i2 = 0;
            boolean z2 = p || !(!z || q || Ponte.N() || TecladoMouse.N());
            if (!z2) {
                i2 = 8;
            }
            if (a.getVisibility() != i2) {
                a.setVisibility(i2);
                e(z2);
            }
            q(activity);
        } catch (Throwable th) {
            Log.w("BCUI", "celular: " + th);
        }
    }
}
