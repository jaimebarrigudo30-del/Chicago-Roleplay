package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import ch.qos.logback.core.CoreConstants;
import com.bumptech.glide.load.Key;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.LongCompanionObject;
import org.ini4j.Registry;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
abstract class Minimapa {
    public static final float[] A;
    public static final float[] B;
    public static int C;
    public static final boolean[] D;
    public static String E;
    public static final int[] F;
    public static final String[] G;
    public static final int[] H;
    public static boolean I;
    public static float J;
    public static float K;
    public static volatile float[] L;
    public static long M;
    public static boolean N;
    public static float[] O;
    public static float[] P;
    public static int[][] Q;
    public static final ExecutorService R;
    public static final Runnable S;
    public static final Map T;
    public static final HashSet U;
    public static final Map a = new HashMap();
    public static final Handler b;
    public static Activity c;
    public static g d;
    public static FrameLayout.LayoutParams e;
    public static boolean f;
    public static boolean g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static long k;
    public static long l;
    public static int m;
    public static final float[] n;
    public static final float[] o;
    public static boolean p;
    public static final float[] q;
    public static final int[] r;
    public static int s;
    public static boolean t;
    public static final int[] u;
    public static final float[] v;
    public static final float[] w;
    public static int x;
    public static String[] y;
    public static final int[] z;

