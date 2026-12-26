package com.blackcity.ui;

import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.blackcity.ui.ChatCeleste;
import com.bumptech.glide.load.Key;
import com.google.android.material.badge.BadgeDrawable;
import com.sampmobilerp.game.SAMP;
import com.sampmobilerp.game.ui.UI;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import org.jsoup.nodes.DocumentType;

/* loaded from: classes.dex */
public abstract class ChatAbasNativo {
    public static boolean h;
    public static TextView[] n;
    public static Activity p;
    public static Typeface q;
    public static boolean r;
    public static TextView s;
    public static LinearLayout t;
    public static LinearLayout u;
    public static final String[] a = {"GLOBAL", "GLOBAL", "GENEL", "GLOBAL", "GLOBAL"};
    public static final String[] b = {"PERTO", "CERCA", "YAKIN", "LOCAL", "DEKAT"};
    public static final String[] c = {"VIP", "VIP", "VIP", "VIP", "VIP"};
    public static final String[] d = {"FAMILIA", "FAMILIA", "AILE", "FAMILY", "KELUARGA"};
    public static final String[] e = {"CORP", "CORP", "KURUM", "CORP", "KORP"};
    public static final String[] f = {"ADM", "ADM", "ADM", "ADM", "ADM"};
    public static final String[] g = {"SISTEMA", "SISTEMA", "SISTEM", DocumentType.SYSTEM_KEY, "SISTEM"};
    public static char[] i = {'G', 'P', 'V', 'S'};
    public static String[] j = {"global", "perto", "vip", null};
    public static int k = 1;
    public static String l = "";
    public static int m = 0;
    public static float o = 1.0f;

    public class a implements Runnable {
        public final /* synthetic */ LinearLayout a;
        public final /* synthetic */ int b;

