package com.imperiocity.tools;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes37.dex */
public final class RioArmasSpx {
    private static final String[] ANTIGOS_BC_ARMAS = {"ak_aberto_longe.ogg", "ak_aberto_perto.ogg", "ak_cidade_longe.ogg", "ak_cidade_perto.ogg", "ak_interior_longe.ogg", "ak_interior_perto.ogg", "deagle_aberto_longe.ogg", "deagle_aberto_perto.ogg", "deagle_cidade_longe.ogg", "deagle_cidade_perto.ogg", "deagle_interior_longe.ogg", "deagle_interior_perto.ogg", "escopeta_aberto_longe.ogg", "escopeta_aberto_perto.ogg", "escopeta_cidade_longe.ogg", "escopeta_cidade_perto.ogg", "escopeta_interior_longe.ogg", "escopeta_interior_perto.ogg", "m4_aberto_longe.ogg", "m4_aberto_perto.ogg", "m4_cidade_longe.ogg", "m4_cidade_perto.ogg", "m4_interior_longe.ogg", "m4_interior_perto.ogg", "pistola_aberto_longe.ogg", "pistola_aberto_perto.ogg", "pistola_cidade_longe.ogg", "pistola_cidade_perto.ogg", "pistola_interior_longe.ogg", "pistola_interior_perto.ogg", "smg_aberto_longe.ogg", "smg_aberto_perto.ogg", "smg_cidade_longe.ogg", "smg_cidade_perto.ogg", "smg_interior_longe.ogg", "smg_interior_perto.ogg", "sniper_aberto_longe.ogg", "sniper_aberto_perto.ogg", "sniper_cidade_longe.ogg", "sniper_cidade_perto.ogg", "sniper_interior_longe.ogg", "sniper_interior_perto.ogg"};
    private static final String MARKER = "imperio_rio_analogico_v273.ok";
    private static final String TAG = "ICRioSpx";

    private RioArmasSpx() {
    }

    public static synchronized void aplicar(Context context) {
        try {
            ChatBola.iniciar(context);
        } catch (Throwable th) {
        }
    }

