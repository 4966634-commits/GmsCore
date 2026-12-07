package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_data_sync.data_sync.SleepCalibrationItem;
import com.heytap.health.device_data_sync.data_sync.SleepFixDataItem;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R4\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR4\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00060\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/lvi;", "", "<init>", "()V", "", "", "", "Lcom/heytap/health/device_data_sync/data_sync/SleepFixDataItem;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Map;", "b", "()Ljava/util/Map;", "d", "(Ljava/util/Map;)V", "sleepFixDataMap", "Lcom/heytap/health/device_data_sync/data_sync/SleepCalibrationItem;", "c", "sleepCalibrationMap", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class lvi {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Map<String, ? extends List<? extends SleepFixDataItem>> sleepFixDataMap = MapsKt.emptyMap();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Map<String, ? extends List<? extends SleepCalibrationItem>> sleepCalibrationMap = MapsKt.emptyMap();

    @NotNull
    public final Map<String, List<SleepCalibrationItem>> a() {
        return this.sleepCalibrationMap;
    }

    @NotNull
    public final Map<String, List<SleepFixDataItem>> b() {
        return this.sleepFixDataMap;
    }

    public final void c(@NotNull Map<String, ? extends List<? extends SleepCalibrationItem>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.sleepCalibrationMap = map;
    }

    public final void d(@NotNull Map<String, ? extends List<? extends SleepFixDataItem>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.sleepFixDataMap = map;
    }
}
