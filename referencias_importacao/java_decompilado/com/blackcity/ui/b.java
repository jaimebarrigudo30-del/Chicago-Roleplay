package com.blackcity.ui;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.imperiocity.tools.ConfigNovo;

/* loaded from: classes.dex */
public abstract class b {
    public static LinearLayout b;
    public static FrameLayout c;
    public static TextView d;
    public static long g;
    public static final String[] a = {"MÉDIO", "PERTO", "MÉDIO", "LONGE", "1ª PESSOA"};
    public static int e = 2;
    public static int f = -1;
    public static int h = -1;
    public static final Runnable i = new RunnableC0018b();

    public class a implements View.OnClickListener {
        public final /* synthetic */ Activity a;

        public a(Activity activity) {
            this.a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.i(this.a);
        }
    }

    /* renamed from: com.blackcity.ui.b$b, reason: collision with other inner class name */
    public class RunnableC0018b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (b.d != null) {
                b.d.setTextColor(-1929379841);
            }
        }
    }

    public static void c(Activity activity) {
        String str;
        SharedPreferences sharedPreferencesF = f(activity);
        e = Math.max(1, Math.min(4, sharedPreferencesF.getInt("pe", 2)));
        f = sharedPreferencesF.getInt("carro", -1);
        try {
            Ajustes.nEscrever(9, e);
            int i2 = f;
            if (i2 >= 0) {
                Ajustes.nEscrever(10, i2);
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            b = linearLayout;
            linearLayout.setOrientation(1);
            b.setGravity(1);
            b.setClipChildren(false);
            b.setFocusable(false);
            c = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(-1727000552);
            gradientDrawable.setStroke(Math.max(1, g(activity, 1.0f)), 1090519039);
            c.setBackground(gradientDrawable);
            c.setFocusable(false);
            ImageView imageView = new ImageView(activity);
            imageView.setImageBitmap(d(96));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            c.addView(imageView, new FrameLayout.LayoutParams(1, 1, 17));
            c.setOnClickListener(new a(activity));
            TextView textView = new TextView(activity);
            d = textView;
            textView.setTextColor(-1929379841);
            d.setTypeface(Typeface.DEFAULT_BOLD);
            d.setGravity(17);
            TextView textView2 = d;
            String[] strArr = a;
            textView2.setText(strArr[e]);
            d.setShadowLayer(3.0f, 0.0f, 1.0f, -872415232);
            b.addView(c, new LinearLayout.LayoutParams(1, 1));
            LinearLayout linearLayout2 = b;
            TextView textView3 = d;
            linearLayout2.addView(textView3, new LinearLayout.LayoutParams(-2, -2));
            linearLayout2.removeView(textView3);
            b.setVisibility(8);
            activity.addContentView(b, new FrameLayout.LayoutParams(-2, -2, 53));
            StringBuilder sb = new StringBuilder();
            sb.append("camera a pe: ");
            sb.append(strArr[e]);
            if (f >= 0) {
                str = ", carro lembrado " + f;
            } else {
                str = "";
            }
            sb.append(str);
            Log.i("BCUI", sb.toString());
        } catch (Throwable th) {
            Log.w("BCUI", "camera: sem a ponte nativa: " + th);
        }
    }

    public static Bitmap d(int i2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-419430401);
        float f2 = i2;
        float f3 = 0.08f * f2;
        RectF rectF = new RectF(f3, 0.3f * f2, f2 - f3, 0.86f * f2);
        float f4 = 0.12f * f2;
        canvas.drawRoundRect(rectF, f4, f4, paint);
        float f5 = 0.05f * f2;
        canvas.drawRoundRect(new RectF(0.32f * f2, 0.18f * f2, 0.62f * f2, 0.36f * f2), f5, f5, paint);
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        float f6 = 0.5f * f2;
        float f7 = 0.58f * f2;
        canvas.drawCircle(f6, f7, 0.19f * f2, paint);
        paint.setXfermode(null);
        paint.setColor(-419430401);
        canvas.drawCircle(f6, f7, f2 * 0.11f, paint);
        return bitmapCreateBitmap;
    }

    public static void e(Activity activity) {
        int height = activity.getWindow().getDecorView().getHeight();
        if (height <= 0 || height == h) {
            return;
        }
        h = height;
        float f2 = height;
        int iCamera = ConfigNovo.camera(Math.max(g(activity, 30.0f), Math.min(g(activity, 50.0f), Math.round(0.058f * f2))), activity);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c.getLayoutParams();
        layoutParams.width = iCamera;
        layoutParams.height = iCamera;
        c.setLayoutParams(layoutParams);
        View childAt = c.getChildAt(0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        float f3 = iCamera * 0.56f;
        layoutParams2.width = Math.round(f3);
        layoutParams2.height = Math.round(f3);
        childAt.setLayoutParams(layoutParams2);
        d.setTextSize(0, Math.max(g(activity, 8.0f), 0.018f * f2));
        d.setPadding(g(activity, 4.0f), g(activity, 2.0f), g(activity, 4.0f), 0);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b.getLayoutParams();
        layoutParams3.rightMargin = Math.round(0.03f * f2);
        layoutParams3.topMargin = Math.round(f2 * 0.333f);
        b.setLayoutParams(layoutParams3);
    }

    public static SharedPreferences f(Activity activity) {
        return activity.getSharedPreferences("bc_camera", 0);
    }

    public static int g(Activity activity, float f2) {
        return Math.round(f2 * activity.getResources().getDisplayMetrics().density);
    }

    public static void h(Activity activity) {
        if (activity != null) {
            try {
                if (d == null || c == null) {
                    return;
                }
                i(activity);
            } catch (Throwable th) {
                Log.w("BCUI", "camera tecla: " + th);
            }
        }
    }

    public static void i(Activity activity) {
        int i2 = e;
        int i3 = i2 < 4 ? 1 + i2 : 1;
        e = i3;
        try {
            Ajustes.nEscrever(9, i3);
        } catch (Throwable th) {
            Log.w("BCUI", "camera: " + th);
        }
        f(activity).edit().putInt("pe", e).apply();
        TextView textView = d;
        String[] strArr = a;
        textView.setText(strArr[e]);
        d.setTextColor(-1);
        TextView textView2 = d;
        Runnable runnable = i;
        textView2.removeCallbacks(runnable);
        d.postDelayed(runnable, 1500L);
        c.animate().cancel();
        c.setScaleX(0.9f);
        c.setScaleY(0.9f);
        c.animate().scaleX(1.0f).scaleY(1.0f).setDuration(160L).start();
        Log.i("BCUI", "camera a pe -> " + strArr[e]);
    }

    public static void j(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        try {
            if (b == null) {
                c(activity);
            }
            LinearLayout linearLayout = b;
            if (linearLayout == null) {
                return;
            }
            int i2 = z ? 0 : 8;
            if (linearLayout.getVisibility() != i2) {
                b.setVisibility(i2);
            }
            e(activity);
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - g > 2000) {
                g = jUptimeMillis;
                int iRound = Math.round(Ajustes.nLer(10));
                if (iRound < 0 || iRound > 5 || iRound == f) {
                    return;
                }
                f = iRound;
                f(activity).edit().putInt("carro", iRound).apply();
            }
        } catch (Throwable th) {
            Log.w("BCUI", "camera: " + th);
        }
    }
}
