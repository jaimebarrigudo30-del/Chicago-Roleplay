package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import bc.f9;
import com.imperiocity.tools.ChatLimpo;
import com.imperiocity.tools.HudOriginal;
import com.imperiocity.tools.HudPanel;
import com.imperiocity.tools.HudVisible;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class e implements Runnable {
    public static boolean b;
    public static boolean c;
    public static volatile boolean d;
    public static final ArrayDeque e = new ArrayDeque();
    public static Activity f;
    public final File a;

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (e.f.isFinishing()) {
                return;
            }
            try {
                g.K0(e.f);
            } catch (Throwable th) {
                Log.e("BCUI", "Hud.ligar", th);
            }
            try {
                Activity activity = e.f;
                Ajustes.E(activity);
                HudPanel.defaultsOnce(activity);
                HudVisible.afterSpawn(activity);
                HudOriginal.start(activity);
            } catch (Throwable th2) {
                Log.e("BCUI", "Ajustes.ligar", th2);
            }
            try {
                Seguranca.k(e.f);
            } catch (Throwable th3) {
                Log.e("BCUI", "Seguranca.ligar", th3);
            }
            try {
                Activity activity2 = e.f;
                ChatAbasNativo.l(activity2);
                ChatLimpo.start(activity2);
            } catch (Throwable th4) {
                Log.e("BCUI", "ChatAbasNativo.ligar", th4);
            }
            boolean unused = e.d = true;
            Log.i("BCUI", "camadas ligadas pelo nascimento (cliente novo)");
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Activity a;

        public class a implements MediaPlayer.OnCompletionListener {
            public a() {
            }

            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                mediaPlayer.release();
            }
        }

        public b(Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = this.a.getAssets().openFd("bc2/sons/level_up.mp3");
                MediaPlayer mediaPlayer = new MediaPlayer();
                mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                assetFileDescriptorOpenFd.close();
                mediaPlayer.setVolume(0.9f, 0.9f);
                mediaPlayer.setOnCompletionListener(new a());
                mediaPlayer.prepare();
                mediaPlayer.start();
            } catch (Throwable th) {
                Log.w("BCUI", "som do nível: " + th);
            }
        }
    }

    public e(File file) {
        this.a = file;
    }

    public static void c(String str) {
        int iIndexOf = str.indexOf("\"chab\":\"");
        if (iIndexOf < 0) {
            if (str.indexOf("\"lvup\":") > 0) {
                e();
                return;
            } else {
                if (g.M0(str)) {
                    return;
                }
                f9.n(str);
                return;
            }
        }
        int i = iIndexOf + 8;
        int iIndexOf2 = str.indexOf(34, i);
        try {
            ChatAbasNativo.f(iIndexOf2 > i ? str.substring(i, iIndexOf2) : "");
        } catch (Throwable th) {
            Log.w("BCUI", "chab: " + th);
        }
    }

    public static void d() {
        if (c || f == null) {
            return;
        }
        c = true;
        new Handler(Looper.getMainLooper()).postDelayed(new a(), 0L);
    }

    public static void e() {
        Activity activity = f;
        if (activity == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new b(activity));
    }

    public static synchronized void ligar(Context context) {
        try {
            if (context instanceof Activity) {
                f = (Activity) context;
            }
            if (b) {
                return;
            }
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                externalFilesDir = context.getFilesDir();
            }
            File file = new File(externalFilesDir, "SAMP/chatlog.txt");
            file.delete();
            Thread thread = new Thread(new e(file), "bc-espelho");
            thread.setDaemon(true);
            thread.start();
            b = true;
            Log.i("BCUI", "espelho nativo do chat ligado");
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        StringBuilder sb = new StringBuilder();
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            try {
                try {
                    long length = this.a.length();
                    if (length < j) {
                        j = 0;
                    }
                    if (length > j) {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(this.a, "r");
                        try {
                            randomAccessFile.seek(j);
                            while (true) {
                                int i = randomAccessFile.read(bArr);
                                if (i <= 0) {
                                    break;
                                }
                                sb.append(new String(bArr, 0, i, StandardCharsets.ISO_8859_1));
                                j += i;
                            }
                            randomAccessFile.close();
                            while (true) {
                                int iIndexOf = sb.indexOf("\n");
                                if (iIndexOf < 0) {
                                    break;
                                }
                                String strReplace = sb.substring(0, iIndexOf).replace("\r", "");
                                sb.delete(0, iIndexOf + 1);
                                if (!strReplace.trim().isEmpty()) {
                                    ChatLimpo.onLine(strReplace);
                                    if (strReplace.equals("§BC§spawn")) {
                                        d();
                                    } else if (d) {
                                        c(strReplace);
                                    } else {
                                        ArrayDeque arrayDeque = e;
                                        if (arrayDeque.size() < 2000) {
                                            arrayDeque.add(strReplace);
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                randomAccessFile.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (d) {
                        ArrayDeque arrayDeque2 = e;
                        if (!arrayDeque2.isEmpty()) {
                            Log.i("BCUI", "espelho nativo: " + arrayDeque2.size() + " linhas de antes das camadas entregues");
                            while (true) {
                                ArrayDeque arrayDeque3 = e;
                                if (arrayDeque3.isEmpty()) {
                                    break;
                                } else {
                                    c((String) arrayDeque3.poll());
                                }
                            }
                        }
                    }
                    Thread.sleep(f9.s() ? 50L : 200L);
                } catch (Throwable th3) {
                    Log.w("BCUI", "espelho nativo: " + th3);
                    Thread.sleep(1000L);
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }
}
