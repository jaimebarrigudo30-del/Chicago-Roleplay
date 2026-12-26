package com.imperiocity.tools;

import android.content.Context;
import android.util.Log;
import com.downloader.Constants;
import com.imperiocity.organizador.Resolver;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.UByte;
import kotlin.UShort;

/* loaded from: classes31.dex */
public final class PracaPatch {
    static final Entry[] ENTRIES = {new Entry("k20_kit.col", 45056, "SAMPCOL.img", "0aee31964717f00d003b28b090c717eb48140d2c0133b184ef846cdeb796e317", "110244672f9f677bca26b4400ee82ae3d7cc9bb4437c07a613b978f488fd1bde"), new Entry("k20d055_032.dff", 45056, "samp.img", "9ab9450ca4c5e93000726501d99346209d9bdb54e5a05edab19ef5910ab0e311", "720ceebb6ec8d78525a1c6f28e8aedc3e7eb6347a35ad67e49ec6b6dbf110cbf"), new Entry("k20d055_033.dff", 75776, "samp.img", "30d831340c79aaa6bf6d147f4ebd518d1c326432dc5019643fbe030baeaa860e", "cc55b926d6e205a3a79f820a6e3e43c98dfdfa799bf7b83276e763851be5bcbb"), new Entry("k20d055_034.dff", 75776, "samp.img", "a2e0f12c1debcded9f6df4a01635f1f32038e8c65587bb12decaa04bdfbe7710", "7007fe7690b2629360d8063d94dfd988afb02912d234122586a62664f2a385f2"), new Entry("k20d055_035.dff", 163840, "samp.img", "c9f8f5a493cde665dbf664907fe5a59870bf192c71f2567b7d1cf247a8d197bf", "919ca5c435c9583ae84bd64397fd64f03e9bc6d2f0c808535b8674d0576287db"), new Entry("k20d055_036.dff", 61440, "samp.img", "5c827b896b04eb5eacf6ea9f8022c66df9baec4629479efbc4d451f6d7c385a1", "ee030b8d114d2a689e87c19ee1cbc4484866f2e4cde6b92e86e6a9681722b44d"), new Entry("k20d056_032.dff", 231424, "samp.img", "675348f0731333c2dcc356ab1f0f8135f75be563a4b8231480a7f794e184acdd", "f65a44f45d20dd231c148dfa8f1feea4529e81165c5f1487e30d5918455cc54a"), new Entry("k20d056_033.dff", 301056, "samp.img", "9c248c9faa1d8659a6fbc9b468763067a21ba47adee698c809f58f7d873809e2", "cbbaab689dc65b1b8805ecae89ad8f5db401682242fa87d81dd0848dd4ded3f4"), new Entry("k20d056_034.dff", 163840, "samp.img", "3a6fa7532bf143f877be320f6b9e5c66bfb85c9927e76a55ff75e8c198e7ca98", "06af8ab5be023feb4b14a85d73fdae2e20b932042f2eca269acc24b90e3f0ba9"), new Entry("k20d056_035.dff", 280576, "samp.img", "2ccd9741f03f305015b18f8cff344e6de2d2493081d0da32bdfc65c88e765988", "d4f9b84ab709290da6de03cfbc4973c7755fa4dc933ab2cab8907908548d68dd"), new Entry("k20d057_032.dff", 147456, "samp.img", "de08336644db3051b5fa3bfa99015e6a9416d8262a4aad95c49523f91826232e", "1419b8d9c67b310306855df1fd283cab56ba398cf60f2bbe752d78bcab575c3f"), new Entry("k20d057_033.dff", 350208, "samp.img", "bf6b1763142b4c433a2770d28555ca6836bf854f2a74428c1660d3d33616f6da", "ba1ac5df13bcc690f61cf827a179276b91a6a00c9dd93f38e70d12ad1b3e3706"), new Entry("k20d057_034.dff", 184320, "samp.img", "0682fa5d50761054e88063028494312442478963e63afafd1472c73472dbb282", "ec02b787342a8029a422aeb7f54e17ad1e55ba94eb11ee0ced1ee3bf67462bfd"), new Entry("k20d057_035.dff", 251904, "samp.img", "4ceef79e3e13464f2d1a1fe1918faa7c856abad63887ec7cd73fcf1f1d7ddf58", "763d354d18e6a21d5c7533e375e6f1fc8cdf5859eeafce0e126c973bdca64b83"), new Entry("k20d058_031.dff", 55296, "samp.img", "738e6d1e43b349223b575e868dce417bcf6566b41019bb5e09266c58f2afa9b5", "13e1ba989d8a903aefda618ba58e9882e2c2c34b5f33d6db9cee55e8c20a58b5"), new Entry("k20d058_032.dff", 159744, "samp.img", "8468102985cf3d4f38b400bfe2724bee6e9afdd0a4530427a1bf4ecd0177013a", "d0eddc2b8edc874fb93c36fb34a0759a06fd755249f118aaf4bb53a2c1a8a4ea"), new Entry("k20d058_033.dff", 309248, "samp.img", "6fcb94811a410f86d74ee9912cea886300849b3e27e1b97531a4df79bf211fb4", "2712d92b12e4a91b75ada3a8cc96b9782d1b87d26df66c869825dd5f3192a86d"), new Entry("k20d058_034.dff", 237568, "samp.img", "ffd0284c9a823eb6810957070e057ca85bd6c90d3243d385a0066c6ca813d6dc", "a176b4b98967a56fe491bd25f23349809008cad837f9f4813500424ff987785c"), new Entry("k20d058_035.dff", 428032, "samp.img", "b9187860d59595f8ac6a0cd13b9c83c9c0d5b7236e4328aba08ccf5173596bf1", "3b6c33ac17d5a6046df0c6b489711a54b2e0379073872d1e4fbf5561aba68717"), new Entry("k20d058_036.dff", 24576, "samp.img", "01d749fc53b4e9958853ffa96511cd71ee4d453036da86b36950a2a16bc62e74", "2a97b7633a8a34606403bc6eb85a5ea8094c479ef00cf273d6538174b6a3afdd"), new Entry("k20d059_031.dff", 61440, "samp.img", "80cf055450b050a682029837d6160db77608f0589553a72843abc4f615c74e94", "4ce294d764fe0fc6bf3ce5643ca36e9e80b3dd9ad549dcc57f1de5f39cceeb20"), new Entry("k20d059_032.dff", 55296, "samp.img", "9d58db0fc16a1fad59aa6331fa9250d8e7c97e6c7e721d5c095aba41e8d94762", "9d2796c7f9747c828333b441d95bef9c5c4ac052289cf35ca5c3e8ae89fa5fce"), new Entry("k20d059_034.dff", 268288, "samp.img", "0c67075306f3cad8944e758dfc44ad88db500834f16a6386f74850da7402d38f", "898eabc742e59e203ea9ba14cfdf008f686d013dd1be86b8b1388727ea3ac739"), new Entry("k20d059_035.dff", 251904, "samp.img", "bc037792f9da185389d5e0138613f564765d9024d306810f41f6ab6c7c1264b7", "e26d1dbb37577f435f109a7be7b5d48fea8b36193a04cf3b39f4aa19b202653e"), new Entry("k24_avenida.col", 14336, "SAMPCOL.img", "279db39748f4cafb43159cac3302e10e42f9808b216af562ad867c4bdf6775b9", "10022999ee14f932d57331140ac77066e46e0135c3c14788d91fc788420c07f9"), new Entry("k24v055_033.dff", 131072, "samp.img", "f8758758414bd7184fd839d299c6c748473e97ce723fea8812974d90aa016f2b", "38407875b3a3df7844498805c11385a2e7e3b819f10190c962fadd6216194ba3"), new Entry("k24v055_034.dff", 98304, "samp.img", "2afefdd1480f2eb0ae5020776e59b19480650aaddcc90d0d06495d8809fa7f1c", "fda0a04a721d171a2f1626aec2f8814625d020629e1788e17866a32732b179d5"), new Entry("k24v055_035.dff", 223232, "samp.img", "57f1d6a6cefccef8be453fa5dc66d059216acf87aa13df82474783b2a977bdf1", "6a8971bae62e73387e9274e52038f62039d7020cf04549d3f11b57c60c177bd9"), new Entry("k24v055_036.dff", 34816, "samp.img", "5139d1cf9e786c75ecac2dbd82feebf9a73c6b4937f90d89b356fccb42185fcf", "e257cf2fa846095d092d229c5b89f9c7cd2d3d997dde2a09f6084176f667ce64"), new Entry("k24v056_032.dff", 118784, "samp.img", "326b8049ab55330702949e402f7dda5960944db6171ede303f62c0f6bd0582a2", "4b28e54967569981075a977fe2debe217bc6180345297a023d576bbc8ed58c8c"), new Entry("k24v056_033.dff", 210944, "samp.img", "ea79e2b20a9c76fe8599aa50f768893cec19ea8f8bed2f0804fa49b323bb65b0", "0c51f9e87e0f5f06a6f200bce8298791642cf46b2af7c18761cc0cf3beb4a459"), new Entry("k24v056_034.dff", 59392, "samp.img", "6d11c0616f268f2d0b89dda73d9e44bcc3d273ab2c40ebffc3533260e521c243", "024f403b3fac8e7b5ccf1ef29bfd0b9006b59a450754d0fd58ed867934b7472b"), new Entry("k24v056_035.dff", 190464, "samp.img", "50b7c17f330bde83340bee225304755a530f80f5d5cdf83d97357a57c355d2e3", "e71968d7d63c6c4c030fb92d1fa4f230abcf8ffde042492432e64e67761af999"), new Entry("k24v057_032.dff", 34816, "samp.img", "e6fca32fffe33df334d7496eafe4fb6d4b2e7b55c679798a6d8ac5d1e5c57ffc", "5340de4f340761b1445b13ba0971542f4ebd7e5efba2ebfc3db53c3fc309b9af"), new Entry("k24v057_033.dff", 276480, "samp.img", "22139ad0ba12cebc129c4a97d45cb48b9a37cdd0d917157b4458e9a6e2c30e67", "44f211dee39ac0d65543dad722a1bd6704b197993d534a91b4ed363fc3c3b5bf"), new Entry("k24v057_034.dff", 65536, "samp.img", "2a21ffea586de2d6e35d3d771ee5af43caef65e63cec841dfe60370da103abf6", "ecec44f7a9f2624fedfee5823db5190ba70a17158a9caaa7fa26676cf049f232"), new Entry("k24v057_035.dff", 98304, "samp.img", "1394fdfd54f7f0adb3968cc50a728d0f0c80a5be4e8f59f7da99b05a4be794af", "13565fe0a09432d44888750996708a71c318fa609ca076e0995a7f07d797055c"), new Entry("k24v058_032.dff", 63488, "samp.img", "27ff30b602cfcba2cfd89ce43e52c498e139a75ee08f9da214a9dd76672f68fc", "71fd6aa9e4f0047176d2867965312fad30a7f9e957e46bb767b0e66301388426"), new Entry("k24v058_033.dff", 215040, "samp.img", "72e0dcac3090993f07b2da61c2c8f48d586a923c2ba122c72a6cb7506c664495", "cfb7b9bea50deaa586be9e2c9c78b25c74a13f8441207ab14e8318b0bb2c4917"), new Entry("k24v058_034.dff", 247808, "samp.img", "a67c0f7d717ba1db4169c565588923ea3a8aa377eb8a4bf99bca76a5c46daa24", "b178690317f190214f951149b3157b17261518cc0ecd62fc24103ecea9832007"), new Entry("k24v058_035.dff", 247808, "samp.img", "1dcde47adb060f7147863a7f0157d2449b90041539a66ae0849b06e7de080acb", "e3b0f43b838f964cf5a7e0b6630aee79823adaeb83fe74cbee87707d60f3cf41"), new Entry("k24v059_031.dff", 34816, "samp.img", "7e583fc0cdd71db49c5edb6971649ff6f4c99bad5ce8feb9ce26ee35c5b9b263", "c78ecaae24afd1f18ab6932b0e3cb08361823de032108b9d22c4baf99847c82a"), new Entry("k24v059_034.dff", 190464, "samp.img", "cda4e6e9e7c61fce46f62ae2e54817c64fd836baf5c9f5864d751a50378c26b1", "a8fc2974ff1e28640b9e934343f15f0009b1fa4c899efa3260e9518fc3e2a7b3"), new Entry("k24v059_035.dff", 90112, "samp.img", "f90fa6ef24614276dea840ee2508e5ab78006da4bc9f905c81334e0a54001c81", "d8ecf072bf421084f51012dc143bf43e79e5195f002a9df38ff7ab26b0ef0410")};
    static final String URL = "https://www.dropbox.com/scl/fi/socrw9q9p1y0y8dv4q397/cache_avenida_v1.zip?rlkey=i5xlfxyoda3b9dzq2mxlwlw50&dl=1";
    static final long ZIP_LEN = 4944567;
    static final String ZIP_SHA = "de00176df04f40fe7e9a512e4f759a679122bbc285cf38e8664de8ef1df0f256";

