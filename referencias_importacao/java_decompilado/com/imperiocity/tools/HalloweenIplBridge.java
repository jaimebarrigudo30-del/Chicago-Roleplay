package com.imperiocity.tools;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.imperiocity.tools.HalloweenIplCore;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;

/* loaded from: classes50.dex */
public final class HalloweenIplBridge {
    private static final Pattern CL1 = Pattern.compile("\\\"mapa\\\"\\s*:\\s*\\\"cl1\\\"", 2);

    private static final class AndroidAssets implements HalloweenIplCore.Assets {
        final AssetManager manager;

        AndroidAssets(Context context) {
            this.manager = context.getAssets();
        }

        @Override // com.imperiocity.tools.HalloweenIplCore.Assets
        public byte[] read(String str, boolean z) throws IOException {
            InputStream inputStreamOpen = this.manager.open("imperio_sem_halloween/" + (z ? "novo/" : "original/") + str);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[4096];
                    int i = 0;
                    while (true) {
                        int i2 = inputStreamOpen.read(bArr);
                        if (i2 == -1) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                            return byteArray;
                        }
                        i += i2;
                        if (i > 100000) {
                            throw new IOException("asset muito grande");
                        }
                        byteArrayOutputStream.write(bArr, 0, i2);
                    }
                } finally {
                }
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    private HalloweenIplBridge() {
    }

    public static void aplicar(Context context) {
        transition(context, true);
    }

    private static boolean cl1(File file) throws IOException {
        if (file == null) {
            return false;
        }
        File file2 = new File(file, "mapas/.troca.json");
        if (!file2.isFile()) {
            return false;
        }
        if (file2.length() > 65536) {
            throw new IOException("Configuracao do mapa invalida");
        }
        FileInputStream fileInputStream = new FileInputStream(file2);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[4096];
                int i = 0;
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 == -1) {
                        boolean zFind = CL1.matcher(new String(byteArrayOutputStream.toByteArray(), Key.STRING_CHARSET_NAME)).find();
                        byteArrayOutputStream.close();
                        fileInputStream.close();
                        return zFind;
                    }
                    i += i2;
                    if (i > 65536) {
                        throw new IOException("Configuracao do mapa invalida");
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static /* synthetic */ void lambda$transition$0(File file) throws Exception {
        Class<?> cls = Class.forName("android.system.Os");
        FileDescriptor fileDescriptor = (FileDescriptor) cls.getMethod("open", String.class, Integer.TYPE, Integer.TYPE).invoke(null, file.getPath(), Integer.valueOf(Class.forName("android.system.OsConstants").getField("O_RDONLY").getInt(null)), 0);
        try {
            cls.getMethod("fsync", FileDescriptor.class).invoke(null, fileDescriptor);
            cls.getMethod("close", FileDescriptor.class).invoke(null, fileDescriptor);
        } catch (Throwable th) {
            cls.getMethod("close", FileDescriptor.class).invoke(null, fileDescriptor);
            throw th;
        }
    }

    public static void restaurar(Context context) {
        transition(context, false);
    }

    private static synchronized void transition(Context context, boolean z) {
        try {
            Class<?> cls = Class.forName("com.imperiocity.tools.MapActivator");
            Class<?> cls2 = Class.forName("com.imperiocity.tools.CacheInstaller");
            Class<?> cls3 = Class.forName("bc.y7");
            synchronized (cls) {
                synchronized (cls2) {
                    synchronized (cls3) {
                        boolean zBooleanValue = ((Boolean) cls.getMethod("estaOcupado", new Class[0]).invoke(null, new Object[0])).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) cls2.getMethod("estaOcupado", new Class[0]).invoke(null, new Object[0])).booleanValue();
                        boolean z2 = cls3.getField("c").getBoolean(null);
                        if (zBooleanValue || zBooleanValue2 || z2) {
                            throw new IOException("Aguarde o cache terminar a preparacao");
                        }
                        File externalFilesDir = context.getExternalFilesDir(null);
                        if (cl1(externalFilesDir)) {
                            AndroidAssets androidAssets = new AndroidAssets(context);
                            HalloweenIplCore.SyncDirectory syncDirectory = new HalloweenIplCore.SyncDirectory() { // from class: com.imperiocity.tools.HalloweenIplBridge$$ExternalSyntheticLambda0
                                @Override // com.imperiocity.tools.HalloweenIplCore.SyncDirectory
                                public final void sync(File file) throws Exception {
                                    HalloweenIplBridge.lambda$transition$0(file);
                                }
                            };
                            try {
                                HalloweenIplCore.transition(externalFilesDir, context.getFilesDir(), androidAssets, syncDirectory, z, -1);
                            } catch (Exception e) {
                                if (!z) {
                                    throw e;
                                }
                                try {
                                    HalloweenIplCore.transition(externalFilesDir, context.getFilesDir(), androidAssets, syncDirectory, false, -1);
                                    Log.w("ICSemHalloween", "Limpeza ignorada; cache original restaurado", e);
                                } catch (Exception e2) {
                                    e2.addSuppressed(e);
                                    throw e2;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e3) {
            throw new IllegalStateException("Nao foi possivel " + (z ? "aplicar" : "restaurar") + " a limpeza do mapa", e3);
        }
    }
}
