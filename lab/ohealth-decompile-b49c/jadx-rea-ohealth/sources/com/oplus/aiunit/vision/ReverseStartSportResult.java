package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/z3h;", "", "", "resCode", "Lcom/oplus/aiunit/vision/wok;", "sessionSnapshot", "<init>", "(ILcom/oplus/aiunit/vision/wok;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Lcom/oplus/aiunit/vision/wok;", "()Lcom/oplus/aiunit/vision/wok;", "c", "()Z", "isSuccess", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.z3h, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class ReverseStartSportResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int resCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final SportSessionStartSnapshot sessionSnapshot;

    public ReverseStartSportResult(int i, @Nullable SportSessionStartSnapshot sportSessionStartSnapshot) {
        this.resCode = i;
        this.sessionSnapshot = sportSessionStartSnapshot;
    }

    /* renamed from: a, reason: from getter */
    public final int getResCode() {
        return this.resCode;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final SportSessionStartSnapshot getSessionSnapshot() {
        return this.sessionSnapshot;
    }

    public final boolean c() {
        return this.resCode == 100000;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReverseStartSportResult)) {
            return false;
        }
        ReverseStartSportResult reverseStartSportResult = (ReverseStartSportResult) other;
        return this.resCode == reverseStartSportResult.resCode && Intrinsics.areEqual(this.sessionSnapshot, reverseStartSportResult.sessionSnapshot);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.resCode) * 31;
        SportSessionStartSnapshot sportSessionStartSnapshot = this.sessionSnapshot;
        return iHashCode + (sportSessionStartSnapshot == null ? 0 : sportSessionStartSnapshot.hashCode());
    }

    @NotNull
    public String toString() {
        return "ReverseStartSportResult(resCode=" + this.resCode + ", sessionSnapshot=" + this.sessionSnapshot + ")";
    }

    public /* synthetic */ ReverseStartSportResult(int i, SportSessionStartSnapshot sportSessionStartSnapshot, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : sportSessionStartSnapshot);
    }
}
