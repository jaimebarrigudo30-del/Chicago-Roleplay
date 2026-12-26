package com.imperiocity.tools;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.blackcity.ui.g;

/* loaded from: classes55.dex */
public final class QuestHud {
    private static final String MARK = "imperio_quest_button_1";
    private static final String TAG = "ICQuestHud";

    private static final class Button extends View {
        private final Paint p;

        Button(Activity activity) {
            super(activity);
            this.p = new Paint(1);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float width = getWidth();
            float height = getHeight();
            this.p.setStyle(Paint.Style.FILL);
            this.p.setShader(new LinearGradient(0.0f, 0.0f, width, 0.0f, -1256515809, -1247987609, Shader.TileMode.CLAMP));
            float f = height * 0.12f;
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, width, height), f, f, this.p);
            this.p.setShader(null);
            float f2 = width * 0.18f;
            float f3 = height * 0.5f;
            float f4 = height * 0.45f;
            this.p.setColor(-1);
            this.p.setStrokeWidth(Math.max(1.0f, 0.045f * height));
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setStrokeJoin(Paint.Join.ROUND);
            float f5 = 0.32f * f4;
            RectF rectF = new RectF(f2 - f5, f3 - (0.38f * f4), f5 + f2, (0.42f * f4) + f3);
            float f6 = 0.025f * height;
            canvas.drawRoundRect(rectF, f6, f6, this.p);
            float f7 = 0.17f * f4;
            canvas.drawRoundRect(new RectF(f2 - f7, f3 - (0.47f * f4), f7 + f2, f3 - (0.3f * f4)), f6, f6, this.p);
            float f8 = f2 - (0.19f * f4);
            float f9 = f3 - (0.08f * f4);
            float f10 = f2 + (0.18f * f4);
            canvas.drawLine(f8, f9, f10, f9, this.p);
            float f11 = f3 + (f4 * 0.12f);
            canvas.drawLine(f8, f11, f10, f11, this.p);
            this.p.setStyle(Paint.Style.FILL);
            this.p.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            this.p.setTextAlign(Paint.Align.LEFT);
            this.p.setTextSize(height * 0.4f);
            Paint.FontMetrics fontMetrics = this.p.getFontMetrics();
            canvas.drawText("Quests", width * 0.35f, ((height - fontMetrics.ascent) - fontMetrics.descent) / 2.0f, this.p);
        }
    }

    private QuestHud() {
    }

    public static void instalar(Activity activity, final View view) {
        if (activity == null || view == null) {
            return;
        }
        try {
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup.findViewWithTag(MARK) != null) {
                    return;
                }
                final Button button = new Button(activity);
                button.setTag(MARK);
                button.setClickable(true);
                button.setContentDescription("Abrir missões");
                button.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.QuestHud.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        try {
                            g.A0("/quests");
                        } catch (Throwable th) {
                            Log.w(QuestHud.TAG, "abrir quests", th);
                        }
                    }
                });
                viewGroup.addView(button, new ViewGroup.LayoutParams(1, 1));
                final Runnable runnable = new Runnable() { // from class: com.imperiocity.tools.QuestHud.2
                    @Override // java.lang.Runnable
                    public void run() {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width <= 0 || height <= 0) {
                            return;
                        }
                        float f = width;
                        int iRound = Math.round(0.92f * f);
                        int iMax = Math.max(2, Math.round(0.04f * f));
                        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
                        if (layoutParams.width != iRound || layoutParams.height != height) {
                            layoutParams.width = iRound;
                            layoutParams.height = height;
                            button.setLayoutParams(layoutParams);
                        }
                        button.setX(view.getX() + f + iMax);
                        button.setY(view.getY());
                    }
                };
                View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.imperiocity.tools.QuestHud.3
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        runnable.run();
                    }
                };
                view.addOnLayoutChangeListener(onLayoutChangeListener);
                viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
                button.post(runnable);
            }
        } catch (Throwable th) {
            Log.w(TAG, "instalar", th);
        }
    }
}
