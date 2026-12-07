package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.phone.PhoneNotificationStyle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/fhe;", "", "<init>", "()V", "", "sdkInt", "", "canPostPromoted", "isColorOs16", "supportCustomCard", "Lcom/heytap/sports/cast/phone/PhoneNotificationStyle;", "d", "(IZZZ)Lcom/heytap/sports/cast/phone/PhoneNotificationStyle;", "style", "", "sportName", "durationText", "metricsLine", "Lcom/oplus/aiunit/vision/pfe;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/phone/PhoneNotificationStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/pfe;", "distanceText", "distanceUnit", "caloriesText", "caloriesUnit", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class fhe {

    @NotNull
    public static final fhe a = new fhe();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhoneNotificationStyle.values().length];
            try {
                iArr[PhoneNotificationStyle.OPPO_LIVE_UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhoneNotificationStyle.OPPO_CUSTOM_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhoneNotificationStyle.GOOGLE_LIVE_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhoneNotificationStyle.PLAIN_API36.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PhoneNotificationStyle.LEGACY_BIG_TEXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final PhoneNotificationContent a(@NotNull PhoneNotificationStyle style, @NotNull String sportName, @NotNull String durationText, @NotNull String metricsLine) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(metricsLine, "metricsLine");
        int i = a.$EnumSwitchMapping$0[style.ordinal()];
        if (i == 1) {
            return new PhoneNotificationContent(sportName, durationText, metricsLine, true, false, true, false);
        }
        if (i == 2) {
            return new PhoneNotificationContent(sportName, durationText, metricsLine, true, false, true, true);
        }
        if (i == 3) {
            return new PhoneNotificationContent(sportName, b(durationText, metricsLine), null, true, true, false, false);
        }
        if (i != 4 && i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return new PhoneNotificationContent(sportName, b(durationText, metricsLine), null, false, false, false, false);
    }

    @NotNull
    public final String b(@NotNull String durationText, @NotNull String metricsLine) {
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(metricsLine, "metricsLine");
        return durationText + "，" + metricsLine;
    }

    @NotNull
    public final String c(@NotNull String distanceText, @NotNull String distanceUnit, @NotNull String caloriesText, @NotNull String caloriesUnit) {
        Intrinsics.checkNotNullParameter(distanceText, "distanceText");
        Intrinsics.checkNotNullParameter(distanceUnit, "distanceUnit");
        Intrinsics.checkNotNullParameter(caloriesText, "caloriesText");
        Intrinsics.checkNotNullParameter(caloriesUnit, "caloriesUnit");
        return distanceText + distanceUnit + "，" + caloriesText + caloriesUnit;
    }

    @NotNull
    public final PhoneNotificationStyle d(int sdkInt, boolean canPostPromoted, boolean isColorOs16, boolean supportCustomCard) {
        return sdkInt < 36 ? PhoneNotificationStyle.LEGACY_BIG_TEXT : !canPostPromoted ? PhoneNotificationStyle.PLAIN_API36 : (isColorOs16 && supportCustomCard) ? PhoneNotificationStyle.OPPO_CUSTOM_CARD : isColorOs16 ? PhoneNotificationStyle.OPPO_LIVE_UPDATE : PhoneNotificationStyle.GOOGLE_LIVE_UPDATE;
    }
}
