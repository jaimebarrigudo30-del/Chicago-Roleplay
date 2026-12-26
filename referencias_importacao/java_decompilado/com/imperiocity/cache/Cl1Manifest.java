package com.imperiocity.cache;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes49.dex */
public final class Cl1Manifest {
    private static final String MANIFEST_HASH = "cbbcf536730db18254a8165c18d095249b2530ba751cfe34ac1e091f15905d29";

    private Cl1Manifest() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
    
        r3 = r1.toByteArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        r2.close();
        r1 = java.security.MessageDigest.getInstance("SHA-256");
        r2 = new java.lang.StringBuilder(64);
        r1 = r1.digest(r3);
        r4 = r1.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        if (r5 >= r4) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007d, code lost:
    
        r6 = r1[r5];
        r2.append(java.lang.Character.forDigit((r6 >>> 4) & 15, 16)).append(java.lang.Character.forDigit(r6 & 15, 16));
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a3, code lost:
    
        if (com.imperiocity.cache.Cl1Manifest.MANIFEST_HASH.equals(r2.toString()) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a5, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        r1 = new org.json.JSONObject(new java.lang.String(r3, com.bumptech.glide.load.Key.STRING_CHARSET_NAME));
        r2 = new java.util.HashSet();
        r3 = new java.util.HashSet();
        r1 = r1.keys();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c4, code lost:
    
        if (r1.hasNext() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c6, code lost:
    
        r4 = r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d2, code lost:
    
        if (r4.startsWith("_anexo/") == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d9, code lost:
    
        if (r4.length() == 0) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e1, code lost:
    
        if (r4.startsWith("/") != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e9, code lost:
    
        if (r4.indexOf(92) < 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0114, code lost:
    
        if (new java.io.File(r9, r4).getCanonicalFile().getPath().startsWith(r9.getPath() + java.io.File.separator) != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0116, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0117, code lost:
    
        r2.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011e, code lost:
    
        if (optional(r4) != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0120, code lost:
    
        r3.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0124, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012b, code lost:
    
        if (r3.size() != 298) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0133, code lost:
    
        if (r3.contains("SAMP/gta.dat") != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0136, code lost:
    
        r1 = new java.util.HashSet();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0140, code lost:
    
        if (r4 >= r10.length()) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0142, code lost:
    
        r5 = r10.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0148, code lost:
    
        if ((r5 instanceof java.lang.String) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x014a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014b, code lost:
    
        r5 = (java.lang.String) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0151, code lost:
    
        if (r2.contains(r5) == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0157, code lost:
    
        if (r1.add(r5) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015a, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0162, code lost:
    
        if (r1.containsAll(r3) != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0164, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0165, code lost:
    
        r10 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x016d, code lost:
    
        if (r10.hasNext() == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x017e, code lost:
    
        if (new java.io.File(r9, (java.lang.String) r10.next()).isFile() != false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0180, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0181, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0183, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean matches(File file, JSONArray jSONArray) throws JSONException, NoSuchAlgorithmException, IOException {
        if (file != null && jSONArray != null) {
            try {
                if (jSONArray.length() <= 1000) {
                    File canonicalFile = file.getCanonicalFile();
                    File file2 = new File(canonicalFile, "mapas/cl1/.marca.json");
                    if (file2.isFile() && file2.length() <= 1000000 && file2.length() >= 1) {
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[8192];
                                int i = 0;
                                while (true) {
                                    int i2 = fileInputStream.read(bArr);
                                    if (i2 == -1) {
                                        break;
                                    }
                                    i += i2;
                                    if (i > 1000000) {
                                        byteArrayOutputStream.close();
                                        fileInputStream.close();
                                        return false;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i2);
                                }
                            } finally {
                            }
                        } finally {
                        }
                    }
                    return false;
                }
            } catch (Exception e) {
                return false;
            }
        }
        return false;
    }

    private static boolean optional(String str) {
        return str.startsWith("audio/bc_armas/") || str.startsWith("SAMP/WEAPON.dat") || str.startsWith("SAMP/bc_armaskin_ajuste.json") || str.startsWith("anim/ped.ifp");
    }
}
