package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.floatwindow.FloatWindowPositionMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0019J\u001d\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b \u0010\u0019J'\u0010$\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/tz7;", "", "<init>", "()V", "", "clampMode", "Lcom/heytap/sports/cast/floatwindow/FloatWindowPositionMode;", "g", "(Ljava/lang/String;)Lcom/heytap/sports/cast/floatwindow/FloatWindowPositionMode;", "", "pendingIntendedScreenX", "liveScreenX", "", "fromUserDrag", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Z)Z", "Lcom/oplus/aiunit/vision/rz7;", "ranges", "dataOffsetY", "Lkotlin/Pair;", "c", "(Lcom/oplus/aiunit/vision/rz7;I)Lkotlin/Pair;", "windowLayoutY", "layoutMinusScreenY", "b", "(II)I", "d", "()I", "safeTop", "maxWmTopForDataHeight", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "screenY", "f", "liveLayoutMinus", "stableDesktopLayoutMinus", "preferStableDesktopDelta", "e", "(ILjava/lang/Integer;Z)I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class tz7 {

    @NotNull
    public static final tz7 a = new tz7();

    public final int a(int safeTop, int maxWmTopForDataHeight) {
        return RangesKt.coerceAtLeast(maxWmTopForDataHeight, safeTop);
    }

    public final int b(int windowLayoutY, int layoutMinusScreenY) {
        return windowLayoutY - layoutMinusScreenY;
    }

    @NotNull
    public final Pair<Integer, Integer> c(@NotNull FloatWindowDragClampRanges ranges, int dataOffsetY) {
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        return TuplesKt.to(Integer.valueOf(ranges.getMaxDataX()), Integer.valueOf(ranges.a(dataOffsetY).getFirst()));
    }

    public final int d() {
        return 0;
    }

    public final int e(int liveLayoutMinus, @Nullable Integer stableDesktopLayoutMinus, boolean preferStableDesktopDelta) {
        return (!preferStableDesktopDelta || stableDesktopLayoutMinus == null) ? liveLayoutMinus : stableDesktopLayoutMinus.intValue();
    }

    public final int f(int screenY, int layoutMinusScreenY) {
        return screenY + layoutMinusScreenY;
    }

    @NotNull
    public final FloatWindowPositionMode g(@NotNull String clampMode) {
        Intrinsics.checkNotNullParameter(clampMode, "clampMode");
        return Intrinsics.areEqual(clampMode, MimeTypes.BASE_TYPE_VIDEO) ? FloatWindowPositionMode.COURSE_VIDEO : FloatWindowPositionMode.DESKTOP;
    }

    public final boolean h(@NotNull String clampMode, @Nullable Integer pendingIntendedScreenX, @Nullable Integer liveScreenX, boolean fromUserDrag) {
        Intrinsics.checkNotNullParameter(clampMode, "clampMode");
        if (fromUserDrag && !Intrinsics.areEqual(clampMode, "video-stale")) {
            return pendingIntendedScreenX == null || liveScreenX == null || Intrinsics.areEqual(pendingIntendedScreenX, liveScreenX);
        }
        return false;
    }
}
