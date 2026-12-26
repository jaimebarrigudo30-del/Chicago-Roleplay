package com.imperiocity.tools;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes17.dex */
public final class PonteInit {
    private static Throwable error;
    private static boolean running;

    public static synchronized void await() {
        while (running) {
            try {
                PonteInit.class.wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Preparacao interrompida", e);
            }
        }
        if (error != null) {
            throw new IllegalStateException("Nao foi possivel preparar a ponte", error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean busy() throws Exception {
        return MapActivator.estaOcupado() || CacheInstaller.estaOcupado() || Class.forName("bc.y7").getField("c").getBoolean(null);
    }

    public static synchronized void desfazer(Context context) {
        try {
            HalloweenIplBridge.restaurar(context);
            SkinAdmin.prepararMapa(context);
            FazendaPatch.recuperar(context);
            PontePatch.recuperar(context);
            Ponte2Patch.recuperar(context);
            Ponte3Patch.recuperar(context);
            Ponte4Patch.recuperar(context);
            File externalFilesDir = context.getExternalFilesDir(null);
            if (PontePatch.isCl1(externalFilesDir)) {
                long[][] jArrLocate = FazendaPatch.locate(externalFilesDir);
                RandomAccessFile randomAccessFile = new RandomAccessFile(new File(externalFilesDir, "texdb/samp.img"), "r");
                try {
                    String strHash = FazendaPatch.hash(FazendaPatch.slice(randomAccessFile, jArrLocate[0][0], FazendaAssets.SIZE[0]));
                    randomAccessFile.close();
                    if (strHash.equals(FazendaAssets.NEW[0])) {
                        FazendaPatch.desfazer(context);
                    } else if (!strHash.equals(FazendaAssets.OLD[0])) {
                        throw new IOException("A fazenda instalada nao corresponde a versao esperada");
                    }
                    long[][] jArrLocate2 = PontePatch.locate(externalFilesDir);
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(externalFilesDir, "texdb/samp.img"), "r");
                    try {
                        String strHash2 = PontePatch.hash(PontePatch.slice(randomAccessFile2, jArrLocate2[0][8], PonteAssets.SIZE[8]));
                        randomAccessFile2.close();
                        if (strHash2.equals(PonteAssets.OLD[8]) || strHash2.equals(PonteAssets.NEW[8])) {
                            PontePatch.desfazer(context);
                        } else if (strHash2.equals(Ponte2Assets.NEW[8])) {
                            Ponte2Patch.desfazer(context);
                        } else if (strHash2.equals(Ponte3Assets.NEW[8])) {
                            Ponte3Patch.desfazer(context);
                        } else {
                            if (!strHash2.equals(Ponte4Assets.NEW[8])) {
                                throw new IOException("A ponte instalada nao corresponde a nenhuma versao conhecida");
                            }
                            Ponte4Patch.desfazer(context);
                        }
                    } catch (Throwable th) {
                        try {
                            randomAccessFile2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        randomAccessFile.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        } catch (Exception e) {
            throw new IllegalStateException("Nao foi possivel reverter a ponte anterior", e);
        }
    }

    public static void guard() {
        await();
        try {
            if (busy()) {
                throw new IllegalStateException("Aguarde terminar a preparacao do cache ou do mapa");
            }
        } catch (IllegalStateException e) {
            throw e;
        } catch (Exception e2) {
            throw new IllegalStateException("Nao foi possivel verificar o estado do mapa", e2);
        }
    }

    public static synchronized void start(final Activity activity, final File file) {
        IllegalStateException illegalStateException;
        if (running) {
            return;
        }
        running = true;
        error = null;
        try {
            new Thread(new Runnable() { // from class: com.imperiocity.tools.PonteInit.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() + 300000;
                        while (PonteInit.busy()) {
                            if (System.currentTimeMillis() > jCurrentTimeMillis) {
                                throw new IllegalStateException("Preparacao anterior nao terminou");
                            }
                            Thread.sleep(200L);
                        }
                        PonteInit.desfazer(activity);
                        FastMap.start(activity, file);
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                        Log.e("ImperioPonte", "Falha ao preparar o cache", th);
                    }
                    synchronized (PonteInit.class) {
                        Throwable unused = PonteInit.error = th;
                        boolean unused2 = PonteInit.running = false;
                        PonteInit.class.notifyAll();
                    }
                }
            }, "ImperioPontePreparacao").start();
        } finally {
        }
    }
}
