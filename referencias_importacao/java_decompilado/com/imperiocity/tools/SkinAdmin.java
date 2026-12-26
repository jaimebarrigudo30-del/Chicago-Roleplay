package com.imperiocity.tools;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import com.imperiocity.organizador.Resolver;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.UByte;

/* loaded from: classes26.dex */
public final class SkinAdmin {
    static final long ENTRY = 49896;
    static final int LENGTH = 405504;
    static final String NEW_DAT = "530c576be7c5791ab4d7d5191df4a01eea85903df6a6b1ac8c9d8d48eb337a07";
    static final String NEW_MODEL = "9a5a37f6e63d6b3acf4a5f15ee27a4a2fad56582cc0002e1e988c484fc597fb4";
    static final String NEW_TOC = "d679377ed4b83d5c7888da5d0107286b44058842b3e0f25a3333c7f6cf51cd27";
    static final String NEW_TXT = "71fff3c7ef9a22b9d30deca60bf3ba962e72261f125f2210a727faf1ae907b20";
    static final long OFFSET = 61184000;
    static final String OLD_DAT = "9112692dfa98d5d452cb7eb7f721945de111d7c8b22eacc28332baea1efbe3d1";
    static final String OLD_MODEL = "fcaca3dc6069bfd3a5f9c4744a866b371a6e3bd172496368aebcda047328bb33";
    static final String OLD_TOC = "532bdcb4b54cf94a22df08c2f49c172bb8069f203f51754741dac4ddfd1abb19";
    static final String OLD_TXT = "b95416d962fb28dc4aa82fb46e1573bf93554113e20c133feb7d80255582e5cd";
    static final byte[] ENTRY_BYTES = hex("b3740000c60000006263735f647562726f76736b2e6466660000000000000000");
    static boolean active = false;

    interface Source {
        InputStream open(String str) throws IOException;
    }

