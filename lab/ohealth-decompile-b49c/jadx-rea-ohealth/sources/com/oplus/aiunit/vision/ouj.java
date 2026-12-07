package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.widget.TextView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class ouj {
    public static SpannableString a(View view, String str, SpannableString spannableString, int i, int i2) {
        if (TextUtils.isEmpty(spannableString)) {
            return new SpannableString("");
        }
        String strF = f(str);
        Context context = view != null ? view.getContext() : bt.j().l();
        if (context == null) {
            context = jf8.a();
        }
        if (i != 0) {
            spannableString.setSpan(new TextAppearanceSpan(context, i), 0, spannableString.length(), 33);
        }
        try {
            Matcher matcher = Pattern.compile(strF, 2).matcher(spannableString);
            while (matcher.find()) {
                spannableString.setSpan(new TextAppearanceSpan(context, i2), matcher.start(), matcher.end(), 33);
            }
        } catch (Exception e) {
            iha.i(e);
        }
        if (view instanceof TextView) {
            ((TextView) view).setText(spannableString);
        }
        return spannableString;
    }

    public static SpannableString b(View view, String str, String str2, int i) {
        SpannableString spannableStringD = d(str, str2, i);
        if (view instanceof TextView) {
            ((TextView) view).setText(spannableStringD);
        }
        return spannableStringD;
    }

    public static SpannableString c(String str, SpannableString spannableString, int i) {
        return a(null, str, spannableString, 0, i);
    }

    public static SpannableString d(String str, String str2, int i) {
        return c(str, new SpannableString(str2), i);
    }

    public static String e(String str) {
        return "(" + str + ")";
    }

    public static String f(String str) {
        return e(str);
    }
}
