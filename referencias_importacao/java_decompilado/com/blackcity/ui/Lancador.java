package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.core.view.ViewCompat;
import bc.ah;
import bc.d6;
import bc.gj;
import bc.m6;
import bc.qn;
import bc.y7;
import ch.qos.logback.classic.pattern.CallerDataConverter;
import com.blackcity.ui.i;
import com.blackcity.ui.j;
import com.bumptech.glide.load.Key;
import com.google.android.material.timepicker.TimeModel;
import com.imperiocity.cache.MapDigestMemo;
import com.imperiocity.marca.BrandBridge;
import com.imperiocity.tools.AtualizadorApk;
import com.imperiocity.tools.CacheExtra;
import com.imperiocity.tools.CacheInstaller;
import com.imperiocity.tools.CarregamentoAnimado;
import com.imperiocity.tools.CarregamentoAntecipado;
import com.imperiocity.tools.CofreConta;
import com.imperiocity.tools.CofreServidor2;
import com.imperiocity.tools.DiagnosticoArquivos;
import com.imperiocity.tools.FastMap;
import com.imperiocity.tools.HalloweenIplBridge;
import com.imperiocity.tools.HalloweenPatch;
import com.imperiocity.tools.MapActivator;
import com.imperiocity.tools.MapaInicialAsync;
import com.imperiocity.tools.Ponte4Patch;
import com.imperiocity.tools.PonteInit;
import com.imperiocity.tools.PreparacaoEmSegundoPlano;
import com.imperiocity.tools.TelaCheia;
import com.samp.mobile.game.SAMP;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.UByte;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.schabi.newpipe.extractor.stream.Stream;

/* loaded from: classes.dex */
public class Lancador extends Activity {
    public static String n;
    public static String o;
    public static boolean p;
    public WebView b;
    public SharedPreferences c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile String g;
    public JSONArray h;
    public int i;
    public String j;
    public long k;
    public static final Charset m = Charset.forName("ISO-8859-1");
    public static final String[] q = {"data/carcols.dat", "data/vehicles.ide", "data/handling.cfg", "data/gta.dat", "data/default.dat", "data/peds.ide", "data/timecyc.dat", "data/water.dat", "data/object.dat", "texdb/gta3.img", "texdb/gta_int.img", "texdb/samp.img", "texdb/player.img", "SAMP/settings.json"};
    public static final String[] r = {"texdb/", "anim/", "data/", "audio/", "models/"};
    public final Handler a = new Handler(Looper.getMainLooper());
    public Set l = new HashSet(Arrays.asList("SAMP/settings.json", "SAMP/menu_settings.ini", "gta_sa.set", "gtasatelem.set"));

    public class Js {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Lancador.this.a();
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String string;
                try {
                    string = new JSONObject(com.blackcity.ui.f.l(Lancador.this, "avisos.json?t=" + System.currentTimeMillis())).toString();
                } catch (Throwable th) {
                    Log.i("BCLancador", "sem avisos do site: " + th);
                    string = "null";
                }
                Lancador.this.j0("bcAvisos&&bcAvisos(" + string + ")");
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public c(int i, String str) {
                this.a = i;
                this.b = str;
            }

