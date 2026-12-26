package com.imperiocity.admin;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.imperiocity.admin.Reativar;

/* loaded from: classes45.dex */
public final class EntradaAndroid {
    public static void solicitar(Context context) {
        if (context == null) {
            return;
        }
        try {
            final SharedPreferences sharedPreferences = context.getSharedPreferences("imperio_admin_reativacao", 0);
            Log.i("ImperioAdminReativacao", Reativar.executar(context.getExternalFilesDir(null), context.getFilesDir(), new Reativar.Estado() { // from class: com.imperiocity.admin.EntradaAndroid.1
                @Override // com.imperiocity.admin.Reativar.Estado
                public boolean concluido() {
                    return sharedPreferences.getBoolean("pedido_306", false);
                }

                @Override // com.imperiocity.admin.Reativar.Estado
                public boolean salvar() {
                    return sharedPreferences.edit().putBoolean("pedido_306", true).commit();
                }
            }));
        } catch (Throwable th) {
            Log.e("ImperioAdminReativacao", "Reativacao nao executada; preservados os marcadores", th);
        }
    }
}
