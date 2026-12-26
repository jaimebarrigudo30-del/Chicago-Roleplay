package com.imperiocity.tools;

import android.app.Activity;
import android.webkit.WebView;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.schabi.newpipe.extractor.stream.Stream;

/* loaded from: classes3.dex */
public final class CacheInstaller {
    private static final String HASH = "5557fea158e68d418591e4d1f8faba2557e3e57ae6d7ab6949eed711dbe289fa";
    private static final String URL_CACHE = "https://www.dropbox.com/scl/fi/35w2ew3iz7aqsa9kqq6e2/files.zip?rlkey=4k3l3getqzv1qxq25k46dep8p&st=ojuhsf9t&dl=1";
    private static volatile boolean running = false;

    /* renamed from: com.imperiocity.tools.CacheInstaller$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$msg;
        final /* synthetic */ int val$pct;
        final /* synthetic */ int val$status;
        final /* synthetic */ WebView val$w;

        AnonymousClass1(String str, WebView webView, int i, int i2) {
            this.val$msg = str;
            this.val$w = webView;
            this.val$pct = i;
            this.val$status = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$w.loadUrl("javascript:window.bcCacheProgresso&&window.bcCacheProgresso(" + this.val$pct + ",'" + this.val$msg.replace("\\", "\\\\").replace("'", "\\'").replace("\n", Stream.ID_UNKNOWN).replace("\r", Stream.ID_UNKNOWN) + "'," + this.val$status + ")");
        }
    }

    public static boolean estaOcupado() {
        return running;
    }

    public static void removeTemp(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                removeTemp(file2);
            }
        }
        file.delete();
    }

    public static synchronized void start(final Activity activity, final WebView webView) {
        try {
            if (running) {
                CacheSegundoPlano.anexar(activity, webView);
                return;
            }
            running = true;
            CacheSegundoPlano.preparar(activity, webView);
            CacheSegundoPlano.iniciar(activity);
            new Thread(new Runnable() { // from class: com.imperiocity.tools.CacheInstaller.2
                /* JADX WARN: Code restructure failed: missing block: B:100:0x025e, code lost:
                
                    if (0 == 0) goto L102;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:101:0x0260, code lost:
                
                    r23.disconnect();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:102:0x0263, code lost:
                
                    r0 = com.imperiocity.tools.CacheInstaller.running = false;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:103:0x0269, code lost:
                
                    r0 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:104:0x026a, code lost:
                
                    r3.close();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:105:0x026d, code lost:
                
                    throw r0;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:107:0x0275, code lost:
                
                    throw new java.io.IOException("Cache incompleto: faltam arquivos essenciais");
                 */
                /* JADX WARN: Code restructure failed: missing block: B:170:?, code lost:
                
                    return;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:63:0x01a8, code lost:
                
                    r24 = r7;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:64:0x01b1, code lost:
                
                    throw new java.io.IOException("Arquivo extraído excede o limite");
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x0207, code lost:
                
                    throw new java.io.IOException("Caminho inválido no arquivo ZIP");
                 */
                /* JADX WARN: Code restructure failed: missing block: B:91:0x0208, code lost:
                
                    r4.close();
                    com.imperiocity.tools.CacheRepair.ensureSettings(r0);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:92:0x0219, code lost:
                
                    if (new java.io.File(r0, "SAMP/settings.json").isFile() == false) goto L106;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:94:0x0226, code lost:
                
                    if (new java.io.File(r0, "texdb/gta3.img").isFile() == false) goto L106;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:96:0x0233, code lost:
                
                    if (new java.io.File(r0, "texdb/samp.img").isFile() == false) goto L106;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:97:0x0235, code lost:
                
                    r3 = new java.io.FileOutputStream(new java.io.File(r0, ".bc_dados.json"));
                 */
                /* JADX WARN: Code restructure failed: missing block: B:98:0x0241, code lost:
                
                    r3.write("{\"versao\":1,\"arquivos\":[]}".getBytes(com.bumptech.glide.load.Key.STRING_CHARSET_NAME));
                 */
                /* JADX WARN: Code restructure failed: missing block: B:99:0x024c, code lost:
                
                    r3.close();
                    r2.delete();
                    com.imperiocity.tools.CacheInstaller.ui(r1, r2, 100, "Cache instalado!", 1);
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    char c;
                    BufferedOutputStream bufferedOutputStream;
                    int i;
                    char c2;
                    File file = new File(activity.getCacheDir(), "imperio_download.zip");
                    HttpURLConnection httpURLConnection = null;
                    try {
                        try {
                            File externalFilesDir = activity.getExternalFilesDir(null);
                            if (externalFilesDir == null) {
                                throw new IOException("Armazenamento indisponível");
                            }
                            Activity activity2 = activity;
                            CacheInstaller.ui(activity2, webView, 0, "Verificando arquivos do jogo...", 0);
                            if (CacheRepair.recover(externalFilesDir, activity2.getAssets().open("imperio_cache_manifest.tsv"))) {
                                CacheInstaller.ui(activity2, webView, 100, "Cache recuperado!", 1);
                                boolean unused = CacheInstaller.running = false;
                                return;
                            }
                            CacheInstaller.removeTemp(new File(externalFilesDir, ".imperio_cache_temp"));
                            if (externalFilesDir.getUsableSpace() < 5000000000L) {
                                throw new IOException("Libere pelo menos 5 GB de espaço e tente novamente");
                            }
                            CacheInstaller.ui(activity, webView, 0, "Abaixando dados do jogo...", 0);
                            HttpURLConnection httpURLConnection2 = null;
                            try {
                                if (!CacheInstaller.HASH.equals(CacheRapido.download(activity, webView, file))) {
                                    throw new IOException("Arquivo incompleto ou alterado; verifique o link do cache");
                                }
                                byte[] bArr = new byte[131072];
                                char c3 = 'F';
                                CacheInstaller.ui(activity, webView, 70, "Extraindo arquivos...", 0);
                                String str = externalFilesDir.getCanonicalPath() + File.separator;
                                ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
                                int i2 = 0;
                                long jCurrentTimeMillis = 0;
                                long j = 0;
                                loop0: while (true) {
                                    try {
                                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                                        if (nextEntry == null) {
                                            break;
                                        }
                                        String name = nextEntry.getName();
                                        if (!name.startsWith("files/")) {
                                            break;
                                        }
                                        String strSubstring = name.substring(6);
                                        if (strSubstring.length() != 0 && !".bc_dados.json".equals(strSubstring) && !".imperio_cache_instalado".equals(strSubstring)) {
                                            File file2 = new File(externalFilesDir, strSubstring);
                                            if (!file2.getCanonicalPath().startsWith(str)) {
                                                break;
                                            }
                                            if (!strSubstring.startsWith("apk/")) {
                                                if (strSubstring.equals("samp_log.txt")) {
                                                    c = c3;
                                                    zipInputStream.closeEntry();
                                                    c3 = c;
                                                } else {
                                                    if (nextEntry.isDirectory()) {
                                                        if (!file2.isDirectory() && !file2.mkdirs()) {
                                                            throw new IOException("Não foi possível criar pasta");
                                                        }
                                                        c2 = c3;
                                                    } else {
                                                        File parentFile = file2.getParentFile();
                                                        if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                                                            throw new IOException("Não foi possível criar pasta");
                                                        }
                                                        File file3 = new File(parentFile, file2.getName() + ".imperio_tmp");
                                                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file3));
                                                        while (true) {
                                                            try {
                                                                i = zipInputStream.read(bArr);
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                bufferedOutputStream = bufferedOutputStream2;
                                                            }
                                                            if (i != -1) {
                                                                bufferedOutputStream2.write(bArr, 0, i);
                                                                j += i;
                                                                if (j > 6000000000L) {
                                                                    break loop0;
                                                                }
                                                                if (System.currentTimeMillis() - jCurrentTimeMillis > 500) {
                                                                    bufferedOutputStream = bufferedOutputStream2;
                                                                    try {
                                                                        CacheInstaller.ui(activity, webView, ((int) Math.min(29L, (j * 29) / 3223890819L)) + 70, "Extraindo cache...", 0);
                                                                        jCurrentTimeMillis = System.currentTimeMillis();
                                                                        c3 = 'F';
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                    }
                                                                } else {
                                                                    bufferedOutputStream = bufferedOutputStream2;
                                                                }
                                                                bufferedOutputStream2 = bufferedOutputStream;
                                                                th = th2;
                                                                bufferedOutputStream.close();
                                                                throw th;
                                                            }
                                                            BufferedOutputStream bufferedOutputStream3 = bufferedOutputStream2;
                                                            c2 = c3;
                                                            bufferedOutputStream3.close();
                                                            if (file2.exists() && !file2.delete()) {
                                                                throw new IOException("Não foi possível substituir arquivo");
                                                            }
                                                            if (!file3.renameTo(file2)) {
                                                                throw new IOException("Não foi possível salvar arquivo");
                                                            }
                                                        }
                                                    }
                                                    zipInputStream.closeEntry();
                                                    i2++;
                                                    if (i2 > 100000) {
                                                        throw new IOException("Muitos arquivos no cache");
                                                    }
                                                    c3 = c2;
                                                }
                                            }
                                        }
                                        c = c3;
                                        zipInputStream.closeEntry();
                                        c3 = c;
                                    } catch (Throwable th3) {
                                        zipInputStream.close();
                                        throw th3;
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                httpURLConnection = null;
                                file.delete();
                                CacheInstaller.ui(activity, webView, 0, "Falha: " + e.getClass().getSimpleName() + " - " + (e.getMessage() == null ? "verifique a conexão" : e.getMessage()), -1);
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                boolean unused2 = CacheInstaller.running = false;
                            } catch (Throwable th4) {
                                th = th4;
                                httpURLConnection = null;
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                boolean unused3 = CacheInstaller.running = false;
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            }, "imperio-cache-installer").start();
        } catch (Throwable th) {
            running = false;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ui(Activity activity, WebView webView, int i, String str, int i2) {
        CacheSegundoPlano.atualizar(activity, webView, i, str, i2);
    }
}
