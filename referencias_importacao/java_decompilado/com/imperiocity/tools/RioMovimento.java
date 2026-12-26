package com.imperiocity.tools;

import android.content.Context;
import android.util.Log;
import com.imperiocity.organizador.Resolver;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.UByte;

/* loaded from: classes37.dex */
public final class RioMovimento {
    static final String BASE = "0fc834c397af97aa4317a4217cd5ab1e88ab233ba74ae31365fa682cfb7ed0c0";
    static final String MARCA = "imperio_rio_analogico_v294.ok";
    static final String NOVO = "90b59817f0d86bb3b9b22d4f75ff959085660253c8b2a8c909939276bf4f0cce";
    static final String RIO11 = "b0968ea1c5fd1aa5507b7ddd551bab379f69357a8980aab7e3c2109ca04373f5";
    static final String RIO12 = "692e14197d81f11f104329d43e53c487e62d0a965d6b711393231e7950c26037";
    static final String RIO19 = "2e59ae893637911d64466402f0cd7efc98182db60be9f84b3e266a9ec0cbe5d9";
    static final String RIO20 = "35f04917f128c0673422ace1855dec3986a4aab59b8508fb96a512a44ce83636";
    static final String RIO21 = "754db32d6498da750a55a89beb834ef04a4d701b52c460b5259790da8218b45a";
    static final String TAG = "ICRioMovimento";
    static final int TOTAL_CLIPS = 163;

