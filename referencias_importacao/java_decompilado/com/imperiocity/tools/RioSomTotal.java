package com.imperiocity.tools;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.imperiocity.organizador.Resolver;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipFile;

/* loaded from: classes41.dex */
public final class RioSomTotal {
    private static final String ASSET_ARMAS = "imperio_rio/armas";
    private static final String ASSET_IDX = "imperio_rio/genrl_rio.osw.idx";
    private static final String ASSET_OSW = "imperio_rio/genrl_rio.osw";
    private static final String ASSET_WEAPON = "imperio_rio/weapon.dat";
    private static final String MARCA_ARMAS = "imperio_armas_x12.tx";
    private static final String MARCA_OSW = "imperio_som_v9.ok";
    private static final String TAG = "ICRioSomTotal";
    private static final long TAM_IDX = 20868;
    private static final long TAM_OSW = 10853586;

    private RioSomTotal() {
    }

    public static synchronized void aplicar(Context context) {
        File externalFilesDir;
        if (context == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.i(TAG, "=== ICRioSomTotal v2.87 (build 299) ===");
        try {
            externalFilesDir = context.getExternalFilesDir(null);
        } catch (Throwable th) {
            sb.append("ERRO: ").append(Log.getStackTraceString(th)).append('\n');
            Log.e(TAG, "falha", th);
        }
        if (externalFilesDir == null) {
            sb.append("sem diretorio externo\n");
            gravar(context, sb.toString());
            return;
        }
        sb.append("raiz=").append(externalFilesDir.getAbsolutePath()).append('\n');
        instalarBanco(context, externalFilesDir, sb);
        instalarArmas(context, externalFilesDir, sb);
        instalarWeaponDat(context, externalFilesDir, sb);
        limparAjusteSkin(externalFilesDir, sb);
        sb.append("anim/ped.ifp=").append(new File(externalFilesDir, "anim/ped.ifp").length()).append('\n');
        sb.append("build=2.87 (299)\n");
        sb.append("tempo_ms=").append(System.currentTimeMillis() - jCurrentTimeMillis).append('\n');
        String string = sb.toString();
        for (String str : string.split("\n")) {
            if (str.length() > 0) {
                Log.i(TAG, str);
            }
        }
        gravar(context, string);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:16:0x0028
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private static void copiar(java.io.File r3, java.io.File r4) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L30
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L30
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L2c
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L2c
            r4 = 65536(0x10000, float:9.1835E-41)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L2a
        L11:
            int r0 = r1.read(r4)     // Catch: java.lang.Throwable -> L2a
            if (r0 <= 0) goto L1c
            r2 = 0
            r3.write(r4, r2, r0)     // Catch: java.lang.Throwable -> L2a
            goto L11
        L1c:
            r3.flush()     // Catch: java.lang.Throwable -> L2a
            r1.close()     // Catch: java.lang.Throwable -> L23
            goto L24
        L23:
            r4 = move-exception
        L24:
            r3.close()     // Catch: java.lang.Throwable -> L28
            goto L45
        L28:
            r3 = move-exception
            goto L45
        L2a:
            r4 = move-exception
            goto L2e
        L2c:
            r4 = move-exception
            r3 = r0
        L2e:
            r0 = r1
            goto L32
        L30:
            r4 = move-exception
            r3 = r0
        L32:
            java.lang.String r1 = "ICRioSomTotal"
            java.lang.String r2 = "copiar"
            android.util.Log.e(r1, r2, r4)     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L40
            r0.close()     // Catch: java.lang.Throwable -> L3f
            goto L40
        L3f:
            r4 = move-exception
        L40:
            if (r3 == 0) goto L45
            r3.close()     // Catch: java.lang.Throwable -> L28
        L45:
            return
        L46:
            r4 = move-exception
            if (r0 == 0) goto L4e
            r0.close()     // Catch: java.lang.Throwable -> L4d
            goto L4e
        L4d:
            r0 = move-exception
        L4e:
            if (r3 == 0) goto L55
            r3.close()     // Catch: java.lang.Throwable -> L54
            goto L55
        L54:
            r3 = move-exception
        L55:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.imperiocity.tools.RioSomTotal.copiar(java.io.File, java.io.File):void");
    }

    private static void copiarAsset(Context context, String str, File file) throws Exception {
        FileOutputStream fileOutputStream;
        File file2 = new File(file.getParentFile(), file.getName() + ".imperio.tmp");
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    if (file.exists()) {
                        file.delete();
                    }
                    if (!file2.renameTo(file)) {
                        copiar(file2, file);
                        file2.delete();
                    }
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (Throwable th) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpen;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th3) {
                        }
                    }
                    if (fileOutputStream == null) {
                        throw th;
                    }
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (Throwable th4) {
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
        }
    }

    private static void gravar(Context context, String str) {
        byte[] bytes;
        FileOutputStream fileOutputStream;
        File file;
        String strCaminho = Resolver.caminho("diagnostico_imperio.txt");
        try {
            bytes = str.getBytes(Key.STRING_CHARSET_NAME);
        } catch (Throwable th) {
            bytes = str.getBytes();
        }
        try {
            file = new File(context.getExternalFilesDir(null), strCaminho);
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th2) {
            Log.e(TAG, "relatorio (files)", th2);
        }
        try {
            fileOutputStream.write(bytes);
            fileOutputStream.flush();
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            Log.i(TAG, "relatorio: " + file.getAbsolutePath());
            try {
                File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                if (externalStoragePublicDirectory != null) {
                    if (externalStoragePublicDirectory.isDirectory() || externalStoragePublicDirectory.mkdirs()) {
                        fileOutputStream = new FileOutputStream(new File(externalStoragePublicDirectory, strCaminho));
                        try {
                            fileOutputStream.write(bytes);
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } finally {
                        }
                    }
                }
            } catch (Throwable th3) {
                Log.e(TAG, "relatorio (downloads)", th3);
            }
        } finally {
        }
    }

    private static void gravarTexto(File file, String str) {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(str.getBytes("US-ASCII"));
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        Log.e(TAG, "gravarTexto", th);
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th2) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void instalarArmas(Context context, File file, StringBuilder sb) {
        int i;
        boolean z;
        File file2 = new File(file, "audio/bc_armas");
        File file3 = new File(file, Resolver.caminho(MARCA_ARMAS));
        try {
            String[] list = context.getAssets().list(ASSET_ARMAS);
            if (list == null || list.length == 0) {
                sb.append("ERRO: assets vazios ").append(ASSET_ARMAS).append('\n');
                return;
            }
            File[] fileArrListFiles = file2.listFiles();
            int i2 = 0;
            if (fileArrListFiles != null) {
                i = 0;
                for (File file4 : fileArrListFiles) {
                    if (file4.isFile() && file4.getName().endsWith(".ogg")) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            sb.append("bc_armas_antes=").append(i).append(" assets=").append(list.length).append('\n');
            HashMap map = new HashMap();
            if (file3.isFile()) {
                BufferedReader bufferedReader = null;
                try {
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file3), "US-ASCII"));
                        while (true) {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                }
                                int iLastIndexOf = line.lastIndexOf(58);
                                if (iLastIndexOf > 0) {
                                    try {
                                        map.put(line.substring(0, iLastIndexOf), Long.valueOf(Long.parseLong(line.substring(iLastIndexOf + 1))));
                                    } catch (Throwable th) {
                                    }
                                }
                            } catch (Throwable th2) {
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                z = !map.isEmpty();
                                if (z) {
                                }
                                if (!z) {
                                }
                            }
                        }
                        bufferedReader2.close();
                    } catch (Throwable th3) {
                    }
                } catch (Throwable th4) {
                }
            }
            z = !map.isEmpty();
            if (z) {
                for (Map.Entry entry : map.entrySet()) {
                    File file5 = new File(file2, (String) entry.getKey());
                    if (!file5.isFile() || file5.length() != ((Long) entry.getValue()).longValue()) {
                        z = false;
                        break;
                    }
                }
            }
            if (!z) {
                sb.append("armas_do_rio_ja_instaladas=").append(map.size()).append('\n');
                return;
            }
            if (!file2.isDirectory() && !file2.mkdirs()) {
                sb.append("ERRO: nao consegui criar ").append(file2).append('\n');
                return;
            }
            ArrayList<String> arrayList = new ArrayList();
            for (String str : list) {
                if (str.endsWith(".ogg")) {
                    arrayList.add(str);
                }
            }
            if (fileArrListFiles != null) {
                for (File file6 : fileArrListFiles) {
                    String name = file6.getName();
                    if (name.endsWith(".ogg") && !arrayList.contains(name)) {
                        file6.delete();
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : arrayList) {
                File file7 = new File(file2, str2);
                try {
                    try {
                        copiarAsset(context, "imperio_rio/armas/" + str2, file7);
                        sb2.append(str2).append(':').append(file7.length()).append('\n');
                        i2++;
                    } catch (Throwable th5) {
                        th = th5;
                        sb.append("ERRO copiar ").append(str2).append(": ").append(th).append('\n');
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
            gravarTexto(file3, sb2.toString());
            sb.append("armas_copiadas=").append(i2).append('\n');
        } catch (Throwable th7) {
            sb.append("ERRO listar armas: ").append(th7).append('\n');
        }
    }

    private static void instalarBanco(Context context, File file, StringBuilder sb) {
        ZipFile zipFile;
        Object th;
        File file2 = new File(file, "audio/SFX");
        File file3 = new File(file2, "GENRL.osw");
        File file4 = new File(file2, "GENRL.osw.idx");
        sb.append("GENRL.osw=").append(file3.isFile() ? file3.length() : -1L).append('\n');
        sb.append("GENRL.osw.idx=").append(file4.isFile() ? file4.length() : -1L).append('\n');
        if (!((file3.isFile() && file3.length() == 1 && file4.isFile() && file4.length() == TAM_IDX) ? false : true)) {
            sb.append("banco_do_rio_ja_instalado\n");
        } else {
            if (!file2.isDirectory() && !file2.mkdirs()) {
                sb.append("ERRO: nao consegui criar ").append(file2).append('\n');
                return;
            }
            try {
                copiarAsset(context, ASSET_OSW, file3);
                copiarAsset(context, ASSET_IDX, file4);
                sb.append("banco_instalado osw=").append(file3.length()).append(" idx=").append(file4.length()).append('\n');
                gravarTexto(new File(file, Resolver.caminho(MARCA_OSW)), file3.length() + ":" + file4.length());
            } catch (Throwable th2) {
                sb.append("ERRO copiar banco: ").append(th2).append('\n');
                return;
            }
        }
        try {
            try {
                zipFile = new ZipFile(file3);
                try {
                    sb.append("amostras=").append(zipFile.size()).append('\n');
                    sb.append("tem_wav_rio=").append(zipFile.getEntry("Bank_137/sound_004.wav") != null).append('\n');
                    sb.append("tem_mp3_antigo=").append(zipFile.getEntry("Bank_137/sound_004.mp3") != null).append('\n');
                    zipFile.close();
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        sb.append("ERRO abrir banco: ").append(th).append('\n');
                        if (zipFile != null) {
                            zipFile.close();
                        }
                    } catch (Throwable th4) {
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (Throwable th5) {
                            }
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
            }
        } catch (Throwable th7) {
            zipFile = null;
            th = th7;
        }
    }

    private static void instalarWeaponDat(Context context, File file, StringBuilder sb) {
        File file2 = new File(file, "SAMP/weapon.dat");
        File file3 = new File(file, "data/weapon.dat");
        try {
            InputStream inputStreamOpen = context.getAssets().open(ASSET_WEAPON);
            try {
                byte[] bArr = new byte[65536];
                long j = 0;
                while (true) {
                    int i = inputStreamOpen.read(bArr);
                    if (i <= 0) {
                        break;
                    } else {
                        j += i;
                    }
                }
                sb.append("weapon.dat_asset=").append(j).append('\n');
                if (file2.isFile() && file2.length() == j && file3.isFile() && file3.length() == j) {
                    sb.append("weapon.dat_ok\n");
                    return;
                }
                try {
                    if (!file2.getParentFile().isDirectory()) {
                        file2.getParentFile().mkdirs();
                    }
                    copiarAsset(context, ASSET_WEAPON, file2);
                    copiarAsset(context, ASSET_WEAPON, file3);
                    sb.append("weapon.dat_instalado=").append(file2.length()).append('/').append(file3.length()).append('\n');
                } catch (Throwable th) {
                    sb.append("ERRO copiar weapon.dat: ").append(th).append('\n');
                }
            } finally {
                inputStreamOpen.close();
            }
        } catch (Throwable th2) {
            sb.append("ERRO tamanho weapon.dat: ").append(th2).append('\n');
        }
    }

    private static void limparAjusteSkin(File file, StringBuilder sb) {
        File file2 = new File(file, "SAMP/bc_armaskin_ajuste.json");
        sb.append("bc_armaskin_ajuste=").append(file2.isFile() ? file2.length() : -1L).append('\n');
        if (file2.isFile()) {
            File file3 = new File(file, "SAMP/bc_armaskin_ajuste.imperio-off.json");
            if (!file3.isFile()) {
                copiar(file2, file3);
            }
            sb.append("bc_armaskin_ajuste_removido=").append(file2.delete()).append('\n');
        }
    }
}
