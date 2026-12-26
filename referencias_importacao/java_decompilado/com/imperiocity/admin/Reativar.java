package com.imperiocity.admin;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: classes45.dex */
public final class Reativar {
    static final String DESATIVADA = "imperio_admin282_v2_desativada";
    static final String DIR = "imperio_adicoes";
    static final String PENDENTE = "imperio_admin282_v2_testando";

    public interface Estado {
        boolean concluido();

        boolean salvar();
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f2, code lost:
    
        if (r13 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f4, code lost:
    
        java.nio.file.Files.move(r11.toPath(), r13.toPath(), new java.nio.file.CopyOption[0]);
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        throw new java.io.IOException("sem destino para preservar o marcador");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized String executar(File file, File file2, Estado estado) throws IOException {
        File file3;
        if (file != null) {
            if (file.isDirectory() && file2 != null && file2.isDirectory()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file2, "imperio_reativar_admin.lock"), "rw");
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    try {
                        FileLock fileLockLock = channel.lock();
                        try {
                            if (estado.concluido()) {
                                if (fileLockLock != null) {
                                    fileLockLock.close();
                                }
                                if (channel != null) {
                                    channel.close();
                                }
                                randomAccessFile.close();
                                return "ja_feito";
                            }
                            File canonicalFile = file.getCanonicalFile();
                            File file4 = new File(canonicalFile, "imperio_adicoes");
                            if (!file4.getCanonicalFile().equals(file4.getAbsoluteFile())) {
                                throw new IOException("pasta inesperada");
                            }
                            if (!new File(canonicalFile, PENDENTE).exists() && !new File(file4, PENDENTE).exists()) {
                                File[] fileArr = {canonicalFile, file4};
                                int i = 0;
                                for (int i2 = 0; i2 < 2; i2++) {
                                    File file5 = fileArr[i2];
                                    if (file5.isDirectory()) {
                                        File file6 = new File(file5, DESATIVADA);
                                        if (!file6.getCanonicalFile().equals(file6.getAbsoluteFile())) {
                                            throw new IOException("flag inesperada");
                                        }
                                        if (file6.exists()) {
                                            if (!file6.isFile()) {
                                                throw new IOException("flag nao e arquivo");
                                            }
                                            int i3 = 1;
                                            while (true) {
                                                if (i3 > 999) {
                                                    file3 = null;
                                                    break;
                                                }
                                                file3 = new File(file5, "imperio_admin282_v2_desativada.antes_reativacao_306_" + i3);
                                                if (!file3.getCanonicalFile().equals(file3.getAbsoluteFile())) {
                                                    throw new IOException("destino inesperado");
                                                }
                                                if (!file3.exists()) {
                                                    break;
                                                }
                                                i3++;
                                            }
                                        }
                                    }
                                }
                                if (!estado.salvar()) {
                                    throw new IOException("falha ao registrar reativacao");
                                }
                                String str = "reativacao_solicitada:" + i;
                                if (fileLockLock != null) {
                                    fileLockLock.close();
                                }
                                if (channel != null) {
                                    channel.close();
                                }
                                randomAccessFile.close();
                                return str;
                            }
                            if (!estado.salvar()) {
                                throw new IOException("falha ao registrar interrupcao");
                            }
                            if (fileLockLock != null) {
                                fileLockLock.close();
                            }
                            if (channel != null) {
                                channel.close();
                            }
                            randomAccessFile.close();
                            return "recuperacao_pendente";
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
        }
        return "indisponivel";
    }
}
