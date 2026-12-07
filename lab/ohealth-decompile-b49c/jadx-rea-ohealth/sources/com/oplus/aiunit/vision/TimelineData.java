package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/ugn;", "", "", "Lcom/oplus/aiunit/vision/hhn;", "nodes", "Lcom/oplus/aiunit/vision/vjm;", "tags", "<init>", "(Ljava/util/List;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "b", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "d", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ugn, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class TimelineData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<hhn> nodes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<vjm> tags;

    /* JADX WARN: Multi-variable type inference failed */
    public TimelineData(@NotNull List<? extends hhn> nodes, @NotNull List<? extends vjm> tags) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.nodes = nodes;
        this.tags = tags;
    }

    @NotNull
    public final List<hhn> a() {
        return this.nodes;
    }

    @NotNull
    public final List<vjm> b() {
        return this.tags;
    }

    @NotNull
    public final List<hhn> c() {
        return this.nodes;
    }

    @NotNull
    public final List<vjm> d() {
        return this.tags;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimelineData)) {
            return false;
        }
        TimelineData timelineData = (TimelineData) other;
        return Intrinsics.areEqual(this.nodes, timelineData.nodes) && Intrinsics.areEqual(this.tags, timelineData.tags);
    }

    public int hashCode() {
        return (this.nodes.hashCode() * 31) + this.tags.hashCode();
    }

    @NotNull
    public String toString() {
        return "TimelineData(nodes=" + this.nodes + ", tags=" + this.tags + ")";
    }
}
