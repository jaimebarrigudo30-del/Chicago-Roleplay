package com.imperiocity.tools;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import ch.qos.logback.core.CoreConstants;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* loaded from: classes32.dex */
public final class DinheiroAnimado {
    private static WeakReference<View> anchorRef = new WeakReference<>(null);
    private static boolean known;
    private static int last;

    public static void update(int i, View view) {
        if (view == null || i == Integer.MIN_VALUE) {
            return;
        }
        try {
            if (anchorRef.get() != view) {
                anchorRef = new WeakReference<>(view);
                known = false;
            }
            if (!known) {
                last = i;
                known = true;
                return;
            }
            long j = i - last;
            last = i;
            if (j <= 0) {
                return;
            }
            View rootView = view.getRootView();
            if ((rootView instanceof FrameLayout) && view.isShown()) {
                final FrameLayout frameLayout = (FrameLayout) rootView;
                final TextView textView = new TextView(view.getContext());
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setGroupingSeparator(CoreConstants.DOT);
                textView.setText("+R$ " + new DecimalFormat("#,##0", decimalFormatSymbols).format(j));
                textView.setTextColor(Color.rgb(97, 255, 100));
                textView.setTypeface(Typeface.DEFAULT, 1);
                textView.setTextSize(11.0f);
                textView.setShadowLayer(2.0f, 0.0f, 1.0f, ViewCompat.MEASURED_STATE_MASK);
                textView.setClickable(false);
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr);
                frameLayout.getLocationOnScreen(iArr2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                textView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int iMax = Math.max(0, iArr[0] - iArr2[0]);
                int iMax2 = Math.max(0, iArr[1] - iArr2[1]);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = iMax;
                layoutParams.topMargin = iMax2;
                frameLayout.addView(textView, layoutParams);
                textView.animate().translationY(-(view.getResources().getDisplayMetrics().density * 28.0f)).alpha(0.0f).setDuration(1200L).withEndAction(new Runnable() { // from class: com.imperiocity.tools.DinheiroAnimado.1
                    @Override // java.lang.Runnable
                    public void run() {
                        frameLayout.removeView(textView);
                    }
                }).start();
            }
        } catch (Throwable th) {
        }
    }
}
