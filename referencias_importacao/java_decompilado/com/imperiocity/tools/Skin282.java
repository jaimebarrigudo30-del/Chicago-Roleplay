package com.imperiocity.tools;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.imperiocity.organizador.Resolver;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.UByte;

/* loaded from: classes25.dex */
public final class Skin282 {
    static final String CN = "976d21f178e08eea32057ef6dcfaeb87706edf0670508b497d58f82a13c319e8";
    static final String CO = "d152534192103ca4da77ec49673206f6362a6d8d37c682561f37d284d33ba477";
    static final String DFF = "5a8fd5763177b2ceb8cceee3bc9984517a910f46d92a26cce0dd3c5bac3863cb";
    static final String DN = "35aed8f172cf9af8e8dda5ba5e11cf17fa73df902cbd246f8cecf2b59e7bb2be";
    static final String DO = "d13899df841c3997f1eeb08443be148d1a4b9492134a51f3a79bc5dc3eca4016";
    static final long DOFF = 24749236;
    static final long ENTRY = 16136;
    static final long IL = 699084800;
    static final String IN = "3bfe9e9ef3daef5ffd30d22d55922b0702b5948c2e7adef132b84ac4a1baf813";
    static final String IO = "d0f8e5d540721aba85ab9de28f1ef3b0794bb2d44ee18e70bd245afc2620270c";
    static final long OLDREC = 311234;
    static final String RECORD = "6f229c01001062add8fd45a08c7c5a286a21d2c0ab51a32d4359d473cd2baf88";
    static final String TN = "57e994a224dcfa9fc09b194a96eb9978c7fdc91f416eecfffd527886b0757d38";
    static final String TO = "5dc2f725093c4a1b41889da5ec99e6bcfec9707ed92a4822dd3bbfaf90fc8bb4";
    static final byte[] OE = hex("3a2f0000150000006c767064312e646666000000000000000000000000000000");
    static final byte[] NE = hex("663505007c0000006c767064312e646666000000000000000000000000000000");
    static volatile boolean nesteProcesso = false;

    interface Source {
        InputStream open(String str) throws IOException;
    }

