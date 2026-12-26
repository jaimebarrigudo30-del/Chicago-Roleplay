package com.blackcity.ui;

import android.app.Activity;
import android.app.Presentation;
import android.graphics.SurfaceTexture;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.Surface;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.view.ViewCompat;
import androidx.webkit.ProxyConfig;
import bc.m6;
import com.sampmobilerp.game.SAMP;
import com.sampmobilerp.game.ui.UI;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
abstract class TelaoMundo {
    public static int A = 0;
    public static int B = 0;
    public static int C = 0;
    public static FloatBuffer D = null;
    public static SurfaceTexture F = null;
    public static Surface G = null;
    public static MediaPlayer H = null;
    public static boolean I = false;
    public static boolean J = false;
    public static boolean K = false;
    public static int L = 16;
    public static int M = 9;
    public static int N = -1;
    public static boolean P = false;
    public static int Q = 0;
    public static int R = 0;
    public static int S = -1;
    public static long T = 0;
    public static long U = 0;
    public static VirtualDisplay W = null;
    public static Presentation X = null;
    public static WebView Y = null;
    public static volatile boolean Z = false;
    public static Activity a = null;
    public static volatile double a0 = 0.0d;
    public static HandlerThread b = null;
    public static long b0 = 0;
    public static Handler c = null;
    public static boolean c0 = false;
    public static boolean f = false;
    public static boolean g = false;
    public static boolean h = false;
    public static String i = "";
    public static boolean j = false;
    public static volatile boolean k = false;
    public static double l = 0.0d;
    public static long m = 0;
    public static int o = 0;
    public static float p = 0.0f;
    public static float q = 0.0f;
    public static float r = 0.0f;
    public static float s = 2.75f;
    public static EGL10 t;
    public static EGLDisplay u;
    public static EGLContext v;
    public static EGLSurface w;
    public static int x;
    public static int y;
    public static int z;
    public static final float[][] d = new float[4][];
    public static final String[] e = new String[8];
    public static float[] n = new float[0];
    public static final float[] E = new float[16];
    public static final int[] O = new int[3];
    public static final float[] V = new float[8];
    public static final Runnable d0 = new g();

    public static final class YtJs {

        public class a implements Runnable {
            public final /* synthetic */ double a;

            public a(double d) {
                this.a = d;
            }

            @Override // java.lang.Runnable
            public void run() {
                double unused = TelaoMundo.a0 = this.a;
                boolean unused2 = TelaoMundo.Z = true;
                long unused3 = TelaoMundo.b0 = 0L;
                TelaoMundo.r0(true);
                TelaoMundo.x0();
                Log.i("BCUI", "telão YouTube: pronto (" + ((int) this.a) + " s)");
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ int a;

            public b(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = "embed " + this.a;
                int i = this.a;
                TelaoMundo.X(str, i == 153 || i == 2 || i == 5);
            }
        }

        @JavascriptInterface
        public void erro(int i) {
            Log.w("BCUI", "telão YouTube: onError " + i);
            if ((i == 101 || i == 150 || i == 153 || i == 100 || i == 2 || i == 5) && TelaoMundo.c != null) {
                TelaoMundo.c.post(new b(i));
            }
        }

        @JavascriptInterface
        public void pronto(double d) {
            if (TelaoMundo.c == null) {
                return;
            }
            TelaoMundo.c.post(new a(d));
        }
    }

    public class a extends WebViewClient {

