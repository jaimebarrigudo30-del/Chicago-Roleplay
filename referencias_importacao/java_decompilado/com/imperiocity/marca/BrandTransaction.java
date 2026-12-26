package com.imperiocity.marca;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.joran.util.beans.BeanUtil;
import com.bumptech.glide.load.Key;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.UByte;

/* loaded from: classes46.dex */
public final class BrandTransaction {
    static final String DAT = "texdb/txd/txd.etc.dat";
    static final String DXT = "texdb/txd/txd.dxt.tmb";
    static final String J = ".ic_marca_journal.zip";
    static final String L = ".ic_marca.lock";
    static final String PVR = "texdb/txd/txd.pvr.tmb";
    static final String T = ".ic_marca_journal.tmp";
    static final String TMB = "texdb/txd/txd.etc.tmb";
    static final String TOC = "texdb/txd/txd.etc.toc";
    static final String TXT = "texdb/txd/txd.txt";
    static final Charset U = Charset.forName(Key.STRING_CHARSET_NAME);
    static final String ZIP_SHA = "500afa9c5c09be878fdb7754faa2c7e481354e179d2e3258860adc1ce9d5947a";

    static class Entry {
        byte[] newB;
        String newHash;
        String newName;
        long off;
        byte[] oldB;
        String oldHash;
        String oldName;
        String path;
        int size;

        Entry() {
        }
    }

    static class Plan {
        long datSize;
        List<Entry> entries;
        long tmbSize;
        String tocHash;
        String txtHash;

        Plan() {
        }
    }

