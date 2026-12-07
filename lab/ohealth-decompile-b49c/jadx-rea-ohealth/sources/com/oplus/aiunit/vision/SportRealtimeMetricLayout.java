package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.SportRealtimeMetric;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/rjk;", "", "Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "primary", "", "secondary", "<init>", "(Lcom/heytap/sports/cast/data/SportRealtimeMetric;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "()Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "b", "Ljava/util/List;", "()Ljava/util/List;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.rjk, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportRealtimeMetricLayout {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportRealtimeMetric primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SportRealtimeMetric> secondary;

    /* JADX WARN: Multi-variable type inference failed */
    public SportRealtimeMetricLayout(@NotNull SportRealtimeMetric primary, @NotNull List<? extends SportRealtimeMetric> secondary) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondary, "secondary");
        this.primary = primary;
        this.secondary = secondary;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SportRealtimeMetric getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<SportRealtimeMetric> b() {
        return this.secondary;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportRealtimeMetricLayout)) {
            return false;
        }
        SportRealtimeMetricLayout sportRealtimeMetricLayout = (SportRealtimeMetricLayout) other;
        return this.primary == sportRealtimeMetricLayout.primary && Intrinsics.areEqual(this.secondary, sportRealtimeMetricLayout.secondary);
    }

    public int hashCode() {
        return (this.primary.hashCode() * 31) + this.secondary.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportRealtimeMetricLayout(primary=" + this.primary + ", secondary=" + this.secondary + ")";
    }
}
