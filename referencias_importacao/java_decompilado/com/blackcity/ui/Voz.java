package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.Locale;
import org.schabi.newpipe.extractor.stream.Stream;

/* loaded from: classes.dex */
public abstract class Voz {
    public static Activity b;
    public static WebView c;
    public static boolean d;
    public static boolean e;
    public static boolean i;
    public static boolean j;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static String f = "";
    public static String g = "";
    public static int h = 0;
    public static volatile float k = 1.0f;
    public static int l = 0;
    public static volatile long m = 0;

    public static final class Bridge {

        public class a implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public a(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str;
                try {
                    String str2 = this.a;
                    if (str2 == null || str2.isEmpty()) {
                        str = "Voz: " + this.b;
                    } else {
                        str = this.a;
                    }
                    com.blackcity.ui.g.n0(str);
                } catch (Throwable unused) {
                }
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ boolean a;

            public b(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.blackcity.ui.g.r1(this.a);
                } catch (Throwable unused) {
                }
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ boolean a;

            public c(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.blackcity.ui.g.t1(this.a);
                } catch (Throwable unused) {
                }
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ String a;

            public d(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.blackcity.ui.g.u1(this.a);
                } catch (Throwable unused) {
                }
            }
        }

        @JavascriptInterface
        public void erro(String str, String str2) {
            Log.i("BCVoz", "erro da voz: " + str + " (" + str2 + ")");
            if (System.currentTimeMillis() < Voz.m) {
                return;
            }
            Voz.a.post(new a(str2, str));
            if ("sem_mic".equals(str) || "mic_bloqueado".equals(str)) {
                Voz.D();
            }
        }

        @JavascriptInterface
        public void estado(boolean z) {
            Log.i("BCVoz", "estado mic aberto=" + z);
            Voz.a.post(new b(z));
            if (z) {
                Voz.o(0);
            }
        }

        @JavascriptInterface
        public void falando(boolean z) {
            Log.i("BCVoz", "voice-activity falando=" + z);
            Voz.a.post(new c(z));
        }

