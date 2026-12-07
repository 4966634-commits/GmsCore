package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/qof;", "", "", "primaryToGridGapDp", "fixedGridHeightDp", "<init>", "(FLjava/lang/Float;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "()F", "b", "Ljava/lang/Float;", "getFixedGridHeightDp", "()Ljava/lang/Float;", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qof, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeGridLayoutSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float primaryToGridGapDp;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float fixedGridHeightDp;

    public RealtimeGridLayoutSpec(float f, @Nullable Float f2) {
        this.primaryToGridGapDp = f;
        this.fixedGridHeightDp = f2;
    }

    /* renamed from: a, reason: from getter */
    public final float getPrimaryToGridGapDp() {
        return this.primaryToGridGapDp;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeGridLayoutSpec)) {
            return false;
        }
        RealtimeGridLayoutSpec realtimeGridLayoutSpec = (RealtimeGridLayoutSpec) other;
        return Float.compare(this.primaryToGridGapDp, realtimeGridLayoutSpec.primaryToGridGapDp) == 0 && Intrinsics.areEqual((Object) this.fixedGridHeightDp, (Object) realtimeGridLayoutSpec.fixedGridHeightDp);
    }

    public int hashCode() {
        int iHashCode = Float.hashCode(this.primaryToGridGapDp) * 31;
        Float f = this.fixedGridHeightDp;
        return iHashCode + (f == null ? 0 : f.hashCode());
    }

    @NotNull
    public String toString() {
        return "RealtimeGridLayoutSpec(primaryToGridGapDp=" + this.primaryToGridGapDp + ", fixedGridHeightDp=" + this.fixedGridHeightDp + ")";
    }
}
