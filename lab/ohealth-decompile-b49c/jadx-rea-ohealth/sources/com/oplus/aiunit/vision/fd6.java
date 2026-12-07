package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.TextAppearanceSpan;
import androidx.annotation.StyleRes;
import com.heytap.sporthealth.blib.Consistents;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class fd6 {
    public static String a(int i) {
        return d(i).toString();
    }

    public static String b(int i) {
        return e(i).toString();
    }

    public static String c(int i) {
        return jf8.a().getString(com.heytap.health.health_base.R$string.health_base_time_hour, (i % 3600 == 0 ? new BigDecimal(i).divide(new BigDecimal(3600), 0, RoundingMode.HALF_UP) : new BigDecimal(i).divide(new BigDecimal(3600), 1, RoundingMode.HALF_UP)).toString());
    }

    public static SpannableString d(int i) {
        String string;
        try {
            BigDecimal bigDecimal = new BigDecimal(i);
            BigDecimal bigDecimal2 = new BigDecimal(60);
            BigDecimal bigDecimal3 = new BigDecimal(3600);
            if (i >= 3600) {
                BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal3, 0, RoundingMode.DOWN);
                BigDecimal bigDecimalRemainder = bigDecimal.remainder(bigDecimal3);
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal bigDecimalDivide2 = bigDecimalRemainder.setScale(0, roundingMode).divide(bigDecimal2, 0, roundingMode);
                string = bigDecimalDivide2.intValue() == 0 ? jf8.a().getString(com.heytap.health.health_base.R$string.health_base_time_hour, bigDecimalDivide.toString()) : bigDecimalDivide2.intValue() == 60 ? jf8.a().getString(com.heytap.health.health_base.R$string.health_base_time_hour, bigDecimalDivide.add(new BigDecimal(1)).toString()) : jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour_minute, bigDecimalDivide.toString(), bigDecimalDivide2.toString());
            } else {
                BigDecimal bigDecimalDivide3 = bigDecimal.divide(bigDecimal2, 0, RoundingMode.HALF_UP);
                string = (bigDecimalDivide3.intValue() != 0 || i <= 0) ? jf8.a().getString(com.heytap.health.health_base.R$string.health_base_minute, bigDecimalDivide3.toString()) : jf8.a().getString(com.heytap.health.sleep.R$string.health_sleep_disturb_less_than_one_minute);
            }
            return g(string, Consistents.KEY, 0, com.heytap.health.sleep.R$style.health_sleep_font_card_time);
        } catch (Exception e) {
            jd6.b("DisturbFormatter", e.toString());
            return new SpannableString("");
        }
    }

    public static SpannableString e(int i) {
        return i > 0 ? d(i) : new SpannableString(jf8.a().getString(com.heytap.health.health_base.R$string.health_base_no_data));
    }

    public static SpannableString f(int i, float f, int i2) {
        try {
            BigDecimal bigDecimal = new BigDecimal(i);
            BigDecimal bigDecimal2 = new BigDecimal(60);
            BigDecimal bigDecimal3 = new BigDecimal(3600);
            if (i < 3600) {
                BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 0, RoundingMode.HALF_UP);
                if (bigDecimalDivide.intValue() != 0 || i <= 0) {
                    String string = jf8.a().getString(com.heytap.health.health_base.R$string.health_base_minute, bigDecimalDivide.toString());
                    int iIndexOf = string.indexOf(bigDecimalDivide.toString());
                    int length = bigDecimalDivide.toString().length() + iIndexOf;
                    SpannableString spannableString = new SpannableString(string);
                    spannableString.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iIndexOf, length, 33);
                    return spannableString;
                }
                String string2 = jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour_minute, "--", "--");
                int iIndexOf2 = string2.indexOf("--");
                int iLastIndexOf = string2.lastIndexOf("--");
                SpannableString spannableString2 = new SpannableString(string2);
                spannableString2.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iIndexOf2, iIndexOf2 + 2, 33);
                spannableString2.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iLastIndexOf, iLastIndexOf + 2, 33);
                return spannableString2;
            }
            BigDecimal bigDecimalDivide2 = bigDecimal.divide(bigDecimal3, 0, RoundingMode.DOWN);
            BigDecimal bigDecimalRemainder = bigDecimal.remainder(bigDecimal3);
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            BigDecimal bigDecimalDivide3 = bigDecimalRemainder.setScale(0, roundingMode).divide(bigDecimal2, 0, roundingMode);
            if (bigDecimalDivide3.intValue() == 0) {
                String string3 = jf8.a().getString(com.heytap.health.health_base.R$string.health_base_time_hour, bigDecimalDivide2.toString());
                int iIndexOf3 = string3.indexOf(bigDecimalDivide2.toString());
                int length2 = bigDecimalDivide2.toString().length() + iIndexOf3;
                SpannableString spannableString3 = new SpannableString(string3);
                spannableString3.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iIndexOf3, length2, 33);
                return spannableString3;
            }
            if (bigDecimalDivide3.intValue() == 60) {
                BigDecimal bigDecimalAdd = bigDecimalDivide2.add(new BigDecimal(1));
                String string4 = jf8.a().getString(com.heytap.health.health_base.R$string.health_base_time_hour, bigDecimalAdd.toString());
                int iIndexOf4 = string4.indexOf(bigDecimalAdd.toString());
                int length3 = bigDecimalAdd.toString().length() + iIndexOf4;
                SpannableString spannableString4 = new SpannableString(string4);
                spannableString4.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iIndexOf4, length3, 33);
                return spannableString4;
            }
            String string5 = jf8.a().getString(com.heytap.health.health_base.R$string.health_base_hour_minute, bigDecimalDivide2.toString(), bigDecimalDivide3.toString());
            int iIndexOf5 = string5.indexOf(bigDecimalDivide2.toString());
            int length4 = bigDecimalDivide2.toString().length() + iIndexOf5;
            int iLastIndexOf2 = string5.lastIndexOf(bigDecimalDivide3.toString());
            int length5 = bigDecimalDivide3.toString().length() + iLastIndexOf2;
            SpannableString spannableString5 = new SpannableString(string5);
            spannableString5.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iIndexOf5, length4, 33);
            spannableString5.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), f), false), iLastIndexOf2, length5, 33);
            return spannableString5;
        } catch (Exception e) {
            jd6.b("DisturbFormatter", e.toString());
            return new SpannableString("");
        }
    }

    public static SpannableString g(String str, String str2, int i, @StyleRes int i2) {
        if (str == null) {
            str = "";
        }
        SpannableString spannableString = new SpannableString(str);
        String str3 = "(" + str2 + ")";
        Context contextA = jf8.a();
        if (i != 0) {
            spannableString.setSpan(new TextAppearanceSpan(contextA, i), 0, spannableString.length(), 33);
        }
        try {
            Matcher matcher = Pattern.compile(str3, 2).matcher(spannableString);
            while (matcher.find()) {
                spannableString.setSpan(new TextAppearanceSpan(contextA, i2), matcher.start(), matcher.end(), 33);
            }
        } catch (Exception e) {
            f2b.f(e.getMessage());
        }
        return spannableString;
    }
}
