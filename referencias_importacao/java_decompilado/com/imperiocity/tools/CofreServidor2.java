package com.imperiocity.tools;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.widget.Toast;
import com.bumptech.glide.load.Key;
import java.nio.charset.Charset;
import java.security.KeyStore;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* loaded from: classes15.dex */
public final class CofreServidor2 {
    private static final String ALIAS = "imperio_conta_srv2_v1";
    private static final String LEGACY = "imperio_srv2_legacy_vazio";
    private static final String PREF = "imperio_cofre_srv2_v1";
    private static final Charset UTF8 = Charset.forName(Key.STRING_CHARSET_NAME);

    private static String bind(String str, String str2, int i) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        return sb.append(str).append("|").append(str2 != null ? str2.toLowerCase(Locale.US) : "").append("|").append(i).toString();
    }

    public static void clear(Context context) {
        if (context != null) {
            try {
                prefs(context).edit().clear().commit();
            } catch (Throwable th) {
            }
        }
    }

    private static SecretKey key(boolean z) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias(ALIAS)) {
            return (SecretKey) keyStore.getKey(ALIAS, null);
        }
        if (!z) {
            throw new Exception("Chave ausente");
        }
        Class<?> cls = Class.forName("android.security.keystore.KeyGenParameterSpec$Builder");
        Object objNewInstance = cls.getConstructor(String.class, Integer.TYPE).newInstance(ALIAS, 3);
        cls.getMethod("setBlockModes", String[].class).invoke(objNewInstance, new String[]{"GCM"});
        cls.getMethod("setEncryptionPaddings", String[].class).invoke(objNewInstance, new String[]{"NoPadding"});
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) cls.getMethod("build", new Class[0]).invoke(objNewInstance, new Object[0]);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(algorithmParameterSpec);
        return keyGenerator.generateKey();
    }

    public static String load(Context context, String str, String str2, int i) {
        if (context == null) {
            return "";
        }
        if ("191.96.78.19".equals(str2) && i == 25619 && str != null && !str.isEmpty()) {
            String strBind = bind(str, str2, i);
            SharedPreferences sharedPreferencesPrefs = prefs(context);
            if (strBind.equals(sharedPreferencesPrefs.getString("vinculo", ""))) {
                byte[] bArrDecode = Base64.decode(sharedPreferencesPrefs.getString("iv", ""), 2);
                byte[] bArrDecode2 = Base64.decode(sharedPreferencesPrefs.getString("cifra", ""), 2);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, key(false), new GCMParameterSpec(128, bArrDecode));
                cipher.updateAAD(strBind.getBytes(UTF8));
                return new String(cipher.doFinal(bArrDecode2), UTF8);
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(LEGACY, 0);
            if (sharedPreferences.getBoolean("lembrar", false) && str.equals(sharedPreferences.getString("nick", "")) && str2.equals(sharedPreferences.getString("host", "")) && i == sharedPreferences.getInt("porta", 0)) {
                String string = sharedPreferences.getString("senha", "");
                if (!string.isEmpty() && save(context, str, str2, i, string)) {
                    sharedPreferences.edit().remove("senha").apply();
                    return string;
                }
            }
            return "";
        }
        return "";
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREF, 0);
    }

    public static boolean save(Context context, String str, String str2, int i, String str3) {
        if (context == null) {
            return false;
        }
        if (str3 == null || str3.isEmpty()) {
            clear(context);
            return true;
        }
        if (!"191.96.78.19".equals(str2) || i != 25619 || str == null || str.isEmpty()) {
            clear(context);
            warn(context, "Senha não foi guardada: servidor diferente do Império City.");
            return false;
        }
        try {
            String strBind = bind(str, str2, i);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, key(true));
            cipher.updateAAD(strBind.getBytes(UTF8));
            if (prefs(context).edit().putString("vinculo", strBind).putString("iv", Base64.encodeToString(cipher.getIV(), 2)).putString("cifra", Base64.encodeToString(cipher.doFinal(str3.getBytes(UTF8)), 2)).commit()) {
                return true;
            }
            throw new Exception("Gravacao falhou");
        } catch (Throwable th) {
            clear(context);
            warn(context, "Não foi possível guardar a senha neste aparelho. Você poderá digitá-la ao entrar.");
            return false;
        }
    }

    public static boolean trusted(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("samp_server", 0);
            if ("191.96.78.19".equals(sharedPreferences.getString("host", ""))) {
                return "25619".equals(sharedPreferences.getString("port", ""));
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    private static void warn(final Context context, final String str) {
        try {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.imperiocity.tools.CofreServidor2.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Toast.makeText(context.getApplicationContext(), str, 1).show();
                    } catch (Throwable th) {
                    }
                }
            });
        } catch (Throwable th) {
        }
    }
}
