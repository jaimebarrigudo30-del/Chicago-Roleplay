package com.blackcity.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;

/* loaded from: classes.dex */
public final class Fenix extends Activity {
    public static void a(Activity activity) {
        try {
            Intent intent = new Intent(activity, (Class<?>) Fenix.class);
            intent.putExtra("pid", Process.myPid());
            intent.addFlags(268435456);
            activity.startActivity(intent);
            activity.finishAffinity();
        } catch (Throwable th) {
            Log.e("BCLancador", "fenix", th);
        }
        Runtime.getRuntime().exit(0);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent() != null ? getIntent().getIntExtra("pid", -1) : -1;
        if (intExtra > 0 && intExtra != Process.myPid()) {
            try {
                Process.killProcess(intExtra);
            } catch (Throwable unused) {
            }
        }
        try {
            Intent intent = new Intent(this, (Class<?>) Lancador.class);
            intent.addFlags(268468224);
            startActivity(intent);
        } catch (Throwable th) {
            Log.e("BCLancador", "fenix: lançador", th);
        }
        finish();
        Runtime.getRuntime().exit(0);
    }
}
