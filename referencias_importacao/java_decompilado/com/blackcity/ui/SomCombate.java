package com.blackcity.ui;

import android.os.SystemClock;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
abstract class SomCombate {
    public static long a;
    public static int b;
    public static long c;
    public static int d;

    public static synchronized void a(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("td");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 4) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (jUptimeMillis - a > 1000) {
                    a = jUptimeMillis;
                    b = 0;
                }
                int i = b + 1;
                b = i;
                if (i > 6) {
                    return;
                }
                try {
                    nTiroDistante(jSONArrayOptJSONArray.optInt(0), (float) jSONArrayOptJSONArray.optDouble(1), (float) jSONArrayOptJSONArray.optDouble(2), (float) jSONArrayOptJSONArray.optDouble(3), jSONArrayOptJSONArray.optInt(4, 0));
                } catch (Throwable th) {
                    Log.w("BCUI", "tiro distante", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void b(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sd");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - c > 1000) {
                c = jUptimeMillis;
                d = 0;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length() && i < 4; i++) {
                JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i);
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() >= 1) {
                    int i2 = d + 1;
                    d = i2;
                    if (i2 > 16) {
                        return;
                    }
                    boolean z = jSONArrayOptJSONArray2.length() >= 5;
                    try {
                        nDano(jSONArrayOptJSONArray2.optInt(0), jSONArrayOptJSONArray2.optInt(1, 0), z ? (float) jSONArrayOptJSONArray2.optDouble(2) : 0.0f, z ? (float) jSONArrayOptJSONArray2.optDouble(3) : 0.0f, z ? (float) jSONArrayOptJSONArray2.optDouble(4) : 0.0f, z);
                    } catch (Throwable th) {
                        Log.w("BCUI", "som de dano", th);
                        return;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static boolean c() {
        try {
            return nDanoPronto() > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void d(boolean z) {
        try {
            nDanoServidor(z);
        } catch (Throwable th) {
            Log.w("BCUI", "sons de dano: " + th);
        }
    }

    public static int e(int i) {
        try {
            return nLerVolume(i);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static boolean f(JSONObject jSONObject) {
        if (jSONObject.length() == 0) {
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!"sd".equals(next) && !"sdl".equals(next) && !"td".equals(next)) {
                return false;
            }
        }
        if (jSONObject.has("sd")) {
            b(jSONObject);
        }
        if (jSONObject.has("sdl")) {
            d(jSONObject.optInt("sdl", 0) == 1);
        }
        if (jSONObject.has("td")) {
            a(jSONObject);
        }
        return true;
    }

    public static void g(int i, int i2) {
        try {
            nVolume(i, i2);
        } catch (Throwable th) {
            Log.w("BCUI", "volume: " + th);
        }
    }

    public static native void nDano(int i, int i2, float f, float f2, float f3, boolean z);

    public static native int nDanoPronto();

    public static native void nDanoServidor(boolean z);

    public static native int nLerVolume(int i);

    public static native void nTiroDistante(int i, float f, float f2, float f3, int i2);

    public static native void nVolume(int i, int i2);
}