    private RioMovimento() {
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a2 A[Catch: all -> 0x01ae, DONT_GENERATE, TRY_ENTER, TRY_LEAVE, TryCatch #8 {, blocks: (B:7:0x0007, B:103:0x01a2, B:108:0x01aa, B:109:0x01ad, B:101:0x0199), top: B:127:0x0007, inners: #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void aplicar(Context context) {
        File externalFilesDir;
        FileOutputStream fileOutputStream;
        if (context == null) {
            return;
        }
        RioExportar.enviar(context);
        RioArmasSpx.aplicar(context);
        RioSomTotal.aplicar(context);
        File file = null;
        try {
            externalFilesDir = context.getExternalFilesDir(null);
        } catch (Throwable th) {
            th = th;
            try {
                Log.e(TAG, "movimentos nao aplicados", th);
            } finally {
                if (file != null) {
                    file.delete();
                }
            }
        }
        if (externalFilesDir == null) {
            return;
        }
        resetLegacyFlagsOnce(externalFilesDir);
        File file2 = file(externalFilesDir, "anim/ped.ifp");
        if (file2.isFile()) {
            String strSha = sha(file2);
            if (file(externalFilesDir, Resolver.caminho(MARCA)).isFile() ? !BASE.equals(strSha) : false) {
                return;
            }
            File file3 = file(externalFilesDir, Resolver.caminho("imperio_ped_antes_rio.ifp"));
            File file4 = file(externalFilesDir, "imperio_cache_extra/imperio_danca/ped.ifp");
            File file5 = (BASE.equals(strSha) || RIO11.equals(strSha) || RIO12.equals(strSha) || RIO19.equals(strSha) || RIO20.equals(strSha) || RIO21.equals(strSha) || NOVO.equals(strSha)) ? file2 : (file3.isFile() && BASE.equals(sha(file3))) ? file3 : (file4.isFile() && BASE.equals(sha(file4))) ? file4 : null;
            if (file5 == null) {
                return;
            }
            if (!file3.isFile()) {
                if (BASE.equals(strSha)) {
                    file4 = file2;
                } else if (!file4.isFile() || !BASE.equals(sha(file4))) {
                    file4 = null;
                }
                if (file4 != null) {
                    File file6 = file(externalFilesDir, Resolver.caminho("imperio_ped_antes_rio.tmp"));
                    try {
                        syncCopy(file4, file6);
                        if (BASE.equals(sha(file6))) {
                            rename(file6, file3);
                        }
                        file6.delete();
                    } catch (Throwable th2) {
                        file6.delete();
                        throw th2;
                    }
                }
            }
            byte[] bArrMesclar = mesclar(ler(new FileInputStream(file5)), clips(context.getAssets().open("imperio_rio/movimentos.bin")));
            File file7 = file(file2.getParentFile(), "ped.ifp.riorise.tmp");
            try {
                fileOutputStream = new FileOutputStream(file7);
            } catch (Throwable th3) {
                th = th3;
                file = file7;
                Log.e(TAG, "movimentos nao aplicados", th);
            }
            try {
                fileOutputStream.write(bArrMesclar);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                if (file7.length() != bArrMesclar.length) {
                    throw new IOException("resultado nao confere");
                }
                if (!rename(file7, file2)) {
                    throw new IOException("troca falhou");
                }
                try {
                    writeSmall(file(externalFilesDir, Resolver.caminho(MARCA)), sha(file2));
                } catch (Throwable th4) {
                }
                Log.i(TAG, "Movimentos Rio Rise + Analogico + Armas + Dancas aplicados com sucesso");
            } finally {
                try {
                    fileOutputStream.close();
                } catch (Throwable th5) {
                }
            }
        }
    }

    static Map<String, byte[]> clips(InputStream inputStream) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            if (dataInputStream.readInt() != 1229148742) {
                throw new IOException("assinatura clips");
            }
            int i = dataInputStream.readInt();
            if (i != 163) {
                throw new IOException("total de movimentos");
            }
            for (int i2 = 0; i2 < i; i2++) {
                int unsignedShort = dataInputStream.readUnsignedShort();
                if (unsignedShort < 1 || unsignedShort > 24) {
                    throw new IOException("nome invalido");
                }
                byte[] bArr = new byte[unsignedShort];
                dataInputStream.readFully(bArr);
                String str = new String(bArr, "US-ASCII");
                int i3 = dataInputStream.readInt();
                if (i3 < 36 || i3 > 200000) {
                    throw new IOException("movimento invalido");
                }
                byte[] bArr2 = new byte[i3];
                dataInputStream.readFully(bArr2);
                if (linkedHashMap.put(str, bArr2) != null) {
                    throw new IOException("duplicado");
                }
            }
            if (dataInputStream.read() == -1) {
                return linkedHashMap;
            }
            throw new IOException("dados extras");
        } finally {
            try {
                dataInputStream.close();
            } catch (Throwable th) {
            }
        }
    }

    public static boolean estaAtivo(Context context) {
        if (context == null) {
            return false;
        }
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return false;
            }
            if (!NOVO.equals(sha(file(externalFilesDir, "anim/ped.ifp")))) {
                if (!file(externalFilesDir, Resolver.caminho("imperio_rio_analogico_v273.ok")).isFile()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    static File file(File file, String str) {
        return new File(file, str);
    }

    static byte[] ler(InputStream inputStream) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[65536];
            do {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } while (byteArrayOutputStream.size() <= 40000000);
            throw new IOException("arquivo grande demais");
        } finally {
            try {
                inputStream.close();
            } catch (Throwable th) {
            }
        }
    }

    public static byte[] mesclar(byte[] bArr, Map<String, byte[]> map) throws Exception {
        return mesclar(bArr, map, 120);
    }

    public static byte[] mesclar(byte[] bArr, Map<String, byte[]> map, int i) throws Exception {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        if (byteBufferOrder.get() != 65 || byteBufferOrder.get() != 78 || byteBufferOrder.get() != 80 || byteBufferOrder.get() != 51 || uint(byteBufferOrder) + 8 != bArr.length) {
            throw new IOException("ifp invalido");
        }
        byteBufferOrder.position(32);
        int iUint = uint(byteBufferOrder);
        if (iUint > 10000) {
            throw new IOException("animacoes invalidas");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < iUint) {
            int iPosition = byteBufferOrder.position();
            int i5 = 24;
            byte[] bArr2 = new byte[24];
            byteBufferOrder.get(bArr2);
            int i6 = i2;
            while (i6 < 24 && bArr2[i6] != 0) {
                i6++;
            }
            String str = new String(bArr2, i2, i6, "US-ASCII");
            int iUint2 = uint(byteBufferOrder);
            uint(byteBufferOrder);
            uint(byteBufferOrder);
            if (iUint2 > 200) {
                throw new IOException("ossos invalidos");
            }
            int i7 = i2;
            while (i7 < iUint2) {
                byteBufferOrder.position(byteBufferOrder.position() + i5);
                int iUint3 = uint(byteBufferOrder);
                int iUint4 = uint(byteBufferOrder);
                byteBufferOrder.getInt();
                if ((iUint3 != 3 && iUint3 != 4) || iUint4 > 100000) {
                    throw new IOException("quadros invalidos");
                }
                int i8 = i3;
                long j = iUint4 * (iUint3 == 4 ? 16 : 10);
                if (j > byteBufferOrder.remaining()) {
                    throw new IOException("ifp truncado");
                }
                byteBufferOrder.position(byteBufferOrder.position() + ((int) j));
                i7++;
                i3 = i8;
                i5 = 24;
            }
            int i9 = i3;
            byte[] bArr3 = map.get(str);
            if (bArr3 != null) {
                byteArrayOutputStream.write(bArr3);
                i4++;
            } else {
                byteArrayOutputStream.write(bArr, iPosition, byteBufferOrder.position() - iPosition);
            }
            i3 = i9 + 1;
            i2 = 0;
        }
        if (byteBufferOrder.hasRemaining() || i4 < i) {
            throw new IOException("ifp incompleto: " + i4);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ByteBuffer byteBufferOrder2 = ByteBuffer.allocate(byteArray.length + 36).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder2.put(bArr, 0, 4);
        byteBufferOrder2.putInt(byteArray.length + 28);
        byteBufferOrder2.put(bArr, 8, 28);
        byteBufferOrder2.put(byteArray);
        return byteBufferOrder2.array();
    }

    static byte[] readAll(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return ler(fileInputStream);
        } finally {
            try {
                fileInputStream.close();
            } catch (Throwable th) {
            }
        }
    }

    public static void recuperar(Context context) {
        if (context == null) {
            return;
        }
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return;
            }
            resetLegacyFlagsOnce(externalFilesDir);
            File file = file(externalFilesDir, Resolver.caminho("imperio_rio_movimento_testando"));
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            Log.e(TAG, "falha ao recuperar", th);
        }
    }

    static boolean rename(File file, File file2) {
        if (file.renameTo(file2)) {
            return true;
        }
        if (file2.exists()) {
            file2.delete();
        }
        return file.renameTo(file2);
    }

    private static void resetLegacyFlagsOnce(File file) {
        try {
            File file2 = file(file, Resolver.caminho("imperio_rio_v269_reset"));
            if (file2.exists()) {
                return;
            }
            file(file, Resolver.caminho("imperio_rio_movimento_testando")).delete();
            file(file, Resolver.caminho("imperio_rio_movimento_desativado")).delete();
            touch(file2);
        } catch (Throwable th) {
        }
    }

    static String sha(File file) throws Exception {
        int i;
        if (file == null || !file.isFile()) {
            return "";
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 != -1) {
                    messageDigest.update(bArr, 0, i2);
                } else {
                    try {
                        break;
                    } catch (Throwable th) {
                    }
                }
            }
            StringBuilder sb = new StringBuilder(64);
            for (byte b : messageDigest.digest()) {
                sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
            }
            return sb.toString();
        } finally {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
            }
        }
    }

    static void syncCopy(File file, File file2) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i);
                    }
                }
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                try {
                    fileOutputStream.close();
                } catch (Throwable th) {
                }
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                }
                throw th3;
            }
        } catch (Throwable th5) {
            try {
                fileInputStream.close();
            } catch (Throwable th6) {
            }
            throw th5;
        }
    }

    static void touch(File file) throws Exception {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(1);
            fileOutputStream.flush();
            fileOutputStream.getFD().sync();
            try {
                fileOutputStream.close();
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
            try {
                fileOutputStream.close();
            } catch (Throwable th3) {
            }
            throw th2;
        }
    }

    static int uint(ByteBuffer byteBuffer) {
        int i = byteBuffer.getInt();
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException("valor negativo");
    }

    static void writeSmall(File file, String str) throws IOException {
        byte[] bytes = str.getBytes("US-ASCII");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bytes);
            fileOutputStream.flush();
            fileOutputStream.getFD().sync();
            try {
                fileOutputStream.close();
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
            try {
                fileOutputStream.close();
            } catch (Throwable th3) {
            }
            throw th2;
        }
    }
}
