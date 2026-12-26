package com.blackcity.ui;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.Key;
import com.google.android.material.badge.BadgeDrawable;
import com.samp.mobile.game.SAMP;
import com.sampmobilerp.game.ui.UI;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import org.schabi.newpipe.extractor.stream.Stream;

/* loaded from: classes.dex */
public abstract class ChatCeleste {
    public static Activity a = null;
    public static View b = null;
    public static EditText c = null;
    public static Runnable d = null;
    public static boolean e = false;
    public static int f = -1;
    public static float g = 1.0f;
    public static Typeface i;
    public static PopupWindow j;
    public static View k;
    public static int l;
    public static int m;
    public static int n;
    public static final Handler h = new Handler(Looper.getMainLooper());
    public static final Runnable o = new e();

    public class a implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f.e();
        }
    }

    public class b implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ChatCeleste.d != null) {
                ChatCeleste.d.run();
            }
        }
    }

    public class c implements ViewTreeObserver.OnGlobalLayoutListener {
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ChatCeleste.v();
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ View a;

        public d(View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (ChatCeleste.j != null && !ChatCeleste.j.isShowing()) {
                    if (this.a.getWindowToken() != null) {
                        ChatCeleste.j.showAtLocation(this.a, 0, 0, 0);
                        Log.i("BCUI", "chat celestial: medidor do teclado ligado");
                    } else if (ChatCeleste.e() <= 20) {
                        ChatCeleste.h.postDelayed(this, 500L);
                    }
                }
            } catch (Throwable th) {
                Log.w("BCUI", "chat celestial: medidor do teclado não ligou: " + th);
                if (ChatCeleste.e() <= 20) {
                    ChatCeleste.h.postDelayed(this, 1000L);
                }
            }
        }
    }

    public class e implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (ChatCeleste.e) {
                int iO = ChatCeleste.o();
                if (iO != ChatCeleste.f) {
                    int unused = ChatCeleste.f = iO;
                    ChatCeleste.x();
                }
                ChatCeleste.h.postDelayed(this, 200L);
            }
        }
    }

    public static final class f {
        public static FrameLayout a;
        public static LinearLayout b;
        public static LinearLayout c;
        public static LinearLayout d;
        public static JSONArray e;
        public static int f;

        public class a implements View.OnClickListener {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                f.g();
            }
        }

        public class b implements View.OnClickListener {
            public final /* synthetic */ int a;

            public b(int i) {
                this.a = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int unused = f.f = this.a;
                f.i();
                f.j();
            }
        }

        public class c implements View.OnClickListener {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ String b;

            public c(boolean z, String str) {
                this.a = z;
                this.b = str;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!this.a) {
                    ChatCeleste.z(this.b);
                } else {
                    ChatCeleste.C(this.b);
                    f.g();
                }
            }
        }

        public static void a() {
            try {
                if (ChatCeleste.a == null) {
                    SAMP samp = SAMP.getInstance();
                    if (samp == null) {
                        return;
                    }
                    Activity unused = ChatCeleste.a = samp;
                    float unused2 = ChatCeleste.g = samp.getResources().getDisplayMetrics().density;
                }
                if (b == null) {
                    h();
                }
                b.setVisibility(0);
                k();
            } catch (Throwable th) {
                Log.e("BCUI", "livrinho: abrir", th);
            }
        }

        public static void e() {
            LinearLayout linearLayout = b;
            if (linearLayout == null || linearLayout.getVisibility() != 0) {
                a();
            } else {
                g();
            }
        }

        public static JSONArray f() {
            try {
                InputStream inputStreamOpen = ChatCeleste.a.getAssets().open("bc_hud/comandos.json");
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i <= 0) {
                            JSONArray jSONArray = new JSONObject(byteArrayOutputStream.toString(Key.STRING_CHARSET_NAME)).getJSONArray("categorias");
                            inputStreamOpen.close();
                            return jSONArray;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                } finally {
                }
            } catch (Throwable th) {
                Log.e("BCUI", "livrinho: comandos.json", th);
                return new JSONArray();
            }
        }

        public static void g() {
            LinearLayout linearLayout = b;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        }

        public static void h() {
            e = f();
            FrameLayout frameLayout = new FrameLayout(ChatCeleste.a);
            a = frameLayout;
            frameLayout.setClickable(false);
            a.setFocusable(false);
            LinearLayout linearLayout = new LinearLayout(ChatCeleste.a);
            b = linearLayout;
            linearLayout.setOrientation(1);
            b.setBackground(ChatCeleste.D(ChatCeleste.A(16.0f), -420688256, 1.5f));
            b.setPadding(ChatCeleste.A(12.0f), ChatCeleste.A(10.0f), ChatCeleste.A(12.0f), ChatCeleste.A(10.0f));
            b.setClickable(true);
            b.setElevation(ChatCeleste.A(6.0f));
            LinearLayout linearLayout2 = new LinearLayout(ChatCeleste.a);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            ImageView imageView = new ImageView(ChatCeleste.a);
            imageView.setImageDrawable(new g(-2500135));
            linearLayout2.addView(imageView, new LinearLayout.LayoutParams(ChatCeleste.A(24.0f), ChatCeleste.A(24.0f)));
            TextView textViewL = l("COMANDOS DA CIDADE", 14.0f, -2500135, true);
            textViewL.setLetterSpacing(0.06f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.leftMargin = ChatCeleste.A(8.0f);
            linearLayout2.addView(textViewL, layoutParams);
            TextView textViewL2 = l("✕", 16.0f, -2078, true);
            textViewL2.setPadding(ChatCeleste.A(10.0f), ChatCeleste.A(2.0f), ChatCeleste.A(4.0f), ChatCeleste.A(2.0f));
            textViewL2.setOnClickListener(new a());
            linearLayout2.addView(textViewL2);
            b.addView(linearLayout2);
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(ChatCeleste.a);
            horizontalScrollView.setHorizontalScrollBarEnabled(false);
            LinearLayout linearLayout3 = new LinearLayout(ChatCeleste.a);
            c = linearLayout3;
            linearLayout3.setOrientation(0);
            horizontalScrollView.addView(c);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = ChatCeleste.A(8.0f);
            b.addView(horizontalScrollView, layoutParams2);
            ScrollView scrollView = new ScrollView(ChatCeleste.a);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout4 = new LinearLayout(ChatCeleste.a);
            d = linearLayout4;
            linearLayout4.setOrientation(1);
            scrollView.addView(d);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
            layoutParams3.topMargin = ChatCeleste.A(8.0f);
            b.addView(scrollView, layoutParams3);
            a.addView(b, new FrameLayout.LayoutParams(ChatCeleste.A(300.0f), ChatCeleste.A(300.0f)));
            ChatCeleste.a.addContentView(a, new ViewGroup.LayoutParams(-1, -1));
            i();
            j();
        }

        public static void i() {
            int i;
            int i2;
            c.removeAllViews();
            int i3 = 0;
            while (i3 < e.length()) {
                JSONObject jSONObjectOptJSONObject = e.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    boolean z = i3 == f;
                    TextView textViewL = l(jSONObjectOptJSONObject.optString("nome"), 11.0f, z ? -2500135 : -2078, true);
                    textViewL.setLetterSpacing(0.08f);
                    textViewL.setGravity(17);
                    textViewL.setPadding(ChatCeleste.A(11.0f), 0, ChatCeleste.A(11.0f), 0);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    if (z) {
                        i = -265016810;
                        i2 = -266726133;
                    } else {
                        i = -652994784;
                        i2 = -653652974;
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{i, i2});
                    gradientDrawable.setCornerRadius(ChatCeleste.A(13.0f));
                    gradientDrawable.setStroke(Math.max(1, Math.round((z ? 1.5f : 1.0f) * ChatCeleste.g)), z ? -2500135 : 1557780953);
                    textViewL.setBackground(gradientDrawable);
                    textViewL.setOnClickListener(new b(i3));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, ChatCeleste.A(26.0f));
                    if (i3 > 0) {
                        layoutParams.leftMargin = ChatCeleste.A(6.0f);
                    }
                    c.addView(textViewL, layoutParams);
                }
                i3++;
            }
        }

        public static void j() {
            int i;
            int i2;
            d.removeAllViews();
            JSONObject jSONObjectOptJSONObject = e.optJSONObject(f);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("itens") : null;
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString = jSONObjectOptJSONObject2.optString("cmd");
                    boolean z = !"preencher".equals(jSONObjectOptJSONObject2.optString("modo"));
                    LinearLayout linearLayout = new LinearLayout(ChatCeleste.a);
                    linearLayout.setOrientation(0);
                    linearLayout.setGravity(16);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(-870835678);
                    gradientDrawable.setCornerRadius(ChatCeleste.A(10.0f));
                    gradientDrawable.setStroke(Math.max(1, ChatCeleste.A(1.0f)), 1088018905);
                    linearLayout.setBackground(gradientDrawable);
                    linearLayout.setPadding(ChatCeleste.A(10.0f), ChatCeleste.A(6.0f), ChatCeleste.A(8.0f), ChatCeleste.A(6.0f));
                    LinearLayout linearLayout2 = new LinearLayout(ChatCeleste.a);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView(l(strOptString, 13.5f, -2500135, true));
                    TextView textViewL = l(jSONObjectOptJSONObject2.optString("desc"), 11.0f, -2633536, false);
                    textViewL.setEllipsize(TextUtils.TruncateAt.END);
                    textViewL.setSingleLine(true);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.topMargin = ChatCeleste.A(3.0f);
                    linearLayout2.addView(textViewL, layoutParams);
                    linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    TextView textViewL2 = l(z ? "▶ USAR" : "✎ PREENCHER", 10.5f, z ? -15068152 : -2500135, true);
                    textViewL2.setGravity(17);
                    textViewL2.setPadding(ChatCeleste.A(10.0f), 0, ChatCeleste.A(10.0f), 0);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    if (z) {
                        i = -597596;
                        i2 = -2508702;
                    } else {
                        i = -267118816;
                        i2 = -267777006;
                    }
                    GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{i, i2});
                    gradientDrawable2.setCornerRadius(ChatCeleste.A(12.0f));
                    gradientDrawable2.setStroke(Math.max(1, ChatCeleste.A(1.0f)), -2500135);
                    textViewL2.setBackground(gradientDrawable2);
                    View.OnClickListener cVar = new c(z, strOptString);
                    textViewL2.setOnClickListener(cVar);
                    linearLayout.setOnClickListener(cVar);
                    linearLayout.addView(textViewL2, new LinearLayout.LayoutParams(-2, ChatCeleste.A(26.0f)));
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    if (i3 > 0) {
                        layoutParams2.topMargin = ChatCeleste.A(6.0f);
                    }
                    d.addView(linearLayout, layoutParams2);
                }
            }
        }

        public static void k() {
            LinearLayout linearLayout = b;
            if (linearLayout == null || linearLayout.getVisibility() != 0) {
                return;
            }
            View decorView = ChatCeleste.a.getWindow().getDecorView();
            int width = decorView.getWidth();
            int height = decorView.getHeight();
            float[] fArrR = ChatCeleste.r();
            int iRound = Math.round(fArrR[0] + fArrR[2] + (ChatCeleste.u(fArrR) * 0.45f) + ChatCeleste.A(12.0f));
            float f2 = width * 0.4f;
            int iMin = Math.min(Math.round(f2), (width - iRound) - ChatCeleste.A(12.0f));
            if (iMin < ChatCeleste.A(220.0f)) {
                iRound = (width - ChatCeleste.A(12.0f)) - Math.round(f2);
                iMin = Math.round(f2);
            }
            int iRound2 = Math.round(Math.max(ChatCeleste.A(8.0f), fArrR[1] - ChatCeleste.A(24.0f)));
            float f3 = height;
            int iB = ((float) ChatCeleste.f) > 0.12f * f3 ? ChatCeleste.B() : -1;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMin, Math.max(ChatCeleste.A(150.0f), Math.min((iB > 0 ? iB - ChatCeleste.A(8.0f) : Math.round(0.78f * f3)) - iRound2, Math.round(f3 * 0.8f))));
            layoutParams.leftMargin = iRound;
            layoutParams.topMargin = iRound2;
            layoutParams.gravity = BadgeDrawable.TOP_START;
            b.setLayoutParams(layoutParams);
        }

        public static TextView l(String str, float f2, int i, boolean z) {
            TextView textView = new TextView(ChatCeleste.a);
            textView.setText(str);
            textView.setTextSize(2, f2);
            textView.setTextColor(i);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setTypeface(ChatCeleste.i != null ? ChatCeleste.i : Typeface.DEFAULT_BOLD);
            }
            return textView;
        }
    }

    public static final class g extends Drawable {
        public final Paint a;

        public g(int i) {
            Paint paint = new Paint(1);
            this.a = paint;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeCap(Paint.Cap.ROUND);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            float fMin = Math.min(bounds.width(), bounds.height());
            float f = fMin / 2.0f;
            float fCenterX = bounds.centerX() - f;
            float fCenterY = bounds.centerY() - f;
            this.a.setStrokeWidth(Math.max(1.5f, 0.075f * fMin));
            Path path = new Path();
            float f2 = (0.5f * fMin) + fCenterX;
            float f3 = (0.25f * fMin) + fCenterY;
            path.moveTo(f2, f3);
            float f4 = (fMin * 0.06f) + fCenterX;
            float f5 = (0.14f * fMin) + fCenterY;
            path.lineTo(f4, f5);
            float f6 = (0.8f * fMin) + fCenterY;
            path.lineTo(f4, f6);
            float f7 = (0.92f * fMin) + fCenterY;
            path.lineTo(f2, f7);
            path.close();
            Path path2 = new Path();
            path2.moveTo(f2, f3);
            float f8 = (0.94f * fMin) + fCenterX;
            path2.lineTo(f8, f5);
            path2.lineTo(f8, f6);
            path2.lineTo(f2, f7);
            path2.close();
            canvas.drawPath(path, this.a);
            canvas.drawPath(path2, this.a);
            this.a.setStrokeWidth(Math.max(1.0f, 0.05f * fMin));
            float[] fArr = {0.4f, 0.56f};
            for (int i = 0; i < 2; i++) {
                float f9 = fArr[i];
                float f10 = fCenterY + (fMin * f9);
                float f11 = fCenterY + ((f9 + 0.06f) * fMin);
                canvas.drawLine((0.16f * fMin) + fCenterX, f10, fCenterX + (0.4f * fMin), f11, this.a);
                canvas.drawLine(fCenterX + (0.84f * fMin), f10, fCenterX + (0.6f * fMin), f11, this.a);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.a.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.a.setColorFilter(colorFilter);
        }
    }

    public static int A(float f2) {
        return Math.round(f2 * g);
    }

    public static int B() {
        View view;
        if (!e || (view = b) == null) {
            return -1;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i2 = iArr[1];
        if (i2 > 0) {
            return i2;
        }
        return -1;
    }

    public static void C(String str) {
        UI ui;
        try {
            com.sampmobilerp.game.SAMP samp = (com.sampmobilerp.game.SAMP) a;
            if (samp == null || (ui = samp.ui) == null) {
                return;
            }
            ui._chatSend(str);
        } catch (Throwable th) {
            Log.w("BCUI", "livrinho usar: " + th);
        }
    }

    public static GradientDrawable D(int i2, int i3, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-434430424, -435417579, -267777006});
        gradientDrawable.setCornerRadius(i2);
        gradientDrawable.setStroke(Math.max(1, Math.round(f2 * g)), i3);
        return gradientDrawable;
    }

    public static /* synthetic */ int e() {
        int i2 = n + 1;
        n = i2;
        return i2;
    }

    public static native void nAncora(float f2);

    public static native void nGeo(float[] fArr);

    public static int o() {
        WindowInsets rootWindowInsets;
        try {
            View decorView = a.getWindow().getDecorView();
            int height = decorView.getHeight();
            int iMax = (Build.VERSION.SDK_INT < 30 || (rootWindowInsets = decorView.getRootWindowInsets()) == null) ? 0 : Math.max(0, rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom);
            Rect rect = new Rect();
            decorView.getWindowVisibleDisplayFrame(rect);
            int i2 = height - rect.bottom;
            float f2 = height;
            if (i2 <= 0.15f * f2) {
                i2 = 0;
            }
            int i3 = m;
            return Math.max(iMax, Math.max(i2, ((float) i3) > f2 * 0.12f ? i3 : 0));
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int p() {
        WindowInsets rootWindowInsets;
        try {
            if (Build.VERSION.SDK_INT < 30 || (rootWindowInsets = a.getWindow().getDecorView().getRootWindowInsets()) == null) {
                return 0;
            }
            return Math.max(0, rootWindowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void q() {
        e = false;
        try {
            C("/dig 0");
        } catch (Throwable unused) {
        }
        h.removeCallbacks(o);
        try {
            nAncora(-1.0f);
        } catch (Throwable unused2) {
        }
        ChatAbasNativo.i(0);
        f.k();
    }

    public static float[] r() {
        Activity activity;
        float[] fArr = new float[5];
        try {
            nGeo(fArr);
        } catch (Throwable unused) {
            fArr[2] = 0.0f;
        }
        if (fArr[2] <= 1.0f && (activity = a) != null) {
            View decorView = activity.getWindow().getDecorView();
            float width = decorView.getWidth();
            float height = decorView.getHeight();
            fArr[0] = (100.0f * width) / 640.0f;
            fArr[1] = (28.0f * height) / 480.0f;
            fArr[2] = (width * 300.0f) / 640.0f;
            fArr[3] = (height * 72.0f) / 480.0f;
        }
        return fArr;
    }

    public static void s(Activity activity, LinearLayout linearLayout, EditText editText, View[] viewArr, Runnable runnable) {
        try {
            a = activity;
            b = linearLayout;
            c = editText;
            d = runnable;
            g = activity.getResources().getDisplayMetrics().density;
            try {
                i = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
            } catch (Throwable unused) {
                i = Typeface.DEFAULT_BOLD;
            }
            linearLayout.setBackground(D(A(22.0f), -420688256, 1.5f));
            linearLayout.setPadding(A(6.0f), A(4.0f), A(6.0f), A(4.0f));
            editText.setBackground(null);
            editText.setTextColor(-2078);
            editText.setHintTextColor(-1929381918);
            editText.setHint("Fale com a cidade...");
            editText.setTextSize(2, 14.0f);
            for (View view : viewArr) {
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    textView.setBackground(D(A(14.0f), -1930637696, 1.0f));
                    textView.setTextColor(-2500135);
                    textView.setAllCaps(false);
                    textView.setMinWidth(A(30.0f));
                    textView.setMinHeight(A(28.0f));
                    textView.setMinimumWidth(A(30.0f));
                    textView.setMinimumHeight(A(28.0f));
                    textView.setPadding(0, 0, 0, 0);
                }
            }
            ImageView imageView = new ImageView(activity);
            imageView.setImageDrawable(new g(-2500135));
            imageView.setPadding(A(6.0f), A(5.0f), A(6.0f), A(5.0f));
            imageView.setOnClickListener(new a());
            linearLayout.addView(imageView, 0, new LinearLayout.LayoutParams(A(38.0f), A(32.0f)));
            TextView textView2 = new TextView(activity);
            textView2.setText("ENVIAR");
            textView2.setTypeface(i);
            textView2.setTextSize(2, 12.0f);
            textView2.setLetterSpacing(0.08f);
            textView2.setGravity(17);
            textView2.setTextColor(-15068152);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-597596, -2508702});
            gradientDrawable.setCornerRadius(A(16.0f));
            textView2.setBackground(gradientDrawable);
            textView2.setPadding(A(14.0f), 0, A(14.0f), 0);
            textView2.setOnClickListener(new b());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, A(30.0f));
            layoutParams.leftMargin = A(4.0f);
            linearLayout.addView(textView2, layoutParams);
            t();
        } catch (Throwable th) {
            Log.e("BCUI", "chat celestial: ligar", th);
        }
    }

    public static void t() {
        if (a != null) {
            PopupWindow popupWindow = j;
            if (popupWindow == null || !popupWindow.isShowing()) {
                try {
                    if (j == null) {
                        k = new View(a);
                        PopupWindow popupWindow2 = new PopupWindow(a);
                        popupWindow2.setContentView(k);
                        popupWindow2.setBackgroundDrawable(new ColorDrawable(0));
                        popupWindow2.setWidth(0);
                        popupWindow2.setHeight(-1);
                        popupWindow2.setSoftInputMode(16);
                        popupWindow2.setInputMethodMode(1);
                        popupWindow2.setFocusable(false);
                        popupWindow2.setTouchable(false);
                        popupWindow2.setOutsideTouchable(false);
                        k.getViewTreeObserver().addOnGlobalLayoutListener(new c());
                        j = popupWindow2;
                    }
                    View decorView = a.getWindow().getDecorView();
                    decorView.post(new d(decorView));
                } catch (Throwable th) {
                    Log.w("BCUI", "chat celestial: medidor: " + th);
                }
            }
        }
    }

    public static float u(float[] fArr) {
        if (fArr.length > 4) {
            float f2 = fArr[4];
            if (f2 > 0.0f) {
                return f2;
            }
        }
        return fArr[3] / 6.0f;
    }

    public static void v() {
        try {
            if (k == null) {
                return;
            }
            Rect rect = new Rect();
            k.getWindowVisibleDisplayFrame(rect);
            int i2 = rect.bottom;
            if (i2 <= 0) {
                return;
            }
            if (i2 > l) {
                l = i2;
            }
            int i3 = l - i2;
            if (i3 != m) {
                m = i3;
                Log.i("BCUI", "chat celestial: teclado medido " + i3 + " px (fundo " + rect.bottom + "/" + l + ")");
                if (e) {
                    f = -1;
                    x();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void w() {
        e = true;
        try {
            C("/dig 1");
        } catch (Throwable unused) {
        }
        f = -1;
        t();
        x();
        Handler handler = h;
        Runnable runnable = o;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 120L);
    }

    public static void x() {
        Activity activity;
        if (b == null || (activity = a) == null) {
            return;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int width = decorView.getWidth();
            int height = decorView.getHeight();
            float[] fArrR = r();
            float fU = u(fArrR) * 0.45f;
            int iRound = Math.round(fArrR[0] - fU);
            int iMax = Math.max(Math.round(fArrR[2] + (2.0f * fU)), Math.round(width * 0.42f));
            if (iRound + iMax > width - A(8.0f)) {
                iMax = (width - A(8.0f)) - iRound;
            }
            int iA = A(42.0f);
            int iO = f;
            if (iO < 0) {
                iO = o();
            }
            float f2 = height;
            boolean z = ((float) iO) > 0.12f * f2;
            int iP = z ? iO + p() + A(6.0f) : (height - Math.max(Math.round(((fArrR[1] + fArrR[3]) + fU) + A(8.0f)), Math.round((0.2552f * f2) + (Math.max(A(8.0f), f2 * 0.0216f) * 1.35f)) + A(4.0f))) - iA;
            ViewGroup.LayoutParams layoutParams = b.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = iMax;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = iA;
                layoutParams2.topToTop = -1;
                layoutParams2.endToEnd = -1;
                layoutParams2.startToStart = 0;
                layoutParams2.bottomToBottom = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = iRound;
                layoutParams2.setMarginStart(iRound);
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iP;
                b.setLayoutParams(layoutParams2);
            }
            int i2 = (height - iP) - iA;
            if (z) {
                nAncora(i2 - A(4.0f));
                ChatAbasNativo.i(Math.round(((i2 - A(4.0f)) - fArrR[3]) - (u(fArrR) * 0.5f)) - Math.round(fArrR[1]));
            } else {
                nAncora(-1.0f);
                ChatAbasNativo.i(0);
            }
            f.k();
        } catch (Throwable th) {
            Log.e("BCUI", "chat celestial: posicionar", th);
        }
    }

    public static void y() {
        x();
    }

    public static void z(String str) {
        try {
            if (!str.endsWith(Stream.ID_UNKNOWN)) {
                str = str + Stream.ID_UNKNOWN;
            }
            SAMP.bcPreencher(str);
        } catch (Throwable th) {
            Log.w("BCUI", "livrinho preencher: " + th);
        }
    }
}