        public a(LinearLayout linearLayout, int i) {
            this.a = linearLayout;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setTranslationY(this.b);
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                ChatAbasNativo.m();
                ChatAbasNativo.q();
            } catch (Throwable th) {
                Log.w("BCUI", "atualizarAbas: " + th);
            }
        }
    }

    public class c implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatAbasNativo.e();
        }
    }

    public class d implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatCeleste.f.e();
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatAbasNativo.j(this.a);
        }
    }

    public static void e() {
        boolean z = !r;
        r = z;
        try {
            UI.nChatOcultar(z);
        } catch (Throwable th) {
            Log.w("BCUI", "ocultar chat: " + th);
        }
        TextView textView = s;
        if (textView != null) {
            textView.setText(r ? "MOSTRAR" : "OCULTAR");
        }
        o();
        TextView[] textViewArr = n;
        if (textViewArr != null) {
            for (TextView textView2 : textViewArr) {
                if (textView2 != null) {
                    textView2.setVisibility(r ? 8 : 0);
                }
            }
        }
    }

    public static void f(String str) {
        if (str == null) {
            str = "";
        }
        l = str;
        Activity activity = p;
        if (activity == null || !h) {
            return;
        }
        activity.runOnUiThread(new b());
    }

    public static void g() {
        n = new TextView[i.length];
        int i2 = 0;
        while (true) {
            char[] cArr = i;
            if (i2 >= cArr.length) {
                return;
            }
            TextView textViewH = h(cArr[i2], i2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, p(20.0f));
            if (i2 > 0) {
                layoutParams.leftMargin = p(5.0f);
            }
            t.addView(textViewH, i2, layoutParams);
            n[i2] = textViewH;
            i2++;
        }
    }

    public static TextView h(char c2, int i2) {
        TextView textView = new TextView(p);
        textView.setText(r(c2));
        textView.setTextSize(2, 9.5f);
        Typeface typeface = q;
        if (typeface == null) {
            typeface = Typeface.DEFAULT_BOLD;
        }
        textView.setTypeface(typeface);
        textView.setLetterSpacing(0.12f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setPadding(p(11.0f), 0, p(11.0f), 0);
        textView.setFocusable(false);
        textView.setFocusableInTouchMode(false);
        textView.setOnClickListener(new e(i2));
        return textView;
    }

    public static void i(int i2) {
        LinearLayout linearLayout = u;
        if (linearLayout == null) {
            return;
        }
        linearLayout.post(new a(linearLayout, i2));
    }

    public static void j(int i2) {
        UI ui;
        if (i2 < 0 || i2 >= i.length) {
            return;
        }
        k = i2;
        n();
        try {
            nChatAba(i[i2]);
        } catch (Throwable th) {
            Log.w("BCUI", "nChatAba: " + th);
        }
        String str = j[i2];
        if (str == null) {
            return;
        }
        try {
            SAMP samp = (SAMP) p;
            if (samp == null || (ui = samp.ui) == null) {
                return;
            }
            ui._chatSend("/canal " + str);
        } catch (Throwable th2) {
            Log.w("BCUI", "abas do chat nativo: " + th2);
        }
    }

    public static int k(Activity activity) {
        byte[] bArr;
        int i2;
        try {
            File externalFilesDir = activity.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                externalFilesDir = activity.getFilesDir();
            }
            File file = new File(externalFilesDir, "SAMP/bc_idioma.txt");
            bArr = new byte[8];
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                i2 = fileInputStream.read(bArr);
                fileInputStream.close();
            } finally {
            }
        } catch (Throwable unused) {
        }
        if (i2 <= 0) {
            return 0;
        }
        String lowerCase = new String(bArr, 0, i2, Key.STRING_CHARSET_NAME).trim().toLowerCase();
        if (lowerCase.startsWith("es")) {
            return 1;
        }
        if (lowerCase.startsWith("tr")) {
            return 2;
        }
        if (lowerCase.startsWith("en")) {
            return 3;
        }
        return lowerCase.startsWith("id") ? 4 : 0;
    }

    public static void l(Activity activity) {
        if (h || activity == null) {
            return;
        }
        try {
            p = activity;
            o = activity.getResources().getDisplayMetrics().density;
            m = k(activity);
            if (q == null) {
                try {
                    q = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
                } catch (Throwable unused) {
                    q = Typeface.DEFAULT_BOLD;
                }
            }
            int width = activity.getWindow().getDecorView().getWidth();
            int height = activity.getWindow().getDecorView().getHeight();
            if (width <= 0 || height <= 0) {
                width = activity.getResources().getDisplayMetrics().widthPixels;
                int i2 = activity.getResources().getDisplayMetrics().heightPixels;
            }
            int iRound = Math.round((width * 100.0f) / 640.0f);
            int iP = p(6.0f);
            LinearLayout linearLayout = new LinearLayout(activity);
            t = linearLayout;
            linearLayout.setOrientation(0);
            t.setGravity(16);
            t.setFocusable(false);
            t.setFocusableInTouchMode(false);
            m();
            g();
            TextView textView = new TextView(activity);
            s = textView;
            textView.setText(r ? "MOSTRAR" : "OCULTAR");
            s.setTextSize(2, 9.5f);
            TextView textView2 = s;
            Typeface typeface = q;
            if (typeface == null) {
                typeface = Typeface.DEFAULT_BOLD;
            }
            textView2.setTypeface(typeface);
            s.setLetterSpacing(0.12f);
            s.setGravity(17);
            s.setIncludeFontPadding(false);
            s.setPadding(p(11.0f), 0, p(11.0f), 0);
            s.setFocusable(false);
            s.setFocusableInTouchMode(false);
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{-652994784, -653652974});
            gradientDrawable.setCornerRadius(p(10.0f));
            gradientDrawable.setStroke(Math.max(1, p(1.0f)), 1509949439);
            s.setBackground(gradientDrawable);
            s.setTextColor(-857413910);
            s.setShadowLayer(o * 2.0f, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
            s.setOnClickListener(new c());
            s.setCompoundDrawablePadding(p(5.0f));
            o();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, p(20.0f));
            layoutParams.leftMargin = p(12.0f);
            t.addView(s, layoutParams);
            ImageView imageView = new ImageView(activity);
            imageView.setImageDrawable(new ChatCeleste.g(-857413910));
            imageView.setPadding(p(7.0f), p(3.0f), p(7.0f), p(3.0f));
            GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{-652994784, -653652974});
            gradientDrawable2.setCornerRadius(p(10.0f));
            gradientDrawable2.setStroke(Math.max(1, p(1.0f)), 1509949439);
            imageView.setBackground(gradientDrawable2);
            imageView.setOnClickListener(new d());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(p(34.0f), p(20.0f));
            layoutParams2.leftMargin = p(8.0f);
            t.addView(imageView, layoutParams2);
            u = t;
            n();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, p(22.0f));
            layoutParams3.leftMargin = iRound;
            layoutParams3.topMargin = iP;
            layoutParams3.gravity = BadgeDrawable.TOP_START;
            FrameLayout frameLayout = new FrameLayout(activity);
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            frameLayout.addView(t, layoutParams3);
            activity.addContentView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            h = true;
            try {
                nChatAba(i[k]);
            } catch (Throwable th) {
                Log.w("BCUI", "nChatAba inicial: " + th);
            }
            Log.i("BCUI", "abas do chat nativo ligadas em " + iRound + "," + iP + " idioma=" + m);
        } catch (Throwable th2) {
            Log.e("BCUI", "abas do chat nativo não ligaram", th2);
        }
    }

    public static void m() {
        int i2;
        char[] cArr = i;
        char c2 = (cArr == null || (i2 = k) < 0 || i2 >= cArr.length) ? 'P' : cArr[i2];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add('G');
        arrayList2.add("global");
        arrayList.add('P');
        arrayList2.add("perto");
        arrayList.add('V');
        arrayList2.add("vip");
        String str = "," + l.toUpperCase() + ",";
        if (str.contains(",F,")) {
            arrayList.add('F');
            arrayList2.add("familia");
        }
        if (str.contains(",C,")) {
            arrayList.add('C');
            arrayList2.add("corp");
        }
        if (str.contains(",A,")) {
            arrayList.add('A');
            arrayList2.add("staff");
        }
        arrayList.add('S');
        arrayList2.add(null);
        i = new char[arrayList.size()];
        j = new String[arrayList.size()];
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            i[i4] = ((Character) arrayList.get(i4)).charValue();
            j[i4] = (String) arrayList2.get(i4);
        }
        k = 1;
        while (true) {
            char[] cArr2 = i;
            if (i3 >= cArr2.length) {
                return;
            }
            if (cArr2[i3] == c2) {
                k = i3;
                return;
            }
            i3++;
        }
    }

    public static void n() {
        int i2;
        int i3;
        if (n == null) {
            return;
        }
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = n;
            if (i4 >= textViewArr.length) {
                return;
            }
            if (textViewArr[i4] != null) {
                boolean z = i4 == k;
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                if (z) {
                    i2 = -265016810;
                    i3 = -266726133;
                } else {
                    i2 = -652994784;
                    i3 = -653652974;
                }
                GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{i2, i3});
                gradientDrawable.setCornerRadius(p(10.0f));
                gradientDrawable.setStroke(Math.max(1, z ? Math.round(o * 1.5f) : p(1.0f)), z ? -2500135 : 1509949439);
                n[i4].setBackground(gradientDrawable);
                n[i4].setTextColor(z ? -6232 : -857413910);
                n[i4].setShadowLayer(o * (z ? 5.0f : 2.0f), 0.0f, 0.0f, z ? -1712533888 : ViewCompat.MEASURED_STATE_MASK);
            }
            i4++;
        }
    }

    private static native void nChatAba(char c2);

    public static void o() {
        if (s == null) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(r ? -46518 : -13311366);
        int iMax = Math.max(4, p(5.0f));
        gradientDrawable.setSize(iMax, iMax);
        s.setCompoundDrawablesWithIntrinsicBounds(gradientDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public static int p(float f2) {
        return Math.round(f2 * o);
    }

    public static void q() {
        TextView[] textViewArr;
        if (t == null || (textViewArr = n) == null) {
            return;
        }
        for (TextView textView : textViewArr) {
            if (textView != null) {
                t.removeView(textView);
            }
        }
        g();
        n();
        try {
            nChatAba(i[k]);
        } catch (Throwable th) {
            Log.w("BCUI", "nChatAba reconstruir: " + th);
        }
    }

    public static String r(char c2) {
        int i2 = m;
        return c2 != 'A' ? c2 != 'C' ? c2 != 'P' ? c2 != 'S' ? c2 != 'V' ? c2 != 'F' ? c2 != 'G' ? "?" : a[i2] : d[i2] : c[i2] : g[i2] : b[i2] : e[i2] : f[i2];
    }
}