    public static void aplicar(Context context) {
        PracaPatch.aplicar(context);
        try {
            final File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null && new File(externalFilesDir, "imperio_skin282_backup").isDirectory() && !new File(externalFilesDir, Resolver.caminho("imperio_skin282_desativada")).exists()) {
                Skin282.restaurar(context);
            }
            final File file = new File(externalFilesDir, "imperio_cache_extra/imperio_admin282_v2");
            if (execute(externalFilesDir, new Source() { // from class: com.imperiocity.tools.SkinAdmin.2
                @Override // com.imperiocity.tools.SkinAdmin.Source
                public InputStream open(String str) throws IOException {
                    return new FileInputStream(new File(file, str));
                }
            })) {
                avisar(context, "Skin admin 282 instalada. Entre e use /tb.");
                VigiaAgendamento.agendar(new Handler(Looper.getMainLooper()), new Runnable() { // from class: com.imperiocity.tools.SkinAdmin.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (externalFilesDir != null) {
                            SkinAdmin.pending(externalFilesDir).delete();
                        }
                    }
                }, 60000L);
            }
        } catch (Throwable th) {
            Log.e("ImperioAdmin", "Skin nao instalada", th);
            avisar(context, "Skin admin nao aplicada: " + th.getMessage());
        }
    }

    static void avisar(final Context context, final String str) {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.imperiocity.tools.SkinAdmin.1
                @Override // java.lang.Runnable
                public void run() {
                    String str2 = str;
                    Log.i("ICSkinAdmin", str2);
                    if (str2.startsWith("Skin admin nao aplicada:")) {
                        try {
                            Toast.makeText(context.getApplicationContext(), str2, 1).show();
                        } catch (Throwable th) {
                        }
                    }
                }
            }, 1500L);
        } catch (Throwable th) {
        }
    }

    static File backup(File file) {
        return new File(file, "imperio_admin282_v2_backup");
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

    static void createBackup(File file, File file2, String str) throws Exception {
        if (file2.isFile()) {
            need(str.equals(hash(file2)), "backup invalido");
            return;
        }
        File file3 = new File(file2.getParentFile(), file2.getName() + ".tmp");
        try {
            copy(new FileInputStream(file), file3);
            need(str.equals(hash(file3)), "backup invalido");
            replace(file3, file2);
        } finally {
            file3.delete();
        }
    }

    static File dat(File file) {
        return new File(file, "texdb/samp/samp.etc.dat");
    }

    static String digest(byte[] bArr) throws Exception {
        return hex(MessageDigest.getInstance("SHA-256").digest(bArr));
    }

    static File disabled(File file) {
        return new File(file, Resolver.caminho("imperio_admin282_v2_desativada"));
    }

    static boolean execute(File file, Source source) throws Exception {
        need(file != null, "cache ausente");
        File fileImg = img(file);
        File fileDat = dat(file);
        File cVar = toc(file);
        File fileTxt = txt(file);
        File fileBackup = backup(file);
        File filePending = pending(file);
        need(fileImg.isFile() && fileDat.isFile() && cVar.isFile() && fileTxt.isFile(), "cache ainda nao encontrado; abra novamente apos o download");
        if (filePending.exists() && !active) {
            restore(file);
            touch(disabled(file));
            filePending.delete();
            throw new IOException("skin revertida apos interrupcao");
        }
        if (active) {
            return false;
        }
        need(!disabled(file).exists(), "skin desativada apos restauracao");
        String strDigest = digest(slot(fileImg));
        String strHash = hash(fileDat);
        String strHash2 = hash(cVar);
        String strHash3 = hash(fileTxt);
        if (NEW_MODEL.equals(strDigest) && NEW_DAT.equals(strHash) && NEW_TOC.equals(strHash2) && NEW_TXT.equals(strHash3)) {
            return false;
        }
        if (OLD_MODEL.equals(strDigest) && NEW_DAT.equals(strHash) && NEW_TOC.equals(strHash2) && NEW_TXT.equals(strHash3)) {
            File file2 = new File(fileBackup, "model_old.bin");
            File file3 = new File(fileBackup, "model.bin");
            need(file2.isFile() && OLD_MODEL.equals(hash(file2)) && file3.isFile() && NEW_MODEL.equals(hash(file3)), "backup do modelo ausente");
            touch(filePending);
            try {
                slotWrite(fileImg, read(file3));
                need(NEW_MODEL.equals(digest(slot(fileImg))), "falha ao restaurar modelo admin");
                active = true;
                return true;
            } finally {
            }
        } else {
            need(OLD_MODEL.equals(strDigest) && OLD_DAT.equals(strHash) && OLD_TOC.equals(strHash2) && OLD_TXT.equals(strHash3), "cache 282 diferente; nao modificado");
            need(fileBackup.isDirectory() || fileBackup.mkdirs(), "sem espaco para backup");
            createBackup(fileDat, new File(fileBackup, fileDat.getName()), OLD_DAT);
            createBackup(cVar, new File(fileBackup, cVar.getName()), OLD_TOC);
            createBackup(fileTxt, new File(fileBackup, fileTxt.getName()), OLD_TXT);
            File file4 = new File(fileBackup, "model_old.bin");
            File file5 = new File(fileBackup, "model.bin");
            File file6 = new File(fileDat.getParentFile(), "samp.etc.dat.admin.tmp");
            File file7 = new File(cVar.getParentFile(), "samp.etc.toc.admin.tmp");
            File file8 = new File(fileTxt.getParentFile(), "samp.txt.admin.tmp");
            try {
                copy(source.open("model_old.bin"), file4);
                need(OLD_MODEL.equals(hash(file4)), "modelo anterior invalido");
                copy(source.open("model.bin"), file5);
                need(NEW_MODEL.equals(hash(file5)), "modelo novo invalido");
                copy(source.open("samp_new.dat"), file6);
                need(NEW_DAT.equals(hash(file6)), "textura nova invalida");
                copy(source.open("samp_new.toc"), file7);
                need(NEW_TOC.equals(hash(file7)), "indice novo invalido");
                copy(source.open("samp_new.txt"), file8);
                need(NEW_TXT.equals(hash(file8)), "lista nova invalida");
                need(OLD_MODEL.equals(digest(slot(fileImg))) && OLD_DAT.equals(hash(fileDat)) && OLD_TOC.equals(hash(cVar)) && OLD_TXT.equals(hash(fileTxt)), "cache mudou durante preparacao");
                touch(filePending);
                try {
                    slotWrite(fileImg, read(file5));
                    need(NEW_MODEL.equals(digest(slot(fileImg))), "falha ao escrever modelo");
                    replace(file6, fileDat);
                    replace(file7, cVar);
                    replace(file8, fileTxt);
                    need(NEW_DAT.equals(hash(fileDat)) && NEW_TOC.equals(hash(cVar)) && NEW_TXT.equals(hash(fileTxt)), "falha ao escrever textura");
                    active = true;
                    return true;
                } finally {
                }
            } finally {
                file6.delete();
                file7.delete();
                file8.delete();
            }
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
            int i = b & UByte.MAX_VALUE;
            sb.append(Character.forDigit(i >> 4, 16));
            sb.append(Character.forDigit(i & 15, 16));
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
        return new File(file, "texdb/samp.img");
    }

    static void need(boolean z, String str) throws IOException {
        if (!z) {
            throw new IOException(str);
        }
    }

    static File pending(File file) {
        return new File(file, Resolver.caminho("imperio_admin282_v2_testando"));
    }

    public static void prepararMapa(Context context) {
        PracaPatch.desfazer(context);
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null && backup(externalFilesDir).isDirectory()) {
                if (pending(externalFilesDir).exists() && !active) {
                    restore(externalFilesDir);
                    touch(disabled(externalFilesDir));
                    pending(externalFilesDir).delete();
                    return;
                }
                try {
                    String strDigest = digest(slot(img(externalFilesDir)));
                    if (!OLD_MODEL.equals(strDigest) && NEW_MODEL.equals(strDigest)) {
                        File file = new File(backup(externalFilesDir), "model_old.bin");
                        need(file.isFile() && OLD_MODEL.equals(hash(file)), "backup do modelo ausente");
                        touch(pending(externalFilesDir));
                        slotWrite(img(externalFilesDir), read(file));
                        need(OLD_MODEL.equals(digest(slot(img(externalFilesDir)))), "falha ao preparar mapa");
                        pending(externalFilesDir).delete();
                        active = false;
                    }
                } catch (IOException e) {
                }
            }
        } catch (Throwable th) {
            Log.e("ImperioAdmin", "Nao foi possivel preparar mapa", th);
            throw new IllegalStateException("Nao foi possivel preservar a skin antes de alterar o mapa", th);
        }
    }

    static byte[] read(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        fileInputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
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

    static void replace(File file, File file2) throws IOException {
        if (!file.renameTo(file2)) {
            throw new IOException("falha ao gravar " + file2.getName());
        }
    }

    public static void restaurar(Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null && backup(externalFilesDir).isDirectory()) {
                touch(pending(externalFilesDir));
                restore(externalFilesDir);
                touch(disabled(externalFilesDir));
                pending(externalFilesDir).delete();
                avisar(context, "Skin 282 anterior restaurada.");
                return;
            }
            avisar(context, "Nenhum backup da skin foi encontrado.");
        } catch (Throwable th) {
            Log.e("ImperioAdmin", "Restauracao pendente", th);
            avisar(context, "Nao foi possivel restaurar a skin: " + th.getMessage());
        }
    }

    static void restore(File file) throws Exception {
        File fileBackup = backup(file);
        File fileImg = img(file);
        File file2 = new File(fileBackup, "model_old.bin");
        File file3 = new File(fileBackup, "model.bin");
        need(file2.isFile() && file3.isFile() && OLD_MODEL.equals(hash(file2)) && NEW_MODEL.equals(hash(file3)), "backup de modelo invalido");
        byte[] bArrSlot = slot(fileImg);
        byte[] bArr = read(file2);
        byte[] bArr2 = read(file3);
        need(bArr.length == LENGTH && bArr2.length == LENGTH, "modelo invalido");
        for (int i = 0; i < LENGTH; i++) {
            need(bArrSlot[i] == bArr[i] || bArrSlot[i] == bArr2[i], "modelo modificado por outra versao");
        }
        File[] fileArr = {dat(file), toc(file), txt(file)};
        String[] strArr = {OLD_DAT, OLD_TOC, OLD_TXT};
        String[] strArr2 = {NEW_DAT, NEW_TOC, NEW_TXT};
        for (int i2 = 0; i2 < 3; i2++) {
            need(fileArr[i2].isFile(), "cache incompleto");
            String strHash = hash(fileArr[i2]);
            need(strArr[i2].equals(strHash) || strArr2[i2].equals(strHash), "cache modificado por outra versao");
            File file4 = new File(fileBackup, fileArr[i2].getName());
            need(file4.isFile() && strArr[i2].equals(hash(file4)), "backup invalido");
        }
        for (int i3 = 0; i3 < 3; i3++) {
            restoreFile(fileArr[i3], new File(fileBackup, fileArr[i3].getName()), strArr[i3], strArr2[i3]);
        }
        slotWrite(fileImg, bArr);
        need(OLD_MODEL.equals(digest(slot(fileImg))), "restauracao de modelo falhou");
    }

    static void restoreFile(File file, File file2, String str, String str2) throws Exception {
        need(file2.isFile() && str.equals(hash(file2)), "backup de textura invalido");
        String strHash = hash(file);
        if (str.equals(strHash)) {
            return;
        }
        need(str2.equals(strHash), "textura alterada por outra versao");
        File file3 = new File(file.getParentFile(), file.getName() + ".admin_restore.tmp");
        try {
            copy(new FileInputStream(file2), file3);
            need(str.equals(hash(file3)), "falha no backup");
            replace(file3, file);
        } finally {
            file3.delete();
        }
    }

    static byte[] slot(File file) throws Exception {
        need(file.isFile() && file.length() >= 61589504, "samp.img ausente");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            randomAccessFile.seek(ENTRY);
            byte[] bArr = new byte[32];
            randomAccessFile.readFully(bArr);
            need(Arrays.equals(bArr, ENTRY_BYTES), "modelo 282 diferente");
            byte[] bArr2 = new byte[LENGTH];
            randomAccessFile.seek(OFFSET);
            randomAccessFile.readFully(bArr2);
            randomAccessFile.close();
            return bArr2;
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static void slotWrite(File file, byte[] bArr) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            randomAccessFile.seek(OFFSET);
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

    static File toc(File file) {
        return new File(file, "texdb/samp/samp.etc.toc");
    }

    static void touch(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(1);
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

    static File txt(File file) {
        return new File(file, "texdb/samp/samp.txt");
    }
}
