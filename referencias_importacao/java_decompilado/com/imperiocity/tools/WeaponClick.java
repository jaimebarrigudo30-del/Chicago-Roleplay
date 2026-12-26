package com.imperiocity.tools;

import android.os.SystemClock;
import android.view.View;
import com.blackcity.ui.WeaponCycle;

/* loaded from: classes5.dex */
public final class WeaponClick implements View.OnClickListener {
    private static long last;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - last >= 300) {
            last = jElapsedRealtime;
            WeaponCycle.next();
        }
    }
}
