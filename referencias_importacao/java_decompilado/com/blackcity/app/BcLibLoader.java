package com.blackcity.app;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.downloader.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final class BcLibLoader {
    private static final String BASE = "https://blackcity.tech/blackcity/dev/";
    public static final boolean CANAL_TESTE = false;
    private static final long ESPERA_INJECAO_MS = 15000;
    private static final int TIMEOUT_LIB = 25000;
    private static final int TIMEOUT_VER = 8000;
    private static volatile String caminhoNucleo;
    private static final CountDownLatch pronto = new CountDownLatch(1);
    private static volatile boolean iniciado = false;

    /* renamed from: com.blackcity.app.BcLibLoader$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context val$app;

        public AnonymousClass1(Context context) {
            this.val$app = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                BcLibLoader.baixarSeNovo(this.val$app);
            } catch (Throwable unused) {
            }
            BcLibLoader.pronto.countDown();
        }
    }

    private BcLibLoader() {
    }

    private static HttpURLConnection abrir(String str, int i) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setReadTimeout(i);
        httpURLConnection.setRequestProperty(Constants.USER_AGENT, "BlackCity/loader (Android)");
        httpURLConnection.setInstanceFollowRedirects(true);
        return httpURLConnection;
    }

    private static boolean baixarArquivo(String str, File file, int i) {
        HttpURLConnection httpURLConnectionAbrir;
        try {
            httpURLConnectionAbrir = abrir(str, i);
        } catch (Throwable unused) {
            httpURLConnectionAbrir = null;
        }
        try {
            if (httpURLConnectionAbrir.getResponseCode() != 200) {
                httpURLConnectionAbrir.disconnect();
                return false;
            }
            InputStream inputStream = httpURLConnectionAbrir.getInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[65536];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i2);
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            inputStream.close();
            boolean z = file.length() > 0;
            httpURLConnectionAbrir.disconnect();
            return z;
        } catch (Throwable unused2) {
            if (httpURLConnectionAbrir != null) {
                httpURLConnectionAbrir.disconnect();
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void baixarSeNovo(Context context) {
        try {
            File file = new File(context.getFilesDir(), "nucleo");
            file.mkdirs();
            File file2 = new File(file, "libblackcity.so");
            File file3 = new File(file, "libblackcity.ver");
            String strBaixarTexto = baixarTexto("https://blackcity.tech/blackcity/dev/libblackcity.ver", TIMEOUT_VER);
            String strTrim = file3.exists() ? ler(file3).trim() : "";
            boolean z = (strBaixarTexto == null || (file2.exists() && strBaixarTexto.trim().equals(strTrim))) ? false : true;
            if (z) {
                File file4 = new File(file, "libblackcity.so.part");
                if (baixarArquivo(BASE + nomeArquivoAbi(), file4, TIMEOUT_LIB)) {
                    String[] strArrSplit = strBaixarTexto.trim().split("\\s+");
                    if ((strArrSplit.length < 2 || strArrSplit[1].equalsIgnoreCase(sha256(file4))) && file4.length() > 0) {
                        if (file2.exists()) {
                            file2.delete();
                        }
                        if (file4.renameTo(file2)) {
                            escrever(file3, strBaixarTexto.trim());
                        }
                    } else {
                        file4.delete();
                    }
                }
            }
            if (file2.exists() && file2.length() > 0) {
                caminhoNucleo = file2.getAbsolutePath();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("canal dev: remoto=");
            sb.append(strBaixarTexto);
            sb.append(" local=");
            sb.append(strTrim);
            sb.append(" baixou=");
            sb.append(z);
            sb.append(" arquivo=");
            sb.append(file2.exists() ? file2.length() : -1L);
            Log.i("BcLibLoader", sb.toString());
        } catch (Throwable th) {
            Log.i("BcLibLoader", "canal dev falhou: " + th);
        }
    }

    private static String baixarTexto(String str, int i) {
        HttpURLConnection httpURLConnectionAbrir;
        try {
            httpURLConnectionAbrir = abrir(str, i);
        } catch (Throwable unused) {
            httpURLConnectionAbrir = null;
        }
        try {
            if (httpURLConnectionAbrir.getResponseCode() != 200) {
                httpURLConnectionAbrir.disconnect();
                return null;
            }
            InputStream inputStream = httpURLConnectionAbrir.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 <= 0) {
                    inputStream.close();
                    String str2 = new String(byteArrayOutputStream.toByteArray(), Key.STRING_CHARSET_NAME);
                    httpURLConnectionAbrir.disconnect();
                    return str2;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Throwable unused2) {
            if (httpURLConnectionAbrir != null) {
                httpURLConnectionAbrir.disconnect();
            }
            return null;
        }
    }

    public static boolean carregarNucleo() {
        return false;
    }

    private static void escrever(File file, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(str.getBytes(Key.STRING_CHARSET_NAME));
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Throwable unused) {
        }
    }

    private static String ler(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    fileInputStream.close();
                    return new String(byteArrayOutputStream.toByteArray(), Key.STRING_CHARSET_NAME);
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String nomeArquivoAbi() {
        return Process.is64Bit() ? "libblackcity_arm64.so" : "libblackcity_arm32.so";
    }

    public static void prepararNucleo(Context context) {
        pronto.countDown();
    }

    private static String sha256(File file) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[65536];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
