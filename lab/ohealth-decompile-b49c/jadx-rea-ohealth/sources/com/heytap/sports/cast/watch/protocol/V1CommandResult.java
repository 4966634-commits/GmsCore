package com.heytap.sports.cast.watch.protocol;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.EndRejection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0014\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0011\u0010!\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/d;", "", "", "resCode", "detailReasonCode", "Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "detailReason", "Lcom/oplus/aiunit/vision/nx6;", "endRejection", "<init>", "(ILjava/lang/Integer;Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;Lcom/oplus/aiunit/vision/nx6;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "c", "Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "()Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "Lcom/oplus/aiunit/vision/nx6;", "()Lcom/oplus/aiunit/vision/nx6;", "e", "()Z", "isSuccess", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.sports.cast.watch.protocol.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class V1CommandResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int resCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer detailReasonCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EndDetailReason detailReason;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final EndRejection endRejection;

    public V1CommandResult(int i, @Nullable Integer num, @NotNull EndDetailReason detailReason, @Nullable EndRejection endRejection) {
        Intrinsics.checkNotNullParameter(detailReason, "detailReason");
        this.resCode = i;
        this.detailReasonCode = num;
        this.detailReason = detailReason;
        this.endRejection = endRejection;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EndDetailReason getDetailReason() {
        return this.detailReason;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getDetailReasonCode() {
        return this.detailReasonCode;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final EndRejection getEndRejection() {
        return this.endRejection;
    }

    /* renamed from: d, reason: from getter */
    public final int getResCode() {
        return this.resCode;
    }

    public final boolean e() {
        return this.resCode == 100000;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V1CommandResult)) {
            return false;
        }
        V1CommandResult v1CommandResult = (V1CommandResult) other;
        return this.resCode == v1CommandResult.resCode && Intrinsics.areEqual(this.detailReasonCode, v1CommandResult.detailReasonCode) && this.detailReason == v1CommandResult.detailReason && Intrinsics.areEqual(this.endRejection, v1CommandResult.endRejection);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.resCode) * 31;
        Integer num = this.detailReasonCode;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.detailReason.hashCode()) * 31;
        EndRejection endRejection = this.endRejection;
        return iHashCode2 + (endRejection != null ? endRejection.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V1CommandResult(resCode=" + this.resCode + ", detailReasonCode=" + this.detailReasonCode + ", detailReason=" + this.detailReason + ", endRejection=" + this.endRejection + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ V1CommandResult(int i, Integer num, EndDetailReason endDetailReason, EndRejection endRejection, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        num = (i2 & 2) != 0 ? null : num;
        this(i, num, (i2 & 4) != 0 ? EndDetailReason.INSTANCE.a(num) : endDetailReason, (i2 & 8) != 0 ? null : endRejection);
    }
}
