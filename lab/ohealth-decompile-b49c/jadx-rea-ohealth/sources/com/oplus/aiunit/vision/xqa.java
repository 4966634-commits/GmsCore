package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.core.os.ConfigurationCompat;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.op.proto.LocalLanguageData;
import com.oplus.aiunit.vision.rk0;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Locale;

/* loaded from: classes2.dex */
public class xqa {
    public Context a;

    public xqa(Context context) {
        this.a = context.getApplicationContext();
    }

    public void a() {
        rk0.a aVarA = rk0.a();
        LocalLanguageData.LocaleRegionInfo localeRegionInfoBuild = LocalLanguageData.LocaleRegionInfo.newBuilder().setLanguage(aVarA.a).setRegion(aVarA.b).build();
        f2b.c("LanguageHandler", "replyLocaleRegion language=" + aVarA.a + " region=" + aVarA.b);
        lo4.devicePrimary.messageApi.b(new MessageEvent(1, FitnessProto$FitnessCmdId.CMD_MCU_CALORIE_GOAL_VALUE, localeRegionInfoBuild.toByteArray()));
    }

    public void b() {
        Locale locale = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration()).get(0);
        if (locale == null) {
            return;
        }
        String country = locale.getCountry();
        String language = locale.getLanguage();
        Locale locale2 = new Locale("zh", "CN");
        Locale locale3 = new Locale("in", "ID");
        if (locale2.getLanguage().equals(language) && locale2.getCountry().equals(country)) {
            if ("Hant".equalsIgnoreCase(locale.getScript())) {
                country = "HK";
            }
        } else if (locale3.getLanguage().equals(language) && locale3.getCountry().equals(country)) {
            language = "id";
        }
        LocalLanguageData.LocalLanguage localLanguageBuild = LocalLanguageData.LocalLanguage.newBuilder().setLocal(country).setLanguage(TextUtils.isEmpty(language) ? locale.getISO3Language() : language).build();
        f2b.c("LanguageHandler", "Change  country = " + country + "   language = " + language + "   getISO3Language =" + locale.getISO3Language());
        lo4.devicePrimary.messageApi.b(new MessageEvent(28, 1, localLanguageBuild.toByteArray()));
    }
}
