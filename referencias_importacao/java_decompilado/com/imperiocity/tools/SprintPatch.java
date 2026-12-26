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

/* loaded from: classes14.dex */
public final class SprintPatch {
    static final String NEW = "2243c138be6bcaf7ecb759c9a1478da3780eeb0b847a0debb29155346fce9ee7";
    static final String OLD = "ca73278f893d37159e779d77a25a4e900d776495e14048a9865bee85517b3dc3";

    public static void aplicar(Context context) {
        try {
            apply(context.getExternalFilesDir(null), context.getAssets().open("imperio_sprint/ped.ifp"));
        } catch (Throwable th) {
            Log.e("ImperioSprint", "Nao foi possivel aplicar sprint; preservada animacao existente", th);
        }
    }

    static void apply(File file, InputStream inputStream) throws Exception {
        File file2;
        if (file == null) {
            inputStream.close();
            throw new IOException("Cache ausente");
        }
        File file3 = new File(file, "anim/ped.ifp");
        File file4 = new File(file, Resolver.caminho("imperio_ped_cl1_original.ifp"));
        if (!file3.isFile()) {
            inputStream.close();
            return;
        }
        String strHash = hash(file3);
        if (NEW.equals(strHash)) {
            inputStream.close();
            return;
        }
        if (!OLD.equals(strHash)) {
            inputStream.close();
            throw new IOException("ped.ifp desconhecido; sem alteracao");
        }
        if (file4.exists() && (!file4.isFile() || !OLD.equals(hash(file4)))) {
            inputStream.close();
            throw new IOException("backup existente nao confere");
        }
        if (!file4.exists()) {
            file2 = new File(file, Resolver.caminho("imperio_ped_cl1_original.tmp"));
            try {
                copySync(new FileInputStream(file3), file2);
                if (!OLD.equals(hash(file2))) {
                    throw new IOException("backup invalido");
                }
                if (!file2.renameTo(file4)) {
                    throw new IOException("falha ao salvar backup");
                }
            } finally {
            }
        }
        file2 = new File(file3.getParentFile(), "ped.ifp.imperio_sprint.tmp");
        try {
            copySync(inputStream, file2);
            if (!NEW.equals(hash(file2))) {
                throw new IOException("animacao invalida");
            }
            if (!OLD.equals(hash(file3))) {
                throw new IOException("cache mudou durante a alteracao");
            }
            if (file2.renameTo(file3)) {
            } else {
                throw new IOException("nao foi possivel substituir");
            }
        } finally {
        }
    }

    static void copySync(InputStream inputStream, File file) throws IOException {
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
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest.digest()) {
                int i3 = b & UByte.MAX_VALUE;
                sb.append(Character.forDigit(i3 >> 4, 16)).append(Character.forDigit(i3 & 15, 16));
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