    public static void aplicar(Context context) {
        try {
            final File externalFilesDir = context.getExternalFilesDir(null);
            final AssetManager assets = context.getAssets();
            if (executar(externalFilesDir, new Source() { // from class: com.imperiocity.tools.Skin282.2
                @Override // com.imperiocity.tools.Skin282.Source
                public InputStream open(String str) throws IOException {
                    return assets.open("imperio_skin282/" + str);
                }
            })) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.imperiocity.tools.Skin282.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (externalFilesDir != null) {
                                Skin282.pending(externalFilesDir).delete();
                            }
                        } catch (Throwable th) {
                        }
                    }
                }, 60000L);
            }
        } catch (Throwable th) {
            Log.e("ImperioSkin", "Skin nao instalada; cache preservado ou recuperacao pendente", th);
        }
    }

    static void atomic(File file, File file2) throws IOException {
        if (!file.renameTo(file2)) {
            throw new IOException("rename " + file2.getName());
        }
    }

    static void backup(File file, File file2, String str) throws Exception {
        if (file2.exists()) {
            require(file2.isFile() && str.equals(hash(file2)), "backup existente invalido");
            return;
        }
        File file3 = new File(file2.getParentFile(), file2.getName() + ".tmp");
        try {
            copy(new FileInputStream(file), file3);
            require(str.equals(hash(file3)), "backup nao confere");
            atomic(file3, file2);
        } finally {
            file3.delete();
        }
    }

    static File bak(File file) {
        return new File(file, "imperio_skin282_backup");
    }

    static void copy(InputStream inputStream, File file) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[262144];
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

    static File dat(File file) {
        return new File(file, "texdb/gta3/gta3.etc.dat");
    }

    static File disabled(File file) {
        return new File(file, Resolver.caminho("imperio_skin282_desativada"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    static boolean executar(File file, Source source) throws Exception {
        Throwable th;
        File file2;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        if (file == null) {
            return false;
        }
        File fileImg = img(file);
        File fileDat = dat(file);
        File cVar = toc(file);
        File fileTxt = txt(file);
        File fileBak = bak(file);
        File filePending = pending(file);
        if (!fileImg.isFile() || !fileDat.isFile() || !cVar.isFile() || !fileTxt.isFile()) {
            return false;
        }
        if (filePending.exists() && !nesteProcesso) {
            restaurarArquivos(file);
            mark(disabled(file));
            filePending.delete();
            return false;
        }
        if (nesteProcesso || disabled(file).exists()) {
            return false;
        }
        String strHash = hash(fileImg);
        String strHash2 = hash(fileDat);
        String strHash3 = hash(cVar);
        String strHash4 = hash(fileTxt);
        if (IN.equals(strHash) && DN.equals(strHash2) && CN.equals(strHash3) && TN.equals(strHash4)) {
            return false;
        }
        require(IO.equals(strHash) && DO.equals(strHash2) && CO.equals(strHash3) && TO.equals(strHash4), "cache diferente; preservado");
        require(fileBak.isDirectory() || fileBak.mkdirs(), "pasta de backup nao criada");
        backup(fileDat, new File(fileBak, fileDat.getName()), DO);
        backup(cVar, new File(fileBak, cVar.getName()), CO);
        backup(fileTxt, new File(fileBak, fileTxt.getName()), TO);
        File file3 = new File(fileBak, "novo.record.tmp");
        File file4 = new File(fileBak, "novo.dff.tmp");
        File file5 = new File(fileDat.getParentFile(), "gta3.etc.dat.ic_new.tmp");
        ?? file6 = new File(cVar.getParentFile(), "gta3.etc.toc.ic_new.tmp");
        File file7 = new File(fileTxt.getParentFile(), "gta3.txt.ic_new.tmp");
        try {
            copy(source.open("novo.record"), file3);
            require(RECORD.equals(hash(file3)), "textura invalida");
            copy(source.open("novo.dff"), file4);
            try {
                require(DFF.equals(hash(file4)) && file4.length() == 253952, "modelo invalido");
                copy(source.open("novo.toc"), file6);
                require(CN.equals(hash(file6)), "indice invalido");
                copy(source.open("novo.txt"), file7);
                require(TN.equals(hash(file7)), "indice texto invalido");
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileDat));
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file5);
                    try {
                        part(bufferedInputStream, fileOutputStream, DOFF);
                        FileInputStream fileInputStream = new FileInputStream(file3);
                        try {
                            part(fileInputStream, fileOutputStream, file3.length());
                            try {
                                fileInputStream.close();
                                try {
                                    part(bufferedInputStream, new OutputStream() { // from class: com.imperiocity.tools.Skin282.1
                                        @Override // java.io.OutputStream
                                        public void write(int i) {
                                        }

                                        @Override // java.io.OutputStream
                                        public void write(byte[] bArr, int i, int i2) {
                                        }
                                    }, OLDREC);
                                    byte[] bArr = new byte[262144];
                                    while (true) {
                                        int i = bufferedInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        try {
                                            fileOutputStream.write(bArr, 0, i);
                                        } catch (Throwable th5) {
                                            fileImg = file6;
                                            th2 = th5;
                                            file6 = file7;
                                            try {
                                                try {
                                                    fileOutputStream.close();
                                                    throw th2;
                                                } catch (Throwable th6) {
                                                    th2.addSuppressed(th6);
                                                    throw th2;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                th = th;
                                                try {
                                                    bufferedInputStream.close();
                                                    throw th;
                                                } catch (Throwable th8) {
                                                    th.addSuppressed(th8);
                                                    throw th;
                                                }
                                            }
                                        }
                                    }
                                    fileOutputStream.flush();
                                    fileOutputStream.getFD().sync();
                                    try {
                                        fileOutputStream.close();
                                        try {
                                            bufferedInputStream.close();
                                            require(DN.equals(hash(file5)), "banco novo nao confere");
                                            String strHash5 = hash(fileImg);
                                            file6 = IO;
                                            require(file6.equals(strHash5) && DO.equals(hash(fileDat)) && CO.equals(hash(cVar)) && TO.equals(hash(fileTxt)), "cache mudou durante preparacao");
                                            mark(filePending);
                                            try {
                                                try {
                                                    RandomAccessFile randomAccessFile = new RandomAccessFile(fileImg, "rw");
                                                    try {
                                                        require(randomAccessFile.length() == IL, "IMG mudou");
                                                        randomAccessFile.seek(ENTRY);
                                                        byte[] bArr2 = new byte[32];
                                                        randomAccessFile.readFully(bArr2);
                                                        require(Arrays.equals(bArr2, OE), "entrada mudou");
                                                        randomAccessFile.seek(IL);
                                                        FileInputStream fileInputStream2 = new FileInputStream(file4);
                                                        try {
                                                            byte[] bArr3 = new byte[65536];
                                                            while (true) {
                                                                int i2 = fileInputStream2.read(bArr3);
                                                                if (i2 == -1) {
                                                                    break;
                                                                }
                                                                try {
                                                                    randomAccessFile.write(bArr3, 0, i2);
                                                                } catch (Throwable th9) {
                                                                    fileImg = file6;
                                                                    th4 = th9;
                                                                    file6 = file7;
                                                                    try {
                                                                        try {
                                                                            fileInputStream2.close();
                                                                            throw th4;
                                                                        } catch (Throwable th10) {
                                                                            th4.addSuppressed(th10);
                                                                            throw th4;
                                                                        }
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        Throwable th12 = th;
                                                                        try {
                                                                            randomAccessFile.close();
                                                                            throw th12;
                                                                        } catch (Throwable th13) {
                                                                            th12.addSuppressed(th13);
                                                                            throw th12;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            fileInputStream2.close();
                                                            randomAccessFile.getFD().sync();
                                                            randomAccessFile.seek(ENTRY);
                                                            randomAccessFile.write(NE);
                                                            randomAccessFile.getFD().sync();
                                                            randomAccessFile.close();
                                                            require(IN.equals(hash(fileImg)), "modelo IMG nao confere");
                                                            atomic(file5, fileDat);
                                                            fileImg = file6;
                                                            try {
                                                                atomic(fileImg, cVar);
                                                                atomic(file7, fileTxt);
                                                                require(DN.equals(hash(fileDat)) && CN.equals(hash(cVar)) && TN.equals(hash(fileTxt)), "banco final nao confere");
                                                                nesteProcesso = true;
                                                                file3.delete();
                                                                file4.delete();
                                                                file5.delete();
                                                                fileImg.delete();
                                                                file7.delete();
                                                                return true;
                                                            } catch (Throwable th14) {
                                                                th = th14;
                                                                file6 = file7;
                                                                th3 = th;
                                                                try {
                                                                    restaurarArquivos(file);
                                                                    mark(disabled(file));
                                                                    filePending.delete();
                                                                    throw th3;
                                                                } catch (Throwable th15) {
                                                                    Log.e("ImperioSkin", "Recuperacao pendente", th15);
                                                                    throw th3;
                                                                }
                                                            }
                                                        } catch (Throwable th16) {
                                                            fileImg = file6;
                                                            file6 = file7;
                                                            th4 = th16;
                                                        }
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        fileImg = file6;
                                                        file6 = file7;
                                                    }
                                                } catch (Throwable th18) {
                                                    th = th18;
                                                    th3 = th;
                                                    restaurarArquivos(file);
                                                    mark(disabled(file));
                                                    filePending.delete();
                                                    throw th3;
                                                }
                                            } catch (Throwable th19) {
                                                th = th19;
                                                fileImg = file6;
                                            }
                                        } catch (Throwable th20) {
                                            th = th20;
                                            fileImg = file6;
                                            file6 = file7;
                                            file3.delete();
                                            file4.delete();
                                            file5.delete();
                                            fileImg.delete();
                                            file6.delete();
                                            throw th;
                                        }
                                    } catch (Throwable th21) {
                                        th = th21;
                                        fileImg = file6;
                                        file6 = file7;
                                        th = th;
                                        bufferedInputStream.close();
                                        throw th;
                                    }
                                } catch (Throwable th22) {
                                    th = th22;
                                    fileImg = file6;
                                    file2 = file7;
                                    th2 = th;
                                    file6 = file2;
                                    fileOutputStream.close();
                                    throw th2;
                                }
                            } catch (Throwable th23) {
                                th = th23;
                                fileImg = file6;
                            }
                        } catch (Throwable th24) {
                            fileImg = file6;
                            file2 = file7;
                            try {
                                try {
                                    fileInputStream.close();
                                    throw th24;
                                } catch (Throwable th25) {
                                    th24.addSuppressed(th25);
                                    throw th24;
                                }
                            } catch (Throwable th26) {
                                th = th26;
                                th2 = th;
                                file6 = file2;
                                fileOutputStream.close();
                                throw th2;
                            }
                        }
                    } catch (Throwable th27) {
                        th = th27;
                        fileImg = file6;
                        file2 = file7;
                    }
                } catch (Throwable th28) {
                    th = th28;
                    fileImg = file6;
                    file6 = file7;
                }
            } catch (Throwable th29) {
                th = th29;
                file3.delete();
                file4.delete();
                file5.delete();
                fileImg.delete();
                file6.delete();
                throw th;
            }
        } catch (Throwable th30) {
            th = th30;
            fileImg = file6;
            file6 = file7;
        }
    }

    static String hash(File file) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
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

    static String hex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(Character.forDigit((b & UByte.MAX_VALUE) >> 4, 16));
            sb.append(Character.forDigit(b & 15, 16));
        }
        return sb.toString();
    }

    static byte[] hex(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
        }
        return bArr;
    }

    static File img(File file) {
        return new File(file, "texdb/gta3.img");
    }

    static void mark(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(49);
            fileOutputStream.flush();
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static void part(InputStream inputStream, OutputStream outputStream, long j) throws IOException {
        byte[] bArr = new byte[262144];
        while (j > 0) {
            int i = inputStream.read(bArr, 0, (int) Math.min(j, 262144));
            if (i < 0) {
                throw new EOFException();
            }
            outputStream.write(bArr, 0, i);
            j -= i;
        }
    }

    static File pending(File file) {
        return new File(file, Resolver.caminho("imperio_skin282_em_teste"));
    }

    static void require(boolean z, String str) throws IOException {
        if (!z) {
            throw new IOException(str);
        }
    }

    public static void restaurar(Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null && bak(externalFilesDir).isDirectory()) {
                mark(pending(externalFilesDir));
                restaurarArquivos(externalFilesDir);
                mark(disabled(externalFilesDir));
                pending(externalFilesDir).delete();
            }
        } catch (Throwable th) {
            Log.e("ImperioSkin", "Nao foi possivel restaurar automaticamente", th);
        }
    }

    static void restaurarArquivos(File file) throws Exception {
        File fileImg = img(file);
        require(IO.equals(virtualOldImage(fileImg)), "IMG alterado por outra versao");
        File fileBak = bak(file);
        File[] fileArr = {dat(file), toc(file), txt(file)};
        String[] strArr = {DO, CO, TO};
        String[] strArr2 = {DN, CN, TN};
        for (int i = 0; i < 3; i++) {
            require(fileArr[i].isFile(), "arquivo ausente");
            String strHash = hash(fileArr[i]);
            require(strArr[i].equals(strHash) || strArr2[i].equals(strHash), "arquivo desconhecido");
            File file2 = new File(fileBak, fileArr[i].getName());
            require(file2.isFile() && strArr[i].equals(hash(file2)), "backup invalido");
        }
        for (int i2 = 0; i2 < 3; i2++) {
            restoreOne(fileArr[i2], new File(fileBak, fileArr[i2].getName()), strArr[i2], strArr2[i2]);
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(fileImg, "rw");
        try {
            randomAccessFile.seek(ENTRY);
            randomAccessFile.write(OE);
            randomAccessFile.setLength(IL);
            randomAccessFile.getFD().sync();
            randomAccessFile.close();
            require(IO.equals(hash(fileImg)), "IMG restaurado invalido");
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static void restoreOne(File file, File file2, String str, String str2) throws Exception {
        require(file2.isFile() && str.equals(hash(file2)), "backup invalido " + file.getName());
        String strHash = hash(file);
        if (str.equals(strHash)) {
            return;
        }
        require(str2.equals(strHash), "arquivo desconhecido; nao restaurar " + file.getName());
        File file3 = new File(file.getParentFile(), file.getName() + ".ic_restore.tmp");
        try {
            copy(new FileInputStream(file2), file3);
            require(str.equals(hash(file3)), "copia de backup invalida");
            atomic(file3, file);
        } finally {
            file3.delete();
        }
    }

    static File toc(File file) {
        return new File(file, "texdb/gta3/gta3.etc.toc");
    }

    static File txt(File file) {
        return new File(file, "texdb/gta3/gta3.txt");
    }

    static String virtualOldImage(File file) throws Exception {
        RandomAccessFile randomAccessFile;
        boolean zIsFile = file.isFile();
        long j = IL;
        int i = 0;
        require(zIsFile && file.length() >= IL && file.length() <= 699338752, "tamanho do IMG inesperado");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
        int i2 = 262144;
        try {
            byte[] bArr = new byte[262144];
            long j2 = 0;
            for (long j3 = 0; j > j3; j3 = 0) {
                int iMin = (int) Math.min(j, i2);
                randomAccessFile2.readFully(bArr, i, iMin);
                long jMax = Math.max(j2, ENTRY);
                long j4 = iMin;
                randomAccessFile = randomAccessFile2;
                long j5 = j2 + j4;
                try {
                    long jMin = Math.min(j5, 16168L);
                    if (jMax < jMin) {
                        System.arraycopy(OE, (int) (jMax - ENTRY), bArr, (int) (jMax - j2), (int) (jMin - jMax));
                    }
                    messageDigest.update(bArr, 0, iMin);
                    j -= j4;
                    j2 = j5;
                    randomAccessFile2 = randomAccessFile;
                    i = 0;
                    i2 = 262144;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        randomAccessFile.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            randomAccessFile2.close();
            return hex(messageDigest.digest());
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = randomAccessFile2;
        }
    }
}
