package com.imperiocity.organizador;

import android.content.Context;
import android.util.Log;
import java.io.File;

/* loaded from: classes44.dex */
public final class EntradaAndroid {
    public static void iniciar(Context context) {
        if (context == null) {
            return;
        }
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            Resolver.preparar(externalFilesDir);
            if (externalFilesDir == null) {
                return;
            }
            Migracao.mover(externalFilesDir);
            Resolver.concluido();
        } catch (Throwable th) {
            Log.e("ImperioOrganizador", "Migracao incompleta; usando os arquivos existentes", th);
        }
    }

    public static void restaurar(Context context) {
        if (context != null) {
            try {
                if (context.getExternalFilesDir(null) != null) {
                    Migracao.restaurar(context.getExternalFilesDir(null));
                }
            } catch (Throwable th) {
                Log.e("ImperioOrganizador", "Restauracao incompleta", th);
            }
        }
    }
}
