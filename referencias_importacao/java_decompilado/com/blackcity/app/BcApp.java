package com.blackcity.app;

import android.app.Application;
import com.imperiocity.marca.BrandBridge;
import com.imperiocity.organizador.EntradaAndroid;

/* loaded from: classes.dex */
public class BcApp extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        EntradaAndroid.iniciar(this);
        BrandBridge.iniciar(this);
        com.imperiocity.admin.EntradaAndroid.solicitar(this);
        try {
            BcLibLoader.prepararNucleo(this);
        } catch (Throwable unused) {
        }
    }
}
