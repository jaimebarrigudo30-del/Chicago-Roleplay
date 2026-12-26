package com.imperiocity.tools;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import com.downloader.Constants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.UByte;

/* loaded from: classes28.dex */
public final class CacheExtra {
    static final String URL = "https://www.dropbox.com/scl/fi/i1v6obahv2q7hwzdyefrz/imperio_atualizacao_cache_v1.zip?rlkey=2hgftgkcrb8srvq0ga2d6ltpf&dl=1";
    static final String ZIP_SHA = "4d11e3796911761b3b7f216bdc4c53e199f407a6f8f2697e7c92528b9f8281aa";
    static final long ZIP_SIZE = 35057702;
    static Throwable error;
    static final String[] NAMES = {"imperio_danca/ped.ifp", "imperio_admin282_v2/model_old.bin", "imperio_admin282_v2/model.bin", "imperio_admin282_v2/samp_new.dat", "imperio_admin282_v2/samp_new.toc", "imperio_admin282_v2/samp_new.txt"};
    static final long[] SIZES = {26154816, 405504, 405504, 60358164, 7236, 107581};
    static final String[] HASHES = {"0fc834c397af97aa4317a4217cd5ab1e88ab233ba74ae31365fa682cfb7ed0c0", "fcaca3dc6069bfd3a5f9c4744a866b371a6e3bd172496368aebcda047328bb33", "9a5a37f6e63d6b3acf4a5f15ee27a4a2fad56582cc0002e1e988c484fc597fb4", "530c576be7c5791ab4d7d5191df4a01eea85903df6a6b1ac8c9d8d48eb337a07", "d679377ed4b83d5c7888da5d0107286b44058842b3e0f25a3333c7f6cf51cd27", "71fff3c7ef9a22b9d30deca60bf3ba962e72261f125f2210a727faf1ae907b20"};
    static boolean running = false;
    static boolean ready = false;

