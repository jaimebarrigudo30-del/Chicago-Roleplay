package com.imperiocity.tools;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.webkit.internal.AssetHelper;
import com.bumptech.glide.load.Key;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.UUID;

/* loaded from: classes51.dex */
public final class PosicoesResgate {
    private static final Uri DOWNLOADS = Uri.parse("content://media/external_primary/downloads");
    private static final String KEY = "uri";
    private static final String PREFS = "imperio_posicoes_v1";
    private static final String TAG = "ImperioPosicoes";

    public static String erro(Throwable th) {
        String simpleName = th == null ? "desconhecido" : th.getClass().getSimpleName();
        String str = "";
        String message = th == null ? "" : th.getMessage();
        if (message != null) {
            message = message.replace('\n', ' ').replace('\r', ' ');
            if (message.length() > 100) {
                message = message.substring(0, 100);
            }
        }
        StringBuilder sbAppend = new StringBuilder().append("Falha ao salvar posicao (").append(simpleName).append(")");
        if (message != null && !message.isEmpty()) {
            str = ": " + message;
        }
        return sbAppend.append(str).toString();
    }

    private static String local(ContentResolver contentResolver, Uri uri) {
        try {
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_display_name", "relative_path"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string != null && !string.isEmpty() && string2 != null && !string2.isEmpty()) {
                            String str = string2 + (string2.endsWith("/") ? "" : "/") + string;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return str;
                        }
                    }
                } finally {
                }
            }
            if (cursorQuery == null) {
                return "arquivo de posicoes no armazenamento";
            }
            cursorQuery.close();
            return "arquivo de posicoes no armazenamento";
        } catch (Exception e) {
            Log.w(TAG, "Nao foi possivel obter o nome do arquivo", e);
            return "arquivo de posicoes no armazenamento";
        }
    }

    private static OutputStream open(ContentResolver contentResolver, Uri uri) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri, "wa");
        if (outputStreamOpenOutputStream != null) {
            return outputStreamOpenOutputStream;
        }
        throw new IOException("provedor de arquivos indisponivel");
    }

    public static synchronized String write(Context context, String str) throws Exception {
        OutputStream outputStreamOpen;
        if (Build.VERSION.SDK_INT < 29) {
            return "Downloads/" + Posicoes.writeOriginal(context, str);
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        ContentResolver contentResolver = context.getContentResolver();
        String string = sharedPreferences.getString(KEY, "");
        Uri uriInsert = null;
        if (string == null || string.isEmpty()) {
            outputStreamOpen = null;
        } else {
            Uri uri = Uri.parse(string);
            try {
                uriInsert = uri;
                outputStreamOpen = open(contentResolver, uri);
            } catch (FileNotFoundException | IllegalArgumentException | SecurityException e) {
                Log.w(TAG, "Arquivo antigo indisponivel; sera criado outro sem apagar o anterior", e);
                outputStreamOpen = null;
            }
        }
        if (uriInsert == null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", "posicoes_" + UUID.randomUUID().toString().substring(0, 12) + ".txt");
            contentValues.put("mime_type", AssetHelper.DEFAULT_MIME_TYPE);
            contentValues.put("relative_path", "Download/");
            uriInsert = contentResolver.insert(DOWNLOADS, contentValues);
            if (uriInsert == null) {
                throw new IOException("Android nao criou o arquivo em Downloads");
            }
            if (!sharedPreferences.edit().putString(KEY, uriInsert.toString()).commit()) {
                throw new IOException("nao foi possivel registrar o arquivo de posicoes");
            }
            outputStreamOpen = open(contentResolver, uriInsert);
        }
        try {
            outputStreamOpen.write(str.getBytes(Key.STRING_CHARSET_NAME));
            outputStreamOpen.flush();
            if (outputStreamOpen != null) {
                outputStreamOpen.close();
            }
            return local(contentResolver, uriInsert);
        } finally {
        }
    }
}
