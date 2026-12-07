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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0016\u0010\u0012R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/cqn;", "", "", "Lcom/oplus/aiunit/vision/h13;", "renderPoints", "insertedPoints", "", "duplicateCount", "Lcom/oplus/aiunit/vision/krn;", "seqGaps", "", "requiresFullRedraw", "<init>", "(Ljava/util/List;Ljava/util/List;ILjava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "I", "d", "e", "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.cqn, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class TrackMergeResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CastTrackPoint> renderPoints;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CastTrackPoint> insertedPoints;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int duplicateCount;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TrackSeqGap> seqGaps;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean requiresFullRedraw;

    public TrackMergeResult(@NotNull List<CastTrackPoint> renderPoints, @NotNull List<CastTrackPoint> insertedPoints, int i, @NotNull List<TrackSeqGap> seqGaps, boolean z) {
        Intrinsics.checkNotNullParameter(renderPoints, "renderPoints");
        Intrinsics.checkNotNullParameter(insertedPoints, "insertedPoints");
        Intrinsics.checkNotNullParameter(seqGaps, "seqGaps");
        this.renderPoints = renderPoints;
        this.insertedPoints = insertedPoints;
        this.duplicateCount = i;
        this.seqGaps = seqGaps;
        this.requiresFullRedraw = z;
    }

    /* renamed from: a, reason: from getter */
    public final int getDuplicateCount() {
        return this.duplicateCount;
    }

    @NotNull
    public final List<CastTrackPoint> b() {
        return this.insertedPoints;
    }

    @NotNull
    public final List<CastTrackPoint> c() {
        return this.renderPoints;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getRequiresFullRedraw() {
        return this.requiresFullRedraw;
    }

    @NotNull
    public final List<TrackSeqGap> e() {
        return this.seqGaps;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackMergeResult)) {
            return false;
        }
        TrackMergeResult trackMergeResult = (TrackMergeResult) other;
        return Intrinsics.areEqual(this.renderPoints, trackMergeResult.renderPoints) && Intrinsics.areEqual(this.insertedPoints, trackMergeResult.insertedPoints) && this.duplicateCount == trackMergeResult.duplicateCount && Intrinsics.areEqual(this.seqGaps, trackMergeResult.seqGaps) && this.requiresFullRedraw == trackMergeResult.requiresFullRedraw;
    }

    public int hashCode() {
        return (((((((this.renderPoints.hashCode() * 31) + this.insertedPoints.hashCode()) * 31) + Integer.hashCode(this.duplicateCount)) * 31) + this.seqGaps.hashCode()) * 31) + Boolean.hashCode(this.requiresFullRedraw);
    }

    @NotNull
    public String toString() {
        return "TrackMergeResult(renderPoints=" + this.renderPoints + ", insertedPoints=" + this.insertedPoints + ", duplicateCount=" + this.duplicateCount + ", seqGaps=" + this.seqGaps + ", requiresFullRedraw=" + this.requiresFullRedraw + ")";
    }
}