    private static void atomicWrite(File file, byte[] bArr) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.isDirectory()) {
            parentFile.mkdirs();
        }
        File file2 = new File(parentFile, file.getName() + ".rio.tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            fileOutputStream.getFD().sync();
            replaceFile(file2, file);
        } finally {
            try {
                fileOutputStream.close();
            } catch (Throwable th) {
            }
        }
    }

    public static void mergeOswAndIdx(File file, File file2, Map<String, byte[]> map, Map<String, byte[]> map2) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(fileInputStream, 131072));
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    try {
                        break;
                    } catch (Throwable th) {
                    }
                } else if (!nextEntry.isDirectory()) {
                    String name = nextEntry.getName();
                    byte[] bArr = map.get(name);
                    if (bArr != null) {
                        linkedHashMap.put(name, bArr);
                    } else if (map2.containsKey(name)) {
                        linkedHashMap.put(name, map2.get(name));
                    } else {
                        linkedHashMap.put(name, readStreamNoClose(zipInputStream));
                    }
                }
            }
            fileInputStream.close();
            ArrayList<String> arrayList = new ArrayList(map2.keySet());
            Collections.sort(arrayList);
            for (String str : arrayList) {
                if (!linkedHashMap.containsKey(str)) {
                    linkedHashMap.put(str, map2.get(str));
                }
            }
            File file3 = new File(file.getParentFile(), file.getName() + ".rio.tmp");
            File file4 = new File(file2.getParentFile(), file2.getName() + ".rio.tmp");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(32768);
            writeLeInt(byteArrayOutputStream, linkedHashMap.size());
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(65536);
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 131072);
                CRC32 crc32 = new CRC32();
                long j = 0;
                int i = 0;
                for (Iterator it = linkedHashMap.entrySet().iterator(); it.hasNext(); it = it) {
                    Map.Entry entry = (Map.Entry) it.next();
                    byte[] bytes = ((String) entry.getKey()).getBytes("US-ASCII");
                    byte[] bArr2 = (byte[]) entry.getValue();
                    crc32.reset();
                    crc32.update(bArr2);
                    long j2 = j;
                    int value = (int) crc32.getValue();
                    int length = bArr2.length;
                    writeLeInt(bufferedOutputStream, 67324752);
                    writeLeShort(bufferedOutputStream, 10);
                    writeLeShort(bufferedOutputStream, 0);
                    writeLeShort(bufferedOutputStream, 0);
                    writeLeShort(bufferedOutputStream, 0);
                    writeLeShort(bufferedOutputStream, 22561);
                    writeLeInt(bufferedOutputStream, value);
                    writeLeInt(bufferedOutputStream, length);
                    writeLeInt(bufferedOutputStream, length);
                    writeLeShort(bufferedOutputStream, bytes.length);
                    writeLeShort(bufferedOutputStream, 0);
                    bufferedOutputStream.write(bytes);
                    long length2 = bytes.length + 30 + j2;
                    bufferedOutputStream.write(bArr2);
                    writeLeInt(byteArrayOutputStream, (int) length2);
                    writeLeInt(byteArrayOutputStream, length);
                    writeLeShort(byteArrayOutputStream, bytes.length);
                    byteArrayOutputStream.write(bytes);
                    writeLeInt(byteArrayOutputStream2, 33639248);
                    writeLeShort(byteArrayOutputStream2, 20);
                    writeLeShort(byteArrayOutputStream2, 10);
                    writeLeShort(byteArrayOutputStream2, 0);
                    writeLeShort(byteArrayOutputStream2, 0);
                    writeLeShort(byteArrayOutputStream2, 0);
                    writeLeShort(byteArrayOutputStream2, 22561);
                    writeLeInt(byteArrayOutputStream2, value);
                    writeLeInt(byteArrayOutputStream2, length);
                    writeLeInt(byteArrayOutputStream2, length);
                    writeLeShort(byteArrayOutputStream2, bytes.length);
                    writeLeShort(byteArrayOutputStream2, 0);
                    writeLeShort(byteArrayOutputStream2, 0);
                    writeLeShort(byteArrayOutputStream2, 0);
                    writeLeShort(byteArrayOutputStream2, 0);
                    writeLeInt(byteArrayOutputStream2, 0);
                    writeLeInt(byteArrayOutputStream2, (int) j2);
                    byteArrayOutputStream2.write(bytes);
                    i++;
                    file3 = file3;
                    file4 = file4;
                    j = length + length2;
                }
                File file5 = file3;
                File file6 = file4;
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                bufferedOutputStream.write(byteArray);
                int length3 = byteArray.length;
                writeLeInt(bufferedOutputStream, 101010256);
                writeLeShort(bufferedOutputStream, 0);
                writeLeShort(bufferedOutputStream, 0);
                writeLeShort(bufferedOutputStream, i);
                writeLeShort(bufferedOutputStream, i);
                writeLeInt(bufferedOutputStream, byteArray.length);
                writeLeInt(bufferedOutputStream, (int) j);
                writeLeShort(bufferedOutputStream, 0);
                bufferedOutputStream.flush();
                fileOutputStream.getFD().sync();
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                }
                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                fileOutputStream = new FileOutputStream(file6);
                try {
                    fileOutputStream.write(byteArray2);
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                    }
                    replaceFile(file5, file);
                    replaceFile(file6, file2);
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    private static byte[] readAll(InputStream inputStream) throws IOException {
        try {
            return readStreamNoClose(inputStream);
        } finally {
            try {
                inputStream.close();
            } catch (Throwable th) {
            }
        }
    }

    private static String readSmallText(File file) {
        try {
            return new String(readAll(new FileInputStream(file)), "US-ASCII").trim();
        } catch (Throwable th) {
            return "";
        }
    }

    private static byte[] readStreamNoClose(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[65536];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    private static void replaceFile(File file, File file2) throws IOException {
        if (file.renameTo(file2)) {
            return;
        }
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return;
        }
        file.delete();
        throw new IOException("Falha ao substituir " + file2.getAbsolutePath());
    }

    private static void writeLeInt(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >>> 8) & 255);
        outputStream.write((i >>> 16) & 255);
        outputStream.write((i >>> 24) & 255);
    }

    private static void writeLeShort(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >>> 8) & 255);
    }
}
