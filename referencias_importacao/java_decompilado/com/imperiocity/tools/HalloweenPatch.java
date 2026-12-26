package com.imperiocity.tools;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.imperiocity.organizador.Resolver;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.UByte;

/* loaded from: classes14.dex */
public final class HalloweenPatch {
    static final String COL_MOD = "81da83846de800a612006b58a9a6f588850eabf7";
    static final String COL_ORIGINAL = "48c463fe45f58de658d4eb2fe9c95a1982db5d4d";
    static final String[] IMG = {"texdb/samp.img", "texdb/SAMPCOL.img"};
    static final String JOURNAL = "imperio_halloween_v1.journal";
    static final String SAMP_MOD = "d153f89a4768028ed1fc03aa411cb88dd6ee35d8";
    static final String SAMP_ORIGINAL = "ff6072f486f64af5093c1f56993f6d46219395df";
    static final String TAG = "ImperioHalloween";

    static final class AndroidAssets implements Assets {
        final Context ctx;

        AndroidAssets(Context context) {
            this.ctx = context;
        }

        @Override // com.imperiocity.tools.HalloweenPatch.Assets
        public byte[] read(String str) throws IOException {
            InputStream inputStreamOpen = this.ctx.getAssets().open("imperio_halloween/" + str);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[32768];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    return byteArray;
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

    interface Assets {
        byte[] read(String str) throws IOException;
    }

    public static synchronized void aplicar(Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            recover(externalFilesDir, context.getFilesDir(), new AndroidAssets(context));
            if (isCl1(externalFilesDir)) {
                apply(externalFilesDir, context.getFilesDir(), new AndroidAssets(context), SAMP_ORIGINAL, COL_ORIGINAL, SAMP_MOD, COL_MOD, -1);
            }
        } catch (Throwable th) {
            Log.e(TAG, "Patch de teste nao aplicado", th);
            throw new IllegalStateException("Teste Halloween nao aplicado: " + th.getMessage(), th);
        }
    }

