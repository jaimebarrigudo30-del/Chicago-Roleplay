package com.imperiocity.tools;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes42.dex */
public final class ChatBola {
    private static final String CLS = "com.blackcity.ui.ChatAbasNativo";
    private static final String TAG = "ICChatBola";
    private static final String VERSAO = "2.76 (288)";
    private static TextView aplicada;
    private static Field fR;
    private static Field fS;
    private static Handler handler;
    private static Method mE;
    private static int tentativas;

    private ChatBola() {
    }

    private static void estilizar(final TextView textView) {
        float f = textView.getResources().getDisplayMetrics().density;
        int iRound = Math.round(21.0f * f);
        try {
            textView.setText("<");
            textView.setTextSize(2, 16.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setGravity(17);
            textView.setIncludeFontPadding(false);
            textView.setPadding(0, 0, 0, 0);
            textView.setTextColor(-1);
            textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            textView.setCompoundDrawables(null, null, null, null);
            textView.setCompoundDrawablePadding(0);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(ViewCompat.MEASURED_STATE_MASK);
            gradientDrawable.setStroke(Math.max(1, Math.round(f)), 1728053247);
            textView.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iRound, iRound);
            layoutParams.leftMargin = Math.round(f * 12.0f);
            layoutParams.gravity = 16;
            textView.setLayoutParams(layoutParams);
            textView.setMinimumWidth(0);
            textView.setMinimumHeight(0);
            textView.setClickable(true);
            textView.setFocusable(false);
            textView.setFocusableInTouchMode(false);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.ChatBola.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        ChatBola.mE.invoke(null, new Object[0]);
                    } catch (Throwable th) {
                        Log.w(ChatBola.TAG, "toggle: " + th);
                    }
                    ChatBola.sincronizar(textView, true);
                }
            });
            aplicada = textView;
            sincronizar(textView, true);
            Log.i(TAG, "bolinha preta aplicada (oculto=" + oculto() + ")");
        } catch (Throwable th) {
            Log.w(TAG, "estilizar: " + th);
        }
    }

    public static void iniciar(Context context) {
        if (handler != null) {
            return;
        }
        try {
            Class<?> cls = Class.forName(CLS);
            fS = cls.getField("s");
            fR = cls.getField("r");
            mE = cls.getMethod("e", new Class[0]);
            handler = new Handler(Looper.getMainLooper());
            Log.i(TAG, "=== ICChatBola v3.01 (313) ===");
            skin282(context);
            handler.postDelayed(new Runnable() { // from class: com.imperiocity.tools.ChatBola.1
                @Override // java.lang.Runnable
                public void run() {
                    ChatBola.tick();
                }
            }, 1200L);
        } catch (Throwable th) {
            Log.w(TAG, "chat nativo nao encontrado: " + th);
        }
    }

    private static boolean oculto() {
        try {
            return fR.getBoolean(null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sincronizar(TextView textView, boolean z) {
        try {
            CharSequence text = textView.getText();
            if (text == null || text.length() != 1 || text.charAt(0) != '<') {
                textView.setText("<");
            }
            textView.setCompoundDrawables(null, null, null, null);
            float f = oculto() ? 90.0f : -90.0f;
            textView.animate().cancel();
            if (z) {
                textView.setRotation(f);
            } else if (Math.abs(textView.getRotation() - f) > 0.5f) {
                textView.animate().rotation(f).setDuration(160L).start();
            }
        } catch (Throwable th) {
            Log.w(TAG, "sincronizar: " + th);
        }
    }

    private static void skin282(final Context context) {
        try {
            Thread thread = new Thread(new Runnable() { // from class: com.imperiocity.tools.ChatBola.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(1500L);
                    } catch (Throwable unused) {
                    }
                    try {
                        Log.i(ChatBola.TAG, "skin282 executada (retorno=" + Class.forName("com.imperiocity.tools.Skin282").getMethod("aplicar", Context.class).invoke(null, context) + ")");
                    } catch (Throwable th) {
                        Log.w(ChatBola.TAG, "skin282: " + th);
                    }
                }
            }, "ic-skin282");
            thread.setDaemon(true);
            thread.start();
        } catch (Throwable th) {
            Log.w(TAG, "skin282 thread: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tick() {
        try {
            Object obj = fS.get(null);
            if (obj instanceof TextView) {
                TextView textView = (TextView) obj;
                if (textView != aplicada) {
                    estilizar(textView);
                } else {
                    sincronizar(textView, false);
                }
            }
        } catch (Throwable th) {
            Log.w(TAG, "tick: " + th);
        }
        tentativas++;
        Handler handler2 = handler;
        if (handler2 != null) {
            handler2.postDelayed(new Runnable() { // from class: com.imperiocity.tools.ChatBola.3
                @Override // java.lang.Runnable
                public void run() {
                    ChatBola.tick();
                }
            }, tentativas < 400 ? 700L : 2500L);
        }
    }
}
