package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sports.cast.realtime.WatchRealtimeActionStage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/p1p;", "", "", zzfjs.zzad, "Lcom/heytap/sports/cast/realtime/WatchRealtimeActionStage;", "stage", "", "success", "<init>", "(JLcom/heytap/sports/cast/realtime/WatchRealtimeActionStage;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "b", "Lcom/heytap/sports/cast/realtime/WatchRealtimeActionStage;", "()Lcom/heytap/sports/cast/realtime/WatchRealtimeActionStage;", "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.p1p, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class WatchRealtimeActionResolution {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long token;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final WatchRealtimeActionStage stage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean success;

    public WatchRealtimeActionResolution(long j, @NotNull WatchRealtimeActionStage stage, boolean z) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.token = j;
        this.stage = stage;
        this.success = z;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final WatchRealtimeActionStage getStage() {
        return this.stage;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: c, reason: from getter */
    public final long getToken() {
        return this.token;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchRealtimeActionResolution)) {
            return false;
        }
        WatchRealtimeActionResolution watchRealtimeActionResolution = (WatchRealtimeActionResolution) other;
        return this.token == watchRealtimeActionResolution.token && this.stage == watchRealtimeActionResolution.stage && this.success == watchRealtimeActionResolution.success;
    }

    public int hashCode() {
        return (((Long.hashCode(this.token) * 31) + this.stage.hashCode()) * 31) + Boolean.hashCode(this.success);
    }

    @NotNull
    public String toString() {
        return "WatchRealtimeActionResolution(token=" + this.token + ", stage=" + this.stage + ", success=" + this.success + ")";
    }
}