        /* renamed from: com.blackcity.ui.TelaoMundo$a$a, reason: collision with other inner class name */
        public class RunnableC0013a implements Runnable {
            public RunnableC0013a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TelaoMundo.l0("o processo do YouTube caiu");
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            try {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                webView.destroy();
            } catch (Throwable unused) {
            }
            if (webView == TelaoMundo.Y) {
                WebView unused2 = TelaoMundo.Y = null;
            }
            if (TelaoMundo.c == null) {
                return true;
            }
            TelaoMundo.c.post(new RunnableC0013a());
            return true;
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            TelaoMundo.l0("Presentation falhou");
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = TelaoMundo.Y;
            if (webView != null) {
                try {
                    webView.loadUrl(this.a);
                } catch (Throwable unused) {
                }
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
            WebView webView = TelaoMundo.Y;
            if (webView != null) {
                try {
                    webView.evaluateJavascript(this.a, null);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ Activity a;

        public e(Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                UI ui = ((SAMP) this.a).ui;
                if (ui != null) {
                    ui._chatSend("/telao mundo 0");
                }
            } catch (Throwable th) {
                Log.w("BCUI", "telão: aviso ao servidor: " + th);
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ WebView a;
        public final /* synthetic */ Presentation b;

        public f(WebView webView, Presentation presentation) {
            this.a = webView;
            this.b = presentation;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebView webView = this.a;
                if (webView != null) {
                    webView.loadUrl("about:blank");
                    this.a.destroy();
                }
            } catch (Throwable unused) {
            }
            try {
                Presentation presentation = this.b;
                if (presentation != null) {
                    presentation.dismiss();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public class g implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (TelaoMundo.f) {
                try {
                    if (!TelaoMundo.P) {
                        int iNNomes = TelaoMundo.nNomes(TelaoMundo.O);
                        if (iNNomes < 0) {
                            TelaoMundo.f0("o motor não criou as texturas");
                            TelaoMundo.c0("falhou");
                            return;
                        }
                        if (iNNomes == 3) {
                            boolean zGlIsTexture = true;
                            for (int i : TelaoMundo.O) {
                                zGlIsTexture &= GLES20.glIsTexture(i);
                            }
                            if (!zGlIsTexture) {
                                TelaoMundo.f0("o contexto não enxerga as texturas do jogo (sem compartilhamento)");
                                TelaoMundo.c0("falhou");
                                return;
                            }
                            boolean unused = TelaoMundo.P = true;
                            Log.i("BCUI", "telão no mundo: texturas do motor " + TelaoMundo.O[0] + "/" + TelaoMundo.O[1] + "/" + TelaoMundo.O[2] + " compartilhadas");
                            GLES20.glBindFramebuffer(36160, TelaoMundo.z);
                            int[] iArr = TelaoMundo.O;
                            int length = iArr.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr[i2], 0);
                                GLES20.glViewport(0, 0, 1024, 512);
                                GLES20.glClearColor(0.02f, 0.02f, 0.05f, 1.0f);
                                GLES20.glClear(16384);
                            }
                            GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glFinish();
                            if (TelaoMundo.R == 0) {
                                TelaoMundo.nFrente(0);
                            }
                        }
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    int iNQuadros = TelaoMundo.nQuadros();
                    if (iNQuadros != TelaoMundo.S) {
                        int unused2 = TelaoMundo.S = iNQuadros;
                        long unused3 = TelaoMundo.T = jElapsedRealtime;
                    }
                    boolean z = jElapsedRealtime - TelaoMundo.T > 1200;
                    boolean z2 = TelaoMundo.d0() > 170.0f;
                    if (TelaoMundo.Y != null) {
                        if (TelaoMundo.Z) {
                            boolean z3 = (z == TelaoMundo.K && z2 == TelaoMundo.J) ? false : true;
                            if (z || z2) {
                                if (z3) {
                                    TelaoMundo.y0("bcPausa(true)");
                                }
                            } else if (z3) {
                                TelaoMundo.y0("bcPausa(false)");
                                TelaoMundo.r0(true);
                            }
                            boolean unused4 = TelaoMundo.K = z;
                            boolean unused5 = TelaoMundo.J = z2;
                            TelaoMundo.x0();
                            if (!z && !z2 && jElapsedRealtime - TelaoMundo.U > 5000) {
                                long unused6 = TelaoMundo.U = jElapsedRealtime;
                                TelaoMundo.r0(false);
                            }
                        } else if (TelaoMundo.b0 > 0 && jElapsedRealtime > TelaoMundo.b0) {
                            TelaoMundo.X("YouTube não ficou pronto a tempo", true);
                        }
                    } else if (TelaoMundo.H != null && TelaoMundo.I) {
                        if ((z || z2) && TelaoMundo.H.isPlaying()) {
                            TelaoMundo.H.pause();
                        } else if (!z && !z2 && !TelaoMundo.H.isPlaying()) {
                            TelaoMundo.r0(true);
                            TelaoMundo.H.start();
                        }
                        boolean unused7 = TelaoMundo.K = z;
                        boolean unused8 = TelaoMundo.J = z2;
                        TelaoMundo.x0();
                        if (!z && !z2 && jElapsedRealtime - TelaoMundo.U > 5000) {
                            long unused9 = TelaoMundo.U = jElapsedRealtime;
                            TelaoMundo.r0(false);
                        }
                    }
                } catch (Throwable th) {
                    Log.w("BCUI", "telão vigia: " + th);
                }
                TelaoMundo.c.postDelayed(this, 300L);
            }
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ float[] e;
        public final /* synthetic */ double f;
        public final /* synthetic */ long g;
        public final /* synthetic */ boolean h;

        public h(boolean z, int i, String str, boolean z2, float[] fArr, double d, long j, boolean z3) {
            this.a = z;
            this.b = i;
            this.c = str;
            this.d = z2;
            this.e = fArr;
            this.f = d;
            this.g = j;
            this.h = z3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.a || this.b <= 0 || (!this.c.startsWith(ProxyConfig.MATCH_HTTP) && !TelaoMundo.e0(this.c))) {
                TelaoMundo.c0("o servidor desligou");
            } else {
                boolean unused = TelaoMundo.k = this.d;
                TelaoMundo.o0(this.c, this.e, this.b, this.f, this.g, this.h);
            }
        }
    }

    public class i implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            boolean unused = TelaoMundo.h = false;
            TelaoMundo.c0("conexão nova");
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ Activity a;

        public j(Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                UI ui = ((SAMP) this.a).ui;
                if (ui != null) {
                    ui._chatSend("/telao mundo 0");
                }
            } catch (Throwable th) {
                Log.w("BCUI", "telão: aviso ao servidor: " + th);
            }
        }
    }

    public class k implements Runnable {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ int b;

        public k(Activity activity, int i) {
            this.a = activity;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                UI ui = ((SAMP) this.a).ui;
                if (ui != null) {
                    ui._chatSend("/telao vert " + this.b);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("telão: orientacao ");
                sb.append(this.b == 1 ? "EM PE (drama vertical)" : "deitado");
                sb.append(" avisada ao servidor");
                Log.i("BCUI", sb.toString());
            } catch (Throwable th) {
                Log.w("BCUI", "telão: aviso orientacao: " + th);
            }
        }
    }

    public class l implements SurfaceTexture.OnFrameAvailableListener {
        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            TelaoMundo.n0();
        }
    }

