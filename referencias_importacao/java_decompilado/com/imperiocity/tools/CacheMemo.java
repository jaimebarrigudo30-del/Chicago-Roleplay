package com.imperiocity.tools;

import ch.qos.logback.core.FileAppender;
import com.bumptech.glide.load.Key;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;

/* loaded from: classes43.dex */
public final class CacheMemo {
    private static final String NAME = "imperio_extra_verified_v1";
    private static final Charset UTF8 = Charset.forName(Key.STRING_CHARSET_NAME);
    private static File privateDir;

    private CacheMemo() {
    }

    public static synchronized void finish(File file, String[] strArr, long[] jArr, String[] strArr2, String str) {
        if (str != null) {
            if (privateDir != null && str.equals(snapshot(file, strArr, jArr, strArr2))) {
                File fileCreateTempFile = null;
                try {
                } catch (Exception e) {
                    if (fileCreateTempFile != null) {
                    }
                } catch (Throwable th) {
                    if (fileCreateTempFile != null) {
                        fileCreateTempFile.delete();
                    }
                    throw th;
                }
                if (privateDir.isDirectory()) {
                    fileCreateTempFile = File.createTempFile(".imperio_extra_", ".tmp", privateDir);
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        fileOutputStream.write(str.getBytes(UTF8));
                        fileOutputStream.flush();
                        fileOutputStream.getFD().sync();
                        fileOutputStream.close();
                        fileCreateTempFile.renameTo(new File(privateDir, NAME));
                        if (fileCreateTempFile != null) {
                            fileCreateTempFile.delete();
                        }
                    } catch (Throwable th2) {
                        fileOutputStream.close();
                        throw th2;
                    }
                }
            }
        }
    }

    public static synchronized boolean hit(File file, String str) {
        if (file != null) {
            if ("imperio_cache_extra".equals(file.getName()) && str != null && privateDir != null) {
                try {
                    File file2 = new File(privateDir, NAME);
                    if (file2.isFile() && file2.length() <= FileAppender.DEFAULT_BUFFER_SIZE) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        try {
                            byte[] bArr = new byte[1024];
                            do {
                                int i = fileInputStream.read(bArr);
                                if (i == -1) {
                                    fileInputStream.close();
                                    return str.equals(new String(byteArrayOutputStream.toByteArray(), UTF8));
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            } while (byteArrayOutputStream.size() <= 8192);
                            return false;
                        } finally {
                            fileInputStream.close();
                        }
                    }
                    return false;
                } catch (Exception e) {
                    return false;
                }
            }
        }
        return false;
    }

    public static synchronized void init(File file) {
        privateDir = file;
    }

    public static String snapshot(File file, String[] strArr, long[] jArr, String[] strArr2) {
        if (file != null) {
            try {
                if (file.isDirectory() && strArr != null && jArr != null && strArr2 != null && strArr.length != 0 && strArr.length == jArr.length && strArr.length == strArr2.length) {
                    String str = file.getCanonicalPath() + File.separator;
                    StringBuilder sb = new StringBuilder("imperio-extra-memo-v1\n");
                    for (int i = 0; i < strArr.length; i++) {
                        String str2 = strArr[i];
                        String str3 = strArr2[i];
                        if (str2 != null && str3 != null && str2.indexOf(10) < 0 && str3.indexOf(10) < 0) {
                            File file2 = new File(file, str2);
                            if (file2.getCanonicalPath().equals(str + str2) && file2.isFile() && file2.length() == jArr[i] && file2.lastModified() > 0) {
                                sb.append(str2).append('\n').append(jArr[i]).append('\n').append(str3).append('\n').append(file2.lastModified()).append('\n');
                            }
                            return null;
                        }
                        return null;
                    }
                    return sb.toString();
                }
            } catch (Exception e) {
                return null;
            }
        }
        return null;
    }
}