            /* JADX WARN: Finally extract failed */
            @Override // java.lang.Runnable
            public void run() throws Exception {
                File file = new File(Lancador.this.p0(), "apk");
                File file2 = new File(file, "BlackCity_" + this.a + ".apk");
                File file3 = new File(file, "BlackCity_" + this.a + ".apk.part");
                try {
                    file.mkdirs();
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file4 : fileArrListFiles) {
                            if (!file4.getName().startsWith("BlackCity_" + this.a + ".")) {
                                file4.delete();
                            }
                        }
                    }
                    if (!file2.isFile()) {
                        Exception exc = null;
                        for (String[] strArr : com.blackcity.ui.f.m(Lancador.this, this.b)) {
                            try {
                                Lancador lancador = Lancador.this;
                                StringBuilder sb = new StringBuilder();
                                sb.append(strArr[0]);
                                sb.append(strArr[0].contains("?") ? "&" : "?");
                                sb.append("v=");
                                sb.append(this.a);
                                lancador.Q(sb.toString(), file3);
                                com.blackcity.ui.f.e(Lancador.this, strArr[1]);
                                if (!file3.renameTo(file2)) {
                                    throw new IOException("renomear");
                                }
                            } catch (Exception e) {
                                Log.w("BCLancador", "APK novo falhou em " + com.blackcity.ui.f.g(strArr[0]) + ": " + e.getMessage());
                                exc = e;
                            }
                        }
                        if (exc == null) {
                            throw new IOException("sem endereço");
                        }
                        throw exc;
                    }
                    Lancador.this.j0("bcApk('instalar'," + file2.length() + "," + file2.length() + ",'')");
                    Lancador.this.i0(file2);
                } catch (Throwable th) {
                    try {
                        Log.e("BCLancador", "atualizar app", th);
                        Lancador.this.j0("bcApk('erro',0,0," + JSONObject.quote(String.valueOf(th.getMessage())) + ")");
                    } finally {
                        Lancador.this.f = false;
                    }
                }
            }
        }

        public class d implements j.c {
            public d() {
            }

            @Override // com.blackcity.ui.j.c
            public void a(boolean z) {
                Lancador.this.j0("bcRelatorio(" + z + ")");
            }
        }

        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z = false;
                try {
                    new File(Lancador.this.p0(), ".bc_dados.json").delete();
                    Lancador.this.c.edit().putInt("versao_dados", 0).apply();
                    JSONObject jSONObject = new JSONObject(com.blackcity.ui.f.l(Lancador.this, "dados.json?t=" + System.currentTimeMillis()));
                    com.blackcity.ui.f.f(Lancador.this, jSONObject);
                    JSONArray jSONArray = jSONObject.getJSONArray("arquivos");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String strOptString = jSONArray.getJSONObject(i).optString("destino", "");
                        if (strOptString.length() > 0 && !strOptString.contains(CallerDataConverter.DEFAULT_RANGE_DELIMITER)) {
                            new File(Lancador.this.p0(), strOptString).delete();
                        }
                    }
                    Lancador.P(new File(Lancador.this.p0(), "bcui"));
                    z = true;
                } catch (Throwable th) {
                    Log.e("BCLancador", "apagar dados", th);
                }
                Lancador.this.j0("bcApagou(" + z + ")");
            }
        }

        public class f implements Runnable {
            public final /* synthetic */ boolean a;

            public f(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                gj.y(Lancador.this, this.a);
            }
        }

        public class g implements Runnable {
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
                        if (Lancador.this.b != null) {
                            Lancador.this.b.evaluateJavascript(this.a, null);
                        }
                    } catch (Throwable th) {
                        Log.w("BCLancador", "buscarYt cb: " + th);
                    }
                }
            }

            public g(String str, String str2) {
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
                Lancador.this.a.post(new a(sb.toString()));
            }
        }

        public class h implements Runnable {
            public final /* synthetic */ String a;

            public h(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(Lancador.this, this.a, 0).show();
            }
        }

        public class i implements Runnable {
            public i() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Lancador.this.finishAffinity();
            }
        }

        public class j implements Runnable {
            public j() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String string;
                try {
                    JSONArray jSONArray = new JSONArray(com.blackcity.ui.f.l(Lancador.this, "servidores.json"));
                    try {
                        JSONArray jSONArray2 = new JSONArray(com.blackcity.ui.f.l(Lancador.this, "https://blackcity.shop/dados/servidores_staff.json?t=" + System.currentTimeMillis()));
                        for (int i = 0; i < jSONArray2.length(); i++) {
                            if (jSONArray2.optJSONObject(i) != null && jSONArray2.getJSONObject(i).has("staff")) {
                                jSONArray.put(jSONArray2.getJSONObject(i));
                            }
                        }
                    } catch (Throwable th) {
                        Log.i("BCLancador", "sem servidores_staff.json: " + th.getMessage());
                    }
                    File file = new File(Lancador.this.p0(), "bc_servidores_teste.json");
                    if (file.isFile()) {
                        JSONArray jSONArray3 = new JSONArray(Lancador.k0(file));
                        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
                            if (jSONArray3.optJSONObject(i2) != null && jSONArray3.getJSONObject(i2).has("staff")) {
                                jSONArray.put(jSONArray3.getJSONObject(i2));
                            }
                        }
                    }
                    string = jSONArray.toString();
                } catch (Throwable th2) {
                    Log.i("BCLancador", "sem lista do site: " + th2);
                    string = "null";
                }
                Lancador.this.j0("bcServidores(" + string + ")");
            }
        }

        public class k implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ int b;
            public final /* synthetic */ String c;

            public k(String str, int i, String str2) {
                this.a = str;
                this.b = i;
                this.c = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectV = Lancador.V(this.a, this.b);
                Lancador lancador = Lancador.this;
                StringBuilder sb = new StringBuilder();
                sb.append("bcInfo(");
                sb.append(JSONObject.quote(this.c));
                sb.append(",");
                sb.append(jSONObjectV == null ? "null" : jSONObjectV.toString());
                sb.append(")");
                lancador.j0(sb.toString());
            }
        }

        public class l implements Runnable {
            public l() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String string;
                String string2 = "null";
                try {
                    PonteInit.await();
                    if (!y7.c && Lancador.this.g == null) {
                        y7.i(Lancador.this.p0());
                    }
                    JSONObject jSONObject = new JSONObject(com.blackcity.ui.f.l(Lancador.this, "dados.json?t=" + System.currentTimeMillis()));
                    com.blackcity.ui.f.f(Lancador.this, jSONObject);
                    string = Lancador.this.r0(jSONObject).toString();
                    try {
                        string2 = jSONObject.toString();
                    } catch (Throwable th) {
                        th = th;
                        Log.i("BCLancador", "sem manifesto: " + th);
                        Lancador.this.j0("bcManifesto(" + string2 + "," + string + ")");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    string = "null";
                }
                Lancador.this.j0("bcManifesto(" + string2 + "," + string + ")");
            }
        }

        public class m implements Runnable {
            public m() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Lancador.this.getWindow().addFlags(128);
            }
        }

        public class n implements Runnable {
            public final /* synthetic */ String a;

            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Lancador.this.getWindow().clearFlags(128);
                }
            }

            public n(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                String strValueOf;
                boolean z;
                try {
                    y7.i(Lancador.this.p0());
                    Lancador.this.g = null;
                    long jOptLong = 0;
                    for (int i = 0; i < Lancador.this.h.length(); i++) {
                        jOptLong += Lancador.this.h.getJSONObject(i).optLong("tamanho", 0L);
                    }
                    z = true;
                    long[] jArr = {0};
                    for (int i2 = 0; i2 < Lancador.this.h.length(); i2++) {
                        Lancador lancador = Lancador.this;
                        lancador.R(lancador.h.getJSONObject(i2), jArr, jOptLong);
                    }
                    Lancador.this.l0(new JSONObject(this.a));
                    strValueOf = "";
                } catch (Throwable th) {
                    Log.e("BCLancador", "download", th);
                    strValueOf = String.valueOf(th.getMessage());
                    z = false;
                }
                Lancador.this.d = false;
                Lancador.this.a.post(new a());
                Lancador.this.j0("bcBaixou(" + z + "," + JSONObject.quote(strValueOf) + ")");
            }
        }

        public class o implements Runnable {
            public o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Lancador.this.getWindow().addFlags(128);
            }
        }

        public class p implements Runnable {
            public final /* synthetic */ String a;

            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Lancador.this.getWindow().clearFlags(128);
                }
            }

            public p(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str;
                boolean z;
                try {
                    String str2 = this.a;
                    if (str2 == null || str2.trim().isEmpty()) {
                        y7.i(Lancador.this.p0());
                        Lancador.this.g = null;
                    } else {
                        Lancador.this.s0(this.a.trim());
                    }
                    str = "";
                    z = true;
                } catch (Throwable th) {
                    Log.e("BCLancador", "mapa do servidor", th);
                    String strValueOf = String.valueOf(th.getMessage());
                    y7.i(Lancador.this.p0());
                    Lancador.this.g = null;
                    str = strValueOf;
                    z = false;
                }
                Lancador.this.d = false;
                y7.c = false;
                Lancador.this.a.post(new a());
                Lancador.this.j0("bcMapa(" + z + "," + JSONObject.quote(str) + ")");
            }
        }

        public class q implements Runnable {
            public q() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Lancador.this.b != null) {
                    Lancador.this.b.reload();
                }
            }
        }

        public class r implements Runnable {
            public r() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Lancador.this.Y();
            }
        }

        public Js() {
        }

        public /* synthetic */ Js(Lancador lancador, a aVar) {
            this();
        }

        @JavascriptInterface
        public void abrir(String str) {
            Lancador.this.b(str);
        }

        @JavascriptInterface
        public void apagarDados() {
            PonteInit.await();
            Lancador lancador = Lancador.this;
            MapDigestMemo.invalidate(lancador);
            if (BrandBridge.restaurar(lancador)) {
                PonteInit.desfazer(lancador);
                new Thread(new e()).start();
            }
        }

        @JavascriptInterface
        public void ativarMapaCl1() {
            PonteInit.await();
            Lancador lancador = Lancador.this;
            WebView webView = lancador.b;
            PonteInit.desfazer(lancador);
            MapActivator.start(lancador, webView);
        }

        @JavascriptInterface
        public void atualizarApp(String str, int i2) {
            if (Lancador.this.f) {
                return;
            }
            Lancador.this.f = true;
            new Thread(new c(i2, str)).start();
        }

        @JavascriptInterface
        public String autoViagem() {
            try {
                String string = Lancador.this.c.getString("auto_jogar", "");
                Lancador.this.c.edit().remove("auto_jogar").apply();
                if (string.isEmpty()) {
                    return "";
                }
                JSONObject jSONObject = new JSONObject(string);
                return System.currentTimeMillis() - jSONObject.optLong("t", 0L) > 180000 ? "" : jSONObject.toString();
            } catch (Throwable unused) {
                return "";
            }
        }

        @JavascriptInterface
        public void aviso(String str) {
            Lancador.this.a.post(new h(str));
        }

        @JavascriptInterface
        public void avisosDoSite() {
            new Thread(new b()).start();
        }

        @JavascriptInterface
        public void baixarDados(String str) {
            PonteInit.await();
            Lancador lancador = Lancador.this;
            MapDigestMemo.invalidate(lancador);
            PonteInit.desfazer(lancador);
            if (Lancador.this.d || Lancador.this.h == null) {
                return;
            }
            Lancador.this.d = true;
            Lancador.this.a.post(new m());
            new Thread(new n(str)).start();
        }

        @JavascriptInterface
        public void buscarYt(String str, String str2) {
            if (str == null || str2 == null || str2.length() == 0) {
                return;
            }
            new Thread(new g(str, str2)).start();
        }

        @JavascriptInterface
        public void consultar(String str, String str2, int i2) {
            new Thread(new k(str2, i2, str)).start();
        }

        @JavascriptInterface
        public String contaServidor2() {
            try {
                Lancador lancador = Lancador.this;
                SharedPreferences sharedPreferences = lancador.getSharedPreferences("imperio_conta2_info", 0);
                String string = sharedPreferences.getString("nick", "");
                boolean z = sharedPreferences.getBoolean("lembrar", false);
                String strLoad = z ? CofreServidor2.load(lancador, string, "191.96.78.19", 25619) : "";
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("nick", string);
                jSONObject.put("senha", strLoad);
                jSONObject.put("lembrar", z);
                return jSONObject.toString();
            } catch (Throwable th) {
                return "{}";
            }
        }

        @JavascriptInterface
        public void definirPrincipal(String str) {
            SharedPreferences.Editor editorEdit = Lancador.this.c.edit();
            if (str == null) {
                str = "";
            }
            editorEdit.putString("principal", str).apply();
        }

        @JavascriptInterface
        public String diagnosticoArquivos() {
            return DiagnosticoArquivos.ler(Lancador.this);
        }

        @JavascriptInterface
        public void enviarRelatorio() {
            Lancador lancador = Lancador.this;
            com.blackcity.ui.j.c(lancador, lancador.E0(), true, new d());
        }

        @JavascriptInterface
        public String escolherGraficos(String str) {
            if (!Lancador.this.W()) {
                return "";
            }
            Lancador lancador = Lancador.this;
            File fileP0 = lancador.p0();
            if (str == null) {
                str = "";
            }
            return m6.f(lancador, fileP0, str);
        }

        @JavascriptInterface
        public void esquecerSenha() {
            Lancador.this.c.edit().putBoolean("lembrar", false).putString("senha", "").apply();
            CofreConta.clear(Lancador.this);
        }

        @JavascriptInterface
        public String estado() {
            JSONObject jSONObject = new JSONObject();
            try {
                String string = Lancador.this.c.getString("nick", "");
                String string2 = Lancador.this.c.getString("host", "");
                int iOptInt = Lancador.this.c.getInt("porta", 0);
                int i2 = 25619;
                try {
                    JSONObject jSONObject2 = new JSONObject(Lancador.k0(Lancador.this.x0())).getJSONObject("client");
                    if (string.isEmpty()) {
                        string = jSONObject2.getJSONObject("settings").optString("nick_name", "");
                    }
                    if (string2.isEmpty()) {
                        string2 = jSONObject2.getJSONObject("server").optString("host", "");
                        iOptInt = jSONObject2.getJSONObject("server").optInt("port", 25619);
                    }
                } catch (Throwable unused) {
                }
                jSONObject.put("nick", string);
                jSONObject.put("lembrar", Lancador.this.c.getBoolean("lembrar", false));
                jSONObject.put("senha", Lancador.this.c.getBoolean("lembrar", false) ? CofreConta.load(Lancador.this, string, string2, iOptInt) : "");
                if (string2.isEmpty()) {
                    string2 = "191.96.78.19";
                }
                jSONObject.put("host", string2);
                if (iOptInt != 0) {
                    i2 = iOptInt;
                }
                jSONObject.put("porta", i2);
                jSONObject.put("versao_app", Lancador.this.E0());
                jSONObject.put("versao_dados", Lancador.this.c.getInt("versao_dados", 0));
                jSONObject.put("dados_ok", Lancador.this.W());
                jSONObject.put("so64", Lancador.z0());
                jSONObject.put("site", "https://blackcity.shop/blackcity/");
                File externalFilesDir = Lancador.this.getExternalFilesDir(null);
                StringBuilder sb = new StringBuilder();
                sb.append("file://");
                if (externalFilesDir == null) {
                    externalFilesDir = Lancador.this.getFilesDir();
                }
                sb.append(externalFilesDir.getAbsolutePath());
                sb.append("/bcui/img/armario/");
                jSONObject.put("fotos", sb.toString());
            } catch (Throwable th) {
                Log.e("BCLancador", "estado", th);
            }
            return jSONObject.toString();
        }

        @JavascriptInterface
        public String graficos() {
            Lancador.this.d0();
            JSONObject jSONObjectG = m6.g(Lancador.this);
            try {
                jSONObjectG.put("so64", Lancador.z0());
            } catch (Throwable unused) {
            }
            return jSONObjectG.toString();
        }

        @JavascriptInterface
        public String idioma() {
            return Lancador.this.getSharedPreferences("bc_idioma", 0).getString("idioma", "");
        }

        @JavascriptInterface
        public String infoApp() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("app", Lancador.this.E0());
                String str = "";
                try {
                    str = Lancador.this.getPackageManager().getPackageInfo(Lancador.this.getPackageName(), 0).versionName;
                } catch (Throwable unused) {
                }
                jSONObject.put("nome", str);
                jSONObject.put("dados", Lancador.this.c.getInt("versao_dados", 0));
                jSONObject.put("formato", Lancador.this.d0());
                jSONObject.put("livre", new StatFs(Lancador.this.p0().getPath()).getAvailableBytes());
            } catch (Throwable unused2) {
            }
            return jSONObject.toString();
        }

        @JavascriptInterface
        public void instalarBaixado(int i2) {
            File file = new File(new File(Lancador.this.p0(), "apk"), "BlackCity_" + i2 + ".apk");
            if (file.isFile()) {
                Lancador.this.i0(file);
            } else {
                Lancador.this.j0("bcApk('erro',0,0,'baixe de novo')");
            }
        }

        @JavascriptInterface
        public void instalarCacheImperio() {
            PonteInit.await();
            Lancador lancador = Lancador.this;
            MapDigestMemo.invalidate(lancador);
            if (BrandBridge.restaurar(lancador)) {
                WebView webView = lancador.b;
                PonteInit.desfazer(lancador);
                CacheInstaller.start(lancador, webView);
            }
        }

        @JavascriptInterface
        public String jogar(String str, int i2, String str2, String str3, boolean z, boolean z2) {
            String string;
            boolean z3;
            boolean z4;
            if (!CacheExtra.await(Lancador.this)) {
                return "Nao foi possivel preparar o cache. Confira a internet e tente novamente.";
            }
            try {
                PonteInit.await();
                PonteInit.desfazer(Lancador.this);
                if ("191.96.78.19".equals(str) && i2 == 25619 && "@viagem".equals(str3)) {
                    return "Use uma senha temporaria para o servidor de teste.";
                }
                if ("@viagem".equals(str3)) {
                    string = Lancador.this.c.getString("auto_senha", "");
                    Lancador.this.c.edit().remove("auto_senha").apply();
                    if (string != null && string.length() >= 5) {
                        z3 = Lancador.this.c.getBoolean("lembrar", false);
                    }
                    return Lancador.C0(Lancador.this, "A viagem precisa da sua senha: digite e toque JOGAR.", "El viaje necesita tu contraseña: escríbela y toca JUGAR.", "Yolculuk için şifren gerekli: yaz ve OYNA’ya dokun.", "The trip needs your password: type it and tap PLAY.", "Perjalanan butuh kata sandimu: ketik lalu ketuk MAIN.");
                }
                string = str3;
                z3 = z;
                if (Lancador.this.g == null && !y7.c) {
                    y7.i(Lancador.this.p0());
                }
                if (str2 != null && str2.matches("[A-Za-z0-9_\\[\\]().$@=]{3,20}")) {
                    if (string != null && string.length() >= 5) {
                        if (Lancador.z0()) {
                            return Lancador.C0(Lancador.this, "Este celular só roda apps de 64 bits e esta versão do IMPÉRIO CITY ainda é 32 bits. Ainda não dá pra jogar nele.", "Este celular solo ejecuta apps de 64 bits y esta versión de IMPÉRIO CITY todavía es de 32 bits. Todavía no se puede jugar en él.", "Bu telefon sadece 64 bit uygulama çalıştırıyor, bu IMPÉRIO CITY sürümü henüz 32 bit. Bu telefonda henüz oynanamıyor.", "This phone only runs 64-bit apps and this IMPÉRIO CITY version is still 32-bit. You can't play on it yet.", "Ponsel ini hanya menjalankan aplikasi 64-bit dan versi IMPÉRIO CITY ini masih 32-bit. Belum bisa dimainkan di sini.");
                        }
                        File fileX0 = Lancador.this.x0();
                        if (!fileX0.isFile()) {
                            return Lancador.C0(Lancador.this, "Os dados do jogo ainda não estão no aparelho.", "Los datos del juego todavía no están en el celular.", "Oyun verileri henüz cihazda değil.", "The game data is not on the device yet.", "Data game belum ada di perangkat.");
                        }
                        String strA0 = Lancador.this.a0();
                        if (strA0 != null) {
                            Log.w("BCLancador", "arquivo do jogo faltando: " + strA0 + " (reparando)");
                            new File(Lancador.this.p0(), ".bc_dados.json").delete();
                            Lancador.this.c.edit().putInt("versao_dados", 0).apply();
                            Lancador.this.a.postDelayed(new q(), 2500L);
                            return Lancador.C0(Lancador.this, "Faltava um arquivo do jogo (", "Faltaba un archivo del juego (", "Bir oyun dosyası eksikti (", "A game file was missing (", "Ada file game yang hilang (") + strA0 + ")" + Lancador.C0(Lancador.this, ". Conferindo e baixando o que falta...", ". Revisando y descargando lo que falta...", ". Eksikler kontrol edilip indiriliyor...", ". Checking and downloading what's missing...", ". Memeriksa dan mengunduh yang kurang...");
                        }
                        JSONObject jSONObject = new JSONObject(Lancador.k0(fileX0));
                        JSONObject jSONObject2 = jSONObject.getJSONObject("client");
                        jSONObject2.getJSONObject("server").put("host", str).put("port", i2);
                        jSONObject2.getJSONObject("settings").put("nick_name", str2);
                        jSONObject2.getJSONObject("settings").put("new_interface", true);
                        jSONObject2.getJSONObject("settings").put("fast_connect", true);
                        String[] strArr = {"cleo_scripts", "aml_scripts", "monet_scripts", "modloader", "modify_files"};
                        int i3 = 0;
                        for (int i4 = 5; i3 < i4; i4 = 5) {
                            jSONObject2.getJSONObject("settings").put(strArr[i3], false);
                            i3++;
                        }
                        Lancador.this.U();
                        StringBuilder sb = new StringBuilder();
                        sb.append("gráfico: ");
                        Lancador lancador = Lancador.this;
                        sb.append(m6.b(lancador, lancador.p0(), jSONObject2.getJSONObject("settings")));
                        Log.i("BCLancador", sb.toString());
                        Lancador.e0(fileX0, jSONObject.toString(4));
                        Lancador.this.getSharedPreferences("samp_server", 0).edit().putString("host", str).putString("port", String.valueOf(i2)).apply();
                        if (!"191.96.78.19".equals(str) || i2 != 25619) {
                            SharedPreferences.Editor editorPutBoolean = Lancador.this.c.edit().putString("nick", str2).putString("host", str).putInt("porta", i2).putBoolean("lembrar", z3);
                            CofreConta.save(Lancador.this, str2, str, i2, z3 ? string : "");
                            editorPutBoolean.putString("senha", "").apply();
                        }
                        try {
                            JSONObject jSONObject3 = new JSONObject(ah.c(Lancador.this));
                            Iterator<String> itKeys = jSONObject3.keys();
                            z4 = false;
                            while (itKeys.hasNext()) {
                                try {
                                    String next = itKeys.next();
                                    if (!next.equals(str + ":" + i2) && str2.equalsIgnoreCase(jSONObject3.getJSONObject(next).optString("nick"))) {
                                        z4 = true;
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        } catch (Throwable unused2) {
                            z4 = false;
                        }
                        synchronized (Lancador.class) {
                            String unused3 = Lancador.n = string;
                            String unused4 = Lancador.o = string;
                            boolean unused5 = Lancador.p = z2 || z4;
                        }
                        if (MapActivator.estaOcupado() || CacheInstaller.estaOcupado()) {
                            return "Aguarde terminar a preparacao do cache ou do mapa antes de jogar.";
                        }
                        Lancador lancador2 = Lancador.this;
                        PonteInit.desfazer(lancador2);
                        HalloweenPatch.aplicar(lancador2);
                        Ponte4Patch.aplicar(Lancador.this);
                        Lancador lancador3 = Lancador.this;
                        Lancador.this.c0();
                        Lancador lancador4 = Lancador.this;
                        String strAplicar = BrandBridge.aplicar(lancador4);
                        if (strAplicar != null) {
                            return strAplicar;
                        }
                        HalloweenIplBridge.aplicar(lancador4);
                        PreparacaoEmSegundoPlano.preparar(lancador4);
                        CarregamentoAntecipado.mostrar(Lancador.this);
                        Lancador.this.e = true;
                        Lancador.this.a.post(new r());
                        Lancador.this.a.postDelayed(new a(), 450L);
                        return "";
                    }
                    return Lancador.C0(Lancador.this, "A senha precisa de 6 ou mais caracteres.", "La contraseña necesita 6 o más caracteres.", "Şifre en az 6 karakter olmalı.", "The password needs 6 or more characters.", "Kata sandi minimal 6 karakter.");
                }
                return Lancador.C0(Lancador.this, "Nick inválido: use 3 a 20 letras, números ou _ (ex.: Joao_Silva).", "Nick inválido: usa de 3 a 20 letras, números o _ (ej.: Juan_Perez).", "Geçersiz nick: 3-20 harf, rakam veya _ kullan (örn.: Ali_Yilmaz).", "Invalid nick: use 3 to 20 letters, numbers or _ (e.g.: John_Smith).", "Nick tidak valid: pakai 3 sampai 20 huruf, angka atau _ (contoh: Budi_Santoso).");
            } catch (Throwable th) {
                Log.e("BCLancador", "jogar", th);
                return Lancador.C0(Lancador.this, "Não deu pra abrir o jogo: ", "No se pudo abrir el juego: ", "Oyun açılamadı: ", "Could not open the game: ", "Gagal membuka game: ") + th.getMessage();
            }
        }

        @JavascriptInterface
        public String mapaAtual() {
            return Lancador.this.g != null ? Lancador.this.g : y7.b(Lancador.this.p0());
        }

        @JavascriptInterface
        public boolean mapaCl1Pronto() {
            PonteInit.await();
            return FastMap.ready(Lancador.this);
        }

        @JavascriptInterface
        public void mapaCl1ProntoAsync() {
            MapaInicialAsync.start(Lancador.this);
        }

        @JavascriptInterface
        public void mapaPreparar(String str) {
            PonteInit.await();
            PonteInit.desfazer(Lancador.this);
            if (!Lancador.this.d && !y7.c) {
                y7.c = true;
                Lancador.this.d = true;
                Lancador.this.a.post(new o());
                new Thread(new p(str)).start();
                return;
            }
            Lancador.this.j0("bcMapa(false," + JSONObject.quote(Lancador.C0(Lancador.this, "Aguarde: o lançador ainda está baixando os dados do jogo.", "Espera: el lanzador todavía está descargando los datos del juego.", "Bekle: başlatıcı hâlâ oyun verilerini indiriyor.", "Wait: the launcher is still downloading the game data.", "Tunggu: launcher masih mengunduh data game.")) + ")");
        }

        @JavascriptInterface
        public void marcarMapaCl1() {
            PonteInit.await();
            FastMap.mark(Lancador.this);
        }

        @JavascriptInterface
        public void mostrarCarregamento() {
            CarregamentoAntecipado.mostrar(Lancador.this);
        }

        @JavascriptInterface
        public void mudarIdioma(String str) {
            if ("pt".equals(str) || "tr".equals(str) || "es".equals(str) || "en".equals(str) || "id".equals(str)) {
                Lancador.this.getSharedPreferences("bc_idioma", 0).edit().putString("idioma", str).apply();
            }
        }

        @JavascriptInterface
        public void ocultarCarregamento() {
            CarregamentoAntecipado.ocultar(Lancador.this);
        }

        @JavascriptInterface
        public String personagens() {
            return ah.c(Lancador.this);
        }

        @JavascriptInterface
        public String principal() {
            return Lancador.this.c.getString("principal", "");
        }

        @JavascriptInterface
        public boolean radioEstaMuda() {
            return gj.B(Lancador.this);
        }

        @JavascriptInterface
        public void radioMudo(boolean z) {
            Lancador.this.a.post(new f(z));
        }

        @JavascriptInterface
        public void repararDados() {
            MapDigestMemo.invalidate(Lancador.this);
            new File(Lancador.this.p0(), ".bc_dados.json").delete();
            Lancador.this.c.edit().putInt("versao_dados", 0).apply();
        }

        @JavascriptInterface
        public void sair() {
            Lancador.this.a.post(new i());
        }

        @JavascriptInterface
        public boolean salvarServidor2(String str, String str2, boolean z) {
            try {
                Lancador lancador = Lancador.this;
                if (z) {
                    boolean zSave = CofreServidor2.save(lancador, str, "191.96.78.19", 25619, str2);
                    if (!zSave) {
                        return zSave;
                    }
                } else {
                    CofreServidor2.clear(lancador);
                }
                return lancador.getSharedPreferences("imperio_conta2_info", 0).edit().putString("nick", str).putBoolean("lembrar", z).commit();
            } catch (Throwable th) {
                return false;
            }
        }

        @JavascriptInterface
        public void servidoresDoSite() {
            new Thread(new j()).start();
        }

        @JavascriptInterface
        public void verificarAtualizacao() {
            new Thread(new l()).start();
        }
    }

    public class a extends WebChromeClient {
        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Log.i("BCLancador", "js: " + consoleMessage.message() + " @" + consoleMessage.lineNumber());
            return true;
        }
    }

    public class b extends WebViewClient {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (Lancador.this.b != null || Lancador.this.isFinishing() || Lancador.this.e) {
                        return;
                    }
                    Lancador.this.n0();
                } catch (Throwable th) {
                    Log.e("BCLancador", "remontar", th);
                }
            }
        }

        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Log.w("BCLancador", "webview erro: " + webResourceError.getErrorCode() + Stream.ID_UNKNOWN + ((Object) webResourceError.getDescription()) + " url=" + webResourceRequest.getUrl());
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("BCLancador", "a página do lançador perdeu o processo: montando de novo");
            try {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                webView.destroy();
            } catch (Throwable unused) {
            }
            if (webView != Lancador.this.b) {
                return true;
            }
            Lancador.this.b = null;
            if (Lancador.this.isFinishing() || Lancador.this.e) {
                return true;
            }
            Lancador.this.a.postDelayed(new a(), 600L);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) throws IOException {
            Uri url = webResourceRequest.getUrl();
            if ("appassets.androidinternal.com".equals(url.getHost())) {
                String path = url.getPath();
                if (path != null && path.startsWith("/assets/")) {
                    path = path.substring(8);
                }
                try {
                    InputStream inputStreamOpen = Lancador.this.getAssets().open(path);
                    String lowerCase = path.toLowerCase();
                    WebResourceResponse webResourceResponse = new WebResourceResponse(lowerCase.endsWith(".html") ? "text/html" : lowerCase.endsWith(".js") ? "application/javascript" : lowerCase.endsWith(".css") ? "text/css" : lowerCase.endsWith(".png") ? "image/png" : (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg")) ? "image/jpeg" : lowerCase.endsWith(".svg") ? "image/svg+xml" : lowerCase.endsWith(".woff2") ? "font/woff2" : lowerCase.endsWith(".woff") ? "font/woff" : lowerCase.endsWith(".ttf") ? "font/ttf" : lowerCase.endsWith(".webp") ? "image/webp" : lowerCase.endsWith(".mp3") ? "audio/mpeg" : "application/octet-stream", Key.STRING_CHARSET_NAME, inputStreamOpen);
                    HashMap map = new HashMap();
                    map.put("Access-Control-Allow-Origin", "*");
                    webResourceResponse.setResponseHeaders(map);
                    return webResourceResponse;
                } catch (IOException unused) {
                    Log.w("BCLancador", "asset nao achou: " + path);
                }
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("https://appassets.androidinternal.com") || str.startsWith("file:")) {
                return false;
            }
            Lancador.this.b(str);
            return true;
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Lancador.this.b != null) {
                Lancador.this.b.evaluateJavascript(this.a, null);
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ File a;

        public d(File file) {
            this.a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!Lancador.this.getPackageManager().canRequestPackageInstalls()) {
                    Lancador.this.j0("bcApk('permissao',0,0,'')");
                    Lancador.this.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + Lancador.this.getPackageName())));
                    return;
                }
                Uri uriForFile = FileProvider.getUriForFile(Lancador.this, Lancador.this.getPackageName() + ".provider", this.a);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
                intent.addFlags(268435457);
                Lancador.this.startActivity(intent);
            } catch (Throwable th) {
                Log.e("BCLancador", "instalar", th);
                Lancador.this.j0("bcApk('erro',0,0," + JSONObject.quote(String.valueOf(th.getMessage())) + ")");
                try {
                    Lancador.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://blackcity.shop/BlackCity.apk")).addFlags(268435456));
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static byte[] B0(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static String C0(Context context, String str, String str2, String str3, String str4, String str5) {
        String strG0 = g0(context);
        strG0.hashCode();
        switch (strG0) {
            case "en":
                return str4;
            case "es":
                return str2;
            case "id":
                return str5;
            case "tr":
                return str3;
            default:
                return str;
        }
    }

    public static String D0(byte[] bArr, int i, int i2) {
        try {
            return Charset.forName(Key.STRING_CHARSET_NAME).newDecoder().decode(ByteBuffer.wrap(bArr, i, i2)).toString();
        } catch (Throwable unused) {
            return new String(bArr, i, i2, m);
        }
    }

    public static void F0(Activity activity, String str, int i, String str2) {
        try {
            JSONObject jSONObjectPut = new JSONObject().put("host", str).put("porta", i);
            if (str2 == null) {
                str2 = "";
            }
            activity.getSharedPreferences("bc_lancador", 0).edit().putString("auto_jogar", jSONObjectPut.put("nick", str2).put("t", System.currentTimeMillis()).toString()).putString("auto_senha", v0(activity)).commit();
            f0(activity, str, i);
        } catch (Throwable th) {
            Log.e("BCLancador", "viagem com reinicio", th);
        }
        Fenix.a(activity);
    }

    public static void P(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                P(file2);
            }
        }
        file.delete();
    }

    public static boolean T() {
        try {
            int i = SAMP.a;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject V(String str, int i) {
        DatagramSocket datagramSocket;
        InetAddress byName;
        byte[] bArr;
        int i2;
        String strD0;
        int i3;
        try {
            byName = InetAddress.getByName(str);
            bArr = new byte[]{83, 65, 77, 80, 0, 0, 0, 0, (byte) (i & 255), (byte) ((i >> 8) & 255), 105};
            System.arraycopy(byName.getAddress(), 0, bArr, 4, 4);
            datagramSocket = new DatagramSocket();
        } catch (Throwable unused) {
            datagramSocket = null;
        }
        try {
            datagramSocket.setSoTimeout(1500);
            byte[] bArr2 = new byte[2048];
            DatagramPacket datagramPacket = new DatagramPacket(bArr2, 2048);
            long jElapsedRealtime = 0;
            int i4 = 0;
            boolean z = false;
            for (i2 = 3; i4 < i2 && !z; i2 = 3) {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                datagramSocket.send(new DatagramPacket(bArr, 11, byName, i));
                try {
                    datagramSocket.receive(datagramPacket);
                    z = datagramPacket.getLength() > 16;
                } catch (SocketTimeoutException unused2) {
                }
                i4++;
            }
            if (!z) {
                datagramSocket.close();
                return null;
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            int i5 = (bArr2[12] & UByte.MAX_VALUE) | ((bArr2[13] & UByte.MAX_VALUE) << 8);
            int i6 = (bArr2[14] & UByte.MAX_VALUE) | ((bArr2[15] & UByte.MAX_VALUE) << 8);
            int i7 = (bArr2[16] & UByte.MAX_VALUE) | ((bArr2[17] & UByte.MAX_VALUE) << 8) | ((bArr2[18] & UByte.MAX_VALUE) << 16) | ((bArr2[19] & UByte.MAX_VALUE) << 24);
            String str2 = (i7 <= 0 || i7 >= 200 || 20 + i7 > datagramPacket.getLength()) ? "" : new String(bArr2, 20, i7, m);
            if (i7 <= 0 || i7 >= 200) {
                strD0 = "";
            } else {
                int i8 = 20 + i7;
                int i9 = i7 + 24;
                if (i9 <= datagramPacket.getLength() && (i3 = ((bArr2[i7 + 21] & UByte.MAX_VALUE) << 8) | (bArr2[i8] & UByte.MAX_VALUE) | ((bArr2[i7 + 22] & UByte.MAX_VALUE) << 16) | ((bArr2[i7 + 23] & UByte.MAX_VALUE) << 24)) > 0 && i3 < 400 && i9 + i3 <= datagramPacket.getLength()) {
                    strD0 = D0(bArr2, i9, i3);
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("online", i5);
            jSONObject.put("max", i6);
            jSONObject.put("nome", str2);
            jSONObject.put("ping", jElapsedRealtime2);
            jSONObject.put("modo", strD0);
            String upperCase = strD0.toUpperCase(Locale.ROOT);
            if (upperCase.startsWith("MANUTENCAO") || upperCase.startsWith("MANUTENÇÃO")) {
                jSONObject.put("manut", true);
                int iIndexOf = strD0.indexOf(124);
                jSONObject.put("manut_msg", iIndexOf >= 0 ? strD0.substring(iIndexOf + 1).trim() : "");
            }
            datagramSocket.close();
            return jSONObject;
        } catch (Throwable unused3) {
            if (datagramSocket == null) {
                return null;
            }
            datagramSocket.close();
            return null;
        }
    }

    public static void X(File file, File file2, Set set) throws IOException {
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
        String str = file2.getCanonicalPath() + File.separator;
        byte[] bArr = new byte[65536];
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return;
                }
                File file3 = new File(file2, nextEntry.getName());
                if (file3.getCanonicalPath().startsWith(str) && (set == null || !set.contains(nextEntry.getName()) || !file3.isFile() || file3.length() <= 0)) {
                    if (nextEntry.isDirectory()) {
                        file3.mkdirs();
                    } else {
                        file3.getParentFile().mkdirs();
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        while (true) {
                            try {
                                int i = zipInputStream.read(bArr);
                                if (i <= 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i);
                                }
                            } finally {
                            }
                        }
                        fileOutputStream.close();
                    }
                }
            } catch (Throwable th) {
                zipInputStream.close();
                throw th;
            }
        }
    }

    public static void e0(File file, String str) throws Exception {
        File file2 = new File(file.getPath() + ".tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(str.getBytes(Key.STRING_CHARSET_NAME));
            fileOutputStream.close();
            if (file2.renameTo(file)) {
                return;
            }
            file.delete();
            if (file2.renameTo(file)) {
                return;
            }
            throw new Exception("não gravou " + file);
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    public static void f0(Context context, String str, int i) throws Exception {
        File file = new File(q0(context), "SAMP/settings.json");
        JSONObject jSONObject = new JSONObject(k0(file));
        jSONObject.getJSONObject("client").getJSONObject("server").put("host", str).put("port", i);
        e0(file, jSONObject.toString(4));
        context.getSharedPreferences("samp_server", 0).edit().putString("host", str).putString("port", String.valueOf(i)).apply();
        context.getSharedPreferences("bc_lancador", 0).edit().putString("host", str).putInt("porta", i).apply();
    }

    public static String g0(Context context) {
        String language = "";
        try {
            language = context.getSharedPreferences("bc_idioma", 0).getString("idioma", "");
        } catch (Throwable unused) {
        }
        if (language == null || language.isEmpty()) {
            language = Locale.getDefault().getLanguage();
            if ("in".equals(language)) {
                language = "id";
            } else if ("fr".equals(language)) {
                language = "en";
            }
        }
        return ("es".equals(language) || "tr".equals(language) || "en".equals(language) || "id".equals(language)) ? language : "pt";
    }

    public static String k0(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return new String(B0(fileInputStream), Key.STRING_CHARSET_NAME);
        } finally {
            fileInputStream.close();
        }
    }

    public static String o0(String str) {
        return str.replace('\\', '/').toLowerCase(Locale.ROOT);
    }

    public static File q0(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        return externalFilesDir != null ? externalFilesDir : context.getFilesDir();
    }

    public static String t0(Context context, String str, int i) {
        try {
            f0(context, str, i);
            String strV0 = v0(context);
            synchronized (Lancador.class) {
                if (strV0.isEmpty()) {
                    strV0 = null;
                }
                n = strV0;
                p = true;
            }
            return "";
        } catch (Throwable th) {
            Log.e("BCLancador", "preparar viagem", th);
            return C0(context, "Não deu pra preparar a viagem: ", "No se pudo preparar el viaje: ", "Yolculuk hazırlanamadı: ", "Could not prepare the trip: ", "Gagal menyiapkan perjalanan: ") + th.getMessage();
        }
    }

    public static String v0(Context context) {
        String string = o;
        if (string == null || string.isEmpty()) {
            string = context.getSharedPreferences("bc_lancador", 0).getString("senha", "");
        }
        return string == null ? "" : string;
    }

    public static synchronized String w0(String str) {
        if (n != null && str != null) {
            boolean zContains = str.contains("Cadastro");
            if (!str.contains("Login") && !zContains) {
                return null;
            }
            if (zContains && !p) {
                return null;
            }
            String str2 = n;
            n = null;
            return str2;
        }
        return null;
    }

    public static String y0(File file) throws NoSuchAlgorithmException, IOException {
        int i;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[65536];
        while (true) {
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            } catch (Throwable th) {
                fileInputStream.close();
                throw th;
            }
        }
        fileInputStream.close();
        StringBuilder sb = new StringBuilder();
        for (byte b2 : messageDigest.digest()) {
            sb.append(String.format("%02x", Byte.valueOf(b2)));
        }
        return sb.toString();
    }

    public static boolean z0() {
        if (T()) {
            return false;
        }
        try {
            String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
            if (strArr == null || strArr.length <= 0) {
                return Process.is64Bit();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void A0() {
        TelaCheia.aplicar(this);
    }

    public final int E0() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final void O(File file, String str, Set set, long[] jArr) {
        int i;
        if (str == null) {
            return;
        }
        String strReplace = str.replace('\\', '/');
        while (strReplace.startsWith("/")) {
            strReplace = strReplace.substring(1);
        }
        while (true) {
            if (!strReplace.endsWith("/")) {
                break;
            } else {
                strReplace = strReplace.substring(0, strReplace.length() - 1);
            }
        }
        String lowerCase = strReplace.toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0 || lowerCase.contains(CallerDataConverter.DEFAULT_RANGE_DELIMITER) || lowerCase.contains("/.") || lowerCase.startsWith(".")) {
            return;
        }
        boolean z = false;
        for (String str2 : r) {
            if (lowerCase.startsWith(str2) && lowerCase.length() > str2.length()) {
                z = true;
            }
        }
        if (z) {
            for (String str3 : q) {
                if (lowerCase.equals(str3.toLowerCase(Locale.ROOT))) {
                    return;
                }
            }
            File file2 = new File(file, strReplace);
            if (!file2.isDirectory()) {
                if (!file2.isFile() || set.contains(lowerCase)) {
                    return;
                }
                long length = file2.length();
                if (file2.delete()) {
                    jArr[0] = jArr[0] + length;
                    jArr[1] = jArr[1] + 1;
                    return;
                }
                return;
            }
            File[] fileArrListFiles = file2.listFiles();
            if (fileArrListFiles != null) {
                for (File file3 : fileArrListFiles) {
                    O(file, strReplace + "/" + file3.getName(), set, jArr);
                }
            }
            String[] list = file2.list();
            if (list == null || list.length != 0) {
                return;
            }
            file2.delete();
        }
    }

    public final void Q(String str, File file) throws Throwable {
        int i;
        File file2;
        boolean z;
        long length = file.isFile() ? file.length() : 0L;
        i.c cVarA = f.a(str, length, 15000, 30000);
        try {
            i = cVarA.a;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i == 200) {
                length = 0;
            } else if (i != 206) {
                throw new IOException("HTTP " + cVarA.a);
            }
            if (f.h(cVarA.b)) {
                throw new IOException("veio página HTML (bloqueio da CDN?)");
            }
            long j = cVarA.c;
            long j2 = j >= 0 ? j + length : -1L;
            InputStream inputStream = cVarA.d;
            int i2 = 1;
            int i3 = 0;
            if (length > 0) {
                file2 = file;
                z = true;
            } else {
                file2 = file;
                z = false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2, z);
            try {
                byte[] bArr = new byte[65536];
                long j3 = 0;
                while (true) {
                    int i4 = inputStream.read(bArr);
                    if (i4 <= 0) {
                        fileOutputStream.close();
                        if (j2 > 0 && file.length() != j2) {
                            throw new IOException("cortado");
                        }
                        cVarA.a();
                        return;
                    }
                    if (i2 != 0) {
                        if (f.k(bArr, i4)) {
                            throw new IOException("veio página HTML no lugar do APK");
                        }
                        i2 = i3;
                    }
                    fileOutputStream.write(bArr, i3, i4);
                    byte[] bArr2 = bArr;
                    length += i4;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime - j3 > 250) {
                        try {
                            j0("bcApk('baixando'," + length + "," + j2 + ",'')");
                            j3 = jElapsedRealtime;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream.close();
                            throw th;
                        }
                    }
                    bArr = bArr2;
                    i3 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            cVarA.a();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0311, code lost:
    
        throw new java.lang.Exception(C0(r34, "A internet caiu baixando ", "Se cayó el internet descargando ", "İnternet koptu, indirilen: ", "The internet dropped while downloading ", "Internet terputus saat mengunduh ") + r13 + r24 + ((r28 * 100) / r10) + "%)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03bf, code lost:
    
        r31.delete();
        r10 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03c8, code lost:
    
        if (r15.renameTo(r10) == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03ca, code lost:
    
        r4 = r36[r17] + r10.length();
        r36[r17] = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03d4, code lost:
    
        if (r16 == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x03d6, code lost:
    
        u0("instalando", r13, r4, r37, 0.0d);
        X(r10, p0(), r34.l);
        r10.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x03f3, code lost:
    
        m0(r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03f6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x041d, code lost:
    
        throw new java.lang.Exception(C0(r34, "Não deu pra gravar ", "No se pudo guardar ", "Kaydedilemedi: ", "Could not save ", "Gagal menyimpan ") + r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(JSONObject jSONObject, long[] jArr, long j) throws Exception {
        File file;
        String str;
        File file2;
        int i;
        File file3;
        long j2;
        String str2;
        File file4;
        long j3;
        String str3;
        File file5;
        String str4;
        long j4;
        Lancador lancador;
        List list;
        String str5;
        List listM = f.m(this, jSONObject.getString("url"));
        String strOptString = jSONObject.optString("nome", "arquivo");
        long jOptLong = jSONObject.optLong("tamanho", 0L);
        boolean zOptBoolean = jSONObject.optBoolean("zip", false);
        if (zOptBoolean) {
            file = new File(getCacheDir(), "bc_" + strOptString);
        } else {
            file = new File(p0(), jSONObject.getString("destino"));
        }
        File file6 = new File(file.getPath() + ".part");
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
        String strOptString2 = jSONObject.optString("sha1", "");
        if (zOptBoolean || jOptLong <= 0 || strOptString2.isEmpty() || !file.isFile() || file.length() != jOptLong) {
            str = "BCLancador";
            file2 = file6;
            i = 0;
            file3 = file;
            j2 = jOptLong;
            str2 = strOptString2;
        } else {
            str = "BCLancador";
            file2 = file6;
            i = 0;
            file3 = file;
            j2 = jOptLong;
            u0("conferindo", strOptString, jArr[0], j, 0.0d);
            str2 = strOptString2;
            if (str2.equals(y0(file3))) {
                Log.i(str, "download: " + strOptString + " já estava certo no aparelho (pulado)");
                jArr[0] = jArr[0] + j2;
                m0(jSONObject);
                return;
            }
        }
        long j5 = j2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("anexo");
        if (jSONObjectOptJSONObject == null || zOptBoolean || file2.exists() || !file3.isFile() || file3.length() != jSONObjectOptJSONObject.optLong("tamanho", -1L)) {
            file4 = file3;
        } else {
            file4 = file3;
            if (file4.renameTo(file2)) {
                Log.i(str, "anexo: " + strOptString + " aproveita " + file2.length() + " bytes e baixa só " + (j5 - file2.length()));
            }
        }
        Exception e = null;
        int i2 = i;
        int i3 = i2;
        int i4 = i3;
        while (true) {
            long length = file2.exists() ? file2.length() : 0L;
            if (j5 <= 0 || length <= j5) {
                j3 = length;
            } else {
                file2.delete();
                j3 = 0;
            }
            if (j5 <= 0 || j3 < j5) {
                Iterator it = listM.iterator();
                int i5 = i;
                while (true) {
                    if (!it.hasNext()) {
                        str3 = str2;
                        file5 = file4;
                        str4 = " (";
                        j4 = j5;
                        lancador = this;
                        break;
                    }
                    String[] strArr = (String[]) it.next();
                    long length2 = file2.exists() ? file2.length() : 0L;
                    try {
                        str3 = str2;
                        str4 = " (";
                        file5 = file4;
                        j4 = j5;
                        try {
                            S(strArr[i], file2, strOptString, jArr[i], j);
                            lancador = this;
                        } catch (Exception e2) {
                            e = e2;
                            lancador = this;
                            StringBuilder sb = new StringBuilder();
                            sb.append("download de ");
                            sb.append(strOptString);
                            sb.append(" parou em ");
                            sb.append(f.g(strArr[i]));
                            sb.append(str4);
                            sb.append(!file2.exists() ? file2.length() : 0L);
                            sb.append("/");
                            sb.append(j4);
                            sb.append("): ");
                            sb.append(e.getMessage());
                            Log.w(str, sb.toString());
                            if (file2.exists()) {
                            }
                            if (j5 > 0) {
                            }
                            file4 = file5;
                        }
                        try {
                            f.e(lancador, strArr[1]);
                            i5 = 1;
                        } catch (Exception e3) {
                            e = e3;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("download de ");
                            sb2.append(strOptString);
                            sb2.append(" parou em ");
                            sb2.append(f.g(strArr[i]));
                            sb2.append(str4);
                            sb2.append(!file2.exists() ? file2.length() : 0L);
                            sb2.append("/");
                            sb2.append(j4);
                            sb2.append("): ");
                            sb2.append(e.getMessage());
                            Log.w(str, sb2.toString());
                            if (file2.exists()) {
                            }
                            if (j5 > 0) {
                            }
                            file4 = file5;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str3 = str2;
                        file5 = file4;
                        str4 = " (";
                        j4 = j5;
                    }
                    long length3 = file2.exists() ? file2.length() : 0L;
                    if (j5 > 0) {
                        if (length3 >= j4) {
                            break;
                        }
                        if (length3 > length2) {
                            break;
                        }
                        j5 = j4;
                        file4 = file5;
                        str2 = str3;
                    } else if (i5 != 0) {
                        break;
                    }
                    file4 = file5;
                }
                long length4 = file2.exists() ? file2.length() : 0L;
                if (j5 <= 0 || length4 >= j4) {
                    list = listM;
                    str5 = str3;
                    if (j5 <= 0 && i5 == 0) {
                        if (e != null) {
                            throw e;
                        }
                        throw new Exception("sem endereço pra " + strOptString);
                    }
                } else {
                    int i6 = i4 + 1;
                    int i7 = length4 > j3 ? i : i3 + 1;
                    String str6 = str4;
                    int i8 = i7;
                    List list2 = listM;
                    Z(strOptString, length4, j4, e != null ? String.valueOf(e.getMessage()) : "a conexão fechou antes do fim", i6);
                    if (i8 >= 20 || i6 >= 300) {
                        break;
                    }
                    String str7 = str3;
                    u0("retomando", strOptString, jArr[i] + length4, j, 0.0d);
                    SystemClock.sleep(i8 == 0 ? 800L : Math.min(20000L, i8 * 1500));
                    j5 = j4;
                    i3 = i8;
                    i4 = i6;
                    listM = list2;
                    str2 = str7;
                    file4 = file5;
                }
            } else {
                str5 = str2;
                file5 = file4;
                list = listM;
                j4 = j5;
            }
            u0("conferindo", strOptString, jArr[i] + file2.length(), j, 0.0d);
            if (j5 > 0 && file2.length() != j4) {
                str2 = str5;
            } else if (!str5.isEmpty()) {
                str2 = str5;
                if (str2.equals(y0(file2))) {
                    break;
                }
            } else {
                break;
            }
            int i9 = i2 + 1;
            Log.w(str, "arquivo COMPLETO veio errado (sha1), baixando de novo: " + strOptString);
            Z(strOptString, file2.length(), j4, "sha1 nao bateu", -i9);
            file2.delete();
            if (i9 >= 2) {
                throw new Exception(C0(this, "Arquivo corrompido duas vezes: ", "Archivo dañado dos veces: ", "Dosya iki kez bozuk indi: ", "File came corrupted twice: ", "File rusak dua kali: ") + strOptString);
            }
            j5 = j4;
            i2 = i9;
            listM = list;
            file4 = file5;
        }
    }

    public final void S(String str, File file, String str2, long j, long j2) throws IOException {
        RandomAccessFile randomAccessFile;
        boolean z;
        long j3;
        long j4;
        byte[] bArr;
        long j5 = 0;
        long length = file.exists() ? file.length() : 0L;
        i.c cVarA = f.a(str, length, 15000, 30000);
        try {
            int i = cVarA.a;
            if (i == 200) {
                if (length > 0) {
                    Log.w("BCLancador", "download: " + f.g(str) + " não retomou (200): " + str2 + " recomeça do zero");
                }
                length = 0;
            } else {
                if (i == 416 && length > 0) {
                    return;
                }
                if (i != 206) {
                    throw new Exception("HTTP " + cVarA.a);
                }
            }
            if (f.h(cVarA.b)) {
                throw new Exception(C0(this, "O servidor de download mandou uma página no lugar do arquivo (bloqueio?)", "El servidor de descarga envió una página en lugar del archivo (¿bloqueo?)", "İndirme sunucusu dosya yerine bir sayfa gönderdi (engel?)", "The download server sent a page instead of the file (blocked?)", "Server unduhan mengirim halaman, bukan file (diblokir?)"));
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            BufferedInputStream bufferedInputStream = new BufferedInputStream(cVarA.d);
            try {
                randomAccessFile2.setLength(length);
                randomAccessFile2.seek(length);
                byte[] bArr2 = new byte[65536];
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                boolean z2 = true;
                long j6 = 0;
                while (true) {
                    int i2 = bufferedInputStream.read(bArr2);
                    if (i2 <= 0) {
                        randomAccessFile2.close();
                        return;
                    }
                    if (!z2) {
                        z = z2;
                    } else {
                        if (f.k(bArr2, i2)) {
                            throw new Exception(C0(this, "Veio uma página no lugar do arquivo", "Llegó una página en lugar del archivo", "Dosya yerine bir sayfa geldi", "A page came instead of the file", "Yang datang halaman, bukan file"));
                        }
                        z = false;
                    }
                    randomAccessFile2.write(bArr2, 0, i2);
                    long j7 = j6 + i2;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime2 - j5 > 300) {
                        long j8 = j + length + j7;
                        j3 = length;
                        j4 = j7;
                        randomAccessFile = randomAccessFile2;
                        bArr = bArr2;
                        try {
                            u0("baixando", str2, j8, j2, j7 / Math.max(0.001d, (jElapsedRealtime2 - jElapsedRealtime) / 1000.0d));
                            j5 = jElapsedRealtime2;
                        } catch (Throwable th) {
                            th = th;
                            randomAccessFile.close();
                            throw th;
                        }
                    } else {
                        j3 = length;
                        j4 = j7;
                        randomAccessFile = randomAccessFile2;
                        bArr = bArr2;
                    }
                    j6 = j4;
                    z2 = z;
                    length = j3;
                    randomAccessFile2 = randomAccessFile;
                    bArr2 = bArr;
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = randomAccessFile2;
            }
        } finally {
            cVarA.a();
        }
    }

    public final void U() {
        try {
            File file = new File(p0(), "gta_sa.set");
            if (file.isFile() && file.length() == 167) {
                byte[] bArr = new byte[167];
                FileInputStream fileInputStream = new FileInputStream(file);
                int i = 0;
                while (i < 167) {
                    try {
                        int i2 = fileInputStream.read(bArr, i, 167 - i);
                        if (i2 <= 0) {
                            break;
                        } else {
                            i += i2;
                        }
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                }
                fileInputStream.close();
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                boolean z = byteBufferOrder.getInt(0) == 8 && byteBufferOrder.getInt(15) == 37;
                for (int i3 = 0; z && i3 < 37; i3++) {
                    int i4 = byteBufferOrder.getInt((i3 * 4) + 19);
                    if (i4 < 0 || i4 > 100) {
                        z = false;
                    }
                }
                if (z) {
                    return;
                }
            }
            if (file.exists()) {
                byte[] bArr2 = new byte[167];
                for (int i5 = 0; i5 < 167; i5++) {
                    int i6 = i5 * 2;
                    bArr2[i5] = (byte) Integer.parseInt("080000000ad7233b0000000200000025000000030000006400000064000000000000000200000002000000000000000300000000000000000000000100000050000000500000000100000001000000000000003c0000000000000000000000010000006400000000000000000000001b00000001000000320000003200000023000000460000000100000000000000280000002800000000000000000000000000000000000000".substring(i6, i6 + 2), 16);
                }
                File file2 = new File(file.getPath() + ".tmp");
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(bArr2);
                    fileOutputStream.close();
                    if (!file2.renameTo(file)) {
                        file.delete();
                        file2.renameTo(file);
                    }
                    Log.w("BCLancador", "gta_sa.set fora do formato (tela branca): trocado pelo ultra certo");
                } catch (Throwable th2) {
                    fileOutputStream.close();
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Log.w("BCLancador", "gta_sa.set: " + th3);
        }
    }

    public final boolean W() {
        return new File(p0(), ".bc_dados.json").isFile() && x0().isFile();
    }

    public final void Y() {
        WebView webView = this.b;
        if (webView == null) {
            return;
        }
        try {
            webView.stopLoading();
            this.b.onPause();
            ViewGroup viewGroup = (ViewGroup) this.b.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.b);
            }
            this.b.destroy();
        } catch (Throwable th) {
            Log.e("BCLancador", "desmontar", th);
        }
        this.b = null;
        if (getWindow().getDecorView().findViewWithTag("imperio_carregamento_antecipado") == null) {
            setContentView(CarregamentoAnimado.criar(this));
        }
    }

    public final void Z(String str, long j, long j2, String str2, int i) {
        Log.w("BCLancador", "download: " + str + Stream.ID_UNKNOWN + j + "/" + j2 + " (tentativa " + i + "): " + str2);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.k < 20000) {
            return;
        }
        this.k = jElapsedRealtime;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("arquivo", str);
            jSONObject.put("bytes", j);
            jSONObject.put("total", j2);
            if (str2 == null) {
                str2 = "";
            } else if (str2.length() > 160) {
                str2 = str2.substring(0, 160);
            }
            jSONObject.put("erro", str2);
            jSONObject.put("tentativa", i);
            m.J(this, "download", jSONObject);
        } catch (Throwable unused) {
        }
    }

    public final void a() {
        try {
            Intent intent = new Intent();
            intent.setClassName(getPackageName(), "com.arizona.game.GTASA");
            if (getIntent() != null && getIntent().getExtras() != null) {
                intent.putExtras(getIntent().getExtras());
            }
            startActivity(intent);
        } catch (Throwable th) {
            Log.e("BCLancador", "não abriu o jogo", th);
        }
        finish();
    }

    public final String a0() {
        for (String str : q) {
            File file = new File(p0(), str);
            if (!file.isFile() || file.length() == 0) {
                return str;
            }
        }
        return null;
    }

    public final void b(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Throwable th) {
            Log.e("BCLancador", "link", th);
        }
    }

    public final void b0(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray;
        File[] fileArrListFiles;
        File[] fileArr;
        int i;
        File[] fileArr2;
        try {
            if (!y7.c && this.g == null && y7.b(p0()).length() <= 0 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("arquivos")) != null && jSONArrayOptJSONArray.length() >= 10) {
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    String strOptString = jSONObject2.optString("destino", "");
                    if (strOptString.length() != 0) {
                        String strOptString2 = jSONObject2.optString("formato", "todos");
                        if (jSONObject2.has("compat") || !(strOptString2.equals("todos") || strOptString2.equals(str))) {
                            hashSet2.add(o0(strOptString));
                        } else {
                            hashSet.add(o0(strOptString));
                        }
                    }
                }
                if (!hashSet.contains("texdb/txd/txd." + str + ".dat")) {
                    Log.w("BCLancador", "faxina: o manifesto não tem o txd." + str + ".dat: não mexi");
                    return;
                }
                File fileP0 = p0();
                long[] jArr = {0, 0};
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (!hashSet.contains(str2)) {
                        O(fileP0, str2, hashSet, jArr);
                    }
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("faxina");
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("apagar") : null;
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                        O(fileP0, jSONArrayOptJSONArray2.optString(i3, ""), hashSet, jArr);
                    }
                }
                File[] fileArrListFiles2 = new File(fileP0, "texdb").listFiles();
                if (fileArrListFiles2 != null) {
                    int length = fileArrListFiles2.length;
                    int i4 = 0;
                    while (i4 < length) {
                        File file = fileArrListFiles2[i4];
                        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            int length2 = fileArrListFiles.length;
                            fileArr = fileArrListFiles2;
                            int i5 = 0;
                            while (i5 < length2) {
                                File file2 = fileArrListFiles[i5];
                                if (file2.isFile()) {
                                    i = length;
                                    fileArr2 = fileArrListFiles;
                                    if (file2.getName().toLowerCase(Locale.ROOT).endsWith(".dat")) {
                                        O(fileP0, "texdb/" + file.getName() + "/" + file2.getName(), hashSet, jArr);
                                    }
                                } else {
                                    i = length;
                                    fileArr2 = fileArrListFiles;
                                }
                                i5++;
                                length = i;
                                fileArrListFiles = fileArr2;
                            }
                        } else {
                            fileArr = fileArrListFiles2;
                        }
                        i4++;
                        fileArrListFiles2 = fileArr;
                        length = length;
                    }
                }
                File[] fileArrListFiles3 = new File(fileP0, "anim").listFiles();
                if (fileArrListFiles3 != null) {
                    for (File file3 : fileArrListFiles3) {
                        if (file3.isFile() && file3.getName().toLowerCase(Locale.ROOT).endsWith(".img")) {
                            O(fileP0, "anim/" + file3.getName(), hashSet, jArr);
                        }
                    }
                }
                int iE0 = E0();
                File[] fileArrListFiles4 = new File(fileP0, "apk").listFiles();
                if (fileArrListFiles4 != null && iE0 > 0) {
                    for (File file4 : fileArrListFiles4) {
                        Matcher matcher = Pattern.compile("BlackCity_(\\d{1,6})\\.apk(\\.part)?").matcher(file4.getName());
                        if (file4.isFile() && matcher.matches() && Integer.parseInt(matcher.group(1)) <= iE0) {
                            long length3 = file4.length();
                            if (file4.delete()) {
                                jArr[0] = jArr[0] + length3;
                                jArr[1] = jArr[1] + 1;
                            }
                        }
                    }
                }
                String str3 = "faxina: apagou " + jArr[1] + " arquivos, " + String.format(Locale.ROOT, "%.1f", Double.valueOf(jArr[0] / 1048576.0d)) + " MB (dados v" + jSONObject.optInt("versao", 0) + ", formato " + str + ")";
                Log.i("BCLancador", str3);
                if (jArr[1] > 0) {
                    this.c.edit().putString("faxina_ultima", str3).putLong("faxina_total", this.c.getLong("faxina_total", 0L) + jArr[0]).apply();
                }
            }
        } catch (Throwable th) {
            Log.e("BCLancador", "faxina", th);
        }
    }

    public final void c0() {
        try {
            File file = new File(p0(), "SAMP/fonts");
            File file2 = new File(file, "bc_roboto.ttf");
            InputStream inputStreamOpen = getAssets().open("bc_lancador/RobotoCondensed-Bold.ttf");
            byte[] bArrB0 = B0(inputStreamOpen);
            inputStreamOpen.close();
            if (file2.isFile() && file2.length() == bArrB0.length) {
                return;
            }
            file.mkdirs();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(bArrB0);
                fileOutputStream.close();
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            Log.w("BCLancador", "fonte do jogo: " + th2);
        }
    }

    public final String d0() {
        String str = "";
        String str2 = this.j;
        if (str2 != null) {
            return str2;
        }
        boolean z = true;
        try {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            int[] iArr = new int[2];
            EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
            EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
            String strGlGetString = GLES20.glGetString(7939);
            if (strGlGetString != null) {
                str = strGlGetString;
            }
            String strGlGetString2 = GLES20.glGetString(7937);
            Log.i("BCLancador", "GPU: " + strGlGetString2);
            m6.j(this, strGlGetString2);
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
            EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
            EGL14.eglTerminate(eGLDisplayEglGetDisplay);
        } catch (Throwable th) {
            Log.e("BCLancador", "gpu", th);
        }
        boolean zContains = str.contains("GL_IMG_texture_compression_pvrtc");
        if (!str.contains("GL_EXT_texture_compression_s3tc") && !str.contains("GL_EXT_texture_compression_dxt1")) {
            z = false;
        }
        boolean zContains2 = str.contains("GL_AMD_compressed_ATC_texture");
        if (zContains) {
            this.j = "pvr";
        } else if (z || zContains2) {
            this.j = "dxt";
        } else {
            this.j = "etc";
        }
        Log.i("BCLancador", "formato de textura: " + this.j + " (pvrtc " + zContains + ", s3tc " + z + ", atc " + zContains2 + ")");
        return this.j;
    }

    public final JSONObject h0() {
        try {
            return new JSONObject(k0(new File(p0(), ".bc_dados.json")));
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public final void i0(File file) {
        this.a.post(new d(file));
    }

    public final void j0(String str) {
        this.a.post(new c(str));
    }

    public final void l0(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = jSONObject.getJSONArray("arquivos");
            String strD0 = d0();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                if (!jSONObject3.has("compat")) {
                    String strOptString = jSONObject3.optString("formato", "todos");
                    String strOptString2 = jSONObject3.optString("destino", "");
                    if (strOptString.equals("todos") || strOptString.equals(strD0)) {
                        if (strOptString2.length() <= 0) {
                            strOptString2 = "zip:" + jSONObject3.optString("nome");
                        }
                        jSONObject2.put(strOptString2, jSONObject3.optString("sha1", ""));
                    }
                }
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("versao", jSONObject.optInt("versao", 1));
            jSONObject4.put("marca", 2);
            jSONObject4.put("formato", strD0);
            jSONObject4.put("sha1", jSONObject2);
            e0(new File(p0(), ".bc_dados.json"), jSONObject4.toString());
            this.c.edit().putInt("versao_dados", jSONObject.optInt("versao", 1)).apply();
        } catch (Throwable th) {
            Log.e("BCLancador", "marcar", th);
        }
    }

    public final synchronized void m0(JSONObject jSONObject) {
        File file;
        try {
            file = new File(p0(), ".bc_dados.json");
        } finally {
        }
        if (file.isFile()) {
            JSONObject jSONObject2 = new JSONObject(k0(file));
            if (jSONObject2.optInt("marca", 0) < 2) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("sha1");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            String strOptString = jSONObject.optString("destino", "");
            if (strOptString.length() <= 0) {
                strOptString = "zip:" + jSONObject.optString("nome");
            }
            jSONObjectOptJSONObject.put(strOptString, jSONObject.optString("sha1", ""));
            e0(file, jSONObject2.toString());
        }
    }

    public final void n0() {
        WebView webView = new WebView(this);
        this.b = webView;
        webView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        WebSettings settings = this.b.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMixedContentMode(0);
        this.b.addJavascriptInterface(new Js(this, null), "BCL");
        this.b.setWebChromeClient(new a());
        this.b.setWebViewClient(new b());
        setContentView(this.b);
        d6.c(this.b);
        this.b.loadUrl("file:///android_asset/bc_lancador/index.html");
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.b != null) {
            j0("bcVoltar()");
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CacheExtra.start(this);
        AtualizadorApk.iniciar(this);
        AtualizadorApk.iniciar(this);
        AtualizadorApk.iniciar(this);
        HalloweenPatch.recuperar(this);
        d6.a(this);
        j.d(this);
        this.c = getSharedPreferences("bc_lancador", 0);
        try {
            PonteInit.start(this, p0());
        } catch (Throwable th) {
            Log.e("BCLancador", "voltarRio", th);
        }
        try {
            SharedPreferences sharedPreferences = getSharedPreferences("samp_settings", 0);
            if (!"full".equals(sharedPreferences.getString("files_type", ""))) {
                sharedPreferences.edit().putString("files_type", "full").apply();
            }
        } catch (Throwable unused) {
        }
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        getWindow().setSoftInputMode(32);
        A0();
        try {
            n0();
            j.c(this, E0(), false, null);
        } catch (Throwable th2) {
            Log.e("BCLancador", "a WebView não abriu: jogo direto", th2);
            a();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            A0();
            AtualizadorApk.aoFocar(this);
            AtualizadorApk.aoFocar(this);
            AtualizadorApk.aoFocar(this);
        }
    }

    public final File p0() {
        File externalFilesDir = getExternalFilesDir(null);
        return externalFilesDir != null ? externalFilesDir : getFilesDir();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject r0(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray;
        String str;
        String str2;
        String str3;
        String strD0 = d0();
        b0(jSONObject, strD0);
        JSONObject jSONObjectH0 = h0();
        boolean z = false;
        String str4 = "sha1";
        JSONObject jSONObjectOptJSONObject = jSONObjectH0.optInt("marca", 0) >= 2 ? jSONObjectH0.optJSONObject("sha1") : null;
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = jSONObject.getJSONArray("arquivos");
        int i = 0;
        long jOptLong = 0;
        while (i < jSONArray3.length()) {
            JSONObject jSONObject2 = jSONArray3.getJSONObject(i);
            if (jSONObject2.has("compat")) {
                str3 = strD0;
                jSONArray = jSONArray3;
                str2 = str4;
            } else {
                String strOptString = jSONObject2.optString("formato", "todos");
                if (strOptString.equals("todos") || strOptString.equals(strD0)) {
                    String strOptString2 = jSONObject2.optString(str4, "");
                    String strOptString3 = jSONObject2.optString("destino", "");
                    boolean zOptBoolean = jSONObject2.optBoolean("zip", z);
                    if ("gta_sa.set".equals(strOptString3) && m6.w(this)) {
                        jSONArray = jSONArray3;
                        if (new File(p0(), strOptString3).length() == 167) {
                            str3 = strD0;
                        }
                    } else {
                        jSONArray = jSONArray3;
                    }
                    if (strOptString3.length() > 0) {
                        str2 = str4;
                        str = strOptString3;
                    } else {
                        str = "zip:" + jSONObject2.optString("nome");
                        str2 = str4;
                    }
                    if (jSONObjectOptJSONObject == null || strOptString2.length() <= 0 || !strOptString2.equals(jSONObjectOptJSONObject.optString(str, ""))) {
                        str3 = strD0;
                    } else if (zOptBoolean) {
                        str3 = strD0;
                    } else {
                        str3 = strD0;
                        if (new File(p0(), strOptString3).length() == jSONObject2.optLong("tamanho", -1L)) {
                        }
                    }
                    if (zOptBoolean || strOptString3.length() <= 0 || jSONObjectOptJSONObject != null || new File(p0(), strOptString3).length() != jSONObject2.optLong("tamanho", -1L)) {
                        jSONArray2.put(jSONObject2);
                        jOptLong += jSONObject2.optLong("tamanho", 0L);
                    }
                }
                str2 = str4;
            }
            i++;
            strD0 = str3;
            jSONArray3 = jSONArray;
            str4 = str2;
            z = false;
        }
        String str5 = strD0;
        this.h = jSONArray2;
        this.i = jSONObject.optInt("versao", 1);
        long availableBytes = new StatFs(p0().getPath()).getAvailableBytes();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("formato", str5);
        jSONObject3.put("versao", this.i);
        jSONObject3.put("qtd", jSONArray2.length());
        jSONObject3.put("total", jOptLong);
        jSONObject3.put("livre", availableBytes);
        if (jSONArray2.length() == 0) {
            l0(jSONObject);
        }
        return jSONObject3;
    }

    public final void s0(String str) throws Exception {
        JSONObject jSONObject;
        File file;
        File file2;
        String string;
        String str2;
        File file3;
        String str3;
        y7.i(p0());
        this.g = null;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str.contains("?") ? "&" : "?");
        sb.append("t=");
        sb.append(System.currentTimeMillis());
        JSONObject jSONObject2 = new JSONObject(f.l(this, sb.toString()));
        String strOptString = jSONObject2.optString("mapa", "");
        if (!strOptString.matches("[a-z0-9]{1,24}")) {
            throw new Exception(C0(this, "Conjunto de dados inválido.", "Conjunto de datos inválido.", "Geçersiz veri paketi.", "Invalid data package.", "Paket data tidak valid."));
        }
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("requer");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (new File(p0(), next).length() != jSONObjectOptJSONObject.getJSONObject(next).optLong("tamanho", -1L)) {
                    throw new Exception(C0(this, "Esta cidade ainda não foi atualizada pros dados novos do jogo (", "Esta ciudad todavía no se actualizó a los datos nuevos del juego (", "Bu şehir henüz yeni oyun verilerine güncellenmedi (", "This city has not been updated to the new game data yet (", "Kota ini belum diperbarui ke data game baru (") + next + ")" + C0(this, ". Avise a staff.", ". Avisa al staff.", ". Yetkililere haber ver.", ". Tell the staff.", ". Beri tahu staff."));
                }
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("anexo_txd");
        long j = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.getLong("base") : -1L;
        if (jSONObjectOptJSONObject2 != null) {
            File file4 = new File(p0(), "texdb/txd/txd." + d0() + ".dat");
            if (file4.length() != j) {
                throw new Exception(C0(this, "As texturas deste celular estão numa versão diferente (", "Las texturas de este celular están en otra versión (", "Bu telefondaki dokular farklı bir sürümde (", "This phone's textures are on a different version (", "Tekstur ponsel ini versinya berbeda (") + file4.length() + ")" + C0(this, ". Atualize os dados do jogo e tente de novo.", ". Actualiza los datos del juego e intenta de nuevo.", ". Oyun verilerini güncelle ve tekrar dene.", ". Update the game data and try again.", ". Perbarui data game lalu coba lagi."));
            }
        }
        File file5 = new File(y7.g(p0()), strOptString);
        File file6 = new File(file5, ".marca.json");
        try {
            jSONObject = new JSONObject(k0(file6));
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        JSONArray jSONArray = jSONObject2.getJSONArray("arquivos");
        JSONArray jSONArray2 = new JSONArray();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str4 = strOptString;
        int i = 0;
        long jOptLong = 0;
        while (true) {
            long j2 = j;
            JSONObject jSONObject3 = jSONObjectOptJSONObject2;
            JSONObject jSONObject4 = jSONObject2;
            if (i > jSONArray.length()) {
                File file7 = file6;
                File file8 = file5;
                long j3 = jOptLong;
                String str5 = str4;
                if (j3 > 0) {
                    long availableBytes = new StatFs(p0().getPath()).getAvailableBytes();
                    if (availableBytes < 157286400 + j3) {
                        throw new Exception(C0(this, "Sem espaço no celular: precisa de %d MB livres (tem %d MB).", "Sin espacio en el celular: necesitas %d MB libres (tienes %d MB).", "Telefonda yer yok: %d MB boş alan gerekli (şu an %d MB).", "Not enough space on the phone: %d MB free needed (you have %d MB).", "Ruang ponsel kurang: perlu %d MB kosong (ada %d MB).").replaceFirst(TimeModel.NUMBER_FORMAT, String.valueOf((j3 >> 20) + 150)).replaceFirst(TimeModel.NUMBER_FORMAT, String.valueOf(availableBytes >> 20)));
                    }
                    long[] jArr = {0};
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        R((JSONObject) arrayList.get(i2), jArr, j3);
                        jSONObject.put((String) arrayList2.get(i2), ((JSONObject) arrayList.get(i2)).optString("sha1", ""));
                        file8.mkdirs();
                        e0(file7, jSONObject.toString());
                        i2++;
                        jArr = jArr;
                    }
                }
                u0("instalando", jSONObject4.optString("nome", str5), j3, j3, 0.0d);
                if (jSONObject3 != null) {
                    file = new File(file8, "_anexo/" + jSONObject3.optString("nome", "anexo_txd.bin"));
                } else {
                    file = null;
                }
                y7.h(p0(), str5, jSONArray2, file, j2);
                this.g = str5;
                return;
            }
            JSONObject jSONObject5 = i < jSONArray.length() ? jSONArray.getJSONObject(i) : jSONObject3;
            if (jSONObject5 == null) {
                file2 = file6;
                file3 = file5;
            } else {
                file2 = file6;
                if (i < jSONArray.length()) {
                    string = jSONObject5.getString("destino");
                } else {
                    string = "_anexo/" + jSONObject5.optString("nome", "anexo_txd.bin");
                }
                str2 = string;
                if (str2.contains(CallerDataConverter.DEFAULT_RANGE_DELIMITER) || str2.startsWith("/")) {
                    break;
                }
                if (i < jSONArray.length()) {
                    jSONArray2.put(str2);
                }
                File file9 = new File(file5, str2);
                if (file9.isFile()) {
                    file3 = file5;
                    if (file9.length() != jSONObject5.optLong("tamanho", -2L) || !jSONObject5.optString("sha1", "").equals(jSONObject.optString(str2, ""))) {
                    }
                    i++;
                    str4 = str3;
                    j = j2;
                    jSONObjectOptJSONObject2 = jSONObject3;
                    jSONObject2 = jSONObject4;
                    file6 = file2;
                    file5 = file3;
                } else {
                    file3 = file5;
                }
                JSONObject jSONObject6 = new JSONObject(jSONObject5.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("mapas/");
                str3 = str4;
                sb2.append(str3);
                sb2.append("/");
                sb2.append(str2);
                jSONObject6.put("destino", sb2.toString());
                arrayList.add(jSONObject6);
                arrayList2.add(str2);
                jOptLong += jSONObject5.optLong("tamanho", 0L);
                i++;
                str4 = str3;
                j = j2;
                jSONObjectOptJSONObject2 = jSONObject3;
                jSONObject2 = jSONObject4;
                file6 = file2;
                file5 = file3;
            }
            str3 = str4;
            i++;
            str4 = str3;
            j = j2;
            jSONObjectOptJSONObject2 = jSONObject3;
            jSONObject2 = jSONObject4;
            file6 = file2;
            file5 = file3;
        }
        throw new Exception(C0(this, "Caminho inválido no conjunto: ", "Ruta inválida en el paquete: ", "Pakette geçersiz yol: ", "Invalid path in the package: ", "Jalur tidak valid di paket: ") + str2);
    }

    public final void u0(String str, String str2, long j, long j2, double d2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fase", str);
            jSONObject.put("arquivo", str2);
            jSONObject.put("feito", j);
            jSONObject.put("total", j2);
            jSONObject.put("vel", (long) d2);
            j0("bcProgresso(" + jSONObject + ")");
        } catch (Throwable unused) {
        }
    }

    public final File x0() {
        return new File(p0(), "SAMP/settings.json");
    }
}