    public static synchronized boolean await(Activity activity) {
        boolean z;
        File externalFilesDir = activity.getExternalFilesDir(null);
        z = false;
        if (ready && (externalFilesDir == null || !valid(new File(externalFilesDir, "imperio_cache_extra")))) {
            ready = false;
        }
        if (!running && !ready) {
            start(activity);
        }
        while (running) {
            try {
                CacheExtra.class.wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        if (ready && error == null) {
            z = true;
        }
        return z;
    }

    static String digest(File file) throws Exception {
        int i;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        try {
            byte[] bArr = new byte[131072];
            while (true) {
                int i2 = bufferedInputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            bufferedInputStream.close();
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest.digest()) {
                int i3 = b & UByte.MAX_VALUE;
                sb.append(Character.forDigit(i3 >> 4, 16)).append(Character.forDigit(i3 & 15, 16));
            }
            return sb.toString();
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static void download(File file) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(URL).openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(45000);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setRequestProperty(Constants.USER_AGENT, "ImperioCityCache/1.0");
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                throw new IOException("Servidor de cache respondeu " + responseCode);
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[131072];
                    long j = 0;
                    while (true) {
                        int i = bufferedInputStream.read(bArr);
                        if (i == -1) {
                            fileOutputStream.flush();
                            fileOutputStream.getFD().sync();
                            fileOutputStream.close();
                            bufferedInputStream.close();
                            if (j != ZIP_SIZE || !ZIP_SHA.equals(digest(file))) {
                                throw new IOException("Download incompleto ou alterado");
                            }
                            return;
                        }
                        j += i;
                        if (j > ZIP_SIZE) {
                            throw new IOException("Pacote excede tamanho esperado");
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
        } finally {
            httpURLConnection.disconnect();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        throw new java.io.IOException("Diretorio indisponivel");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a5, code lost:
    
        throw new java.io.IOException("Arquivo excedeu tamanho");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a6, code lost:
    
        r6.flush();
        r6.getFD().sync();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b0, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b9, code lost:
    
        if (r8 != com.imperiocity.tools.CacheExtra.SIZES[r7]) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c7, code lost:
    
        if (com.imperiocity.tools.CacheExtra.HASHES[r7].equals(digest(r3)) == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
    
        throw new java.io.IOException("Arquivo inesperado no cache");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void extract(File file, File file2) throws Exception {
        byte[] bArr;
        int length = NAMES.length;
        boolean[] zArr = new boolean[length];
        if (!file2.mkdirs() && !file2.isDirectory()) {
            throw new IOException("Sem espaco para preparar cache");
        }
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
        try {
            bArr = new byte[131072];
        } catch (Throwable th) {
            try {
                zipInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
        loop0: while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                zipInputStream.close();
                for (int i = 0; i < length; i++) {
                    if (!zArr[i]) {
                        throw new IOException("Pacote incompleto");
                    }
                }
                return;
            }
            int i2 = -1;
            for (int i3 = 0; i3 < NAMES.length; i3++) {
                if (NAMES[i3].equals(nextEntry.getName())) {
                    i2 = i3;
                }
            }
            if (i2 < 0 || zArr[i2] || nextEntry.isDirectory()) {
                break;
            }
            zArr[i2] = true;
            File file3 = new File(file2, NAMES[i2]);
            if (!file3.getParentFile().mkdirs() && !file3.getParentFile().isDirectory()) {
                break;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            long j = 0;
            while (true) {
                try {
                    int i4 = zipInputStream.read(bArr);
                    if (i4 == -1) {
                        break;
                    }
                    j += i4;
                    if (j > SIZES[i2]) {
                        break loop0;
                    } else {
                        fileOutputStream.write(bArr, 0, i4);
                    }
                } catch (Throwable th3) {
                    try {
                        fileOutputStream.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            }
            zipInputStream.close();
            throw th;
            zipInputStream.closeEntry();
        }
    }

    static void prepare(File file) throws Exception {
        prepareOriginal(file);
        PracaPatch.baixar(file);
    }

    static void prepareOriginal(File file) throws Exception {
        if (file == null || !file.isDirectory()) {
            throw new IOException("Pasta do cache indisponivel");
        }
        File file2 = new File(file, "imperio_cache_extra");
        File file3 = new File(file, "imperio_cache_extra.tmp");
        file3 = new File(file, "imperio_cache_extra.old");
        File file4 = new File(file, "imperio_cache_extra.download");
        if (valid(file2)) {
            remove(file3);
            return;
        }
        if (!file2.exists() && file3.exists() && !file3.renameTo(file2)) {
            throw new IOException("Falha ao recuperar pacote anterior");
        }
        if (valid(file2)) {
            remove(file3);
            return;
        }
        remove(file3);
        remove(file4);
        try {
            download(file4);
            extract(file4, file3);
            if (!valid(file3)) {
                throw new IOException("Cache incompleto");
            }
            if (file3.exists()) {
                remove(file3);
            }
            if (file2.exists() && !file2.renameTo(file3)) {
                throw new IOException("Nao foi possivel guardar pacote anterior");
            }
            if (file3.renameTo(file2)) {
                remove(file3);
            } else {
                if (file3.exists()) {
                    file3.renameTo(file2);
                }
            }
        } finally {
            remove(file4);
            remove(file3);
        }
    }

    static void remove(File file) {
        File[] fileArrListFiles;
        if (file == null) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                remove(file2);
            }
        }
        file.delete();
    }

    public static synchronized void start(final Activity activity) {
        RioDiag.iniciar(activity);
        CacheMemo.init(activity.getFilesDir());
        if (!running && !ready) {
            running = true;
            error = null;
            final File externalFilesDir = activity.getExternalFilesDir(null);
            try {
                new Thread(new Runnable() { // from class: com.imperiocity.tools.CacheExtra.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Throwable th;
                        try {
                            th = null;
                            if (!CacheExtra.valid(externalFilesDir == null ? null : new File(externalFilesDir, "imperio_cache_extra"))) {
                                CacheExtra.toast(activity, "Preparando atualizacao do cache. Aguarde...");
                            }
                            CacheExtra.prepare(externalFilesDir);
                        } catch (Throwable th2) {
                            th = th2;
                            Log.e("ImperioCacheExtra", "Erro ao preparar cache", th);
                        }
                        synchronized (CacheExtra.class) {
                            CacheExtra.ready = th == null;
                            CacheExtra.error = th;
                            CacheExtra.running = false;
                            CacheExtra.class.notifyAll();
                        }
                        if (th != null) {
                            CacheExtra.toast(activity, "Nao foi possivel baixar o cache. Confira a internet e tente novamente.");
                        }
                    }
                }, "ImperioCacheExtra").start();
            } catch (Throwable th) {
                running = false;
                error = th;
                CacheExtra.class.notifyAll();
            }
        }
    }

    static void toast(final Activity activity, final String str) {
        try {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.imperiocity.tools.CacheExtra.1
                @Override // java.lang.Runnable
                public void run() {
                    if (activity.isFinishing()) {
                        return;
                    }
                    Toast.makeText(activity, str, 1).show();
                }
            });
        } catch (Throwable th) {
        }
    }

    static boolean valid(File file) {
        if (file == null) {
            return false;
        }
        String strSnapshot = CacheMemo.snapshot(file, NAMES, SIZES, HASHES);
        if (CacheMemo.hit(file, strSnapshot)) {
            return true;
        }
        for (int i = 0; i < NAMES.length; i++) {
            try {
                File file2 = new File(file, NAMES[i]);
                if (!file2.isFile() || file2.length() != SIZES[i] || !HASHES[i].equals(digest(file2))) {
                    return false;
                }
            } catch (Exception e) {
                return false;
            }
        }
        CacheMemo.finish(file, NAMES, SIZES, HASHES, strSnapshot);
        return true;
    }
}
