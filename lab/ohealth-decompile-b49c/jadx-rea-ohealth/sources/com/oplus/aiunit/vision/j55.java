package com.oplus.aiunit.vision;

import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;

/* loaded from: classes10.dex */
public class j55 {
    public static String a(int i, boolean z) {
        if (i <= 0 && z) {
            return String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour), "-- ");
        }
        if (i % 60 > 0) {
            return String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour), ay8.a.a((int) (Math.floor((i / 60.0f) * 10.0d) / 10.0d)));
        }
        return String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour), ay8.a.a(i / 60));
    }

    public static String b(long j) {
        return c(j, false);
    }

    public static String c(long j, boolean z) {
        if (j <= 0 && z) {
            return String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_minute), "-- ");
        }
        if (j < 60) {
            return String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_minute), ay8.a.a((int) j));
        }
        long j2 = j / 60;
        long j3 = j % 60;
        if (j3 <= 0) {
            return String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour), ay8.a.a((int) j2));
        }
        String string = jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour_minute);
        ay8 ay8Var = ay8.a;
        return String.format(string, ay8Var.a((int) j2), ay8Var.a((int) j3));
    }

    public static SpannableString d(long j, float f, int i, boolean z, int i2) {
        return e(j, f, i, z, i2, false);
    }

    public static SpannableString e(long j, float f, int i, boolean z, int i2, boolean z2) {
        if (!z ? j >= 0 : j > 0) {
            if (z2) {
                String str = String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_minute), "--");
                int iIndexOf = str.indexOf("--");
                int i3 = iIndexOf + 2;
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iIndexOf, i3, 33);
                spannableString.setSpan(new TextAppearanceSpan(jf8.a(), i), iIndexOf, i3, 33);
                spannableString.setSpan(new StyleSpan(i2), iIndexOf, i3, 33);
                return spannableString;
            }
            String str2 = String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour_minute), "--", "--");
            int iIndexOf2 = str2.indexOf("--");
            int i4 = iIndexOf2 + 2;
            int iLastIndexOf = str2.lastIndexOf("--");
            int i5 = iLastIndexOf + 2;
            SpannableString spannableString2 = new SpannableString(str2);
            spannableString2.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iIndexOf2, i4, 33);
            spannableString2.setSpan(new TextAppearanceSpan(jf8.a(), i), iIndexOf2, i4, 33);
            spannableString2.setSpan(new StyleSpan(i2), iIndexOf2, i4, 33);
            spannableString2.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iLastIndexOf, i5, 33);
            spannableString2.setSpan(new TextAppearanceSpan(jf8.a(), i), iLastIndexOf, i5, 33);
            spannableString2.setSpan(new StyleSpan(i2), iLastIndexOf, i5, 33);
            return spannableString2;
        }
        if (j < 60) {
            String strA = ay8.a.a((int) j);
            String str3 = String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_minute), strA);
            int iIndexOf3 = str3.indexOf(strA);
            int length = strA.length() + iIndexOf3;
            SpannableString spannableString3 = new SpannableString(str3);
            spannableString3.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iIndexOf3, length, 33);
            spannableString3.setSpan(new StyleSpan(i2), iIndexOf3, length, 33);
            spannableString3.setSpan(new TextAppearanceSpan(jf8.a(), i), 0, strA.length(), 33);
            spannableString3.setSpan(new StyleSpan(i2), 0, strA.length(), 33);
            return spannableString3;
        }
        long j2 = j % 60;
        ay8 ay8Var = ay8.a;
        String strA2 = ay8Var.a(((int) j) / 60);
        String strA3 = ay8Var.a((int) j2);
        if (j2 <= 0) {
            String str4 = String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour), strA2);
            int iIndexOf4 = str4.indexOf(strA2);
            int length2 = strA2.length() + iIndexOf4;
            SpannableString spannableString4 = new SpannableString(str4);
            spannableString4.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iIndexOf4, length2, 33);
            spannableString4.setSpan(new TextAppearanceSpan(jf8.a(), i), iIndexOf4, length2, 33);
            spannableString4.setSpan(new StyleSpan(i2), iIndexOf4, length2, 33);
            return spannableString4;
        }
        String str5 = String.format(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour_minute), strA2, strA3);
        int iIndexOf5 = str5.indexOf(strA2);
        int length3 = strA2.length() + iIndexOf5;
        int iLastIndexOf2 = str5.lastIndexOf(strA3);
        int length4 = strA3.length() + iLastIndexOf2;
        SpannableString spannableString5 = new SpannableString(str5);
        spannableString5.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iIndexOf5, length3, 33);
        spannableString5.setSpan(new TextAppearanceSpan(jf8.a(), i), iIndexOf5, length3, 33);
        spannableString5.setSpan(new StyleSpan(i2), iIndexOf5, length3, 33);
        spannableString5.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iLastIndexOf2, length4, 33);
        spannableString5.setSpan(new TextAppearanceSpan(jf8.a(), i), iLastIndexOf2, length4, 33);
        spannableString5.setSpan(new StyleSpan(i2), iLastIndexOf2, length4, 33);
        return spannableString5;
    }
}
