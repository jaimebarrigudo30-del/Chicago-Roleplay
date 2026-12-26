package com.blackcity.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import ch.qos.logback.classic.Level;
import com.bumptech.glide.load.Key;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class j {
    public static boolean a;

    public class a implements Thread.UncaughtExceptionHandler {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Thread.UncaughtExceptionHandler b;

        public a(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.a = context;
            this.b = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            try {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                String str = System.currentTimeMillis() + "\nthread " + thread.getName() + "\n" + stringWriter;
                FileOutputStream fileOutputStream = new FileOutputStream(new File(this.a.getFilesDir(), "bc_erro_java.txt"));
                fileOutputStream.write(str.getBytes(Key.STRING_CHARSET_NAME));
                fileOutputStream.close();
            } catch (Throwable unused) {
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ int c;
        public final /* synthetic */ c d;

        public b(Context context, boolean z, int i, c cVar) {
            this.a = context;
            this.b = z;
            this.c = i;
            this.d = cVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            c cVar;
            c cVar2;
            SharedPreferences sharedPreferences;
            File file;
            File file2;
            long jLastModified;
            boolean zIsFile;
            boolean z;
            String str = "BCRelatorio";
            boolean z2 = false;
            try {
                sharedPreferences = this.a.getSharedPreferences("bc_lancador", 0);
                File externalFilesDir = this.a.getExternalFilesDir(null);
                if (externalFilesDir == null) {
                    externalFilesDir = this.a.getFilesDir();
                }
                file = new File(externalFilesDir, "SAMP/crashlog.log");
                file2 = new File(this.a.getFilesDir(), "bc_erro_java.txt");
                jLastModified = file.isFile() ? file.lastModified() : 0L;
                zIsFile = file2.isFile();
                z = jLastModified > 0 && jLastModified != sharedPreferences.getLong("rel_samp", 0L);
            } catch (Throwable th) {
                th = th;
            }
            if (!this.b && !zIsFile && !z) {
                if (cVar2 != null) {
                    return;
                } else {
                    return;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("app", this.c);
            jSONObject.put("dados", sharedPreferences.getInt("versao_dados", 0));
            jSONObject.put("manual", this.b);
            jSONObject.put("marca", Build.MANUFACTURER);
            jSONObject.put("modelo", Build.MODEL);
            jSONObject.put("android", Build.VERSION.RELEASE);
            jSONObject.put("sdk", Build.VERSION.SDK_INT);
            JSONArray jSONArray = new JSONArray();
            String[] strArr = Build.SUPPORTED_ABIS;
            try {
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    int i2 = length;
                    try {
                        jSONArray.put(strArr[i]);
                        i++;
                        length = i2;
                    } catch (Throwable th2) {
                        th = th2;
                        str = "BCRelatorio";
                        z2 = false;
                        try {
                            Log.w(str, "relatório: " + th);
                            cVar = this.d;
                            if (cVar == null) {
                            }
                            cVar.a(z2);
                        } finally {
                            cVar2 = this.d;
                            if (cVar2 != null) {
                                cVar2.a(z2);
                            }
                        }
                    }
                }
                jSONObject.put("abis", jSONArray);
                jSONObject.put("nick", sharedPreferences.getString("nick", ""));
                StringBuilder sb = new StringBuilder();
                sb.append(sharedPreferences.getString("host", ""));
                sb.append(":");
                try {
                    sb.append(sharedPreferences.getInt("porta", 0));
                    jSONObject.put("servidor", sb.toString());
                    if (zIsFile) {
                        jSONObject.put("erro_java", j.e(file2, 30000));
                    }
                    if (z || this.b) {
                        jSONObject.put("crashlog_samp", j.e(file, Level.ERROR_INT));
                    }
                    jSONObject.put("logcat", j.f());
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://blackcity.shop/bcrel/r.php").openConnection();
                    httpURLConnection.setConnectTimeout(12000);
                    httpURLConnection.setReadTimeout(15000);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("X-BC", "2763f508f51dae1dd4c3");
                    byte[] bytes = jSONObject.toString().getBytes(Key.STRING_CHARSET_NAME);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(bytes);
                    outputStream.close();
                    z2 = httpURLConnection.getResponseCode() == 200;
                    httpURLConnection.disconnect();
                    if (z2) {
                        if (zIsFile) {
                            file2.delete();
                        }
                        sharedPreferences.edit().putLong("rel_samp", jLastModified).apply();
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("relatório ");
                    sb2.append(z2 ? "enviado" : "falhou");
                    str = "BCRelatorio";
                    Log.i(str, sb2.toString());
                    cVar = this.d;
                    if (cVar == null) {
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = "BCRelatorio";
                    Log.w(str, "relatório: " + th);
                    cVar = this.d;
                    if (cVar == null) {
                        return;
                    }
                    cVar.a(z2);
                }
            } catch (Throwable th4) {
                th = th4;
            }
            cVar.a(z2);
        }
    }

    public interface c {
        void a(boolean z);
    }

    public static void c(Context context, int i, boolean z, c cVar) {
        new Thread(new b(context.getApplicationContext(), z, i, cVar)).start();
    }

    public static synchronized void d(Context context) {
        if (!a && context != null) {
            a = true;
            Thread.setDefaultUncaughtExceptionHandler(new a(context.getApplicationContext(), Thread.getDefaultUncaughtExceptionHandler()));
        }
    }

    public static String e(File file, int i) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            long length = file.length();
            long j = i;
            if (length > j) {
                fileInputStream.skip(length - j);
            }
            int iMin = (int) Math.min(length, j);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = fileInputStream.read(bArr, i2, iMin - i2);
                if (i3 <= 0) {
                    break;
                }
                i2 += i3;
            }
            fileInputStream.close();
            return new String(bArr, 0, i2, Key.STRING_CHARSET_NAME);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String f() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-t", "500", "-v", "time"}).getInputStream()));
            StringBuilder sb = new StringBuilder();
            do {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.contains("AndroidRuntime") || line.contains("FATAL") || line.contains("DEBUG") || line.contains("BC") || line.contains("AXL") || line.contains("libc") || line.contains("Exception") || line.contains("SAMP") || line.contains("BASS")) {
                    sb.append(line);
                    sb.append('\n');
                }
            } while (sb.length() <= 60000);
            bufferedReader.close();
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
