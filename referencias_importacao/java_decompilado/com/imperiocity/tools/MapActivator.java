package com.imperiocity.tools;

import android.app.Activity;
import android.util.Log;
import android.webkit.WebView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.bumptech.glide.load.Key;
import com.imperiocity.cache.MapDigestMemo;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.Locale;
import kotlin.UByte;
import org.json.JSONArray;
import org.json.JSONObject;
import org.schabi.newpipe.extractor.stream.Stream;

/* loaded from: classes3.dex */
public final class MapActivator {
    private static final String BASE_SHA = "ccdee106de3108feac170353f5312f143cca950a";
    private static final long BASE_SIZE = 772268010;
    private static volatile boolean running = false;

    public static boolean estaOcupado() {
        return running;
    }

    public static boolean ignorar(String str) {
        if (!str.startsWith("audio/bc_armas/") && !str.startsWith("SAMP/WEAPON.dat") && !str.startsWith("SAMP/bc_armaskin_ajuste.json") && !str.startsWith("anim/ped.ifp")) {
            return false;
        }
        Log.i("ImperioMapa", "verificacao v3.01: pulando " + str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String read(File file) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[8192];
            do {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    fileInputStream.close();
                    return new String(byteArrayOutputStream.toByteArray(), Key.STRING_CHARSET_NAME);
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } while (byteArrayOutputStream.size() <= 1000000);
            throw new IOException("Lista do mapa muito grande");
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File safe(File file, String str) throws IOException {
        File file2 = new File(file, str);
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath() + File.separator)) {
            return file2;
        }
        throw new IOException("Caminho inválido no mapa");
    }

