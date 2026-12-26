package com.imperiocity.tools;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;

/* loaded from: classes5.dex */
public final class ChatCor {
    public static CharSequence formatar(String str) {
        SpannableString spannableString = new SpannableString(str);
        int i = 0;
        while (true) {
            int iIndexOf = str.indexOf("[ERRO]", i);
            if (iIndexOf < 0) {
                return spannableString;
            }
            int i2 = iIndexOf + 6;
            spannableString.setSpan(new ForegroundColorSpan(-838861), iIndexOf, i2, 33);
            i = i2;
        }
    }
}
