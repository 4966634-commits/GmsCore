package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes12.dex */
public class yfp {
    public final StringBuilder a;
    public final Context b;

    public yfp(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        this.a = sb;
        this.b = context;
        sb.append(str);
    }

    public static yfp p(Context context, String str) {
        if (context != null) {
            return new yfp(context, str);
        }
        throw new RuntimeException("UwsUaBuilder context should not be null!");
    }

    public yfp a(String str) {
        this.a.append(str);
        return this;
    }

    public yfp b(String str, String str2) {
        StringBuilder sb = this.a;
        sb.append(" ");
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        return this;
    }

    public yfp c(String str) {
        StringBuilder sb = this.a;
        sb.append(" X-BusinessSystem/");
        sb.append(str);
        return this;
    }

    public yfp d(String str) {
        StringBuilder sb = this.a;
        sb.append(" Business/");
        sb.append(str);
        return this;
    }

    public yfp e(String str) {
        StringBuilder sb = this.a;
        sb.append(" ClientType/");
        sb.append(str);
        return this;
    }

    public yfp f(String str, String str2) {
        StringBuilder sb = this.a;
        sb.append(" deepThemeColor/");
        sb.append(str);
        sb.append(" themeColor/");
        sb.append(str2);
        return this;
    }

    public yfp g() {
        StringBuilder sb = this.a;
        sb.append(" DayNight/");
        sb.append(ac6.a(this.b) ? "0" : "1");
        sb.append(" ColorOSVersion/");
        sb.append(jxn.b());
        sb.append(" language/");
        sb.append(Locale.getDefault().getLanguage());
        sb.append(" AcLanguageTag/");
        sb.append(n());
        sb.append(" AcLegacyLanguageTag/");
        sb.append(o());
        sb.append(" locale/");
        sb.append(Locale.getDefault());
        sb.append(" timeZone/");
        sb.append(Calendar.getInstance().getTimeZone().getID());
        sb.append(" model/");
        sb.append(Build.MODEL);
        sb.append(" appPackageName/");
        sb.append(this.b.getPackageName());
        sb.append(" appVersion/");
        Context context = this.b;
        sb.append(fg0.b(context, context.getPackageName()));
        sb.append(" foldMode/");
        sb.append(ac6.b(this.b));
        sb.append(" largeScreen/");
        sb.append(ac6.g(this.b));
        sb.append(" displayWidth/");
        sb.append(ac6.f(this.b));
        sb.append(" displayHeight/");
        sb.append(ac6.e(this.b));
        sb.append(" realScreenWidth/");
        sb.append(ac6.d(this.b));
        sb.append(" realScreenHeight/");
        sb.append(ac6.c(this.b));
        if (Build.VERSION.SDK_INT >= 31) {
            StringBuilder sb2 = this.a;
            sb2.append(" navHeight/");
            sb2.append(xpc.b(this.b));
        }
        return this;
    }

    public yfp h(String str) {
        StringBuilder sb = this.a;
        sb.append(" localstorageEncrypt/");
        sb.append(str);
        return this;
    }

    public yfp i(String str) {
        StringBuilder sb = this.a;
        sb.append(" JSBridge/");
        sb.append(str);
        return this;
    }

    public yfp j(String str) {
        StringBuilder sb = this.a;
        sb.append(" switchHost/");
        sb.append(str);
        return this;
    }

    public yfp k(String str) {
        StringBuilder sb = this.a;
        sb.append(" usercenter/");
        sb.append(str);
        return this;
    }

    public yfp l(String str) {
        StringBuilder sb = this.a;
        sb.append(" WebFitMethod/");
        sb.append(str);
        return this;
    }

    public String m() {
        return this.a.toString();
    }

    public final String n() {
        return Locale.getDefault().toLanguageTag();
    }

    public final String o() throws Resources.NotFoundException {
        String strN = n();
        if (ubo.c()) {
            if (jxn.a() >= 24) {
                try {
                    int identifier = this.b.getResources().getIdentifier("language_values_exam", TypedValues.Custom.S_STRING, "oplus");
                    if (identifier != -1) {
                        strN = this.b.getResources().getString(identifier);
                    }
                } catch (Exception e) {
                    lm.c("WebUaBuilder", "getAcLegacyLanguageTag fail default : " + strN + " e:" + e.getMessage());
                }
            } else {
                String languageTag = Locale.getDefault().toLanguageTag();
                if ("id-ID".equalsIgnoreCase(languageTag)) {
                    strN = "in-ID";
                } else {
                    Locale localeForLanguageTag = Locale.forLanguageTag(languageTag);
                    strN = localeForLanguageTag.getLanguage() + "-" + localeForLanguageTag.getCountry();
                }
            }
        }
        lm.c("WebUaBuilder", "getAcLegacyLanguageTag:" + strN);
        return strN;
    }
}
