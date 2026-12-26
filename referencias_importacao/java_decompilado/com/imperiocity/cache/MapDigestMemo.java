package com.imperiocity.cache;

import android.app.Activity;
import android.util.Log;
import ch.qos.logback.core.util.FileSize;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes48.dex */
public final class MapDigestMemo {
    private static final String FILE = "imperio_cl1_hashes_v2";
    private static final int MAGIC = 1229147442;
    private static final int MAX = 2048;
    private static long begunGeneration;
    private static long generation;
    private static File privateDir;
    private static File root;
    private static File rootAlias;
    private static Map<String, Row> saved = new HashMap();
    private static Map<String, Row> used = new LinkedHashMap();

    static final class Row {
        final String hash;
        final long size;
        final long time;

        Row(long j, long j2, String str) {
            this.size = j;
            this.time = j2;
            this.hash = str;
        }
    }

    private MapDigestMemo() {
    }

    public static synchronized void begin(Activity activity) {
        File externalFilesDir;
        File filesDir;
        saved.clear();
        used.clear();
        root = null;
        rootAlias = null;
        privateDir = null;
        begunGeneration = generation;
        try {
            externalFilesDir = activity.getExternalFilesDir(null);
            filesDir = activity.getFilesDir();
        } catch (Exception e) {
            saved.clear();
            Log.w("ICMapaMemo", "Memo indisponivel; verifica normalmente", e);
        }
        if (externalFilesDir != null && filesDir != null && externalFilesDir.isDirectory() && filesDir.isDirectory()) {
            root = externalFilesDir.getCanonicalFile();
            rootAlias = externalFilesDir.getAbsoluteFile();
            privateDir = filesDir.getCanonicalFile();
            File file = new File(privateDir, FILE);
            if (file.isFile() && file.length() <= FileSize.MB_COEFFICIENT) {
                DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file)));
                try {
                    if (dataInputStream.readInt() == MAGIC && dataInputStream.readUTF().equals(root.getPath())) {
                        int i = dataInputStream.readInt();
                        if (i >= 0 && i <= 2048) {
                            HashMap map = new HashMap();
                            for (int i2 = 0; i2 < i; i2++) {
                                String utf = dataInputStream.readUTF();
                                long j = dataInputStream.readLong();
                                long j2 = dataInputStream.readLong();
                                String utf2 = dataInputStream.readUTF();
                                if (!utf.startsWith(root.getPath() + File.separator) || utf.length() > 4096 || j < 0 || j2 <= 0 || !utf2.matches("[0-9a-f]{40}") || map.put(utf, new Row(j, j2, utf2)) != null) {
                                    dataInputStream.close();
                                    return;
                                }
                            }
                            if (dataInputStream.read() != -1) {
                                dataInputStream.close();
                                return;
                            } else {
                                saved = map;
                                dataInputStream.close();
                                return;
                            }
                        }
                        dataInputStream.close();
                        return;
                    }
                    dataInputStream.close();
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
    }

    public static synchronized void commit() {
        FileOutputStream fileOutputStream;
        if (root == null || privateDir == null || begunGeneration != generation || used.isEmpty() || used.size() > 2048) {
            return;
        }
        File fileCreateTempFile = null;
        try {
            try {
                fileCreateTempFile = File.createTempFile(".ic_cl1_hash_", ".tmp", privateDir);
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
            } finally {
                if (0 != 0 && fileCreateTempFile.exists()) {
                    fileCreateTempFile.delete();
                }
            }
        } catch (Exception e) {
            Log.w("ICMapaMemo", "Memo nao salvo; proxima verificacao sera integral", e);
            if (0 != 0 && fileCreateTempFile.exists()) {
            }
        }
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(fileOutputStream));
            try {
                dataOutputStream.writeInt(MAGIC);
                dataOutputStream.writeUTF(root.getPath());
                dataOutputStream.writeInt(used.size());
                for (Map.Entry<String, Row> entry : used.entrySet()) {
                    Row value = entry.getValue();
                    dataOutputStream.writeUTF(entry.getKey());
                    dataOutputStream.writeLong(value.size);
                    dataOutputStream.writeLong(value.time);
                    dataOutputStream.writeUTF(value.hash);
                }
                dataOutputStream.flush();
                fileOutputStream.getFD().sync();
                dataOutputStream.close();
                fileOutputStream.close();
                if (!fileCreateTempFile.renameTo(new File(privateDir, FILE))) {
                    throw new IOException("Nao foi possivel salvar memo");
                }
            } finally {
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

    public static synchronized void invalidate(Activity activity) {
        generation++;
        saved.clear();
        used.clear();
        root = null;
        rootAlias = null;
        privateDir = null;
        File file = new File(activity.getFilesDir(), FILE);
        if (file.exists() && !file.delete()) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, false);
                try {
                    fileOutputStream.write(0);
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
            } catch (Exception e) {
                throw new IllegalStateException("Nao foi possivel invalidar verificacao antiga", e);
            }
        }
    }

    public static synchronized String sha1(File file) throws Exception {
        int i;
        Row row;
        long length = file.length();
        long jLastModified = file.lastModified();
        String path = null;
        try {
            File canonicalFile = file.getCanonicalFile();
            String absolutePath = file.getAbsolutePath();
            String str = rootAlias == null ? "" : rootAlias.getPath() + File.separator;
            if (root != null && rootAlias != null && absolutePath.startsWith(str) && canonicalFile.isFile() && jLastModified > 0) {
                if (new File(root, absolutePath.substring(str.length())).getAbsolutePath().equals(canonicalFile.getPath())) {
                    path = canonicalFile.getPath();
                }
            }
        } catch (IOException e) {
        }
        String str2 = path;
        if (str2 != null && (row = saved.get(str2)) != null && row.size == length && row.time == jLastModified) {
            used.put(str2, row);
            return row.hash;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 131072);
        try {
            byte[] bArr = new byte[131072];
            while (true) {
                int i2 = bufferedInputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            bufferedInputStream.close();
            if (!file.isFile() || file.length() != length || file.lastModified() != jLastModified) {
                throw new IOException("Arquivo alterado durante verificacao: " + file.getName());
            }
            StringBuilder sb = new StringBuilder(40);
            for (byte b : messageDigest.digest()) {
                sb.append(Character.forDigit((b >>> 4) & 15, 16)).append(Character.forDigit(b & 15, 16));
            }
            String string = sb.toString();
            if (str2 != null && used.size() < 2048) {
                used.put(str2, new Row(length, jLastModified, string));
            }
            return string;
        } finally {
        }
    }
}
