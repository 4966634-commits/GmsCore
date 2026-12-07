package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import com.heytap.sports.cast.data.HrCopyContext;
import com.heytap.sports.cast.data.HrZoneLabelKind;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fJ/\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J_\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\b26\u0010\u0019\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\r0\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u001dJ'\u0010#\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u000fJ\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u001dJ\u0017\u0010&\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001eH\u0002¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/wh9;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "isCourseProjection", "Lcom/heytap/sports/cast/data/HrZoneLabelKind;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/o3p;Z)Lcom/heytap/sports/cast/data/HrZoneLabelKind;", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;Z)Ljava/lang/String;", "d", "zoneLabel", "j", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;ZLjava/lang/String;)Ljava/lang/String;", RecordCombinedLineChart.KEY_HEART_RATE, "kind", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "formatCurrentHr", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/sports/cast/data/HrZoneLabelKind;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/o3p;Z)Z", "", "hr", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/o3p;I)Z", "g", "k", "f", "segment", "c", "(I)I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class wh9 {

    @NotNull
    public static final wh9 a = new wh9();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HrZoneLabelKind.values().length];
            try {
                iArr[HrZoneLabelKind.UNAVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HrZoneLabelKind.OUT_OF_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HrZoneLabelKind.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String e(Context context, String hr, String zone) {
        Intrinsics.checkNotNullParameter(hr, "hr");
        Intrinsics.checkNotNullParameter(zone, "zone");
        String string = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_notification_current_hr, hr, zone);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String b(@NotNull String heartRate, @NotNull String zoneLabel, @NotNull HrZoneLabelKind kind, @NotNull Function2<? super String, ? super String, String> formatCurrentHr) {
        Intrinsics.checkNotNullParameter(heartRate, "heartRate");
        Intrinsics.checkNotNullParameter(zoneLabel, "zoneLabel");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatCurrentHr, "formatCurrentHr");
        return kind == HrZoneLabelKind.UNAVAILABLE ? zoneLabel : formatCurrentHr.invoke(heartRate, zoneLabel);
    }

    public final int c(int segment) {
        return segment != 1 ? segment != 2 ? com.heytap.sports.sportcast.R$string.sport_cast_keep_fatburn_livealert_reduce_intensity : com.heytap.sports.sportcast.R$string.sport_cast_keep_fatburn_livealert_keep : com.heytap.sports.sportcast.R$string.sport_cast_keep_fatburn_livealert_increase_intensity;
    }

    @NotNull
    public final String d(@NotNull final Context context, @NotNull WatchSportDisplayData data, boolean isCourseProjection) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        return b(data.getHeartRate(), j(context, data, isCourseProjection, m(context, data, isCourseProjection)), l(data, isCourseProjection), new Function2() { // from class: com.oplus.aiunit.vision.vh9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return wh9.e(context, (String) obj, (String) obj2);
            }
        });
    }

    public final boolean f(WatchSportDisplayData data, boolean isCourseProjection) {
        return isCourseProjection || data.getSportMode() == 9;
    }

    public final boolean g(WatchSportDisplayData data, boolean isCourseProjection) {
        int fatBurnLower = data.getFatBurnLower();
        int fatBurnUpper = data.getFatBurnUpper();
        if (fatBurnLower > 0 && fatBurnUpper >= fatBurnLower) {
            return true;
        }
        if (f(data, isCourseProjection)) {
            int heartRateZone = data.getHeartRateZone();
            return 1 <= heartRateZone && heartRateZone < 4;
        }
        int fatBurnSegment = data.getFatBurnSegment();
        return 1 <= fatBurnSegment && fatBurnSegment < 4;
    }

    public final boolean h(WatchSportDisplayData data, int hr) {
        int hrWarmupLower = data.getHrWarmupLower();
        int hrLimitUpper = data.getHrLimitUpper();
        return hrWarmupLower > 0 && hrLimitUpper > 0 && hrWarmupLower <= hrLimitUpper && hrWarmupLower <= hr && hr <= hrLimitUpper;
    }

    public final boolean i(@NotNull WatchSportDisplayData data, boolean isCourseProjection) {
        Intrinsics.checkNotNullParameter(data, "data");
        Integer intOrNull = StringsKt.toIntOrNull(data.getHeartRate());
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        if (iIntValue <= 0) {
            return false;
        }
        return (data.getIsFatBurnMode() || data.getIsCourseFatBurn()) ? g(data, isCourseProjection) : h(data, iIntValue);
    }

    @NotNull
    public final String j(@NotNull Context context, @NotNull WatchSportDisplayData data, boolean isCourseProjection, @NotNull String zoneLabel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(zoneLabel, "zoneLabel");
        if (!data.getIsFatBurnMode() && !data.getIsCourseFatBurn()) {
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            if (Intrinsics.areEqual(locale != null ? locale.getLanguage() : null, "ar") && l(data, isCourseProjection) == HrZoneLabelKind.OUT_OF_RANGE) {
                return "\u2066" + zoneLabel + "\u2069";
            }
        }
        return zoneLabel;
    }

    public final String k(Context context, WatchSportDisplayData data, boolean isCourseProjection) {
        if (data.getIsCourseFatBurn()) {
            String string = context.getString(c(RangesKt.coerceIn(data.getHeartRateZone(), 1, 3)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (!data.getIsFatBurnMode()) {
            return HeartRateZoneHelper.a.q(context, data.getHeartRateZone(), "", new HrCopyContext(null, null, false, data.getHrZonesVersion(), 7, null));
        }
        HeartRateZoneHelper heartRateZoneHelper = HeartRateZoneHelper.a;
        String string2 = context.getString(heartRateZoneHelper.c(heartRateZoneHelper.m(data)));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @NotNull
    public final HrZoneLabelKind l(@NotNull WatchSportDisplayData data, boolean isCourseProjection) {
        Intrinsics.checkNotNullParameter(data, "data");
        Integer intOrNull = StringsKt.toIntOrNull(data.getHeartRate());
        return (!data.getIsWatchConnected() || (intOrNull != null ? intOrNull.intValue() : 0) <= 0) ? HrZoneLabelKind.UNAVAILABLE : i(data, isCourseProjection) ? HrZoneLabelKind.NORMAL : HrZoneLabelKind.OUT_OF_RANGE;
    }

    @NotNull
    public final String m(@NotNull Context context, @NotNull WatchSportDisplayData data, boolean isCourseProjection) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        int i = a.$EnumSwitchMapping$0[l(data, isCourseProjection).ordinal()];
        if (i == 1) {
            String string = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_hr_zone_unavailable);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i != 2) {
            if (i == 3) {
                return k(context, data, isCourseProjection);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (data.getIsFatBurnMode() || data.getIsCourseFatBurn()) {
            return "--";
        }
        String string2 = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_hr_zone_out_of_range);
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}
