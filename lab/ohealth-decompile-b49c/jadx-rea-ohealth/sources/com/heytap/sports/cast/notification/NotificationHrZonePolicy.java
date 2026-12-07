package com.heytap.sports.cast.notification;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.n08;
import com.oplus.aiunit.vision.u84;
import com.oplus.aiunit.vision.wh9;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\tJ\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0012J%\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0010J\u001d\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/heytap/sports/cast/notification/NotificationHrZonePolicy;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "isCourseProjection", "f", "(Lcom/oplus/aiunit/vision/o3p;Z)Z", "Lcom/heytap/sports/cast/notification/NotificationHrZonePolicy$Mode;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/o3p;Z)Lcom/heytap/sports/cast/notification/NotificationHrZonePolicy$Mode;", "mode", "", "n", "(Lcom/heytap/sports/cast/notification/NotificationHrZonePolicy$Mode;)I", "b", "(Lcom/oplus/aiunit/vision/o3p;)I", "k", "c", "index", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/o3p;ZI)I", "j", "(Lcom/heytap/sports/cast/notification/NotificationHrZonePolicy$Mode;I)I", CmcdData.STREAM_TYPE_LIVE, "e", "(Lcom/oplus/aiunit/vision/o3p;Z)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/notification/NotificationHrZonePolicy$Mode;Lcom/oplus/aiunit/vision/o3p;)I", "", "d", "(Lcom/heytap/sports/cast/notification/NotificationHrZonePolicy$Mode;Lcom/oplus/aiunit/vision/o3p;)F", "zoneCount", "g", "(II)I", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/o3p;)F", "Mode", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class NotificationHrZonePolicy {

    @NotNull
    public static final NotificationHrZonePolicy a = new NotificationHrZonePolicy();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/notification/NotificationHrZonePolicy$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "FIVE_ZONE", "COURSE_FAT_BURN", "WATCH_FAT_BURN", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Mode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode FIVE_ZONE = new Mode("FIVE_ZONE", 0);
        public static final Mode COURSE_FAT_BURN = new Mode("COURSE_FAT_BURN", 1);
        public static final Mode WATCH_FAT_BURN = new Mode("WATCH_FAT_BURN", 2);

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{FIVE_ZONE, COURSE_FAT_BURN, WATCH_FAT_BURN};
        }

        static {
            Mode[] modeArr$values = $values();
            $VALUES = modeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr$values);
        }

        private Mode(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.FIVE_ZONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.COURSE_FAT_BURN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mode.WATCH_FAT_BURN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int a(@NotNull Mode mode, @NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(data, "data");
        int i = a.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            return RangesKt.coerceIn(data.getHeartRateZone() - 1, 0, 4);
        }
        if (i == 2) {
            return HeartRateZoneHelper.a.b(b(data));
        }
        if (i == 3) {
            return RangesKt.coerceIn(HeartRateZoneHelper.a.f(data), 0, 2);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int b(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return RangesKt.coerceIn(data.getHeartRateZone(), 1, 3);
    }

    public final int c(@NotNull WatchSportDisplayData data) {
        HeartRateZoneHelper heartRateZoneHelper;
        int iF;
        Intrinsics.checkNotNullParameter(data, "data");
        Integer intOrNull = StringsKt.toIntOrNull(data.getHeartRate());
        if ((intOrNull != null ? intOrNull.intValue() : 0) <= 0 || (iF = (heartRateZoneHelper = HeartRateZoneHelper.a).f(data)) < 0) {
            return 0;
        }
        int iJ = heartRateZoneHelper.j(data);
        return RangesKt.coerceIn((iF * 100) + ((int) (n08.a.a(heartRateZoneHelper.h(data), iF, iJ) * 100)), 0, iJ * 100);
    }

    public final float d(@NotNull Mode mode, @NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(data, "data");
        int i = a.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1 || i == 2) {
            return 0.5f;
        }
        if (i == 3) {
            return m(data);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int e(@NotNull WatchSportDisplayData data, boolean isCourseProjection) {
        Intrinsics.checkNotNullParameter(data, "data");
        Integer intOrNull = StringsKt.toIntOrNull(data.getHeartRate());
        if ((intOrNull != null ? intOrNull.intValue() : 0) <= 0 || !wh9.a.i(data, isCourseProjection)) {
            return 0;
        }
        Mode modeH = h(data, isCourseProjection);
        int iA = a(modeH, data);
        float fD = d(modeH, data);
        int iJ = 0;
        for (int i = 0; i < iA; i++) {
            iJ += j(modeH, i);
        }
        return RangesKt.coerceIn(iJ + ((int) (fD * j(modeH, iA))), 0, l(modeH));
    }

    public final boolean f(@NotNull WatchSportDisplayData data, boolean isCourseProjection) {
        Intrinsics.checkNotNullParameter(data, "data");
        return isCourseProjection || data.getSportMode() == 9;
    }

    public final int g(int zoneCount, int index) {
        int i = zoneCount - 1;
        int iCoerceIn = RangesKt.coerceIn(index, 0, i);
        return (iCoerceIn == 0 || iCoerceIn == i) ? 76 : 100;
    }

    @NotNull
    public final Mode h(@NotNull WatchSportDisplayData data, boolean isCourseProjection) {
        Intrinsics.checkNotNullParameter(data, "data");
        return (f(data, isCourseProjection) && data.getIsCourseFatBurn()) ? Mode.COURSE_FAT_BURN : data.getIsFatBurnMode() ? Mode.WATCH_FAT_BURN : Mode.FIVE_ZONE;
    }

    public final int i(@NotNull WatchSportDisplayData data, boolean isCourseProjection, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        int i = a.$EnumSwitchMapping$0[h(data, isCourseProjection).ordinal()];
        if (i == 1) {
            return HeartRateZoneHelper.a.l()[RangesKt.coerceIn(index, 0, 4)];
        }
        if (i == 2) {
            return u84.a.b(HeartRateZoneHelper.a.a(index));
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int iA = HeartRateZoneHelper.a.a(index);
        return (iA == 0 || iA != 1) ? -342473 : -26368;
    }

    public final int j(@NotNull Mode mode, int index) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = a.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1 || i == 2) {
            return g(n(mode), index);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int iA = HeartRateZoneHelper.a.a(index);
        return (iA == 0 || iA != 1) ? 495 : 1940;
    }

    public final boolean k(@NotNull WatchSportDisplayData data, boolean isCourseProjection) {
        Intrinsics.checkNotNullParameter(data, "data");
        Integer intOrNull = StringsKt.toIntOrNull(data.getHeartRate());
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        HeartRateZoneHelper heartRateZoneHelper = HeartRateZoneHelper.a;
        return heartRateZoneHelper.n(iIntValue, data, isCourseProjection) && heartRateZoneHelper.f(data) >= 0;
    }

    public final int l(@NotNull Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int iN = n(mode);
        int iJ = 0;
        for (int i = 0; i < iN; i++) {
            iJ += j(mode, i);
        }
        return iJ;
    }

    public final float m(WatchSportDisplayData data) {
        int iM = HeartRateZoneHelper.a.m(data);
        if (iM != 1 && iM != 3) {
            Integer intOrNull = StringsKt.toIntOrNull(data.getHeartRate());
            int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
            int fatBurnLower = data.getFatBurnLower();
            int fatBurnUpper = data.getFatBurnUpper();
            if (iIntValue > 0 && fatBurnLower > 0 && fatBurnUpper >= fatBurnLower) {
                return RangesKt.coerceIn((iIntValue - fatBurnLower) / (fatBurnUpper - fatBurnLower), 0.0f, 1.0f);
            }
        }
        return 0.5f;
    }

    public final int n(@NotNull Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = a.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            return 5;
        }
        if (i == 2 || i == 3) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }
}
