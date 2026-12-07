package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import com.heytap.health.relax.R$array;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* loaded from: classes11.dex */
public class gtg {
    public static String a(int i) {
        return i != 1 ? i != 3 ? i != 5 ? i != 7 ? "" : jf8.a().getString(com.heytap.health.relax.R$string.health_relax_hour, 18, 24) : jf8.a().getString(com.heytap.health.relax.R$string.health_relax_hour, 12, 18) : jf8.a().getString(com.heytap.health.relax.R$string.health_relax_hour, 6, 12) : jf8.a().getString(com.heytap.health.relax.R$string.health_relax_hour, 0, 6);
    }

    public static SpannableString b(long j) {
        String string;
        int length;
        if (j > 0) {
            BigDecimal bigDecimal = new BigDecimal(60);
            BigDecimal bigDecimal2 = new BigDecimal(j);
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            BigDecimal bigDecimalDivide = bigDecimal2.divide(bigDecimal, 0, roundingMode);
            if (bigDecimalDivide.compareTo(bigDecimal) >= 0) {
                String strB = d3d.b(bigDecimalDivide.divide(bigDecimal, 1, roundingMode).doubleValue(), 1);
                string = jf8.a().getString(com.heytap.health.relax.R$string.health_relax_total_hour, strB);
                length = strB.length();
            } else {
                String strE = d3d.e(bigDecimalDivide.intValue());
                string = jf8.a().getString(com.heytap.health.health_base.R$string.health_base_minute, strE);
                length = strE.length();
            }
        } else {
            string = jf8.a().getString(com.heytap.health.relax.R$string.health_relax_total_minute_empty);
            length = 2;
        }
        return d(string, length);
    }

    public static SpannableString c(long j, int i) {
        String string;
        BigDecimal bigDecimal = new BigDecimal(60);
        BigDecimal bigDecimal2 = new BigDecimal(j);
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal bigDecimalDivide = bigDecimal2.divide(bigDecimal, 0, roundingMode);
        if (j <= 0 && i <= 0) {
            string = jf8.a().getString(com.heytap.health.relax.R$string.health_relax_total_minute_and_times_empty);
        } else if (bigDecimalDivide.compareTo(bigDecimal) >= 0) {
            string = String.format(jf8.a().getResources().getQuantityString(com.heytap.health.relax.R$plurals.health_relax_total_hour_and_times_v2, i), d3d.b(bigDecimalDivide.divide(bigDecimal, 1, roundingMode).doubleValue(), 1), Integer.valueOf(i));
        } else {
            string = String.format(jf8.a().getResources().getQuantityString(com.heytap.health.relax.R$plurals.health_relax_total_minute_and_times_v2, i), d3d.e(bigDecimalDivide.intValue()), Integer.valueOf(i));
        }
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf = string.indexOf("(");
        if (iIndexOf == -1) {
            iIndexOf = string.indexOf("（");
        }
        if (iIndexOf == -1) {
            iIndexOf = 0;
        }
        spannableString.setSpan(new AbsoluteSizeSpan(16, true), 0, iIndexOf, 17);
        return spannableString;
    }

    public static SpannableString d(String str, int i) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new AbsoluteSizeSpan(26, true), 0, i, 17);
        return spannableString;
    }

    public static String e(int i, int i2) {
        String[] stringArray = i != 1 ? i != 2 ? new String[0] : jf8.a().getResources().getStringArray(R$array.health_relax_subtype_meditation) : jf8.a().getResources().getStringArray(R$array.health_relax_subtype_breath);
        return (stringArray.length == 0 || i2 == 0) ? "" : stringArray[i2 - 1];
    }

    public static SpannableString f(int i) throws Resources.NotFoundException {
        String string;
        int length;
        if (i > 0) {
            string = jf8.a().getResources().getQuantityString(com.heytap.health.relax.R$plurals.health_relax_times_unit_v2, i);
            length = String.valueOf(i).length();
        } else {
            string = jf8.a().getString(com.heytap.health.relax.R$string.health_relax_total_times_empty);
            length = 2;
        }
        return d(String.format(string, Integer.valueOf(i)), length);
    }
}
