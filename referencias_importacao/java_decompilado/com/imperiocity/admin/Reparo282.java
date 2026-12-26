package com.imperiocity.admin;

import com.imperiocity.organizador.Migracao;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;
import kotlin.UByte;

/* loaded from: classes57.dex */
public final class Reparo282 {
    static final String DISABLED = "imperio_admin282_v2_desativada";
    static final byte[] ENTRY = hexBytes("b3740000c60000006263735f647562726f76736b2e6466660000000000000000");
    static final String NEW_DAT = "530c576be7c5791ab4d7d5191df4a01eea85903df6a6b1ac8c9d8d48eb337a07";
    static final String NEW_MODEL = "9a5a37f6e63d6b3acf4a5f15ee27a4a2fad56582cc0002e1e988c484fc597fb4";
    static final String NEW_TOC = "d679377ed4b83d5c7888da5d0107286b44058842b3e0f25a3333c7f6cf51cd27";
    static final String NEW_TXT = "71fff3c7ef9a22b9d30deca60bf3ba962e72261f125f2210a727faf1ae907b20";
    static final String OLD_DAT = "9112692dfa98d5d452cb7eb7f721945de111d7c8b22eacc28332baea1efbe3d1";
    static final String OLD_MODEL = "fcaca3dc6069bfd3a5f9c4744a866b371a6e3bd172496368aebcda047328bb33";
    static final String OLD_TOC = "532bdcb4b54cf94a22df08c2f49c172bb8069f203f51754741dac4ddfd1abb19";
    static final String OLD_TXT = "b95416d962fb28dc4aa82fb46e1573bf93554113e20c133feb7d80255582e5cd";
    static final String PENDING = "imperio_admin282_v2_testando";

    public interface Tentativa {
        boolean registrar();

        boolean usada();
    }

    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    private static boolean confiavel(File file) throws Exception {
        File file2 = new File(file, "imperio_cache_extra/imperio_admin282_v2");
        if (!has(new File(file2, "model_old.bin"), OLD_MODEL) || !has(new File(file2, "model.bin"), NEW_MODEL) || !has(new File(file2, "samp_new.dat"), NEW_DAT) || !has(new File(file2, "samp_new.toc"), NEW_TOC) || !has(new File(file2, "samp_new.txt"), NEW_TXT) || !modeloOriginal(new File(file, "texdb/samp.img"))) {
            return false;
        }
        File file3 = new File(file, "texdb/samp");
        File file4 = new File(file3, "samp.etc.dat");
        File file5 = new File(file3, "samp.etc.toc");
        File file6 = new File(file3, "samp.txt");
        String strSha = sha(file4);
        String strSha2 = sha(file5);
        String strSha3 = sha(file6);
        if (!OLD_DAT.equals(strSha) || !OLD_TOC.equals(strSha2) || !OLD_TXT.equals(strSha3)) {
            if (!NEW_DAT.equals(strSha) || !NEW_TOC.equals(strSha2) || !NEW_TXT.equals(strSha3)) {
                return false;
            }
            File file7 = new File(file, "imperio_admin282_v2_backup");
            return has(new File(file7, "model_old.bin"), OLD_MODEL) && has(new File(file7, "model.bin"), NEW_MODEL) && has(new File(file7, "samp.etc.dat"), OLD_DAT) && has(new File(file7, "samp.etc.toc"), OLD_TOC) && has(new File(file7, "samp.txt"), OLD_TXT);
        }
        File file8 = new File(file, "imperio_admin282_v2_backup");
        ?? r17 = 0;
        String[][] strArr = {new String[]{"samp.etc.dat", OLD_DAT}, new String[]{"samp.etc.toc", OLD_TOC}, new String[]{"samp.txt", OLD_TXT}};
        int i = 0;
        while (i < 3) {
            String[] strArr2 = strArr[i];
            File file9 = new File(file8, strArr2[r17]);
            if (file9.exists() && !has(file9, strArr2[1])) {
                return r17;
            }
            i++;
            r17 = 0;
        }
        ?? r172 = 0;
        String[][] strArr3 = {new String[]{"model_old.bin", OLD_MODEL}, new String[]{"model.bin", NEW_MODEL}};
        int i2 = 0;
        while (i2 < 2) {
            String[] strArr4 = strArr3[i2];
            File file10 = new File(file8, strArr4[r172]);
            if (file10.exists() && !has(file10, strArr4[1])) {
                return r172;
            }
            i2++;
            r172 = 0;
        }
        return true;
    }

