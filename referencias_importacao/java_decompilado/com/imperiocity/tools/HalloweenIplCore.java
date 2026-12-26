package com.imperiocity.tools;

import com.bumptech.glide.load.Key;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;
import kotlin.UByte;

/* loaded from: classes50.dex */
public final class HalloweenIplCore {
    private static final String[] FILES = {"hk_kit.IPL", "e2_estacao.IPL", "bchw_criaturas.IPL", "rghc_casa.IPL", "rghw_hall.IPL"};
    private static final String[] OLD = {"e2fce48a8f8582bc4f01a6b8b7968011ae51895142c636ffc3317a65a6ad5d0d", "dbeb92622f61cfb2fee181a2cb9d31f0af75e6f80712938a270a19e7ae993906", "00b7e44898c8265d85ba6a34fbe5e404eef5ba1588a6c8df1fc1c8ec200e7d1e", "781f2ca99708792d3d896522375b807e673d7887450e059be6dffec0132828fe", "5613153892b1007af6c17a4f13494e2092dc7ec01fa90c5a61ef15c5cbb29a9e"};
    private static final String[] NEW = {"5194d6d00d6efa75ca82204a74ad544f5d1a61c99775c67fac90d4be5c304f4c", "010c26a93a008b51b0f3638f8bcba0db17947dc64422857fe11ff2a4a398212f", "d7ab219366a5cdde2a1b78b44042c1a25b4c7e72be536d1b6904500d1e912b1e", "c1dcd70c189ae30bfbbc4ae253d8d17000ad2dd1e90f91ad45d776822af05198", "019ef17f906e449d4c1e8dcfb5511b649877e2ecf3a89a07457a8e63e49ef4c8"};

    public interface Assets {
        byte[] read(String str, boolean z) throws Exception;
    }

    public interface SyncDirectory {
        void sync(File file) throws Exception;
    }

