package com.imperiocity.admin;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.imperiocity.admin.Reparo282;

/* loaded from: classes57.dex */
public final class EntradaReparo {
    public static void preparar(Context context) {
        if (context == null) {
            return;
        }
        try {
            final SharedPreferences sharedPreferences = context.getSharedPreferences("imperio_admin_reparo", 0);
            Log.i("ICReparo282", Reparo282.executar(context.getExternalFilesDir(null), context.getFilesDir(), new Reparo282.Tentativa() { // from class: com.imperiocity.admin.EntradaReparo.1
                @Override // com.imperiocity.admin.Reparo282.Tentativa
                public boolean registrar() {
                    return sharedPreferences.edit().putBoolean("tentativa_335", true).commit();
                }

                @Override // com.imperiocity.admin.Reparo282.Tentativa
                public boolean usada() {
                    return sharedPreferences.getBoolean("tentativa_335", false);
                }
            }));
        } catch (Throwable th) {
            Log.e("ICReparo282", "Reparo não executado; dados preservados", th);
        }
    }
}
