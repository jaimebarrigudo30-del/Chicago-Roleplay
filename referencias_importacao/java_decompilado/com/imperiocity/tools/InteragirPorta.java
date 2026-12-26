package com.imperiocity.tools;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.io.InputStream;

/* loaded from: classes10.dex */
public final class InteragirPorta {
    private static Bitmap door;
    private static volatile String caption = "";
    private static final Paint paint = new Paint(3);
    private static final Paint textPaint = new Paint(3);

    public static boolean desenhar(View view, Canvas canvas, float f, float f2) {
        if (f2 < 0.001f || f <= 0.0f) {
            return true;
        }
        try {
            float width = view.getWidth() / 2.0f;
            float fMin = Math.min(1.0f, Math.max(0.0f, f2)) * f;
            if ("IC_ACOES".equals(caption)) {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(-435608549);
                float f3 = fMin * 0.93f;
                canvas.drawCircle(width, f, f3, paint);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(1.0f, 0.045f * f));
                paint.setColor(-1906460);
                canvas.drawCircle(width, f, f3, paint);
                paint.setStyle(Paint.Style.FILL);
                textPaint.setColor(-1);
                textPaint.setTextAlign(Paint.Align.CENTER);
                textPaint.setFakeBoldText(true);
                textPaint.setShadowLayer(2.0f, 0.0f, 1.0f, ViewCompat.MEASURED_STATE_MASK);
                textPaint.setTextSize(Math.max(8.0f, 0.36f * f));
                canvas.drawText("Pressione", width, f - (0.04f * f), textPaint);
                textPaint.setTextSize(Math.max(7.0f, 0.23f * f));
                canvas.drawText("para ações", width, f + (0.28f * f), textPaint);
                return true;
            }
            if (door == null) {
                InputStream inputStreamOpen = view.getContext().getAssets().open("bc_hud/acao_porta.png");
                try {
                    door = BitmapFactory.decodeStream(inputStreamOpen);
                    inputStreamOpen.close();
                } catch (Throwable th) {
                    inputStreamOpen.close();
                    throw th;
                }
            }
            if (door == null) {
                return false;
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(-1);
            canvas.drawBitmap(door, (Rect) null, new RectF(width - fMin, f - fMin, width + fMin, fMin + f), paint);
            if (!caption.isEmpty()) {
                textPaint.setColor(-1);
                textPaint.setTextAlign(Paint.Align.CENTER);
                textPaint.setTextSize(Math.max(10.0f, 0.37f * f));
                textPaint.setFakeBoldText(true);
                textPaint.setShadowLayer(3.0f, 0.0f, 1.0f, ViewCompat.MEASURED_STATE_MASK);
                canvas.drawText(caption, width, f * 2.48f, textPaint);
            }
            return true;
        } catch (Throwable th2) {
            return false;
        }
    }

    public static String normalizar(String str) {
        int iIndexOf;
        if (str == null) {
            return null;
        }
        String strReplace = str.trim().replace("Â§", "§");
        if (strReplace.startsWith("[") && (iIndexOf = strReplace.indexOf("] ")) > 0 && iIndexOf < 12) {
            strReplace = strReplace.substring(iIndexOf + 2);
        }
        while (strReplace.length() >= 8 && strReplace.charAt(0) == '{' && strReplace.charAt(7) == '}') {
            boolean z = true;
            for (int i = 1; i < 7; i++) {
                if (Character.digit(strReplace.charAt(i), 16) < 0) {
                    z = false;
                }
            }
            if (!z) {
                break;
            }
            strReplace = strReplace.substring(8);
        }
        if (strReplace.contains("§HUD§")) {
            if (strReplace.contains("\"it\":\"\"")) {
                caption = "";
            } else if (strReplace.contains("\"ia\":\"/interagir\"") && strReplace.contains("\"it\":\"INTERAGIR\"")) {
                caption = "IC_ACOES";
            } else if (strReplace.contains("\"ia\":\"/obraacao\"") && strReplace.contains("\"it\":\"INTERAGIR\"")) {
                caption = "INTERAGIR";
            }
            return str;
        }
        if (!strReplace.startsWith("§ACAO§")) {
            return str;
        }
        String strSubstring = strReplace.substring(6);
        if (strSubstring.equals("0")) {
            caption = "";
            return "§HUD§{\"it\":\"\"}";
        }
        if (strSubstring.startsWith("1|obra|")) {
            caption = "INTERAGIR";
            return "§HUD§{\"it\":\"INTERAGIR\",\"ii\":\"porta\",\"ia\":\"/obraacao\"}";
        }
        if (strSubstring.startsWith("1|entrar|")) {
            caption = "ENTRAR";
            return "§HUD§{\"it\":\"ENTRAR\",\"ii\":\"porta\",\"ia\":\"/entrar\"}";
        }
        if (!strSubstring.startsWith("1|sair|")) {
            return str;
        }
        caption = "SAIR";
        return "§HUD§{\"it\":\"SAIR\",\"ii\":\"porta\",\"ia\":\"/sair\"}";
    }
}