    private static String hash(byte[] bArr) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (byte b : MessageDigest.getInstance("SHA-256").digest(bArr)) {
            sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
        }
        return sb.toString();
    }

    private static File journal(File file) {
        return new File(file, "imperio_sem_halloween_ipl.journal");
    }

    private static byte[] journalData(File file) throws Exception {
        return ("IC-IPL-1\n" + file.getCanonicalPath() + "\n").getBytes(Key.STRING_CHARSET_NAME);
    }

    public static boolean pending(File file, File file2) throws Exception {
        File fileJournal = journal(file2);
        if (!fileJournal.exists()) {
            return false;
        }
        if (Arrays.equals(read(fileJournal), journalData(file))) {
            return true;
        }
        throw new IOException("Diario de limpeza invalido");
    }

    private static byte[] read(File file) throws IOException {
        if (!file.isFile() || file.length() > 100000 || file.length() < 1) {
            throw new IOException("IPL ausente ou invalido: " + file);
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[4096];
                int i = 0;
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        fileInputStream.close();
                        return byteArray;
                    }
                    i += i2;
                    if (i > 100000) {
                        throw new IOException("IPL grande");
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

    private static void replace(File file, byte[] bArr) throws IOException {
        File fileCreateTempFile = File.createTempFile(".imperio-ipl-", ".tmp", file.getParentFile());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (!fileCreateTempFile.renameTo(file)) {
                    throw new IOException("rename recusado: " + file);
                }
            } finally {
            }
        } catch (Throwable th) {
            fileCreateTempFile.delete();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0282 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[Catch: all -> 0x028c, SYNTHETIC, TRY_LEAVE, TryCatch #8 {all -> 0x028c, blocks: (B:147:0x028b, B:146:0x0288, B:123:0x0263, B:142:0x0282), top: B:176:0x0050, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void transition(File file, File file2, Assets assets, SyncDirectory syncDirectory, boolean z, int i) throws Exception {
        RandomAccessFile randomAccessFile;
        Throwable th;
        Throwable th2;
        byte[] bArr;
        byte[] bArr2;
        Assets assets2 = assets;
        if (file == null || file2 == null || !file2.isDirectory()) {
            throw new IOException("diretorio ausente");
        }
        File canonicalFile = file.getCanonicalFile();
        File canonicalFile2 = new File(file, "data/maps/cl1").getCanonicalFile();
        if (!canonicalFile2.getPath().startsWith(canonicalFile.getPath() + File.separator)) {
            throw new IOException("diretorio fora do cache");
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(file2, "sem_halloween_ipl.lock"), "rw");
        try {
            try {
                FileChannel channel = randomAccessFile2.getChannel();
                try {
                    try {
                        FileLock fileLockLock = channel.lock();
                        try {
                            boolean zPending = pending(file, file2);
                            if (!z && !zPending) {
                                if (fileLockLock != null) {
                                    try {
                                        fileLockLock.close();
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        randomAccessFile = randomAccessFile2;
                                        if (channel == null) {
                                            throw th2;
                                        }
                                        try {
                                            channel.close();
                                            throw th2;
                                        } catch (Throwable th4) {
                                            th2.addSuppressed(th4);
                                            throw th2;
                                        }
                                    }
                                }
                                if (channel != null) {
                                    try {
                                        channel.close();
                                    } catch (Throwable th5) {
                                        th = th5;
                                        randomAccessFile = randomAccessFile2;
                                        try {
                                            randomAccessFile.close();
                                            throw th;
                                        } catch (Throwable th6) {
                                            th.addSuppressed(th6);
                                            throw th;
                                        }
                                    }
                                }
                                randomAccessFile2.close();
                                return;
                            }
                            byte[][] bArr3 = new byte[FILES.length][];
                            File[] fileArr = new File[FILES.length];
                            int length = FILES.length;
                            boolean[] zArr = new boolean[length];
                            int i2 = 0;
                            while (i2 < FILES.length) {
                                File file3 = new File(canonicalFile2, FILES[i2]);
                                if (!file3.getCanonicalFile().getParentFile().equals(canonicalFile2)) {
                                    throw new IOException("caminho invalido");
                                }
                                byte[] bArr4 = assets2.read(FILES[i2], false);
                                randomAccessFile = randomAccessFile2;
                                try {
                                    byte[] bArr5 = assets2.read(FILES[i2], true);
                                    if (!OLD[i2].equals(hash(bArr4)) || !NEW[i2].equals(hash(bArr5))) {
                                        throw new IOException("assets invalidos: " + FILES[i2]);
                                    }
                                    if (file3.exists()) {
                                        bArr2 = read(file3);
                                        String strHash = hash(bArr2);
                                        bArr = bArr5;
                                        if (!OLD[i2].equals(strHash) && !NEW[i2].equals(strHash)) {
                                            throw new IOException("IPL nao reconhecido: " + FILES[i2]);
                                        }
                                    } else {
                                        bArr = bArr5;
                                        if (z || !zPending) {
                                            throw new IOException("IPL ausente: " + FILES[i2]);
                                        }
                                        bArr2 = null;
                                    }
                                    fileArr[i2] = file3;
                                    if (z) {
                                        bArr4 = bArr;
                                    }
                                    bArr3[i2] = bArr4;
                                    zArr[i2] = !Arrays.equals(bArr2, bArr3[i2]);
                                    i2++;
                                    assets2 = assets;
                                    randomAccessFile2 = randomAccessFile;
                                } catch (Throwable th7) {
                                    th = th7;
                                    Throwable th8 = th;
                                    if (fileLockLock == null) {
                                        throw th8;
                                    }
                                    try {
                                        fileLockLock.close();
                                        throw th8;
                                    } catch (Throwable th9) {
                                        th8.addSuppressed(th9);
                                        throw th8;
                                    }
                                }
                            }
                            RandomAccessFile randomAccessFile3 = randomAccessFile2;
                            boolean z2 = false;
                            for (int i3 = 0; i3 < length; i3++) {
                                if (zArr[i3]) {
                                    z2 = true;
                                }
                            }
                            if (z2 || (z && !zPending)) {
                                syncDirectory.sync(canonicalFile2);
                                syncDirectory.sync(file2);
                            }
                            if (z && !zPending) {
                                replace(journal(file2), journalData(file));
                                syncDirectory.sync(file2);
                                zPending = true;
                            }
                            int i4 = 0;
                            for (int i5 = 0; i5 < FILES.length; i5++) {
                                if (zArr[i5]) {
                                    if (fileArr[i5].exists()) {
                                        String strHash2 = hash(read(fileArr[i5]));
                                        if (!OLD[i5].equals(strHash2) && !NEW[i5].equals(strHash2)) {
                                            throw new IOException("alteracao concorrente");
                                        }
                                    } else if (z || !zPending) {
                                        throw new IOException("arquivo desapareceu");
                                    }
                                    replace(fileArr[i5], bArr3[i5]);
                                    syncDirectory.sync(canonicalFile2);
                                    if (!hash(read(fileArr[i5])).equals(hash(bArr3[i5]))) {
                                        throw new IOException("verificacao falhou");
                                    }
                                    int i6 = i4 + 1;
                                    if (i6 == i) {
                                        throw new IOException("falha simulada");
                                    }
                                    i4 = i6;
                                }
                            }
                            if (!z) {
                                File fileJournal = journal(file2);
                                if (fileJournal.exists() && !fileJournal.delete()) {
                                    throw new IOException("Nao foi possivel encerrar diario");
                                }
                                syncDirectory.sync(file2);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.close();
                            }
                            if (channel != null) {
                                channel.close();
                            }
                            randomAccessFile3.close();
                        } catch (Throwable th10) {
                            th = th10;
                            randomAccessFile = randomAccessFile2;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        th2 = th;
                        if (channel == null) {
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    randomAccessFile = randomAccessFile2;
                    th2 = th;
                    if (channel == null) {
                    }
                }
            } catch (Throwable th13) {
                th = th13;
                th = th;
                randomAccessFile.close();
                throw th;
            }
        } catch (Throwable th14) {
            th = th14;
            randomAccessFile = randomAccessFile2;
            th = th;
            randomAccessFile.close();
            throw th;
        }
    }
}