    public static void apply(File file, File file2, String str) throws Exception {
        File file3 = file(file, "texdb/txd");
        if (!file3.isDirectory()) {
            throw new IOException("cache ausente");
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file(file, "texdb/txd/.ic_marca.lock"), "rw");
        try {
            FileLock fileLockLock = randomAccessFile.getChannel().lock();
            try {
                File file4 = file(file, "texdb/txd/.ic_marca_journal.zip");
                File file5 = file(file, "texdb/txd/.ic_marca_journal.tmp");
                if (file4.exists()) {
                    if (completeLocked(file, file4)) {
                        if (fileLockLock != null) {
                            fileLockLock.close();
                        }
                        randomAccessFile.close();
                        return;
                    }
                    undoLocked(file, "");
                }
                if (file5.exists() && !file5.delete()) {
                    throw new IOException("temporario anterior nao removido");
                }
                syncDir(file3);
                if (!hashFile(file2).equals(ZIP_SHA)) {
                    throw new IOException("pacote invalido");
                }
                if (!file5.createNewFile()) {
                    throw new IOException("temporario existe");
                }
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file5);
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
                        fileOutputStream.close();
                        fileInputStream.close();
                        syncDir(file3);
                        Plan plan = parse(file5);
                        checkRoots(file, plan);
                        String[] strArr = {DAT, TMB, DXT, PVR};
                        int i2 = 0;
                        for (int i3 = 4; i2 < i3; i3 = 4) {
                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file(file, strArr[i2]), "rw");
                            try {
                                randomAccessFile2.getFD().sync();
                                randomAccessFile2.close();
                                i2++;
                            } finally {
                            }
                        }
                        for (Entry entry : plan.entries) {
                            if (!Arrays.equals(readAt(file(file, entry.path), entry.off, entry.size), entry.oldB)) {
                                throw new IOException("registro divergente: " + entry.path + ":" + entry.off);
                            }
                        }
                        if (file4.exists() || !file5.renameTo(file4)) {
                            throw new IOException("jornal nao persistiu");
                        }
                        syncDir(file3);
                        crash("journal", str);
                        try {
                            int i4 = 0;
                            for (Entry entry2 : plan.entries) {
                                i4++;
                                File file6 = file(file, entry2.path);
                                if (str.equals("mid" + i4)) {
                                    RandomAccessFile randomAccessFile3 = new RandomAccessFile(file6, "rw");
                                    try {
                                        randomAccessFile3.seek(entry2.off);
                                        randomAccessFile3.write(entry2.newB, 0, entry2.size / 2);
                                        randomAccessFile3.getFD().sync();
                                        randomAccessFile3.close();
                                        Runtime.getRuntime().halt(97);
                                    } finally {
                                    }
                                }
                                writeAt(file6, entry2.off, entry2.newB);
                                if (!Arrays.equals(readAt(file6, entry2.off, entry2.size), entry2.newB)) {
                                    throw new IOException("registro nao persistiu");
                                }
                                crash("apply" + i4, str);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.close();
                            }
                            randomAccessFile.close();
                        } catch (Exception e) {
                            undoLocked(file, "");
                            throw e;
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    static byte[] bytes(InputStream inputStream, int i) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return byteArray;
                    }
                    if (byteArrayOutputStream.size() + i2 > i) {
                        throw new IOException("Arquivo inesperadamente grande");
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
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

    static void checkRoots(File file, Plan plan) throws Exception {
        if (!hashFile(file(file, TXT)).equals(plan.txtHash) || !hashFile(file(file, TOC)).equals(plan.tocHash)) {
            throw new IOException("catalogo de texturas diferente do plano");
        }
        String[] strArr = {DAT, TMB, DXT, PVR};
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            File file2 = file(file, str);
            long j = str.equals(DAT) ? plan.datSize : plan.tmbSize;
            if (!file2.isFile() || file2.length() != j) {
                throw new IOException("arquivo ou tamanho diferente: " + str);
            }
        }
    }

    static boolean completeLocked(File file, File file2) throws Exception {
        if (!hashFile(file2).equals(ZIP_SHA)) {
            throw new IOException("journal de marca invalido");
        }
        Plan plan = parse(file2);
        checkRoots(file, plan);
        for (Entry entry : plan.entries) {
            if (!Arrays.equals(readAt(file(file, entry.path), entry.off, entry.size), entry.newB)) {
                return false;
            }
        }
        return true;
    }

    static void crash(String str, String str2) {
        if (str.equals(str2)) {
            Runtime.getRuntime().halt(97);
        }
    }

    static File file(File file, String str) throws IOException {
        if (str.startsWith("/") || str.contains(CallerDataConverter.DEFAULT_RANGE_DELIMITER) || str.contains("\\")) {
            throw new IOException("caminho invalido");
        }
        File file2 = new File(file, str);
        if (file2.getCanonicalPath().equals(file.getCanonicalPath() + File.separator + str)) {
            return file2;
        }
        throw new IOException("link ou caminho invalido: " + str);
    }

    static String hashFile(File file) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    fileInputStream.close();
                    return hex(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i);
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

    static String hex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
        }
        return sb.toString();
    }

    public static void main(String[] strArr) throws Exception {
        File file = new File(strArr[1]);
        String str = strArr.length > 3 ? strArr[3] : "";
        if (strArr[0].equals("apply")) {
            apply(file, new File(strArr[2]), str);
        } else if (strArr[0].equals("keep")) {
            recoverOrKeep(file);
        } else {
            undo(file, str);
        }
    }

    static boolean mixture(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i] && bArr[i] != bArr3[i]) {
                return false;
            }
        }
        return true;
    }

    static Plan parse(File file) throws Exception {
        if (!hashFile(file).equals(ZIP_SHA)) {
            throw new IOException("jornal nao corresponde ao pacote");
        }
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipEntry entry = zipFile.getEntry("plan.tsv");
            if (entry == null) {
                throw new IOException("falta plano");
            }
            String[] strArrSplit = new String(bytes(zipFile.getInputStream(entry), 65536), U).split("\\n");
            if (strArrSplit.length != 61 || !strArrSplit[0].equals("IC_BRAND_TXD_1")) {
                throw new IOException("plano inesperado");
            }
            Plan plan = new Plan();
            int i = 1;
            plan.datSize = Long.parseLong(strArrSplit[1]);
            char c = 2;
            plan.tmbSize = Long.parseLong(strArrSplit[2]);
            plan.txtHash = strArrSplit[3];
            plan.tocHash = strArrSplit[4];
            plan.entries = new ArrayList();
            HashSet hashSet = new HashSet();
            int i2 = 5;
            while (i2 < strArrSplit.length) {
                String[] strArrSplit2 = strArrSplit[i2].split("\\t", -1);
                if (strArrSplit2.length != 7 || (!strArrSplit2[0].equals(DAT) && !strArrSplit2[0].equals(TMB) && !strArrSplit2[0].equals(DXT) && !strArrSplit2[0].equals(PVR))) {
                    throw new IOException("registro invalido");
                }
                Entry entry2 = new Entry();
                entry2.path = strArrSplit2[0];
                entry2.off = Long.parseLong(strArrSplit2[i]);
                entry2.size = Integer.parseInt(strArrSplit2[c]);
                entry2.oldHash = strArrSplit2[3];
                entry2.newHash = strArrSplit2[4];
                entry2.oldName = strArrSplit2[5];
                entry2.newName = strArrSplit2[6];
                if (entry2.off >= 0 && entry2.size >= i && entry2.size <= 1000000) {
                    if (entry2.off + entry2.size <= (entry2.path.equals(DAT) ? plan.datSize : plan.tmbSize) && hashSet.add(entry2.path + ":" + entry2.off)) {
                        ZipEntry entry3 = zipFile.getEntry(entry2.oldName);
                        ZipEntry entry4 = zipFile.getEntry(entry2.newName);
                        if (entry3 == null || entry4 == null) {
                            throw new IOException("registro ausente");
                        }
                        entry2.oldB = bytes(zipFile.getInputStream(entry3), entry2.size);
                        entry2.newB = bytes(zipFile.getInputStream(entry4), entry2.size);
                        if (entry2.oldB.length != entry2.size || entry2.newB.length != entry2.size || !sha(entry2.oldB).equals(entry2.oldHash) || !sha(entry2.newB).equals(entry2.newHash)) {
                            throw new IOException("hash do pacote incorreto");
                        }
                        plan.entries.add(entry2);
                        i2++;
                        i = 1;
                        c = 2;
                    }
                }
                throw new IOException("limites invalidos");
            }
            if (plan.entries.size() != 56) {
                throw new IOException("quantidade divergente");
            }
            zipFile.close();
            return plan;
        } finally {
        }
    }

    static byte[] readAt(File file, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            randomAccessFile.seek(j);
            randomAccessFile.readFully(bArr);
            randomAccessFile.close();
            return bArr;
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void recoverOrKeep(File file) throws Exception {
        if (file(file, "texdb/txd").isDirectory()) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file(file, "texdb/txd/.ic_marca.lock"), "rw");
            try {
                FileLock fileLockLock = randomAccessFile.getChannel().lock();
                try {
                    File file2 = file(file, "texdb/txd/.ic_marca_journal.zip");
                    if (file2.exists() && !completeLocked(file, file2)) {
                        undoLocked(file, "");
                    }
                    if (fileLockLock != null) {
                        fileLockLock.close();
                    }
                    randomAccessFile.close();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    static String sha(byte[] bArr) throws Exception {
        return hex(MessageDigest.getInstance("SHA-256").digest(bArr));
    }

    static void syncDir(File file) throws Exception {
        try {
            Class<?> cls = Class.forName("android.system.Os");
            FileDescriptor fileDescriptor = (FileDescriptor) cls.getMethod("open", String.class, Integer.TYPE, Integer.TYPE).invoke(null, file.getAbsolutePath(), Integer.valueOf(Class.forName("android.system.OsConstants").getField("O_RDONLY").getInt(null)), 0);
            try {
                cls.getMethod("fsync", FileDescriptor.class).invoke(null, fileDescriptor);
                cls.getMethod("close", FileDescriptor.class).invoke(null, fileDescriptor);
            } catch (Throwable th) {
                cls.getMethod("close", FileDescriptor.class).invoke(null, fileDescriptor);
                throw th;
            }
        } catch (ClassNotFoundException e) {
            Class<?> cls2 = Class.forName("java.nio.file.Path");
            Class<?> cls3 = Class.forName("java.nio.file.OpenOption");
            Class<?> cls4 = Class.forName("java.nio.file.StandardOpenOption");
            Object objInvoke = Class.forName("java.nio.file.Paths").getMethod(BeanUtil.PREFIX_GETTER_GET, String.class, String[].class).invoke(null, file.getAbsolutePath(), new String[0]);
            Object objNewInstance = Array.newInstance(cls3, 1);
            Array.set(objNewInstance, 0, cls4.getField("READ").get(null));
            FileChannel fileChannel = (FileChannel) FileChannel.class.getMethod("open", cls2, objNewInstance.getClass()).invoke(null, objInvoke, objNewInstance);
            try {
                fileChannel.force(true);
                if (fileChannel != null) {
                    fileChannel.close();
                }
            } catch (Throwable th2) {
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public static void undo(File file, String str) throws Exception {
        if (file(file, "texdb/txd").isDirectory()) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file(file, "texdb/txd/.ic_marca.lock"), "rw");
            try {
                FileLock fileLockLock = randomAccessFile.getChannel().lock();
                try {
                    undoLocked(file, str);
                    if (fileLockLock != null) {
                        fileLockLock.close();
                    }
                    randomAccessFile.close();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    static void undoLocked(File file, String str) throws Exception {
        File file2 = file(file, "texdb/txd/.ic_marca_journal.zip");
        File file3 = file(file, "texdb/txd/.ic_marca_journal.tmp");
        if (file2.exists()) {
            Plan plan = parse(file2);
            checkRoots(file, plan);
            for (Entry entry : plan.entries) {
                if (!mixture(readAt(file(file, entry.path), entry.off, entry.size), entry.oldB, entry.newB)) {
                    throw new IOException("modificação externa em " + entry.path + ":" + entry.off);
                }
            }
            int i = 0;
            for (Entry entry2 : plan.entries) {
                i++;
                File file4 = file(file, entry2.path);
                if (!Arrays.equals(readAt(file4, entry2.off, entry2.size), entry2.oldB)) {
                    writeAt(file4, entry2.off, entry2.oldB);
                    if (!Arrays.equals(readAt(file4, entry2.off, entry2.size), entry2.oldB)) {
                        throw new IOException("restauracao incompleta");
                    }
                }
                crash("undo" + i, str);
            }
            if (!file2.delete()) {
                throw new IOException("jornal nao removido");
            }
            syncDir(file2.getParentFile());
            if (file3.exists() && !file3.delete()) {
                throw new IOException("temporario nao removido");
            }
            syncDir(file2.getParentFile());
        }
    }

    static void writeAt(File file, long j, byte[] bArr) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            randomAccessFile.seek(j);
            randomAccessFile.write(bArr);
            randomAccessFile.getFD().sync();
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
