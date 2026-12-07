package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0006\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/g47;", "", "", "recordId", "", "isGtMonth", "isThirdPartyRecord", "isThirdPartyTaycanRecord", "<init>", "(Ljava/lang/String;ZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Z", "()Z", "c", "d", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.g47, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class ExerciseIntensityRecordState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String recordId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isGtMonth;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isThirdPartyRecord;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isThirdPartyTaycanRecord;

    public ExerciseIntensityRecordState() {
        this(null, false, false, false, 15, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getRecordId() {
        return this.recordId;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsGtMonth() {
        return this.isGtMonth;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsThirdPartyTaycanRecord() {
        return this.isThirdPartyTaycanRecord;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExerciseIntensityRecordState)) {
            return false;
        }
        ExerciseIntensityRecordState exerciseIntensityRecordState = (ExerciseIntensityRecordState) other;
        return Intrinsics.areEqual(this.recordId, exerciseIntensityRecordState.recordId) && this.isGtMonth == exerciseIntensityRecordState.isGtMonth && this.isThirdPartyRecord == exerciseIntensityRecordState.isThirdPartyRecord && this.isThirdPartyTaycanRecord == exerciseIntensityRecordState.isThirdPartyTaycanRecord;
    }

    public int hashCode() {
        String str = this.recordId;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isGtMonth)) * 31) + Boolean.hashCode(this.isThirdPartyRecord)) * 31) + Boolean.hashCode(this.isThirdPartyTaycanRecord);
    }

    @NotNull
    public String toString() {
        return "ExerciseIntensityRecordState(recordId=" + this.recordId + ", isGtMonth=" + this.isGtMonth + ", isThirdPartyRecord=" + this.isThirdPartyRecord + ", isThirdPartyTaycanRecord=" + this.isThirdPartyTaycanRecord + ")";
    }

    public ExerciseIntensityRecordState(@Nullable String str, boolean z, boolean z2, boolean z3) {
        this.recordId = str;
        this.isGtMonth = z;
        this.isThirdPartyRecord = z2;
        this.isThirdPartyTaycanRecord = z3;
    }

    public /* synthetic */ ExerciseIntensityRecordState(String str, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
    }
}
