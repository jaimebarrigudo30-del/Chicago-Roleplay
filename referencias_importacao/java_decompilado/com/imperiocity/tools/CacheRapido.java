package com.imperiocity.tools;

import android.app.Activity;
import android.webkit.WebView;
import com.downloader.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.UByte;
import org.jsoup.helper.HttpConnection;

/* loaded from: classes52.dex */
public final class CacheRapido {
    private static final String HASH = "5557fea158e68d418591e4d1f8faba2557e3e57ae6d7ab6949eed711dbe289fa";
    private static final int PARTS = 4;
    private static final long SIZE = 1502420577;
    private static final String URL = "https://dl.dropboxusercontent.com/scl/fi/35w2ew3iz7aqsa9kqq6e2/files.zip?rlkey=4k3l3getqzv1qxq25k46dep8p&dl=1";

    interface Progress {
        void update(long j, long j2);
    }

    private static final class SemRange extends IOException {
        SemRange(String str) {
            super(str);
        }
    }

    static void apagar(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException("Nao foi possivel limpar arquivo temporario");
        }
    }

    static String baixar(final String str, final long j, String str2, final File file, final Progress progress) throws Exception {
        long j2;
        int i;
        if (j <= 0 || str2.length() != 64) {
            throw new IOException("Configuracao de cache invalida");
        }
        final AtomicLong atomicLong = new AtomicLong();
        int i2 = 0;
        while (true) {
            j2 = 1;
            if (i2 >= 4) {
                break;
            }
            File fileParte = parte(file, i2);
            long length = fileParte.length();
            if (length > (fim(j, i2) - inicio(j, i2)) + 1) {
                apagar(fileParte);
                length = 0;
            }
            atomicLong.addAndGet(length);
            i2++;
        }
        if (file.exists()) {
            apagar(file);
        }
        progress.update(atomicLong.get(), j);
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4);
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (i = 4; i3 < i; i = 4) {
            final int i4 = i3;
            ExecutorService executorService = executorServiceNewFixedThreadPool;
            arrayList.add(executorService.submit(new Callable<Void>() { // from class: com.imperiocity.tools.CacheRapido.2
                /* JADX WARN: Code restructure failed: missing block: B:49:0x0131, code lost:
                
                    throw new java.io.EOFException("Conexao interrompida");
                 */
                /* JADX WARN: Code restructure failed: missing block: B:63:0x014e, code lost:
                
                    r22 = r6;
                    r10.close();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:64:0x0153, code lost:
                
                    r15.close();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:65:0x0156, code lost:
                
                    if (r4 == null) goto L159;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:83:0x0198, code lost:
                
                    r0 = e;
                 */
                /* JADX WARN: Removed duplicated region for block: B:101:0x01bb  */
                /* JADX WARN: Removed duplicated region for block: B:114:0x01df  */
                /* JADX WARN: Removed duplicated region for block: B:161:0x01cb A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:66:0x0158 A[PHI: r0 r4 r16 r18 r20 r22
                  0x0158: PHI (r0v17 'e' java.io.IOException) = (r0v15 'e' java.io.IOException), (r0v5 'e' java.io.IOException) binds: [B:106:0x01c8, B:65:0x0156] A[DONT_GENERATE, DONT_INLINE]
                  0x0158: PHI (r4v6 java.net.HttpURLConnection) = (r4v4 java.net.HttpURLConnection), (r4v13 java.net.HttpURLConnection) binds: [B:106:0x01c8, B:65:0x0156] A[DONT_GENERATE, DONT_INLINE]
                  0x0158: PHI (r16v4 long) = (r16v2 long), (r16v9 long) binds: [B:106:0x01c8, B:65:0x0156] A[DONT_GENERATE, DONT_INLINE]
                  0x0158: PHI (r18v5 long) = (r18v3 long), (r18v6 long) binds: [B:106:0x01c8, B:65:0x0156] A[DONT_GENERATE, DONT_INLINE]
                  0x0158: PHI (r20v4 long) = (r20v2 long), (r20v7 long) binds: [B:106:0x01c8, B:65:0x0156] A[DONT_GENERATE, DONT_INLINE]
                  0x0158: PHI (r22v3 long) = (r22v1 long), (r22v10 long) binds: [B:106:0x01c8, B:65:0x0156] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Void call() throws Exception {
                    HttpURLConnection httpURLConnection;
                    long j3;
                    long j4;
                    long j5;
                    long j6;
                    HttpURLConnection httpURLConnectionConectar;
                    FileOutputStream fileOutputStream;
                    File fileParte2 = CacheRapido.parte(file, i4);
                    long jInicio = CacheRapido.inicio(j, i4);
                    long jFim = CacheRapido.fim(j, i4);
                    long j7 = (jFim - jInicio) + 1;
                    if (j7 <= 0) {
                        return null;
                    }
                    IOException e = null;
                    int i5 = 0;
                    loop0: while (i5 < 3 && fileParte2.length() < j7) {
                        String str3 = "Download interrompido";
                        if (Thread.currentThread().isInterrupted()) {
                            throw new InterruptedIOException("Download interrompido");
                        }
                        long length2 = jInicio + fileParte2.length();
                        try {
                            try {
                                j3 = jInicio;
                            } catch (IOException e2) {
                                e = e2;
                                j3 = jInicio;
                            }
                            try {
                                httpURLConnectionConectar = CacheRapido.conectar(str, "bytes=" + length2 + "-" + jFim);
                                try {
                                    try {
                                        try {
                                            int responseCode = httpURLConnectionConectar.getResponseCode();
                                            j5 = j7;
                                            try {
                                                String str4 = "bytes " + length2 + "-" + jFim + "/" + j;
                                                if (responseCode == 200 || responseCode == 416) {
                                                    throw new SemRange("Servidor nao confirmou partes");
                                                }
                                                if (responseCode == 206 && !str4.equalsIgnoreCase(httpURLConnectionConectar.getHeaderField("Content-Range"))) {
                                                    throw new SemRange("Servidor nao confirmou partes");
                                                }
                                                if (responseCode != 206) {
                                                    throw new IOException("Servidor retornou HTTP " + responseCode);
                                                }
                                                String headerField = httpURLConnectionConectar.getHeaderField(HttpConnection.CONTENT_ENCODING);
                                                if (headerField != null && !headerField.equalsIgnoreCase("identity")) {
                                                    throw new SemRange("Codificacao de partes invalida");
                                                }
                                                long j8 = (jFim - length2) + 1;
                                                int i6 = 131072;
                                                byte[] bArr = new byte[131072];
                                                BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnectionConectar.getInputStream());
                                                try {
                                                    fileOutputStream = new FileOutputStream(fileParte2, true);
                                                } catch (Throwable th) {
                                                    th = th;
                                                }
                                                while (true) {
                                                    j6 = 0;
                                                    if (j8 > 0) {
                                                        try {
                                                            if (Thread.currentThread().isInterrupted()) {
                                                                throw new InterruptedIOException(str3);
                                                            }
                                                            long j9 = jFim;
                                                            try {
                                                                int i7 = bufferedInputStream.read(bArr, 0, (int) Math.min(j8, i6));
                                                                if (i7 < 0) {
                                                                    break loop0;
                                                                }
                                                                if (i7 == 0) {
                                                                    jFim = j9;
                                                                } else {
                                                                    fileOutputStream.write(bArr, 0, i7);
                                                                    long j10 = i7;
                                                                    j8 -= j10;
                                                                    progress.update(atomicLong.addAndGet(j10), j);
                                                                    jFim = j9;
                                                                    str3 = str3;
                                                                    i6 = 131072;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                Throwable th3 = th;
                                                                try {
                                                                    fileOutputStream.close();
                                                                    throw th3;
                                                                } catch (Throwable th4) {
                                                                    th3.addSuppressed(th4);
                                                                    throw th3;
                                                                }
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                        }
                                                    } else {
                                                        try {
                                                            break;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                        }
                                                    }
                                                    th = th6;
                                                    Throwable th7 = th;
                                                    try {
                                                        bufferedInputStream.close();
                                                        throw th7;
                                                    } catch (Throwable th8) {
                                                        th7.addSuppressed(th8);
                                                        throw th7;
                                                    }
                                                }
                                            } catch (IOException e3) {
                                                e = e3;
                                                j4 = jFim;
                                                j6 = 0;
                                                if (i5 < 2) {
                                                    Thread.sleep((i5 + 1) * 500);
                                                }
                                                if (httpURLConnectionConectar != null) {
                                                    httpURLConnectionConectar.disconnect();
                                                }
                                                i5++;
                                                jInicio = j3;
                                                j7 = j5;
                                                jFim = j4;
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            httpURLConnection = httpURLConnectionConectar;
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                            throw th;
                                        }
                                    } catch (SemRange e4) {
                                        e = e4;
                                        httpURLConnection = httpURLConnectionConectar;
                                        try {
                                            throw e;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            if (httpURLConnection != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (IOException e5) {
                                    e = e5;
                                    j4 = jFim;
                                    j5 = j7;
                                }
                            } catch (IOException e6) {
                                e = e6;
                                j4 = jFim;
                                j5 = j7;
                                j6 = 0;
                                httpURLConnectionConectar = null;
                                if (i5 < 2) {
                                }
                                if (httpURLConnectionConectar != null) {
                                }
                                i5++;
                                jInicio = j3;
                                j7 = j5;
                                jFim = j4;
                            }
                        } catch (SemRange e7) {
                            e = e7;
                            httpURLConnection = null;
                        } catch (Throwable th11) {
                            th = th11;
                            httpURLConnection = null;
                        }
                    }
                    if (fileParte2.length() == j7) {
                        return null;
                    }
                    if (e != null) {
                        throw e;
                    }
                    throw new EOFException("Parte incompleta");
                }
            }));
            i3++;
            j2 = j2;
            executorServiceNewFixedThreadPool = executorService;
        }
        ExecutorService executorService2 = executorServiceNewFixedThreadPool;
        long j3 = j2;
        executorService2.shutdown();
        Iterator it = arrayList.iterator();
        Exception iOException = null;
        boolean z = false;
        while (it.hasNext()) {
            boolean z2 = z;
            while (true) {
                try {
                    ((Future) it.next()).get();
                    break;
                } catch (InterruptedException e) {
                    z2 = true;
                } catch (ExecutionException e2) {
                    Throwable cause = e2.getCause();
                    if (iOException == null) {
                        iOException = cause instanceof Exception ? (Exception) cause : new IOException(cause);
                    }
                }
            }
            z = z2;
        }
        while (!executorService2.isTerminated()) {
            try {
                executorService2.awaitTermination(j3, TimeUnit.SECONDS);
            } catch (InterruptedException e3) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("Download interrompido; partes preservadas");
        }
        if (iOException != null) {
            if (!(iOException instanceof SemRange)) {
                throw iOException;
            }
            limpar(file);
            return baixarSequencial(str, j, str2, file, progress);
        }
        progress.update(j, j);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), 131072);
            try {
                byte[] bArr = new byte[131072];
                for (int i5 = 0; i5 < 4; i5++) {
                    File fileParte2 = parte(file, i5);
                    if (fileParte2.length() != (fim(j, i5) - inicio(j, i5)) + j3) {
                        throw new IOException("Parte ausente");
                    }
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileParte2), 131072);
                    while (true) {
                        try {
                            int i6 = bufferedInputStream.read(bArr);
                            if (i6 == -1) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i6);
                            messageDigest.update(bArr, 0, i6);
                        } finally {
                        }
                    }
                    bufferedInputStream.close();
                    bufferedOutputStream.flush();
                    apagar(fileParte2);
                }
                bufferedOutputStream.close();
                String strHex = hex(messageDigest.digest());
                if (str2.equalsIgnoreCase(strHex)) {
                    limpar(file);
                    return strHex;
                }
                apagar(file);
                limpar(file);
                throw new IOException("Cache alterado ou incompleto; tente novamente");
            } finally {
            }
        } catch (Exception e4) {
            apagar(file);
            throw e4;
        }
    }

    static String baixarSequencial(String str, long j, String str2, File file, Progress progress) throws Exception {
        HttpURLConnection httpURLConnectionConectar = conectar(str, null);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        try {
            if (httpURLConnectionConectar.getResponseCode() != 200) {
                throw new IOException("Servidor retornou HTTP " + httpURLConnectionConectar.getResponseCode());
            }
            String headerField = httpURLConnectionConectar.getHeaderField(HttpConnection.CONTENT_ENCODING);
            if (headerField != null && !headerField.equalsIgnoreCase("identity")) {
                throw new IOException("Codificacao invalida");
            }
            byte[] bArr = new byte[131072];
            BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnectionConectar.getInputStream());
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), 131072);
                long j2 = 0;
                while (true) {
                    try {
                        int i = bufferedInputStream.read(bArr);
                        if (i == -1) {
                            bufferedOutputStream.close();
                            bufferedInputStream.close();
                            String strHex = hex(messageDigest.digest());
                            if (j2 == j && str2.equalsIgnoreCase(strHex)) {
                                limpar(file);
                                return strHex;
                            }
                            apagar(file);
                            throw new IOException("Cache alterado ou incompleto");
                        }
                        j2 += i;
                        if (j2 > j) {
                            throw new IOException("Cache maior que o esperado");
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                        messageDigest.update(bArr, 0, i);
                        progress.update(j2, j);
                    } finally {
                    }
                }
            } finally {
            }
        } finally {
            httpURLConnectionConectar.disconnect();
        }
    }

    static HttpURLConnection conectar(String str, String str2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(90000);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setRequestProperty(Constants.USER_AGENT, "Mozilla/5.0");
        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        if (str2 != null) {
            httpURLConnection.setRequestProperty(Constants.RANGE, str2);
        }
        return httpURLConnection;
    }

    public static String download(final Activity activity, final WebView webView, File file) throws Exception {
        final long[] jArr = {0};
        return baixar(URL, SIZE, HASH, file, new Progress() { // from class: com.imperiocity.tools.CacheRapido.1
            @Override // com.imperiocity.tools.CacheRapido.Progress
            public synchronized void update(long j, long j2) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - jArr[0] >= 500 || j >= j2) {
                    jArr[0] = jCurrentTimeMillis;
                    CacheInstaller.ui(activity, webView, (int) Math.min(70L, (j * 70) / j2), j >= j2 ? "Conferindo o cache baixado..." : "Baixando dados do jogo...", 0);
                }
            }
        });
    }

    static long fim(long j, int i) {
        return ((j * (i + 1)) / 4) - 1;
    }

    static String hex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
        }
        return sb.toString();
    }

    static long inicio(long j, int i) {
        return (j * i) / 4;
    }

    static void limpar(File file) throws IOException {
        for (int i = 0; i < 4; i++) {
            apagar(parte(file, i));
        }
    }

    static File parte(File file, int i) {
        return new File(file.getParentFile(), "imperio_cache_5557fea1.part" + i);
    }
}
