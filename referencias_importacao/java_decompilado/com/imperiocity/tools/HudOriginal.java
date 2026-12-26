package com.imperiocity.tools;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* loaded from: classes5.dex */
public final class HudOriginal {
    private static Activity activity;
    private static Class<?> game;
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static FrameLayout parent;
    private static View source;

    private static void bar(String str, String str2, int i) {
        View view = view(str);
        if (view instanceof ProgressBar) {
            ProgressBar progressBar = (ProgressBar) view;
            progressBar.setMax(100);
            progressBar.setProgress(i < 0 ? 0 : Math.max(0, Math.min(100, i)));
        }
        text(str2, i < 0 ? "—" : Integer.toString(Math.max(0, Math.min(100, i))));
    }

    private static Object field(String str) throws Exception {
        return game.getField(str).get(null);
    }

    private static void hide(String str) {
        View view = view(str);
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private static int id(String str, String str2) {
        return activity.getResources().getIdentifier("icorig_" + str, str2, activity.getPackageName());
    }

    private static int number(String str) throws Exception {
        return game.getField(str).getInt(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void positionRadar() {
        try {
            View view = view("hud_bg");
            if (view != null && view.getWidth() >= 2 && parent != null) {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr);
                parent.getLocationOnScreen(iArr2);
                int width = (iArr[0] - iArr2[0]) + (view.getWidth() / 2);
                int height = (iArr[1] - iArr2[1]) + (view.getHeight() / 2);
                int iMin = Math.min(view.getWidth(), view.getHeight()) / 2;
                Class<?> cls = Class.forName("com.blackcity.ui.Minimapa");
                Method declaredMethod = cls.getDeclaredMethod("f0", Integer.TYPE, Integer.TYPE, Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(iMin));
                Field declaredField = cls.getDeclaredField(DateTokenConverter.CONVERTER_KEY);
                declaredField.setAccessible(true);
                View view2 = (View) declaredField.get(null);
                if (view2 != null) {
                    view2.bringToFront();
                }
            }
        } catch (Throwable th) {
            Log.w("ImperioHUDSource", "Posicao do radar", th);
        }
    }

    public static void scheduleRadar() {
        if (source != null) {
            main.post(new Runnable() { // from class: com.imperiocity.tools.HudOriginal.2
                @Override // java.lang.Runnable
                public void run() {
                    HudOriginal.positionRadar();
                }
            });
        }
    }

    public static void start(Activity activity2) {
        if (activity2 == null) {
            return;
        }
        try {
            activity = activity2;
            game = Class.forName("com.blackcity.ui.g");
            parent = (FrameLayout) field("n");
            if (parent == null) {
                return;
            }
            if (source != null && source.getParent() == parent) {
                update();
                ArmasHUD.render();
                return;
            }
            int iId = id("hud", "layout");
            if (iId == 0) {
                throw new IllegalStateException("HUD da source ausente");
            }
            View viewInflate = LayoutInflater.from(activity2).inflate(iId, (ViewGroup) parent, false);
            source = viewInflate;
            hide("target_notify");
            hide("hud_gpsactive");
            hide("hud_greenzone");
            hide("hud_logo_multi_text");
            hide("butt_torpedo");
            hide("hud_weapon");
            hide("hud_ammo");
            for (int i = 1; i <= 6; i++) {
                hide("hud_star_" + i);
            }
            text("hud_logo_text", "IMPÉRIO CITY");
            text("hud_money_textview", "—");
            text("levelinfo", "NV —");
            bar("healthprogress", "healthtext", -1);
            bar("armorprogress", "armortext", -1);
            bar("satietyprogress", "satietytext", -1);
            View view = view("hud_weapon");
            if (view != null) {
                view.setOnClickListener(new WeaponClick());
            }
            View view2 = view("hud_down_layout");
            if (view2 != null) {
                view2.setOnClickListener(new WeaponClick());
            }
            View view3 = view("menubutton");
            if (view3 != null) {
                view3.setOnClickListener(new MenuClick());
            }
            parent.addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
            QuestHud.instalar(activity, view("menubutton"));
            View view4 = (View) field("x");
            if (view4 != null) {
                view4.setVisibility(8);
            }
            View view5 = view("hud_bg");
            if (view5 != null) {
                view5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.imperiocity.tools.HudOriginal.1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view6, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        if (i2 == i6 && i3 == i7 && i4 == i8 && i5 == i9) {
                            return;
                        }
                        HudOriginal.scheduleRadar();
                    }
                });
            }
            update();
            ArmasHUD.render();
            scheduleRadar();
        } catch (Throwable th) {
            Log.e("ImperioHUDSource", "Nao foi possivel abrir layout original", th);
            if (source != null && (source.getParent() instanceof ViewGroup)) {
                ((ViewGroup) source.getParent()).removeView(source);
            }
            source = null;
            try {
                View view6 = (View) field("x");
                if (view6 != null) {
                    view6.setVisibility(0);
                }
            } catch (Throwable th2) {
            }
        }
    }

    private static void text(String str, String str2) {
        View view = view(str);
        if (view instanceof TextView) {
            ((TextView) view).setText(str2);
        }
    }

    public static void update() {
        String str;
        String str2;
        if (source == null || game == null) {
            return;
        }
        try {
            int[] iArr = (int[]) field("y0");
            int i = 1;
            int i2 = 0;
            if (iArr != null && iArr.length >= 3) {
                bar("healthprogress", "healthtext", iArr[0]);
                bar("armorprogress", "armortext", iArr[1]);
                bar("satietyprogress", "satietytext", iArr[2]);
            }
            int iNumber = number("p0");
            DinheiroAnimado.update(iNumber, view("hud_money_textview"));
            if (iNumber == Integer.MIN_VALUE) {
                str = "—";
            } else {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setGroupingSeparator(CoreConstants.DOT);
                str = new DecimalFormat("#,##0", decimalFormatSymbols).format(iNumber);
            }
            text("hud_money_textview", str);
            int iNumber2 = number("r0");
            int iNumber3 = number("s0");
            int iNumber4 = number("t0");
            if (iNumber2 < 0) {
                str2 = "NIVEL — [EXP —/—]";
            } else {
                str2 = "NIVEL " + iNumber2 + (iNumber4 > 0 ? " [EXP " + iNumber3 + "/" + iNumber4 + "]" : " [EXP —/—]");
            }
            text("levelinfo", str2);
            int iNumber5 = number("u0");
            while (true) {
                if (i > 6) {
                    break;
                }
                View view = view("hud_star_" + i);
                if (view != null) {
                    view.setVisibility(i <= iNumber5 ? 0 : 8);
                }
                i++;
            }
            boolean z = game.getField("t").getBoolean(null);
            View view2 = view("hud_greenzone");
            if (view2 != null) {
                if (!z) {
                    i2 = 8;
                }
                view2.setVisibility(i2);
            }
            View view3 = (View) field("x");
            if (view3 == null || view3.getVisibility() == 8) {
                return;
            }
            view3.setVisibility(8);
        } catch (Throwable th) {
            Log.w("ImperioHUDSource", "Dados indisponiveis", th);
        }
    }

    private static View view(String str) {
        if (source == null) {
            return null;
        }
        return source.findViewById(id(str, "id"));
    }
}