    private static String sha1(File file) throws Exception {
        int i;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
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
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest.digest()) {
                sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
            }
            return sb.toString();
        } catch (Throwable th) {
            bufferedInputStream.close();
            throw th;
        }
    }

    public static synchronized void start(final Activity activity, final WebView webView) {
        if (running) {
            return;
        }
        if (FastMap.ready(activity)) {
            ui(activity, webView, 1, 100, "Mapa pronto");
            return;
        }
        MapDigestMemo.begin(activity);
        running = true;
        new Thread(new Runnable() { // from class: com.imperiocity.tools.MapActivator.2
            @Override // java.lang.Runnable
            public void run() {
                File externalFilesDir;
                JSONObject jSONObject;
                Iterator<String> it;
                try {
                    externalFilesDir = activity.getExternalFilesDir(null);
                    try {
                        if (externalFilesDir == null) {
                            throw new IOException("Armazenamento indisponível");
                        }
                        Class<?> cls = Class.forName("bc.y7");
                        File file = new File(externalFilesDir, "mapas/.troca.json");
                        if (file.exists()) {
                            MapActivator.ui(activity, webView, 0, 0, "Verificando arquivos do jogo...");
                            cls.getMethod(IntegerTokenConverter.CONVERTER_KEY, File.class).invoke(null, externalFilesDir);
                            if (file.exists()) {
                                throw new IOException("Não foi possível verificar os arquivos do jogo");
                            }
                        }
                        File file2 = new File(externalFilesDir, "mapas/cl1");
                        File file3 = new File(file2, ".marca.json");
                        if (!file3.isFile()) {
                            throw new IOException("Arquivos do jogo não encontrados no cache");
                        }
                        JSONObject jSONObject2 = new JSONObject(MapActivator.read(file3));
                        if (jSONObject2.length() < 100) {
                            throw new IOException("Lista de arquivos do jogo incompleta");
                        }
                        JSONArray jSONArray = new JSONArray();
                        Iterator<String> itKeys = jSONObject2.keys();
                        int length = jSONObject2.length();
                        int i = 0;
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            File fileSafe = MapActivator.safe(file2, next);
                            boolean zIgnorar = MapActivator.ignorar(next);
                            if (!zIgnorar) {
                                if (!fileSafe.isFile()) {
                                    throw new IOException("Falta arquivo do jogo: " + next);
                                }
                                if (!MapActivator.validarHash(next, jSONObject2.getString(next), MapDigestMemo.sha1(fileSafe))) {
                                    throw new IOException("Arquivo do jogo alterado ou incompleto: " + next);
                                }
                            }
                            if ((!zIgnorar || fileSafe.isFile()) && !next.startsWith("_anexo/")) {
                                jSONArray.put(next);
                            }
                            int i2 = i + 1;
                            if (i2 % 6 == 0) {
                                jSONObject = jSONObject2;
                                it = itKeys;
                                MapActivator.ui(activity, webView, 0, Math.min(78, (i2 * 78) / length), "Verificando arquivos do jogo (" + i2 + "/" + length + ")...");
                            } else {
                                jSONObject = jSONObject2;
                                it = itKeys;
                            }
                            jSONObject2 = jSONObject;
                            itKeys = it;
                            i = i2;
                        }
                        File fileSafe2 = MapActivator.safe(file2, "_anexo/anexo_cl1.bin");
                        File fileSafe3 = MapActivator.safe(externalFilesDir, "texdb/txd/txd.etc.dat");
                        if (!fileSafe2.isFile() || fileSafe2.length() != 383329620) {
                            throw new IOException("Arquivos de textura ausentes");
                        }
                        if (!fileSafe3.isFile() || fileSafe3.length() != MapActivator.BASE_SIZE || !MapActivator.BASE_SHA.equals(MapDigestMemo.sha1(fileSafe3))) {
                            throw new IOException("Textura base do cache incompatível");
                        }
                        if (externalFilesDir.getUsableSpace() < 600000000) {
                            throw new IOException("Libere pelo menos 600 MB e tente novamente");
                        }
                        MapActivator.ui(activity, webView, 0, 85, "Verificando arquivos do jogo...");
                        cls.getMethod("h", File.class, String.class, JSONArray.class, File.class, Long.TYPE).invoke(null, externalFilesDir, "cl1", jSONArray, fileSafe2, Long.valueOf(MapActivator.BASE_SIZE));
                        if (!new File(externalFilesDir, "SAMP/gta.dat").isFile() || !fileSafe3.isFile() || fileSafe3.length() != fileSafe2.length() + MapActivator.BASE_SIZE) {
                            throw new IOException("Verificação dos arquivos incompleta");
                        }
                        activity.getClass().getField("g").set(activity, "cl1");
                        FastMap.mark(activity);
                        MapDigestMemo.commit();
                        MapActivator.ui(activity, webView, 1, 100, "Verificando arquivos do jogo...");
                    } catch (Throwable th) {
                        th = th;
                        try {
                            if ((th instanceof InvocationTargetException) && ((InvocationTargetException) th).getCause() != null) {
                                th = ((InvocationTargetException) th).getCause();
                            }
                            Throwable th2 = th;
                            if (externalFilesDir != null) {
                                try {
                                    Class.forName("bc.y7").getMethod(IntegerTokenConverter.CONVERTER_KEY, File.class).invoke(null, externalFilesDir);
                                } catch (Throwable th3) {
                                }
                            }
                            try {
                                activity.getClass().getField("g").set(activity, null);
                            } catch (Throwable th4) {
                            }
                            Log.w("ImperioMapa", "Falha CL1", th2);
                            MapActivator.ui(activity, webView, -1, 0, "Arquivos do jogo: " + (th2.getMessage() == null ? "falha ao preparar" : th2.getMessage()));
                            boolean unused = MapActivator.running = false;
                        } finally {
                            boolean unused2 = MapActivator.running = false;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    externalFilesDir = null;
                }
            }
        }, "imperio-mapa-cl1").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ui(Activity activity, final WebView webView, final int i, final int i2, final String str) {
        activity.runOnUiThread(new Runnable() { // from class: com.imperiocity.tools.MapActivator.1
            @Override // java.lang.Runnable
            public void run() {
                webView.loadUrl("javascript:window.bcImperioMapaStatus&&window.bcImperioMapaStatus(" + i + "," + i2 + ",'" + str.replace("\\", "\\\\").replace("'", "\\'").replace("\n", Stream.ID_UNKNOWN).replace("\r", Stream.ID_UNKNOWN) + "')");
            }
        });
    }

    public static boolean validarHash(String str, String str2, String str3) {
        if (str2.equalsIgnoreCase(str3)) {
            return true;
        }
        if ("texdb/samp.img".equals(str) && "b2f88b51c06c3ddf3f44a2a059ac09987e09b437".equalsIgnoreCase(str2) && ("ff6072f486f64af5093c1f56993f6d46219395df".equalsIgnoreCase(str3) || "d153f89a4768028ed1fc03aa411cb88dd6ee35d8".equalsIgnoreCase(str3))) {
            return true;
        }
        if ("texdb/SAMPCOL.img".equals(str) && "48c463fe45f58de658d4eb2fe9c95a1982db5d4d".equalsIgnoreCase(str2) && "81da83846de800a612006b58a9a6f588850eabf7".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("anim/ped.ifp".equals(str) && "f861058bf53941e5fb34efe96132f81967bae9af".equalsIgnoreCase(str2) && ("008ab173ff7dd1610b7c4b193812ff0662cca8ce".equalsIgnoreCase(str3) || "9fb7be5faaa87d718c4313bbbd5770bf03ff121c".equalsIgnoreCase(str3) || "15912c9facf20abd72f0d309ccfd30c46754eea6".equalsIgnoreCase(str3) || "df99ebdfd66cbc2b6f646c6e3183924658391a9e".equalsIgnoreCase(str3) || "5c9456cf9e31a27a1d8cb5de762f91bcca677839".equalsIgnoreCase(str3) || "6bced1ff41bc6146d7b7e7c154325257fcc667ba".equalsIgnoreCase(str3))) {
            return true;
        }
        if ("SAMP/WEAPON.dat".equals(str) && "0500483c1ab054e496d6132e40a58b2fc6a034d6".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/ak_aberto_longe.ogg".equals(str) && "2ef4eb6e50e627c81b6d3cae794c0ff9a08ffae3".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/ak_aberto_perto.ogg".equals(str) && "f4dedb59df1f25bb48634dac65fc23d41c45f443".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/ak_cidade_longe.ogg".equals(str) && "f638c33c9ff7d5a737dd2ccfeac18353c475a0ce".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/ak_cidade_perto.ogg".equals(str) && "a9b0deac4753a1f903ea14600f405fca9d878f99".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/ak_interior_longe.ogg".equals(str) && "f9acdfd4795da9e10d30be744b9ed201da588b82".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/ak_interior_perto.ogg".equals(str) && "bbe25fe62e93902a0f715517f7ac1ab53a78cefe".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/deagle_aberto_longe.ogg".equals(str) && "83b13e275d0b8dc090bcfa2ffcd46afd678ed61b".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/deagle_aberto_perto.ogg".equals(str) && "76079b8128f6aa9d45ee0f0570387dcb38524f1c".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/deagle_cidade_longe.ogg".equals(str) && "84417221465540b41e50390f86980898bebd4840".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/deagle_cidade_perto.ogg".equals(str) && "83b4abfcb0a55bbf5365bb2cb66479af335f2179".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/deagle_interior_longe.ogg".equals(str) && "3ac4bc2e2c59a5e2f6935a92c7e453909fa2983f".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/deagle_interior_perto.ogg".equals(str) && "9f6d34c2ac830c95a490900df7457e73f36384b5".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/escopeta_aberto_longe.ogg".equals(str) && "6a8ccb41cd31c89be74619723d877f4e464b2f93".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/escopeta_aberto_perto.ogg".equals(str) && "de68028eb7ec6676b6ede4e6dc115ace29e7804b".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/escopeta_cidade_longe.ogg".equals(str) && "3d1fdefee3550c377196013487589c5999b1c161".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/escopeta_cidade_perto.ogg".equals(str) && "1058deee127d298ba70f8f2ffaaf53e902058f58".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/escopeta_interior_longe.ogg".equals(str) && "b9af56dc8ae4040cf10fe508e63502c8d2e738e2".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/escopeta_interior_perto.ogg".equals(str) && "8e31be8c232a8deb7e5966372fcef857edcacd5a".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/m4_aberto_longe.ogg".equals(str) && "f6602ebed797ec6558a4108dc52a981bb96ab7a7".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/m4_aberto_perto.ogg".equals(str) && "2a8f2aaf1c541faa5a7b74118e7a9d198cc6e402".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/m4_cidade_longe.ogg".equals(str) && "5a747d22674e2f4c6f55f7bf72e5dae5e754faf3".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/m4_cidade_perto.ogg".equals(str) && "3abb0f832ed582c235449aa26e57e7ffc0e7b66c".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/m4_interior_longe.ogg".equals(str) && "87bd3a0b203486bdf7f6c19029d8d32097690eb4".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/m4_interior_perto.ogg".equals(str) && "f4bd74357c0c76e3ac5876e1526f8e0f5a39ece2".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/pistola_aberto_longe.ogg".equals(str) && "025bb75371bcc7951df16fe7ea8c4ca170d91a6d".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/pistola_aberto_perto.ogg".equals(str) && "324819e772a419fe628c5a1f3e23da8740bd05a5".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/pistola_cidade_longe.ogg".equals(str) && "eba6341e144833a53858212af5872a2ccbcff474".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/pistola_cidade_perto.ogg".equals(str) && "53b5a1722981ddcc34a8f07889db8d0327a5cf85".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/pistola_interior_longe.ogg".equals(str) && "9a24d21e6ec96351b4669463989251a75ad652df".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/pistola_interior_perto.ogg".equals(str) && "f4bd83e69173022c3306b4bc87adc868521264e9".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/smg_aberto_longe.ogg".equals(str) && "35143ef67c6cf296751d1894b3073aa4ab252a75".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/smg_aberto_perto.ogg".equals(str) && "7575ce98ff79a976353a86ce7f8a439292c17f1d".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/smg_cidade_longe.ogg".equals(str) && "67ec2d8a7d9885a268ed51a7e24cf7dd0ac1c0f9".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/smg_cidade_perto.ogg".equals(str) && "2e6c77b4fb0ad4d0b8751287eec38f9581de7375".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/smg_interior_longe.ogg".equals(str) && "3ec3844334b2354f8eb23e21a7f74160b3632178".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/smg_interior_perto.ogg".equals(str) && "3dc9a0b780064ab978886c942481d9eb97f0882c".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/sniper_aberto_longe.ogg".equals(str) && "1a92f7d6be161624170efd82c1d8713886431341".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/sniper_aberto_perto.ogg".equals(str) && "488fa5528178a6ba91f8fd38a327411a7f9acf53".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/sniper_cidade_longe.ogg".equals(str) && "891677409f5c5df5637cd28eecf44593db8fafa0".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/sniper_cidade_perto.ogg".equals(str) && "5e44d1c3ba63f7cdfcbc5cf1151b7166fe500c45".equalsIgnoreCase(str3)) {
            return true;
        }
        if ("audio/bc_armas/sniper_interior_longe.ogg".equals(str) && "049b529ee850a9468ae373fd5863e573d4fab425".equalsIgnoreCase(str3)) {
            return true;
        }
        return "audio/bc_armas/sniper_interior_perto.ogg".equals(str) && "e75ec8f76be5fdd95d618545747ffacb37375768".equalsIgnoreCase(str3);
    }
}