    static final class Entry {
        String img;
        String name;
        String newh;
        String oldh;
        int size;

        Entry(String str, int i, String str2, String str3, String str4) {
            this.name = str;
            this.size = i;
            this.img = str2;
            this.oldh = str3;
            this.newh = str4;
        }
    }

    public static void aplicar(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        try {
            change(externalFilesDir, true);
        } catch (Exception e) {
            Log.e("ImperioAvenida", "Nao foi possivel aplicar avenida", e);
            try {
                change(externalFilesDir, false);
            } catch (Exception e2) {
                throw new IllegalStateException("Nao foi possivel recuperar a avenida", e2);
            }
        }
    }

    static File archive(File file) {
        return new File(file, Resolver.caminho("imperio_avenida_v1.zip"));
    }

    public static void baixar(File file) throws Exception {
        if (file == null || !file.isDirectory()) {
            throw new IOException("Pasta do cache indisponivel");
        }
        File fileArchive = archive(file);
        if (valid(fileArchive)) {
            return;
        }
        if (marker(file).exists()) {
            throw new IOException("Arquivo de recuperacao da avenida ausente ou corrompido");
        }
        File file2 = new File(file, Resolver.caminho("imperio_avenida_v1.download"));
        file2.delete();
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(URL).openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(45000);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setRequestProperty(Constants.USER_AGENT, "ImperioCityCache/1.0");
        try {
            if (httpURLConnection.getResponseCode() != 200) {
                throw new IOException("Download da avenida indisponivel");
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[131072];
                    long j = 0;
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            fileOutputStream.flush();
                            fileOutputStream.getFD().sync();
                            fileOutputStream.close();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (!valid(file2)) {
                                throw new IOException("Pacote da avenida invalido");
                            }
                            if (fileArchive.exists() && !fileArchive.delete()) {
                                throw new IOException("Pacote antigo nao pode ser substituido");
                            }
                            if (!file2.renameTo(fileArchive)) {
                                throw new IOException("Falha ao instalar pacote da avenida");
                            }
                            return;
                        }
                        j += i;
                        if (j > ZIP_LEN) {
                            throw new IOException("Pacote excedeu tamanho");
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } finally {
                }
            } catch (Throwable th) {
                if (inputStream == null) {
                    throw th;
                }
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
        } finally {
            httpURLConnection.disconnect();
            file2.delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v2, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    static synchronized void change(File file, boolean z) throws Exception {
        Class<PracaPatch> cls;
        Throwable th;
        Throwable th2;
        Throwable th3;
        ZipFile zipFile;
        byte[] bArrFromZip;
        byte[] bArrFromZip2;
        Map<String, long[]> map;
        ZipFile zipFile2;
        Class<PracaPatch> cls2 = PracaPatch.class;
        synchronized (cls2) {
            if (file != 0) {
                try {
                    File fileMarker = marker(file);
                    if (z || fileMarker.exists()) {
                        File fileArchive = archive(file);
                        try {
                            if (!valid(fileArchive)) {
                                throw new IOException("Pacote da avenida indisponivel para recuperacao");
                            }
                            File file2 = new File((File) file, "texdb/samp.img");
                            File file3 = new File((File) file, "texdb/SAMPCOL.img");
                            if (!file2.isFile() || !file3.isFile()) {
                                Class<PracaPatch> cls3 = cls2;
                                if (fileMarker.exists()) {
                                    throw new IOException("Cache da avenida nao encontrado para recuperacao");
                                }
                                return;
                            }
                            ZipFile zipFile3 = new ZipFile(fileArchive);
                            try {
                                try {
                                    RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                                    try {
                                        try {
                                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file3, "rw");
                                            try {
                                                Map<String, long[]> mapIndex = index(randomAccessFile);
                                                Map<String, long[]> mapIndex2 = index(randomAccessFile2);
                                                long[] jArr = new long[ENTRIES.length];
                                                byte[][] bArr = new byte[ENTRIES.length][];
                                                boolean zExists = fileMarker.exists();
                                                int i = 0;
                                                while (i < ENTRIES.length) {
                                                    Entry entry = ENTRIES[i];
                                                    RandomAccessFile randomAccessFile3 = entry.img.equals("samp.img") ? randomAccessFile : randomAccessFile2;
                                                    long[] jArr2 = (randomAccessFile3 == randomAccessFile ? mapIndex : mapIndex2).get(entry.name);
                                                    if (jArr2 != null) {
                                                        Map<String, long[]> map2 = mapIndex;
                                                        cls = cls2;
                                                        if (jArr2[1] != entry.size) {
                                                            zipFile = zipFile3;
                                                        } else {
                                                            try {
                                                                jArr[i] = jArr2[0];
                                                                bArrFromZip = fromZip(zipFile3, "old/" + entry.name, entry.size, entry.oldh);
                                                                bArrFromZip2 = fromZip(zipFile3, "new/" + entry.name, entry.size, entry.newh);
                                                                map = mapIndex2;
                                                                zipFile2 = zipFile3;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                file = zipFile3;
                                                                th3 = th;
                                                                try {
                                                                    randomAccessFile2.close();
                                                                    throw th3;
                                                                } catch (Throwable th5) {
                                                                    th3.addSuppressed(th5);
                                                                    throw th3;
                                                                }
                                                            }
                                                            try {
                                                                byte[] slot = readSlot(randomAccessFile3, jArr2[0], entry.size);
                                                                if (zExists) {
                                                                    for (int i2 = 0; i2 < slot.length; i2++) {
                                                                        if (slot[i2] != bArrFromZip[i2] && slot[i2] != bArrFromZip2[i2]) {
                                                                            throw new IOException("Modelo alterado por outra versao: " + entry.name);
                                                                        }
                                                                    }
                                                                } else if (!Arrays.equals(slot, bArrFromZip)) {
                                                                    throw new IOException("Cache modificado: " + entry.name);
                                                                }
                                                                if (z) {
                                                                    bArrFromZip = bArrFromZip2;
                                                                }
                                                                bArr[i] = bArrFromZip;
                                                                i++;
                                                                zipFile3 = zipFile2;
                                                                mapIndex2 = map;
                                                                cls2 = cls;
                                                                mapIndex = map2;
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                file = zipFile2;
                                                                th3 = th;
                                                                randomAccessFile2.close();
                                                                throw th3;
                                                            }
                                                        }
                                                    } else {
                                                        cls = cls2;
                                                        zipFile = zipFile3;
                                                    }
                                                    if (zExists) {
                                                        throw new IOException("Modelo da avenida divergente: " + entry.name);
                                                    }
                                                    randomAccessFile2.close();
                                                    randomAccessFile.close();
                                                    zipFile.close();
                                                    return;
                                                }
                                                Class<PracaPatch> cls4 = cls2;
                                                ZipFile zipFile4 = zipFile3;
                                                if (z && !fileMarker.exists()) {
                                                    touch(fileMarker);
                                                }
                                                for (int i3 = 0; i3 < ENTRIES.length; i3++) {
                                                    Entry entry2 = ENTRIES[i3];
                                                    RandomAccessFile randomAccessFile4 = entry2.img.equals("samp.img") ? randomAccessFile : randomAccessFile2;
                                                    if (!Arrays.equals(readSlot(randomAccessFile4, jArr[i3], entry2.size), bArr[i3])) {
                                                        randomAccessFile4.seek(jArr[i3]);
                                                        randomAccessFile4.write(bArr[i3]);
                                                        randomAccessFile4.getFD().sync();
                                                        if (!Arrays.equals(readSlot(randomAccessFile4, jArr[i3], entry2.size), bArr[i3])) {
                                                            throw new IOException("Falha ao gravar " + entry2.name);
                                                        }
                                                    }
                                                }
                                                if (!z && fileMarker.exists() && !fileMarker.delete()) {
                                                    throw new IOException("Falha ao concluir recuperacao");
                                                }
                                                randomAccessFile2.close();
                                                randomAccessFile.close();
                                                zipFile4.close();
                                            } catch (Throwable th7) {
                                                th = th7;
                                                cls = cls2;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            th2 = th;
                                            try {
                                                randomAccessFile.close();
                                                throw th2;
                                            } catch (Throwable th9) {
                                                th2.addSuppressed(th9);
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        cls = cls2;
                                        file = zipFile3;
                                        th2 = th;
                                        randomAccessFile.close();
                                        throw th2;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    th = th;
                                    try {
                                        file.close();
                                        throw th;
                                    } catch (Throwable th12) {
                                        th.addSuppressed(th12);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                cls = cls2;
                                file = zipFile3;
                                th = th;
                                file.close();
                                throw th;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            throw th;
                        }
                    }
                } catch (Throwable th15) {
                    th = th15;
                    cls = cls2;
                }
            }
        }
    }

    public static void desfazer(Context context) {
        try {
            change(context.getExternalFilesDir(null), false);
        } catch (Exception e) {
            Log.e("ImperioAvenida", "Falha ao restaurar cache", e);
            throw new IllegalStateException("Nao foi possivel preservar a avenida antes da troca do mapa", e);
        }
    }

    static byte[] fromZip(ZipFile zipFile, String str, int i, String str2) throws Exception {
        ZipEntry entry = zipFile.getEntry(str);
        if (entry == null || entry.getSize() != i) {
            throw new IOException("Arquivo faltando: " + str);
        }
        byte[] bArr = new byte[i];
        DataInputStream dataInputStream = new DataInputStream(zipFile.getInputStream(entry));
        try {
            dataInputStream.readFully(bArr);
            if (dataInputStream.read() != -1) {
                throw new IOException("Arquivo excedeu limite");
            }
            dataInputStream.close();
            if (str2.equals(hash(bArr))) {
                return bArr;
            }
            throw new IOException("Arquivo invalido: " + str);
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static String hash(byte[] bArr) throws Exception {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            int i = b & UByte.MAX_VALUE;
            sb.append(Character.forDigit(i >> 4, 16)).append(Character.forDigit(i & 15, 16));
        }
        return sb.toString();
    }

    static String hashFile(File file) throws Exception {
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
                int i3 = b & UByte.MAX_VALUE;
                sb.append(Character.forDigit(i3 >> 4, 16)).append(Character.forDigit(i3 & 15, 16));
            }
            return sb.toString();
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static Map<String, long[]> index(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.seek(0L);
        if (randomAccessFile.readInt() != 1447383602) {
            throw new IOException("IMG incompativel");
        }
        int iLe32 = le32(randomAccessFile);
        if (iLe32 < 0 || iLe32 > 50000) {
            throw new IOException("Diretorio IMG invalido");
        }
        HashMap map = new HashMap();
        for (int i = 0; i < iLe32; i++) {
            long jLe32 = le32(randomAccessFile) & 4294967295L;
            int iReverseBytes = Short.reverseBytes(randomAccessFile.readShort()) & UShort.MAX_VALUE;
            randomAccessFile.readShort();
            byte[] bArr = new byte[24];
            randomAccessFile.readFully(bArr);
            int i2 = 0;
            while (i2 < 24 && bArr[i2] != 0) {
                i2++;
            }
            String lowerCase = new String(bArr, 0, i2, "US-ASCII").toLowerCase(Locale.US);
            long j = jLe32 * 2048;
            long j2 = iReverseBytes * 2048;
            if (j < 0 || j + j2 > randomAccessFile.length()) {
                throw new IOException("Entrada IMG invalida");
            }
            if (map.containsKey(lowerCase)) {
                map.put(lowerCase, new long[]{-1, -1});
            } else {
                map.put(lowerCase, new long[]{j, j2});
            }
        }
        return map;
    }

    static int le32(RandomAccessFile randomAccessFile) throws IOException {
        return Integer.reverseBytes(randomAccessFile.readInt());
    }

    static File marker(File file) {
        return new File(file, Resolver.caminho("imperio_avenida_v1.ativo"));
    }

    static byte[] readSlot(RandomAccessFile randomAccessFile, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        randomAccessFile.seek(j);
        randomAccessFile.readFully(bArr);
        return bArr;
    }

    static void touch(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(1);
            fileOutputStream.flush();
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
    }

    static boolean valid(File file) {
        try {
            if (file.isFile() && file.length() == ZIP_LEN) {
                return ZIP_SHA.equals(hashFile(file));
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
