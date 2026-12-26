package com.imperiocity.marca;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes46.dex */
public final class BrandBridge {
    private static final String ASSET = "imperio_marca/plano.zip";
    private static final String PRIVATE = "imperio_marca_1.zip";
    private static final String TAG = "ImperioMarca";

    private BrandBridge() {
    }

    public static void antesDaTroca(File file) {
        if (file == null) {
            return;
        }
        try {
            BrandTransaction.undo(file, "");
        } catch (Throwable th) {
            Log.e(TAG, "Nao foi possivel restaurar as texturas antes da troca", th);
            throw new IllegalStateException("Recuperacao de marca pendente; troca bloqueada", th);
        }
    }

    public static String aplicar(Activity activity) {
        File fileRoot = root(activity);
        if (fileRoot == null) {
            return "Cache indisponivel para preparar as marcas.";
        }
        try {
            synchronized (monitor()) {
                BrandTransaction.apply(fileRoot, packageFile(activity), "");
            }
            Log.i(TAG, "14 texturas aplicadas; journal guardado para restauracao segura");
            return null;
        } catch (Throwable th) {
            Log.e(TAG, "Marcas nao foram aplicadas; tentando restaurar o cache", th);
            try {
                synchronized (monitor()) {
                    BrandTransaction.undo(fileRoot, "");
                    toast(activity, "Não foi possível aplicar as marcas neste aparelho. O cache foi preservado.");
                    return null;
                }
            } catch (Throwable th2) {
                Log.e(TAG, "Restauracao pendente; entrada bloqueada", th2);
                return "Nao foi possivel recuperar o cache. Nao apague os arquivos; tente novamente.";
            }
        }
    }

    public static void iniciar(Context context) {
        try {
            File fileRoot = root(context);
            if (fileRoot != null) {
                synchronized (monitor()) {
                    BrandTransaction.recoverOrKeep(fileRoot);
                }
            }
        } catch (Throwable th) {
            Log.e(TAG, "Recuperacao de marcas pendente; troca de mapa sera bloqueada", th);
        }
    }

    private static Object monitor() throws Exception {
        return Class.forName("bc.y7");
    }

    private static File packageFile(Context context) throws Exception {
        File filesDir = context.getFilesDir();
        if (filesDir == null || !filesDir.isDirectory()) {
            throw new IOException("diretorio privado ausente");
        }
        File file = new File(filesDir, PRIVATE);
        if (file.isFile() && BrandTransaction.hashFile(file).equals("500afa9c5c09be878fdb7754faa2c7e481354e179d2e3258860adc1ce9d5947a")) {
            return file;
        }
        File fileCreateTempFile = File.createTempFile(".marca_", ".tmp", filesDir);
        try {
            InputStream inputStreamOpen = context.getAssets().open(ASSET);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    if (!BrandTransaction.hashFile(fileCreateTempFile).equals("500afa9c5c09be878fdb7754faa2c7e481354e179d2e3258860adc1ce9d5947a")) {
                        throw new IOException("pacote invalido");
                    }
                    if (file.exists() && !file.delete()) {
                        throw new IOException("pacote antigo nao removido");
                    }
                    if (fileCreateTempFile.renameTo(file)) {
                        return file;
                    }
                    throw new IOException("pacote privado nao instalado");
                } finally {
                }
            } finally {
            }
        } finally {
            if (fileCreateTempFile.exists()) {
                fileCreateTempFile.delete();
            }
        }
    }

    public static boolean restaurar(Context context) {
        try {
            File fileRoot = root(context);
            if (fileRoot == null) {
                return true;
            }
            synchronized (monitor()) {
                BrandTransaction.undo(fileRoot, "");
            }
            return true;
        } catch (Throwable th) {
            Log.e(TAG, "Restauracao do cache pendente", th);
            toast(context, "Não foi possível recuperar as texturas; o cache foi preservado.");
            return false;
        }
    }

    private static File root(Context context) {
        return context.getExternalFilesDir(null);
    }

    private static void toast(final Context context, final String str) {
        try {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.imperiocity.marca.BrandBridge.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Toast.makeText(context, str, 1).show();
                    } catch (Throwable th) {
                    }
                }
            });
        } catch (Throwable th) {
        }
    }
}
