package com.imperiocity.tools;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.Locale;
import kotlin.UByte;

/* loaded from: classes11.dex */
public final class JardimPatch {
    private static final String[] NAMES = {"par_jardim.dff", "par_cols.col"};
    private static final String[] ORIGINAL = {"original.dff", "original.col"};
    private static final String[] MODIFIED = {"jardim.dff", "jardim.col"};
    private static final String[] HASH_ORIGINAL = {"d285a6f2ceedc769cd237ebb31719b7d93de92809357bb001e1aa1da8b1eab93", "bf2eb43095d8db4965ca0b568a1de2f4727022fa3c321cf2e36a17674d08d433"};
    private static final String[] HASH_MODIFIED = {"4959f8ccde6960b532cb66b6c5e5132d0eb45b8c28a65ad36ea223575574b9b6", "acaf6db6705da3ac695bff80b170d05ab935cc5079cbce781fb4804db3dc2d97"};
    private static final int[] SIZES = {346112, 14336};

    public static void aplicar(Context context) {
        try {
            applyChecked(context);
        } catch (Throwable th) {
            Log.e("ImperioJardim", "Patch do jardim nao aplicado", th);
            try {
                Toast.makeText(context, "Nao foi possivel aplicar a remocao da casinha. Avise o administrador.", 1).show();
            } catch (Throwable th2) {
            }
        }
    }

