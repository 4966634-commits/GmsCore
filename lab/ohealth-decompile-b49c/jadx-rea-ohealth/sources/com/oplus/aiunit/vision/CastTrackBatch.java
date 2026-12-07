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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/f13;", "", "", "Lcom/oplus/aiunit/vision/h13;", "points", "", "isGapPatch", "<init>", "(Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.f13, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class CastTrackBatch {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CastTrackPoint> points;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isGapPatch;

    public CastTrackBatch(@NotNull List<CastTrackPoint> points, boolean z) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.points = points;
        this.isGapPatch = z;
    }

    @NotNull
    public final List<CastTrackPoint> a() {
        return this.points;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsGapPatch() {
        return this.isGapPatch;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastTrackBatch)) {
            return false;
        }
        CastTrackBatch castTrackBatch = (CastTrackBatch) other;
        return Intrinsics.areEqual(this.points, castTrackBatch.points) && this.isGapPatch == castTrackBatch.isGapPatch;
    }

    public int hashCode() {
        return (this.points.hashCode() * 31) + Boolean.hashCode(this.isGapPatch);
    }

    @NotNull
    public String toString() {
        return "CastTrackBatch(points=" + this.points + ", isGapPatch=" + this.isGapPatch + ")";
    }
}
