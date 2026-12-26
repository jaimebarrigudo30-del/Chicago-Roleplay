package com.imperiocity.tools;

import android.content.Context;
import com.imperiocity.organizador.Resolver;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.Locale;
import kotlin.UByte;

/* loaded from: classes39.dex */
public final class DiagnosticoArquivos {
    private DiagnosticoArquivos() {
    }

    static String estadoTeste(File file) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(file, Resolver.caminho("imperio_rio_tentativa_status")));
            try {
                byte[] bArr = new byte[120];
                int i = fileInputStream.read(bArr);
                String str = i > 0 ? new String(bArr, 0, i, "US-ASCII") : "nenhuma";
                fileInputStream.close();
                return str;
            } finally {
            }
        } catch (Exception e) {
            return "nenhuma";
        }
    }

    static String hash(InputStream inputStream) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
            }
            if (inputStream != null) {
                inputStream.close();
            }
            return hex(messageDigest.digest());
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static String hashFile(File file) {
        try {
            return file.isFile() ? hash(new FileInputStream(file)) : "ausente";
        } catch (Exception e) {
            return "erro_leitura";
        }
    }

    static String hex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
        }
        return sb.toString();
    }

    public static String ler(Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return "Sem acesso a pasta de arquivos do jogo.";
            }
            String strHashFile = hashFile(new File(externalFilesDir, "anim/ped.ifp"));
            String str = strHashFile.equals("90b59817f0d86bb3b9b22d4f75ff959085660253c8b2a8c909939276bf4f0cce") ? "RIO + DANCA" : strHashFile.equals("692e14197d81f11f104329d43e53c487e62d0a965d6b711393231e7950c26037") ? "RIO12 + DANCA" : strHashFile.equals("b0968ea1c5fd1aa5507b7ddd551bab379f69357a8980aab7e3c2109ca04373f5") ? "RIO11 + DANCA" : strHashFile.equals("0fc834c397af97aa4317a4217cd5ab1e88ab233ba74ae31365fa682cfb7ed0c0") ? "DANCA" : strHashFile.equals("ca73278f893d37159e779d77a25a4e900d776495e14048a9865bee85517b3dc3") ? "BASE ORIGINAL" : strHashFile.equals("ausente") ? "AUSENTE" : strHashFile.equals("erro_leitura") ? "ERRO" : "OUTRO " + strHashFile.substring(0, 12);
            String strType = type(hashFile(new File(externalFilesDir, "texdb/samp/samp.txt")), "b95416d962fb28dc4aa82fb46e1573bf93554113e20c133feb7d80255582e5cd", "71fff3c7ef9a22b9d30deca60bf3ba962e72261f125f2210a727faf1ae907b20");
            String strType2 = type(hashFile(new File(externalFilesDir, "texdb/samp/samp.etc.toc")), "532bdcb4b54cf94a22df08c2f49c172bb8069f203f51754741dac4ddfd1abb19", "d679377ed4b83d5c7888da5d0107286b44058842b3e0f25a3333c7f6cf51cd27");
            String strType3 = type(hashFile(new File(externalFilesDir, "texdb/samp/samp.etc.dat")), "9112692dfa98d5d452cb7eb7f721945de111d7c8b22eacc28332baea1efbe3d1", "530c576be7c5791ab4d7d5191df4a01eea85903df6a6b1ac8c9d8d48eb337a07");
            String[] strArr = {"model.bin", "model_old.bin", "samp_new.dat", "samp_new.toc", "samp_new.txt"};
            int i = 0;
            for (int i2 = 0; i2 < 5; i2++) {
                if (new File(externalFilesDir, "imperio_cache_extra/imperio_admin282_v2/" + strArr[i2]).isFile()) {
                    i++;
                }
            }
            return "DIAGNOSTICO IMPERIO 1\nPED: " + str + "\nPacote danca: " + (new File(externalFilesDir, "imperio_cache_extra/imperio_danca/ped.ifp").isFile() ? "SIM" : "NAO") + "\nDanca pendente/desativada: " + marker(externalFilesDir, Resolver.caminho("imperio_danca_teste_em_andamento")) + " / " + marker(externalFilesDir, Resolver.caminho("imperio_danca_desativada")) + "\nRio pendente/desativado: " + marker(externalFilesDir, Resolver.caminho("imperio_rio_movimento_testando")) + " / " + marker(externalFilesDir, Resolver.caminho("imperio_rio_movimento_desativado")) + "\nTeste Rio: " + estadoTeste(externalFilesDir) + "\nSkin 282 modelo: " + slot(new File(externalFilesDir, "texdb/samp.img")) + "\nSkin TXT / TOC / DAT:\n" + strType + " / " + strType2 + " / " + strType3 + "\nPacote skin: " + i + "/5 arquivos\nSkin pendente/desativada: " + marker(externalFilesDir, Resolver.caminho("imperio_admin282_v2_testando")) + " / " + marker(externalFilesDir, Resolver.caminho("imperio_admin282_v2_desativada")) + "\nBackup skin e danca: " + marker(externalFilesDir, "imperio_admin282_v2_backup") + " / " + marker(externalFilesDir, Resolver.caminho("imperio_ped_antes_danca.ifp"));
        } catch (Throwable th) {
            return "Diagnostico incompleto: " + th.getClass().getSimpleName();
        }
    }

    static String marker(File file, String str) {
        return new File(file, str).exists() ? "SIM" : "nao";
    }

    static String slot(File file) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                if (randomAccessFile.length() < 61589504) {
                    randomAccessFile.close();
                    return "IMG_AUSENTE";
                }
                randomAccessFile.seek(49896L);
                byte[] bArr = new byte[32];
                randomAccessFile.readFully(bArr);
                if (!hex(bArr).equals("b3740000c60000006263735f647562726f76736b2e6466660000000000000000")) {
                    randomAccessFile.close();
                    return "INDICE_DIFERENTE";
                }
                randomAccessFile.seek(61184000L);
                byte[] bArr2 = new byte[405504];
                randomAccessFile.readFully(bArr2);
                String strType = type(hex(MessageDigest.getInstance("SHA-256").digest(bArr2)), "fcaca3dc6069bfd3a5f9c4744a866b371a6e3bd172496368aebcda047328bb33", "9a5a37f6e63d6b3acf4a5f15ee27a4a2fad56582cc0002e1e988c484fc597fb4");
                randomAccessFile.close();
                return strType;
            } finally {
            }
        } catch (Exception e) {
            return "ERRO_IMG";
        }
    }

    static String type(String str, String str2, String str3) {
        return str.equals(str2) ? "BASE" : str.equals(str3) ? "INSTALADO" : (str.equals("ausente") || str.equals("erro_leitura")) ? str : "DIFERENTE(" + str.substring(0, Math.min(12, str.length())) + ")";
    }
}
