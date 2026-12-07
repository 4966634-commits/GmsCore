package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.realtime.SportEndCalibrationType;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/r8k;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "Lcom/oplus/aiunit/vision/t8k;", "g", "(Lcom/oplus/aiunit/vision/o3p;)Lcom/oplus/aiunit/vision/t8k;", "", "distanceMeters", "b", "(I)Lcom/oplus/aiunit/vision/t8k;", "floorCount", "c", "value", "step", CmcdData.STREAMING_FORMAT_HLS, "(II)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "e", "(I)I", "f", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportEndCalibrationPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportEndCalibrationPolicy.kt\ncom/heytap/sports/cast/realtime/SportEndCalibrationPolicy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,286:1\n1#2:287\n*E\n"})
/* loaded from: classes7.dex */
public final class r8k {

    @NotNull
    public static final r8k a = new r8k();

    public final int a(int value, int step) {
        return step <= 1 ? value : (((value + step) - 1) / step) * step;
    }

    public final SportEndCalibrationSpec b(int distanceMeters) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(distanceMeters, 0);
        int i = iCoerceAtLeast / 1000;
        Pair pair = i == 0 ? TuplesKt.to(50, 990) : i < 50 ? TuplesKt.to(Integer.valueOf(e(iCoerceAtLeast)), Integer.valueOf(Math.min(50000, f(iCoerceAtLeast)))) : TuplesKt.to(Integer.valueOf(e(iCoerceAtLeast)), Integer.valueOf(iCoerceAtLeast));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        int iA = a(iIntValue, 10);
        int iD = d(iIntValue2, 10);
        return new SportEndCalibrationSpec(SportEndCalibrationType.DISTANCE, RangesKt.coerceIn(h(iCoerceAtLeast, 10), iA, iD), iA, iD, 10);
    }

    public final SportEndCalibrationSpec c(int floorCount) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(floorCount, 1);
        return new SportEndCalibrationSpec(SportEndCalibrationType.FLOOR_LAYER, iCoerceAtLeast, iCoerceAtLeast > 50 ? iCoerceAtLeast - 50 : 1, iCoerceAtLeast + 50, 1);
    }

    public final int d(int value, int step) {
        return step <= 1 ? value : (value / step) * step;
    }

    public final int e(int distanceMeters) {
        return (distanceMeters + 1) / 2;
    }

    public final int f(int distanceMeters) {
        return distanceMeters + (distanceMeters / 2);
    }

    @Nullable
    public final SportEndCalibrationSpec g(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (bfk.b.contains(Integer.valueOf(data.getSportMode())) || bfk.d.contains(Integer.valueOf(data.getSportMode()))) {
            Integer numValueOf = Integer.valueOf(data.getDistanceM());
            if (numValueOf.intValue() < 50) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return b(numValueOf.intValue());
            }
            return null;
        }
        if (data.getSportMode() == 5) {
            Integer numValueOf2 = Integer.valueOf(data.getFloorCount());
            if (numValueOf2.intValue() < 1) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                return c(numValueOf2.intValue());
            }
        }
        return null;
    }

    public final int h(int value, int step) {
        return step <= 1 ? value : ((value + (step / 2)) / step) * step;
    }
}
