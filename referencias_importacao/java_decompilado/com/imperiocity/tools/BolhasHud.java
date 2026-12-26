package com.imperiocity.tools;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.blackcity.ui.EstadoBolhasIC;

/* loaded from: classes54.dex */
public final class BolhasHud {
    private static final String MARKER = "imperio_bolhas_v1";
    private static final String TAG = "ICBolhasHud";

    private static final class Bubble extends View {
        private final View chat;
        private final boolean coin;
        private final Paint p;

        Bubble(Activity activity, boolean z, View view) {
            super(activity);
            this.p = new Paint(1);
            this.coin = z;
            this.chat = view;
            setLayerType(1, null);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float fMin = Math.min(getWidth(), getHeight());
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            float f = 0.46f * fMin;
            this.p.reset();
            this.p.setAntiAlias(true);
            if (!this.coin) {
                this.p.setColor(Color.argb(170, 0, 0, 0));
                this.p.setStyle(Paint.Style.FILL);
                canvas.drawCircle(width, height, f, this.p);
                this.p.setColor(-1);
                this.p.setStyle(Paint.Style.STROKE);
                this.p.setStrokeWidth(0.085f * fMin);
                this.p.setStrokeCap(Paint.Cap.ROUND);
                this.p.setStrokeJoin(Paint.Join.ROUND);
                Path path = new Path();
                if (this.chat.getVisibility() != 0) {
                    float f2 = 0.22f * fMin;
                    float f3 = height - (0.09f * fMin);
                    path.moveTo(width - f2, f3);
                    path.lineTo(width, height + (fMin * 0.11f));
                    path.lineTo(width + f2, f3);
                } else {
                    float f4 = 0.22f * fMin;
                    float f5 = (0.09f * fMin) + height;
                    path.moveTo(width - f4, f5);
                    path.lineTo(width, height - (fMin * 0.11f));
                    path.lineTo(width + f4, f5);
                }
                canvas.drawPath(path, this.p);
                return;
            }
            float f6 = 0.025f * fMin;
            this.p.setShadowLayer(0.035f * fMin, 0.0f, f6, Color.argb(150, 0, 0, 0));
            this.p.setColor(-12316315);
            canvas.drawCircle(width, height, f, this.p);
            this.p.clearShadowLayer();
            this.p.setShader(new RadialGradient(width - (0.17f * fMin), height - (0.2f * fMin), f * 1.45f, new int[]{-4306689, -8511280, -11530093}, (float[]) null, Shader.TileMode.CLAMP));
            float f7 = f * 0.91f;
            canvas.drawCircle(width, height, f7, this.p);
            this.p.setShader(null);
            this.p.setColor(-12842398);
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setStrokeWidth(f6);
            canvas.drawCircle(width, height, f7, this.p);
            this.p.setStyle(Paint.Style.FILL);
            this.p.setTypeface(Typeface.create(Typeface.SERIF, 1));
            this.p.setTextAlign(Paint.Align.CENTER);
            this.p.setColor(-928513);
            this.p.setShadowLayer(f6, 0.0f, 0.015f * fMin, -10608256);
            this.p.setTextSize(0.21f * fMin);
            canvas.drawText("IMPÉRIO", width, (0.01f * fMin) + height, this.p);
            this.p.setTextSize(0.19f * fMin);
            canvas.drawText("coin", width, height + (fMin * 0.23f), this.p);
            this.p.clearShadowLayer();
        }
    }

    private BolhasHud() {
    }

    public static void atualizar(FrameLayout frameLayout) {
        if (frameLayout != null) {
            try {
                int i = EstadoBolhasIC.jogando() ? 0 : 8;
                View viewFindViewWithTag = frameLayout.findViewWithTag(MARKER);
                if (viewFindViewWithTag != null && i != viewFindViewWithTag.getVisibility()) {
                    viewFindViewWithTag.setVisibility(i);
                }
                View viewFindViewWithTag2 = frameLayout.findViewWithTag("imperio_coin_v1");
                if (viewFindViewWithTag2 == null || i == viewFindViewWithTag2.getVisibility()) {
                    return;
                }
                viewFindViewWithTag2.setVisibility(i);
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int clamp(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static void instalar(final Activity activity, final FrameLayout frameLayout, final View view) {
        if (activity == null || frameLayout == null || view == null) {
            return;
        }
        try {
            if (frameLayout.findViewWithTag(MARKER) != null) {
                return;
            }
            final Bubble bubble = new Bubble(activity, false, view);
            bubble.setTag(MARKER);
            bubble.setContentDescription("Ocultar chat");
            bubble.setClickable(true);
            bubble.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.BolhasHud.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    try {
                        boolean z = view.getVisibility() == 0;
                        view.setVisibility(z ? 8 : 0);
                        bubble.setContentDescription(z ? "Mostrar chat" : "Ocultar chat");
                        bubble.invalidate();
                    } catch (Throwable th) {
                        Log.w(BolhasHud.TAG, "alternar chat", th);
                    }
                }
            });
            final Bubble bubble2 = new Bubble(activity, true, view);
            bubble.setVisibility(8);
            bubble2.setVisibility(8);
            bubble2.setTag("imperio_coin_v1");
            bubble2.setContentDescription("Império Coin: decoração");
            bubble2.setClickable(false);
            bubble2.setFocusable(false);
            frameLayout.addView(bubble, new FrameLayout.LayoutParams(1, 1, 51));
            frameLayout.addView(bubble2, new FrameLayout.LayoutParams(1, 1, 51));
            final Runnable runnable = new Runnable() { // from class: com.imperiocity.tools.BolhasHud.2
                @Override // java.lang.Runnable
                public void run() {
                    int width = frameLayout.getWidth();
                    int height = frameLayout.getHeight();
                    if (width <= 0 || height <= 0) {
                        return;
                    }
                    float f = activity.getResources().getDisplayMetrics().density;
                    float f2 = height;
                    int iClamp = BolhasHud.clamp(Math.round(0.055f * f2), Math.round(24.0f * f), Math.round(36.0f * f));
                    int iClamp2 = BolhasHud.clamp(Math.round(0.135f * f2), Math.round(35.0f * f), Math.round(f * 72.0f));
                    float f3 = width;
                    int iClamp3 = BolhasHud.clamp(Math.round((0.76f * f3) - (iClamp / 2.0f)), 0, Math.max(0, width - iClamp));
                    int iClamp4 = BolhasHud.clamp(Math.round(0.025f * f2), 0, Math.max(0, height - iClamp));
                    int iClamp5 = BolhasHud.clamp(Math.round((f3 * 0.92f) - (iClamp2 / 2.0f)), 0, Math.max(0, width - iClamp2));
                    int iClamp6 = BolhasHud.clamp(Math.round(f2 * 0.09f), 0, Math.max(0, height - iClamp2));
                    BolhasHud.position(bubble, iClamp, iClamp3, iClamp4);
                    BolhasHud.position(bubble2, iClamp2, iClamp5, iClamp6);
                }
            };
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.imperiocity.tools.BolhasHud.3
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                        return;
                    }
                    runnable.run();
                }
            });
            frameLayout.post(runnable);
        } catch (Throwable th) {
            Log.w(TAG, "instalar", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void position(View view, int i, int i2, int i3) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams.width == i && layoutParams.height == i && layoutParams.leftMargin == i2 && layoutParams.topMargin == i3) {
            return;
        }
        layoutParams.width = i;
        layoutParams.height = i;
        layoutParams.leftMargin = i2;
        layoutParams.topMargin = i3;
        view.setLayoutParams(layoutParams);
    }
}
