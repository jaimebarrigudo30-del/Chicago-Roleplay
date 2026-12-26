package com.blackcity.ui;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.PermissionRequest;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.Toast;
import bc.d6;
import bc.j4;
import bc.n4;
import bc.nk;
import bc.qn;
import com.imperiocity.tools.CofreConta;
import com.imperiocity.tools.EditorPanel;
import com.imperiocity.tools.HudPanel;
import com.imperiocity.tools.MapaPanel;
import com.imperiocity.tools.Posicoes;
import com.sampmobilerp.game.SAMP;
import com.sampmobilerp.game.ui.UI;
import com.sampmobilerp.game.ui.widgets.Dialog;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Locale;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public abstract class Ponte {
    private static boolean aberta;
    public static Activity c;
    public static Dialog d;
    public static WebView e;
    public static boolean f;
    public static boolean g;
    public static String[] i;
    public static long j;
    public static int k;
    public static boolean l;
    public static PopupWindow n;
    public static View o;
    public static int p;
    public static int q;
    public static int t;
    public static int u;
    public static long v;
    public static boolean w;
    public static boolean x;
    public static WebView y;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final Charset b = Charset.forName("ISO-8859-1");
    public static int h = -1;
    private static String tela = "";
    public static int m = -1;
    public static final Runnable r = new d();
    public static final Runnable s = new e();

    public static final class Js {

        public class a implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public a(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Ponte.S(this.a, this.b);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public class a implements Runnable {
                public final /* synthetic */ String a;

                public a(String str) {
                    this.a = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Ponte.e != null) {
                            Ponte.e.evaluateJavascript(this.a, null);
                        }
                    } catch (Throwable th) {
                        Log.w("BCUI", "buscarYt cb: " + th);
                    }
                }
            }

            public b(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String strA = qn.a(this.a);
                StringBuilder sb = new StringBuilder();
                sb.append("try{");
                sb.append(this.b);
                sb.append("(");
                if (strA == null) {
                    strA = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
                }
                sb.append(strA);
                sb.append(");}catch(e){}");
                Ponte.a.post(new a(sb.toString()));
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ int b;

            public c(boolean z, int i) {
                this.a = z;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                Ponte.L(this.a, this.b);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ boolean a;

            public d(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!this.a) {
                    Ponte.X("(function(){var a=document.activeElement;if(a&&a.blur)a.blur();})()");
                    Ponte.L(false, -1);
                } else {
                    if (Ponte.e == null || !Ponte.aberta) {
                        return;
                    }
                    if (!Ponte.e.hasFocus()) {
                        Ponte.e.requestFocus();
                    }
                    Ponte.a0(true);
                }
            }
        }

        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Ponte.U();
            }
        }

        public class f implements Runnable {
            public final /* synthetic */ String a;

            public f(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.a));
                    intent.addFlags(268435456);
                    Ponte.c.startActivity(intent);
                } catch (Throwable th) {
                    Log.w("BCUI", "abrirLink: " + th);
                }
            }
        }

        public class g implements Runnable {
            public g() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Ponte.U();
                HudEditor.c(Ponte.c);
            }
        }

        @JavascriptInterface
        public void abrirLink(String str) {
            if (str == null || Ponte.c == null) {
                return;
            }
            String strTrim = str.trim();
            Locale locale = Locale.ROOT;
            String lowerCase = strTrim.toLowerCase(locale);
            if (lowerCase.startsWith("https://blackcity.shop/") || lowerCase.startsWith("https://www.blackcity.shop/")) {
                String strSubstring = strTrim.substring(strTrim.indexOf(".shop/") + 6);
                StringBuilder sb = new StringBuilder();
                sb.append("https://blackcity.shop/");
                if (!strSubstring.startsWith("blackcity")) {
                    strSubstring = "blackcity/" + strSubstring;
                }
                sb.append(strSubstring);
                strTrim = sb.toString();
                lowerCase = strTrim.toLowerCase(locale);
            }
            if (lowerCase.startsWith("https://discord.gg/") || lowerCase.startsWith("https://discord.com/") || lowerCase.startsWith("https://blackcity.shop/") || lowerCase.startsWith("https://www.blackcity.shop/")) {
                Ponte.a.post(new f(strTrim));
            }
        }

        @JavascriptInterface
        public void buscarYt(String str, String str2) {
            if (str == null || str2 == null || str2.length() == 0) {
                return;
            }
            new Thread(new b(str, str2)).start();
        }

        @JavascriptInterface
        public void campo(boolean z, int i) {
            Ponte.a.post(new c(z, i));
        }

        @JavascriptInterface
        public String cfgLer() {
            Ajustes.q(Ponte.c);
            return Ajustes.A();
        }

        @JavascriptInterface
        public String cfgMudar(String str, String str2) {
            Ajustes.q(Ponte.c);
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            return Ajustes.G(str, str2);
        }

        @JavascriptInterface
        public void editarHud() {
            Ponte.a.post(new g());
        }

        @JavascriptInterface
        public void enviar(String str) {
            enviar(str, "");
        }

        @JavascriptInterface
        public void enviar(String str, String str2) {
            Ponte.a.post(new a(str, str2));
        }

        @JavascriptInterface
        public void fechar() {
            Ponte.a.post(new e());
        }

        @JavascriptInterface
        public String idioma() {
            try {
                return Ponte.c == null ? "" : Ponte.c.getSharedPreferences("bc_idioma", 0).getString("idioma", "");
            } catch (Throwable unused) {
                return "";
            }
        }

        @JavascriptInterface
        public void mudarIdioma(String str) {
            if (Ponte.c != null) {
                if ("pt".equals(str) || "tr".equals(str) || "es".equals(str) || "en".equals(str) || "id".equals(str)) {
                    try {
                        Ponte.c.getSharedPreferences("bc_idioma", 0).edit().putString("idioma", str).apply();
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        @JavascriptInterface
        public void teclado(boolean z) {
            Ponte.a.post(new d(z));
        }

        @JavascriptInterface
        public boolean tecladoNativo() {
            return true;
        }
    }

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;

        public a(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Ponte.y.evaluateJavascript("window.bcMus&&bcMus('" + this.a + "'," + this.b + ")", null);
            } catch (Throwable unused) {
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Ponte.y.evaluateJavascript("window.bcMusVol&&bcMusVol(" + this.a + ")", null);
            } catch (Throwable unused) {
            }
        }
    }

    public class c implements ViewTreeObserver.OnGlobalLayoutListener {
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                Rect rect = new Rect();
                Ponte.o.getWindowVisibleDisplayFrame(rect);
                int i = rect.bottom;
                if (i <= 0) {
                    return;
                }
                if (i > Ponte.p) {
                    int unused = Ponte.p = rect.bottom;
                }
                int i2 = Ponte.p - rect.bottom;
                if (i2 != Ponte.q) {
                    int unused2 = Ponte.q = i2;
                    Log.i("BCUI", "teclado da tela: " + i2 + " px");
                    Ponte.I();
                }
            } catch (Throwable unused3) {
            }
        }
    }

    public class d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (!Ponte.aberta || Ponte.h >= 0) {
                return;
            }
            Log.w("BCUI", "o servidor não respondeu a ação: fechando " + Ponte.tela);
            Ponte.T();
        }
    }

    public class e implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (Ponte.i != null) {
                Log.w("BCUI", "a página não carregou a tempo: " + Ponte.i[0] + " volta pro clássico");
                String[] unused = Ponte.i = null;
                Ponte.l0();
            }
        }
    }

    public class f implements ValueCallback {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;

        public f(int i, int i2, String str) {
            this.a = i;
            this.b = i2;
            this.c = str;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            if (this.a == Ponte.k && Ponte.e != null) {
                if ("\"ok\"".equals(str)) {
                    if (Ponte.aberta || Ponte.h != this.b) {
                        return;
                    }
                    boolean unused = Ponte.aberta = true;
                    Ponte.e.setVisibility(0);
                    Ponte.e.bringToFront();
                    Ponte.V(true);
                    Ponte.X("(function(){window.BC_TECLADO_NATIVO=true;if(window.__bcTecl)return 1;window.__bcTecl=1;function ed(e){if(!e||!e.tagName)return false;var t=e.tagName;if(t==='TEXTAREA')return !e.readOnly&&!e.disabled;if(t==='INPUT'){var y=(e.type||'text').toLowerCase();return !e.readOnly&&!e.disabled&&['text','search','number','tel','email','url','password'].indexOf(y)>=0;}return !!e.isContentEditable;}function bx(e){try{var r=e.getBoundingClientRect();return Math.round(r.bottom*(window.devicePixelRatio||1));}catch(x){return -1;}}document.addEventListener('focusin',function(v){if(ed(v.target)&&window.BCBridge&&BCBridge.campo)BCBridge.campo(true,bx(v.target));},true);document.addEventListener('focusout',function(v){if(ed(v.target)&&window.BCBridge&&BCBridge.campo)setTimeout(function(){if(!ed(document.activeElement))BCBridge.campo(false,-1);},0);},true);return 1;})()");
                    Ponte.q0();
                    return;
                }
                Log.w("BCUI", "a tela " + this.c + " não abriu na página (" + str + "): vai no clássico");
                if (Ponte.h == this.b) {
                    int unused2 = Ponte.h = -1;
                    Ponte.k0(0, this.b, "sem_tela|" + this.c);
                }
                Ponte.T();
            }
        }
    }

    public class g extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (webView == Ponte.e) {
                Ponte.O();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            boolean zDidCrash = false;
            if (renderProcessGoneDetail != null) {
                try {
                    zDidCrash = renderProcessGoneDetail.didCrash();
                } catch (Throwable unused) {
                }
            }
            Ponte.f0(webView, zDidCrash);
            return true;
        }
    }

    public class h extends WebChromeClient {
        public final /* synthetic */ Activity a;

        public h(Activity activity) {
            this.a = activity;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Log.i("BCUI", "js: " + consoleMessage.message() + " (" + consoleMessage.sourceId() + ":" + consoleMessage.lineNumber() + ")");
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            try {
                try {
                    boolean z = false;
                    for (String str : permissionRequest.getResources()) {
                        if ("android.webkit.resource.AUDIO_CAPTURE".equals(str)) {
                            z = true;
                        }
                    }
                    if (!z) {
                        permissionRequest.deny();
                    } else if (this.a.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                        permissionRequest.grant(new String[]{"android.webkit.resource.AUDIO_CAPTURE"});
                    } else {
                        try {
                            this.a.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 2828);
                        } catch (Throwable unused) {
                        }
                        permissionRequest.deny();
                    }
                } catch (Throwable unused2) {
                    permissionRequest.deny();
                }
            } catch (Throwable unused3) {
            }
        }
    }

    public class i implements ComponentCallbacks2 {

        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                Ponte.m0("memória baixa (" + this.a + ")");
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Ponte.m0("memória acabando");
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            Ponte.a.post(new b());
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) {
            if (i == 10 || i == 15 || i == 80) {
                Ponte.a.post(new a(i));
            }
        }
    }

    public class j implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (Ponte.e != null) {
                Ponte.e.loadUrl("chrome://crash");
            }
        }
    }

    public class k implements ValueCallback {
        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            String str2;
            boolean unused = Ponte.g = "\"function\"".equals(str);
            if (Ponte.g) {
                str2 = "página pronta";
            } else {
                str2 = "página sem bcAbrir (" + str + ")";
            }
            Log.i("BCUI", str2);
            if (Ponte.g) {
                Ponte.X("(function(){window.BC_TECLADO_NATIVO=true;if(window.__bcTecl)return 1;window.__bcTecl=1;function ed(e){if(!e||!e.tagName)return false;var t=e.tagName;if(t==='TEXTAREA')return !e.readOnly&&!e.disabled;if(t==='INPUT'){var y=(e.type||'text').toLowerCase();return !e.readOnly&&!e.disabled&&['text','search','number','tel','email','url','password'].indexOf(y)>=0;}return !!e.isContentEditable;}function bx(e){try{var r=e.getBoundingClientRect();return Math.round(r.bottom*(window.devicePixelRatio||1));}catch(x){return -1;}}document.addEventListener('focusin',function(v){if(ed(v.target)&&window.BCBridge&&BCBridge.campo)BCBridge.campo(true,bx(v.target));},true);document.addEventListener('focusout',function(v){if(ed(v.target)&&window.BCBridge&&BCBridge.campo)setTimeout(function(){if(!ed(document.activeElement))BCBridge.campo(false,-1);},0);},true);return 1;})()");
            }
            if (!Ponte.g) {
                boolean unused2 = Ponte.f = true;
            }
            String[] strArr = Ponte.i;
            String[] unused3 = Ponte.i = null;
            Ponte.a.removeCallbacks(Ponte.s);
            if (strArr == null || Ponte.h < 0) {
                return;
            }
            if (Ponte.g) {
                Ponte.a(strArr[0], strArr[1]);
            } else {
                Ponte.l0();
            }
        }
    }

    public class l implements Runnable {
        public final /* synthetic */ Activity a;

        public l(Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.isFinishing()) {
                return;
            }
            n4.e(this.a);
            j4.d(this.a);
            com.blackcity.ui.g.K0(this.a);
            Ajustes.E(this.a);
            Seguranca.k(this.a);
        }
    }

    public static void H(Activity activity) {
        if (Lancador.T() || x || activity == null) {
            return;
        }
        x = true;
        a.postDelayed(new l(activity), 6000L);
    }

    public static void I() {
        WebView webView = e;
        if (webView == null) {
            return;
        }
        float f2 = 0.0f;
        try {
            if (aberta && l && q > 0 && m > 0) {
                int[] iArr = new int[2];
                webView.getLocationOnScreen(iArr);
                int iRound = iArr[1] - Math.round(e.getTranslationY());
                int iRound2 = Math.round(e.getResources().getDisplayMetrics().density * 14.0f);
                int i2 = p - q;
                int iRound3 = iRound + Math.round(m * e.getScaleY()) + iRound2;
                if (iRound3 > i2) {
                    f2 = -(iRound3 - i2);
                }
            }
        } catch (Throwable unused) {
        }
        if (e.getTranslationY() != f2) {
            e.setTranslationY(f2);
        }
    }

    public static void J() {
        Activity activity = c;
        if (activity == null) {
            return;
        }
        try {
            int iS0 = s0();
            UI ui = ((SAMP) activity).ui;
            if (ui != null) {
                ui._chatSend("/bcui 6 " + iS0);
            }
            Log.i("BCUI", "avisou o servidor: /bcui 6 " + iS0);
            Seguranca.l();
        } catch (Throwable th) {
            Log.e("BCUI", "anunciar", th);
        }
    }

    public static void K(String str) {
        try {
            Activity activity = c;
            if (activity != null) {
                Toast.makeText(activity, str, 1).show();
            }
        } catch (Throwable unused) {
        }
    }

    public static void L(boolean z, int i2) {
        String str;
        if (e == null || !aberta) {
            return;
        }
        l = z;
        m = i2;
        if (z) {
            try {
                Y();
                if (!e.hasFocus()) {
                    e.requestFocus();
                }
            } catch (Throwable th) {
                Log.w("BCUI", "teclado: campo " + th);
            }
        }
        a0(z);
        StringBuilder sb = new StringBuilder();
        sb.append("teclado: campo ");
        if (z) {
            str = "focado (base " + i2 + " px)";
        } else {
            str = "sem foco";
        }
        sb.append(str);
        Log.i("BCUI", sb.toString());
        I();
    }

    public static boolean M() {
        UI ui;
        try {
            SAMP samp = (SAMP) c;
            if (samp != null && (ui = samp.ui) != null && ui.getKeyboardState()) {
                return true;
            }
            Activity activity = c;
            View currentFocus = activity != null ? activity.getCurrentFocus() : null;
            if (currentFocus instanceof EditText) {
                return currentFocus.isShown();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean N() {
        try {
            if (!aberta) {
                Dialog dialog = d;
                if (dialog == null) {
                    return false;
                }
                if (!dialog.isVisible()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void O() {
        WebView webView = e;
        if (webView == null) {
            return;
        }
        webView.evaluateJavascript("typeof window.bcAbrir", new k());
    }

    public static void P(Activity activity) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                if (new File(activity.getExternalFilesDir(null), ".bc_depurar").exists()) {
                    WebView.setWebContentsDebuggingEnabled(true);
                }
            } catch (Throwable unused) {
            }
            WebView webView = new WebView(activity);
            webView.setBackgroundColor(0);
            webView.setFocusable(false);
            webView.setFocusableInTouchMode(false);
            webView.setVerticalScrollBarEnabled(false);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setOverScrollMode(2);
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setAllowFileAccess(true);
            settings.setAllowFileAccessFromFileURLs(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setCacheMode(2);
            settings.setTextZoom(100);
            webView.addJavascriptInterface(new Js(), "BCBridge");
            webView.setWebViewClient(new g());
            try {
                webView.setRendererPriorityPolicy(2, true);
            } catch (Throwable unused2) {
            }
            t0(activity);
            webView.setWebChromeClient(new h(activity));
            webView.setVisibility(8);
            activity.addContentView(webView, new ViewGroup.LayoutParams(-1, -1));
            d6.c(webView);
            e = webView;
            String strR = R(activity);
            Log.i("BCUI", "WebView criada em " + (SystemClock.uptimeMillis() - jUptimeMillis) + " ms; carregando " + strR);
            webView.loadUrl(strR);
        } catch (Throwable th) {
            f = true;
            e = null;
            Log.e("BCUI", "a WebView não abriu: fica tudo no diálogo clássico", th);
        }
    }

    public static void Q(WebView webView) {
        if (webView == null) {
            webView = e;
        }
        if (webView == e) {
            e = null;
            g = false;
            aberta = false;
        }
        if (webView == null) {
            return;
        }
        try {
            ViewGroup viewGroup = (ViewGroup) webView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
        } catch (Throwable unused) {
        }
        try {
            webView.destroy();
        } catch (Throwable unused2) {
        }
    }

    public static String R(Activity activity) {
        return "file:///android_asset/bcui/index.html";
    }

    public static void S(String str, String str2) {
        int i2;
        if (!aberta || d == null || (i2 = h) < 0) {
            return;
        }
        h = -1;
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("|");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        k0(1, i2, sb.toString());
        Handler handler = a;
        Runnable runnable = r;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 4000L);
    }

    public static void T() {
        a.removeCallbacks(r);
        aberta = false;
        h = -1;
        V(false);
        if (e != null) {
            X("window.bcFechar&&window.bcFechar()");
            e.setVisibility(8);
        }
    }

    public static void U() {
        if (aberta) {
            int i2 = h;
            if (i2 < 0 || d == null) {
                j = SystemClock.uptimeMillis();
            } else {
                h = -1;
                k0(0, i2, "fechar|");
            }
            T();
        }
    }

    public static void V(boolean z) {
        if (e == null) {
            return;
        }
        if (!z) {
            try {
                if (l) {
                    a0(false);
                }
                l = false;
                m = -1;
                e.setTranslationY(0.0f);
            } catch (Throwable th) {
                Log.w("BCUI", "teclado: focavel " + th);
                return;
            }
        }
        e.setFocusable(z);
        e.setFocusableInTouchMode(z);
        if (z) {
            return;
        }
        e.clearFocus();
    }

    public static void W(boolean z) {
        if (z) {
            return;
        }
        TecladoMouse.a0("a janela perdeu o foco");
    }

    public static void X(String str) {
        WebView webView = e;
        if (webView != null) {
            webView.evaluateJavascript(str, null);
        }
    }

    public static void Y() {
        if (c != null) {
            PopupWindow popupWindow = n;
            if (popupWindow == null || !popupWindow.isShowing()) {
                try {
                    if (n == null) {
                        o = new View(c);
                        PopupWindow popupWindow2 = new PopupWindow(c);
                        popupWindow2.setContentView(o);
                        popupWindow2.setBackgroundDrawable(new ColorDrawable(0));
                        popupWindow2.setWidth(0);
                        popupWindow2.setHeight(-1);
                        popupWindow2.setSoftInputMode(16);
                        popupWindow2.setInputMethodMode(1);
                        popupWindow2.setFocusable(false);
                        popupWindow2.setTouchable(false);
                        popupWindow2.setOutsideTouchable(false);
                        o.getViewTreeObserver().addOnGlobalLayoutListener(new c());
                        n = popupWindow2;
                    }
                    View decorView = c.getWindow().getDecorView();
                    if (decorView.getWindowToken() != null) {
                        n.showAtLocation(decorView, 0, 0, 0);
                    }
                } catch (Throwable th) {
                    Log.w("BCUI", "teclado: medidor " + th);
                }
            }
        }
    }

    public static boolean Z(Dialog dialog, Activity activity, int i2, String str, String str2) {
        String strW0;
        if (Posicoes.handle(activity, i2, str, str2)) {
            return true;
        }
        boolean zHandle = MapaPanel.handle(dialog, activity, i2, str, str2);
        if (EditorPanel.handle(dialog, activity, i2, str, str2) || zHandle) {
            return true;
        }
        if (HudPanel.matches(i2, str, str2)) {
            HudPanel.open(activity);
            return true;
        }
        try {
            d = dialog;
            if (c == null) {
                c = activity;
            }
            if (str == null || (!str.contains("Login") && !str.contains("Cadastro") && !str.contains("reservado"))) {
                H(activity);
            }
            if (str == null || !"BCUI".equals(str.trim())) {
                if (aberta) {
                    T();
                }
                if (str != null && (str.contains("Login") || str.contains("Cadastro"))) {
                    J();
                    if ((i2 == 9500 || i2 == 9501) && CofreConta.trusted(activity) && (strW0 = Lancador.w0(str)) != null && dialog != null) {
                        dialog.sendDialogResponse(1, i2, -1, strW0.getBytes(b));
                        Log.i("BCUI", "login respondido com a senha do lançador");
                        return true;
                    }
                }
                return false;
            }
            String strTrim = "";
            String str3 = str2 == null ? "" : str2;
            int iIndexOf = str3.indexOf(124);
            String strTrim2 = (iIndexOf < 0 ? str3 : str3.substring(0, iIndexOf)).trim();
            if (iIndexOf >= 0) {
                strTrim = str3.substring(iIndexOf + 1).trim();
            }
            if (strTrim.isEmpty()) {
                strTrim = "{}";
            }
            if (!strTrim2.equals("fechar") && !strTrim2.equals("preparar") && !strTrim2.equals("recarregar")) {
                if (dialog != null && dialog.isVisible()) {
                    dialog.Hide();
                }
                if (j != 0 && SystemClock.uptimeMillis() - j < 2500 && strTrim2.equals(tela)) {
                    j = 0L;
                    k0(0, i2, "fechar|");
                    return true;
                }
                j = 0L;
                h = i2;
                tela = strTrim2;
                Handler handler = a;
                handler.removeCallbacks(r);
                h0(activity);
                if (!f && e != null) {
                    if (g) {
                        a(strTrim2, strTrim);
                        return true;
                    }
                    i = new String[]{strTrim2, strTrim};
                    Runnable runnable = s;
                    handler.removeCallbacks(runnable);
                    handler.postDelayed(runnable, 8000L);
                    return true;
                }
                l0();
                return true;
            }
            if (strTrim2.equals("fechar")) {
                T();
            } else if (strTrim2.equals("preparar")) {
                h0(activity);
                j4.g();
                com.blackcity.ui.g.j1();
                Ajustes.K();
            } else {
                j0();
            }
            k0(0, i2, "ok|" + strTrim2);
            return true;
        } catch (Throwable th) {
            Log.e("BCUI", "mostrar", th);
            return false;
        }
    }

    public static void a(String str, String str2) {
        WebView webView = e;
        if (webView == null) {
            l0();
            return;
        }
        int i2 = k + 1;
        k = i2;
        webView.evaluateJavascript("(function(t,j){var d;try{d=JSON.parse(j);}catch(e){console.log('BCUI json ruim em '+t+': '+e);return 'json';}if(!window.bcAbrir)return 'sem_bcAbrir';var r=window.bcAbrir(t,d);if(r===false||!(document.getElementById('cena-'+t)||document.querySelector('[data-tela=\"'+t+'\"]')))return 'sem_tela';return 'ok';})(" + i0(str) + "," + i0(str2) + ")", new f(i2, h, str));
    }

    public static void a0(boolean z) {
        Activity activity = c;
        if (activity == null || e == null) {
            return;
        }
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            if (inputMethodManager == null) {
                return;
            }
            if (z) {
                inputMethodManager.showSoftInput(e, 1);
            } else {
                inputMethodManager.hideSoftInputFromWindow(e.getWindowToken(), 0);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "teclado: " + th);
        }
    }

    public static boolean b0(MotionEvent motionEvent) {
        try {
            return TecladoMouse.T(motionEvent);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void c0(String str, int i2) {
        if (y == null) {
            return;
        }
        a.post(new a(str != null ? str.replace("'", "").replace("\\", "") : "", i2));
    }

    public static void d0(int i2) {
        if (y == null) {
            return;
        }
        a.post(new b(i2));
    }

    public static void e0(KeyEvent keyEvent) {
        TecladoMouse.U(keyEvent);
    }

    public static void f0(WebView webView, boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (t == 0 || jUptimeMillis - v > 600000) {
            t = 0;
            u = 0;
            v = jUptimeMillis;
        }
        t++;
        StringBuilder sb = new StringBuilder();
        sb.append("a página da BCUI perdeu o processo (");
        sb.append(z ? "caiu" : "morto por falta de memória");
        sb.append(", ");
        sb.append(t);
        sb.append("ª vez em 10 min, tela \"");
        sb.append(tela);
        sb.append("\" ");
        sb.append(aberta ? "aberta" : "escondida");
        sb.append("): o jogo segue");
        Log.w("BCUI", sb.toString());
        boolean z2 = aberta || i != null || h >= 0;
        String str = tela;
        Q(webView);
        if (z2) {
            a.removeCallbacks(s);
            i = null;
            int i2 = h;
            if (i2 >= 0) {
                h = -1;
                k0(0, i2, "fechar|");
            }
            K("A tela fechou pra liberar memória do celular. Pode abrir de novo.");
        }
        if (z2) {
            u++;
        }
        if (u >= 4) {
            f = true;
            Log.w("BCUI", "a página morreu " + u + " vezes com tela aberta: fica no diálogo clássico nesta sessão");
        }
        Log.i("BCUI", "página descartada (tela " + str + "); nasce outra na próxima tela");
    }

    public static void g0(int i2, int[] iArr) {
        if (i2 == 2828) {
            boolean z = false;
            if (iArr != null) {
                try {
                    if (iArr.length > 0 && iArr[0] == 0) {
                        z = true;
                    }
                } catch (Throwable unused) {
                    return;
                }
            }
            Voz.z(z);
        }
    }

    public static void h0(Activity activity) {
        if (e != null || f || activity == null) {
            return;
        }
        P(activity);
    }

    public static String i0(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        sb.append('\"');
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == 8232) {
                sb.append("\\u2028");
            } else if (cCharAt == 8233) {
                sb.append("\\u2029");
            } else if (cCharAt < ' ') {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static void j0() {
        if (e == null || c == null) {
            return;
        }
        T();
        g = false;
        f = false;
        String strR = R(c);
        Log.i("BCUI", "recarregando " + strR);
        e.loadUrl(strR);
    }

    public static void k0(int i2, int i3, String str) {
        if (d == null || i3 < 0) {
            return;
        }
        byte[] bytes = str.getBytes(b);
        if (bytes.length > 240) {
            byte[] bArr = new byte[240];
            System.arraycopy(bytes, 0, bArr, 0, 240);
            bytes = bArr;
        }
        d.sendDialogResponse(i2, i3, -1, bytes);
    }

    public static void l0() {
        int i2 = h;
        if (i2 < 0) {
            return;
        }
        h = -1;
        k0(0, i2, "sem_pagina|");
        T();
    }

    public static void m0(String str) {
        if (e == null || aberta || i != null || h >= 0) {
            return;
        }
        Log.w("BCUI", str + ": a página escondida sai pra o jogo não fechar (nasce de novo na próxima tela)");
        Q(e);
    }

    public static boolean n0(KeyEvent keyEvent) {
        Activity activity;
        UI ui;
        if (keyEvent == null) {
            return false;
        }
        try {
            if (com.blackcity.ui.l.a()) {
                return com.blackcity.ui.l.u(keyEvent);
            }
            int keyCode = keyEvent.getKeyCode();
            if (aberta) {
                if (l && e != null) {
                    return o0(keyEvent);
                }
                if (keyCode != 24 && keyCode != 25 && keyCode != 164) {
                    if ((keyCode == 111 || keyCode == 4) && keyEvent.getAction() == 1) {
                        U();
                    }
                    return true;
                }
                return false;
            }
            if (TecladoMouse.c0(keyEvent) || nk.k(keyEvent) || com.blackcity.ui.h.y(keyEvent) || p0(keyEvent) || TecladoMouse.M(keyEvent)) {
                return true;
            }
            if ((keyCode != 111 && keyCode != 4) || M()) {
                return false;
            }
            if (keyEvent.getAction() == 1 && HudEditor.f0()) {
                return true;
            }
            Dialog dialog = d;
            if (dialog != null && dialog.isVisible()) {
                return false;
            }
            if (keyEvent.getAction() == 1 && (activity = c) != null && (ui = ((SAMP) activity).ui) != null) {
                ui._chatSend("/hud menu");
            }
            return true;
        } catch (Throwable th) {
            Log.e("BCUI", "tecla", th);
            return false;
        }
    }

    public static boolean o0(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 24 || keyCode == 25 || keyCode == 164) {
            return false;
        }
        if (keyCode == 111 || keyCode == 4) {
            if (keyEvent.getAction() == 1) {
                X("(function(){var a=document.activeElement;if(a&&a.blur)a.blur();})()");
                L(false, -1);
            }
            return true;
        }
        try {
            if (!e.hasFocus()) {
                e.requestFocus();
            }
            e.dispatchKeyEvent(keyEvent);
        } catch (Throwable th) {
            Log.w("BCUI", "teclado: tecla " + th);
        }
        return true;
    }

    public static boolean p0(KeyEvent keyEvent) {
        SAMP samp;
        UI ui;
        int keyCode = keyEvent.getKeyCode();
        int i2 = 9;
        if (keyCode == 9) {
            i2 = 7;
        } else if (keyCode == 35) {
            i2 = 10;
        } else if (keyCode != 42) {
            if (keyCode == 53) {
                i2 = 8;
            } else if (keyCode == 138) {
                i2 = 11;
            } else {
                if (keyCode != 57 && keyCode != 58) {
                    return false;
                }
                i2 = 3;
            }
        }
        try {
            if (c != null && !Ajustes.M() && (ui = (samp = (SAMP) c).ui) != null && !ui.getKeyboardState() && !samp.ui.getDialogState()) {
                if (keyEvent.getAction() != 0 || keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                samp.ui._sendButtonPanelKey(i2);
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void q0() {
        try {
            File file = new File(c.getExternalFilesDir(null), ".bc_teste_renderer");
            if (file.isFile() && file.delete()) {
                Log.w("BCUI", "TESTE: derrubando o renderer da página em 3 s");
                a.postDelayed(new j(), 3000L);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean r0(MotionEvent motionEvent) {
        try {
            return TecladoMouse.e0(motionEvent);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int s0() {
        try {
            return c.getPackageManager().getPackageInfo(c.getPackageName(), 0).versionCode;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void t0(Activity activity) {
        if (w || activity == null) {
            return;
        }
        w = true;
        try {
            activity.getApplication().registerComponentCallbacks(new i());
        } catch (Throwable th) {
            Log.w("BCUI", "vigiar memória: " + th);
        }
    }
}
