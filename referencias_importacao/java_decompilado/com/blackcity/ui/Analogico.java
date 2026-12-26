package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.Log;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;

/* loaded from: classes.dex */
abstract class Analogico {
    public static b a;
    public static boolean b;
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static float g;
    public static float h;
    public static float i;
    public static float j;
    public static float k;
    public static float l;
    public static long m;
    public static final float[] f = new float[6];
    public static final Choreographer.FrameCallback n = new a();

    public class a implements Choreographer.FrameCallback {
        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            if (!Analogico.c || !Analogico.b) {
                boolean unused = Analogico.d = false;
                return;
            }
            try {
                Analogico.j(j / 1000000);
            } catch (Throwable th) {
                Log.w("BCUI", "analógico: " + th);
            }
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public static final class b extends View {
        public float a;
        public final Paint b;
        public final Paint c;
        public final Paint d;
        public final Paint e;
        public final float f;

        public b(Context context) {
            super(context);
            this.a = 100.0f;
            Paint paint = new Paint(1);
            this.b = paint;
            this.c = new Paint(1);
            this.d = new Paint(1);
            Paint paint2 = new Paint(1);
            this.e = paint2;
            this.f = context.getResources().getDisplayMetrics().density;
            setFocusable(false);
            setFocusableInTouchMode(false);
            setClickable(false);
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-2500135);
            paint2.setStyle(Paint.Style.FILL);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            float f = Analogico.k;
            this.c.setShader(new RadialGradient(width, height, this.a, new int[]{637534208, BasicMeasure.EXACTLY, 1711276032}, new float[]{0.0f, 0.75f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawCircle(width, height, this.a, this.c);
            this.c.setShader(null);
            this.b.setStrokeWidth(Math.max(1.0f, this.f * 7.0f));
            this.b.setAlpha((int) ((50.0f * f) + 28.0f));
            canvas.drawCircle(width, height, this.a - (this.f * 2.0f), this.b);
            this.b.setStrokeWidth(Math.max(1.0f, this.f * 2.0f));
            this.b.setAlpha((int) ((105.0f * f) + 150.0f));
            canvas.drawCircle(width, height, this.a - (this.f * 2.0f), this.b);
            this.e.setColor(-2130706433);
            float f2 = this.a;
            float f3 = 0.07f * f2;
            float f4 = f2 * 0.8f;
            for (int i = 0; i < 4; i++) {
                canvas.save();
                canvas.rotate(i * 90.0f, width, height);
                Path path = new Path();
                float f5 = height - f4;
                path.moveTo(width, f5 - f3);
                float f6 = f5 + (0.4f * f3);
                path.lineTo(width - f3, f6);
                path.lineTo(width + f3, f6);
                path.close();
                canvas.drawPath(path, this.e);
                canvas.restore();
            }
            float f7 = this.a;
            float f8 = 0.4f * f7;
            float f9 = f7 - (0.55f * f8);
            float f10 = width + (Analogico.g * f9);
            float f11 = height + (Analogico.h * f9);
            this.d.setShader(new RadialGradient(f10, f11 - (0.3f * f8), f8 * 1.2f, new int[]{-218103809, -639047442, -1281318742}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            this.d.setAlpha((int) ((80.0f * f) + 175.0f));
            canvas.drawCircle(f10, f11, f8, this.d);
            this.d.setShader(null);
            this.b.setStrokeWidth(Math.max(1.0f, this.f * 1.8f));
            this.b.setAlpha((int) ((f * 165.0f) + 90.0f));
            canvas.drawCircle(f10, f11, f8, this.b);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return false;
        }
    }

    public static void h(Activity activity) {
        if (b || activity == null) {
            return;
        }
        try {
            if (!HudEditor.T(activity)) {
                Log.w("BCUI", "analógico fixo: sem a ponte nativa");
                return;
            }
            b bVar = new b(activity);
            a = bVar;
            bVar.setVisibility(8);
            activity.addContentView(a, new FrameLayout.LayoutParams(1, 1, 51));
            b = true;
            e = true;
            try {
                nDesenhoGta(true);
            } catch (Throwable th) {
                Log.w("BCUI", "analógico: desenho do GTA: " + th);
            }
            int i2 = activity.getResources().getDisplayMetrics().widthPixels;
            int i3 = activity.getResources().getDisplayMetrics().heightPixels;
            i(Math.max(i2, i3), Math.min(i2, i3));
            Log.i("BCUI", "analógico fixo pronto");
        } catch (Throwable th2) {
            Log.e("BCUI", "o analógico fixo não ligou", th2);
        }
    }

    public static void i(int i2, int i3) {
        if (!b || i2 <= 0 || i3 <= 0) {
            return;
        }
        float f2 = i3;
        float f3 = 0.125f * f2;
        int iRound = Math.round(2.6f * f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a.getLayoutParams();
        layoutParams.width = iRound;
        layoutParams.height = iRound;
        float f4 = iRound / 2.0f;
        layoutParams.leftMargin = Math.round((0.235f * f2) - f4);
        layoutParams.topMargin = Math.round((f2 * 0.79f) - f4);
        b bVar = a;
        bVar.a = f3;
        bVar.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(long j2) {
        boolean z;
        float fMax = m == 0 ? 0.016f : Math.max(0.0f, Math.min(0.1f, (j2 - r0) / 1000.0f));
        m = j2;
        try {
        } catch (Throwable unused) {
            e = false;
        }
        int iNLer = e ? nLer(f) : 0;
        if (iNLer != 0) {
            z = f[1] != 0.0f;
        }
        i = z ? f[2] : 0.0f;
        j = z ? f[3] : 0.0f;
        float f2 = -fMax;
        float fExp = 1.0f - ((float) Math.exp(f2 / (z ? 0.035f : 0.09f)));
        float f3 = g;
        g = f3 + ((i - f3) * fExp);
        float f4 = h;
        h = f4 + ((j - f4) * fExp);
        float f5 = k;
        k = f5 + (((z ? 1.0f : 0.0f) - f5) * (1.0f - ((float) Math.exp(f2 / 0.1f))));
        float f6 = l;
        float fExp2 = f6 + (((iNLer != 0 ? 1.0f : 0.0f) - f6) * (1.0f - ((float) Math.exp(f2 / 0.12f))));
        l = fExp2;
        if (fExp2 < 0.01f && iNLer == 0) {
            if (a.getVisibility() != 8) {
                a.setVisibility(8);
            }
        } else {
            if (a.getVisibility() != 0) {
                a.setVisibility(0);
            }
            a.setAlpha(l);
            a.invalidate();
        }
    }

    public static void k(boolean z) {
        if (!b || z == c) {
            return;
        }
        c = z;
        if (z && !d) {
            d = true;
            m = 0L;
            Choreographer.getInstance().postFrameCallback(n);
        }
        if (z) {
            return;
        }
        a.setVisibility(8);
    }

    public static native boolean nDesenhoGta(boolean z);

    public static native int nLer(float[] fArr);
}
