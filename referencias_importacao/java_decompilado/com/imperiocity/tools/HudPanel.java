package com.imperiocity.tools;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.exifinterface.media.ExifInterface;

/* loaded from: classes3.dex */
public final class HudPanel {
    private static final String ADJ = "com.blackcity.ui.Ajustes";
    private static final String HUD = "com.blackcity.ui.HudEditor";
    private static final int WHITE = -1;
    private static final int BG = Color.rgb(17, 12, 30);
    private static final int CARD = Color.rgb(36, 23, 52);
    private static final int GOLD = Color.rgb(255, 177, 65);
    private static final int LIGHT = Color.rgb(220, 210, 230);

    /* renamed from: com.imperiocity.tools.HudPanel$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ Activity val$a;
        final /* synthetic */ AlertDialog val$dialog;

        AnonymousClass2(Activity activity, AlertDialog alertDialog) {
            this.val$a = activity;
            this.val$dialog = alertDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (!((Boolean) HudPanel.call(HudPanel.HUD, ExifInterface.GPS_DIRECTION_TRUE, new Class[]{Activity.class}, this.val$a)).booleanValue()) {
                    HudPanel.notice(this.val$a, "Editor ainda indisponível. Entre no jogo e tente novamente.");
                } else {
                    this.val$dialog.dismiss();
                    HudPanel.call(HudPanel.HUD, "c", new Class[]{Activity.class}, this.val$a);
                }
            } catch (Throwable th) {
                HudPanel.notice(this.val$a, "Não foi possível abrir o editor de HUD neste aparelho.");
                Log.w("ImperioHUD", "editor", th);
            }
        }
    }

    /* renamed from: com.imperiocity.tools.HudPanel$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ AlertDialog val$dialog;

        AnonymousClass3(AlertDialog alertDialog) {
            this.val$dialog = alertDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$dialog.dismiss();
        }
    }

    private static void addSwitch(final Activity activity, LinearLayout linearLayout, String str, String str2, final String str3, final boolean z) {
        LinearLayout linearLayout2 = new LinearLayout(activity);
        boolean z2 = true;
        linearLayout2.setOrientation(1);
        int iDp = dp(activity, 10.0f);
        linearLayout2.setPadding(iDp, iDp, iDp, iDp);
        linearLayout2.setBackground(bg(CARD, Color.rgb(90, 58, 96), dp(activity, 10.0f)));
        Switch r2 = new Switch(activity);
        r2.setText(str);
        r2.setTextSize(15.0f);
        r2.setTextColor(-1);
        r2.setTypeface(null, 1);
        int i = get(str3, 0);
        if (!z ? i == 0 : i != 0) {
            z2 = false;
        }
        r2.setChecked(z2);
        linearLayout2.addView(r2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.addView(text(activity, str2, 12, LIGHT), margins(activity, 2, 0));
        r2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.imperiocity.tools.HudPanel.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                int i2;
                try {
                    String str4 = str3;
                    if (z) {
                        i2 = z3 ? 0 : 1;
                    } else if (z3) {
                    }
                    HudPanel.change(str4, i2);
                } catch (Throwable th) {
                    HudPanel.notice(activity, "Não foi possível aplicar esta opção neste aparelho.");
                    Log.w("ImperioHUD", str3, th);
                }
            }
        });
        linearLayout.addView(linearLayout2, margins(activity, 4, 3));
    }

    private static GradientDrawable bg(int i, int i2, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setStroke(2, i2);
        return gradientDrawable;
    }

    private static Button button(Activity activity, String str) {
        Button button = new Button(activity);
        button.setText(str);
        button.setTextColor(-1);
        button.setAllCaps(false);
        button.setTextSize(15.0f);
        button.setTypeface(null, 1);
        button.setBackground(bg(Color.rgb(124, 59, 126), GOLD, dp(activity, 12.0f)));
        return button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object call(String str, String str2, Class<?>[] clsArr, Object... objArr) throws Exception {
        return Class.forName(str).getMethod(str2, clsArr).invoke(null, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void change(String str, int i) throws Exception {
        call(ADJ, "G", new Class[]{String.class, String.class}, str, String.valueOf(i));
    }

    public static void defaultsOnce(Activity activity) {
        if (activity != null) {
            try {
                if (activity.getPreferences(0).getBoolean("imperio_hud_default_v1", false)) {
                    return;
                }
                setup(activity);
                change("hud_limpa", 0);
                activity.getPreferences(0).edit().putBoolean("imperio_hud_default_v1", true).apply();
            } catch (Throwable th) {
                Log.w("ImperioHUD", "HUD padrao", th);
            }
        }
    }

    private static int dp(Activity activity, float f) {
        return (int) ((activity.getResources().getDisplayMetrics().density * f) + 0.5f);
    }

    private static int get(String str, int i) {
        try {
            return ((Integer) call(ADJ, "P", new Class[]{String.class}, str)).intValue();
        } catch (Throwable th) {
            return i;
        }
    }

    private static LinearLayout.LayoutParams margins(Activity activity, int i, int i2) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, dp(activity, i), 0, dp(activity, i2));
        return layoutParams;
    }

    public static boolean matches(int i, String str, String str2) {
        return i == 9402 && "IMPERIO_CONFIG_HTML".equals(str) && str2 != null && str2.contains("__IMPERIO_HTML_CONFIG__");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notice(Activity activity, String str) {
        Toast.makeText(activity, str, 1).show();
    }

    public static void open(Activity activity) {
        ConfigNovo.open(activity);
    }

    private static void setup(Activity activity) throws Exception {
        call(ADJ, ExifInterface.LONGITUDE_EAST, new Class[]{Activity.class}, activity);
    }

    private static TextView text(Activity activity, String str, int i, int i2) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(i);
        textView.setTextColor(i2);
        return textView;
    }
}
