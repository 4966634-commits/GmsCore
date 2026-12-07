package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.fluid.WfFileTransInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/cu2;", "", "Lcom/heytap/health/watchface/fluid/WfFileTransInfo;", "data", "", "createdAtMillis", "<init>", "(Lcom/heytap/health/watchface/fluid/WfFileTransInfo;J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/fluid/WfFileTransInfo;", "getData", "()Lcom/heytap/health/watchface/fluid/WfFileTransInfo;", "b", "(Lcom/heytap/health/watchface/fluid/WfFileTransInfo;)V", "J", "()J", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.cu2, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CardCache {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public WfFileTransInfo data;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long createdAtMillis;

    public CardCache(@NotNull WfFileTransInfo data, long j) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.createdAtMillis = j;
    }

    /* renamed from: a, reason: from getter */
    public final long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    public final void b(@NotNull WfFileTransInfo wfFileTransInfo) {
        Intrinsics.checkNotNullParameter(wfFileTransInfo, "<set-?>");
        this.data = wfFileTransInfo;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardCache)) {
            return false;
        }
        CardCache cardCache = (CardCache) other;
        return Intrinsics.areEqual(this.data, cardCache.data) && this.createdAtMillis == cardCache.createdAtMillis;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + Long.hashCode(this.createdAtMillis);
    }

    @NotNull
    public String toString() {
        return "CardCache(data=" + this.data + ", createdAtMillis=" + this.createdAtMillis + ")";
    }
}
