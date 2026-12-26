package com.imperiocity.tools;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class HudVisible {
    public static void afterSpawn(Activity activity) {
        try {
            Class<?> cls = Class.forName("com.blackcity.ui.g");
            Class<?> cls2 = Class.forName("com.blackcity.ui.Ajustes");
            if (!activity.getPreferences(0).getBoolean("imperio_hud_v2", false)) {
                Method method = cls2.getMethod("G", String.class, String.class);
                method.setAccessible(true);
                method.invoke(null, "hud_limpa", "0");
                activity.getPreferences(0).edit().putBoolean("imperio_hud_v2", true).apply();
            }
            cls.getField("e1").setBoolean(null, true);
            boolean z = !cls.getField("m0").getBoolean(null);
            if (z) {
                cls.getMethod("l0", JSONObject.class).invoke(null, new JSONObject("{\"v\":1}"));
                cls.getMethod("i0", new Class[0]).invoke(null, new Object[0]);
            }
            if (z) {
                for (View view : (View[]) cls.getField("j0").get(null)) {
                    if (view != null) {
                        view.setVisibility(8);
                    }
                }
                String[] strArr = {"P", "Q", "R", ExifInterface.LATITUDE_SOUTH};
                for (int i = 0; i < 4; i++) {
                    TextView textView = (TextView) cls.getField(strArr[i]).get(null);
                    if (textView != null) {
                        textView.setText("—");
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("ImperioHUD", "HUD/radar indisponível", th);
        }
    }
}
