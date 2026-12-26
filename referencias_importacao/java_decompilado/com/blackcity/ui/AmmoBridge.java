package com.blackcity.ui;

import com.imperiocity.tools.ArmasHUD;

/* loaded from: classes.dex */
public final class AmmoBridge {
    private static String previous;

    public static String format(int i, int i2) {
        int i3;
        int i4;
        int i5;
        try {
            if (Armas.g && (i3 = Armas.w) >= 0 && i3 < 13 && Armas.y[i3] == i && (i4 = Armas.z[i3]) >= 0 && (i5 = Armas.A[i3]) >= i4) {
                return i4 + "/" + (i5 - i4);
            }
        } catch (Throwable th) {
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        return sb.toString();
    }

    public static void tick() {
        try {
            int i = Armas.w;
            int i2 = -1;
            int i3 = 0;
            if (i >= 0 && i < 13) {
                i2 = Armas.y[i];
                i3 = Armas.A[i];
            }
            String str = i2 + format(i2, i3);
            if (str.equals(previous)) {
                return;
            }
            previous = str;
            ArmasHUD.render();
        } catch (Throwable th) {
        }
    }
}
