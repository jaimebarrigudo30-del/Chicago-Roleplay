package com.imperiocity.tools;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.exifinterface.media.ExifInterface;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Method;

/* loaded from: classes33.dex */
public final class ConfigNovo {
    private final Activity a;
    private LinearLayout content;
    private Dialog dialog;
    private float s;
    private LinearLayout side;
    private int tab = 0;
    private static final int WHITE = Color.rgb(238, 238, 238);
    private static final int MUTED = Color.rgb(140, 140, 140);
    private static final int GREEN = Color.rgb(119, 190, 39);
    private static final int BG = Color.rgb(8, 8, 9);
    private static final int PANEL = Color.rgb(22, 23, 22);
    private static final int LINE = Color.rgb(37, 38, 37);
    private static final int RED = Color.rgb(103, 33, 34);
    private static final String[] NAMES = {"Controles", "Jogo", "Áudio", "Exibição"};
    private static final String[] ICONS = {"⚙", "◆", "♪", "▣"};
    private static final String[][] RESET = {new String[]{"volante", "moto_dir", "inverter", "escalar", "cam_sens", "hud_limpa", "mostrar_fps", "mira_propria", "acerto", "dano_num"}, new String[]{"fps_valor"}, new String[]{"vol_efeitos", "vol_musica", "vol_voz"}, new String[]{"brilho", "efeitos", "dist", "sombras", "reflexos"}};

