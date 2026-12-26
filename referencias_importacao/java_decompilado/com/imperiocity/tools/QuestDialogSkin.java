package com.imperiocity.tools;

import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* loaded from: classes56.dex */
public final class QuestDialogSkin {
    private static int firstColumn;
    private static ColorStateList[] savedColors;
    private static float[] savedSizes;
    private static int screenH;
    private static WeakReference<Object> currentAdapter = new WeakReference<>(null);
    private static WeakReference<Object> savedManager = new WeakReference<>(null);

    private QuestDialogSkin() {
    }

    public static void apply(Object obj) {
        try {
            if (field(obj, "mCurrentDialogId").getInt(obj) == 9793 && field(obj, "mDialogStyle").getInt(obj) == 5) {
                View view = (View) get(obj, "mMainLayout");
                View view2 = (View) get(obj, "mDialogBody");
                View view3 = (View) get(obj, "mDialogListLayout");
                Object obj2 = get(obj, "mListAdapter");
                TextView[] textViewArr = (TextView[]) get(obj, "mDialogTabField");
                if (view != null && view2 != null && view3 != null && obj2 != null && textViewArr != null && textViewArr.length >= 2) {
                    int width = view.getRootView().getWidth();
                    int height = view.getRootView().getHeight();
                    if (width <= 0 || height <= 0) {
                        width = view.getResources().getDisplayMetrics().widthPixels;
                        height = view.getResources().getDisplayMetrics().heightPixels;
                    }
                    if (width > 0 && height > 0) {
                        if (height <= width) {
                            int i = height;
                            height = width;
                            width = i;
                        }
                        screenH = width;
                        float f = height;
                        firstColumn = Math.round(0.22f * f);
                        currentAdapter = new WeakReference<>(obj2);
                        savedManager = new WeakReference<>(obj);
                        savedSizes = new float[textViewArr.length];
                        savedColors = new ColorStateList[textViewArr.length];
                        for (int i2 = 0; i2 < textViewArr.length; i2++) {
                            if (textViewArr[i2] != null) {
                                savedSizes[i2] = textViewArr[i2].getTextSize();
                                savedColors[i2] = textViewArr[i2].getTextColors();
                            }
                        }
                        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                        float f2 = width;
                        layoutParams.height = Math.round(0.56f * f2);
                        view3.setLayoutParams(layoutParams);
                        int[] iArr = (int[]) get(obj2, "mTabSizes");
                        iArr[0] = firstColumn;
                        iArr[1] = Math.round(f * 0.15f);
                        integer(obj2, "mFieldsCount", 2);
                        bool(obj2, "mbSkip", true);
                        textViewArr[0].setText("Missão");
                        textViewArr[1].setText("Status");
                        for (int i3 = 0; i3 < 2; i3++) {
                            textViewArr[i3].setTextSize(0, 0.023f * f2);
                            textViewArr[i3].setTextColor(-1);
                        }
                        View viewFind = find(view, "dialog_caption");
                        if (viewFind instanceof TextView) {
                            TextView textView = (TextView) viewFind;
                            String strReplace = textView.getText().toString().replace("Missoes", "Missões");
                            SpannableString spannableString = new SpannableString(strReplace);
                            int iIndexOf = strReplace.indexOf(40);
                            if (iIndexOf >= 0) {
                                spannableString.setSpan(new ForegroundColorSpan(-7104356), iIndexOf, strReplace.length(), 0);
                            }
                            textView.setText(spannableString);
                        }
                        View viewFind2 = find(view, "button_positive_text");
                        if ((viewFind2 instanceof TextView) && "Proximo".contentEquals(((TextView) viewFind2).getText())) {
                            ((TextView) viewFind2).setText("Próximo");
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("ICQuestSkin", "aplicar", th);
        }
    }

    private static void bool(Object obj, String str, boolean z) throws Exception {
        field(obj, str).setBoolean(obj, z);
    }

    private static Field field(Object obj, String str) throws Exception {
        Field declaredField = obj.getClass().getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField;
    }

    private static View find(View view, String str) {
        int identifier = view.getResources().getIdentifier(str, "id", view.getContext().getPackageName());
        if (identifier == 0) {
            return null;
        }
        return view.findViewById(identifier);
    }

    private static Object get(Object obj, String str) throws Exception {
        return field(obj, str).get(obj);
    }

    private static void integer(Object obj, String str, int i) throws Exception {
        field(obj, str).setInt(obj, i);
    }

    public static void reset(Object obj) {
        try {
            currentAdapter = new WeakReference<>(null);
            if (savedManager.get() == obj && savedSizes != null) {
                TextView[] textViewArr = (TextView[]) get(obj, "mDialogTabField");
                for (int i = 0; i < textViewArr.length && i < savedSizes.length; i++) {
                    if (textViewArr[i] != null) {
                        textViewArr[i].setTextSize(0, savedSizes[i]);
                        textViewArr[i].setTextColor(savedColors[i]);
                    }
                }
            }
            savedManager = new WeakReference<>(null);
            savedSizes = null;
            savedColors = null;
        } catch (Throwable th) {
            Log.w("ICQuestSkin", "restaurar", th);
        }
    }

    public static void row(Object obj, Object obj2) {
        if (obj != currentAdapter.get()) {
            return;
        }
        try {
            TextView[] textViewArr = (TextView[]) get(obj2, "mFields");
            if (textViewArr != null && textViewArr.length >= 2) {
                View view = (View) obj2.getClass().getMethod("getMView", new Class[0]).invoke(obj2, new Object[0]);
                int iMax = Math.max(1, Math.round(screenH * 0.075f));
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null && layoutParams.height != iMax) {
                    layoutParams.height = iMax;
                    view.setLayoutParams(layoutParams);
                }
                for (int i = 0; i < 2; i++) {
                    TextView textView = textViewArr[i];
                    if (textView != null) {
                        textView.setTextSize(0, screenH * 0.021f);
                        int iMax2 = Math.max(0, (iMax - textView.getLineHeight()) / 2);
                        textView.setPadding(textView.getPaddingLeft(), iMax2, textView.getPaddingRight(), iMax2);
                        if (i == 0) {
                            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                            if (layoutParams2 != null && layoutParams2.width != firstColumn) {
                                layoutParams2.width = firstColumn;
                                textView.setLayoutParams(layoutParams2);
                            }
                            textView.setTextColor(-1);
                        } else {
                            textView.setTextColor(textView.getText().toString().equalsIgnoreCase("Concluido") ? -13127305 : -6641494);
                        }
                        String strReplace = textView.getText().toString().replace("Cartao Bancario", "Cartão Bancário").replace("Nao concluido", "Não concluído").replace("Concluido", "Concluído").replace("Indisponivel", "Indisponível").replace("Publico", "Público");
                        if (!strReplace.contentEquals(textView.getText())) {
                            textView.setText(strReplace);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("ICQuestSkin", "linha", th);
        }
    }
}
