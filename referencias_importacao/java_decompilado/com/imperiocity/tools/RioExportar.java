package com.imperiocity.tools;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.imperiocity.organizador.Resolver;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import org.schabi.newpipe.extractor.stream.Stream;

/* loaded from: classes37.dex */
public final class RioExportar {
    static final String IP = "http://159.223.110.159:4321";
    static final long LIMITE_LOG = 2000000;
    static final String MARCA = "imperio_export_v3.ok";
    static final String TAG = "ICRioExportar";
    static volatile File logVivo = null;
    static volatile boolean iniciado = false;

    private RioExportar() {
    }

    private static File alvoLog(File file) {
        File file2;
        String[] strArr = {"/sdcard/Download", "/storage/emulated/0/Download", "/sdcard"};
        for (int i = 0; i < 3; i++) {
            try {
                file2 = new File(strArr[i]);
            } catch (Throwable th) {
            }
            if (file2.isDirectory() && file2.canWrite()) {
                return new File(file2, "imperio_log_vivo.txt");
            }
        }
        return new File(file, "imperio_log_vivo.txt");
    }

    private static String copiar(File file, File file2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i = fileInputStream2.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                    fileOutputStream.flush();
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th) {
                    }
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                    }
                    return "ok";
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = fileInputStream2;
                    try {
                        String str = "erro " + th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th4) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th5) {
                            }
                        }
                        return str;
                    } finally {
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            fileOutputStream = null;
        }
    }

    public static void enviar(Context context) {
        try {
            final File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null || iniciado) {
                return;
            }
            iniciado = true;
            Thread thread = new Thread(new Runnable() { // from class: com.imperiocity.tools.RioExportar.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        RioExportar.logContinuo(externalFilesDir);
                    } catch (Throwable th) {
                        Log.e(RioExportar.TAG, "log", th);
                    }
                }
            });
            thread.setDaemon(true);
            thread.start();
            if (new File(externalFilesDir, Resolver.caminho(MARCA)).exists()) {
                return;
            }
            Thread thread2 = new Thread(new Runnable() { // from class: com.imperiocity.tools.RioExportar.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        RioExportar.exportar(externalFilesDir);
                    } catch (Throwable th) {
                        Log.e(RioExportar.TAG, "exp", th);
                    }
                }
            });
            thread2.setDaemon(true);
            thread2.start();
        } catch (Throwable th) {
            Log.e(TAG, "falha ao iniciar", th);
        }
    }

    private static String escrever(File file, String str) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(str.getBytes(Key.STRING_CHARSET_NAME));
                fileOutputStream2.flush();
                try {
                    fileOutputStream2.close();
                } catch (Throwable th) {
                }
                return "ok";
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    return "erro " + th;
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void exportar(File file) {
        StringBuilder sb = new StringBuilder();
        sb.append("export ").append(System.currentTimeMillis()).append("\n");
        File file2 = new File(file, "anim/ped.ifp");
        sb.append("ped.ifp ").append(file2.isFile()).append(Stream.ID_UNKNOWN).append(file2.length()).append("\n");
        boolean zPostar = false;
        String[] strArr = {"/sdcard/Download", "/storage/emulated/0/Download", "/sdcard"};
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            try {
                File file3 = new File(strArr[i]);
                if (file3.isDirectory() && file3.canWrite() && file2.isFile()) {
                    String strCopiar = copiar(file2, new File(file3, "imperio_ped.ifp"));
                    sb.append("copia ").append(file3).append(": ").append(strCopiar).append("\n");
                    if (strCopiar.equals("ok")) {
                        z = true;
                    }
                }
            } catch (Throwable th) {
                sb.append("copia erro ").append(th).append("\n");
            }
        }
        if (!z && file2.isFile()) {
            sb.append("copia app: ").append(copiar(file2, new File(file, "imperio_ped.ifp"))).append("\n");
        }
        if (file2.isFile() && file2.length() > 0) {
            zPostar = postar("http://159.223.110.159:4321/enviar_ped", "ped.ifp", file2, sb);
        }
        escrever(new File(file, Resolver.caminho("imperio_export.txt")), sb.toString());
        if (zPostar) {
            escrever(new File(file, Resolver.caminho(MARCA)), "1");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logContinuo(File file) {
        Process processExec;
        BufferedReader bufferedReader;
        BufferedWriter bufferedWriter;
        logVivo = alvoLog(file);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                processExec = Runtime.getRuntime().exec(new String[]{"logcat", "-v", "time"});
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream(), Key.STRING_CHARSET_NAME), 8192);
                    try {
                        bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(logVivo, true), Key.STRING_CHARSET_NAME), 8192);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                }
            } catch (Throwable th3) {
                th = th3;
                processExec = null;
                bufferedReader = null;
            }
            try {
                bufferedWriter.write("=== IMPERIO CITY log iniciado " + System.currentTimeMillis() + " ===\n");
                bufferedWriter.flush();
                bufferedWriter2 = bufferedWriter;
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        bufferedWriter2.write(line);
                        bufferedWriter2.write("\n");
                        bufferedWriter2.flush();
                        if (logVivo.length() > LIMITE_LOG) {
                            bufferedWriter2.close();
                            new FileOutputStream(logVivo).close();
                            bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(logVivo, true), Key.STRING_CHARSET_NAME), 8192);
                        }
                    } else {
                        try {
                            break;
                        } catch (Throwable th4) {
                        }
                    }
                }
                bufferedReader.close();
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (Throwable th5) {
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                bufferedWriter2 = bufferedWriter;
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.write("erro log: " + th + "\n");
                        bufferedWriter2.flush();
                    } catch (Throwable th7) {
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th8) {
                    }
                }
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (Throwable th9) {
                    }
                }
                if (processExec != null) {
                    processExec.destroy();
                }
                return;
            }
            if (processExec != null) {
                processExec.destroy();
            }
        } catch (Throwable th10) {
        }
    }

    private static boolean postar(String str, String str2, File file, StringBuilder sb) {
        boolean z = false;
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setConnectTimeout(12000);
                httpURLConnection2.setReadTimeout(120000);
                httpURLConnection2.setFixedLengthStreamingMode((int) file.length());
                httpURLConnection2.setRequestProperty("Content-Type", "application/octet-stream");
                httpURLConnection2.setRequestProperty("X-Arquivo", str2);
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[65536];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    outputStream.write(bArr, 0, i);
                }
                fileInputStream.close();
                outputStream.flush();
                outputStream.close();
                int responseCode = httpURLConnection2.getResponseCode();
                sb.append("POST ").append(str).append(" -> ").append(responseCode).append("\n");
                if (responseCode >= 200 && responseCode < 300) {
                    z = true;
                }
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return z;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                try {
                    sb.append("POST ").append(str).append(" -> erro ").append(th).append("\n");
                    return false;
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
