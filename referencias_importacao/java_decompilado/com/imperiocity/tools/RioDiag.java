package com.imperiocity.tools;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.bumptech.glide.load.Key;
import com.imperiocity.organizador.Resolver;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import org.schabi.newpipe.extractor.stream.Stream;

/* loaded from: classes28.dex */
public final class RioDiag {
    static final String[] ARMAS = {"deagle_aberto_perto.ogg", "deagle_cidade_perto.ogg", "pistola_aberto_perto.ogg", "pistola_cidade_perto.ogg", "tec9_aberto_perto.ogg", "uzi_aberto_perto.ogg", "smg_aberto_perto.ogg", "ak_aberto_perto.ogg", "rifle_aberto_perto.ogg"};
    static volatile boolean feito;

    private RioDiag() {
    }

    private static void copiarAmostra(File file, StringBuilder sb) {
        FileOutputStream fileOutputStream;
        if (file == null) {
            return;
        }
        File file2 = new File(file, "audio/bc_armas/deagle_aberto_perto.ogg");
        if (file2.isFile()) {
            String[] strArr = {"/sdcard/Download", "/storage/emulated/0/Download"};
            for (int i = 0; i < 2; i++) {
                File file3 = new File(strArr[i]);
                if (file3.isDirectory() && file3.canWrite()) {
                    FileInputStream fileInputStream = null;
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(file2);
                        try {
                            fileOutputStream = new FileOutputStream(new File(file3, "diag_deagle.ogg"));
                            try {
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    int i2 = fileInputStream2.read(bArr);
                                    if (i2 <= 0) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, i2);
                                    }
                                }
                                fileOutputStream.flush();
                                sb.append("amostra copiada para ").append(file3.getAbsolutePath()).append("\n");
                                try {
                                    fileInputStream2.close();
                                } catch (Throwable unused) {
                                }
                            } catch (Throwable unused2) {
                                fileInputStream = fileInputStream2;
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (fileOutputStream == null) {
                                    return;
                                }
                                fileOutputStream.close();
                                return;
                            }
                        } catch (Throwable unused4) {
                            fileOutputStream = null;
                        }
                    } catch (Throwable unused5) {
                        fileOutputStream = null;
                    }
                    try {
                        fileOutputStream.close();
                        return;
                    } catch (Throwable unused6) {
                        return;
                    }
                }
            }
        }
    }

    private static void escrever(File file, String str) {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(str.getBytes(Key.STRING_CHARSET_NAME));
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (Throwable unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
        }
    }

    private static void gravar(File file, StringBuilder sb) {
        try {
            String string = sb.toString();
            int i = 0;
            String[] strArr = {"/sdcard/Download", "/storage/emulated/0/Download", "/sdcard"};
            while (true) {
                if (i >= 3) {
                    break;
                }
                File file2 = new File(strArr[i]);
                if (file2.isDirectory() && file2.canWrite()) {
                    escrever(new File(file2, "IMPERIO_DIAG.txt"), string);
                    escrever(new File(file2, "imperio_diag.txt"), string);
                    break;
                }
                i++;
            }
            if (file != null) {
                String strCaminho = Resolver.caminho("imperio_diag.txt");
                escrever(new File(file, Resolver.caminho("IMPERIO_DIAG.txt")), string);
                escrever(new File(file, strCaminho), string);
            }
        } catch (Throwable unused) {
        }
    }

    public static void iniciar(final Context context) {
        if (feito) {
            return;
        }
        feito = true;
        try {
            Thread thread = new Thread(new Runnable() { // from class: com.imperiocity.tools.RioDiag.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        RioDiag.rodar(context);
                    } catch (Throwable unused) {
                    }
                }
            });
            thread.setDaemon(true);
            thread.start();
        } catch (Throwable unused) {
        }
    }

    private static int instalar(Context context, File file) {
        FileOutputStream fileOutputStream;
        int i = 0;
        try {
            String[] list = context.getAssets().list("imperio_rio/armas");
            if (list == null) {
                return 0;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < list.length; i3++) {
                try {
                    if (list[i3].endsWith(".ogg")) {
                        InputStream inputStream = null;
                        try {
                            InputStream inputStreamOpen = context.getAssets().open("imperio_rio/armas/" + list[i3]);
                            try {
                                fileOutputStream = new FileOutputStream(new File(file, list[i3]));
                                try {
                                    byte[] bArr = new byte[65536];
                                    while (true) {
                                        int i4 = inputStreamOpen.read(bArr);
                                        if (i4 <= 0) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, 0, i4);
                                    }
                                    fileOutputStream.flush();
                                    i2++;
                                    if (inputStreamOpen != null) {
                                        try {
                                            inputStreamOpen.close();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                } catch (Throwable unused2) {
                                    inputStream = inputStreamOpen;
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                }
                            } catch (Throwable unused4) {
                                fileOutputStream = null;
                            }
                        } catch (Throwable unused5) {
                            fileOutputStream = null;
                        }
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused6) {
                        }
                    }
                } catch (Throwable unused7) {
                    i = i2;
                    return i;
                }
            }
            return i2;
        } catch (Throwable unused8) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void rodar(Context context) {
        File externalFilesDir;
        StringBuilder sb = new StringBuilder();
        sb.append("=== IMPERIO DIAG 291 ===\napp=");
        sb.append(versao(context)).append("\n");
        try {
            externalFilesDir = context.getExternalFilesDir(null);
        } catch (Throwable unused) {
            externalFilesDir = null;
        }
        sb.append("externo=").append(externalFilesDir == null ? "null" : externalFilesDir.getAbsolutePath()).append("\n");
        try {
            sb.append("interno=").append(context.getFilesDir().getAbsolutePath()).append("\n");
        } catch (Throwable unused2) {
        }
        gravar(externalFilesDir, sb);
        String[] strArr = new String[6];
        strArr[0] = externalFilesDir != null ? externalFilesDir.getAbsolutePath() : null;
        strArr[1] = "/sdcard/Android/data/com.imperio.city/files";
        strArr[2] = "/storage/emulated/0/Android/data/com.imperio.city/files";
        strArr[3] = "/sdcard/SAMP";
        strArr[4] = "/storage/emulated/0/SAMP";
        strArr[5] = "/sdcard";
        for (int i = 0; i < 6; i++) {
            String str = strArr[i];
            if (str != null) {
                File file = new File(str, "audio/bc_armas");
                sb.append("\n[").append(str).append("]\n  audio/bc_armas existe=").append(file.isDirectory());
                if (file.isDirectory()) {
                    String[] list = file.list();
                    sb.append(" arquivos=").append(list == null ? -1 : list.length).append("\n");
                    int i2 = 0;
                    while (true) {
                        String[] strArr2 = ARMAS;
                        if (i2 >= strArr2.length) {
                            break;
                        }
                        File file2 = new File(file, strArr2[i2]);
                        if (file2.isFile()) {
                            sb.append("    ").append(strArr2[i2]).append(Stream.ID_UNKNOWN).append(file2.length()).append(" sha1=").append(sha1(file2)).append("\n");
                        }
                        i2++;
                    }
                } else {
                    sb.append("\n");
                }
                File file3 = new File(str, "audio/SFX/GENRL.osw");
                sb.append("  GENRL.osw existe=").append(file3.isFile()).append(" tam=").append(file3.length()).append("\n");
            }
        }
        gravar(externalFilesDir, sb);
        for (int i3 = 0; i3 < 6; i3++) {
            String str2 = strArr[i3];
            if (str2 != null) {
                File file4 = new File(str2);
                if (file4.isDirectory()) {
                    File file5 = new File(file4, "audio/bc_armas");
                    if (file5.isDirectory()) {
                        sb.append("instalados em ").append(file5.getAbsolutePath()).append(": ").append(instalar(context, file5)).append("\n");
                    }
                }
            }
        }
        copiarAmostra(externalFilesDir, sb);
        gravar(externalFilesDir, sb);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:28:0x0056
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    private static java.lang.String sha1(java.io.File r7) {
        /*
            r0 = 0
            java.lang.String r1 = "SHA-1"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.lang.Throwable -> L48
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L48
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L48
            r7 = 65536(0x10000, float:9.1835E-41)
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L47
        L10:
            int r0 = r2.read(r7)     // Catch: java.lang.Throwable -> L47
            r3 = 0
            if (r0 <= 0) goto L1b
            r1.update(r7, r3, r0)     // Catch: java.lang.Throwable -> L47
            goto L10
        L1b:
            byte[] r7 = r1.digest()     // Catch: java.lang.Throwable -> L47
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L47
            r0.<init>()     // Catch: java.lang.Throwable -> L47
            r1 = 0
        L25:
            int r4 = r7.length     // Catch: java.lang.Throwable -> L47
            if (r1 >= r4) goto L3f
            java.lang.String r4 = "%02x"
            r5 = r7[r1]     // Catch: java.lang.Throwable -> L47
            java.lang.Byte r5 = java.lang.Byte.valueOf(r5)     // Catch: java.lang.Throwable -> L47
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L47
            r6[r3] = r5     // Catch: java.lang.Throwable -> L47
            java.lang.String r4 = java.lang.String.format(r4, r6)     // Catch: java.lang.Throwable -> L47
            r0.append(r4)     // Catch: java.lang.Throwable -> L47
            int r1 = r1 + 1
            goto L25
        L3f:
            java.lang.String r7 = r0.toString()     // Catch: java.lang.Throwable -> L47
            r2.close()     // Catch: java.lang.Throwable -> L46
        L46:
            return r7
        L47:
            r0 = r2
        L48:
            java.lang.String r7 = "erro"
            if (r0 == 0) goto L4f
            r0.close()     // Catch: java.lang.Throwable -> L4f
        L4f:
            return r7
        L50:
            r7 = move-exception
            if (r0 == 0) goto L56
            r0.close()     // Catch: java.lang.Throwable -> L56
        L56:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.imperiocity.tools.RioDiag.sha1(java.io.File):java.lang.String");
    }

    private static String versao(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return packageInfo.versionName + " (" + packageInfo.versionCode + ")";
        } catch (Throwable unused) {
            return "?";
        }
    }
}
