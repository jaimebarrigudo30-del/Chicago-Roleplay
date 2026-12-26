package com.imperiocity.tools;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.widget.Toast;
import androidx.webkit.internal.AssetHelper;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes22.dex */
public final class Posicoes {
    private static final int DIALOGO = 29970;
    private static final String FILE = "file";
    private static final ExecutorService IO = Executors.newSingleThreadExecutor();
    private static final String PREF = "imperio_posicoes_v1";
    private static final String URI = "uri";

    private Posicoes() {
    }

    public static boolean handle(final Activity activity, int i, String str, String str2) {
        if (i != DIALOGO || !"IMPERIO_POS_ARQUIVO".equals(str)) {
            return false;
        }
        if (activity == null) {
            return true;
        }
        try {
            final String str3 = parse(str2);
            final Context applicationContext = activity.getApplicationContext();
            IO.execute(new Runnable() { // from class: com.imperiocity.tools.Posicoes.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Posicoes.notice(activity, "Posicao salva: " + Posicoes.write(applicationContext, str3));
                    } catch (Exception e) {
                        Log.w("ImperioPosicoes", "Nao foi possivel salvar", e);
                        Posicoes.notice(activity, PosicoesResgate.erro(e));
                    }
                }
            });
            return true;
        } catch (Exception e) {
            notice(activity, "Posicao invalida: nao foi salva.");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notice(final Activity activity, final String str) {
        try {
            activity.runOnUiThread(new Runnable() { // from class: com.imperiocity.tools.Posicoes.2
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(activity, str, 1).show();
                }
            });
        } catch (Exception e) {
            Log.w("ImperioPosicoes", "Aviso indisponivel", e);
        }
    }

    static String parse(String str) throws NumberFormatException {
        if (str == null || str.length() > 200) {
            throw new IllegalArgumentException();
        }
        String[] strArrSplit = str.split("\\|", -1);
        if (strArrSplit.length != 8 || !"POS1".equals(strArrSplit[0]) || !strArrSplit[1].matches("[A-Za-z0-9_.-](?:[A-Za-z0-9_. -]{0,30}[A-Za-z0-9_.-])?")) {
            throw new IllegalArgumentException();
        }
        for (int i = 2; i <= 5; i++) {
            if (!strArrSplit[i].matches("-?[0-9]{1,7}\\.[0-9]{4}")) {
                throw new IllegalArgumentException();
            }
            double d = Double.parseDouble(strArrSplit[i]);
            if (Double.isNaN(d) || Double.isInfinite(d) || Math.abs(d) > 1000000.0d) {
                throw new IllegalArgumentException();
            }
        }
        for (int i2 = 6; i2 <= 7; i2++) {
            if (!strArrSplit[i2].matches("-?[0-9]{1,10}")) {
                throw new IllegalArgumentException();
            }
            Integer.parseInt(strArrSplit[i2]);
        }
        return "// " + strArrSplit[1] + "\r\nSetPlayerPos(playerid, " + strArrSplit[2] + ", " + strArrSplit[3] + ", " + strArrSplit[4] + ");\r\nSetPlayerFacingAngle(playerid, " + strArrSplit[5] + ");\r\nSetPlayerInterior(playerid, " + strArrSplit[6] + ");\r\nSetPlayerVirtualWorld(playerid, " + strArrSplit[7] + ");\r\n\r\n";
    }

    static String write(Context context, String str) {
        return PosicoesResgate.write(context, str);
    }

    static String writeOriginal(Context context, String str) throws Exception {
        Uri uriInsert;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF, 0);
        byte[] bytes = str.getBytes(Key.STRING_CHARSET_NAME);
        File file = null;
        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver contentResolver = context.getContentResolver();
            String string = sharedPreferences.getString(URI, "");
            if (string.isEmpty()) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", "posicoes.txt");
                contentValues.put("mime_type", AssetHelper.DEFAULT_MIME_TYPE);
                contentValues.put("relative_path", "Download/");
                uriInsert = contentResolver.insert(Uri.parse("content://media/external_primary/downloads"), contentValues);
                if (uriInsert == null) {
                    throw new IOException("MediaStore insert retornou vazio");
                }
                if (!sharedPreferences.edit().putString(URI, uriInsert.toString()).commit()) {
                    try {
                        contentResolver.delete(uriInsert, null, null);
                    } catch (Exception e) {
                    }
                    throw new IOException("preferencias");
                }
            } else {
                uriInsert = Uri.parse(string);
            }
            Cursor cursorQuery = contentResolver.query(uriInsert, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery == null) {
                throw new IOException("arquivo indisponivel");
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    throw new IOException("arquivo removido ou indisponivel");
                }
                String string2 = cursorQuery.getString(0);
                cursorQuery.close();
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert, "wa");
                if (outputStreamOpenOutputStream == null) {
                    throw new IOException("arquivo indisponivel");
                }
                try {
                    outputStreamOpenOutputStream.write(bytes);
                    outputStreamOpenOutputStream.flush();
                    return string2;
                } finally {
                    outputStreamOpenOutputStream.close();
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        if (context.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            throw new IOException("permissao negada");
        }
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        if (!externalStoragePublicDirectory.exists() && !externalStoragePublicDirectory.mkdirs()) {
            throw new IOException("pasta indisponivel");
        }
        String string3 = sharedPreferences.getString("file", "");
        if (string3.isEmpty()) {
            int i = 0;
            while (true) {
                if (i >= 1000) {
                    break;
                }
                string3 = i == 0 ? "posicoes.txt" : "posicoes (" + i + ").txt";
                file = new File(externalStoragePublicDirectory, string3);
                if (file.createNewFile()) {
                    z = true;
                    break;
                }
                i++;
            }
            if (!z || file == null) {
                throw new IOException("nao foi possivel criar");
            }
            if (!sharedPreferences.edit().putString("file", string3).commit()) {
                file.delete();
                throw new IOException("preferencias");
            }
        } else {
            file = new File(externalStoragePublicDirectory, string3);
            if (!file.isFile()) {
                throw new IOException("arquivo removido ou indisponivel");
            }
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            fileOutputStream.write(bytes);
            fileOutputStream.flush();
            fileOutputStream.getFD().sync();
            return string3;
        } finally {
            fileOutputStream.close();
        }
    }
}
