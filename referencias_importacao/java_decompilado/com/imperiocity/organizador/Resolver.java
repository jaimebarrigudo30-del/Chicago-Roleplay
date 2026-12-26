package com.imperiocity.organizador;

import java.io.File;

/* loaded from: classes44.dex */
public final class Resolver {
    private static volatile boolean migrado;
    private static volatile File raiz;

    public static String caminho(String str) {
        File file;
        File file2;
        File file3 = raiz;
        if (file3 == null || !Migracao.NOMES.contains(str)) {
            return str;
        }
        try {
            file = new File(file3, str);
            file2 = new File(new File(file3, Migracao.PASTA), str);
        } catch (Throwable th) {
        }
        if (file.exists()) {
            return str;
        }
        if (file2.exists() || migrado) {
            return "imperio_adicoes/" + str;
        }
        return str;
    }

    public static void concluido() {
        migrado = true;
    }

    public static void preparar(File file) {
        raiz = file;
        migrado = false;
    }
}
