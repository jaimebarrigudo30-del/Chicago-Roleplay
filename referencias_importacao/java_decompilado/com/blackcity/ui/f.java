package com.blackcity.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.blackcity.ui.i;
import com.bumptech.glide.load.Key;
import com.downloader.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.UByte;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;
import org.schabi.newpipe.extractor.utils.Utils;

/* loaded from: classes.dex */
public abstract class f {
    public static final String[] a = {"https://blackcity.shop/blackcity/"};

    public static i.c a(String str, long j, int i, int i2) throws IOException {
        if (str.startsWith("origem://")) {
            String strSubstring = str.substring(9);
            int iIndexOf = strSubstring.indexOf(64);
            int i3 = iIndexOf + 1;
            int iIndexOf2 = strSubstring.indexOf(47, i3);
            if (iIndexOf <= 0 || iIndexOf2 <= iIndexOf) {
                throw new IOException("endereço de origem ruim");
            }
            return i.a(strSubstring.substring(0, iIndexOf), strSubstring.substring(i3, iIndexOf2), strSubstring.substring(iIndexOf2), j, i, i2);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setReadTimeout(i2);
        httpURLConnection.setUseCaches(false);
        if (j > 0) {
            httpURLConnection.setRequestProperty(Constants.RANGE, "bytes=" + j + "-");
        }
        i.c cVar = new i.c();
        cVar.f = httpURLConnection;
        try {
            cVar.a = httpURLConnection.getResponseCode();
            cVar.b = httpURLConnection.getContentType();
            try {
                cVar.c = Long.parseLong(httpURLConnection.getHeaderField("Content-Length"));
            } catch (Throwable unused) {
                cVar.c = -1L;
            }
            cVar.d = cVar.a < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
            return cVar;
        } catch (IOException e) {
            cVar.a();
            throw e;
        }
    }

    public static String b(String str) throws IOException {
        i.c cVarA = a(str, 0L, 6000, 8000);
        try {
            if (cVarA.a != 200) {
                throw new Exception("HTTP " + cVarA.a);
            }
            if (h(cVarA.b)) {
                throw new Exception("veio página HTML (bloqueio?)");
            }
            InputStream inputStream = cVarA.d;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            String str2 = new String(byteArrayOutputStream.toByteArray(), Key.STRING_CHARSET_NAME);
            if (str2.trim().startsWith("<")) {
                throw new Exception("veio HTML no lugar do JSON (bloqueio?)");
            }
            cVarA.a();
            return str2;
        } catch (Throwable th) {
            cVarA.a();
            throw th;
        }
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (!strTrim.startsWith(Utils.HTTPS) && !strTrim.startsWith(Utils.HTTP)) {
            return null;
        }
        if (strTrim.endsWith("/")) {
            return strTrim;
        }
        return strTrim + "/";
    }

    public static List d(Context context) {
        String strC;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        SharedPreferences sharedPreferencesJ = j(context);
        try {
            File file = new File(context.getExternalFilesDir(null), ".bc_site_teste");
            if (file.isFile() && file.length() < 200 && (strC = c(new String(Files.readAllBytes(file.toPath()), Key.STRING_CHARSET_NAME).trim())) != null && strC.startsWith("http://10.0.2.2:")) {
                linkedHashSet.add(strC);
            }
        } catch (Throwable unused) {
        }
        linkedHashSet.add("https://blackcity.shop/blackcity/");
        String strC2 = c(sharedPreferencesJ.getString("boa", ""));
        if (strC2 != null && !i(strC2)) {
            linkedHashSet.add(strC2);
        }
        try {
            JSONArray jSONArray = new JSONArray(sharedPreferencesJ.getString("lista", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
            for (int i = 0; i < jSONArray.length(); i++) {
                String strC3 = c(jSONArray.optString(i));
                if (strC3 != null && !i(strC3)) {
                    linkedHashSet.add(strC3);
                }
            }
        } catch (Throwable unused2) {
        }
        for (String str : a) {
            String strC4 = c(str);
            if (strC4 != null) {
                linkedHashSet.add(strC4);
            }
        }
        return new ArrayList(linkedHashSet);
    }

    public static void e(Context context, String str) {
        String str2 = "";
        if (str == null) {
            return;
        }
        try {
            if (str.startsWith("http://10.0.2.2:")) {
                return;
            }
            if (str.startsWith("origem://")) {
                Log.i("BCEspelhos", "a CDN falhou: baixou pela origem direta");
                return;
            }
            if (str.equals(j(context).getString("boa", ""))) {
                return;
            }
            SharedPreferences.Editor editorEdit = j(context).edit();
            if (!"https://blackcity.shop/blackcity/".equals(str)) {
                str2 = str;
            }
            editorEdit.putString("boa", str2).apply();
            if ("https://blackcity.shop/blackcity/".equals(str)) {
                return;
            }
            Log.i("BCEspelhos", "usando o espelho " + str);
        } catch (Throwable unused) {
        }
    }

    public static void f(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = j(context).edit();
            if (jSONObject.has("espelhos")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("espelhos");
                editorEdit.putString("lista", jSONArrayOptJSONArray == null ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : jSONArrayOptJSONArray.toString());
            }
            if (jSONObject.has("origem_ip")) {
                String strTrim = jSONObject.optString("origem_ip", "").trim();
                editorEdit.putString("origem_ip", strTrim.matches("[0-9a-zA-Z.:\\-]{3,64}") ? strTrim : "");
            }
            editorEdit.apply();
        } catch (Throwable th) {
            Log.w("BCEspelhos", "guardar: " + th);
        }
    }

    public static String g(String str) {
        if (!str.startsWith("origem://")) {
            try {
                return new URL(str).getHost();
            } catch (Throwable unused) {
                return str;
            }
        }
        int iIndexOf = str.indexOf(64);
        StringBuilder sb = new StringBuilder();
        sb.append("origem ");
        sb.append(iIndexOf > 9 ? str.substring(9, iIndexOf) : "?");
        return sb.toString();
    }

    public static boolean h(String str) {
        return str != null && str.toLowerCase(Locale.ROOT).contains("text/html");
    }

    public static boolean i(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.contains("blackcity.shop") || lowerCase.startsWith("origem://");
    }

    public static SharedPreferences j(Context context) {
        return context.getSharedPreferences("bc_espelhos", 0);
    }

    public static boolean k(byte[] bArr, int i) {
        int i2 = 0;
        while (i2 < i && i2 < 16) {
            byte b = bArr[i2];
            if (b != 32 && b != 10 && b != 13 && b != 9 && (b & UByte.MAX_VALUE) != 239 && (b & UByte.MAX_VALUE) != 187 && (b & UByte.MAX_VALUE) != 191) {
                break;
            }
            i2++;
        }
        if (i2 >= i || bArr[i2] != 60) {
            return false;
        }
        String lowerCase = new String(bArr, i2, Math.min(i - i2, 64)).toLowerCase(Locale.ROOT);
        return lowerCase.startsWith("<!doctype") || lowerCase.startsWith("<html") || lowerCase.startsWith("<head") || lowerCase.startsWith("<body") || lowerCase.startsWith("<?xml") || lowerCase.startsWith("<script");
    }

    public static String l(Context context, String str) throws Exception {
        Exception exc = null;
        for (String[] strArr : m(context, str)) {
            try {
                String strB = b(strArr[0]);
                e(context, strArr[1]);
                return strB;
            } catch (Exception e) {
                Log.w("BCEspelhos", "falhou " + g(strArr[0]) + " (" + str.replaceAll("\\?.*", "") + "): " + e.getMessage());
                exc = e;
            }
        }
        if (exc != null) {
            throw exc;
        }
        throw new Exception("sem base");
    }

    public static List m(Context context, String str) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        List<String> listD = d(context);
        if (str.startsWith(ProxyConfig.MATCH_HTTP)) {
            Iterator it = listD.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strSubstring = null;
                    break;
                }
                String str2 = (String) it.next();
                if (str.startsWith(str2)) {
                    strSubstring = str.substring(str2.length());
                    break;
                }
            }
        } else {
            strSubstring = str;
        }
        if (strSubstring == null && str.startsWith("https://blackcity.shop/blackcity/")) {
            strSubstring = str.substring(33);
        }
        if (strSubstring == null && str.startsWith("https://blackcity.shop/blackcity/")) {
            strSubstring = str.substring(33);
        }
        if (strSubstring == null) {
            arrayList.add(new String[]{str, null});
            return arrayList;
        }
        for (String str3 : listD) {
            arrayList.add(new String[]{str3 + strSubstring, str3});
        }
        return arrayList;
    }
}
