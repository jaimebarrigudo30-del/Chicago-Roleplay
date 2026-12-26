package com.imperiocity.tools;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blackcity.ui.AmmoBridge;
import java.lang.reflect.Field;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ArmasHUD {
    private static View currentSource;
    private static int weapon = -1;
    private static int ammo = -1;
    private static int currentImage = -1;

    public static void receber(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("wid")) {
            return;
        }
        weapon = jSONObject.optInt("wid", -1);
        ammo = jSONObject.has("wam") ? jSONObject.optInt("wam", -1) : -1;
        render();
    }

    public static void render() {
        try {
            if (weapon < 0) {
                return;
            }
            Class<?> cls = Class.forName("com.imperiocity.tools.HudOriginal");
            Field declaredField = cls.getDeclaredField("activity");
            Field declaredField2 = cls.getDeclaredField("source");
            boolean z = true;
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            Activity activity = (Activity) declaredField.get(null);
            View view = (View) declaredField2.get(null);
            if (activity != null && view != null) {
                int identifier = activity.getResources().getIdentifier("icorig_hud_weapon", "id", activity.getPackageName());
                int identifier2 = activity.getResources().getIdentifier("icorig_hud_ammo", "id", activity.getPackageName());
                View viewFindViewById = view.findViewById(identifier);
                View viewFindViewById2 = view.findViewById(identifier2);
                if (viewFindViewById instanceof ImageView) {
                    int i = 0;
                    int identifier3 = weapon <= 46 ? activity.getResources().getIdentifier("icorig_weapon_" + weapon, "drawable", activity.getPackageName()) : 0;
                    if (identifier3 > 0) {
                        if (view != currentSource || identifier3 != currentImage) {
                            ((ImageView) viewFindViewById).setImageResource(identifier3);
                            currentImage = identifier3;
                            currentSource = view;
                        }
                        viewFindViewById.setVisibility(0);
                    } else {
                        viewFindViewById.setVisibility(8);
                        currentImage = -1;
                    }
                    if (viewFindViewById2 instanceof TextView) {
                        if (weapon < 16 || weapon > 43 || weapon == 21 || ammo < 0 || identifier3 <= 0) {
                            z = false;
                        }
                        if (!z) {
                            i = 8;
                        }
                        viewFindViewById2.setVisibility(i);
                        if (z) {
                            ((TextView) viewFindViewById2).setText(AmmoBridge.format(weapon, ammo));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("ImperioArmas", "Erro ao atualizar arma", th);
        }
    }
}
