package com.heytap.sports.cast.floatwindow;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.u84;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/FloatWindowHrZoneColorPolicy;", "", "<init>", "()V", "", "isCourseProjection", "Lcom/oplus/aiunit/vision/o3p;", "data", "Lcom/heytap/sports/cast/floatwindow/FloatWindowHrZoneColorPolicy$Mode;", "b", "(ZLcom/oplus/aiunit/vision/o3p;)Lcom/heytap/sports/cast/floatwindow/FloatWindowHrZoneColorPolicy$Mode;", "mode", "", "index", "dimmed", "Landroidx/compose/ui/graphics/Color;", "c", "(Lcom/heytap/sports/cast/floatwindow/FloatWindowHrZoneColorPolicy$Mode;IZ)J", "", "Ljava/util/List;", "WATCH_FAT_BURN_COLORS", "Landroidx/compose/ui/graphics/Brush;", "Landroidx/compose/ui/graphics/Brush;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroidx/compose/ui/graphics/Brush;", "watchFatBurnLabelBrush", "Mode", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FloatWindowHrZoneColorPolicy {

    @NotNull
    public static final FloatWindowHrZoneColorPolicy a = new FloatWindowHrZoneColorPolicy();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Color> WATCH_FAT_BURN_COLORS = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294624823L)), Color.m2049boximpl(ColorKt.Color(4294940928L)), Color.m2049boximpl(ColorKt.Color(4294624823L))});

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Brush watchFatBurnLabelBrush = Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294624823L)), Color.m2049boximpl(ColorKt.Color(4294940928L))}), 0.0f, 0.0f, 0, 14, (Object) null);
    public static final int d = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/FloatWindowHrZoneColorPolicy$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "FIVE_ZONE", "WATCH_FAT_BURN", "COURSE_FAT_BURN", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Mode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode FIVE_ZONE = new Mode("FIVE_ZONE", 0);
        public static final Mode WATCH_FAT_BURN = new Mode("WATCH_FAT_BURN", 1);
        public static final Mode COURSE_FAT_BURN = new Mode("COURSE_FAT_BURN", 2);

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{FIVE_ZONE, WATCH_FAT_BURN, COURSE_FAT_BURN};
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
                iArr[Mode.WATCH_FAT_BURN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mode.COURSE_FAT_BURN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final Brush a() {
        return watchFatBurnLabelBrush;
    }

    @NotNull
    public final Mode b(boolean isCourseProjection, @NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return u84.a.a(isCourseProjection, data) ? Mode.COURSE_FAT_BURN : data.getIsFatBurnMode() ? Mode.WATCH_FAT_BURN : Mode.FIVE_ZONE;
    }

    public final long c(@NotNull Mode mode, int index, boolean dimmed) {
        long jM2069unboximpl;
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = a.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            jM2069unboximpl = HeartRateZoneHelper.a.e().get(RangesKt.coerceIn(index, 0, 4)).m2069unboximpl();
        } else if (i == 2) {
            jM2069unboximpl = WATCH_FAT_BURN_COLORS.get(HeartRateZoneHelper.a.a(index)).m2069unboximpl();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            jM2069unboximpl = ColorKt.Color(u84.a.b(index));
        }
        long j = jM2069unboximpl;
        return dimmed ? Color.m2058copywmQWz5c$default(j, 0.3f, 0.0f, 0.0f, 0.0f, 14, null) : j;
    }
}
