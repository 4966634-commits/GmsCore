package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.menstrual_period.view.compose.PhaseSegment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/xyh;", "", "Lcom/heytap/health/menstrual_period/view/compose/b;", "segment", "", "segStartAngle", "sweepAngle", "<init>", "(Lcom/heytap/health/menstrual_period/view/compose/b;FF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/menstrual_period/view/compose/b;", "b", "()Lcom/heytap/health/menstrual_period/view/compose/b;", UserInfo.SEX_FEMALE, "()F", "c", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.xyh, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class SegmentWithAngle {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PhaseSegment segment;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float segStartAngle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float sweepAngle;

    public SegmentWithAngle(@NotNull PhaseSegment segment, float f, float f2) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        this.segment = segment;
        this.segStartAngle = f;
        this.sweepAngle = f2;
    }

    /* renamed from: a, reason: from getter */
    public final float getSegStartAngle() {
        return this.segStartAngle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PhaseSegment getSegment() {
        return this.segment;
    }

    /* renamed from: c, reason: from getter */
    public final float getSweepAngle() {
        return this.sweepAngle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegmentWithAngle)) {
            return false;
        }
        SegmentWithAngle segmentWithAngle = (SegmentWithAngle) other;
        return Intrinsics.areEqual(this.segment, segmentWithAngle.segment) && Float.compare(this.segStartAngle, segmentWithAngle.segStartAngle) == 0 && Float.compare(this.sweepAngle, segmentWithAngle.sweepAngle) == 0;
    }

    public int hashCode() {
        return (((this.segment.hashCode() * 31) + Float.hashCode(this.segStartAngle)) * 31) + Float.hashCode(this.sweepAngle);
    }

    @NotNull
    public String toString() {
        return "SegmentWithAngle(segment=" + this.segment + ", segStartAngle=" + this.segStartAngle + ", sweepAngle=" + this.sweepAngle + ")";
    }
}
