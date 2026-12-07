package com.heytap.facekit.api.model.text;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b#\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006%"}, d2 = {"Lcom/heytap/facekit/api/model/text/TextDataBindingType;", "", "", "attribute", "groupTextKey", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getAttribute$lib_face_kit_release", "()Ljava/lang/String;", "getGroupTextKey$lib_face_kit_release", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "STEP", "KCAL", HeytapHealthParams.HEART_RATE, "SPO", "PAM", HeytapHealthParams.PRESSURE, "ALTITUDE", "WEATHER", "PM25", "HUMIDITY", "SUNRISE", "SUNSET", "AQI", "UV", "WIND_POWER", "DATE", "DATE_SLASH", "LUNAR", "WEEK_0", "WEEK_1", "WEEK_2", "LUNAR_MONTH", "LUNAR_DAY", "BATTERY", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public enum TextDataBindingType {
    STEP("HEALTH", "STEP_CUR"),
    KCAL("HEALTH", "KCAL_CUR"),
    HEART_RATE("HEALTH", "BPM"),
    SPO("HEALTH", "SPO_RANGE"),
    PAM("HEALTH", "PAM"),
    PRESSURE("WEATHER", HeytapHealthParams.PRESSURE),
    ALTITUDE("WEATHER", "ALTITUDE"),
    WEATHER("WEATHER", "WEATHER_NAME"),
    PM25("WEATHER", "PM25"),
    HUMIDITY("WEATHER", "HUMIDITY"),
    SUNRISE("WEATHER", "SUNRISE"),
    SUNSET("WEATHER", "SUNSET"),
    AQI("WEATHER", "AQI"),
    UV("WEATHER", "UV"),
    WIND_POWER("WEATHER", "WIND_POWER"),
    DATE("TIME", "DATE_0"),
    DATE_SLASH("TIME", "DATE_1"),
    LUNAR("TIME", "LUNAR_DATE_0"),
    WEEK_0("TIME", "WEEK_0"),
    WEEK_1("TIME", "WEEK_1"),
    WEEK_2("TIME", "WEEK_2"),
    LUNAR_MONTH("TIME", "LUNAR_MONTH"),
    LUNAR_DAY("TIME", "LUNAR_DAY"),
    BATTERY("BAT", "BAT");


    @NotNull
    private final String attribute;

    @NotNull
    private final String groupTextKey;

    TextDataBindingType(String str, String str2) {
        this.attribute = str;
        this.groupTextKey = str2;
    }

    @NotNull
    /* renamed from: getAttribute$lib_face_kit_release, reason: from getter */
    public final String getAttribute() {
        return this.attribute;
    }

    @NotNull
    /* renamed from: getGroupTextKey$lib_face_kit_release, reason: from getter */
    public final String getGroupTextKey() {
        return this.groupTextKey;
    }
}
