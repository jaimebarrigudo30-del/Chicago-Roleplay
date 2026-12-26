package com.imperiocity.tools;

import android.content.Context;
import android.util.Log;
import com.imperiocity.organizador.Resolver;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import kotlin.UByte;

/* loaded from: classes24.dex */
public final class DancaPatch {
    static final String BASE = "2243c138be6bcaf7ecb759c9a1478da3780eeb0b847a0debb29155346fce9ee7";
    static final String CL1 = "ca73278f893d37159e779d77a25a4e900d776495e14048a9865bee85517b3dc3";
    static final String NOVO = "0fc834c397af97aa4317a4217cd5ab1e88ab233ba74ae31365fa682cfb7ed0c0";
    static final String RIO11 = "b0968ea1c5fd1aa5507b7ddd551bab379f69357a8980aab7e3c2109ca04373f5";
    static final String RIO12 = "692e14197d81f11f104329d43e53c487e62d0a965d6b711393231e7950c26037";
    static final String RIO19 = "2e59ae893637911d64466402f0cd7efc98182db60be9f84b3e266a9ec0cbe5d9";

    private DancaPatch() {
    }

    public static void aplicar(Context context) {
        if (context == null) {
            return;
        }
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return;
            }
            new File(externalFilesDir, Resolver.caminho("imperio_danca_teste_em_andamento")).delete();
            new File(externalFilesDir, Resolver.caminho("imperio_danca_desativada")).delete();
            File file = new File(externalFilesDir, "imperio_cache_extra/imperio_danca/ped.ifp");
            if (file.isFile()) {
                executar(externalFilesDir, new FileInputStream(file));
            }
        } catch (Throwable th) {
            Log.e("ImperioDanca", "Nao foi possivel aplicar dancas", th);
        }
    }

    static void copiar(InputStream inputStream, File file) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i);
                    }
                }
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (inputStream != null) {
                    inputStream.close();
                }
            } finally {
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4 A[Catch: all -> 0x0142, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0142, blocks: (B:13:0x0012, B:19:0x0042, B:21:0x004e, B:23:0x0056, B:25:0x005e, B:27:0x0066, B:30:0x0070, B:32:0x0078, B:38:0x0088, B:40:0x009b, B:42:0x00a1, B:44:0x00ad, B:48:0x00d2, B:50:0x00d7, B:51:0x00da, B:57:0x00e4, B:68:0x0122, B:77:0x0136, B:78:0x0139, B:58:0x00ef, B:60:0x00fe, B:62:0x0104, B:65:0x0119, B:66:0x0120, B:74:0x012d, B:75:0x0134, B:45:0x00b8, B:47:0x00cc), top: B:93:0x0012, outer: #4, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static synchronized boolean executar(File file, InputStream inputStream) throws Exception {
        if (file == null) {
            if (inputStream != null) {
                inputStream.close();
            }
            return false;
        }
        try {
            new File(file, Resolver.caminho("imperio_danca_teste_em_andamento")).delete();
            new File(file, Resolver.caminho("imperio_danca_desativada")).delete();
            File file2 = new File(file, "anim/ped.ifp");
            if (!file2.isFile()) {
                if (inputStream != null) {
                    inputStream.close();
                }
                return false;
            }
            String strHash = hash(file2);
            if (!NOVO.equals(strHash) && !"90b59817f0d86bb3b9b22d4f75ff959085660253c8b2a8c909939276bf4f0cce".equals(strHash) && !RIO19.equals(strHash) && !RIO12.equals(strHash) && !RIO11.equals(strHash)) {
                if (!BASE.equals(strHash) && !CL1.equals(strHash)) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
                File file3 = new File(file, Resolver.caminho("imperio_ped_antes_danca.ifp"));
                if (!BASE.equals(strHash) || (file3.isFile() && BASE.equals(hash(file3)))) {
                    if (inputStream != null) {
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return false;
                    }
                    File file4 = new File(file2.getParentFile(), "ped.ifp.imperio_danca.tmp");
                    try {
                        copiar(inputStream, file4);
                        if (!NOVO.equals(hash(file4))) {
                            throw new IOException("arquivo de danca invalido");
                        }
                        if (!file4.renameTo(file2)) {
                            copiar(new FileInputStream(file4), file2);
                            if (!NOVO.equals(hash(file2))) {
                                throw new IOException("falha ao substituir PED");
                            }
                        }
                        file4.delete();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return true;
                    } catch (Throwable th) {
                        file4.delete();
                        throw th;
                    }
                }
                File file5 = new File(file, Resolver.caminho("imperio_ped_antes_danca.tmp"));
                try {
                    copiar(new FileInputStream(file2), file5);
                    if (BASE.equals(hash(file5))) {
                        file3.delete();
                        file5.renameTo(file3);
                    }
                    file5.delete();
                    if (inputStream != null) {
                    }
                } catch (Throwable th2) {
                    file5.delete();
                    throw th2;
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
            return false;
        } finally {
        }
    }

    static String hash(File file) throws Exception {
        int i;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i2 = bufferedInputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            bufferedInputStream.close();
            StringBuilder sb = new StringBuilder(64);
            for (byte b : messageDigest.digest()) {
                int i3 = b & UByte.MAX_VALUE;
                sb.append(Character.forDigit(i3 >> 4, 16));
                sb.append(Character.forDigit(i3 & 15, 16));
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
}