    public class m implements MediaPlayer.OnPreparedListener {
        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            if (mediaPlayer != TelaoMundo.H) {
                return;
            }
            boolean unused = TelaoMundo.I = true;
            if (mediaPlayer.getVideoWidth() > 0) {
                int unused2 = TelaoMundo.L = mediaPlayer.getVideoWidth();
                int unused3 = TelaoMundo.M = mediaPlayer.getVideoHeight();
            }
            TelaoMundo.p0();
            TelaoMundo.r0(true);
            long unused4 = TelaoMundo.U = SystemClock.elapsedRealtime();
            if (!TelaoMundo.J && !TelaoMundo.K) {
                mediaPlayer.start();
            }
            TelaoMundo.x0();
            Log.i("BCUI", "telão no mundo: tocando (" + TelaoMundo.L + "x" + TelaoMundo.M + ", " + (mediaPlayer.getDuration() / 1000) + " s)");
        }
    }

    public class n implements MediaPlayer.OnVideoSizeChangedListener {
        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            if (i <= 0 || i2 <= 0) {
                return;
            }
            int unused = TelaoMundo.L = i;
            int unused2 = TelaoMundo.M = i2;
            TelaoMundo.p0();
        }
    }

    public class o implements MediaPlayer.OnErrorListener {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TelaoMundo.f && TelaoMundo.H == null) {
                    TelaoMundo.v0();
                }
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            Log.w("BCUI", "telão no mundo: erro do player " + i + "/" + i2 + " (tenta de novo em 15 s)");
            if (mediaPlayer != TelaoMundo.H) {
                return true;
            }
            TelaoMundo.s0();
            TelaoMundo.c.postDelayed(new a(), 15000L);
            return true;
        }
    }

    public class p implements Runnable {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ Display b;
        public final /* synthetic */ String c;

        public p(Activity activity, Display display, String str) {
            this.a = activity;
            this.b = display;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            TelaoMundo.a0(this.a, this.b, this.c);
        }
    }

    public static long V() {
        long duration;
        long jElapsedRealtime = (long) ((l + ((SystemClock.elapsedRealtime() - m) / 1000.0d)) * 1000.0d);
        if (Y != null) {
            duration = (long) (a0 * 1000.0d);
        } else {
            MediaPlayer mediaPlayer = H;
            duration = mediaPlayer != null ? mediaPlayer.getDuration() : -1;
        }
        return duration > 0 ? jElapsedRealtime % duration : jElapsedRealtime;
    }

    public static void W() {
        if (h) {
            return;
        }
        h = true;
        Activity activity = a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new j(activity));
    }

    public static void X(String str, boolean z2) {
        if (!z2 || c0 || Y == null) {
            l0(str);
            return;
        }
        c0 = true;
        Z = false;
        b0 = SystemClock.elapsedRealtime() + 14000;
        String str2 = "https://blackcity.shop/blackcity/telao/yt.html?v=" + i + "&t=" + Math.max(0L, V() / 1000);
        Log.i("BCUI", "telão YouTube: " + str + " -> tentando a página hospedada " + str2);
        Activity activity = a;
        if (activity != null) {
            activity.runOnUiThread(new c(str2));
        }
    }

    public static Object Y(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (NoSuchFieldException unused) {
            } catch (Throwable unused2) {
                return null;
            }
        }
        return null;
    }

    public static boolean Z() {
        if (v != null) {
            return true;
        }
        EGLContext eGLContext = (EGLContext) Y(a, "eglContext");
        EGLDisplay eGLDisplay = (EGLDisplay) Y(a, "eglDisplay");
        EGLConfig eGLConfig = (EGLConfig) Y(a, "eglConfig");
        int[] iArr = (int[]) Y(a, "contextAttrs");
        if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT || eGLDisplay == null || eGLConfig == null) {
            return f0("sem o contexto EGL do jogo");
        }
        t = (EGL10) EGLContext.getEGL();
        u = eGLDisplay;
        int i2 = 2;
        if (iArr != null) {
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i4 >= iArr.length) {
                    break;
                }
                if (iArr[i3] == 12440) {
                    i2 = iArr[i4];
                }
                i3 += 2;
            }
        }
        int[] iArr2 = {12440, i2, 12344};
        int[] iArr3 = {12375, 16, 12374, 16, 12344};
        EGLContext eGLContextEglCreateContext = t.eglCreateContext(u, eGLConfig, eGLContext, iArr2);
        EGLSurface eGLSurfaceEglCreatePbufferSurface = (eGLContextEglCreateContext == null || eGLContextEglCreateContext == EGL10.EGL_NO_CONTEXT) ? null : t.eglCreatePbufferSurface(u, eGLConfig, iArr3);
        if (eGLSurfaceEglCreatePbufferSurface == null || eGLSurfaceEglCreatePbufferSurface == EGL10.EGL_NO_SURFACE) {
            if (eGLContextEglCreateContext != null && eGLContextEglCreateContext != EGL10.EGL_NO_CONTEXT) {
                t.eglDestroyContext(u, eGLContextEglCreateContext);
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr4 = new int[1];
            if (!t.eglChooseConfig(u, new int[]{12324, 8, 12323, 8, 12322, 8, 12339, 1, 12352, i2 >= 3 ? 64 : 4, 12344}, eGLConfigArr, 1, iArr4) || iArr4[0] < 1) {
                return f0("sem configuração EGL com pbuffer");
            }
            eGLContextEglCreateContext = t.eglCreateContext(u, eGLConfigArr[0], eGLContext, iArr2);
            if (eGLContextEglCreateContext == null || eGLContextEglCreateContext == EGL10.EGL_NO_CONTEXT) {
                return f0("eglCreateContext (pbuffer) falhou: 0x" + Integer.toHexString(t.eglGetError()));
            }
            eGLSurfaceEglCreatePbufferSurface = t.eglCreatePbufferSurface(u, eGLConfigArr[0], iArr3);
            if (eGLSurfaceEglCreatePbufferSurface == null || eGLSurfaceEglCreatePbufferSurface == EGL10.EGL_NO_SURFACE) {
                return f0("eglCreatePbufferSurface falhou: 0x" + Integer.toHexString(t.eglGetError()));
            }
        }
        if (!t.eglMakeCurrent(u, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
            return f0("eglMakeCurrent falhou: 0x" + Integer.toHexString(t.eglGetError()));
        }
        v = eGLContextEglCreateContext;
        w = eGLSurfaceEglCreatePbufferSurface;
        int[] iArr5 = new int[1];
        GLES20.glGenTextures(1, iArr5, 0);
        int i5 = iArr5[0];
        x = i5;
        GLES20.glBindTexture(36197, i5);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        GLES20.glGenFramebuffers(1, iArr5, 0);
        z = iArr5[0];
        int iM0 = m0("attribute vec2 p; uniform mat4 st; varying vec2 uv;\nvoid main() { gl_Position = vec4(p, 0.0, 1.0);\n  uv = (st * vec4(p.x * 0.5 + 0.5, 0.5 - p.y * 0.5, 0.0, 1.0)).xy; }", "#extension GL_OES_EGL_image_external : require\nprecision mediump float; uniform samplerExternalOES tex; varying vec2 uv;\nvoid main() { gl_FragColor = vec4(texture2D(tex, uv).rgb, 1.0); }");
        y = iM0;
        if (iM0 == 0) {
            return f0("o programa de cópia do vídeo não compilou");
        }
        A = GLES20.glGetAttribLocation(iM0, "p");
        B = GLES20.glGetUniformLocation(y, "st");
        C = GLES20.glGetUniformLocation(y, "tex");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        D = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}).position(0);
        SurfaceTexture surfaceTexture = new SurfaceTexture(x);
        F = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new l(), c);
        G = new Surface(F);
        Log.i("BCUI", "telão no mundo: contexto EGL compartilhado com o do jogo (GLES " + i2 + ")");
        return true;
    }

    public static void a0(Activity activity, Display display, String str) {
        try {
            Presentation presentation = new Presentation(activity, display);
            presentation.getWindow().addFlags(16777216);
            WebView webView = new WebView(presentation.getContext());
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            try {
                settings.setMixedContentMode(0);
            } catch (Throwable unused) {
            }
            webView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            webView.addJavascriptInterface(new YtJs(), "BCYT");
            webView.setWebChromeClient(new WebChromeClient());
            webView.setWebViewClient(new a());
            presentation.setContentView(webView, new ViewGroup.LayoutParams(1024, 576));
            presentation.show();
            X = presentation;
            Y = webView;
            webView.loadDataWithBaseURL("https://blackcity.shop/blackcity/", str, "text/html", "utf-8", null);
        } catch (Throwable th) {
            Handler handler = c;
            if (handler != null) {
                handler.post(new b());
            }
            Log.w("BCUI", "telão YouTube: Presentation " + th);
        }
    }

    public static void b0(JSONObject jSONObject) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            try {
                if (i3 >= d.length) {
                    break;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tvp" + i3);
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 9) {
                    float[] fArr = new float[9];
                    for (int i4 = 0; i4 < 9; i4++) {
                        fArr[i4] = (float) jSONArrayOptJSONArray.optDouble(i4, 0.0d);
                    }
                    d[i3] = fArr;
                }
                i3++;
            } catch (Throwable th) {
                Log.w("BCUI", "telão no mundo: " + th);
                return;
            }
        }
        int i5 = 0;
        while (true) {
            String[] strArr = e;
            if (i5 >= strArr.length) {
                break;
            }
            if (jSONObject.has("tvu" + i5)) {
                strArr[i5] = jSONObject.optString("tvu" + i5, "");
            }
            i5++;
        }
        if (jSONObject.has("tv")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tv");
            boolean z2 = jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("on") == 1;
            int iMax = jSONObjectOptJSONObject == null ? 0 : Math.max(0, Math.min(4, jSONObjectOptJSONObject.optInt("np")));
            int iMax2 = jSONObjectOptJSONObject == null ? 0 : Math.max(0, Math.min(8, jSONObjectOptJSONObject.optInt("nu")));
            double dOptDouble = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("t", 0.0d) : 0.0d;
            boolean z3 = jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("vivo") == 1;
            boolean z4 = jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("int") == 1;
            StringBuilder sb = new StringBuilder();
            for (int i6 = 0; i6 < iMax2; i6++) {
                String str = e[i6];
                if (str != null) {
                    sb.append(str);
                }
            }
            float[] fArr2 = new float[iMax * 9];
            int i7 = 0;
            for (int i8 = 0; i8 < iMax; i8++) {
                float[] fArr3 = d[i8];
                if (fArr3 != null) {
                    System.arraycopy(fArr3, 0, fArr2, i7 * 9, 9);
                    i7++;
                }
            }
            String string = sb.toString();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i9 = 0;
            while (true) {
                float[][] fArr4 = d;
                if (i9 >= fArr4.length) {
                    break;
                }
                fArr4[i9] = null;
                i9++;
            }
            while (true) {
                String[] strArr2 = e;
                if (i2 >= strArr2.length) {
                    break;
                }
                strArr2[i2] = null;
                i2++;
            }
            if (z2 || b != null) {
                g0();
                c.post(new h(z2, i7, string, z4, fArr2, dOptDouble, jElapsedRealtime, z3));
            }
        }
    }

    public static void c0(String str) {
        boolean z2 = f;
        f = false;
        i = "";
        N = -1;
        s0();
        t0();
        try {
            nLigar(false);
            nFrente(-1);
        } catch (Throwable unused) {
        }
        Handler handler = c;
        if (handler != null) {
            handler.removeCallbacks(d0);
        }
        if (z2) {
            Log.i("BCUI", "telão no mundo: desligado (" + str + ")");
        }
    }

    public static float d0() {
        try {
            float[] fArr = V;
            if (Minimapa.nLer(fArr) && fArr[7] != 0.0f) {
                if (fArr[5] != 0.0f && !k) {
                    return 9999.0f;
                }
                float f2 = fArr[0] - p;
                float f3 = fArr[1] - q;
                float f4 = fArr[2] - r;
                return (float) Math.sqrt((f2 * f2) + (f3 * f3) + (f4 * f4));
            }
            return 9999.0f;
        } catch (Throwable unused) {
            return 9999.0f;
        }
    }

    public static boolean e0(String str) {
        return str != null && str.length() == 11 && str.matches("[A-Za-z0-9_-]{11}");
    }

    public static boolean f0(String str) {
        Log.e("BCUI", "telão no mundo: " + str + " (fica na janela)");
        g = true;
        W();
        return false;
    }

    public static void g0() {
        if (b != null) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("BCTelao");
        b = handlerThread;
        handlerThread.start();
        c = new Handler(b.getLooper());
    }

    public static String h0(String str, int i2) {
        return "<!DOCTYPE html><html><head><meta charset=\"utf-8\"><meta name=\"referrer\" content=\"strict-origin-when-cross-origin\"><meta name=\"viewport\" content=\"width=1024,height=576\"><style>html,body{margin:0;padding:0;background:#000;overflow:hidden}#p{width:1024px;height:576px}</style></head><body><div id=\"p\"></div><script src=\"https://www.youtube.com/iframe_api\"></script><script>var player,pronto=false,tocando=false,durReal=0;function onYouTubeIframeAPIReady(){player=new YT.Player('p',{width:1024,height:576,videoId:'" + str.replaceAll("[^A-Za-z0-9_-]", "") + "',playerVars:{autoplay:1,playsinline:1,controls:0,rel:0,fs:0,disablekb:1,iv_load_policy:3,start:" + Math.max(0, i2) + ",origin:'https://blackcity.shop'},events:{onReady:function(e){pronto=true;durReal=e.target.getDuration()||0;try{e.target.playVideo();}catch(x){}if(window.BCYT)BCYT.pronto(durReal);},onStateChange:function(e){tocando=(e.data==1);if(e.data==1&&durReal<=0)durReal=player.getDuration()||0;},onError:function(e){if(window.BCYT)BCYT.erro(e.data);}}});}function bcVol(v){try{if(!player)return;if(v<=0){player.mute();}else{player.unMute();player.setVolume(v);}}catch(x){}}function bcPausa(p){try{if(!player||!pronto)return;if(p)player.pauseVideo();else player.playVideo();}catch(x){}}function bcSync(s){try{if(!player||!tocando)return;var d=player.getDuration();if(durReal>0&&Math.abs(d-durReal)>3)return;var t=player.getCurrentTime();if(Math.abs(t-s)>1.5)player.seekTo(s,true);}catch(x){}}</script></body></html>";
    }

    public static boolean i0() {
        try {
            if (HudEditor.T(a) && nIniciar()) {
                if (!Z()) {
                    return false;
                }
                nPedir(1024, 512);
                Handler handler = c;
                Runnable runnable = d0;
                handler.removeCallbacks(runnable);
                c.postDelayed(runnable, 100L);
                return true;
            }
            return f0("sem a ponte nativa do telão");
        } catch (Throwable th) {
            return f0("não iniciou: " + th);
        }
    }

    public static void j0(Activity activity) {
        a = activity;
    }

    public static void k0() {
        Handler handler = c;
        if (handler == null) {
            return;
        }
        handler.post(new i());
    }

    public static void l0(String str) {
        Log.w("BCUI", "telão YouTube: " + str + " -> janela");
        Activity activity = a;
        if (activity != null) {
            activity.runOnUiThread(new e(activity));
        }
        c0(str);
    }

    public static int m0(String str, String str2) {
        int iQ0 = q0(35633, str);
        int iQ02 = q0(35632, str2);
        if (iQ0 == 0 || iQ02 == 0) {
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iQ0);
        GLES20.glAttachShader(iGlCreateProgram, iQ02);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateProgram;
        }
        Log.e("BCUI", "telão: link: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        return 0;
    }

    public static void n0() {
        int iGlCheckFramebufferStatus;
        SurfaceTexture surfaceTexture = F;
        if (surfaceTexture == null) {
            return;
        }
        try {
            surfaceTexture.updateTexImage();
            SurfaceTexture surfaceTexture2 = F;
            float[] fArr = E;
            surfaceTexture2.getTransformMatrix(fArr);
            if (P && f) {
                int i2 = O[Q];
                GLES20.glBindFramebuffer(36160, z);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
                if (R == 0 && (iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160)) != 36053) {
                    GLES20.glBindFramebuffer(36160, 0);
                    f0("a textura do motor não serve de alvo (FBO 0x" + Integer.toHexString(iGlCheckFramebufferStatus) + ")");
                    c0("falhou");
                    return;
                }
                GLES20.glViewport(0, 0, 1024, 512);
                GLES20.glDisable(3042);
                GLES20.glDisable(2929);
                GLES20.glDisable(2884);
                GLES20.glDisable(3089);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                GLES20.glClear(16384);
                GLES20.glViewport(0, 0, 1024, 512);
                GLES20.glUseProgram(y);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, x);
                GLES20.glUniform1i(C, 0);
                GLES20.glUniformMatrix4fv(B, 1, false, fArr, 0);
                GLES20.glBindBuffer(34962, 0);
                GLES20.glVertexAttribPointer(A, 2, 5126, false, 0, (Buffer) D);
                GLES20.glEnableVertexAttribArray(A);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glFinish();
                nFrente(Q);
                Q = (Q + 1) % 3;
                int i3 = R;
                R = i3 + 1;
                if (i3 == 0) {
                    Log.i("BCUI", "telão no mundo: primeiro quadro do vídeo na tela (" + L + "x" + M + ")");
                }
            }
        } catch (Throwable th) {
            Log.w("BCUI", "telão quadro: " + th);
        }
    }

    public static native void nFrente(int i2);

    public static native boolean nIniciar();

    public static native void nLigar(boolean z2);

    public static native int nNomes(int[] iArr);

    public static native void nPaineis(float[] fArr, int i2);

    public static native void nPedir(int i2, int i3);

    public static native int nQuadros();

    public static void o0(String str, float[] fArr, int i2, double d2, long j2, boolean z2) {
        if (g) {
            W();
            return;
        }
        n = fArr;
        o = i2;
        l = d2;
        m = j2;
        j = z2;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float fMax = 0.0f;
        float fSqrt = 0.0f;
        for (int i3 = 0; i3 < i2; i3++) {
            float[] fArr2 = new float[9];
            System.arraycopy(fArr, i3 * 9, fArr2, 0, 9);
            f2 += (fArr2[0] + fArr2[3]) / 2.0f;
            f3 += (fArr2[1] + fArr2[4]) / 2.0f;
            f4 += ((fArr2[2] + fArr2[5]) / 2.0f) + (fArr2[6] / 2.0f);
            fSqrt += (float) Math.sqrt(((r15 - r13) * (r15 - r13)) + ((r16 - r12) * (r16 - r12)));
            fMax = Math.max(fMax, fArr2[6]);
        }
        float f5 = i2;
        p = f2 / f5;
        q = f3 / f5;
        r = f4 / f5;
        if (fMax > 0.1f) {
            s = fSqrt / fMax;
        }
        if (f || i0()) {
            f = true;
            nPaineis(fArr, i2);
            nLigar(true);
            if (str.equals(i) && u0()) {
                r0(true);
            } else {
                i = str;
                v0();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("telão no mundo: ");
            sb.append(i2);
            sb.append(" painéis, ");
            sb.append(j ? "ao vivo" : "t=" + ((int) d2) + " s");
            sb.append(", ");
            sb.append(str);
            Log.i("BCUI", sb.toString());
        }
    }

    public static void p0() {
        int i2 = L;
        int i3 = (i2 <= 0 || M <= i2) ? 0 : 1;
        if (i3 == N) {
            return;
        }
        N = i3;
        Activity activity = a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new k(activity, i3));
    }

    public static int q0(int i2, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e("BCUI", "telão: shader: " + GLES20.glGetShaderInfoLog(iGlCreateShader));
        return 0;
    }

    public static void r0(boolean z2) {
        if (j) {
            return;
        }
        if (Y != null) {
            if (Z) {
                y0("bcSync(" + (V() / 1000.0d) + ")");
                return;
            }
            return;
        }
        if (H == null || !I) {
            return;
        }
        try {
            long jV = V();
            long currentPosition = H.getCurrentPosition();
            if (z2 || Math.abs(currentPosition - jV) > 1500) {
                H.seekTo((int) jV);
            }
        } catch (Throwable unused) {
        }
    }

    public static void s0() {
        MediaPlayer mediaPlayer = H;
        H = null;
        I = false;
        if (mediaPlayer == null) {
            return;
        }
        try {
            mediaPlayer.stop();
        } catch (Throwable unused) {
        }
        try {
            mediaPlayer.release();
        } catch (Throwable unused2) {
        }
    }

    public static void t0() {
        Activity activity;
        Z = false;
        a0 = 0.0d;
        b0 = 0L;
        Presentation presentation = X;
        WebView webView = Y;
        X = null;
        Y = null;
        if ((presentation != null || webView != null) && (activity = a) != null) {
            activity.runOnUiThread(new f(webView, presentation));
        }
        VirtualDisplay virtualDisplay = W;
        W = null;
        if (virtualDisplay != null) {
            try {
                virtualDisplay.release();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean u0() {
        return (H == null && Y == null) ? false : true;
    }

    public static void v0() {
        s0();
        t0();
        I = false;
        Z = false;
        if (e0(i)) {
            w0(i);
            return;
        }
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            H = mediaPlayer;
            try {
                mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(3).build());
            } catch (Throwable unused) {
            }
            mediaPlayer.setSurface(G);
            mediaPlayer.setDataSource(i);
            mediaPlayer.setLooping(!j);
            mediaPlayer.setVolume(0.0f, 0.0f);
            mediaPlayer.setOnPreparedListener(new m());
            mediaPlayer.setOnVideoSizeChangedListener(new n());
            mediaPlayer.setOnErrorListener(new o());
            mediaPlayer.prepareAsync();
        } catch (Throwable th) {
            Log.w("BCUI", "telão no mundo: não tocou " + i + ": " + th);
            s0();
        }
    }

    public static void w0(String str) {
        try {
            if (!m6.a(a)) {
                l0("celular fraco: YouTube na janela");
                return;
            }
            L = 1024;
            M = 576;
            SurfaceTexture surfaceTexture = F;
            if (surfaceTexture != null && G != null) {
                c0 = false;
                surfaceTexture.setDefaultBufferSize(1024, 576);
                DisplayManager displayManager = (DisplayManager) a.getSystemService("display");
                if (displayManager == null) {
                    l0("sem DisplayManager");
                    return;
                }
                VirtualDisplay virtualDisplayCreateVirtualDisplay = displayManager.createVirtualDisplay("bctelao", 1024, 576, 160, G, 0);
                W = virtualDisplayCreateVirtualDisplay;
                if (virtualDisplayCreateVirtualDisplay == null) {
                    l0("VirtualDisplay não criou");
                    return;
                }
                Display display = virtualDisplayCreateVirtualDisplay.getDisplay();
                String strH0 = h0(str, (int) (V() / 1000));
                b0 = SystemClock.elapsedRealtime() + 14000;
                Activity activity = a;
                activity.runOnUiThread(new p(activity, display, strH0));
                Log.i("BCUI", "telão no mundo: YouTube " + str + " (VirtualDisplay 1024x576)");
                return;
            }
            l0("telão YouTube sem superfície");
        } catch (Throwable th) {
            l0("YouTube não iniciou: " + th);
        }
    }

    public static void x0() {
        float fD0 = d0();
        float f2 = fD0 > 18.0f ? fD0 >= 95.0f ? 0.0f : 1.0f - ((fD0 - 18.0f) / 77.0f) : 1.0f;
        float f3 = f2 * f2;
        if (Y == null) {
            MediaPlayer mediaPlayer = H;
            if (mediaPlayer == null || !I) {
                return;
            }
            try {
                mediaPlayer.setVolume(f3, f3);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        if (Z) {
            y0("bcVol(" + Math.round(f3 * 100.0f) + ")");
        }
    }

    public static void y0(String str) {
        Activity activity = a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new d(str));
    }
}
