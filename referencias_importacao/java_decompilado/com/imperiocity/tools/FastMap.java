package com.imperiocity.tools;

import android.app.Activity;
import android.util.Log;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.bumptech.glide.load.Key;
import com.imperiocity.cache.Cl1Manifest;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Locale;
import kotlin.UByte;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FastMap {
    private static boolean check(Activity activity, boolean z) {
        try {
            File fileRoot = root(activity);
            if (fileRoot != null && (!z || marker(activity).isFile())) {
                File file = new File(fileRoot, "mapas/.troca.json");
                File file2 = new File(fileRoot, "SAMP/gta.dat");
                File file3 = new File(fileRoot, "texdb/txd/txd.etc.dat");
                File file4 = new File(fileRoot, "mapas/cl1/_anexo/anexo_cl1.bin");
                if (file.isFile() && file2.isFile() && file3.isFile() && file4.isFile()) {
                    JSONObject jSONObject = new JSONObject(read(file));
                    if (!"cl1".equals(jSONObject.optString("mapa")) || !jSONObject.optBoolean("caches", false) || jSONObject.optJSONArray("arquivos") == null) {
                        return false;
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("arquivos");
                    if ((jSONArrayOptJSONArray.length() > 300 || Cl1Manifest.matches(fileRoot, jSONArrayOptJSONArray)) && jSONObject.optLong("txd_base", 0L) == 772268010 && file2.length() > 0 && sha1(file2).equals("7c6083a42126ebae7737a69303bb7a743e5e2c56") && file3.length() == 1155597630) {
                        return file4.length() == 383329620;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            Log.w("ImperioMapa", "validação rápida", th);
            return false;
        }
    }

    public static void mark(Activity activity) {
        try {
            if (check(activity, false)) {
                FileOutputStream fileOutputStream = new FileOutputStream(marker(activity));
                try {
                    fileOutputStream.write(1);
                    fileOutputStream.close();
                } finally {
                }
            }
        } catch (Throwable th) {
            Log.w("ImperioMapa", "marca", th);
        }
    }

    private static File marker(Activity activity) {
        return new File(activity.getFilesDir(), "imperio_cl1_ok_v1");
    }

    private static String read(File file) throws Exception {
        if (file.length() > 1000000) {
            throw new IOException("marker");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    fileInputStream.close();
                    return byteArrayOutputStream.toString(Key.STRING_CHARSET_NAME);
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean ready(Activity activity) {
        try {
            if (!check(activity, true)) {
                return false;
            }
            activity.getClass().getField("g").set(activity, "cl1");
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    private static File root(Activity activity) {
        return activity.getExternalFilesDir(null);
    }

    private static String sha1(File file) throws Exception {
        int i;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            fileInputStream.close();
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest.digest()) {
                sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
            }
            return sb.toString();
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void start(Activity activity, File file) {
        try {
            if (ready(activity)) {
                return;
            }
            marker(activity).delete();
            Class.forName("bc.y7").getMethod(IntegerTokenConverter.CONVERTER_KEY, File.class).invoke(null, file);
        } catch (Throwable th) {
            Log.w("ImperioMapa", "restauração", th);
        }
    }
}
