package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device_data_sync.data_sync.SportRecordFileImportResult;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/m5a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", TtmlNode.RUBY_BASE, "Lcom/heytap/health/device_data_sync/data_sync/SportRecordFileImportResult;", "stat", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o3p;Lcom/heytap/health/device_data_sync/data_sync/SportRecordFileImportResult;)Lcom/oplus/aiunit/vision/o3p;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class m5a {

    @NotNull
    public static final m5a a = new m5a();

    @Nullable
    public final WatchSportDisplayData a(@NotNull WatchSportDisplayData base, @NotNull SportRecordFileImportResult stat) {
        String pace;
        String speed;
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(stat, "stat");
        int totalTime = stat.getTotalTime();
        if (!stat.isSuccess() || totalTime <= 0) {
            return null;
        }
        int avgSpeed = stat.getAvgSpeed();
        Pair pairL = avgSpeed > 0 ? tyk.l(tyk.a, base.getSportMode(), avgSpeed, null, base.getIsFatBurnMode(), 4, null) : null;
        Pair pairO = avgSpeed > 0 ? tyk.o(tyk.a, base.getSportMode(), 36000 / avgSpeed, null, 4, null) : null;
        int avgHeartRate = stat.getAvgHeartRate();
        r6k r6kVar = r6k.a;
        String strC = r6kVar.c(totalTime);
        String strB = r6k.b(r6kVar, stat.getTotalDistance(), null, 2, null);
        Pair pair = pairO;
        int totalDistance = stat.getTotalDistance();
        String strValueOf = avgHeartRate > 0 ? String.valueOf(avgHeartRate) : base.getHeartRate();
        if (pairL == null || (pace = (String) pairL.getSecond()) == null) {
            pace = base.getPace();
        }
        String str = pace;
        boolean zBooleanValue = pairL != null ? ((Boolean) pairL.getFirst()).booleanValue() : base.getShowPace();
        if (pair == null || (speed = (String) pair.getSecond()) == null) {
            speed = base.getSpeed();
        }
        return WatchSportDisplayData.b(base, strC, strB, totalDistance, strValueOf, 0, 0, 0, 0, 0, 0, 0, str, speed, String.valueOf(stat.getTotalCalories()), null, null, null, null, null, null, 0, null, false, null, 0, false, zBooleanValue, pair != null ? ((Boolean) pair.getFirst()).booleanValue() : base.getShowSpeed(), false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -205535248, 32767, null);
    }
}
