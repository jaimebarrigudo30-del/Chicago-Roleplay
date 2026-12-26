package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.bumptech.glide.load.Key;
import com.sampmobilerp.game.SAMP;
import com.sampmobilerp.game.ui.UI;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class k {
    public static Activity b;
    public static FrameLayout c;
    public static h d;
    public static TextView e;
    public static boolean f;
    public static boolean g;
    public static float h;
    public static float i;
    public static int j;
    public static g[] k;
    public static f l;
    public static Typeface q;
    public static JSONArray v;
    public static Bitmap x;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static String m = "";
    public static String n = "";
    public static String o = "";
    public static float p = 1.0f;
    public static final Runnable r = new a();
    public static final String[] s = {"FUZIL", "SNIPER", "ARREMESSO", "ESPECIAL", "CORPO A CORPO", "PISTOLA", "ESPINGARDA", "SMG"};
    public static final int[][] t = {new int[]{5}, new int[]{6}, new int[]{8}, new int[]{7, 9, 10, 11, 12}, new int[]{1, 0}, new int[]{2}, new int[]{3}, new int[]{4}};
    public static final int[] u = {31, 34, 16, 43, 4, 22, 25, 29};
    public static int[] w = {1, 348, 102, 349, 256, 99, 107, 106};

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (k.g) {
                boolean unused = k.g = false;
                k.a();
            }
        }
    }

    public class b implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.a();
        }
    }

    public class c implements f {
        @Override // com.blackcity.ui.k.f
        public void a(g gVar) {
            Armas.u(gVar.f);
        }
    }

    public class d implements f {
        @Override // com.blackcity.ui.k.f
        public void a(g gVar) {
            k.s("/emote " + gVar.f);
        }
    }

    public static final class e {
        public static FrameLayout a = null;
        public static int b = 0;
        public static String c = "dancas";
        public static int[] d;
        public static LinearLayout e;
        public static LinearLayout f;
        public static LinearLayout g;
        public static final String[][] h = {new String[]{"dancas", "DANÇAS"}, new String[]{"gestos", "GESTOS"}, new String[]{"poses", "POSES"}, new String[]{"sentar", "SENTAR"}, new String[]{"acoes", "AÇÕES"}, new String[]{"classicas", "CLÁSSICAS"}, new String[]{"vip", "VIP"}};

        public class a implements View.OnClickListener {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                k.z(e.d);
                e.i();
            }
        }

        public class b implements View.OnClickListener {
            public final /* synthetic */ int a;

            public b(int i) {
                this.a = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int unused = e.b = this.a;
                e.n();
            }
        }

        public class c implements View.OnClickListener {
            public final /* synthetic */ String a;

            public c(String str) {
                this.a = str;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String unused = e.c = this.a;
                e.l();
                e.m();
            }
        }

        public class d implements View.OnClickListener {
            public final /* synthetic */ int a;

            public d(int i) {
                this.a = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                e.d[e.b] = this.a;
                int unused = e.b = (e.b + 1) % 8;
                e.n();
                e.m();
            }
        }

        public static void a() {
            try {
                d = k.t();
                if (a == null) {
                    j();
                }
                a.setVisibility(0);
                n();
                l();
                m();
            } catch (Throwable th) {
                Log.e("BCUI", "roda: editor", th);
            }
        }

        public static void i() {
            FrameLayout frameLayout = a;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }

        public static void j() {
            FrameLayout frameLayout = new FrameLayout(k.b);
            a = frameLayout;
            frameLayout.setBackgroundColor(-1728053248);
            a.setClickable(true);
            LinearLayout linearLayout = new LinearLayout(k.b);
            linearLayout.setOrientation(1);
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{-233103832, -234090987, -150336494});
            gradientDrawable.setCornerRadius(k.p * 16.0f);
            gradientDrawable.setStroke(Math.max(1, Math.round(k.p * 1.5f)), -2500135);
            linearLayout.setBackground(gradientDrawable);
            int iRound = Math.round(k.p * 14.0f);
            linearLayout.setPadding(iRound, iRound, iRound, iRound);
            LinearLayout linearLayout2 = new LinearLayout(k.b);
            linearLayout2.setGravity(16);
            linearLayout2.addView(o("EMOTES FAVORITOS DA RODA", 15.0f, -2500135), new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textViewO = o("PRONTO", 12.0f, -15068152);
            textViewO.setGravity(17);
            GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{-597596, -2508702});
            gradientDrawable2.setCornerRadius(k.p * 14.0f);
            textViewO.setBackground(gradientDrawable2);
            textViewO.setPadding(Math.round(k.p * 16.0f), 0, Math.round(k.p * 16.0f), 0);
            textViewO.setOnClickListener(new a());
            linearLayout2.addView(textViewO, new LinearLayout.LayoutParams(-2, Math.round(k.p * 30.0f)));
            linearLayout.addView(linearLayout2);
            View viewO = o("Toque numa das 8 vagas e depois no emote que vai nela.", 11.0f, -3291466);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = Math.round(k.p * 6.0f);
            linearLayout.addView(viewO, layoutParams);
            LinearLayout linearLayout3 = new LinearLayout(k.b);
            e = linearLayout3;
            linearLayout3.setOrientation(0);
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(k.b);
            horizontalScrollView.setHorizontalScrollBarEnabled(false);
            horizontalScrollView.addView(e);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = Math.round(k.p * 10.0f);
            linearLayout.addView(horizontalScrollView, layoutParams2);
            g = new LinearLayout(k.b);
            HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(k.b);
            horizontalScrollView2.setHorizontalScrollBarEnabled(false);
            horizontalScrollView2.addView(g);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.topMargin = Math.round(k.p * 10.0f);
            linearLayout.addView(horizontalScrollView2, layoutParams3);
            ScrollView scrollView = new ScrollView(k.b);
            LinearLayout linearLayout4 = new LinearLayout(k.b);
            f = linearLayout4;
            linearLayout4.setOrientation(1);
            scrollView.addView(f);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
            layoutParams4.topMargin = Math.round(k.p * 8.0f);
            linearLayout.addView(scrollView, layoutParams4);
            View decorView = k.b.getWindow().getDecorView();
            a.addView(linearLayout, new FrameLayout.LayoutParams(Math.round(decorView.getWidth() * 0.62f), Math.round(decorView.getHeight() * 0.86f), 17));
            k.b.addContentView(a, new ViewGroup.LayoutParams(-1, -1));
        }

        public static GradientDrawable k(boolean z) {
            int i;
            int i2;
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            if (z) {
                i = -265016810;
                i2 = -266726133;
            } else {
                i = -652994784;
                i2 = -653652974;
            }
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{i, i2});
            gradientDrawable.setCornerRadius(k.p * 12.0f);
            gradientDrawable.setStroke(Math.max(1, Math.round((z ? 1.5f : 1.0f) * k.p)), z ? -2500135 : 1557780953);
            return gradientDrawable;
        }

        public static void l() {
            g.removeAllViews();
            int i = 0;
            while (true) {
                String[][] strArr = h;
                if (i >= strArr.length) {
                    return;
                }
                String str = strArr[i][0];
                boolean zEquals = str.equals(c);
                TextView textViewO = o(strArr[i][1], 11.0f, zEquals ? -2500135 : -2078);
                textViewO.setGravity(17);
                textViewO.setBackground(k(zEquals));
                textViewO.setPadding(Math.round(k.p * 12.0f), 0, Math.round(k.p * 12.0f), 0);
                textViewO.setOnClickListener(new c(str));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, Math.round(k.p * 26.0f));
                if (i > 0) {
                    layoutParams.leftMargin = Math.round(k.p * 6.0f);
                }
                g.addView(textViewO, layoutParams);
                i++;
            }
        }

        public static void m() {
            f.removeAllViews();
            JSONArray jSONArrayQ = k.q();
            LinearLayout linearLayout = null;
            int i = 0;
            for (int i2 = 0; i2 < jSONArrayQ.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayQ.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && c.equals(jSONObjectOptJSONObject.optString("cat"))) {
                    int i3 = i % 4;
                    if (i3 == 0) {
                        linearLayout = new LinearLayout(k.b);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.round(k.p * 30.0f));
                        if (i > 0) {
                            layoutParams.topMargin = Math.round(k.p * 6.0f);
                        }
                        f.addView(linearLayout, layoutParams);
                    }
                    int iOptInt = jSONObjectOptJSONObject.optInt(IntegerTokenConverter.CONVERTER_KEY);
                    boolean z = false;
                    for (int i4 : d) {
                        if (i4 == iOptInt) {
                            z = true;
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(jSONObjectOptJSONObject.optString("nome"));
                    sb.append(jSONObjectOptJSONObject.optBoolean("vip") ? "  ★" : "");
                    TextView textViewO = o(sb.toString(), 11.0f, z ? -2500135 : -2078);
                    textViewO.setGravity(17);
                    textViewO.setSingleLine(true);
                    textViewO.setBackground(k(z));
                    textViewO.setOnClickListener(new d(iOptInt));
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -1, 1.0f);
                    if (i3 > 0) {
                        layoutParams2.leftMargin = Math.round(k.p * 6.0f);
                    }
                    linearLayout.addView(textViewO, layoutParams2);
                    i++;
                }
            }
            if (linearLayout != null) {
                while (i % 4 != 0) {
                    linearLayout.addView(new View(k.b), new LinearLayout.LayoutParams(0, -1, 1.0f));
                    i++;
                }
            }
        }

        public static void n() {
            e.removeAllViews();
            int i = 0;
            while (i < 8) {
                StringBuilder sb = new StringBuilder();
                int i2 = i + 1;
                sb.append(i2);
                sb.append("  ");
                sb.append(k.y(d[i]));
                TextView textViewO = o(sb.toString(), 11.0f, i == b ? -2500135 : -2078);
                textViewO.setGravity(17);
                textViewO.setBackground(k(i == b));
                textViewO.setPadding(Math.round(k.p * 10.0f), 0, Math.round(k.p * 10.0f), 0);
                textViewO.setOnClickListener(new b(i));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, Math.round(k.p * 30.0f));
                if (i > 0) {
                    layoutParams.leftMargin = Math.round(k.p * 6.0f);
                }
                e.addView(textViewO, layoutParams);
                i = i2;
            }
        }

        public static TextView o(String str, float f2, int i) {
            TextView textView = new TextView(k.b);
            textView.setText(str);
            textView.setTypeface(k.q);
            textView.setTextSize(2, f2);
            textView.setTextColor(i);
            textView.setIncludeFontPadding(false);
            return textView;
        }
    }

    public interface f {
        void a(g gVar);
    }

    public static final class g {
        public String a;
        public String b;
        public Bitmap c;
        public boolean d;
        public boolean e;
        public int f;
    }

    public static final class h extends View {
        public int a;
        public final Paint b;
        public final Paint c;
        public final Paint d;
        public final Paint e;
        public final Paint f;
        public final Paint g;
        public final Path h;
        public final RectF i;
        public final RectF j;
        public final RectF k;

        public h(Context context) {
            super(context);
            this.a = -1;
            this.b = new Paint(1);
            this.c = new Paint(1);
            Paint paint = new Paint(1);
            this.d = paint;
            Paint paint2 = new Paint(1);
            this.e = paint2;
            Paint paint3 = new Paint(1);
            this.f = paint3;
            this.g = new Paint(3);
            this.h = new Path();
            this.i = new RectF();
            this.j = new RectF();
            this.k = new RectF();
            setClickable(true);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint2.setStyle(style);
            paint3.setTypeface(k.q);
            paint3.setTextAlign(Paint.Align.CENTER);
            paint3.setShadowLayer(3.0f, 0.0f, 1.0f, -872415232);
        }

        public static String b(String str, int i) {
            if (str == null) {
                return "";
            }
            if (str.length() <= i) {
                return str;
            }
            return str.substring(0, i - 1) + "…";
        }

        public void a(float f, float f2) {
            int iFloor;
            double d = f;
            if (((float) Math.hypot(d, f2)) > k.p * 28.0f) {
                double degrees = Math.toDegrees(Math.atan2(d, -f2));
                if (degrees < 0.0d) {
                    degrees += 360.0d;
                }
                iFloor = ((int) Math.floor((degrees + 22.5d) / 45.0d)) % 8;
            } else {
                iFloor = -1;
            }
            if (iFloor != this.a) {
                this.a = iFloor;
                if (iFloor >= 0) {
                    try {
                        performHapticFeedback(4);
                    } catch (Throwable unused) {
                    }
                }
                invalidate();
            }
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            g gVar;
            int i;
            float f;
            float f2;
            int i2;
            if (k.k == null) {
                return;
            }
            float width = getWidth();
            float height = getHeight();
            float f3 = width / 2.0f;
            float f4 = height * 0.48f;
            float fMin = Math.min(width, height) * 0.38f;
            float f5 = fMin * 0.36f;
            canvas.drawColor(-1945827830);
            float f6 = 1.35f * fMin;
            this.b.setShader(new RadialGradient(f3, f4, f6, new int[]{869915097, 14277081}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawCircle(f3, f4, f6, this.b);
            float f7 = f4 - fMin;
            this.i.set(f3 - fMin, f7, f3 + fMin, f4 + fMin);
            this.j.set(f3 - f5, f4 - f5, f3 + f5, f4 + f5);
            boolean z = false;
            int i3 = 0;
            while (i3 < 8) {
                boolean z2 = i3 == this.a ? true : z;
                g gVar2 = k.k[i3];
                float f8 = ((i3 * 45.0f) - 112.5f) + 1.2f;
                float f9 = z2 ? fMin + (k.p * 10.0f) : fMin;
                this.k.set(f3 - f9, f4 - f9, f3 + f9, f4 + f9);
                this.h.reset();
                this.h.arcTo(this.k, f8, 42.6f, true);
                this.h.arcTo(this.j, 42.6f + f8, -42.6f, z);
                this.h.close();
                this.c.setColor(z2 ? -265016810 : gVar2.d ? -1727394798 : -653389800);
                canvas.drawPath(this.h, this.c);
                this.d.setStrokeWidth(k.p * (z2 ? 2.2f : 1.2f));
                this.d.setColor(z2 ? -2500135 : gVar2.d ? 1088018905 : -2131964288);
                canvas.drawPath(this.h, this.d);
                if (z2) {
                    this.e.setStrokeWidth(k.p * 5.0f);
                    this.e.setColor(-856895872);
                    this.e.setShadowLayer(k.p * 10.0f, 0.0f, 0.0f, -2500135);
                    float f10 = f9 + (k.p * 9.0f);
                    this.k.set(f3 - f10, f4 - f10, f3 + f10, f4 + f10);
                    gVar = gVar2;
                    i = -2500135;
                    i2 = -2078;
                    f = f4;
                    f2 = f3;
                    canvas.drawArc(this.k, f8 + 3.0f, 36.6f, false, this.e);
                    this.e.clearShadowLayer();
                } else {
                    gVar = gVar2;
                    i = -2500135;
                    f = f4;
                    f2 = f3;
                    i2 = -2078;
                }
                double radians = Math.toRadians((i3 * 45) - 90);
                double d = ((f5 + fMin) / 2.0f) + (z2 ? k.p * 6.0f : 0.0f);
                float fCos = f2 + ((float) (Math.cos(radians) * d));
                float fSin = f + ((float) (d * Math.sin(radians)));
                int i4 = z2 ? i : gVar.d ? -9541022 : i2;
                float f11 = (fMin - f5) * (z2 ? 0.42f : 0.36f);
                if (gVar.c != null) {
                    this.g.setColorFilter(new PorterDuffColorFilter(i4, PorterDuff.Mode.SRC_IN));
                    float fMax = f11 / Math.max(gVar.c.getWidth(), gVar.c.getHeight());
                    float width2 = (gVar.c.getWidth() * fMax) / 2.0f;
                    float height2 = (gVar.c.getHeight() * fMax) / 2.0f;
                    float f12 = 0.28f * f11;
                    this.k.set(fCos - width2, (fSin - height2) - f12, width2 + fCos, (height2 + fSin) - f12);
                    canvas.drawBitmap(gVar.c, (Rect) null, this.k, this.g);
                }
                this.f.setTextSize(k.p * (z2 ? 12.5f : 11.0f));
                this.f.setColor(z2 ? i : gVar.d ? -7567491 : -2078);
                float f13 = fSin + (f11 * 0.48f);
                canvas.drawText(b(gVar.a, 16), fCos, f13, this.f);
                if (gVar.b != null) {
                    this.f.setTextSize(k.p * 9.5f);
                    this.f.setColor(gVar.d ? -9541022 : gVar.e ? -19641 : -3291466);
                    canvas.drawText(b(gVar.b, 18), fCos, f13 + (k.p * 12.5f), this.f);
                }
                i3++;
                f4 = f;
                f3 = f2;
                z = false;
            }
            float f14 = f4;
            float f15 = f3;
            this.c.setColor(-234354418);
            canvas.drawCircle(f15, f14, f5 - (k.p * 6.0f), this.c);
            this.d.setStrokeWidth(k.p * 2.0f);
            this.d.setColor(-2500135);
            canvas.drawCircle(f15, f14, f5 - (k.p * 6.0f), this.d);
            this.d.setStrokeWidth(k.p * 1.0f);
            this.d.setColor(1206701696);
            canvas.drawCircle(f15, f14, f5 - (k.p * 13.0f), this.d);
            g gVar3 = this.a >= 0 ? k.k[this.a] : null;
            String str = (gVar3 == null || gVar3.d) ? k.m : gVar3.a;
            String str2 = (gVar3 == null || gVar3.d) ? k.n : k.j == 1 ? "SOLTE PRA PEGAR" : "SOLTE PRA FAZER";
            String str3 = (gVar3 == null || gVar3.d) ? k.o : k.j == 1 ? gVar3.b : "";
            this.f.setColor(-2078);
            this.f.setTextSize(k.p * 15.0f);
            canvas.drawText(b(str, 14), f15, f14 - (k.p * 4.0f), this.f);
            this.f.setColor(-2500135);
            this.f.setTextSize(k.p * 9.5f);
            canvas.drawText(str2, f15, (k.p * 12.0f) + f14, this.f);
            if (str3 != null && !str3.isEmpty()) {
                this.f.setColor(-2078);
                this.f.setTextSize(k.p * 11.0f);
                canvas.drawText(str3, f15, f14 + (k.p * 27.0f), this.f);
            }
            this.f.setColor(-2500135);
            this.f.setTextSize(k.p * 15.0f);
            canvas.drawText(k.j == 1 ? "RODA DE ARMAS" : "RODA DE EMOTES", f15, f7 - (k.p * 22.0f), this.f);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int iFloor;
            if (motionEvent.getActionMasked() == 1 && k.f) {
                float fMin = Math.min(getWidth(), getHeight()) * 0.38f;
                float f = 0.36f * fMin;
                float x = motionEvent.getX() - (getWidth() / 2.0f);
                double d = x;
                float fHypot = (float) Math.hypot(d, motionEvent.getY() - (getHeight() * 0.48f));
                if (fHypot <= f || fHypot >= fMin + (k.p * 12.0f)) {
                    iFloor = -1;
                } else {
                    double degrees = Math.toDegrees(Math.atan2(d, -r10));
                    if (degrees < 0.0d) {
                        degrees += 360.0d;
                    }
                    iFloor = ((int) Math.floor((degrees + 22.5d) / 45.0d)) % 8;
                }
                k.u();
                if (iFloor >= 0 && k.k != null && !k.k[iFloor].d && k.l != null) {
                    try {
                        k.l.a(k.k[iFloor]);
                    } catch (Throwable th) {
                        Log.w("BCUI", "roda: " + th);
                    }
                }
            }
            return true;
        }
    }

    public static void A(Activity activity, MotionEvent motionEvent, int i2) {
        if (activity != null) {
            b = activity;
            h = motionEvent.getRawX();
            i = motionEvent.getRawY();
            j = i2;
            g = true;
            Handler handler = a;
            Runnable runnable = r;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 280L);
        }
    }

    public static void B(Activity activity, MotionEvent motionEvent) {
        A(activity, motionEvent, 1);
    }

    public static void C(Activity activity, MotionEvent motionEvent) {
        A(activity, motionEvent, 2);
    }

    public static boolean D(MotionEvent motionEvent) {
        g[] gVarArr;
        f fVar;
        a.removeCallbacks(r);
        if (g) {
            g = false;
            return false;
        }
        if (!f) {
            return false;
        }
        h hVar = d;
        int i2 = hVar != null ? hVar.a : -1;
        if (i2 < 0 && j == 2) {
            TextView textView = e;
            if (textView != null) {
                textView.setVisibility(0);
            }
            return true;
        }
        u();
        if (i2 >= 0 && (gVarArr = k) != null && i2 < gVarArr.length) {
            g gVar = gVarArr[i2];
            if (!gVar.d && (fVar = l) != null) {
                try {
                    fVar.a(gVar);
                } catch (Throwable th) {
                    Log.w("BCUI", "roda: " + th);
                }
            }
        }
        return true;
    }

    public static void a() {
        try {
            p = b.getResources().getDisplayMetrics().density;
            if (q == null) {
                try {
                    q = Typeface.createFromAsset(b.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
                } catch (Throwable unused) {
                    q = Typeface.DEFAULT_BOLD;
                }
            }
            if (j == 1) {
                v();
            } else {
                w();
            }
            if (k == null) {
                return;
            }
            if (c == null) {
                FrameLayout frameLayout = new FrameLayout(b);
                c = frameLayout;
                frameLayout.setClickable(false);
                c.setFocusable(false);
                h hVar = new h(b);
                d = hVar;
                c.addView(hVar, new FrameLayout.LayoutParams(-1, -1));
                TextView textView = new TextView(b);
                e = textView;
                textView.setText("✎  EDITAR FAVORITAS");
                e.setTypeface(q);
                e.setTextSize(2, 12.0f);
                e.setLetterSpacing(0.08f);
                e.setTextColor(-2500135);
                e.setGravity(17);
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-267118816, -267777006});
                gradientDrawable.setCornerRadius(p * 16.0f);
                gradientDrawable.setStroke(Math.max(1, Math.round(p * 1.2f)), -2500135);
                e.setBackground(gradientDrawable);
                e.setPadding(Math.round(p * 16.0f), 0, Math.round(p * 16.0f), 0);
                e.setOnClickListener(new b());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, Math.round(p * 32.0f), 81);
                layoutParams.bottomMargin = Math.round(p * 14.0f);
                c.addView(e, layoutParams);
                b.addContentView(c, new ViewGroup.LayoutParams(-1, -1));
            }
            e.setVisibility(8);
            h hVar2 = d;
            hVar2.a = -1;
            hVar2.setVisibility(0);
            c.setVisibility(0);
            c.bringToFront();
            d.setAlpha(0.0f);
            d.setScaleX(0.9f);
            d.setScaleY(0.9f);
            d.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(140L).start();
            f = true;
            try {
                d.performHapticFeedback(0);
            } catch (Throwable unused2) {
            }
        } catch (Throwable th) {
            Log.e("BCUI", "roda: abrir", th);
            f = false;
        }
    }

    public static void p() {
        a.removeCallbacks(r);
        g = false;
        if (f) {
            u();
        }
    }

    public static JSONArray q() {
        int i2;
        JSONArray jSONArray = v;
        if (jSONArray != null) {
            return jSONArray;
        }
        try {
            InputStream inputStreamOpen = b.getAssets().open("bc_hud/emotes_roda.json");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (true) {
                    int i3 = inputStreamOpen.read(bArr);
                    if (i3 <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                }
                JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString(Key.STRING_CHARSET_NAME));
                v = jSONObject.getJSONArray("emotes");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("padrao");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 8) {
                    for (i2 = 0; i2 < 8; i2++) {
                        int[] iArr = w;
                        iArr[i2] = jSONArrayOptJSONArray.optInt(i2, iArr[i2]);
                    }
                }
                inputStreamOpen.close();
            } finally {
            }
        } catch (Throwable th) {
            Log.e("BCUI", "roda: emotes_roda.json", th);
            v = new JSONArray();
        }
        return v;
    }

    public static String r() {
        String strW0;
        try {
            strW0 = com.blackcity.ui.g.W0();
        } catch (Throwable unused) {
            strW0 = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("fav_");
        sb.append((strW0 == null || strW0.isEmpty()) ? "_" : strW0.toLowerCase());
        return sb.toString();
    }

    public static void s(String str) {
        try {
            UI ui = ((SAMP) b).ui;
            if (ui != null) {
                ui._chatSend(str);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "roda enviar: " + th);
        }
    }

    public static int[] t() {
        q();
        int[] iArr = (int[]) w.clone();
        try {
            String string = b.getSharedPreferences("bc_roda_emotes", 0).getString(r(), null);
            if (string != null) {
                String[] strArrSplit = string.split(",");
                for (int i2 = 0; i2 < 8; i2++) {
                    if (i2 >= strArrSplit.length) {
                        break;
                    }
                    iArr[i2] = Integer.parseInt(strArrSplit[i2].trim());
                }
            }
        } catch (Throwable unused) {
        }
        return iArr;
    }

    public static void u() {
        f = false;
        FrameLayout frameLayout = c;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public static void v() {
        g[] gVarArr = new g[8];
        int iO = Armas.O();
        for (int i2 = 0; i2 < 8; i2++) {
            g gVar = new g();
            gVar.a = s[i2];
            gVar.f = -1;
            int[] iArr = t[i2];
            int length = iArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                int i4 = iArr[i3];
                if (Armas.S(i4)) {
                    gVar.f = i4;
                    break;
                }
                i3++;
            }
            int i5 = gVar.f;
            boolean z = true;
            boolean z2 = i5 < 0;
            gVar.d = z2;
            int iV = z2 ? u[i2] : Armas.V(i5);
            boolean z3 = gVar.d;
            if (!z3 && gVar.f == 0) {
                iV = 0;
            }
            Activity activity = b;
            if (z3) {
                iV = u[i2];
            }
            gVar.c = Armas.w(activity, iV);
            gVar.b = gVar.d ? "vazio" : Armas.U(gVar.f);
            if (gVar.d || !Armas.I(gVar.f)) {
                z = false;
            }
            gVar.e = z;
            gVarArr[i2] = gVar;
        }
        k = gVarArr;
        m = Armas.F(iO);
        n = "NA MÃO";
        o = Armas.U(iO);
        l = new c();
        TextView textView = e;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public static void w() {
        int[] iArrT = t();
        if (x == null) {
            try {
                InputStream inputStreamOpen = b.getAssets().open("bc_hud/cel_danca.png");
                try {
                    x = BitmapFactory.decodeStream(inputStreamOpen);
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                } finally {
                }
            } catch (Throwable unused) {
            }
        }
        g[] gVarArr = new g[8];
        int i2 = 0;
        while (i2 < 8) {
            g gVar = new g();
            int i3 = iArrT[i2];
            gVar.f = i3;
            gVar.a = y(i3).toUpperCase();
            StringBuilder sb = new StringBuilder();
            sb.append("favorita ");
            int i4 = i2 + 1;
            sb.append(i4);
            gVar.b = sb.toString();
            gVar.c = x;
            gVarArr[i2] = gVar;
            i2 = i4;
        }
        k = gVarArr;
        m = "EMOTES";
        n = "solte pra fazer";
        o = "";
        l = new d();
    }

    public static boolean x(MotionEvent motionEvent) {
        h hVar;
        if (g) {
            float rawX = motionEvent.getRawX() - h;
            float rawY = motionEvent.getRawY() - i;
            float f2 = (rawX * rawX) + (rawY * rawY);
            float f3 = p;
            if (f2 > 1600.0f * f3 * f3) {
                g = false;
                a.removeCallbacks(r);
                a();
            }
        }
        if (!f || (hVar = d) == null) {
            return false;
        }
        hVar.a(motionEvent.getRawX() - h, motionEvent.getRawY() - i);
        return true;
    }

    public static String y(int i2) {
        JSONObject jSONObjectOptJSONObject = q().optJSONObject(i2 - 1);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optString("nome", "Emote " + i2);
        }
        return "Emote " + i2;
    }

    public static void z(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 8; i2++) {
            if (i2 > 0) {
                sb.append(CoreConstants.COMMA_CHAR);
            }
            sb.append(iArr[i2]);
        }
        try {
            b.getSharedPreferences("bc_roda_emotes", 0).edit().putString(r(), sb.toString()).apply();
        } catch (Throwable unused) {
        }
    }
}