    public class a implements View.OnClickListener {
        public final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Runnable runnable = this.a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONArray jSONArray = new JSONArray(Minimapa.a0(this.a, "bc_hud/mm/pois.json"));
                int length = jSONArray.length();
                String[] strArr = new String[length];
                for (int i = 0; i < length; i++) {
                    strArr[i] = jSONArray.optString(i, "OUTRO");
                }
                String[] unused = Minimapa.y = strArr;
            } catch (Throwable th) {
                Log.w("BCMini", "sem pois.json: " + th);
            }
        }
    }

    public class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (Minimapa.g && Minimapa.f) {
                try {
                    Minimapa.g0();
                } catch (Throwable th) {
                    Log.w("BCMini", "tique: " + th);
                }
                Minimapa.b.postDelayed(this, 33L);
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;

        public class a implements Runnable {
            public final /* synthetic */ float[] a;

            public a(float[] fArr) {
                this.a = fArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean unused = Minimapa.N = false;
                if (Minimapa.I && Minimapa.J == d.this.c) {
                    float f = Minimapa.K;
                    d dVar = d.this;
                    float f2 = dVar.d;
                    if (f == f2) {
                        float[] fArr = this.a;
                        if (fArr == null) {
                            fArr = new float[]{dVar.a, dVar.b, dVar.c, f2};
                        }
                        float[] unused2 = Minimapa.L = fArr;
                    }
                }
            }
        }

        public d(float f, float f2, float f3, float f4) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        @Override // java.lang.Runnable
        public void run() {
            float[] fArrQ;
            try {
                fArrQ = Minimapa.Q(this.a, this.b, this.c, this.d);
            } catch (Throwable th) {
                Log.w("BCMini", "rota: " + th);
                fArrQ = null;
            }
            Minimapa.b.post(new a(fArrQ));
        }
    }

    public class e extends LinkedHashMap {
        public e(int i, float f, boolean z) {
            super(i, f, z);
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return size() > 12;
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public f(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmapDecodeStream = null;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                InputStream inputStreamOpen = Minimapa.c.getAssets().open("imperio_minimapa/t_" + this.a + "_" + this.b + ".webp");
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen, null, options);
                    inputStreamOpen.close();
                } catch (Throwable th) {
                    inputStreamOpen.close();
                    throw th;
                }
            } catch (Throwable th2) {
                Log.w("BCMini", "ladrilho " + this.a + "," + this.b + ": " + th2);
            }
            synchronized (Minimapa.T) {
                if (bitmapDecodeStream != null) {
                    try {
                        Minimapa.T.put(Integer.valueOf(this.c), bitmapDecodeStream);
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                Minimapa.U.remove(Integer.valueOf(this.c));
            }
        }
    }

    public static final class g extends View {
        public final float a;
        public int b;
        public int c;
        public float d;
        public float e;
        public float f;
        public float g;
        public boolean h;
        public final Paint i;
        public final Paint j;
        public final Paint k;
        public final Paint l;
        public final Paint m;
        public final Path n;
        public final Path o;
        public final Path p;
        public final HashMap q;
        public RadialGradient r;
        public int s;
        public final Typeface t;

        public g(Context context) {
            Typeface typefaceCreate;
            super(context);
            this.f = 230.0f;
            this.i = new Paint(2);
            this.j = new Paint(1);
            this.k = new Paint(1);
            this.l = new Paint(1);
            this.m = new Paint(3);
            this.n = new Path();
            this.o = new Path();
            this.p = new Path();
            this.q = new HashMap();
            this.a = context.getResources().getDisplayMetrics().density;
            try {
                typefaceCreate = Typeface.createFromAsset(context.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
            } catch (Throwable unused) {
                typefaceCreate = Typeface.create("sans-serif-condensed", 1);
            }
            this.t = typefaceCreate;
            this.k.setStyle(Paint.Style.STROKE);
            this.k.setStrokeJoin(Paint.Join.ROUND);
            this.k.setStrokeCap(Paint.Cap.ROUND);
            this.l.setTypeface(typefaceCreate);
            this.l.setTextAlign(Paint.Align.CENTER);
        }

        public void a(int i, int i2) {
            this.b = i;
            this.c = i2;
            float f = i + i2;
            this.e = f;
            this.d = f;
            this.n.reset();
            this.n.addCircle(this.d, this.e, this.b, Path.Direction.CW);
            this.r = new RadialGradient(this.d, this.e, this.b, new int[]{0, 0, -2013265920}, new float[]{0.0f, 0.72f, 1.0f}, Shader.TileMode.CLAMP);
            this.s = Math.max(Math.round(this.a * 18.0f), Math.round(this.b * 0.27f));
            this.q.clear();
            Path path = this.p;
            path.reset();
            path.moveTo(0.0f, -1.0f);
            path.quadTo(-0.85f, -0.1f, -0.65f, 0.45f);
            path.quadTo(-0.55f, 0.95f, 0.0f, 0.95f);
            path.quadTo(0.55f, 0.95f, 0.65f, 0.45f);
            path.quadTo(0.85f, -0.1f, 0.0f, -1.0f);
            path.close();
        }

        public final Bitmap b(String str) {
            Bitmap bitmap = (Bitmap) this.q.get(str);
            if (bitmap != null) {
                return bitmap;
            }
            Object[] objArr = (Object[]) Minimapa.a.get(str);
            if (objArr == null) {
                objArr = (Object[]) Minimapa.a.get("OUTRO");
            }
            int i = this.s;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint(1);
            float f = i;
            float f2 = f / 2.0f;
            float f3 = f2 - (this.a * 1.2f);
            paint.setColor(-1442840576);
            float f4 = this.a;
            canvas.drawCircle(f2, (0.8f * f4) + f2, (f4 * 0.5f) + f3, paint);
            paint.setColor(((Integer) objArr[0]).intValue());
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(Math.max(1.0f, this.a * 1.2f));
            paint.setColor(-1);
            canvas.drawCircle(f2, f2, f3, paint);
            Paint paint2 = new Paint(1);
            paint2.setTextAlign(Paint.Align.CENTER);
            paint2.setTextSize(f * 0.5f);
            String str2 = (String) objArr[1];
            if (paint2.hasGlyph(str2)) {
                Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
                canvas.drawText(str2, f2, f2 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint2);
            } else {
                paint2.setTypeface(this.t);
                paint2.setColor(-1);
                Paint.FontMetrics fontMetrics2 = paint2.getFontMetrics();
                canvas.drawText(str.substring(0, 1), f2, f2 - ((fontMetrics2.ascent + fontMetrics2.descent) / 2.0f), paint2);
            }
            this.q.put(str, bitmapCreateBitmap);
            return bitmapCreateBitmap;
        }

        public final Bitmap c(int i, int i2) {
            float f;
            char cCharAt;
            char cCharAt2;
            StringBuilder sb = new StringBuilder();
            sb.append(Registry.Key.DEFAULT_NAME);
            sb.append(i);
            sb.append(":");
            int i3 = i2 >>> 8;
            sb.append(i3);
            String string = sb.toString();
            if (this.q.containsKey(string)) {
                return (Bitmap) this.q.get(string);
            }
            Bitmap bitmap = null;
            try {
                InputStream inputStreamOpen = getContext().getAssets().open(String.format(Locale.US, "bc2/icones/m%02d.png", Integer.valueOf(i)));
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    if (bitmapDecodeStream != null) {
                        int iMax = Math.max(Math.round(this.a * 13.0f), Math.round(this.s * 0.95f));
                        if (string.startsWith("@8") && (cCharAt2 = string.charAt(2)) >= '0' && cCharAt2 <= '6') {
                            iMax = Math.round(iMax * 1.5f);
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        Paint paint = new Paint(3);
                        float f2 = iMax / 2.0f;
                        float f3 = f2 - (this.a * 1.0f);
                        if (!string.startsWith("@8") || (cCharAt = string.charAt(2)) < '0' || cCharAt > '6') {
                            paint.setColor(-1442840576);
                            float f4 = this.a;
                            canvas.drawCircle(f2, (0.7f * f4) + f2, (f4 * 0.4f) + f3, paint);
                            paint.setColor(-435023336);
                            canvas.drawCircle(f2, f2, f3, paint);
                            paint.setStyle(Paint.Style.STROKE);
                            paint.setStrokeWidth(Math.max(1.4f, this.a * 1.8f));
                            paint.setColor(i3 | ViewCompat.MEASURED_STATE_MASK);
                            canvas.drawCircle(f2, f2, f3 - (this.a * 0.6f), paint);
                            f = f3 * 0.66f;
                        } else {
                            f = f2;
                        }
                        float f5 = f2 - f;
                        float f6 = f2 + f;
                        canvas.drawBitmap(bitmapDecodeStream, (Rect) null, new RectF(f5, f5, f6, f6), new Paint(3));
                        bitmapDecodeStream.recycle();
                        bitmap = bitmapCreateBitmap;
                    }
                } finally {
                }
            } catch (Throwable unused) {
            }
            this.q.put(string, bitmap);
            return bitmap;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0065 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Bitmap d(int i) {
            int i2;
            Bitmap bitmap;
            if (i == 0) {
                i2 = 83;
            } else if (i == 1) {
                i2 = 84;
            } else if (i == 3) {
                i2 = 87;
            } else if (i == 14) {
                i2 = 82;
            } else if (i == 15) {
                i2 = 85;
            } else if (i == 16) {
                i2 = 80;
            } else {
                if (i != 17) {
                    if (i == 18) {
                        i2 = 86;
                    }
                    String str = "#" + i;
                    bitmap = (Bitmap) this.q.get(str);
                    if (bitmap == null) {
                        return bitmap;
                    }
                    int i3 = Minimapa.H[i];
                    int iMax = Math.max(Math.round(this.a * 8.0f), Math.round(this.s * (i3 == 1 ? 1.12f : i3 == 3 ? 0.62f : 0.9f)));
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint(1);
                    float f = iMax;
                    float f2 = f / 2.0f;
                    float f3 = f2 - (this.a * 1.0f);
                    paint.setColor(-1442840576);
                    float f4 = this.a;
                    canvas.drawCircle(f2, f2 + (0.7f * f4), (f4 * 0.4f) + f3, paint);
                    paint.setColor(Minimapa.F[i]);
                    canvas.drawCircle(f2, f2, f3, paint);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(Math.max(1.0f, (i3 == 3 ? 0.9f : 1.2f) * this.a));
                    paint.setColor(-1);
                    canvas.drawCircle(f2, f2, f3, paint);
                    if (i3 != 3 || iMax >= Math.round(this.a * 14.0f)) {
                        Paint paint2 = new Paint(1);
                        paint2.setTextAlign(Paint.Align.CENTER);
                        paint2.setTextSize(f * 0.52f);
                        String strSubstring = Minimapa.G[i];
                        if (!paint2.hasGlyph(strSubstring)) {
                            strSubstring = "HPGBCADTQCPOEHLRAFBCLAJAHMFVVMEEMENUOO".substring(i, i + 1);
                            paint2.setTypeface(this.t);
                            paint2.setColor(-1);
                        }
                        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
                        canvas.drawText(strSubstring, f2, f2 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint2);
                    }
                    this.q.put(str, bitmapCreateBitmap);
                    return bitmapCreateBitmap;
                }
                i2 = 81;
            }
            Bitmap bitmapC = c(i2, -1);
            if (bitmapC != null) {
                return bitmapC;
            }
            String str2 = "#" + i;
            bitmap = (Bitmap) this.q.get(str2);
            if (bitmap == null) {
            }
        }

        public int e(int i) {
            return Math.max(2, Math.round(this.a * 5.0f));
        }

        public final float f(float f) {
            if (!this.h) {
                this.g = f;
                this.h = true;
                return f;
            }
            float f2 = f - this.g;
            while (f2 > 180.0f) {
                f2 -= 360.0f;
            }
            while (f2 < -180.0f) {
                f2 += 360.0f;
            }
            if (Math.abs(f2) > 70.0f) {
                this.g = f;
            } else {
                this.g += f2 * 0.35f;
            }
            return this.g;
        }

        /* JADX WARN: Removed duplicated region for block: B:125:0x0418  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x049f  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0232  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0234  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x024a  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x02c7  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0359  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onDraw(Canvas canvas) {
            float f;
            int i;
            int i2;
            float fHypot;
            float f2;
            float f3;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            if (this.b <= 0) {
                return;
            }
            int i8 = 0;
            boolean z = Minimapa.p || SystemClock.uptimeMillis() - Minimapa.k < 2000;
            float f4 = Minimapa.n[0];
            float f5 = Minimapa.n[1];
            float f6 = Minimapa.n[3];
            float f7 = f(Minimapa.n[4]);
            int i9 = 5;
            boolean z2 = Minimapa.n[5] != 0.0f;
            float f8 = Minimapa.n[6] != 0.0f ? 330.0f : 230.0f;
            float f9 = this.f;
            float f10 = f9 + ((f8 - f9) * 0.08f);
            this.f = f10;
            float f11 = this.b / (f10 * 0.512f);
            double radians = Math.toRadians(f7);
            float fCos = (float) Math.cos(radians);
            float fSin = (float) Math.sin(radians);
            canvas.save();
            canvas.clipPath(this.n);
            this.j.setStyle(Paint.Style.FILL);
            this.j.setColor(-16052460);
            canvas.drawCircle(this.d, this.e, this.b, this.j);
            float f12 = Float.MAX_VALUE;
            if (!z || z2) {
                f = f7;
                i = -1;
                i2 = -2500135;
                this.l.setColor(-4153);
                this.l.setTextSize(this.b * 0.2f);
                canvas.drawText(z2 ? "INTERIOR" : "...", this.d, this.e + (this.b * 0.4f), this.l);
            } else {
                float f13 = (f4 + 3000.0f) * 0.512f;
                float f14 = (3000.0f - f5) * 0.512f;
                canvas.save();
                canvas.translate(this.d, this.e);
                canvas.rotate(f7);
                canvas.scale(f11, f11);
                canvas.translate(-f13, -f14);
                this.j.setColor(-16086889);
                float f15 = (this.f * 0.512f) + 4.0f;
                canvas.drawRect(f13 - f15, f14 - f15, f13 + f15, f14 + f15, this.j);
                int iFloor = (int) Math.floor((r27 - 40.0f) / 512.0f);
                int iFloor2 = (int) Math.floor((r29 + 40.0f) / 512.0f);
                int iFloor3 = (int) Math.floor((r28 - 40.0f) / 512.0f);
                int iFloor4 = (int) Math.floor((r30 + 40.0f) / 512.0f);
                int iMax = Math.max(0, iFloor3);
                while (iMax <= Math.min(i9, iFloor4)) {
                    int iMax2 = Math.max(i8, iFloor);
                    while (iMax2 <= Math.min(i9, iFloor2)) {
                        Bitmap bitmapY = Minimapa.Y(iMax2, iMax);
                        if (bitmapY != null) {
                            canvas.drawBitmap(bitmapY, iMax2 * 512, iMax * 512, this.i);
                        }
                        iMax2++;
                        i9 = 5;
                    }
                    iMax++;
                    i8 = 0;
                    i9 = 5;
                }
                float[] fArr = Minimapa.L;
                if (!Minimapa.I || fArr == null || fArr.length < 4) {
                    f2 = fCos;
                    f3 = f11;
                    f = f7;
                    i2 = -2500135;
                    canvas.restore();
                    float f16 = this.f * 1.25f;
                    i3 = Minimapa.C <= 0 ? 0 : Minimapa.x;
                    float f17 = this.b - (this.s * 0.45f);
                    i4 = Minimapa.C;
                    for (i5 = 0; i5 < i4; i5++) {
                        int i10 = Minimapa.z[i5];
                        if (i10 >= 0 && i10 < Minimapa.F.length && !Minimapa.D[i10]) {
                            float f18 = Minimapa.A[i5] - f4;
                            float f19 = Minimapa.B[i5] - f5;
                            if (Math.abs(f18) <= f16 && Math.abs(f19) <= f16) {
                                float f20 = f18 * 0.512f * f3;
                                float f21 = (-f19) * 0.512f * f3;
                                float f22 = (f20 * f2) - (f21 * fSin);
                                float f23 = (f20 * fSin) + (f21 * f2);
                                if ((f22 * f22) + (f23 * f23) <= f17 * f17) {
                                    canvas.drawBitmap(d(i10), (this.d + f22) - (r11.getWidth() / 2.0f), (this.e + f23) - (r11.getHeight() / 2.0f), this.m);
                                }
                            }
                        }
                    }
                    for (i6 = 0; i6 < i3; i6++) {
                        float f24 = Minimapa.v[i6] - f4;
                        float f25 = Minimapa.w[i6] - f5;
                        if (Math.abs(f24) <= f16 && Math.abs(f25) <= f16) {
                            float f26 = f24 * 0.512f * f3;
                            float f27 = (-f25) * 0.512f * f3;
                            float f28 = (f26 * f2) - (f27 * fSin);
                            float f29 = (f26 * fSin) + (f27 * f2);
                            if ((f28 * f28) + (f29 * f29) <= f17 * f17) {
                                int i11 = Minimapa.u[i6];
                                canvas.drawBitmap(b((i11 < 0 || i11 >= Minimapa.y.length) ? "OUTRO" : Minimapa.y[i11]), (this.d + f28) - (r11.getWidth() / 2.0f), (this.e + f29) - (r11.getHeight() / 2.0f), this.m);
                            }
                        }
                    }
                    float fMax = Math.max(this.a * 2.6f, this.b * 0.045f);
                    for (i7 = 0; i7 < Minimapa.s; i7++) {
                        int i12 = i7 * 2;
                        float f30 = Minimapa.q[i12] - f4;
                        float f31 = Minimapa.q[i12 + 1] - f5;
                        if (Math.abs(f30) <= f16 && Math.abs(f31) <= f16) {
                            float f32 = f30 * 0.512f * f3;
                            float f33 = (-f31) * 0.512f * f3;
                            float f34 = (f32 * f2) - (f33 * fSin);
                            float f35 = (f32 * fSin) + (f33 * f2);
                            float f36 = (f34 * f34) + (f35 * f35);
                            int i13 = this.b;
                            if (f36 <= (i13 - fMax) * (i13 - fMax)) {
                                int i14 = Minimapa.r[i7];
                                int i15 = i14 & 255;
                                int i16 = (i15 == 255 || (i14 & 128) == 0) ? 0 : i14 & 127;
                                Bitmap bitmapC = i16 > 0 ? c(i16, i14) : null;
                                if (bitmapC != null) {
                                    canvas.drawBitmap(bitmapC, (this.d + f34) - (bitmapC.getWidth() / 2.0f), (this.e + f35) - (bitmapC.getHeight() / 2.0f), this.m);
                                } else {
                                    this.j.setColor(-872415232);
                                    canvas.drawCircle(this.d + f34, this.e + f35, (this.a * 1.2f) + fMax, this.j);
                                    this.j.setColor(i15 == 0 ? -1 : (i14 >>> 8) | ViewCompat.MEASURED_STATE_MASK);
                                    canvas.drawCircle(this.d + f34, this.e + f35, fMax, this.j);
                                }
                            }
                        }
                    }
                    if (Minimapa.I) {
                        i = -1;
                    } else {
                        float f37 = (Minimapa.J - f4) * 0.512f * f3;
                        float f38 = (-(Minimapa.K - f5)) * 0.512f * f3;
                        float f39 = (f37 * f2) - (f38 * fSin);
                        float f40 = (f37 * fSin) + (f38 * f2);
                        float fSqrt = (float) Math.sqrt((f39 * f39) + (f40 * f40));
                        float fMax2 = Math.max(this.a * 3.5f, this.b * 0.07f);
                        float f41 = (this.b - fMax2) - (this.a * 2.0f);
                        if (fSqrt > f41) {
                            f39 = (f39 / fSqrt) * f41;
                            f40 = (f40 / fSqrt) * f41;
                        }
                        this.j.setColor(-872415232);
                        canvas.drawCircle(this.d + f39, this.e + f40, (this.a * 1.5f) + fMax2, this.j);
                        this.j.setColor(i2);
                        canvas.drawCircle(this.d + f39, this.e + f40, fMax2, this.j);
                        i = -1;
                        this.j.setColor(-1);
                        canvas.drawCircle(this.d + f39, this.e + f40, fMax2 * 0.38f, this.j);
                    }
                } else {
                    this.o.reset();
                    float f42 = Float.MAX_VALUE;
                    int i17 = 0;
                    int i18 = 0;
                    while (true) {
                        int i19 = i17 + 3;
                        if (i19 >= fArr.length) {
                            break;
                        }
                        int i20 = i17 + 2;
                        float f43 = fCos;
                        float f44 = f11;
                        float f45 = f7;
                        float fV = Minimapa.V(f4, f5, fArr[i17], fArr[i17 + 1], fArr[i20], fArr[i19]);
                        if (fV < f42) {
                            i18 = i17;
                            f42 = fV;
                        }
                        i17 = i20;
                        fCos = f43;
                        f11 = f44;
                        f7 = f45;
                    }
                    f2 = fCos;
                    f3 = f11;
                    f = f7;
                    this.o.moveTo(f13, f14);
                    while (true) {
                        i18 += 2;
                        if (i18 >= fArr.length) {
                            break;
                        } else {
                            this.o.lineTo((fArr[i18] + 3000.0f) * 0.512f, (3000.0f - fArr[i18 + 1]) * 0.512f);
                        }
                    }
                    this.k.setColor(-872415232);
                    this.k.setStrokeWidth((this.a * 5.2f) / f3);
                    canvas.drawPath(this.o, this.k);
                    i2 = -2500135;
                    this.k.setColor(-2500135);
                    this.k.setStrokeWidth((this.a * 3.0f) / f3);
                    canvas.drawPath(this.o, this.k);
                    canvas.restore();
                    float f162 = this.f * 1.25f;
                    if (Minimapa.C <= 0) {
                    }
                    float f172 = this.b - (this.s * 0.45f);
                    i4 = Minimapa.C;
                    while (i5 < i4) {
                    }
                    while (i6 < i3) {
                    }
                    float fMax3 = Math.max(this.a * 2.6f, this.b * 0.045f);
                    while (i7 < Minimapa.s) {
                    }
                    if (Minimapa.I) {
                    }
                }
            }
            this.j.setShader(this.r);
            canvas.drawCircle(this.d, this.e, this.b, this.j);
            this.j.setShader(null);
            if (z) {
                float f46 = this.b * 0.15f;
                canvas.save();
                canvas.translate(this.d, this.e);
                canvas.rotate(f - f6);
                canvas.scale(f46, f46);
                this.j.setColor(i);
                canvas.drawPath(this.p, this.j);
                this.k.setColor(-15658735);
                this.k.setStrokeWidth((this.a * 1.4f) / f46);
                canvas.drawPath(this.p, this.k);
                canvas.restore();
            }
            float[] fArr2 = Minimapa.L;
            if (z && !z2 && Minimapa.I) {
                if (fArr2 != null && fArr2.length >= 4) {
                    int i21 = 0;
                    int i22 = 0;
                    while (true) {
                        int i23 = i21 + 3;
                        if (i23 >= fArr2.length) {
                            break;
                        }
                        int i24 = i21 + 2;
                        float fV2 = Minimapa.V(f4, f5, fArr2[i21], fArr2[i21 + 1], fArr2[i24], fArr2[i23]);
                        if (fV2 < f12) {
                            i22 = i21;
                            f12 = fV2;
                        }
                        i21 = i24;
                    }
                    int i25 = i22 + 2;
                    fHypot = (float) Math.hypot(fArr2[i25] - f4, fArr2[i22 + 3] - f5);
                    while (true) {
                        if (i25 + 3 >= fArr2.length) {
                            break;
                        }
                        fHypot += (float) Math.hypot(fArr2[r5] - fArr2[i25], fArr2[r4] - fArr2[i25 + 1]);
                        i25 += 2;
                    }
                } else {
                    fHypot = (float) Math.hypot(Minimapa.J - f4, Minimapa.K - f5);
                }
                String strReplace = fHypot >= 1000.0f ? String.format(Locale.US, "%.1f km", Float.valueOf(fHypot / 1000.0f)).replace(CoreConstants.DOT, CoreConstants.COMMA_CHAR) : (Math.round(fHypot / 5.0f) * 5) + " m";
                if (Minimapa.E != null && Minimapa.E.length() > 0) {
                    strReplace = (Minimapa.E.length() > 18 ? Minimapa.E.substring(0, 17) + "…" : Minimapa.E).toUpperCase(Locale.ROOT) + " · " + strReplace;
                }
                String str = strReplace;
                this.l.setTextSize(this.b * 0.17f);
                float fMeasureText = this.l.measureText(str);
                int i26 = this.b;
                float f47 = i26 * 0.25f;
                float f48 = fMeasureText + (i26 * 0.22f);
                float f49 = this.e + (i26 * 0.5f);
                this.j.setColor(-871690476);
                float f50 = this.d;
                float f51 = f48 / 2.0f;
                float f52 = f47 / 2.0f;
                canvas.drawRoundRect(f50 - f51, f49 - f52, f50 + f51, f49 + f52, f52, f52, this.j);
                this.l.setColor(i);
                canvas.drawText(str, this.d, f49 + (this.b * 0.06f), this.l);
            }
            canvas.restore();
            this.k.setStrokeWidth(this.a * 4.0f);
            this.k.setColor(-15257797);
            canvas.drawCircle(this.d, this.e, this.b, this.k);
            this.k.setStrokeWidth(this.a * 1.0f);
            this.k.setColor(-14197659);
            canvas.drawCircle(this.d, this.e, this.b, this.k);
        }
    }

    static {
        T("HOSPITAL", -50361, "🏥");
        T("POLICIA", -12939777, "👮");
        T("PREFEITURA", -670440, "🏛️");
        T("BANCO", -13648049, "🏦");
        T("AUTOESCOLA", -25301, "🚦");
        T("PRISAO", -7697782, "⛓️");
        T("IGREJA", -1, "⛪");
        T("MIDIA", -38187, "📺");
        T("QUARTEL", -9728477, "🪖");
        T("LOJA", -13382401, "🛍️");
        T("ROUPA", -38187, "👕");
        T("ARMAS", -11184811, "🔫");
        T("COMIDA", -19641, "🍔");
        T("POSTO", -10934, "⛽");
        T("CONCESSIONARIA", -16723534, "🚘");
        T("LEILAO", -2842601, "🔨");
        T("CASA", -11740828, "🏠");
        T("PORAO", -8750470, "🏚️");
        T("CASSINO", -2875334, "🎰");
        T("PVP", -54485, "⚔️");
        T("BARRACAS", -13312, "⛺");
        T("HELIPORTO", -6302721, "🚁");
        T("MAFIA", -7443000, "💀");
        T("MINA", -5206697, "⛏️");
        T("GARAGEM", -6642515, "🅿️");
        T("OFICINA", -25301, "🔧");
        T("ACADEMIA", -2075843, "💪");
        T("BAR", -3573205, "🍺");
        T("HOTEL", -8758017, "🏨");
        T("OUTRO", -4473925, "📍");
        b = new Handler(Looper.getMainLooper());
        n = new float[8];
        o = new float[8];
        q = new float[128];
        r = new int[64];
        t = true;
        u = new int[80];
        v = new float[80];
        w = new float[80];
        y = new String[0];
        z = new int[1200];
        A = new float[1200];
        B = new float[1200];
        D = new boolean[64];
        E = "";
        F = new int[]{-50361, -12939777, -670440, -13648049, -14770589, -25301, -4611206, -38187, -9728477, -1002496, -20480, -32982, -8549738, -8758017, -13382401, -41032, -11183777, -24765, -3573205, -16727384, -2842601, -2075843, -2875334, -54485, -11884289, -5206697, -7443000, -13710223, -7695197, -14276, -16723457, -9733494, -14276, -29670, -4883457, -11264, -13919233, -6643546};
        G = new String[]{"🏥", "👮", "🏛️", "🏦", "💳", "🚦", "⛪", "📺", "🪖", "📦", "⛽", "🔧", "🅿️", "🏨", "🛒", "👕", "🔫", "🍔", "🍺", "🚘", "🔨", "💪", "🎰", "⚔️", "🚁", "⛏️", "💀", "🏡", "🏠", "🏠", "🏪", "🏪", "🏪", "💼", "✨", "🚕", "🚏", "📍"};
        H = new int[]{1, 1, 1, 2, 3, 2, 2, 2, 2, 1, 2, 2, 2, 2, 3, 2, 2, 2, 2, 1, 2, 2, 2, 1, 2, 2, 2, 3, 3, 1, 3, 3, 1, 2, 1, 3, 3, 2};
        R = Executors.newSingleThreadExecutor();
        S = new c();
        T = new e(16, 0.75f, true);
        U = new HashSet();
    }

    public static boolean P() {
        return j;
    }

    public static float[] Q(float f2, float f3, float f4, float f5) throws JSONException {
        int[] iArr;
        int i2;
        R();
        int length = O.length;
        int iD0 = d0(f2, f3);
        int iD02 = d0(f4, f5);
        if (iD0 < 0 || iD02 < 0) {
            return null;
        }
        float[] fArr = new float[length];
        float[] fArr2 = new float[length];
        Arrays.fill(fArr, Float.MAX_VALUE);
        int[] iArr2 = new int[length];
        int i3 = -1;
        Arrays.fill(iArr2, -1);
        boolean[] zArr = new boolean[length];
        float f6 = O[iD02];
        float f7 = P[iD02];
        PriorityQueue priorityQueue = new PriorityQueue(64);
        fArr[iD0] = 0.0f;
        fArr2[iD0] = (float) Math.hypot(O[iD0] - f6, P[iD0] - f7);
        priorityQueue.add(Long.valueOf((Float.floatToIntBits(r11) << 32) | (iD0 & 4294967295L)));
        int i4 = 0;
        int i5 = 0;
        while (!priorityQueue.isEmpty()) {
            int i6 = i5 + 1;
            if (i5 >= 40000) {
                break;
            }
            int iLongValue = (int) (((Long) priorityQueue.poll()).longValue() & 4294967295L);
            if (!zArr[iLongValue]) {
                if (iLongValue == iD02) {
                    ArrayList arrayList = new ArrayList();
                    while (iD02 != i3) {
                        arrayList.add(Integer.valueOf(iD02));
                        iD02 = iArr2[iD02];
                    }
                    int i7 = 2;
                    float[] fArr3 = new float[(arrayList.size() + 2) * 2];
                    fArr3[i4] = f2;
                    fArr3[1] = f3;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        int i8 = i7 + 1;
                        fArr3[i7] = O[((Integer) arrayList.get(size)).intValue()];
                        i7 += 2;
                        fArr3[i8] = P[((Integer) arrayList.get(size)).intValue()];
                    }
                    fArr3[i7] = f4;
                    fArr3[i7 + 1] = f5;
                    return fArr3;
                }
                zArr[iLongValue] = true;
                int[] iArr3 = Q[iLongValue];
                int length2 = iArr3.length;
                while (i4 < length2) {
                    int i9 = iArr3[i4];
                    if (zArr[i9]) {
                        i2 = iD02;
                        iArr = iArr3;
                    } else {
                        float f8 = fArr[iLongValue];
                        float[] fArr4 = O;
                        iArr = iArr3;
                        double d2 = fArr4[iLongValue] - fArr4[i9];
                        float[] fArr5 = P;
                        i2 = iD02;
                        float fHypot = f8 + ((float) Math.hypot(d2, fArr5[iLongValue] - fArr5[i9]));
                        if (fHypot < fArr[i9]) {
                            fArr[i9] = fHypot;
                            iArr2[i9] = iLongValue;
                            fArr2[i9] = fHypot + ((float) Math.hypot(O[i9] - f6, P[i9] - f7));
                            priorityQueue.add(Long.valueOf((Float.floatToIntBits(r18) << 32) | (i9 & 4294967295L)));
                        }
                    }
                    i4++;
                    iArr3 = iArr;
                    iD02 = i2;
                }
            }
            i5 = i6;
            iD02 = iD02;
            i4 = 0;
            i3 = -1;
        }
        return null;
    }

    public static void R() throws JSONException {
        if (O != null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(a0(c, "bc_hud/mm/grafo.json"));
        JSONArray jSONArray = jSONObject.getJSONArray("n");
        JSONArray jSONArray2 = jSONObject.getJSONArray("e");
        int length = jSONArray.length();
        float[] fArr = new float[length];
        float[] fArr2 = new float[length];
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            JSONArray jSONArray3 = jSONArray.getJSONArray(i2);
            fArr[i2] = (float) jSONArray3.getDouble(0);
            fArr2[i2] = (float) jSONArray3.getDouble(1);
        }
        int length2 = jSONArray2.length();
        int[] iArr2 = new int[length2];
        int[] iArr3 = new int[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            JSONArray jSONArray4 = jSONArray2.getJSONArray(i3);
            iArr2[i3] = jSONArray4.getInt(0);
            iArr3[i3] = jSONArray4.getInt(1);
            int i4 = iArr2[i3];
            iArr[i4] = iArr[i4] + 1;
            int i5 = iArr3[i3];
            iArr[i5] = iArr[i5] + 1;
        }
        int[][] iArr4 = new int[length][];
        for (int i6 = 0; i6 < length; i6++) {
            iArr4[i6] = new int[iArr[i6]];
        }
        int[] iArr5 = new int[length];
        for (int i7 = 0; i7 < length2; i7++) {
            int i8 = iArr2[i7];
            int[] iArr6 = iArr4[i8];
            int i9 = iArr5[i8];
            iArr5[i8] = i9 + 1;
            iArr6[i9] = iArr3[i7];
            int i10 = iArr3[i7];
            int[] iArr7 = iArr4[i10];
            int i11 = iArr5[i10];
            iArr5[i10] = i11 + 1;
            iArr7[i11] = iArr2[i7];
        }
        Q = iArr4;
        P = fArr2;
        O = fArr;
    }

    public static void S(Context context) {
        R.execute(new b(context));
    }

    public static void T(String str, int i2, String str2) {
        a.put(str, new Object[]{Integer.valueOf(i2), str2});
    }

    public static void U(JSONObject jSONObject) {
        int i2;
        try {
            int i3 = 0;
            if (jSONObject.has("mc")) {
                x = 0;
            }
            char c2 = 1;
            if (jSONObject.has("mp")) {
                String[] strArrSplit = jSONObject.optString("mp", "").split(";");
                int length = strArrSplit.length;
                int i4 = 0;
                while (i4 < length) {
                    String[] strArrSplit2 = strArrSplit[i4].split(":");
                    if (strArrSplit2.length >= 3 && x < 80) {
                        try {
                            int i5 = Integer.parseInt(strArrSplit2[i3].trim());
                            float f2 = Float.parseFloat(strArrSplit2[c2].trim());
                            float f3 = Float.parseFloat(strArrSplit2[2].trim());
                            int i6 = i3;
                            while (true) {
                                i2 = x;
                                if (i6 >= i2) {
                                    i6 = -1;
                                    break;
                                } else if (u[i6] == i5) {
                                    break;
                                } else {
                                    i6++;
                                }
                            }
                            if (i6 < 0) {
                                x = i2 + 1;
                            } else {
                                i2 = i6;
                            }
                            u[i2] = i5;
                            v[i2] = f2;
                            w[i2] = f3;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    i4++;
                    i3 = 0;
                    c2 = 1;
                }
            }
            if (jSONObject.has("mtc")) {
                C = 0;
            }
            if (jSONObject.has("mt")) {
                String strOptString = jSONObject.optString("mt", "");
                int i7 = 0;
                while (true) {
                    int i8 = i7 + 5;
                    if (i8 > strOptString.length() || C >= 1200) {
                        break;
                    }
                    int iIndexOf = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_".indexOf(strOptString.charAt(i7));
                    int iIndexOf2 = ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_".indexOf(strOptString.charAt(i7 + 1)) * 64) + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_".indexOf(strOptString.charAt(i7 + 2));
                    int iIndexOf3 = ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_".indexOf(strOptString.charAt(i7 + 3)) * 64) + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_".indexOf(strOptString.charAt(i7 + 4));
                    if (iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf3 >= 0) {
                        int[] iArr = z;
                        int i9 = C;
                        iArr[i9] = iIndexOf;
                        A[i9] = ((iIndexOf2 / 4095.0f) * 6000.0f) - 3000.0f;
                        B[i9] = ((iIndexOf3 / 4095.0f) * 6000.0f) - 3000.0f;
                        C = i9 + 1;
                    }
                    i7 = i8;
                }
            }
            if (jSONObject.has("mf")) {
                String strOptString2 = jSONObject.optString("mf", "");
                int i10 = 0;
                while (true) {
                    boolean[] zArr = D;
                    if (i10 >= zArr.length) {
                        break;
                    }
                    zArr[i10] = i10 < strOptString2.length() && strOptString2.charAt(i10) == '1';
                    i10++;
                }
            }
            if (jSONObject.has("gd")) {
                E = "";
            }
            if (jSONObject.has("gn")) {
                E = jSONObject.optString("gn", "");
            }
            if (jSONObject.has("gd")) {
                String strOptString3 = jSONObject.optString("gd", "");
                int iIndexOf4 = strOptString3.indexOf(44);
                if (iIndexOf4 <= 0) {
                    c0();
                    return;
                }
                try {
                    J = Float.parseFloat(strOptString3.substring(0, iIndexOf4).trim());
                    K = Float.parseFloat(strOptString3.substring(iIndexOf4 + 1).trim());
                    I = true;
                    L = null;
                    M = 0L;
                } catch (NumberFormatException unused2) {
                    c0();
                }
            }
        } catch (Throwable th) {
            Log.w("BCMini", "dados: " + th);
        }
    }

    public static float V(float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = f6 - f4;
        float f9 = f7 - f5;
        float f10 = (f8 * f8) + (f9 * f9);
        float f11 = 0.0f;
        float f12 = f10 > 0.0f ? (((f2 - f4) * f8) + ((f3 - f5) * f9)) / f10 : 0.0f;
        if (f12 >= 0.0f) {
            f11 = 1.0f;
            if (f12 <= 1.0f) {
                f11 = f12;
            }
        }
        float f13 = (f4 + (f8 * f11)) - f2;
        float f14 = (f5 + (f11 * f9)) - f3;
        return (float) Math.sqrt((f13 * f13) + (f14 * f14));
    }

    public static float W(float[] fArr, float f2, float f3) {
        float f4 = Float.MAX_VALUE;
        int i2 = 0;
        while (true) {
            int i3 = i2 + 3;
            if (i3 >= fArr.length) {
                return f4;
            }
            float f5 = fArr[i2];
            float f6 = fArr[i2 + 1];
            i2 += 2;
            float fV = V(f2, f3, f5, f6, fArr[i2], fArr[i3]);
            if (fV < f4) {
                f4 = fV;
            }
        }
    }

    public static void X(long j2) {
        if (I) {
            float f2 = J;
            float[] fArr = n;
            float f3 = f2 - fArr[0];
            float f4 = K - fArr[1];
            if ((f3 * f3) + (f4 * f4) < 324.0f && fArr[5] == 0.0f) {
                c0();
                return;
            }
            float[] fArr2 = L;
            if (fArr2 == null) {
                long j3 = M;
                if (j3 != 0 && j2 - j3 <= 2500) {
                    return;
                }
            } else if (j2 - M <= 3500 || W(fArr2, fArr[0], fArr[1]) <= 70.0f) {
                return;
            }
            if (N) {
                return;
            }
            N = true;
            M = j2;
            R.execute(new d(fArr[0], fArr[1], J, K));
        }
    }

    public static Bitmap Y(int i2, int i3) {
        int i4 = (i3 * 8) + i2;
        Map map = T;
        synchronized (map) {
            try {
                Bitmap bitmap = (Bitmap) map.get(Integer.valueOf(i4));
                if (bitmap != null) {
                    return bitmap;
                }
                HashSet hashSet = U;
                if (hashSet.contains(Integer.valueOf(i4))) {
                    return null;
                }
                hashSet.add(Integer.valueOf(i4));
                R.execute(new f(i2, i3, i4));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean Z(float[] fArr) {
        if (fArr == null || fArr.length < 8 || SystemClock.uptimeMillis() - k > 2000) {
            return false;
        }
        System.arraycopy(n, 0, fArr, 0, 8);
        return true;
    }

    public static InputStream a(Context context, String str) {
        try {
            File file = new File(context.getExternalFilesDir(null), str);
            if (file.isFile()) {
                return new FileInputStream(file);
            }
        } catch (Throwable unused) {
        }
        return context.getAssets().open(str);
    }

    public static String a0(Context context, String str) throws IOException {
        InputStream inputStreamA = a(context, str);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[16384];
            while (true) {
                int i2 = inputStreamA.read(bArr);
                if (i2 <= 0) {
                    String string = byteArrayOutputStream.toString(Key.STRING_CHARSET_NAME);
                    inputStreamA.close();
                    return string;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Throwable th) {
            inputStreamA.close();
            throw th;
        }
    }

    public static void b0(Activity activity, Runnable runnable) {
        if (f || activity == null) {
            return;
        }
        try {
            c = activity;
            g gVar = new g(activity);
            d = gVar;
            gVar.setFocusable(false);
            d.setFocusableInTouchMode(false);
            d.setClickable(true);
            d.setOnClickListener(new a(runnable));
            d.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(1, 1, 51);
            e = layoutParams;
            activity.addContentView(d, layoutParams);
            f = true;
            S(activity);
            Log.i("BCMini", "minimapa pronto (espera o jogador)");
        } catch (Throwable th) {
            Log.e("BCMini", "o minimapa não ligou", th);
        }
    }

    public static void c0() {
        I = false;
        L = null;
    }

    public static int d0(float f2, float f3) {
        int i2 = -1;
        float f4 = Float.MAX_VALUE;
        int i3 = 0;
        while (true) {
            float[] fArr = O;
            if (i3 >= fArr.length) {
                return i2;
            }
            float f5 = fArr[i3] - f2;
            float f6 = P[i3] - f3;
            float f7 = (f5 * f5) + (f6 * f6);
            if (f7 < f4) {
                i2 = i3;
                f4 = f7;
            }
            i3++;
        }
    }

    public static void e0() {
        x = 0;
        C = 0;
        c0();
    }

    public static void f0(int i2, int i3, int i4) {
        g gVar;
        if (!f || (gVar = d) == null) {
            return;
        }
        int iE = gVar.e(i4);
        int i5 = (i4 + iE) * 2;
        FrameLayout.LayoutParams layoutParams = e;
        layoutParams.width = i5;
        layoutParams.height = i5;
        layoutParams.leftMargin = (i2 - i4) - iE;
        layoutParams.topMargin = (i3 - i4) - iE;
        d.a(i4, iE);
        d.setLayoutParams(e);
    }

    public static void g0() {
        boolean zNLer;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!i) {
            if (jUptimeMillis < l) {
                return;
            }
            l = (m >= 12 ? 2000L : 500L) + jUptimeMillis;
            if (!h && !HudEditor.T(c)) {
                int i2 = m + 1;
                m = i2;
                if (i2 == 12) {
                    try {
                        nRadarOculto(false);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            }
            h = true;
            try {
                i = (nIniciar() & 1) != 0;
            } catch (Throwable unused2) {
                i = false;
            }
            if (!i) {
                return;
            }
        }
        try {
            zNLer = nLer(o);
        } catch (Throwable unused3) {
            zNLer = false;
        }
        p = zNLer;
        if (zNLer) {
            System.arraycopy(o, 0, n, 0, 8);
            k = jUptimeMillis;
        }
        if (zNLer && t) {
            try {
                s = nJogadores(q, r);
            } catch (Throwable unused4) {
                t = false;
                s = 0;
            }
        }
        if (!j) {
            if (!zNLer) {
                d.setVisibility(8);
                return;
            }
            try {
                if (nRadarOculto(true)) {
                    j = true;
                    com.blackcity.ui.g.T0();
                    Log.i("BCMini", "minimapa no ar; radar do GTA escondido");
                }
            } catch (Throwable unused5) {
            }
            Log.w("BCMini", "radar do GTA não escondeu: minimapa desligado");
            i = false;
            h = true;
            l = LongCompanionObject.MAX_VALUE;
            d.setVisibility(8);
            return;
        }
        if (d.getVisibility() != 0) {
            d.setVisibility(0);
        }
        if (zNLer) {
            X(jUptimeMillis);
        }
        d.invalidate();
    }

    public static void h0(boolean z2) {
        if (!f || z2 == g) {
            return;
        }
        g = z2;
        if (!z2) {
            b.removeCallbacks(S);
            d.setVisibility(8);
            return;
        }
        if (e.width <= 1) {
            com.blackcity.ui.g.e1();
        }
        Handler handler = b;
        Runnable runnable = S;
        handler.removeCallbacks(runnable);
        handler.post(runnable);
    }

    public static native int nIniciar();

    public static native int nJogadores(float[] fArr, int[] iArr);

    public static native boolean nLer(float[] fArr);

    public static native boolean nRadarOculto(boolean z2);
}
