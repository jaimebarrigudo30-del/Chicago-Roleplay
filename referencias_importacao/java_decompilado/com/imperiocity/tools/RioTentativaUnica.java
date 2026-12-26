package com.imperiocity.tools;

import android.content.Context;
import com.imperiocity.organizador.Resolver;
import java.io.File;
import java.io.FileOutputStream;

/* loaded from: classes39.dex */
public final class RioTentativaUnica {
    private RioTentativaUnica() {
    }

    public static synchronized void aplicar(Context context) {
        File externalFilesDir;
        if (context == null) {
            return;
        }
        try {
            externalFilesDir = context.getExternalFilesDir(null);
        } finally {
        }
        if (externalFilesDir == null) {
            return;
        }
        RioMovimento.aplicar(context);
        if (RioMovimento.estaAtivo(context)) {
            status(externalFilesDir, "rio_e_dancas_ativos");
        }
    }

    private static void status(File file, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, Resolver.caminho("imperio_rio_tentativa_status")));
            try {
                fileOutputStream.write(str.getBytes("US-ASCII"));
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
            } finally {
            }
        } catch (Throwable th) {
        }
    }
}
