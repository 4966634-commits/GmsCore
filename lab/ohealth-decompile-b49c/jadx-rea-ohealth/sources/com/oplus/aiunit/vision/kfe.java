package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.phone.PhoneFloatExpandStrategy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012JI\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u00192\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/kfe;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/lfe;", "data", "", "offsetX", "offsetY", "e", "(Lcom/oplus/aiunit/vision/lfe;II)Lcom/oplus/aiunit/vision/lfe;", "window", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "topSpaceDp", "bottomRoomDp", "Lcom/heytap/sports/cast/phone/PhoneFloatExpandStrategy;", "c", "(FF)Lcom/heytap/sports/cast/phone/PhoneFloatExpandStrategy;", "collapsedData", "leftOffsetPx", "density", "safeTopPx", "safeBottomPx", "operationHeightPx", "Lkotlin/Pair;", "b", "(Lcom/oplus/aiunit/vision/lfe;IFIII)Lkotlin/Pair;", "d", "(Lcom/oplus/aiunit/vision/lfe;I)Lcom/oplus/aiunit/vision/lfe;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class kfe {

    @NotNull
    public static final kfe a = new kfe();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhoneFloatExpandStrategy.values().length];
            try {
                iArr[PhoneFloatExpandStrategy.TOP_COMPENSATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhoneFloatExpandStrategy.BOTTOM_LIFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final PhoneFloatWindowPositionPx a(@NotNull PhoneFloatWindowPositionPx window, int offsetX, int offsetY) {
        Intrinsics.checkNotNullParameter(window, "window");
        return new PhoneFloatWindowPositionPx(window.getX() + offsetX, window.getY() + offsetY);
    }

    @NotNull
    public final Pair<PhoneFloatWindowPositionPx, PhoneFloatExpandStrategy> b(@NotNull PhoneFloatWindowPositionPx collapsedData, int leftOffsetPx, float density, int safeTopPx, int safeBottomPx, int operationHeightPx) {
        int y;
        Intrinsics.checkNotNullParameter(collapsedData, "collapsedData");
        int x = collapsedData.getX() - leftOffsetPx;
        PhoneFloatExpandStrategy phoneFloatExpandStrategyC = c((collapsedData.getY() - safeTopPx) / density, ((safeBottomPx - operationHeightPx) - collapsedData.getY()) / density);
        int i = a.$EnumSwitchMapping$0[phoneFloatExpandStrategyC.ordinal()];
        if (i == 1) {
            y = collapsedData.getY();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            y = RangesKt.coerceAtLeast(collapsedData.getY() - ((int) (80 * density)), safeTopPx);
        }
        return TuplesKt.to(new PhoneFloatWindowPositionPx(x, y), phoneFloatExpandStrategyC);
    }

    @NotNull
    public final PhoneFloatExpandStrategy c(float topSpaceDp, float bottomRoomDp) {
        if (topSpaceDp >= 40.0f && bottomRoomDp < 80.0f) {
            return PhoneFloatExpandStrategy.BOTTOM_LIFT;
        }
        return PhoneFloatExpandStrategy.TOP_COMPENSATE;
    }

    @NotNull
    public final PhoneFloatWindowPositionPx d(@NotNull PhoneFloatWindowPositionPx collapsedData, int leftOffsetPx) {
        Intrinsics.checkNotNullParameter(collapsedData, "collapsedData");
        return e(collapsedData, leftOffsetPx, 0);
    }

    @NotNull
    public final PhoneFloatWindowPositionPx e(@NotNull PhoneFloatWindowPositionPx data, int offsetX, int offsetY) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new PhoneFloatWindowPositionPx(data.getX() - offsetX, data.getY() - offsetY);
    }
}
