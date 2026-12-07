package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.OvulationTestRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/zzo;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "d", "(Lcom/oplus/aiunit/vision/o3p;)Z", "c", "", "type", "Lcom/oplus/aiunit/vision/jg7;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o3p;I)Lcom/oplus/aiunit/vision/jg7;", "", "low", OvulationTestRecord.Result.HIGH, "Lkotlin/Pair;", "b", "(FF)Lkotlin/Pair;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class zzo {

    @NotNull
    public static final zzo a = new zzo();

    @NotNull
    public final FatMaxNotifyArgs a(@NotNull WatchSportDisplayData data, int type) {
        Intrinsics.checkNotNullParameter(data, "data");
        Float floatOrNull = StringsKt.toFloatOrNull(data.getHeartRate());
        float fFloatValue = floatOrNull != null ? floatOrNull.floatValue() : 0.0f;
        Pair<Float, Float> pairB = b(data.getFatBurnLower(), data.getFatBurnUpper());
        return new FatMaxNotifyArgs(fFloatValue, pairB.component1().floatValue(), pairB.component2().floatValue(), type);
    }

    public final Pair<Float, Float> b(float low, float high) {
        return (low <= 0.0f || high <= low) ? (low <= 0.0f || high != low) ? (high <= 0.0f || low <= high) ? TuplesKt.to(Float.valueOf(120.0f), Float.valueOf(140.0f)) : TuplesKt.to(Float.valueOf(high), Float.valueOf(low)) : TuplesKt.to(Float.valueOf(low), Float.valueOf(low + 1.0f)) : TuplesKt.to(Float.valueOf(low), Float.valueOf(high));
    }

    public final boolean c(@NotNull WatchSportDisplayData data) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(data, "data");
        return d(data) && data.getFatMax() > 0 && (intOrNull = StringsKt.toIntOrNull(data.getHeartRate())) != null && intOrNull.intValue() == data.getFatMax() && HeartRateZoneHelper.a.m(data) == 2;
    }

    public final boolean d(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getIsFatBurnMode() && data.getSportMode() != 9;
    }
}
