package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.band.cities.CityBean;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/wqa;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/vqa;", "lang", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/vqa;)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "resId", "Ljava/util/Locale;", CityBean.LOCALE, "b", "(Landroid/content/Context;ILjava/util/Locale;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class wqa {

    @NotNull
    public static final wqa a = new wqa();

    @NotNull
    public final String a(@NotNull LangDesc lang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        String strA = bra.a();
        if (strA != null) {
            int iHashCode = strA.hashCode();
            if (iHashCode != 115861276) {
                if (iHashCode != 115861428) {
                    if (iHashCode == 115861812 && strA.equals("zh_TW")) {
                        return lang.getTw();
                    }
                } else if (strA.equals("zh_HK")) {
                    return lang.getHk();
                }
            } else if (strA.equals("zh_CN")) {
                return lang.getCn();
            }
        }
        return lang.getEn();
    }

    @NotNull
    public final String b(@NotNull Context context, int resId, @NotNull Locale locale) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        String string = context.createConfigurationContext(configuration).getResources().getString(resId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
