package com.blackcity.ui;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import bc.a6;
import bc.f9;
import bc.gj;
import com.bumptech.glide.load.Key;
import com.sampmobilerp.game.SAMP;
import com.sampmobilerp.game.ui.UI;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.schabi.newpipe.extractor.stream.Stream;

/* loaded from: classes.dex */
abstract class Ajustes {
    public static Activity e;
    public static JSONObject h;
    public static boolean i;
    public static boolean j;
    public static long l;
    public static long n;
    public static long p;
    public static boolean q;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final int[] b = {1, 0, 2};
    public static final int[] c = {30, 60, 90, 120};
    public static final Object[][] d = {new Object[]{"cam_sens", 0, 100, 50}, new Object[]{"mira_sens", 20, 300, 100}, new Object[]{"toque_x", 0, 100, 50}, new Object[]{"toque_y", 0, 100, 50}, new Object[]{"inverter", 0, 1, 0}, new Object[]{"vibrar_jogo", 0, 1, 1}, new Object[]{"escalar", 0, 1, 1}, new Object[]{"dist", 50, 2000, 800}, new Object[]{"proporcao", 0, 6, 0}, new Object[]{"sombras", 0, 2, 1}, new Object[]{"reflexos", 0, 3, 1}, new Object[]{"efeitos", 0, 3, 2}, new Object[]{"brilho", 0, 100, 60}, new Object[]{"desempenho", 0, 1, 0}, new Object[]{"fps_limite", 0, 3, 1}, new Object[]{"mostrar_fps", 0, 1, 0}, new Object[]{"fps_valor", 30, 120, 60}, new Object[]{"mira_propria", 0, 1, 0}, new Object[]{"mira_estilo", 0, 4, 0}, new Object[]{"mira_cor", 0, 5, 0}, new Object[]{"mira_tam", 0, 2, 1}, new Object[]{"acerto", 0, 1, 1}, new Object[]{"acerto_som", 0, 2, 0}, new Object[]{"acerto_vibrar", 0, 1, 1}, new Object[]{"abate", 0, 1, 1}, new Object[]{"dano_num", 0, 1, 1}, new Object[]{"hud_limpa", 0, 1, 0}, new Object[]{"volante", 0, 2, 0}, new Object[]{"moto_dir", 0, 1, 0}, new Object[]{"teclado_pc", 0, 1, 0}, new Object[]{"teclado_mouse", 0, 2, 0}, new Object[]{"microfone", 0, 2, 0}, new Object[]{"vol_efeitos", 0, 100, 100}, new Object[]{"vol_musica", 0, 100, 100}, new Object[]{"vol_voz", 0, 100, 100}};
    public static int f = -1;
    public static JSONObject g = new JSONObject();
    public static int k = -1;
    public static String m = "";
    public static String o = "";
    public static final Runnable r = new a();
    public static final Runnable s = new b();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            long jMin;
            try {
                if (Ajustes.N(2)) {
                    int iNPedidosMenu = Ajustes.nPedidosMenu();
                    if (Ajustes.k < 0) {
                        int unused = Ajustes.k = iNPedidosMenu;
                    } else if (iNPedidosMenu != Ajustes.k) {
                        int unused2 = Ajustes.k = iNPedidosMenu;
                        Ajustes.a();
                    }
                    jMin = 120;
                } else {
                    jMin = 200;
                }
                if (f9.r() && Ajustes.N(8)) {
                    f9.c(Math.round(Ajustes.nLer(7)), Ajustes.nLer(5), Ajustes.nLer(6));
                    jMin = Math.min(jMin, f9.o() ? 33L : 100L);
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (Ajustes.o.length() > 0 && !Ajustes.q && jUptimeMillis - Ajustes.p >= 2000) {
                    long unused3 = Ajustes.p = jUptimeMillis;
                    if (SomCombate.c()) {
                        Ajustes.F();
                    }
                }
                if (f9.p() && jUptimeMillis - Ajustes.n >= 500 && Ajustes.N(1)) {
                    long unused4 = Ajustes.n = jUptimeMillis;
                    f9.l(Ajustes.nLer(4));
                }
            } catch (Throwable th) {
                Log.w("BCUI", "ajustes vigia: " + th);
                jMin = 1000;
            }
            Ajustes.a.postDelayed(this, jMin);
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Ajustes.F();
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.startsWith("mira") || this.a.startsWith("acerto") || this.a.equals("abate") || this.a.equals("dano_num") || this.a.equals("mostrar_fps")) {
                f9.d(Ajustes.P("mira_propria") == 1, Ajustes.P("mira_estilo"), Ajustes.P("mira_cor"), Ajustes.P("mira_tam"), Ajustes.P("acerto") == 1, Ajustes.P("acerto_vibrar") == 1, Ajustes.P("abate") == 1, Ajustes.P("dano_num") == 1, Ajustes.P("mostrar_fps") == 1);
            }
            if (this.a.startsWith("acerto") || this.a.equals("abate") || this.a.equals("mostrar_fps")) {
                Ajustes.F();
            }
            if (this.a.equals("volante") || this.a.equals("moto_dir")) {
                PainelVeiculo.X();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized String A() {
        JSONObject jSONObject;
        try {
            r();
            J();
            jSONObject = new JSONObject();
            int i2 = f;
            if (i2 < 0) {
                i2 = 0;
            }
            jSONObject.put("cap", i2 | 7168);
            JSONObject jSONObject2 = new JSONObject();
            for (Object[] objArr : d) {
                Object obj = objArr[0];
                jSONObject2.put((String) obj, P((String) obj));
            }
            jSONObject.put("v", jSONObject2);
            jSONObject.put("aba", m);
            m = "";
        } catch (Throwable unused) {
            return "{\"cap\":0,\"v\":{}}";
        }
        return jSONObject.toString();
    }

    public static void B(String str, int i2) {
        try {
            File file = new File(I(), "SAMP/settings.json");
            if (file.isFile()) {
                JSONObject jSONObject = new JSONObject(C(file));
                JSONObject jSONObject2 = jSONObject.getJSONObject("client").getJSONObject("settings");
                if (jSONObject2.optInt(str, Integer.MIN_VALUE) == i2) {
                    return;
                }
                jSONObject2.put(str, i2);
                v(file, jSONObject.toString(4).replace("\\/", "/"));
            }
        } catch (Throwable th) {
            Log.w("BCUI", "settings.json: " + th);
        }
    }

    public static String C(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    String string = byteArrayOutputStream.toString(Key.STRING_CHARSET_NAME);
                    fileInputStream.close();
                    return string;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int D(String str) {
        try {
            if (str.equals("desempenho")) {
                return h != null ? 1 : 0;
            }
            if (str.equals("fps_valor")) {
                int iW = w();
                if (iW >= 20) {
                    return iW;
                }
                return -1;
            }
            if (str.equals("fps_limite")) {
                int iW2 = w();
                for (int length = c.length - 1; length >= 0; length--) {
                    if (iW2 >= c[length]) {
                        return length;
                    }
                }
                return iW2 > 0 ? 0 : -1;
            }
            if (str.equals("vol_efeitos")) {
                return SomCombate.e(0);
            }
            if (str.equals("vol_musica")) {
                return SomCombate.e(1);
            }
            if (str.equals("vol_voz") || !J()) {
                return -1;
            }
            switch (str) {
                case "cam_sens":
                    if (N(1)) {
                        return Math.round(nLer(0));
                    }
                    return -1;
                case "mira_sens":
                    if (N(64)) {
                        return Math.round(nLer(1));
                    }
                    return -1;
                case "dist":
                    if (N(2)) {
                        return Math.round(nLer(2));
                    }
                    return -1;
                case "proporcao":
                    if (N(2)) {
                        return Math.round(nLer(3));
                    }
                    return -1;
                case "efeitos":
                    if (N(16)) {
                        return Math.round(nLer(8));
                    }
                    return -1;
                case "toque_x":
                    if (N(1)) {
                        return nAjuste(25);
                    }
                    return -1;
                case "toque_y":
                    if (N(1)) {
                        return nAjuste(26);
                    }
                    return -1;
                case "inverter":
                    if (N(1)) {
                        return nAjuste(15);
                    }
                    return -1;
                case "vibrar_jogo":
                    if (N(1)) {
                        return nAjuste(29);
                    }
                    return -1;
                case "escalar":
                    if (N(1)) {
                        return nAjuste(35);
                    }
                    return -1;
                case "sombras":
                    if (N(1)) {
                        return nAjuste(5);
                    }
                    return -1;
                case "reflexos":
                    if (N(1)) {
                        return nAjuste(7);
                    }
                    return -1;
                case "brilho":
                    if (N(1)) {
                        return nAjuste(16);
                    }
                    return -1;
                case "volante":
                    int iNAjuste = N(128) ? nAjuste(3) : -1;
                    if (iNAjuste < 0) {
                        return -1;
                    }
                    int[] iArr = b;
                    if (iNAjuste < iArr.length) {
                        return iArr[iNAjuste];
                    }
                    return -1;
                case "moto_dir":
                    if (N(128)) {
                        return nAjuste(18);
                    }
                    return -1;
                default:
                    return -1;
            }
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static void E(Activity activity) {
        if (i || activity == null) {
            return;
        }
        e = activity;
        i = true;
        try {
            r();
            SharedPreferences sharedPreferences = activity.getSharedPreferences("imperio_fps_migration", 0);
            if (!sharedPreferences.getBoolean("configured_120", false)) {
                B("fps_limit", 120);
                g.remove("fps_valor");
                g.remove("fps_limite");
                x();
                sharedPreferences.edit().putBoolean("configured_120", true).apply();
            }
            J();
            if (!g.has("_dir132")) {
                g.remove("volante");
                g.remove("moto_dir");
                g.put("_dir132", 1);
                x();
            }
            p();
            o();
            if (!g.has("volante")) {
                n("volante", 0, false);
            }
            if (!g.has("moto_dir")) {
                n("moto_dir", 0, false);
            }
            if (!g.has("teclado_pc") && a6.b(activity)) {
                try {
                    g.put("teclado_pc", 1);
                    x();
                } catch (Throwable unused) {
                }
                Log.i("BCUI", "emulador (" + a6.c(activity) + "): teclado do PC ligado automaticamente");
            }
            HudEditor.b0(activity, P("teclado_pc") == 1);
            try {
                n.e(activity, P("fps_valor"));
                n.d();
                n.c("config");
            } catch (Throwable th) {
                Log.w("BCUI", "modo frio: " + th);
            }
            f9.m(activity);
            f9.d(P("mira_propria") == 1, P("mira_estilo"), P("mira_cor"), P("mira_tam"), P("acerto") == 1, P("acerto_vibrar") == 1, P("abate") == 1, P("dano_num") == 1, P("mostrar_fps") == 1);
            Handler handler = a;
            handler.postDelayed(r, 1500L);
            handler.postDelayed(s, 2500L);
            m.M(activity);
            Log.i("BCUI", "ajustes ligados (ponte nativa " + f + ")");
        } catch (Throwable th2) {
            Log.e("BCUI", "ajustes não ligaram", th2);
        }
    }

    public static void F() {
        int i2 = 0;
        int i3 = ((P("acerto") == 1 || P("acerto_vibrar") == 1) ? 1 : 0) | (P("abate") == 1 ? 2 : 0) | (P("mostrar_fps") == 1 ? 4 : 0);
        int iP = P("acerto_som");
        if (iP == 0) {
            i2 = 1;
        } else if (iP == 1) {
            i2 = 2;
        }
        boolean zC = SomCombate.c();
        StringBuilder sb = new StringBuilder();
        sb.append("/pvp ");
        sb.append(i3);
        sb.append(Stream.ID_UNKNOWN);
        sb.append(i2);
        sb.append(zC ? " 1" : "");
        String string = sb.toString();
        if (string.equals(o)) {
            return;
        }
        o = string;
        q = zC;
        u(string);
    }

    public static synchronized String G(String str, String str2) {
        String strN;
        Object[] objArrH;
        if ("mapear_teclas".equals(str)) {
            l.b(e);
            return "{\"t\":\"Toque numa ação e aperte a tecla nova\"}";
        }
        try {
            r();
            objArrH = H(str);
        } catch (Throwable th) {
            Log.w("BCUI", "ajustes mudar " + str + ": " + th);
            strN = "Não deu pra mudar agora";
        }
        if (objArrH == null) {
            return "{\"t\":\"Opção inválida\"}";
        }
        if ("restaurar".equals(str2) && str.startsWith("restaurar_")) {
            strN = L(str);
        } else {
            boolean z = true;
            int iMax = Math.max(((Integer) objArrH[1]).intValue(), Math.min(((Integer) objArrH[2]).intValue(), Integer.parseInt(str2.trim())));
            if (str.equals("desempenho")) {
                if (iMax != 1) {
                    z = false;
                }
                strN = t(z);
            } else {
                g.put(str, iMax);
                strN = n(str, iMax, true);
                if (h != null && (str.equals("sombras") || str.equals("reflexos") || str.equals("efeitos") || str.equals("dist"))) {
                    h.remove(str);
                }
            }
        }
        x();
        s(str);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            for (Object[] objArr : d) {
                Object obj = objArr[0];
                jSONObject2.put((String) obj, P((String) obj));
            }
            jSONObject.put("v", jSONObject2);
            jSONObject.put("t", strN);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "{}";
        }
    }

    public static Object[] H(String str) {
        if ("restaurar_controles".equals(str) || "restaurar_graficos".equals(str)) {
            return new Object[]{str, 0, 1, 0};
        }
        for (Object[] objArr : d) {
            if (objArr[0].equals(str)) {
                return objArr;
            }
        }
        return null;
    }

    public static File I() {
        Activity activity = e;
        if (activity != null) {
            return activity.getExternalFilesDir(null);
        }
        return null;
    }

    public static boolean J() {
        int i2 = f;
        if (i2 >= 0) {
            return i2 > 0;
        }
        Activity activity = e;
        if (activity == null) {
            return false;
        }
        f = 0;
        try {
            if (HudEditor.T(activity)) {
                f = nIniciar();
            }
        } catch (Throwable th) {
            Log.w("BCUI", "ajustes sem a ponte nativa: " + th);
            f = 0;
        }
        return f > 0;
    }

    public static void K() {
        o = "";
        q = false;
        SomCombate.d(false);
        if (i) {
            Handler handler = a;
            Runnable runnable = s;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 2500L);
        }
    }

    public static String L(String str) throws JSONException {
        String[] strArr = str.equals("restaurar_controles") ? new String[]{"cam_sens", "mira_sens", "toque_x", "toque_y", "inverter", "vibrar_jogo", "escalar"} : new String[]{"dist", "proporcao", "sombras", "reflexos", "efeitos", "brilho"};
        if (!str.equals("restaurar_controles")) {
            h = null;
        }
        for (String str2 : strArr) {
            O(str2, ((Integer) H(str2)[3]).intValue());
        }
        return str.equals("restaurar_controles") ? "Controles no padrão" : "Gráficos no padrão";
    }

    public static boolean M() {
        return j && P("teclado_pc") == 1;
    }

    public static boolean N(int i2) {
        return J() && (i2 & f) != 0;
    }

    public static void O(String str, int i2) throws JSONException {
        g.put(str, i2);
        n(str, i2, true);
    }

    public static synchronized int P(String str) {
        Object[] objArrH = H(str);
        if (objArrH == null) {
            return 0;
        }
        if (g.has(str)) {
            return g.optInt(str, ((Integer) objArrH[3]).intValue());
        }
        int iD = D(str);
        if (iD < 0) {
            iD = ((Integer) objArrH[3]).intValue();
        }
        return iD;
    }

    public static void a() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - l < 900) {
            return;
        }
        l = jUptimeMillis;
        if (Ponte.N()) {
            return;
        }
        m = "controles";
        Log.i("BCUI", "menu do SA-MP pedido: abrindo o Config nosso");
        u("/hud config");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String n(String str, int i2, boolean z) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -2029727341:
                if (str.equals("sombras")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1834716621:
                if (str.equals("efeitos")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1464631151:
                if (str.equals("escalar")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1422670696:
                if (str.equals("vibrar_jogo")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1380793926:
                if (str.equals("brilho")) {
                    c2 = 4;
                    break;
                }
                break;
            case -1137976097:
                if (str.equals("toque_x")) {
                    c2 = 5;
                    break;
                }
                break;
            case -1137976096:
                if (str.equals("toque_y")) {
                    c2 = 6;
                    break;
                }
                break;
            case -919206061:
                if (str.equals("mira_propria")) {
                    c2 = 7;
                    break;
                }
                break;
            case -716484720:
                if (str.equals("reflexos")) {
                    c2 = '\b';
                    break;
                }
                break;
            case -713390709:
                if (str.equals("proporcao")) {
                    c2 = '\t';
                    break;
                }
                break;
            case -235049490:
                if (str.equals("fps_valor")) {
                    c2 = '\n';
                    break;
                }
                break;
            case -168056181:
                if (str.equals("mira_sens")) {
                    c2 = 11;
                    break;
                }
                break;
            case -155086329:
                if (str.equals("cam_sens")) {
                    c2 = '\f';
                    break;
                }
                break;
            case -152119061:
                if (str.equals("moto_dir")) {
                    c2 = '\r';
                    break;
                }
                break;
            case -94615292:
                if (str.equals("microfone")) {
                    c2 = 14;
                    break;
                }
                break;
            case 3083686:
                if (str.equals("dist")) {
                    c2 = 15;
                    break;
                }
                break;
            case 132476729:
                if (str.equals("hud_limpa")) {
                    c2 = 16;
                    break;
                }
                break;
            case 412878792:
                if (str.equals("vol_musica")) {
                    c2 = 17;
                    break;
                }
                break;
            case 434762232:
                if (str.equals("teclado_mouse")) {
                    c2 = 18;
                    break;
                }
                break;
            case 627674883:
                if (str.equals("inverter")) {
                    c2 = 19;
                    break;
                }
                break;
            case 631775093:
                if (str.equals("vol_voz")) {
                    c2 = 20;
                    break;
                }
                break;
            case 631827121:
                if (str.equals("volante")) {
                    c2 = 21;
                    break;
                }
                break;
            case 961896135:
                if (str.equals("vol_efeitos")) {
                    c2 = 22;
                    break;
                }
                break;
            case 1024521248:
                if (str.equals("fps_limite")) {
                    c2 = 23;
                    break;
                }
                break;
            case 1488425344:
                if (str.equals("teclado_pc")) {
                    c2 = 24;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                if (N(1)) {
                    nAjustar(5, i2);
                }
                return "";
            case 1:
                if (N(16)) {
                    nEscrever(8, i2);
                }
                return "";
            case 2:
                if (N(1)) {
                    nAjustar(35, i2);
                }
                return "";
            case 3:
                if (N(1)) {
                    nAjustar(29, i2);
                }
                return "";
            case 4:
                if (N(1)) {
                    nAjustar(16, i2);
                }
                return "";
            case 5:
                if (N(1)) {
                    nAjustar(25, i2);
                }
                return "";
            case 6:
                if (N(1)) {
                    nAjustar(26, i2);
                }
                return "";
            case 7:
                if (N(32)) {
                    nMiraPropria(i2 == 1);
                }
                return i2 == 1 ? N(32) ? "Mira nova: a do jogo some ao mirar" : "Mira nova ligada" : "Mira do jogo de volta";
            case '\b':
                if (N(1)) {
                    nAjustar(7, i2);
                }
                return "";
            case '\t':
                if (N(2)) {
                    nEscrever(3, i2);
                }
                if (z) {
                    B("aspect_ratio", i2);
                }
                return "";
            case '\n':
                int iMax = Math.max(30, Math.min(120, i2));
                if (z) {
                    B("fps_limit", iMax);
                    g.remove("fps_limite");
                    try {
                        n.f(iMax);
                    } catch (Throwable unused) {
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Limite de ");
                sb.append(iMax);
                sb.append(" FPS");
                sb.append(iMax <= 45 ? ": o celular esquenta menos" : "");
                return sb.toString();
            case 11:
                if (N(64)) {
                    nEscrever(1, i2);
                }
                return "Mira: " + i2 + "%";
            case '\f':
                if (N(1)) {
                    nEscrever(0, i2);
                }
                if (z) {
                    z("sensitivity", String.format(Locale.ROOT, "%.3f", Float.valueOf(i2)));
                }
                if (z) {
                    TecladoMouse.X();
                }
                return "Câmera: " + i2;
            case '\r':
                if (N(128)) {
                    nAjustar(18, i2 == 1 ? 1 : 0);
                }
                return i2 == 1 ? "Moto sempre no analógico" : "Moto igual ao carro";
            case 14:
                g.R0(i2);
                return i2 == 0 ? "Microfone: um toque abre, outro fecha" : i2 == 1 ? "Microfone: segure o botão pra falar" : "Botão do microfone escondido (volta aqui no Config)";
            case 15:
                if (N(2)) {
                    nEscrever(2, i2);
                }
                if (z) {
                    z("draw_distance", String.format(Locale.ROOT, "%.1f", Float.valueOf(i2)));
                }
                return "Distância de visão: " + i2 + " m";
            case 16:
                return i2 == 1 ? "HUD limpa: só o radar e os botões" : "HUD de volta";
            case 17:
                SomCombate.g(1, i2);
                try {
                    gj.L(i2 / 100.0f);
                } catch (Throwable unused2) {
                }
                return "Música e rádio: " + i2 + "%";
            case 18:
                if (z) {
                    TecladoMouse.S(i2);
                }
                return i2 == 0 ? "Teclado e mouse: automático (liga na primeira tecla, o dedo na tela volta pro toque)" : i2 == 1 ? "Teclado e mouse sempre ligados" : "Teclado e mouse desligados (as teclas vão pro jogo como antes)";
            case 19:
                if (N(1)) {
                    nAjustar(15, i2);
                }
                if (z) {
                    TecladoMouse.X();
                }
                return i2 == 1 ? "Vertical invertido" : "Vertical normal";
            case 20:
                try {
                    Voz.F(i2 / 100.0f);
                } catch (Throwable unused3) {
                }
                return "Voz: " + i2 + "%";
            case 21:
                if (N(128)) {
                    nAjustar(3, b[Math.max(0, Math.min(2, i2))]);
                }
                return i2 == 0 ? "Carro nas setinhas" : i2 == 1 ? "Carro no analógico (volante)" : "Carro no deslizar";
            case 22:
                SomCombate.g(0, i2);
                return "Efeitos e tiros: " + i2 + "%";
            case 23:
                int[] iArr = c;
                int i3 = iArr[Math.max(0, Math.min(iArr.length - 1, i2))];
                if (z) {
                    B("fps_limit", i3);
                    g.remove("fps_valor");
                    try {
                        n.f(i3);
                    } catch (Throwable unused4) {
                    }
                }
                return "Limite de " + i3 + " FPS";
            case 24:
                if (N(256)) {
                    HudEditor.b0(e, i2 == 1);
                }
                return i2 == 1 ? "Teclado do PC controla o jogo (os botões somem enquanto usa as teclas)" : "Botões de toque sempre na tela";
            default:
                return "";
        }
    }

    public static native int nAjustar(int i2, int i3);

    public static native int nAjuste(int i2);

    public static native boolean nEscrever(int i2, float f2);

    public static native int nFps(int i2);

    public static native int nIniciar();

    public static native float nLer(int i2);

    public static native boolean nMiraPropria(boolean z);

    public static native int nPedidosMenu();

    public static void o() {
        String[] strArr = {"vol_efeitos", "vol_musica", "vol_voz"};
        for (int i2 = 0; i2 < 3; i2++) {
            String str = strArr[i2];
            if (g.has(str)) {
                try {
                    n(str, g.optInt(str, 100), false);
                } catch (Throwable th) {
                    Log.w("BCUI", "ajustes som " + str + ": " + th);
                }
            }
        }
    }

    public static void p() {
        if (J()) {
            Iterator<String> itKeys = g.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    n(next, g.optInt(next), false);
                } catch (Throwable th) {
                    Log.w("BCUI", "ajustes aplicar " + next + ": " + th);
                }
            }
        }
    }

    public static void q(Activity activity) {
        if (e != null || activity == null) {
            return;
        }
        e = activity;
    }

    public static void r() {
        if (j || e == null) {
            return;
        }
        j = true;
        try {
            File file = new File(I(), "bc_config.json");
            if (file.isFile()) {
                JSONObject jSONObject = new JSONObject(C(file));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("v");
                if (jSONObjectOptJSONObject != null) {
                    g = jSONObjectOptJSONObject;
                }
                h = jSONObject.optJSONObject("antes");
            }
        } catch (Throwable th) {
            Log.w("BCUI", "bc_config.json: " + th);
        }
    }

    public static void s(String str) {
        a.post(new c(str));
    }

    public static String t(boolean z) throws JSONException {
        if (!z) {
            JSONObject jSONObject = h;
            if (jSONObject == null) {
                return "";
            }
            h = null;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                O(next, jSONObject.optInt(next));
            }
            return "Gráficos de volta como estavam";
        }
        if (h != null) {
            return "Modo desempenho já está ligado";
        }
        JSONObject jSONObject2 = new JSONObject();
        h = jSONObject2;
        jSONObject2.put("sombras", P("sombras"));
        h.put("reflexos", P("reflexos"));
        h.put("efeitos", P("efeitos"));
        h.put("dist", P("dist"));
        O("sombras", 0);
        O("reflexos", 0);
        O("efeitos", 0);
        if (P("dist") <= 450) {
            return "Modo desempenho: sombras, reflexos e efeitos no mínimo";
        }
        O("dist", 450);
        return "Modo desempenho: sombras, reflexos e efeitos no mínimo";
    }

    public static void u(String str) {
        Activity activity = e;
        if (activity == null) {
            return;
        }
        try {
            UI ui = ((SAMP) activity).ui;
            if (ui != null) {
                ui._chatSend(str);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "ajustes enviar: " + th);
        }
    }

    public static void v(File file, String str) throws Exception {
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
            throw new Exception("não deu pra trocar " + file.getName());
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    public static int w() {
        try {
            File file = new File(I(), "SAMP/settings.json");
            if (file.isFile()) {
                return new JSONObject(C(file)).getJSONObject("client").getJSONObject("settings").optInt("fps_limit", -1);
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static void x() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", g);
            JSONObject jSONObject2 = h;
            if (jSONObject2 != null) {
                jSONObject.put("antes", jSONObject2);
            }
            v(new File(I(), "bc_config.json"), jSONObject.toString());
        } catch (Throwable th) {
            Log.w("BCUI", "gravar bc_config.json: " + th);
        }
    }

    public static boolean y() {
        return j && P("hud_limpa") == 1;
    }

    public static void z(String str, String str2) {
        try {
            File file = new File(I(), "SAMP/menu_settings.ini");
            if (file.isFile()) {
                String strC = C(file);
                String strReplaceAll = strC.replaceAll("(?m)^" + str + "=.*$", str + "=" + str2);
                if (strReplaceAll.equals(strC)) {
                    return;
                }
                v(file, strReplaceAll);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "menu_settings.ini: " + th);
        }
    }
}
