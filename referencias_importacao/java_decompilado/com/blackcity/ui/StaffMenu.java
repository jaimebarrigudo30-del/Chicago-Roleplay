package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import bc.y7;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class StaffMenu extends View {
    public static StaffMenu l;
    public static Activity m;
    public static FrameLayout n;
    public static LinearLayout o;
    public static TextView p;
    public static Typeface q;
    public static Typeface r;
    public static int s;
    public static long v;
    public static boolean y;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public boolean i;
    public boolean j;
    public static final Handler k = new Handler(Looper.getMainLooper());
    public static float t = -1.0f;
    public static float u = -1.0f;
    public static String w = "";
    public static final List x = new ArrayList();

    public class a implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StaffMenu.u();
        }
    }

    public class b implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StaffMenu.u();
        }
    }

    public class c implements Runnable {

        public class a implements Runnable {
            public final /* synthetic */ List a;

            public a(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                StaffMenu.x.clear();
                StaffMenu.x.addAll(this.a);
                StaffMenu.t();
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                StaffMenu.t();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<JSONObject> arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(f.l(StaffMenu.m, "servidores.json"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (jSONArray.optJSONObject(i) != null) {
                        arrayList.add(jSONArray.getJSONObject(i));
                    }
                }
            } catch (Throwable th) {
                Log.w("BCUI", "staffmenu lista: " + th);
            }
            String lowerCase = g.W0() == null ? "" : g.W0().toLowerCase(Locale.ROOT);
            try {
                JSONArray jSONArray2 = new JSONArray(f.l(StaffMenu.m, "https://blackcity.shop/dados/servidores_staff.json?t=" + System.currentTimeMillis()));
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("staff")) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("staff");
                        boolean z = false;
                        for (int i3 = 0; jSONArrayOptJSONArray != null && i3 < jSONArrayOptJSONArray.length(); i3++) {
                            if (lowerCase.equals(jSONArrayOptJSONArray.optString(i3).toLowerCase(Locale.ROOT))) {
                                z = true;
                            }
                        }
                        if (z) {
                            arrayList.add(jSONObjectOptJSONObject);
                        }
                    }
                }
            } catch (Throwable th2) {
                Log.i("BCUI", "staffmenu: sem servidores_staff.json: " + th2.getMessage());
            }
            try {
                File file = new File(StaffMenu.y(), "bc_servidores_teste.json");
                if (file.isFile()) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    int length = (int) file.length();
                    byte[] bArr = new byte[length];
                    int i4 = 0;
                    while (i4 < length) {
                        int i5 = fileInputStream.read(bArr, i4, length - i4);
                        if (i5 <= 0) {
                            break;
                        } else {
                            i4 += i5;
                        }
                    }
                    fileInputStream.close();
                    JSONArray jSONArray3 = new JSONArray(new String(bArr, 0, i4, Key.STRING_CHARSET_NAME));
                    for (int i6 = 0; i6 < jSONArray3.length(); i6++) {
                        if (jSONArray3.optJSONObject(i6) != null) {
                            arrayList.add(jSONArray3.getJSONObject(i6));
                        }
                    }
                }
            } catch (Throwable th3) {
                Log.i("BCUI", "staffmenu: bc_servidores_teste.json: " + th3);
            }
            StaffMenu.k.post(new a(arrayList));
            for (JSONObject jSONObject : arrayList) {
                try {
                    Object objV = Lancador.V(jSONObject.optString("host"), jSONObject.optInt("porta", 7777));
                    if (objV == null) {
                        objV = JSONObject.NULL;
                    }
                    jSONObject.put("_info", objV);
                    jSONObject.put("_consultado", true);
                } catch (Throwable unused) {
                }
                StaffMenu.k.post(new b());
            }
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ JSONObject c;

        public d(boolean z, String str, JSONObject jSONObject) {
            this.a = z;
            this.b = str;
            this.c = jSONObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a) {
                return;
            }
            if (this.b.equals(StaffMenu.w) && SystemClock.uptimeMillis() < StaffMenu.v) {
                StaffMenu.E(this.c);
                return;
            }
            String unused = StaffMenu.w = this.b;
            long unused2 = StaffMenu.v = SystemClock.uptimeMillis() + 4000;
            StaffMenu.t();
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;

        public e(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Lancador.F0(StaffMenu.m, this.a, this.b, g.W0());
        }
    }

    public StaffMenu(Context context) {
        super(context);
        this.a = new Paint(1);
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = context.getResources().getDisplayMetrics().density;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setTypeface(q);
        paint2.setTextAlign(Paint.Align.CENTER);
    }

    public static String B() {
        try {
            String strNServidor = nServidor();
            if (strNServidor != null) {
                return strNServidor;
            }
        } catch (Throwable unused) {
        }
        try {
            SharedPreferences sharedPreferences = m.getSharedPreferences("bc_lancador", 0);
            return sharedPreferences.getString("host", "") + ":" + sharedPreferences.getInt("porta", 0);
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static TextView C(String str, float f, int i, Typeface typeface) {
        TextView textView = new TextView(m);
        textView.setText(str);
        textView.setTextSize(2, f);
        textView.setTextColor(i);
        textView.setTypeface(typeface);
        textView.setShadowLayer(2.0f, 0.0f, 1.0f, -1442840576);
        return textView;
    }

    public static String D() {
        String str;
        String str2;
        int i = 0;
        try {
            PackageInfo packageInfo = m.getPackageManager().getPackageInfo(m.getPackageName(), 0);
            str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
        } catch (Throwable unused) {
            str = "";
        }
        try {
            i = m.getSharedPreferences("bc_lancador", 0).getInt("versao_dados", 0);
        } catch (Throwable unused2) {
        }
        String strW = w();
        StringBuilder sb = new StringBuilder();
        sb.append("App ");
        sb.append(str);
        sb.append("  ·  dados v");
        sb.append(i);
        sb.append("  ·  mapa: ");
        if (strW.isEmpty()) {
            str2 = "Rio";
        } else {
            str2 = "cidade nova (" + strW + ")";
        }
        sb.append(str2);
        return sb.toString();
    }

    public static void E(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("host");
        int iOptInt = jSONObject.optInt("porta", 7777);
        String strOptString2 = jSONObject.optString("dados", "");
        String strS = s(B());
        if (strS == null) {
            strS = w().isEmpty() ? "" : "?";
        }
        u();
        if (!strOptString2.equals(strS)) {
            g.m0("Outro mapa: o jogo reabre sozinho e entra em " + jSONObject.optString("nome", strOptString) + ".", 1);
            k.postDelayed(new e(strOptString, iOptInt), 1200L);
            return;
        }
        String strT0 = Lancador.t0(m, strOptString, iOptInt);
        if (!strT0.isEmpty()) {
            g.m0(strT0, 2);
            return;
        }
        try {
            if (nViajar(strOptString, iOptInt)) {
                g.m0("Viajando para " + jSONObject.optString("nome", strOptString) + "...", 1);
                return;
            }
        } catch (Throwable unused) {
        }
        g.m0("Este jogo não conseguiu viajar sozinho: saia e entre pelo lançador.", 2);
    }

    public static GradientDrawable F(int i, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-233171152, -234157546});
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setStroke(Math.max(1, Math.round(z(1.2f))), i);
        return gradientDrawable;
    }

    public static void a() {
        if (m == null || n != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(m);
        n = frameLayout;
        frameLayout.setBackgroundColor(-1728053248);
        n.setClickable(true);
        n.setOnClickListener(new a());
        int i = m.getResources().getDisplayMetrics().widthPixels;
        int i2 = m.getResources().getDisplayMetrics().heightPixels;
        LinearLayout linearLayout = new LinearLayout(m);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(F(-420688256, z(16.0f)));
        int iRound = Math.round(z(14.0f));
        linearLayout.setPadding(iRound, iRound, iRound, iRound);
        linearLayout.setClickable(true);
        LinearLayout linearLayout2 = new LinearLayout(m);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(C("VIAJAR ENTRE SERVIDORES", 17.0f, -14276, q), new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewC = C("✕", 20.0f, -724502, q);
        textViewC.setPadding(iRound, 0, 0, 0);
        textViewC.setOnClickListener(new b());
        linearLayout2.addView(textViewC);
        linearLayout.addView(linearLayout2);
        TextView textViewC2 = C("Só a staff vê. Toque na cidade e toque de novo pra confirmar.", 12.0f, -4605496, r);
        textViewC2.setPadding(0, Math.round(z(2.0f)), 0, Math.round(z(8.0f)));
        linearLayout.addView(textViewC2);
        ScrollView scrollView = new ScrollView(m);
        LinearLayout linearLayout3 = new LinearLayout(m);
        o = linearLayout3;
        linearLayout3.setOrientation(1);
        scrollView.addView(o);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        TextView textViewC3 = C("", 11.0f, -4605496, r);
        p = textViewC3;
        textViewC3.setPadding(0, Math.round(z(8.0f)), 0, 0);
        linearLayout.addView(p);
        float f = i2;
        n.addView(linearLayout, new FrameLayout.LayoutParams(Math.round(Math.min(i * 0.62f, 1.25f * f)), Math.round(f * 0.86f), 17));
        try {
            m.addContentView(n, new ViewGroup.LayoutParams(-1, -1));
            o.addView(C("Carregando a lista...", 14.0f, -4605496, r));
            p.setText(D());
            n();
        } catch (Throwable th) {
            Log.w("BCUI", "staffmenu painel: " + th);
            n = null;
        }
    }

    public static void m() {
        StaffMenu staffMenu = l;
        if (staffMenu == null) {
            return;
        }
        int i = (s <= 0 || y) ? 8 : 0;
        if (staffMenu.getVisibility() != i) {
            l.setVisibility(i);
        }
        if (s <= 0) {
            u();
        }
        l.invalidate();
    }

    public static void n() {
        new Thread(new c()).start();
    }

    public static native String nServidor();

    public static native boolean nViajar(String str, int i);

    public static void o(boolean z) {
        if (z == y) {
            return;
        }
        y = z;
        m();
    }

    public static void r(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("adm")) {
            return;
        }
        s = jSONObject.optInt("adm", 0);
        m();
    }

    public static String s(String str) {
        for (JSONObject jSONObject : x) {
            if (str.equals(jSONObject.optString("host") + ":" + jSONObject.optInt("porta"))) {
                return jSONObject.optString("dados", "");
            }
        }
        return null;
    }

    public static void t() {
        String strOptString;
        String str;
        LinearLayout linearLayout = o;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        List<JSONObject> list = x;
        if (list.isEmpty()) {
            o.addView(C("Não deu pra baixar a lista de servidores. Confira a internet.", 14.0f, -19366, r));
            return;
        }
        String strB = B();
        for (JSONObject jSONObject : list) {
            String strOptString2 = jSONObject.optString("id", jSONObject.optString("host") + ":" + jSONObject.optInt("porta"));
            boolean zEquals = strB.equals(jSONObject.optString("host") + ":" + jSONObject.optInt("porta"));
            boolean z = strOptString2.equals(w) && SystemClock.uptimeMillis() < v;
            LinearLayout linearLayout2 = new LinearLayout(m);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            int iRound = Math.round(z(10.0f));
            linearLayout2.setPadding(iRound, iRound, iRound, iRound);
            linearLayout2.setBackground(F(zEquals ? -11731078 : z ? -14276 : 1725553113, z(12.0f)));
            LinearLayout linearLayout3 = new LinearLayout(m);
            linearLayout3.setOrientation(1);
            String strOptString3 = jSONObject.optString("nome", strOptString2);
            boolean z2 = jSONObject.optString("dados", "").length() > 0;
            boolean z3 = jSONObject.has("staff") || z2;
            int i = -724502;
            linearLayout3.addView(C(strOptString3, 15.0f, -724502, q));
            if (z) {
                strOptString = "TOQUE DE NOVO PRA VIAJAR";
            } else if (zEquals) {
                strOptString = "VOCÊ ESTÁ AQUI";
            } else if (z3) {
                StringBuilder sb = new StringBuilder();
                sb.append("servidor de testes");
                sb.append(z2 ? " · mapa novo" : "");
                strOptString = sb.toString();
            } else {
                strOptString = jSONObject.optString("sub", jSONObject.optString("regiao", ""));
            }
            linearLayout3.addView(C(strOptString, 12.0f, z ? -14276 : zEquals ? -11731078 : -4605496, r));
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("_info");
            if (!jSONObject.optBoolean("_consultado", false)) {
                str = "...";
                i = -4605496;
            } else if (jSONObjectOptJSONObject == null) {
                str = "fora do ar";
                i = -19366;
            } else {
                str = jSONObjectOptJSONObject.optInt("online") + "/" + jSONObjectOptJSONObject.optInt("max") + "   " + jSONObjectOptJSONObject.optLong("ping") + " ms";
            }
            linearLayout2.addView(C(str, 14.0f, i, q));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = Math.round(z(6.0f));
            linearLayout2.setOnClickListener(new d(zEquals, strOptString2, jSONObject));
            o.addView(linearLayout2, layoutParams);
        }
    }

    public static void u() {
        FrameLayout frameLayout = n;
        if (frameLayout == null) {
            return;
        }
        try {
            ViewGroup viewGroup = (ViewGroup) frameLayout.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(n);
            }
        } catch (Throwable unused) {
        }
        n = null;
        o = null;
        w = "";
    }

    public static void v(Activity activity) {
        if (activity == null || l != null) {
            return;
        }
        m = activity;
        try {
            q = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
        } catch (Throwable unused) {
            q = Typeface.DEFAULT_BOLD;
        }
        try {
            r = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-Bold.ttf");
        } catch (Throwable unused2) {
            r = q;
        }
        SharedPreferences sharedPreferences = activity.getSharedPreferences("bc_staffmenu", 0);
        t = sharedPreferences.getFloat("x", -1.0f);
        u = sharedPreferences.getFloat("y", -1.0f);
        StaffMenu staffMenu = new StaffMenu(activity);
        l = staffMenu;
        staffMenu.setVisibility(8);
        try {
            activity.addContentView(l, new ViewGroup.LayoutParams(-1, -1));
        } catch (Throwable th) {
            Log.w("BCUI", "staffmenu: " + th);
            l = null;
        }
    }

    public static String w() {
        try {
            String strB = y7.b(y());
            return strB == null ? "" : strB;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void x() {
        s = 0;
        m();
    }

    public static File y() {
        File externalFilesDir = m.getExternalFilesDir(null);
        return externalFilesDir != null ? externalFilesDir : m.getFilesDir();
    }

    public static float z(float f) {
        return TypedValue.applyDimension(1, f, m.getResources().getDisplayMetrics());
    }

    public final float A() {
        return getHeight() * 0.04f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (s <= 0 || getWidth() <= 0) {
            return;
        }
        float fP = p();
        float fQ = q();
        float fA = A() * ((!this.j || this.i) ? 1.0f : 0.94f);
        this.a.setShader(new RadialGradient(fP, fQ - (0.3f * fA), fA * 1.2f, new int[]{-869781441, -1290924008}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawCircle(fP, fQ, fA, this.a);
        this.a.setShader(null);
        this.b.setStrokeWidth(Math.max(1.2f, this.d * 1.4f));
        this.b.setColor(-14276);
        canvas.drawCircle(fP, fQ, fA, this.b);
        float f = fA * 0.52f;
        this.b.setStrokeWidth(Math.max(1.2f, 0.08f * fA));
        this.b.setColor(-2500135);
        canvas.drawCircle(fP, fQ, f, this.b);
        canvas.drawLine(fP - f, fQ, fP + f, fQ, this.b);
        float f2 = 0.45f * f;
        canvas.drawOval(fP - f2, fQ - f, fP + f2, fQ + f, this.b);
        float f3 = 0.87f * f;
        float f4 = fP - f3;
        float f5 = f * 0.5f;
        float f6 = fQ - f5;
        float f7 = fP + f3;
        canvas.drawLine(f4, f6, f7, f6, this.b);
        float f8 = fQ + f5;
        canvas.drawLine(f4, f8, f7, f8, this.b);
        this.c.setTextSize(fA * 0.42f);
        this.c.setColor(-2500135);
        this.c.setShadowLayer(2.0f, 0.0f, 1.0f, -872415232);
        canvas.drawText("VIAJAR", fP, fQ + fA + (fA * 0.5f), this.c);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (s <= 0) {
            return false;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        float fA = A();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (Math.hypot(x2 - p(), y2 - q()) > fA * 1.3f) {
                return false;
            }
            this.j = true;
            this.i = false;
            this.e = x2;
            this.f = y2;
            this.g = p();
            this.h = q();
            invalidate();
            return true;
        }
        if (actionMasked == 1) {
            if (!this.j) {
                return false;
            }
            this.j = false;
            if (this.i) {
                try {
                    m.getSharedPreferences("bc_staffmenu", 0).edit().putFloat("x", t).putFloat("y", u).apply();
                } catch (Throwable unused) {
                }
            } else {
                a();
            }
            this.i = false;
            invalidate();
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return this.j;
            }
            this.j = false;
            this.i = false;
            invalidate();
            return true;
        }
        if (!this.j) {
            return false;
        }
        if (!this.i && Math.hypot(x2 - this.e, y2 - this.f) > this.d * 10.0f) {
            this.i = true;
        }
        if (this.i) {
            t = Math.max(fA, Math.min(getWidth() - fA, (this.g + x2) - this.e)) / getWidth();
            u = Math.max(fA, Math.min(getHeight() - (2.0f * fA), (this.h + y2) - this.f)) / getHeight();
            invalidate();
        }
        return true;
    }

    public final float p() {
        float width = getWidth();
        float height = getHeight();
        float f = t;
        return f >= 0.0f ? f * width : height * 0.19f;
    }

    public final float q() {
        float height = getHeight();
        float f = u;
        return f >= 0.0f ? f * height : 0.485f * height;
    }
}
