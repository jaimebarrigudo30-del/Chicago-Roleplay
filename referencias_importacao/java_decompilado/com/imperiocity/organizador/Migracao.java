package com.imperiocity.organizador;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes44.dex */
public final class Migracao {
    public static final List<String> NOMES = Arrays.asList("diagnostico_imperio.txt", "imperio_diag.txt", "IMPERIO_DIAG.txt", "imperio_export.txt", "imperio_export_log.txt", "imperio_admin282_v2_desativada", "imperio_admin282_v2_testando", "imperio_armas_v8.txt", "imperio_armas_v9.txt", "imperio_armas_x9.txt", "imperio_armas_x10.tx", "imperio_armas_x11.tx", "imperio_armas_x12.tx", "imperio_avenida_v1.ativo", "imperio_avenida_v1.zip", "imperio_avenida_v1.download", "imperio_ped_antes_danca.ifp", "imperio_ped_antes_danca.tmp", "imperio_ped_antes_rio.ifp", "imperio_ped_antes_rio.tmp", "imperio_ped_cl1_original.ifp", "imperio_ped_cl1_original.tmp", "imperio_rio_analogico_v273.ok", "imperio_rio_analogico_v274.ok", "imperio_rio_analogico_v293.ok", "imperio_rio_analogico_v294.ok", "imperio_rio_spx_armas_v269.ok", "imperio_rio_spx_armas_v271.ok", "imperio_rio_tentativa_status", "imperio_rio_v269_reset", "imperio_skin282_desativada", "imperio_skin282_em_teste", "imperio_danca_teste_em_andamento", "imperio_danca_desativada", "imperio_rio_movimento_testando", "imperio_rio_movimento_desativado", "imperio_som_v8.ok", "imperio_som_v9.ok", "imperio_export_v3.ok");
    public static final String PASTA = "imperio_adicoes";

    public static synchronized int mover(File file) throws IOException {
        int i;
        File canonicalFile = file.getCanonicalFile();
        if (!canonicalFile.isDirectory()) {
            throw new IOException("Cache não disponível");
        }
        File file2 = new File(canonicalFile, PASTA);
        safeChild(canonicalFile, file2);
        if (!file2.exists() && !file2.mkdir()) {
            throw new IOException("Não criou pasta");
        }
        if (!file2.isDirectory()) {
            throw new IOException("Pasta indisponível");
        }
        File file3 = new File(file2, ".organizador.lock");
        safeChild(file2, file3);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                FileLock fileLockLock = channel.lock();
                try {
                    for (String str : NOMES) {
                        File file4 = new File(canonicalFile, str);
                        File file5 = new File(file2, str);
                        safeChild(canonicalFile, file4);
                        safeChild(file2, file5);
                        if (file4.exists() && !file4.isFile()) {
                            throw new IOException("Não é arquivo: " + str);
                        }
                        if (file5.exists() && !file5.isFile()) {
                            throw new IOException("Destino não é arquivo: " + str);
                        }
                        if (file4.exists() && file5.exists()) {
                            throw new IOException("Conflito, nenhum sobrescrito: " + str);
                        }
                    }
                    i = 0;
                    for (String str2 : NOMES) {
                        File file6 = new File(canonicalFile, str2);
                        File file7 = new File(file2, str2);
                        if (file6.exists()) {
                            if (file7.exists()) {
                                throw new IOException("Destino ja existe: " + str2);
                            }
                            Files.move(file6.toPath(), file7.toPath(), new CopyOption[0]);
                            i++;
                        }
                    }
                    if (fileLockLock != null) {
                        fileLockLock.close();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    randomAccessFile.close();
                } finally {
                }
            } finally {
            }
        } finally {
        }
        return i;
    }

    public static synchronized int restaurar(File file) throws IOException {
        File canonicalFile = file.getCanonicalFile();
        File file2 = new File(canonicalFile, PASTA);
        safeChild(canonicalFile, file2);
        if (!file2.exists()) {
            return 0;
        }
        if (!file2.isDirectory()) {
            throw new IOException("Pasta indisponivel");
        }
        File file3 = new File(file2, ".organizador.lock");
        safeChild(file2, file3);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                FileLock fileLockLock = channel.lock();
                try {
                    for (String str : NOMES) {
                        File file4 = new File(file2, str);
                        File file5 = new File(canonicalFile, str);
                        safeChild(file2, file4);
                        safeChild(canonicalFile, file5);
                        if (file4.exists() && !file4.isFile()) {
                            throw new IOException("Nao e arquivo: " + str);
                        }
                        if (file5.exists() && file4.exists()) {
                            throw new IOException("Conflito: " + str);
                        }
                    }
                    int i = 0;
                    for (String str2 : NOMES) {
                        File file6 = new File(file2, str2);
                        File file7 = new File(canonicalFile, str2);
                        if (file6.exists()) {
                            Files.move(file6.toPath(), file7.toPath(), new CopyOption[0]);
                            i++;
                        }
                    }
                    if (fileLockLock != null) {
                        fileLockLock.close();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    randomAccessFile.close();
                    return i;
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    private static void safeChild(File file, File file2) throws IOException {
        if (!file2.getCanonicalFile().equals(file2.getAbsoluteFile())) {
            throw new IOException("Caminho inesperado ou link: " + file2);
        }
        if (!file2.getParentFile().getCanonicalFile().equals(file.getCanonicalFile())) {
            throw new IOException("Arquivo fora da pasta: " + file2);
        }
    }
}
