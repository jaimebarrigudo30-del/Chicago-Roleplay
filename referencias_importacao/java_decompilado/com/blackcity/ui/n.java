package com.blackcity.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Log;

/* loaded from: classes.dex */
public abstract class n {
    public static Activity b;
    public static boolean c;
    public static boolean d;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static int e = 60;
    public static int f = 0;
    public static int g = -1;
    public static final Runnable h = new a();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                n.d();
            } catch (Throwable th) {
                Log.w("BCTermico", "conferir: " + th);
            }
            n.a.postDelayed(this, 20000L);
        }
    }

    public static void c(String str) {
        int i = e;
        int i2 = f;
        if (i2 > 0 && i2 < i) {
            i = i2;
        }
        if (i == g) {
            return;
        }
        try {
            int iNFps = Ajustes.nFps(i);
            g = i;
            Log.i("BCTermico", "limite de FPS agora " + iNFps + " (" + str + "; jogador " + e + ", teto " + f + ")");
        } catch (Throwable th) {
            Log.w("BCTermico", "nFps: " + th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d() {
        String str;
        Activity activity = b;
        if (activity == null) {
            return;
        }
        int currentThermalStatus = -1;
        float f2 = -1.0f;
        try {
            Intent intentRegisterReceiver = activity.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("temperature", -1);
                if (intExtra > 0) {
                    f2 = intExtra / 10.0f;
                }
            }
        } catch (Throwable unused) {
        }
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                PowerManager powerManager = (PowerManager) b.getSystemService("power");
                if (powerManager != null) {
                    currentThermalStatus = powerManager.getCurrentThermalStatus();
                }
            } catch (Throwable unused2) {
            }
        }
        int i = f;
        int i2 = 0;
        boolean z = currentThermalStatus >= 3 || f2 >= 46.0f;
        boolean z2 = currentThermalStatus >= 2 || f2 >= 43.0f;
        boolean z3 = (currentThermalStatus < 0 || currentThermalStatus <= 1) && (f2 < 0.0f || f2 <= 40.0f);
        if (!z) {
            if (z2) {
                i2 = (i != 30 || z3) ? 45 : 30;
            } else if (!z3) {
                i2 = i;
            }
        }
        if (i2 != i) {
            StringBuilder sb = new StringBuilder();
            sb.append("celular ");
            sb.append(i2 == 0 ? "esfriou" : "quente");
            sb.append(": bateria ");
            sb.append(f2);
            sb.append(" °C, estado térmico ");
            sb.append(currentThermalStatus);
            sb.append(" -> teto ");
            if (i2 == 0) {
                str = "nenhum";
            } else {
                str = i2 + " FPS";
            }
            sb.append(str);
            Log.i("BCTermico", sb.toString());
            f = i2;
            c("termico");
            if (i2 <= 0 || d || i2 >= e) {
                return;
            }
            d = true;
            try {
                g.n0("Celular quente: o jogo baixou pra " + i2 + " FPS até esfriar");
            } catch (Throwable unused3) {
            }
        }
    }

    public static void e(Activity activity, int i) {
        if (activity == null) {
            return;
        }
        b = activity;
        if (i <= 0) {
            i = 60;
        }
        e = i;
        if (c) {
            c("config");
            return;
        }
        c = true;
        a.postDelayed(h, 15000L);
        Log.i("BCTermico", "modo frio ligado (limite do jogador " + e + " FPS)");
    }

    public static void f(int i) {
        if (i <= 0) {
            i = 60;
        }
        e = i;
        c("config");
    }
}