    private static void applyChecked(Context context) throws Exception {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            throw new IOException("cache nao disponivel");
        }
        File file = new File(externalFilesDir, "texdb/samp.img");
        if (!file.isFile()) {
            throw new IOException("samp.img nao encontrado");
        }
        byte[][] bArr = new byte[2][];
        byte[][] bArr2 = new byte[2][];
        for (int i = 0; i < 2; i++) {
            bArr[i] = readAsset(context, ORIGINAL[i]);
            bArr2[i] = readAsset(context, MODIFIED[i]);
            if (bArr[i].length != SIZES[i] || bArr2[i].length != SIZES[i] || !hash(bArr[i]).equals(HASH_ORIGINAL[i]) || !hash(bArr2[i]).equals(HASH_MODIFIED[i])) {
                throw new IOException("assets invalidos");
            }
        }
        File file2 = new File(context.getFilesDir(), "imperio_jardim_journal.bin");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            long[] jArrDirectory = directory(randomAccessFile);
            if (file2.exists()) {
                recover(file2, randomAccessFile, jArrDirectory, bArr);
            }
            boolean z = false;
            for (int i2 = 0; i2 < 2; i2++) {
                String strHash = hash(readBytes(randomAccessFile, jArrDirectory[i2], SIZES[i2]));
                if (!strHash.equals(HASH_ORIGINAL[i2]) && !strHash.equals(HASH_MODIFIED[i2])) {
                    throw new IOException("cache diferente: " + NAMES[i2]);
                }
                if (strHash.equals(HASH_ORIGINAL[i2])) {
                    z = true;
                }
            }
            if (z) {
                journal(file2, randomAccessFile.length(), jArrDirectory);
                for (int i3 = 0; i3 < 2; i3++) {
                    write(randomAccessFile, jArrDirectory[i3], bArr2[i3]);
                }
                for (int i4 = 0; i4 < 2; i4++) {
                    if (!hash(readBytes(randomAccessFile, jArrDirectory[i4], SIZES[i4])).equals(HASH_MODIFIED[i4])) {
                        throw new IOException("verificacao falhou");
                    }
                }
                if (!file2.delete()) {
                    throw new IOException("nao foi possivel concluir diario");
                }
            }
        } finally {
        }
    }

    private static long[] directory(RandomAccessFile randomAccessFile) throws IOException {
        int i;
        long j = 0;
        randomAccessFile.seek(0L);
        int i2 = 8;
        byte[] bArr = new byte[8];
        randomAccessFile.readFully(bArr);
        int i3 = 0;
        if (bArr[0] != 86 || bArr[1] != 69 || bArr[2] != 82 || bArr[3] != 50) {
            throw new IOException("IMG desconhecido");
        }
        int iLe32 = le32(bArr, 4);
        if (iLe32 >= 1 && iLe32 <= 100000) {
            long j2 = (iLe32 * 32) + 8;
            if (j2 <= randomAccessFile.length()) {
                long[] jArr = {-1, -1};
                int i4 = 32;
                byte[] bArr2 = new byte[32];
                int i5 = 0;
                while (i5 < iLe32) {
                    randomAccessFile.readFully(bArr2);
                    int i6 = 8;
                    while (i6 < i4 && bArr2[i6] != 0) {
                        i6++;
                    }
                    String str = new String(bArr2, i2, i6 - 8, "US-ASCII");
                    int i7 = 0;
                    while (i7 < NAMES.length) {
                        if (!str.equalsIgnoreCase(NAMES[i7])) {
                            i = iLe32;
                        } else {
                            if (jArr[i7] >= j) {
                                throw new IOException("entrada duplicada");
                            }
                            i = iLe32;
                            long jLe32 = (le32(bArr2, i3) & 4294967295L) * 2048;
                            long jLe16 = le16(bArr2, 4) * 2048;
                            if (jLe16 != SIZES[i7] || jLe32 < j2 || jLe16 + jLe32 > randomAccessFile.length()) {
                                throw new IOException("tamanho invalido: " + str);
                            }
                            jArr[i7] = jLe32;
                        }
                        i7++;
                        iLe32 = i;
                        j = 0;
                        i3 = 0;
                    }
                    i5++;
                    j = 0;
                    i2 = 8;
                    i3 = 0;
                    i4 = 32;
                }
                if (jArr[0] < 0 || jArr[1] < 0 || Math.max(jArr[0], jArr[1]) < Math.min(jArr[0] + SIZES[0], jArr[1] + SIZES[1])) {
                    throw new IOException("entradas invalidas");
                }
                return jArr;
            }
        }
        throw new IOException("diretorio invalido");
    }

    private static String hash(byte[] bArr) throws Exception {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
        }
        return sb.toString();
    }

    private static void journal(File file, long j, long[] jArr) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
        try {
            randomAccessFile.setLength(0L);
            randomAccessFile.writeLong(j);
            randomAccessFile.writeLong(jArr[0]);
            randomAccessFile.writeLong(jArr[1]);
            randomAccessFile.getFD().sync();
            randomAccessFile.close();
            if (!file2.renameTo(file)) {
                throw new IOException("nao foi possivel iniciar diario");
            }
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    private static int le16(byte[] bArr, int i) {
        return ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | (bArr[i] & UByte.MAX_VALUE);
    }

    private static int le32(byte[] bArr, int i) {
        return ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16);
    }

    private static byte[] readAsset(Context context, String str) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open("imperio_jardim/" + str);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } finally {
            inputStreamOpen.close();
        }
    }

    private static byte[] readBytes(RandomAccessFile randomAccessFile, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        randomAccessFile.seek(j);
        randomAccessFile.readFully(bArr);
        return bArr;
    }

    private static void recover(File file, RandomAccessFile randomAccessFile, long[] jArr, byte[][] bArr) throws IOException {
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
        try {
            long j = randomAccessFile2.readLong();
            long j2 = randomAccessFile2.readLong();
            long j3 = randomAccessFile2.readLong();
            randomAccessFile2.close();
            if (j == randomAccessFile.length()) {
                if (j2 == jArr[0] && j3 == jArr[1]) {
                    for (int i = 0; i < 2; i++) {
                        write(randomAccessFile, jArr[i], bArr[i]);
                    }
                    if (!file.delete()) {
                        throw new IOException("nao foi possivel remover diario");
                    }
                    return;
                }
            }
            throw new IOException("cache mudou durante recuperacao");
        } catch (Throwable th) {
            randomAccessFile2.close();
            throw th;
        }
    }

    private static void write(RandomAccessFile randomAccessFile, long j, byte[] bArr) throws IOException {
        randomAccessFile.seek(j);
        randomAccessFile.write(bArr);
        randomAccessFile.getFD().sync();
    }
}
