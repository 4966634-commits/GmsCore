package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/fm5;", "", "", "", "orderedBetweenIds", "orderedTopIds", "", "Lcom/oplus/aiunit/vision/om5;", "slotStates", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fm5, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class DepthOverlayEditSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Long> orderedBetweenIds;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Long> orderedTopIds;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<Long, DepthOverlaySlotStateRecord> slotStates;

    public DepthOverlayEditSnapshot(@NotNull List<Long> orderedBetweenIds, @NotNull List<Long> orderedTopIds, @NotNull Map<Long, DepthOverlaySlotStateRecord> slotStates) {
        Intrinsics.checkNotNullParameter(orderedBetweenIds, "orderedBetweenIds");
        Intrinsics.checkNotNullParameter(orderedTopIds, "orderedTopIds");
        Intrinsics.checkNotNullParameter(slotStates, "slotStates");
        this.orderedBetweenIds = orderedBetweenIds;
        this.orderedTopIds = orderedTopIds;
        this.slotStates = slotStates;
    }

    @NotNull
    public final List<Long> a() {
        return this.orderedBetweenIds;
    }

    @NotNull
    public final List<Long> b() {
        return this.orderedTopIds;
    }

    @NotNull
    public final Map<Long, DepthOverlaySlotStateRecord> c() {
        return this.slotStates;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepthOverlayEditSnapshot)) {
            return false;
        }
        DepthOverlayEditSnapshot depthOverlayEditSnapshot = (DepthOverlayEditSnapshot) other;
        return Intrinsics.areEqual(this.orderedBetweenIds, depthOverlayEditSnapshot.orderedBetweenIds) && Intrinsics.areEqual(this.orderedTopIds, depthOverlayEditSnapshot.orderedTopIds) && Intrinsics.areEqual(this.slotStates, depthOverlayEditSnapshot.slotStates);
    }

    public int hashCode() {
        return (((this.orderedBetweenIds.hashCode() * 31) + this.orderedTopIds.hashCode()) * 31) + this.slotStates.hashCode();
    }

    @NotNull
    public String toString() {
        return "DepthOverlayEditSnapshot(orderedBetweenIds=" + this.orderedBetweenIds + ", orderedTopIds=" + this.orderedTopIds + ", slotStates=" + this.slotStates + ")";
    }
}