    public static synchronized String executar(File file, File file2, Tentativa tentativa) throws Exception {
        File file3;
        if (file != null && file2 != null) {
            if (file.isDirectory() && file2.isDirectory()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file2, "ic_admin282_reparo.lock"), "rw");
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    try {
                        FileLock fileLockLock = channel.lock();
                        try {
                            if (tentativa.usada()) {
                                if (fileLockLock != null) {
                                    fileLockLock.close();
                                }
                                if (channel != null) {
                                    channel.close();
                                }
                                randomAccessFile.close();
                                return "tentativa_ja_usada";
                            }
                            File canonicalFile = file.getCanonicalFile();
                            File file4 = new File(canonicalFile, Migracao.PASTA);
                            if (file4.exists() && !safe(file4)) {
                                if (fileLockLock != null) {
                                    fileLockLock.close();
                                }
                                if (channel != null) {
                                    channel.close();
                                }
                                randomAccessFile.close();
                                return "pasta_insegura";
                            }
                            File[] fileArr = {canonicalFile, file4};
                            for (int i = 0; i < 2; i++) {
                                if (new File(fileArr[i], PENDING).exists()) {
                                    if (fileLockLock != null) {
                                        fileLockLock.close();
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    randomAccessFile.close();
                                    return "recuperacao_pendente";
                                }
                            }
                            int i2 = 0;
                            for (int i3 = 0; i3 < 2; i3++) {
                                File file5 = new File(fileArr[i3], DISABLED);
                                if (file5.exists()) {
                                    if (file5.isFile() && safe(file5)) {
                                        i2++;
                                    }
                                    if (fileLockLock != null) {
                                        fileLockLock.close();
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    randomAccessFile.close();
                                    return "marcador_inseguro";
                                }
                            }
                            if (i2 == 0) {
                                if (fileLockLock != null) {
                                    fileLockLock.close();
                                }
                                if (channel != null) {
                                    channel.close();
                                }
                                randomAccessFile.close();
                                return "sem_marcador";
                            }
                            if (!confiavel(canonicalFile)) {
                                if (fileLockLock != null) {
                                    fileLockLock.close();
                                }
                                if (channel != null) {
                                    channel.close();
                                }
                                randomAccessFile.close();
                                return "arquivos_incompativeis";
                            }
                            if (!tentativa.registrar()) {
                                if (fileLockLock != null) {
                                    fileLockLock.close();
                                }
                                if (channel != null) {
                                    channel.close();
                                }
                                randomAccessFile.close();
                                return "falha_registro";
                            }
                            for (int i4 = 0; i4 < 2; i4++) {
                                File file6 = fileArr[i4];
                                File file7 = new File(file6, DISABLED);
                                if (file7.exists()) {
                                    int i5 = 1;
                                    while (true) {
                                        if (i5 > 999) {
                                            file3 = null;
                                            break;
                                        }
                                        file3 = new File(file6, "imperio_admin282_v2_desativada.antes_reparo_333_" + i5);
                                        if (safe(file3) && !file3.exists()) {
                                            break;
                                        }
                                        i5++;
                                    }
                                    if (file3 != null) {
                                        if (!file7.renameTo(file3)) {
                                        }
                                    }
                                    if (fileLockLock != null) {
                                        fileLockLock.close();
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    randomAccessFile.close();
                                    return "falha_arquivar";
                                }
                            }
                            if (fileLockLock != null) {
                                fileLockLock.close();
                            }
                            if (channel != null) {
                                channel.close();
                            }
                            randomAccessFile.close();
                            return "uma_tentativa_autorizada";
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
        }
        return "cache_indisponivel";
    }

    private static boolean has(File file, String str) throws Exception {
        return file.isFile() && str.equals(sha(file));
    }

    private static String hashBytes(byte[] bArr) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (byte b : MessageDigest.getInstance("SHA-256").digest(bArr)) {
            sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
        }
        return sb.toString();
    }

    private static byte[] hexBytes(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
        }
        return bArr;
    }

    private static boolean modeloOriginal(File file) throws Exception {
        if (!file.isFile() || file.length() < 61589504) {
            return false;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            byte[] bArr = new byte[32];
            byte[] bArr2 = new byte[405504];
            randomAccessFile.seek(49896L);
            randomAccessFile.readFully(bArr);
            if (!Arrays.equals(bArr, ENTRY)) {
                randomAccessFile.close();
                return false;
            }
            randomAccessFile.seek(61184000L);
            randomAccessFile.readFully(bArr2);
            boolean zEquals = OLD_MODEL.equals(hashBytes(bArr2));
            randomAccessFile.close();
            return zEquals;
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static boolean safe(File file) throws Exception {
        return file.getCanonicalFile().equals(file.getAbsoluteFile());
    }

    private static String sha(File file) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        try {
            byte[] bArr = new byte[262144];
            while (true) {
                int i = bufferedInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
            }
            bufferedInputStream.close();
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest.digest()) {
                sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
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
