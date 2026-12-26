package com.imperiocity.tools;

import android.content.Context;
import com.imperiocity.organizador.Resolver;
import java.io.File;

/* loaded from: classes36.dex */
public final class RetentativaSegura {
    private RetentativaSegura() {
    }

    public static void danca(Context context) {
        if (context == null) {
            return;
        }
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return;
            }
            new File(externalFilesDir, Resolver.caminho("imperio_danca_teste_em_andamento")).delete();
            new File(externalFilesDir, Resolver.caminho("imperio_danca_desativada")).delete();
        } catch (Throwable th) {
        }
    }

    public static void skin(Context context) {
    }
}
