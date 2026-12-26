package com.blackcity.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import bc.nk;
import bc.ok;

/* loaded from: classes.dex */
public abstract class l {
    public static Activity b;
    public static FrameLayout c;
    public static LinearLayout d;
    public static TextView e;
    public static String f;
    public static ObjectAnimator g;
    public static volatile boolean h;
    public static Typeface j;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static float i = 1.0f;

    public class a implements Runnable {
        public final /* synthetic */ Activity a;

        public a(Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Activity unused = l.b = this.a;
                float unused2 = l.i = this.a.getResources().getDisplayMetrics().density;
                ok.b(this.a);
                TecladoMouse.a0("mapear teclas");
                if (l.c == null) {
                    l.q();
                }
                String unused3 = l.f = null;
                l.s();
                l.e.setText("Toque numa ação e aperte a tecla nova no teclado.  Esc cancela.");
                l.e.setTextColor(-855641144);
                l.c.setVisibility(0);
                l.c.bringToFront();
                boolean unused4 = l.h = true;
                Log.i("BCUI", "mapear teclas: aberta");
            } catch (Throwable th) {
                Log.e("BCUI", "mapear teclas: abrir", th);
            }
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            boolean unused = l.h = false;
            String unused2 = l.f = null;
            if (l.g != null) {
                l.g.cancel();
            }
            if (l.c != null) {
                l.c.setVisibility(8);
            }
            nk.h();
            com.blackcity.ui.h.u();
            Log.i("BCUI", "mapear teclas: fechada");
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.o(this.a);
        }
    }

    public class d implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (l.f != null) {
                String unused = l.f = null;
                l.s();
            }
        }
    }

    public class e implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l.p();
        }
    }

    public class f implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ok.i();
            String unused = l.f = null;
            l.e.setText("Teclas de volta ao padrão (WASD, Shift, Espaço, E, F...).");
            l.e.setTextColor(-6232);
            l.s();
            nk.h();
            com.blackcity.ui.h.u();
        }
    }

    public class g implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l.p();
        }
    }

    public class h implements View.OnClickListener {
        public final /* synthetic */ String a;

        public h(String str) {
            this.a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String unused = l.f = this.a;
            l.e.setText("Aperte a tecla nova de \"" + l.r(this.a) + "\".  Esc cancela.");
            l.e.setTextColor(-6232);
            l.s();
        }
    }

    public static boolean a() {
        return h;
    }

    public static void b(Activity activity) {
        if (activity == null) {
            return;
        }
        a.post(new a(activity));
    }

    public static void o(int i2) {
        String str;
        String str2 = f;
        if (str2 == null) {
            if (i2 == 111 || i2 == 4) {
                p();
                return;
            }
            return;
        }
        if (i2 == 111 || i2 == 4) {
            f = null;
            e.setText("Cancelado: \"" + r(str2) + "\" continua em " + ok.j(str2) + ".");
            e.setTextColor(-855641144);
            s();
            return;
        }
        if (ok.h(i2)) {
            e.setText(ok.g(i2) + " é tecla fixa (F1 dicas, F2 esta tela, Alt solta o mouse). Escolha outra.");
            e.setTextColor(-15253);
            return;
        }
        String strC = ok.c(str2, i2);
        f = null;
        if (strC.isEmpty()) {
            e.setText("\"" + r(str2) + "\" agora é " + ok.g(i2) + ".");
            e.setTextColor(-6232);
        } else {
            e.setText("\"" + r(str2) + "\" agora é " + ok.g(i2) + ".  \"" + strC + "\" ficou sem tecla.");
            e.setTextColor(-15253);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("mapear teclas: ");
        sb.append(str2);
        sb.append(" = ");
        sb.append(ok.g(i2));
        if (strC.isEmpty()) {
            str = "";
        } else {
            str = " (tirou de " + strC + ")";
        }
        sb.append(str);
        Log.i("BCUI", sb.toString());
        s();
        nk.h();
        com.blackcity.ui.h.u();
    }

    public static void p() {
        a.post(new b());
    }

    public static void q() {
        try {
            j = Typeface.createFromAsset(b.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
        } catch (Throwable unused) {
            j = Typeface.DEFAULT_BOLD;
        }
        FrameLayout frameLayout = new FrameLayout(b);
        c = frameLayout;
        frameLayout.setBackgroundColor(-1291845632);
        c.setClickable(true);
        c.setFocusable(false);
        c.setOnClickListener(new d());
        LinearLayout linearLayout = new LinearLayout(b);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(w(t(18.0f), -420688256, 1.6f));
        linearLayout.setPadding(t(18.0f), t(14.0f), t(18.0f), t(14.0f));
        linearLayout.setClickable(true);
        linearLayout.setElevation(t(8.0f));
        LinearLayout linearLayout2 = new LinearLayout(b);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout linearLayout3 = new LinearLayout(b);
        linearLayout3.setOrientation(1);
        TextView textViewV = v("MAPEAR TECLAS", 20.0f, -2500135, true);
        textViewV.setLetterSpacing(0.08f);
        linearLayout3.addView(textViewV);
        TextView textViewV2 = v("Teclado e mouse (DeX / PC) · fica gravado neste aparelho", 11.5f, -1275071544, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = t(3.0f);
        linearLayout3.addView(textViewV2, layoutParams);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewV3 = v("✕", 20.0f, -3128, true);
        textViewV3.setPadding(t(12.0f), t(4.0f), t(4.0f), t(4.0f));
        textViewV3.setOnClickListener(new e());
        linearLayout2.addView(textViewV3);
        linearLayout.addView(linearLayout2);
        ScrollView scrollView = new ScrollView(b);
        scrollView.setVerticalScrollBarEnabled(false);
        LinearLayout linearLayout4 = new LinearLayout(b);
        d = linearLayout4;
        linearLayout4.setOrientation(1);
        scrollView.addView(d);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        layoutParams2.topMargin = t(10.0f);
        linearLayout.addView(scrollView, layoutParams2);
        TextView textViewV4 = v("", 12.5f, -855641144, true);
        e = textViewV4;
        textViewV4.setGravity(17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = t(8.0f);
        linearLayout.addView(e, layoutParams3);
        LinearLayout linearLayout5 = new LinearLayout(b);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(17);
        TextView textViewV5 = v("RESTAURAR PADRÃO", 13.0f, -2500135, true);
        textViewV5.setGravity(17);
        textViewV5.setLetterSpacing(0.06f);
        textViewV5.setPadding(t(18.0f), 0, t(18.0f), 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1726736608);
        gradientDrawable.setCornerRadius(t(18.0f));
        gradientDrawable.setStroke(Math.max(1, t(1.5f)), -856895872);
        textViewV5.setBackground(gradientDrawable);
        textViewV5.setOnClickListener(new f());
        linearLayout5.addView(textViewV5, new LinearLayout.LayoutParams(-2, t(38.0f)));
        TextView textViewV6 = v("PRONTO", 13.0f, -15068152, true);
        textViewV6.setGravity(17);
        textViewV6.setLetterSpacing(0.08f);
        textViewV6.setPadding(t(28.0f), 0, t(28.0f), 0);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-597596, -2508702});
        gradientDrawable2.setCornerRadius(t(18.0f));
        textViewV6.setBackground(gradientDrawable2);
        textViewV6.setOnClickListener(new g());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, t(38.0f));
        layoutParams4.leftMargin = t(14.0f);
        linearLayout5.addView(textViewV6, layoutParams4);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = t(10.0f);
        linearLayout.addView(linearLayout5, layoutParams5);
        View decorView = b.getWindow().getDecorView();
        c.addView(linearLayout, new FrameLayout.LayoutParams(Math.min(Math.round((decorView.getWidth() > 0 ? decorView.getWidth() : b.getResources().getDisplayMetrics().widthPixels) * 0.86f), t(860.0f)), Math.round((decorView.getHeight() > 0 ? decorView.getHeight() : b.getResources().getDisplayMetrics().heightPixels) * 0.9f), 17));
        c.setVisibility(8);
        b.addContentView(c, new ViewGroup.LayoutParams(-1, -1));
    }

    public static String r(String str) {
        int iF = ok.f(str);
        return iF >= 0 ? (String) ok.a[iF][1] : str;
    }

    public static void s() {
        Object[][] objArr;
        GradientDrawable gradientDrawable;
        if (d == null) {
            return;
        }
        ObjectAnimator objectAnimator = g;
        ViewGroup viewGroup = null;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            g = null;
        }
        d.removeAllViews();
        int i2 = 0;
        while (true) {
            objArr = ok.a;
            if (i2 >= objArr.length) {
                break;
            }
            int i3 = i2 % 2;
            ViewGroup viewGroup2 = viewGroup;
            if (i3 == 0) {
                LinearLayout linearLayout = new LinearLayout(b);
                linearLayout.setOrientation(0);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                if (i2 > 0) {
                    layoutParams.topMargin = t(6.0f);
                }
                d.addView(linearLayout, layoutParams);
                viewGroup2 = linearLayout;
            }
            String str = (String) objArr[i2][0];
            boolean zEquals = str.equals(f);
            LinearLayout linearLayout2 = new LinearLayout(b);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setPadding(t(12.0f), t(7.0f), t(8.0f), t(7.0f));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(zEquals ? -432788970 : -870835678);
            gradientDrawable2.setCornerRadius(t(10.0f));
            gradientDrawable2.setStroke(Math.max(1, t(zEquals ? 1.6f : 1.0f)), zEquals ? -2500135 : 1088018905);
            linearLayout2.setBackground(gradientDrawable2);
            linearLayout2.addView(v((String) objArr[i2][1], 13.0f, zEquals ? -6232 : -3128, zEquals), new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textViewV = v(zEquals ? "APERTE A TECLA..." : ok.j(str), 12.0f, zEquals ? -15068152 : -2500135, true);
            textViewV.setGravity(17);
            textViewV.setMinWidth(t(64.0f));
            textViewV.setPadding(t(10.0f), t(4.0f), t(10.0f), t(4.0f));
            if (zEquals) {
                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-597596, -2508702});
            } else {
                gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(-267118816);
                gradientDrawable.setStroke(Math.max(1, t(1.0f)), -856895872);
            }
            gradientDrawable.setCornerRadius(t(9.0f));
            textViewV.setBackground(gradientDrawable);
            linearLayout2.addView(textViewV, new LinearLayout.LayoutParams(-2, -2));
            if (zEquals) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textViewV, (Property<TextView, Float>) View.ALPHA, 0.45f, 1.0f);
                g = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(450L);
                g.setRepeatMode(2);
                g.setRepeatCount(-1);
                g.start();
            }
            linearLayout2.setOnClickListener(new h(str));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            if (i3 == 1) {
                layoutParams2.leftMargin = t(8.0f);
            }
            viewGroup2.addView(linearLayout2, layoutParams2);
            i2++;
            viewGroup = viewGroup2;
        }
        if (objArr.length % 2 != 1 || viewGroup == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 1, 1.0f);
        layoutParams3.leftMargin = t(8.0f);
        viewGroup.addView(new View(b), layoutParams3);
    }

    public static int t(float f2) {
        return Math.round(f2 * i);
    }

    public static boolean u(KeyEvent keyEvent) {
        try {
            if (h && keyEvent != null) {
                int keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    if (keyCode != 24 && keyCode != 25) {
                        a.post(new c(keyCode));
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static TextView v(String str, float f2, int i2, boolean z) {
        TextView textView = new TextView(b);
        textView.setText(str);
        textView.setTextSize(2, f2);
        textView.setTextColor(i2);
        textView.setIncludeFontPadding(false);
        textView.setTypeface(z ? j : Typeface.DEFAULT);
        return textView;
    }

    public static GradientDrawable w(int i2, int i3, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-233103832, -234090987, -183890926});
        gradientDrawable.setCornerRadius(i2);
        gradientDrawable.setStroke(Math.max(1, Math.round(f2 * i)), i3);
        return gradientDrawable;
    }
}