        @JavascriptInterface
        public void sala(String str) {
            Voz.a.post(new d(str));
        }
    }

    public class a implements Runnable {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.blackcity.ui.g.s1(this.a);
                if (this.a) {
                    Voz.t();
                } else {
                    Log.w("BCVoz", "sem direito a voz (nivel<3 ou sem token): botao escondido");
                }
            } catch (Throwable th) {
                Log.e("BCVoz", "credenciais erro", th);
            }
        }
    }

    public class b extends WebView {
        public b(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }
    }

    public class c extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            boolean unused = Voz.e = true;
            Log.i("BCVoz", "pagina TERMINOU de carregar (bcVoz pronto)");
            if (Voz.i) {
                Voz.u("window.bcVoz&&window.bcVoz.modo('ptt')");
            }
            Voz.u(Voz.v());
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Log.i("BCVoz", "pagina COMECOU a carregar");
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("ERRO ao carregar: ");
                sb.append(webResourceError.getErrorCode());
                sb.append(Stream.ID_UNKNOWN);
                sb.append((Object) webResourceError.getDescription());
                sb.append(" url=");
                sb.append(webResourceRequest != null ? webResourceRequest.getUrl() : "?");
                Log.e("BCVoz", sb.toString());
            } catch (Throwable unused) {
            }
        }
    }

    public class d extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Log.i("BCVoz", "js: " + consoleMessage.message() + " (" + consoleMessage.sourceId() + ":" + consoleMessage.lineNumber() + ")");
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            try {
                boolean z = false;
                for (String str : permissionRequest.getResources()) {
                    if ("android.webkit.resource.AUDIO_CAPTURE".equals(str)) {
                        z = true;
                    }
                }
                Log.i("BCVoz", "onPermissionRequest audio=" + z);
                if (!z) {
                    permissionRequest.deny();
                    return;
                }
                if (Voz.b.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                    Log.i("BCVoz", "concedendo microfone a WebView");
                    permissionRequest.grant(new String[]{"android.webkit.resource.AUDIO_CAPTURE"});
                } else {
                    Log.w("BCVoz", "RECORD_AUDIO ainda NAO concedida -> pedindo ao jogador e negando este pedido");
                    try {
                        Voz.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 2828);
                    } catch (Throwable unused) {
                    }
                    permissionRequest.deny();
                }
            } catch (Throwable th) {
                Log.e("BCVoz", "onPermissionRequest erro", th);
                try {
                    permissionRequest.deny();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public class e implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (Voz.c == null || Voz.f.isEmpty()) {
                    return;
                }
                Voz.B();
            } catch (Throwable unused) {
            }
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
                if (Voz.c != null) {
                    Voz.c.evaluateJavascript(this.a, null);
                } else {
                    Log.w("BCVoz", "js(): wv==null, ignorado: " + this.a);
                }
            } catch (Throwable th) {
                Log.e("BCVoz", "js erro", th);
            }
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ int a;

        public g(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            try {
                Iterator<AudioRecordingConfiguration> it = ((AudioManager) Voz.b.getSystemService("audio")).getActiveRecordingConfigurations().iterator();
                boolean z = false;
                boolean z2 = false;
                while (it.hasNext()) {
                    if (it.next().isClientSilenced()) {
                        z2 = true;
                    }
                    z = true;
                }
                Log.i("BCVoz", "mic do sistema: gravando=" + z + " silenciado=" + z2 + " (tentativa " + this.a + ")");
                if (z2) {
                    Voz.m();
                    long unused = Voz.m = System.currentTimeMillis() + 12000;
                    com.blackcity.ui.g.n0("Microfone BLOQUEADO pelo Android: puxe as configurações rápidas e ligue o \"Acesso ao microfone\"");
                } else {
                    if (z || (i = this.a) >= 3) {
                        return;
                    }
                    Voz.o(i + 1);
                }
            } catch (Throwable th) {
                Log.w("BCVoz", "conferir mic", th);
            }
        }
    }

    public class h implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.blackcity.ui.g.n0("Microfone BLOQUEADO pelo Android: puxe as configurações rápidas e ligue o \"Acesso ao microfone\"");
                } catch (Throwable unused) {
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            AudioRecord audioRecord;
            boolean z;
            AudioRecord audioRecord2 = null;
            try {
                try {
                    audioRecord = new AudioRecord(1, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 6400));
                    try {
                        z = true;
                    } catch (Throwable th) {
                        th = th;
                        audioRecord2 = audioRecord;
                        try {
                            Log.w("BCVoz", "sonda do mic", th);
                            if (audioRecord2 != null) {
                                try {
                                    audioRecord2.stop();
                                } catch (Throwable unused) {
                                }
                                audioRecord2.release();
                            }
                            return;
                        } catch (Throwable th2) {
                            if (audioRecord2 != null) {
                                try {
                                    audioRecord2.stop();
                                } catch (Throwable unused2) {
                                }
                                try {
                                    audioRecord2.release();
                                } catch (Throwable unused3) {
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable unused4) {
                    return;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (audioRecord.getState() != 1) {
                Log.i("BCVoz", "sonda do mic: AudioRecord não abriu");
                try {
                    audioRecord.stop();
                } catch (Throwable unused5) {
                }
                try {
                    audioRecord.release();
                    return;
                } catch (Throwable unused6) {
                    return;
                }
            }
            audioRecord.startRecording();
            audioRecord.read(new short[1600], 0, 1600);
            Thread.sleep(200L);
            AudioRecordingConfiguration activeRecordingConfiguration = audioRecord.getActiveRecordingConfiguration();
            boolean z2 = activeRecordingConfiguration != null && activeRecordingConfiguration.isClientSilenced();
            StringBuilder sb = new StringBuilder();
            sb.append("sonda do mic: silenciado=");
            sb.append(z2);
            sb.append(" (config ");
            if (activeRecordingConfiguration == null) {
                z = false;
            }
            sb.append(z);
            sb.append(")");
            Log.i("BCVoz", sb.toString());
            if (z2) {
                Voz.m();
                long unused7 = Voz.m = System.currentTimeMillis() + 12000;
                Voz.a.post(new a());
            }
            try {
                audioRecord.stop();
            } catch (Throwable unused8) {
            }
            audioRecord.release();
        }
    }

    public static int A(int i2) {
        Activity activity = b;
        return Math.max(1, Math.round(i2 * (activity != null ? activity.getResources().getDisplayMetrics().density : 2.0f)));
    }

    public static void B() {
        String str;
        if (c == null || f.isEmpty()) {
            return;
        }
        String str2 = "voz.html";
        try {
            File file = new File(b.getExternalFilesDir(null), ".bc_voz_pagina");
            if (file.isFile() && file.length() < 64) {
                byte[] bArr = new byte[(int) file.length()];
                FileInputStream fileInputStream = new FileInputStream(file);
                int i2 = fileInputStream.read(bArr);
                fileInputStream.close();
                String strTrim = new String(bArr, 0, Math.max(0, i2), Key.STRING_CHARSET_NAME).trim();
                if (strTrim.matches("[A-Za-z0-9_.-]{1,40}\\.html")) {
                    try {
                        Log.i("BCVoz", "página de voz de TESTE: " + strTrim);
                    } catch (Throwable unused) {
                    }
                    str2 = strTrim;
                }
            }
        } catch (Throwable unused2) {
        }
        StringBuilder sb = new StringBuilder();
        sb.append("https://blackcity.shop/voz/");
        sb.append(str2);
        sb.append("?hud=1&room=cidade&token=");
        sb.append(Uri.encode(f));
        if (g.isEmpty()) {
            str = "";
        } else {
            str = "&nick=" + Uri.encode(g);
        }
        sb.append(str);
        String string = sb.toString();
        try {
            e = false;
            c.loadUrl(string);
            Log.i("BCVoz", "loadUrl voz.html (room=cidade, nick=" + g + ")");
        } catch (Throwable th) {
            Log.e("BCVoz", "loadUrl erro", th);
        }
    }

    public static void C() {
        a.post(new e());
    }

    public static void D() {
        Activity activity;
        if (Build.VERSION.SDK_INT < 31 || (activity = b) == null || l >= 3 || activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            return;
        }
        new Thread(new h(), "bc-sonda-mic").start();
    }

    public static boolean E() {
        return j;
    }

    public static void F(float f2) {
        k = Math.max(0.0f, Math.min(1.0f, f2));
        Log.i("BCVoz", "volume das vozes " + Math.round(k * 100.0f) + "%");
        if (c == null || !e) {
            return;
        }
        u(v());
    }

    public static /* synthetic */ int m() {
        int i2 = l;
        l = i2 + 1;
        return i2;
    }

    public static void n() {
        StringBuilder sb = new StringBuilder();
        sb.append("alternar() [wv=");
        sb.append(c != null);
        sb.append(" carregou=");
        sb.append(e);
        sb.append("]");
        Log.i("BCVoz", sb.toString());
        if (c != null) {
            u("window.bcVoz&&window.bcVoz.alternar()");
        } else {
            t();
            Log.w("BCVoz", "alternar: WebView nao existia, criei agora (toque de novo)");
        }
    }

    public static void o(int i2) {
        if (Build.VERSION.SDK_INT < 31 || b == null || l >= 3) {
            return;
        }
        a.postDelayed(new g(i2), 1500L);
    }

    public static void p(String str, int i2, String str2) {
        if (str == null) {
            str = "";
        }
        f = str;
        h = i2;
        if (str2 == null) {
            str2 = "";
        }
        g = str2;
        int iY = y(str);
        boolean z = (iY >= 0 ? iY : h) >= 3 && !f.isEmpty();
        j = z;
        if (Ajustes.P("microfone") == 1) {
            i = true;
        }
        Log.i("BCVoz", "credenciais: nivel=" + h + " nivelToken=" + iY + " token.len=" + f.length() + " pode=" + z);
        a.post(new a(z));
    }

    public static boolean q() {
        return i;
    }

    public static void r() {
        Log.i("BCVoz", "pttUp");
        if (i) {
            u("window.bcVoz&&window.bcVoz.pttUp()");
        }
    }

    public static void s() {
        Log.i("BCVoz", "pttDown");
        if (i) {
            u("window.bcVoz&&window.bcVoz.pttDown()");
        }
    }

    public static void t() {
        if (c != null) {
            Log.i("BCVoz", "garantirWeb: WebView ja existe");
            return;
        }
        if (b == null) {
            Log.e("BCVoz", "garantirWeb: act==null!");
            return;
        }
        if (f.isEmpty()) {
            Log.w("BCVoz", "garantirWeb: token vazio, nao carrega");
            return;
        }
        try {
            Log.i("BCVoz", "garantirWeb: criando WebView de fundo...");
            b bVar = new b(b);
            bVar.setFocusable(false);
            bVar.setFocusableInTouchMode(false);
            WebSettings settings = bVar.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setAllowFileAccess(true);
            try {
                if (new File(b.getExternalFilesDir(null), ".bc_depurar").exists()) {
                    WebView.setWebContentsDebuggingEnabled(true);
                }
            } catch (Throwable unused) {
            }
            bVar.setWebViewClient(new c());
            bVar.setWebChromeClient(new d());
            bVar.addJavascriptInterface(new Bridge(), "BCVozNative");
            b.addContentView(bVar, new ViewGroup.LayoutParams(A(140), A(140)));
            bVar.setAlpha(0.012f);
            try {
                bVar.setRendererPriorityPolicy(2, false);
            } catch (Throwable unused2) {
            }
            c = bVar;
            Log.i("BCVoz", "WebView criada; carregando voz.html");
            B();
        } catch (Throwable th) {
            Log.e("BCVoz", "garantirWeb FALHOU", th);
        }
    }

    public static void u(String str) {
        a.post(new f(str));
    }

    public static String v() {
        return "(function(v){window.__bcVolVoz=v;function ap(a){try{a.volume=window.__bcVolVoz;}catch(e){}}function todas(){try{if(typeof audioEls==='object'&&audioEls)for(var k in audioEls)ap(audioEls[k]);}catch(e){}}if(!window.__bcVolGancho){window.__bcVolGancho=1;try{var d=Object.getOwnPropertyDescriptor(HTMLMediaElement.prototype,'srcObject');if(d&&d.set)Object.defineProperty(HTMLMediaElement.prototype,'srcObject',{configurable:true,enumerable:d.enumerable,get:d.get,set:function(x){d.set.call(this,x);ap(this);}});}catch(e){}setInterval(todas,3000);}todas();return 1;})(" + String.format(Locale.ROOT, "%.3f", Float.valueOf(k)) + ")";
    }

    public static void w(Activity activity) {
        if (d || activity == null) {
            return;
        }
        b = activity;
        d = true;
        Log.i("BCVoz", "Voz.ligar OK (act=" + activity.getClass().getSimpleName() + ")");
    }

    public static void x(boolean z) {
        i = z;
        StringBuilder sb = new StringBuilder();
        sb.append("modo=");
        sb.append(z ? "ptt" : "aberto");
        Log.i("BCVoz", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("window.bcVoz&&window.bcVoz.modo('");
        sb2.append(z ? "ptt" : "open");
        sb2.append("')");
        u(sb2.toString());
    }

    public static int y(String str) {
        try {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length >= 4) {
                return Integer.parseInt(strArrSplit[2]);
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static void z(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("permissao do microfone: ");
        sb.append(z ? "CONCEDIDA (recarregando a voz)" : "negada");
        Log.i("BCVoz", sb.toString());
        if (z) {
            C();
        }
    }
}
