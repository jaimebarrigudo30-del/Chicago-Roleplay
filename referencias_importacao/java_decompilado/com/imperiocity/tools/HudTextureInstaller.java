package com.imperiocity.tools;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.load.Key;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.UByte;

/* loaded from: classes8.dex */
public final class HudTextureInstaller {
    private static final String TAG = "ImperioHUD";
    private static final String[] FILES = {"mobile.etc.dat", "mobile.etc.toc", "mobile.txt", "mobile.etc.tmb"};
    private static final String[] ORIGINAL = {"0b1574edb52acda312b72bb5287cb25f478999b0b6d304461060214af928ef60", "31f30e9ec65dbaa8de8444acb5736af3c2d25266f154e7bbc7d885e4d2eb32eb", "96cccbb5351e7ac75723423ec703509a09a4dc033ea2b4e97de434c6c08023e2", "309e17b974fd3c19d776baf77b7cc3962a9464eeca5923e91dab2b0ae5a4da7a"};
    private static final String[] NAMES = {"accelerate", "brake", "cam-toggle", "handbrake", "horn", "hud_car", "hud_left", "hud_right", "hud_swapgun", "leftshoot", "punch", "shoot", "sprint"};

    public interface Provider {
        InputStream open(String str) throws IOException;
    }

    private static void copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        try {
            byte[] bArr = new byte[131072];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    try {
                        inputStream.close();
                        return;
                    } finally {
                    }
                }
                outputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
                throw th;
            } finally {
            }
        }
    }

    private static long get32(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    private static String hash(File file) throws Exception {
        int i;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[131072];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            fileInputStream.close();
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest.digest()) {
                sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
            }
            return sb.toString();
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    public static void install(final Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                externalFilesDir = context.getFilesDir();
            }
            installFiles(new File(externalFilesDir, "texdb/mobile"), new File(externalFilesDir, "imperio_hud_backup"), new Provider() { // from class: com.imperiocity.tools.HudTextureInstaller.1
                @Override // com.imperiocity.tools.HudTextureInstaller.Provider
                public InputStream open(String str) throws IOException {
                    return context.getAssets().open("imperio_hud/" + str + ".bin");
                }
            });
        } catch (Throwable th) {
            Log.e(TAG, "Não foi possível aplicar as texturas do HUD; mantendo o original", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static void installFiles(File file, File file2, Provider provider) throws Exception {
        FileOutputStream fileOutputStream;
        File file3;
        File file4;
        File file5;
        HashMap map;
        String str;
        boolean z;
        HashMap map2;
        File file6;
        File file7 = file;
        int i = 0;
        for (String str2 : FILES) {
            if (!new File(file7, str2).isFile()) {
                return;
            }
        }
        File file8 = new File(file7, ".imperio_hud_v1");
        File file9 = new File(file7, ".imperio_hud_updating");
        if (file9.exists()) {
            restore(file, file2);
            file8.delete();
            file9.delete();
        }
        if (file8.isFile() && validateMarker(file8, file7)) {
            return;
        }
        for (int i2 = 0; i2 < FILES.length; i2++) {
            if (!hash(new File(file7, FILES[i2])).equals(ORIGINAL[i2])) {
                throw new IOException("Banco de texturas diferente do cache enviado: " + FILES[i2]);
            }
        }
        File file10 = 1;
        byte[] bArr = read(new File(file7, FILES[1]));
        byte[] bArr2 = read(new File(file7, FILES[3]));
        byte[] bArr3 = read(new File(file7, FILES[2]));
        String str3 = Key.STRING_CHARSET_NAME;
        String[] strArrSplit = new String(bArr3, Key.STRING_CHARSET_NAME).split("\\r?\\n", -1);
        HashMap map3 = new HashMap();
        Pattern patternCompile = Pattern.compile("^\\\"([^\\\"]+)\\\"");
        int i3 = 0;
        for (String str4 : strArrSplit) {
            Matcher matcher = patternCompile.matcher(str4);
            if (matcher.find()) {
                map3.put(matcher.group(1), Integer.valueOf(i3));
                i3++;
            }
        }
        if (bArr.length != (i3 + 1) * 4 || bArr2.length != i3 * 20 || get32(bArr, 0) != new File(file7, FILES[0]).length()) {
            throw new IOException("Estrutura do banco incompatível");
        }
        for (String str5 : NAMES) {
            if (!map3.containsKey(str5)) {
                throw new IOException("Textura ausente: " + str5);
            }
        }
        File file11 = new File(file7, ".imperio_hud_tmp");
        remove(file11);
        if (!file11.mkdirs()) {
            throw new IOException("Pasta temporária indisponível");
        }
        try {
            try {
                File file12 = new File(file11, FILES[0]);
                copy(new FileInputStream(new File(file7, FILES[0])), new FileOutputStream(file12));
                fileOutputStream = new FileOutputStream(file12, true);
                try {
                    long length = file12.length();
                    String[] strArr = NAMES;
                    int length2 = strArr.length;
                    while (i < length2) {
                        int i4 = length2;
                        try {
                            String str6 = strArr[i];
                            int iIntValue = ((Integer) map3.get(str6)).intValue();
                            String[] strArr2 = strArr;
                            byte[] bArr4 = read(provider.open(str6));
                            File file13 = file8;
                            File file14 = file9;
                            if (bArr4.length != 65552) {
                                throw new IOException("Textura inválida: " + str6);
                            }
                            int i5 = (iIntValue * 4) + 4;
                            file6 = file11;
                            HashMap map4 = map3;
                            try {
                                int i6 = (int) get32(bArr, i5);
                                String str7 = str3;
                                RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file7, FILES[0]), "r");
                                try {
                                    randomAccessFile.seek(i6);
                                    int unsignedByte = randomAccessFile.readUnsignedByte() | (randomAccessFile.readUnsignedByte() << 8);
                                    randomAccessFile.close();
                                    if (((bArr4[0] & UByte.MAX_VALUE) | ((bArr4[1] & UByte.MAX_VALUE) << 8)) != unsignedByte) {
                                        throw new IOException("Identificador inválido: " + str6);
                                    }
                                    if (length > 2147483647L) {
                                        throw new IOException("Banco grande demais");
                                    }
                                    put32(bArr, i5, length);
                                    fileOutputStream.write(bArr4);
                                    length += bArr4.length;
                                    int i7 = (iIntValue * 20) + 16;
                                    bArr2[i7] = -1;
                                    bArr2[i7 + 1] = -1;
                                    bArr2[i7 + 2] = -1;
                                    bArr2[i7 + 3] = 64;
                                    i++;
                                    file7 = file;
                                    length2 = i4;
                                    strArr = strArr2;
                                    file8 = file13;
                                    file9 = file14;
                                    file11 = file6;
                                    str3 = str7;
                                    map3 = map4;
                                } catch (Throwable th) {
                                    randomAccessFile.close();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream.close();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            file6 = file11;
                        }
                    }
                    file3 = file8;
                    file4 = file9;
                    file5 = file11;
                    map = map3;
                    str = str3;
                    put32(bArr, 0, length);
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            try {
                fileOutputStream.close();
                int i8 = 0;
                while (i8 < strArrSplit.length) {
                    Matcher matcher2 = patternCompile.matcher(strArrSplit[i8]);
                    if (matcher2.find()) {
                        map2 = map;
                        if (map2.containsKey(matcher2.group(1)) && Arrays.asList(NAMES).contains(matcher2.group(1))) {
                            String strReplaceAll = strArrSplit[i8].replaceAll("\\bwidth=\\d+", "width=128").replaceAll("\\bheight=\\d+", "height=128");
                            strArrSplit[i8] = strReplaceAll.matches(".*\\bmipmode=\\d+.*") ? strReplaceAll.replaceAll("\\bmipmode=\\d+", "mipmode=0") : strReplaceAll + " mipmode=0";
                        }
                    } else {
                        map2 = map;
                    }
                    i8++;
                    map = map2;
                }
                StringBuilder sb = new StringBuilder();
                for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                    if (i9 > 0) {
                        sb.append('\n');
                    }
                    sb.append(strArrSplit[i9]);
                }
                write(new File(file5, FILES[1]), bArr);
                write(new File(file5, FILES[2]), sb.toString().getBytes(str));
                write(new File(file5, FILES[3]), bArr2);
                if (!file2.isDirectory() && !file2.mkdirs()) {
                    throw new IOException("Não foi possível criar backup das texturas");
                }
                for (int i10 = 0; i10 < FILES.length; i10++) {
                    String str8 = FILES[i10];
                    File file15 = new File(file2, str8);
                    if (!file15.exists()) {
                        copy(new FileInputStream(new File(file, str8)), new FileOutputStream(file15));
                    }
                    if (!hash(file15).equals(ORIGINAL[i10])) {
                        throw new IOException("Backup incompatível: " + str8);
                    }
                }
                write(file4, new byte[]{1});
                try {
                    String[] strArr3 = FILES;
                    int length3 = strArr3.length;
                    int i11 = 0;
                    boolean z2 = false;
                    while (i11 < length3) {
                        try {
                            String str9 = strArr3[i11];
                            if (!new File(file5, str9).renameTo(new File(file, str9))) {
                                throw new IOException("Não foi possível instalar " + str9);
                            }
                            i11++;
                            z2 = true;
                        } catch (Exception e) {
                            e = e;
                            z = z2;
                            if (z) {
                                restore(file, file2);
                            }
                            file4.delete();
                            throw e;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (String str10 : FILES) {
                        sb2.append(hash(new File(file, str10))).append('\n');
                    }
                    write(file3, sb2.toString().getBytes(str));
                    file4.delete();
                    remove(file5);
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
            } catch (Throwable th6) {
                th = th6;
                file10 = file5;
                remove(file10);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            file10 = file11;
        }
    }

    private static void put32(byte[] bArr, int i, long j) {
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i + i2] = (byte) (j >> (i2 * 8));
        }
    }

    private static byte[] read(File file) throws IOException {
        return read(new FileInputStream(file));
    }

    private static byte[] read(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copy(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    private static void remove(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                remove(file2);
            }
        }
        file.delete();
    }

    private static void restore(File file, File file2) throws Exception {
        for (int i = 0; i < FILES.length; i++) {
            if (!new File(file2, FILES[i]).isFile() || !hash(new File(file2, FILES[i])).equals(ORIGINAL[i])) {
                throw new IOException("Backup indisponível: " + FILES[i]);
            }
        }
        for (String str : FILES) {
            File file3 = new File(file2, str);
            File file4 = new File(file, str + ".imperio_restore");
            copy(new FileInputStream(file3), new FileOutputStream(file4));
            if (!file4.renameTo(new File(file, str))) {
                throw new IOException("Falha ao restaurar " + str);
            }
        }
    }

    private static boolean validateMarker(File file, File file2) {
        try {
            String[] strArrSplit = new String(read(file), Key.STRING_CHARSET_NAME).split("\\n");
            if (strArrSplit.length < FILES.length) {
                return false;
            }
            for (int i = 0; i < FILES.length; i++) {
                if (!hash(new File(file2, FILES[i])).equals(strArrSplit[i])) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void write(File file, byte[] bArr) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.getFD().sync();
        } finally {
            fileOutputStream.close();
        }
    }
}
