package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.floatwindow.FloatWindowExpandStrategy;
import com.heytap.sports.cast.floatwindow.FloatWindowMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00192\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J%\u0010'\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020\r2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0017¢\u0006\u0004\b/\u00100J%\u00103\u001a\u00020\u00172\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/w08;", "", "<init>", "()V", "", "isCourseProjection", "isCourseActivityForeground", "Lcom/heytap/sports/cast/floatwindow/FloatWindowMode;", "f", "(ZZ)Lcom/heytap/sports/cast/floatwindow/FloatWindowMode;", "mode", "c", "(Lcom/heytap/sports/cast/floatwindow/FloatWindowMode;)Z", "", "dataHeightDp", "expanded", "j", "(Lcom/heytap/sports/cast/floatwindow/FloatWindowMode;IZ)I", "dataTopPx", "dataHeightPx", "videoTopPx", "videoBottomPx", "marginPx", "", "pxPerDp", "Lkotlin/Pair;", CmcdData.STREAMING_FORMAT_HLS, "(IIIIIF)Lkotlin/Pair;", "topSpaceDp", "bottomRoomDp", "Lcom/oplus/aiunit/vision/zz7;", "e", "(FF)Lcom/oplus/aiunit/vision/zz7;", "expanding", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)F", "layoutY", "windowHeightPx", "screenHeightPx", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(III)Z", "expandedLayoutY", "dataOffsetPx", "g", "(II)I", "fullLiftPx", "startTranslationYPx", "b", "(IF)I", "desiredDataTopPx", "actualWmTopPx", "d", "(III)F", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class w08 {

    @NotNull
    public static final w08 a = new w08();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FloatWindowMode.values().length];
            try {
                iArr[FloatWindowMode.VIDEO_FG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FloatWindowMode.DESKTOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final float a(boolean expanding) {
        return expanding ? -40.0f : 40.0f;
    }

    public final int b(int fullLiftPx, float startTranslationYPx) {
        return RangesKt.coerceAtLeast(fullLiftPx - MathKt.roundToInt(startTranslationYPx), 0);
    }

    public final boolean c(@NotNull FloatWindowMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return true;
    }

    public final float d(int desiredDataTopPx, int actualWmTopPx, int dataOffsetPx) {
        return RangesKt.coerceAtLeast((desiredDataTopPx - actualWmTopPx) - dataOffsetPx, 0.0f);
    }

    @NotNull
    public final FloatWindowExpandDecision e(float topSpaceDp, float bottomRoomDp) {
        return topSpaceDp < 40.0f ? new FloatWindowExpandDecision(FloatWindowExpandStrategy.TOP_COMPENSATE, "top_insufficient") : bottomRoomDp < 80.0f ? new FloatWindowExpandDecision(FloatWindowExpandStrategy.BOTTOM_LIFT, "bottom_near") : new FloatWindowExpandDecision(FloatWindowExpandStrategy.TOP_COMPENSATE, "default_top");
    }

    @NotNull
    public final FloatWindowMode f(boolean isCourseProjection, boolean isCourseActivityForeground) {
        return (isCourseProjection && isCourseActivityForeground) ? FloatWindowMode.VIDEO_FG : FloatWindowMode.DESKTOP;
    }

    public final int g(int expandedLayoutY, int dataOffsetPx) {
        return expandedLayoutY + RangesKt.coerceAtLeast(dataOffsetPx, 0);
    }

    @NotNull
    public final Pair<Float, Float> h(int dataTopPx, int dataHeightPx, int videoTopPx, int videoBottomPx, int marginPx, float pxPerDp) {
        Float fValueOf = Float.valueOf(0.0f);
        if (pxPerDp <= 0.0f) {
            return TuplesKt.to(fValueOf, fValueOf);
        }
        return TuplesKt.to(Float.valueOf((dataTopPx - (videoTopPx + marginPx)) / pxPerDp), Float.valueOf(((videoBottomPx - marginPx) - (dataTopPx + dataHeightPx)) / pxPerDp));
    }

    public final boolean i(int layoutY, int windowHeightPx, int screenHeightPx) {
        return screenHeightPx > 0 && windowHeightPx > 0 && layoutY + windowHeightPx > screenHeightPx;
    }

    public final int j(@NotNull FloatWindowMode mode, int dataHeightDp, boolean expanded) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = a.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            return expanded ? v08.a.b(dataHeightDp) : dataHeightDp;
        }
        if (i == 2) {
            return v08.a.b(dataHeightDp);
        }
        throw new NoWhenBranchMatchedException();
    }
}
