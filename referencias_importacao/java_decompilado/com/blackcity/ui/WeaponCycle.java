package com.blackcity.ui;

import android.util.Log;

/* loaded from: classes5.dex */
public final class WeaponCycle {
    public static boolean next() {
        int[] iArr;
        int iNLer;
        try {
            if (HudEditor.b() || (iNLer = Armas.nLer((iArr = new int[69]))) < 0 || iNLer >= 13 || (iArr[1] & 1) != 0) {
                return false;
            }
            for (int i = 1; i <= 13; i++) {
                int i2 = (iNLer + i) % 13;
                if (i2 != 0) {
                    int i3 = i2 * 5;
                    int i4 = iArr[i3 + 4];
                    if (i4 <= 0 || (i4 > 15 && iArr[i3 + 6] <= 0)) {
                    }
                }
                return Armas.nEscolher(i2);
            }
            return false;
        } catch (Throwable th) {
            Log.w("ImperioTrocaArma", "Falha na troca de arma", th);
            return false;
        }
    }
}