    static void apply(File file, File file2, Assets assets, String str, String str2, String str3, String str4, int i) throws Exception {
        if (file == null || file2 == null) {
            throw new IOException("armazenamento indisponivel");
        }
        recover(file, file2, assets);
        long[][] jArrLocate = locate(file);
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, IMG[i4]), "r");
            for (int i5 = 0; i5 < HalloweenAssets.NAMES.length; i5++) {
                try {
                    if (image(i5) == i4) {
                        String strHash = hash(slice(randomAccessFile, jArrLocate[i4][i5], HalloweenAssets.SIZE[i5]));
                        if (strHash.equals(HalloweenAssets.OLD[i5])) {
                            i3++;
                        } else {
                            if (!strHash.equals(HalloweenAssets.NEW[i5])) {
                                throw new IOException("versao do cache nao reconhecida: " + HalloweenAssets.NAMES[i5]);
                            }
                            i2++;
                        }
                    }
                } finally {
                }
            }
            randomAccessFile.close();
        }
        if (i2 == HalloweenAssets.NAMES.length) {
            return;
        }
        if (i3 != HalloweenAssets.NAMES.length) {
            throw new IOException("cache parcialmente alterado sem diario");
        }
        if (!str.equals(sha1(new File(file, IMG[0]))) || !str2.equals(sha1(new File(file, IMG[1])))) {
            throw new IOException("cache diferente do esperado; nenhum arquivo alterado");
        }
        assets(assets, "old_", HalloweenAssets.OLD);
        byte[][] bArrAssets = assets(assets, "new_", HalloweenAssets.NEW);
        File file3 = new File(file2, JOURNAL);
        begin(file3, file, jArrLocate);
        int i6 = 0;
        for (int i7 = 0; i7 < 2; i7++) {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(file, IMG[i7]), "rw");
                for (int i8 = 0; i8 < bArrAssets.length; i8++) {
                    try {
                        if (image(i8) == i7) {
                            randomAccessFile2.seek(jArrLocate[i7][i8]);
                            randomAccessFile2.write(bArrAssets[i8]);
                            i6++;
                            if (i6 == i) {
                                throw new IOException("falha simulada");
                            }
                        }
                    } finally {
                    }
                }
                randomAccessFile2.getFD().sync();
                randomAccessFile2.close();
            } catch (Throwable th) {
                try {
                    recover(file, file2, assets);
                    throw th;
                } catch (Throwable th2) {
                    throw new IllegalStateException("Recuperacao do cache pendente; nao inicie o jogo", th2);
                }
            }
        }
        if (!str3.equals(sha1(new File(file, IMG[0]))) || !str4.equals(sha1(new File(file, IMG[1])))) {
            throw new IOException("verificacao apos escrita falhou");
        }
        if (!file3.delete()) {
            throw new IOException("nao foi possivel encerrar diario");
        }
    }

    static byte[][] assets(Assets assets, String str, String[] strArr) throws Exception {
        int length = HalloweenAssets.NAMES.length;
        byte[][] bArr = new byte[length][];
        for (int i = 0; i < length; i++) {
            bArr[i] = assets.read(str + HalloweenAssets.NAMES[i]);
            if (bArr[i].length != HalloweenAssets.SIZE[i] || !hash(bArr[i]).equals(strArr[i])) {
                throw new IOException("arquivo interno invalido: " + HalloweenAssets.NAMES[i]);
            }
        }
        return bArr;
    }

    static void begin(File file, File file2, long[][] jArr) throws Exception {
        File file3 = new File(file.getPath() + ".tmp");
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file3));
        try {
            dataOutputStream.writeUTF("IMPERIO_HALLOWEEN_1");
            for (int i = 0; i < 2; i++) {
                dataOutputStream.writeLong(new File(file2, IMG[i]).length());
            }
            for (int i2 = 0; i2 < HalloweenAssets.NAMES.length; i2++) {
                dataOutputStream.writeLong(jArr[image(i2)][i2]);
            }
            dataOutputStream.flush();
            dataOutputStream.close();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
                if (!file3.renameTo(file)) {
                    throw new IOException("nao foi possivel criar diario");
                }
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                dataOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static synchronized void desfazer(Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            recover(externalFilesDir, context.getFilesDir(), new AndroidAssets(context));
            if (!isCl1(externalFilesDir)) {
                throw new IOException("Ative o mapa CL1 antes de restaurar");
            }
            undo(externalFilesDir, context.getFilesDir(), new AndroidAssets(context), SAMP_ORIGINAL, COL_ORIGINAL, SAMP_MOD, COL_MOD);
            undoSprint(externalFilesDir);
        } catch (Throwable th) {
            Log.e(TAG, "Restauracao pendente", th);
            throw new IllegalStateException("Nao foi possivel restaurar: " + th.getMessage(), th);
        }
    }

    static String hash(byte[] bArr) throws Exception {
        return hex(MessageDigest.getInstance("SHA-256").digest(bArr));
    }

    static String hex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & UByte.MAX_VALUE;
            sb.append(Character.forDigit(i >> 4, 16)).append(Character.forDigit(i & 15, 16));
        }
        return sb.toString();
    }

    static int image(int i) {
        return i == HalloweenAssets.NAMES.length - 1 ? 1 : 0;
    }

    static boolean isCl1(File file) throws IOException {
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
        StringBuilder sb = new StringBuilder();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file2), Key.STRING_CHARSET_NAME);
        try {
            char[] cArr = new char[2048];
            while (true) {
                int i = inputStreamReader.read(cArr);
                if (i == -1) {
                    inputStreamReader.close();
                    return Pattern.compile("\"mapa\"\\s*:\\s*\"cl1\"", 2).matcher(sb).find();
                }
                sb.append(cArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                inputStreamReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static int le16(byte[] bArr, int i) {
        return ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | (bArr[i] & UByte.MAX_VALUE);
    }

    static long le32(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static long[][] locate(File file) throws Exception {
        long j;
        int i = 2;
        long[][] jArr = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 2, HalloweenAssets.NAMES.length);
        int i2 = 0;
        for (long[] jArr2 : jArr) {
            Arrays.fill(jArr2, -1L);
        }
        int i3 = 0;
        while (i3 < i) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, IMG[i3]), "r");
            int i4 = 8;
            try {
                byte[] bArr = new byte[8];
                randomAccessFile.readFully(bArr);
                if (bArr[i2] != 86 || bArr[1] != 69 || bArr[i] != 82 || bArr[3] != 50) {
                    throw new IOException("IMG desconhecido");
                }
                int i5 = 4;
                long jLe32 = le32(bArr, 4);
                if (jLe32 >= 1 && jLe32 <= 100000) {
                    long j2 = (32 * jLe32) + 8;
                    if (j2 <= randomAccessFile.length()) {
                        int i6 = 32;
                        byte[] bArr2 = new byte[32];
                        int i7 = 0;
                        while (i7 < jLe32) {
                            randomAccessFile.readFully(bArr2);
                            int i8 = 8;
                            while (i8 < i6 && bArr2[i8] != 0) {
                                i8++;
                            }
                            String str = new String(bArr2, i4, i8 - 8, "US-ASCII");
                            int i9 = 0;
                            while (i9 < HalloweenAssets.NAMES.length) {
                                if (image(i9) == i3 && str.equalsIgnoreCase(HalloweenAssets.NAMES[i9])) {
                                    long jLe322 = le32(bArr2, i2) * 2048;
                                    long jLe16 = le16(bArr2, i5) * 2048;
                                    if (jArr[i3][i9] < 0) {
                                        j = jLe32;
                                        if (jLe16 == HalloweenAssets.SIZE[i9] && jLe322 >= j2 && jLe322 + jLe16 <= randomAccessFile.length()) {
                                            jArr[i3][i9] = jLe322;
                                        }
                                    }
                                    throw new IOException("entrada IMG invalida: " + str);
                                }
                                j = jLe32;
                                i9++;
                                jLe32 = j;
                                i2 = 0;
                                i5 = 4;
                            }
                            i7++;
                            i2 = 0;
                            i4 = 8;
                            i6 = 32;
                            i5 = 4;
                        }
                        randomAccessFile.close();
                        i3++;
                        i = 2;
                        i2 = 0;
                    }
                }
                throw new IOException("diretorio invalido");
            } finally {
            }
        }
        for (int i10 = 0; i10 < HalloweenAssets.NAMES.length; i10++) {
            if (jArr[image(i10)][i10] < 0) {
                throw new IOException("entrada ausente: " + HalloweenAssets.NAMES[i10]);
            }
        }
        int i11 = 0;
        while (i11 < HalloweenAssets.NAMES.length) {
            int i12 = i11 + 1;
            for (int i13 = i12; i13 < HalloweenAssets.NAMES.length; i13++) {
                if (image(i11) == image(i13)) {
                    long j3 = jArr[image(i11)][i11];
                    long j4 = jArr[image(i13)][i13];
                    if (j3 < HalloweenAssets.SIZE[i13] + j4 && j4 < j3 + HalloweenAssets.SIZE[i11]) {
                        throw new IOException("entradas IMG sobrepostas");
                    }
                }
            }
            i11 = i12;
        }
        return jArr;
    }

    static void recover(File file, File file2, Assets assets) throws Exception {
        RandomAccessFile randomAccessFile;
        File file3 = new File(file2, JOURNAL);
        if (file3.exists()) {
            byte[][] bArrAssets = assets(assets, "old_", HalloweenAssets.OLD);
            long[][] jArrLocate = locate(file);
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file3));
            try {
                if (!"IMPERIO_HALLOWEEN_1".equals(dataInputStream.readUTF())) {
                    throw new IOException("diario desconhecido");
                }
                for (int i = 0; i < 2; i++) {
                    if (dataInputStream.readLong() != new File(file, IMG[i]).length()) {
                        throw new IOException("imagem mudou durante recuperacao");
                    }
                }
                for (int i2 = 0; i2 < bArrAssets.length; i2++) {
                    if (dataInputStream.readLong() != jArrLocate[image(i2)][i2]) {
                        throw new IOException("posicao mudou durante recuperacao");
                    }
                }
                if (dataInputStream.read() != -1) {
                    throw new IOException("diario danificado");
                }
                dataInputStream.close();
                for (int i3 = 0; i3 < 2; i3++) {
                    randomAccessFile = new RandomAccessFile(new File(file, IMG[i3]), "rw");
                    for (int i4 = 0; i4 < bArrAssets.length; i4++) {
                        try {
                            if (image(i4) == i3) {
                                randomAccessFile.seek(jArrLocate[i3][i4]);
                                randomAccessFile.write(bArrAssets[i4]);
                            }
                        } finally {
                        }
                    }
                    randomAccessFile.getFD().sync();
                    randomAccessFile.close();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    randomAccessFile = new RandomAccessFile(new File(file, IMG[i5]), "r");
                    for (int i6 = 0; i6 < bArrAssets.length; i6++) {
                        try {
                            if (image(i6) == i5 && !hash(slice(randomAccessFile, jArrLocate[i5][i6], bArrAssets[i6].length)).equals(HalloweenAssets.OLD[i6])) {
                                throw new IOException("recuperacao falhou");
                            }
                        } finally {
                        }
                    }
                    randomAccessFile.close();
                }
                if (!file3.delete()) {
                    throw new IOException("nao foi possivel concluir recuperacao");
                }
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    static void recoverChecked(Context context) {
        try {
            recover(context.getExternalFilesDir(null), context.getFilesDir(), new AndroidAssets(context));
        } catch (Throwable th) {
            Log.e(TAG, "Recuperacao bloqueada", th);
            throw new IllegalStateException("Recuperacao do cache pendente", th);
        }
    }

    public static void recuperar(Context context) {
        recoverChecked(context);
    }

    static String sha1(File file) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 262144);
        try {
            byte[] bArr = new byte[262144];
            while (true) {
                int i = bufferedInputStream.read(bArr);
                if (i == -1) {
                    bufferedInputStream.close();
                    return hex(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static byte[] slice(RandomAccessFile randomAccessFile, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        randomAccessFile.seek(j);
        randomAccessFile.readFully(bArr);
        return bArr;
    }

    static void undo(File file, File file2, Assets assets, String str, String str2, String str3, String str4) throws Exception {
        recover(file, file2, assets);
        long[][] jArrLocate = locate(file);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, IMG[i3]), "r");
            for (int i4 = 0; i4 < HalloweenAssets.NAMES.length; i4++) {
                try {
                    if (image(i4) == i3) {
                        String strHash = hash(slice(randomAccessFile, jArrLocate[i3][i4], HalloweenAssets.SIZE[i4]));
                        if (strHash.equals(HalloweenAssets.OLD[i4])) {
                            i++;
                        } else {
                            if (!strHash.equals(HalloweenAssets.NEW[i4])) {
                                throw new IOException("entrada inesperada: " + HalloweenAssets.NAMES[i4]);
                            }
                            i2++;
                        }
                    }
                } finally {
                }
            }
            randomAccessFile.close();
        }
        if (i == HalloweenAssets.NAMES.length) {
            return;
        }
        if (i2 != HalloweenAssets.NAMES.length || !str3.equals(sha1(new File(file, IMG[0]))) || !str4.equals(sha1(new File(file, IMG[1])))) {
            throw new IOException("cache modificado por outra versao; sem alteracoes");
        }
        assets(assets, "old_", HalloweenAssets.OLD);
        begin(new File(file2, JOURNAL), file, jArrLocate);
        recover(file, file2, assets);
        if (!str.equals(sha1(new File(file, IMG[0]))) || !str2.equals(sha1(new File(file, IMG[1])))) {
            throw new IOException("verificacao apos restauracao falhou");
        }
    }

    static void undoSprint(File file) throws Exception {
        File file2 = new File(file, "anim/ped.ifp");
        if (!file2.isFile()) {
            throw new IOException("animacao CL1 ausente");
        }
        String strHash = SprintPatch.hash(file2);
        if (strHash.equals("ca73278f893d37159e779d77a25a4e900d776495e14048a9865bee85517b3dc3")) {
            return;
        }
        if (!strHash.equals("2243c138be6bcaf7ecb759c9a1478da3780eeb0b847a0debb29155346fce9ee7")) {
            throw new IOException("animacao nao reconhecida");
        }
        File file3 = new File(file, Resolver.caminho("imperio_ped_cl1_original.ifp"));
        if (!file3.isFile() || !"ca73278f893d37159e779d77a25a4e900d776495e14048a9865bee85517b3dc3".equals(SprintPatch.hash(file3))) {
            throw new IOException("backup da animacao ausente ou invalido");
        }
        File file4 = new File(file2.getParentFile(), "ped.ifp.imperio_restore.tmp");
        try {
            SprintPatch.copySync(new FileInputStream(file3), file4);
            if (!"ca73278f893d37159e779d77a25a4e900d776495e14048a9865bee85517b3dc3".equals(SprintPatch.hash(file4))) {
                throw new IOException("backup invalido");
            }
            if (!"2243c138be6bcaf7ecb759c9a1478da3780eeb0b847a0debb29155346fce9ee7".equals(SprintPatch.hash(file2))) {
                throw new IOException("animacao alterada durante restauracao");
            }
            if (file4.renameTo(file2)) {
            } else {
                throw new IOException("nao foi possivel restaurar animacao");
            }
        } finally {
            file4.delete();
        }
    }
}
