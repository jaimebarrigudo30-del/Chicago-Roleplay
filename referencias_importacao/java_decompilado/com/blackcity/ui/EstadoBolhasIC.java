package com.blackcity.ui;

/* loaded from: classes54.dex */
public final class EstadoBolhasIC {
    public static boolean jogando() {
        try {
            if (Minimapa.g) {
                return Minimapa.P();
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }
}