    private ConfigNovo(Activity activity) {
        this.a = activity;
        DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
        this.s = Math.min(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels) / 1280.0f, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) / 576.0f);
        this.s = Math.max(0.65f, this.s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyButtonSize(String str, int i) {
        try {
            this.a.getSharedPreferences("imperio_tamanho_botoes", 0).edit().putInt(str, i).apply();
            if ("camera".equals(str)) {
                Class.forName("com.blackcity.ui.b").getDeclaredField("h").setInt(null, -1);
                invoke("com.blackcity.ui.b", "e", new Class[]{Activity.class}, this.a);
            } else {
                DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
                invoke("com.blackcity.ui.g", "f1", new Class[]{Integer.TYPE, Integer.TYPE}, Integer.valueOf(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)), Integer.valueOf(Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels)));
            }
        } catch (Throwable th) {
            Log.w("ImperioConfig", "aplicar tamanho " + str, th);
            toast("Tamanho salvo; será aplicado quando o botão abrir.");
        }
    }

    private void audio() {
        slider("EFEITOS DE COMBATE", "vol_efeitos", 0, 100, "%", 0, 100);
        slider("MÚSICA E RÁDIO", "vol_musica", 0, 100, "%", 0, 100);
        slider("VOZ", "vol_voz", 0, 100, "%", 0, 100);
        reset();
    }

    private GradientDrawable box(int i, int i2, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(px(f));
        if (i2 != 0) {
            gradientDrawable.setStroke(px(1.0f), i2);
        }
        return gradientDrawable;
    }

    private TextView button(String str) {
        TextView textViewText = text(str, 14.0f, WHITE, true);
        textViewText.setGravity(17);
        textViewText.setBackground(box(-13290187, 0, 8.0f));
        return textViewText;
    }

    private void buttonSlider(String str, final String str2) {
        LinearLayout linearLayoutRow = row(str);
        final int iMax = Math.max(60, Math.min(200, this.a.getSharedPreferences("imperio_tamanho_botoes", 0).getInt(str2, 100)));
        SeekBar seekBar = new SeekBar(this.a);
        seekBar.setMax(140);
        seekBar.setProgress(iMax - 60);
        tint(seekBar);
        linearLayoutRow.addView(seekBar, new LinearLayout.LayoutParams(0, px(36.0f), 1.0f));
        final TextView textViewText = text(iMax + "%", 13.0f, WHITE, false);
        textViewText.setGravity(17);
        textViewText.setBackground(box(-14539998, 0, 7.0f));
        LinearLayout.LayoutParams layoutParamsLp = lp(62, 28);
        layoutParamsLp.leftMargin = px(8.0f);
        linearLayoutRow.addView(textViewText, layoutParamsLp);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.imperiocity.tools.ConfigNovo.2
            int next;

            {
                this.next = iMax;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                this.next = i + 60;
                textViewText.setText(this.next + "%");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
                ConfigNovo.this.applyButtonSize(str2, this.next);
            }
        });
    }

    public static int camera(int i, Activity activity) {
        return tamanho(i, activity, "camera");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int capability(String str) {
        switch (str) {
            case "volante":
            case "moto_dir":
                return 128;
            case "inverter":
            case "escalar":
            case "cam_sens":
            case "brilho":
            case "sombras":
            case "reflexos":
                return 1;
            case "mira_sens":
                return 64;
            case "dist":
                return 2;
            case "efeitos":
                return 16;
            case "mira_propria":
                return 32;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean change(String str, int i) {
        try {
            String strValueOf = String.valueOf(invoke("com.blackcity.ui.Ajustes", "G", new Class[]{String.class, String.class}, str, String.valueOf(i)));
            if (strValueOf.contains("\"v\"") && !strValueOf.contains("inválida") && !strValueOf.contains("Não deu")) {
                return true;
            }
            toast("Não foi possível aplicar este ajuste agora.");
            return false;
        } catch (Throwable th) {
            Log.w("ImperioConfig", "mudar " + str, th);
            toast("Não foi possível aplicar este ajuste agora.");
            return false;
        }
    }

    private void controls() {
        editor();
        buttonSlider("TAMANHO DA CÂMERA", "camera");
        buttonSlider("TAMANHO DO VOIP", "voip");
        segmented("DIREÇÃO DO VEÍCULO", "volante", new String[]{"Analógico", "Botões", "Deslizar"}, new int[]{1, 0, 2}, 128);
        pending("SENSIBILIDADE ANALÓGICA");
        toggle("INVERTER VISÃO", "inverter", 1, false);
        toggle("DIREÇÃO ANALÓGICA DE MOTO", "moto_dir", 128, false);
        toggle("ESCALADA AUTOMÁTICA", "escalar", 1, false);
        slider("SENSIBILIDADE DA CÂMERA", "cam_sens", 0, 100, "%", 1, 50);
        toggle("HUD COMPLETO", "hud_limpa", 0, true);
        toggle("CONTADOR DE FPS", "mostrar_fps", 0, false);
        toggle("MIRA PERSONALIZADA", "mira_propria", 32, false);
        toggle("INDICADOR DE ACERTO", "acerto", 0, false);
        toggle("DANO EM NÚMEROS", "dano_num", 0, false);
        reset();
    }

    private int defaultFor(String str) {
        if ("fps_valor".equals(str)) {
            return 120;
        }
        try {
            return ((Number) ((Object[]) invoke("com.blackcity.ui.Ajustes", "H", new Class[]{String.class}, str))[3]).intValue();
        } catch (Throwable th) {
            return get(str, 0);
        }
    }

    private void display() {
        slider("BRILHO", "brilho", 0, 100, "%", 1, 60);
        segmented("EFEITOS VISUAIS", "efeitos", new String[]{"Baixo", "Médio", "Alto", "Máximo"}, new int[]{0, 1, 2, 3}, 16);
        resolution();
        slider("DISTÂNCIA DE DESENHO", "dist", 50, 2000, " m", 2, 800);
        segmented("SOMBRAS", "sombras", new String[]{"Desligado", "Clássica", "Adicionais"}, new int[]{0, 1, 2}, 1);
        segmented("REFLEXOS DO CARRO", "reflexos", new String[]{"Desligado", "Baixo", "Detalhado", "Máximo"}, new int[]{0, 1, 2, 3}, 1);
        reset();
    }

    private void editor() {
        LinearLayout linearLayoutRow = row("ALTERAR POSIÇÃO DO BOTÃO");
        TextView textViewButton = button("ALTERAR");
        linearLayoutRow.addView(textViewButton, lp(145, 28));
        textViewButton.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.ConfigNovo$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m11lambda$editor$2$comimperiocitytoolsConfigNovo(view);
            }
        });
    }

    private void game() {
        pending("MODO DE MIRA");
        pending("ALTURA DA CÂMERA DO VEÍCULO");
        slider("TAXA DE QUADROS MÁX", "fps_valor", 30, 120, "", 0, 120);
        reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int get(String str, int i) {
        try {
            return ((Number) invoke("com.blackcity.ui.Ajustes", "P", new Class[]{String.class}, str)).intValue();
        } catch (Throwable th) {
            Log.w("ImperioConfig", "ler " + str, th);
            return i;
        }
    }

    private LinearLayout horizontal() {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(0);
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object invoke(String str, String str2, Class<?>[] clsArr, Object... objArr) throws Exception {
        Method declaredMethod = Class.forName(str).getDeclaredMethod(str2, clsArr);
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(null, objArr);
    }

    private LinearLayout.LayoutParams lp(int i, int i2) {
        if (i >= 0) {
            i = px(i);
        }
        if (i2 >= 0) {
            i2 = px(i2);
        }
        return new LinearLayout.LayoutParams(i, i2);
    }

    public static void open(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            ConfigNovo configNovo = new ConfigNovo(activity);
            configNovo.setup();
            configNovo.show();
        } catch (Throwable th) {
            Log.e("ImperioConfig", "abrir", th);
            Toast.makeText(activity, "Não foi possível abrir as configurações.", 1).show();
        }
    }

    private void pending(String str) {
        LinearLayout linearLayoutRow = row(str);
        TextView textViewText = text("INDISPONÍVEL", 12.0f, MUTED, true);
        textViewText.setGravity(17);
        textViewText.setBackground(box(PANEL, 0, 7.0f));
        linearLayoutRow.addView(textViewText, lp(145, 28));
    }

    private int px(float f) {
        return Math.max(1, Math.round(f * this.s));
    }

    private void render() {
        this.side.removeAllViews();
        final int i = 0;
        while (i < NAMES.length) {
            LinearLayout linearLayoutHorizontal = horizontal();
            linearLayoutHorizontal.setGravity(16);
            linearLayoutHorizontal.setPadding(0, 0, px(10.0f), 0);
            if (i == this.tab) {
                linearLayoutHorizontal.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-15657967, -14341851, -16185079}));
            }
            TextView textViewText = text(ICONS[i], 20.0f, i == this.tab ? GREEN : WHITE, true);
            textViewText.setGravity(17);
            linearLayoutHorizontal.addView(textViewText, lp(30, -1));
            linearLayoutHorizontal.addView(text(NAMES[i], 19.0f, i == this.tab ? GREEN : WHITE, false), lp(-1, -1));
            this.side.addView(linearLayoutHorizontal, lp(-1, 72));
            View view = new View(this.a);
            view.setBackgroundColor(LINE);
            this.side.addView(view, lp(-1, 1));
            linearLayoutHorizontal.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.ConfigNovo$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.m12lambda$render$1$comimperiocitytoolsConfigNovo(i, view2);
                }
            });
            i++;
        }
        this.content.removeAllViews();
        if (this.tab == 0) {
            controls();
            return;
        }
        if (this.tab == 1) {
            game();
        } else if (this.tab == 2) {
            audio();
        } else {
            display();
        }
    }

    private void reset() {
        TextView textViewText = text("RESTAURAR PADRÕES", 13.0f, -1083527, true);
        textViewText.setGravity(17);
        textViewText.setBackground(box(RED, 0, 6.0f));
        LinearLayout.LayoutParams layoutParamsLp = lp(150, 28);
        layoutParamsLp.topMargin = px(24.0f);
        this.content.addView(textViewText, layoutParamsLp);
        textViewText.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.ConfigNovo$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m14lambda$reset$6$comimperiocitytoolsConfigNovo(view);
            }
        });
    }

    private void resolution() {
        if (!supports(1)) {
            pending("RESOLUÇÃO (TESTE)");
            return;
        }
        try {
            final int iIntValue = ((Number) invoke("com.blackcity.ui.Ajustes", "nAjuste", new Class[]{Integer.TYPE}, 1)).intValue();
            if (iIntValue < 20 || iIntValue > 100) {
                pending("RESOLUÇÃO (TESTE)");
                return;
            }
            LinearLayout linearLayoutRow = row("RESOLUÇÃO (TESTE)");
            SeekBar seekBar = new SeekBar(this.a);
            seekBar.setMax(80);
            seekBar.setProgress(iIntValue - 20);
            tint(seekBar);
            linearLayoutRow.addView(seekBar, new LinearLayout.LayoutParams(0, px(36.0f), 1.0f));
            final TextView textViewText = text(iIntValue + "%", 13.0f, WHITE, false);
            textViewText.setGravity(17);
            textViewText.setBackground(box(-14539998, 0, 7.0f));
            LinearLayout.LayoutParams layoutParamsLp = lp(62, 28);
            layoutParamsLp.leftMargin = px(8.0f);
            linearLayoutRow.addView(textViewText, layoutParamsLp);
            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.imperiocity.tools.ConfigNovo.3
                int next;

                {
                    this.next = iIntValue;
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                    this.next = i + 20;
                    textViewText.setText(this.next + "%");
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar2) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar2) {
                    try {
                        int iIntValue2 = ((Number) ConfigNovo.invoke("com.blackcity.ui.Ajustes", "nAjustar", new Class[]{Integer.TYPE, Integer.TYPE}, 1, Integer.valueOf(this.next))).intValue();
                        if (iIntValue2 >= 20 && iIntValue2 <= 100) {
                            seekBar2.setProgress(iIntValue2 - 20);
                            textViewText.setText(iIntValue2 + "%");
                            ConfigNovo.this.toast("Resolução experimental: confira o efeito no jogo.");
                            return;
                        }
                        ConfigNovo.this.toast("Resolução não foi aplicada pelo cliente.");
                        seekBar2.setProgress(iIntValue - 20);
                    } catch (Throwable th) {
                        Log.w("ImperioConfig", "resolucao", th);
                        ConfigNovo.this.toast("Não foi possível aplicar a resolução.");
                        seekBar2.setProgress(iIntValue - 20);
                    }
                }
            });
        } catch (Throwable th) {
            pending("RESOLUÇÃO (TESTE)");
        }
    }

    private LinearLayout row(String str) {
        LinearLayout linearLayoutHorizontal = horizontal();
        linearLayoutHorizontal.setGravity(16);
        linearLayoutHorizontal.addView(text(str, 14.0f, WHITE, true), new LinearLayout.LayoutParams(0, px(43.0f), 0.47f));
        LinearLayout linearLayoutHorizontal2 = horizontal();
        linearLayoutHorizontal2.setGravity(21);
        linearLayoutHorizontal.addView(linearLayoutHorizontal2, new LinearLayout.LayoutParams(0, px(43.0f), 0.53f));
        this.content.addView(linearLayoutHorizontal, lp(-1, 43));
        View view = new View(this.a);
        view.setBackgroundColor(LINE);
        this.content.addView(view, lp(-1, 1));
        return linearLayoutHorizontal2;
    }

    private void segmented(String str, final String str2, String[] strArr, int[] iArr, int i) {
        LinearLayout linearLayoutRow = row(str);
        boolean zSupports = supports(i);
        int i2 = get(str2, iArr[0]);
        for (int i3 = 0; i3 < strArr.length; i3++) {
            final int i4 = iArr[i3];
            TextView textViewText = text(strArr[i3], 13.0f, zSupports ? WHITE : MUTED, false);
            textViewText.setGravity(17);
            textViewText.setSingleLine(true);
            textViewText.setBackground(box((i4 == i2 && zSupports) ? -14469861 : -15592686, (i4 == i2 && zSupports) ? -12161252 : 0, 8.0f));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, px(28.0f), 1.0f);
            layoutParams.leftMargin = px(2.0f);
            linearLayoutRow.addView(textViewText, layoutParams);
            if (zSupports) {
                textViewText.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.ConfigNovo$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m15lambda$segmented$3$comimperiocitytoolsConfigNovo(str2, i4, view);
                    }
                });
            }
        }
        if (zSupports) {
            return;
        }
        linearLayoutRow.setAlpha(0.48f);
    }

    private void setup() throws Exception {
        invoke("com.blackcity.ui.Ajustes", ExifInterface.LONGITUDE_EAST, new Class[]{Activity.class}, this.a);
        try {
            invoke("com.blackcity.ui.e", DateTokenConverter.CONVERTER_KEY, new Class[0], new Object[0]);
        } catch (Throwable th) {
        }
    }

    private void show() {
        this.dialog = new Dialog(this.a, R.style.Theme.Black.NoTitleBar.Fullscreen);
        this.dialog.requestWindowFeature(1);
        LinearLayout linearLayoutVertical = vertical();
        linearLayoutVertical.setBackgroundColor(BG);
        linearLayoutVertical.setPadding(px(90.0f), px(8.0f), px(72.0f), px(10.0f));
        LinearLayout linearLayoutHorizontal = horizontal();
        linearLayoutHorizontal.setGravity(16);
        TextView textViewText = text("‹", 42.0f, WHITE, true);
        textViewText.setGravity(17);
        textViewText.setBackground(box(Color.rgb(75, 137, 43), 0, 2.0f));
        linearLayoutHorizontal.addView(textViewText, lp(106, 60));
        textViewText.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.ConfigNovo$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m16lambda$show$0$comimperiocitytoolsConfigNovo(view);
            }
        });
        TextView textViewText2 = text("CONFIGURAÇÕES", 27.0f, WHITE, true);
        LinearLayout.LayoutParams layoutParamsLp = lp(-2, -1);
        layoutParamsLp.leftMargin = px(24.0f);
        linearLayoutHorizontal.addView(textViewText2, layoutParamsLp);
        linearLayoutVertical.addView(linearLayoutHorizontal, lp(-1, 72));
        LinearLayout linearLayoutHorizontal2 = horizontal();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        layoutParams.topMargin = px(8.0f);
        linearLayoutVertical.addView(linearLayoutHorizontal2, layoutParams);
        this.side = vertical();
        LinearLayout.LayoutParams layoutParamsLp2 = lp(155, -1);
        layoutParamsLp2.rightMargin = px(62.0f);
        linearLayoutHorizontal2.addView(this.side, layoutParamsLp2);
        this.content = vertical();
        ScrollView scrollView = new ScrollView(this.a);
        scrollView.setFillViewport(false);
        scrollView.setBackgroundColor(0);
        scrollView.addView(this.content, new FrameLayout.LayoutParams(-1, -2));
        linearLayoutHorizontal2.addView(scrollView, new LinearLayout.LayoutParams(0, -1, 1.0f));
        this.dialog.setContentView(linearLayoutVertical);
        Window window = this.dialog.getWindow();
        if (window != null) {
            window.setFlags(1024, 1024);
            window.getDecorView().setSystemUiVisibility(5894);
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.getClass().getField("layoutInDisplayCutoutMode").setInt(attributes, 1);
                window.setAttributes(attributes);
            } catch (Throwable th) {
            }
        }
        this.dialog.show();
        Window window2 = this.dialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.color.black);
            window2.setLayout(-1, -1);
            window2.setFlags(1024, 1024);
            window2.getDecorView().setSystemUiVisibility(5894);
        }
        render();
    }

    private void slider(String str, final String str2, final int i, final int i2, final String str3, int i3, int i4) {
        LinearLayout linearLayoutRow = row(str);
        boolean zSupports = supports(i3);
        final int iMax = Math.max(i, Math.min(i2, get(str2, i4)));
        SeekBar seekBar = new SeekBar(this.a);
        seekBar.setMax(i2 - i);
        seekBar.setProgress(iMax - i);
        tint(seekBar);
        seekBar.setEnabled(zSupports);
        linearLayoutRow.addView(seekBar, new LinearLayout.LayoutParams(0, px(36.0f), 1.0f));
        final TextView textViewText = text(iMax + str3, 13.0f, zSupports ? WHITE : MUTED, false);
        textViewText.setGravity(17);
        textViewText.setBackground(box(-14539998, 0, 7.0f));
        LinearLayout.LayoutParams layoutParamsLp = lp(62, 28);
        layoutParamsLp.leftMargin = px(8.0f);
        linearLayoutRow.addView(textViewText, layoutParamsLp);
        if (!zSupports) {
            linearLayoutRow.setAlpha(0.48f);
        }
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.imperiocity.tools.ConfigNovo.1
            int next;

            {
                this.next = iMax;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i5, boolean z) {
                this.next = i5 + i;
                textViewText.setText(this.next + str3);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
                if (ConfigNovo.this.change(str2, this.next)) {
                    return;
                }
                int i5 = ConfigNovo.this.get(str2, iMax);
                seekBar2.setProgress(Math.max(0, Math.min(i2 - i, i5 - i)));
                textViewText.setText(i5 + str3);
            }
        });
    }

    private boolean supports(int i) {
        if (i == 0) {
            return true;
        }
        try {
            return ((Boolean) invoke("com.blackcity.ui.Ajustes", "N", new Class[]{Integer.TYPE}, Integer.valueOf(i))).booleanValue();
        } catch (Throwable th) {
            return false;
        }
    }

    private static int tamanho(int i, Activity activity, String str) {
        if (activity == null) {
            return i;
        }
        try {
            return Math.max(1, Math.round((Math.max(60, Math.min(200, activity.getSharedPreferences("imperio_tamanho_botoes", 0).getInt(str, 100))) * i) / 100.0f));
        } catch (Throwable th) {
            return i;
        }
    }

    private TextView text(String str, float f, int i, boolean z) {
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextColor(i);
        textView.setTextSize(0, px(f));
        textView.setTypeface(Typeface.create("sans-serif-condensed", z ? 1 : 0));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        return textView;
    }

    private void tint(SeekBar seekBar) {
        try {
            SeekBar.class.getMethod("setProgressTintList", ColorStateList.class).invoke(seekBar, ColorStateList.valueOf(GREEN));
            SeekBar.class.getMethod("setThumbTintList", ColorStateList.class).invoke(seekBar, ColorStateList.valueOf(WHITE));
            SeekBar.class.getMethod("setProgressBackgroundTintList", ColorStateList.class).invoke(seekBar, ColorStateList.valueOf(-10855846));
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toast(String str) {
        Toast.makeText(this.a, str, 0).show();
    }

    private void toggle(String str, final String str2, int i, final boolean z) {
        LinearLayout linearLayoutRow = row(str);
        boolean zSupports = supports(i);
        final boolean z2 = (get(str2, 0) != 0) ^ z;
        TextView textViewText = text(z2 ? "●" : "○", 26.0f, z2 ? GREEN : MUTED, true);
        textViewText.setGravity(17);
        textViewText.setBackground(box(-14802658, 0, 14.0f));
        linearLayoutRow.addView(textViewText, lp(50, 28));
        if (zSupports) {
            textViewText.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.ConfigNovo$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m17lambda$toggle$4$comimperiocitytoolsConfigNovo(str2, z2, z, view);
                }
            });
        } else {
            linearLayoutRow.setAlpha(0.48f);
        }
    }

    private LinearLayout vertical() {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    public static int voip(int i, Activity activity) {
        return tamanho(i, activity, "voip");
    }

    /* renamed from: lambda$editor$2$com-imperiocity-tools-ConfigNovo, reason: not valid java name */
    /* synthetic */ void m11lambda$editor$2$comimperiocitytoolsConfigNovo(View view) {
        try {
            if (!((Boolean) invoke("com.blackcity.ui.HudEditor", ExifInterface.GPS_DIRECTION_TRUE, new Class[]{Activity.class}, this.a)).booleanValue()) {
                toast("Entre no jogo para editar os botões.");
            } else {
                this.dialog.dismiss();
                invoke("com.blackcity.ui.HudEditor", "c", new Class[]{Activity.class}, this.a);
            }
        } catch (Throwable th) {
            Log.w("ImperioConfig", "editor", th);
            toast("Não foi possível abrir o editor.");
        }
    }

    /* renamed from: lambda$render$1$com-imperiocity-tools-ConfigNovo, reason: not valid java name */
    /* synthetic */ void m12lambda$render$1$comimperiocitytoolsConfigNovo(int i, View view) {
        this.tab = i;
        render();
    }

    /* renamed from: lambda$reset$5$com-imperiocity-tools-ConfigNovo, reason: not valid java name */
    /* synthetic */ void m13lambda$reset$5$comimperiocitytoolsConfigNovo(DialogInterface dialogInterface, int i) {
        for (String str : RESET[this.tab]) {
            if (supports(capability(str))) {
                change(str, defaultFor(str));
            }
        }
        render();
    }

    /* renamed from: lambda$reset$6$com-imperiocity-tools-ConfigNovo, reason: not valid java name */
    /* synthetic */ void m14lambda$reset$6$comimperiocitytoolsConfigNovo(View view) {
        new AlertDialog.Builder(this.a).setTitle("Restaurar padrões?").setMessage("Restaurar apenas as opções disponíveis desta aba? O limite padrão de FPS será 120.").setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).setPositiveButton("Restaurar", new DialogInterface.OnClickListener() { // from class: com.imperiocity.tools.ConfigNovo$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m13lambda$reset$5$comimperiocitytoolsConfigNovo(dialogInterface, i);
            }
        }).show();
    }

    /* renamed from: lambda$segmented$3$com-imperiocity-tools-ConfigNovo, reason: not valid java name */
    /* synthetic */ void m15lambda$segmented$3$comimperiocitytoolsConfigNovo(String str, int i, View view) {
        if (change(str, i)) {
            render();
        }
    }

    /* renamed from: lambda$show$0$com-imperiocity-tools-ConfigNovo, reason: not valid java name */
    /* synthetic */ void m16lambda$show$0$comimperiocitytoolsConfigNovo(View view) {
        this.dialog.dismiss();
    }

    /* renamed from: lambda$toggle$4$com-imperiocity-tools-ConfigNovo, reason: not valid java name */
    /* synthetic */ void m17lambda$toggle$4$comimperiocitytoolsConfigNovo(String str, boolean z, boolean z2, View view) {
        if (change(str, ((z ? 1 : 0) ^ (z2 ? 1 : 0)) ^ 1)) {
            render();
        }
    }
}
