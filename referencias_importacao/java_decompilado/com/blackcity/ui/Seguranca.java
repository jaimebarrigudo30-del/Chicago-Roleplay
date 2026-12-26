package com.blackcity.ui;

import android.app.Activity;
import android.content.pm.Signature;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.sampmobilerp.game.SAMP;
import com.sampmobilerp.game.ui.UI;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Locale;

/* loaded from: classes.dex */
abstract class Seguranca {
    public static Activity c;
    public static boolean d;
    public static boolean e;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static int b = 0;
    public static String f = "";
    public static String g = "";
    public static int h = 0;
    public static final Runnable i = new a();
    public static final Runnable j = new b();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (!Seguranca.e || Seguranca.c == null) {
                return;
            }
            try {
                int iNAuthOk = Seguranca.nAuthOk();
                if (iNAuthOk == 1) {
                    Log.i("BCSEC", "servidor oficial (auth ok)");
                    return;
                }
                if (iNAuthOk == -1) {
                    Log.w("BCSEC", "servidor NAO oficial (auth invalida)");
                    return;
                }
                if (Seguranca.b >= 3) {
                    Log.w("BCSEC", "servidor sem resposta de auth (possivel clone)");
                    return;
                }
                Seguranca.e();
                try {
                    String strNComandoAuth = Seguranca.nComandoAuth();
                    UI ui = ((SAMP) Seguranca.c).ui;
                    if (ui != null && strNComandoAuth != null) {
                        ui._chatSend(strNComandoAuth);
                    }
                } catch (Throwable th) {
                    Log.w("BCSEC", "auth: " + th);
                }
                Seguranca.a.postDelayed(this, 3000L);
            } catch (Throwable unused) {
            }
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Seguranca.m();
            Seguranca.a.postDelayed(this, 60000L);
        }
    }

    public static /* synthetic */ int e() {
        int i2 = b;
        b = i2 + 1;
        return i2;
    }

    public static String i(Activity activity) {
        try {
            Signature[] signatureArr = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 64).signatures;
            if (signatureArr != null && signatureArr.length != 0) {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray());
                StringBuilder sb = new StringBuilder();
                for (byte b2 : bArrDigest) {
                    sb.append(String.format(Locale.ROOT, "%02X", Byte.valueOf(b2)));
                }
                return sb.toString();
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static String j(Activity activity) {
        String string;
        try {
            string = Settings.Secure.getString(activity.getContentResolver(), "android_id");
        } catch (Throwable unused) {
            string = "";
        }
        String strN = n();
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest((string + "|" + strN).getBytes(Key.STRING_CHARSET_NAME));
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < 12; i2++) {
                sb.append(String.format(Locale.ROOT, "%02x", Byte.valueOf(bArrDigest[i2])));
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return string == null ? "" : string;
        }
    }

    public static void k(Activity activity) {
        if (d || activity == null) {
            return;
        }
        boolean z = true;
        d = true;
        c = activity;
        try {
            if (HudEditor.T(activity)) {
                if (nIniciar() != 1) {
                    z = false;
                }
                e = z;
                f = i(activity);
                g = j(activity);
                h = o(activity);
                Log.i("BCSEC", "camada 2 ligada (vigilância)");
                a.postDelayed(j, 2000L);
                b = 0;
            }
        } catch (Throwable unused) {
            e = false;
        }
    }

    public static void l() {
        if (e) {
            Handler handler = a;
            Runnable runnable = j;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 1500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m() {
        String strNThreats;
        String strNComando;
        if (!e || c == null) {
            return;
        }
        try {
            try {
                strNComando = nComando(f, g, h);
            } catch (Throwable unused) {
                strNThreats = nThreats();
                strNComando = "/sec " + strNThreats + "|" + f + "|" + g;
                if (strNComando == null) {
                    return;
                } else {
                    return;
                }
            }
        } catch (Throwable unused2) {
            strNThreats = "ok";
            strNComando = "/sec " + strNThreats + "|" + f + "|" + g;
            if (strNComando == null) {
            }
        }
        if (strNComando == null || strNComando.length() == 0) {
            return;
        }
        try {
            UI ui = ((SAMP) c).ui;
            if (ui != null) {
                ui._chatSend(strNComando);
            }
        } catch (Throwable th) {
            Log.w("BCSEC", "reportar: " + th);
        }
    }

    public static String n() {
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/cpuinfo");
            byte[] bArr = new byte[8192];
            int i2 = fileInputStream.read(bArr);
            fileInputStream.close();
            for (String str : new String(bArr, 0, Math.max(0, i2), Key.STRING_CHARSET_NAME).split("\n")) {
                if (str.toLowerCase(Locale.ROOT).startsWith("serial")) {
                    int iIndexOf = str.indexOf(58);
                    String strTrim = iIndexOf >= 0 ? str.substring(iIndexOf + 1).trim() : "";
                    if (!strTrim.isEmpty() && !strTrim.matches("0+")) {
                        return strTrim;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nAuthOk();

    private static native String nComando(String str, String str2, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nComandoAuth();

    private static native int nIniciar();

    private static native String nThreats();

    public static int o(Activity activity) {
        try {
            return activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionCode;
        } catch (Throwable unused) {
            return 0;
        }
    }
}
