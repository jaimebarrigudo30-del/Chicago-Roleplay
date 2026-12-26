package com.imperiocity.tools;

import ch.qos.logback.core.joran.action.Action;
import com.bumptech.glide.load.Key;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.CRC32;

/* loaded from: classes13.dex */
public final class CacheRepair {

    private static final class Entry {
        final long crc;
        final File file;
        final long size;

        Entry(File file, long j, long j2) {
            this.file = file;
            this.size = j;
            this.crc = j2;
        }
    }

    private CacheRepair() {
    }

    public static void ensureSettings(File file) throws IOException {
        int iIndexOf;
        File file2 = new File(file, "SAMP/settings.json");
        if (file2.isFile()) {
            return;
        }
        if (file2.exists()) {
            throw new IOException("Nao foi possivel criar settings.json");
        }
        File file3 = new File(file, "SAMP/settings.ini");
        if (!file3.isFile()) {
            throw new IOException("Falta SAMP/settings.ini no cache");
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file3), Key.STRING_CHARSET_NAME));
        String str = "";
        String str2 = "";
        String strTrim = str2;
        int i = 7777;
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    writeNew(file2, "{\"client\":{\"server\":{\"host\":" + quote(str) + ",\"port\":" + i + "},\"settings\":{\"nick_name\":" + quote(str2) + ",\"fps_limit\":120,\"new_interface\":true,\"fast_connect\":true}}}");
                    return;
                }
                String strTrim2 = line.trim();
                if (strTrim2.startsWith("[") && strTrim2.endsWith("]")) {
                    strTrim = strTrim2.substring(1, strTrim2.length() - 1).trim();
                } else if ("client".equalsIgnoreCase(strTrim) && !strTrim2.startsWith("#") && !strTrim2.startsWith(";") && (iIndexOf = strTrim2.indexOf(61)) >= 0) {
                    String strTrim3 = strTrim2.substring(0, iIndexOf).trim();
                    String strTrim4 = strTrim2.substring(iIndexOf + 1).trim();
                    if (strTrim3.equalsIgnoreCase("host")) {
                        str = strTrim4;
                    } else if (strTrim3.equalsIgnoreCase(Action.NAME_ATTRIBUTE)) {
                        str2 = strTrim4;
                    } else if (strTrim3.equalsIgnoreCase("port")) {
                        try {
                            int i2 = Integer.parseInt(strTrim4);
                            if (i2 > 0 && i2 <= 65535) {
                                i = i2;
                            }
                        } catch (NumberFormatException e) {
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private static String quote(String str) {
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\\' || cCharAt == '\"') {
                sb.append('\\').append(cCharAt);
            } else if (cCharAt < ' ') {
                String hexString = Integer.toHexString(cCharAt);
                sb.append("\\u");
                for (int length = hexString.length(); length < 4; length++) {
                    sb.append('0');
                }
                sb.append(hexString);
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.append('\"').toString();
    }

    public static boolean recover(File file, InputStream inputStream) throws IOException {
        if (file == null || inputStream == null) {
            return false;
        }
        if (new File(file, "SAMP/settings.json").exists()) {
            inputStream.close();
            return false;
        }
        if (!new File(file, "SAMP/settings.ini").isFile()) {
            inputStream.close();
            return false;
        }
        ArrayList arrayList = new ArrayList();
        String str = file.getCanonicalPath() + File.separator;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Key.STRING_CHARSET_NAME));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        if (arrayList.size() < 1) {
                            return false;
                        }
                        byte[] bArr = new byte[131072];
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Entry entry = (Entry) it.next();
                            CRC32 crc32 = new CRC32();
                            try {
                                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(entry.file), 131072);
                                long j = 0;
                                while (true) {
                                    try {
                                        int i = bufferedInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        crc32.update(bArr, 0, i);
                                        j += i;
                                    } finally {
                                    }
                                }
                                bufferedInputStream.close();
                                if (j != entry.size || crc32.getValue() != entry.crc) {
                                    return false;
                                }
                            } catch (IOException e) {
                                return false;
                            }
                        }
                        ensureSettings(file);
                        File file2 = new File(file, ".bc_dados.json");
                        if (!file2.isFile()) {
                            writeNew(file2, "{\"versao\":1,\"arquivos\":[]}");
                        }
                        return true;
                    }
                    String[] strArrSplit = line.split("\\t", -1);
                    if (strArrSplit.length == 3) {
                        File file3 = new File(file, strArrSplit[0]);
                        if (!file3.getCanonicalPath().startsWith(str)) {
                            bufferedReader.close();
                            return false;
                        }
                        long j2 = Long.parseLong(strArrSplit[1]);
                        long j3 = Long.parseLong(strArrSplit[2], 16);
                        if (j2 < 0 || !file3.isFile() || file3.length() != j2) {
                            break;
                        }
                        arrayList.add(new Entry(file3, j2, j3));
                    } else {
                        bufferedReader.close();
                        return false;
                    }
                } finally {
                }
            }
            bufferedReader.close();
            return false;
        } catch (RuntimeException e2) {
            return false;
        }
    }

    private static void writeNew(File file, String str) throws IOException {
        File parentFile = file.getParentFile();
        if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
            throw new IOException("Nao foi possivel criar pasta de configuracao");
        }
        File file2 = new File(parentFile, file.getName() + ".imperio_tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(str.getBytes(Key.STRING_CHARSET_NAME));
            fileOutputStream.flush();
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            if (file.exists()) {
                file2.delete();
            } else {
                if (file2.renameTo(file)) {
                    return;
                }
                file2.delete();
                throw new IOException("Nao foi possivel salvar configuracao");
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
