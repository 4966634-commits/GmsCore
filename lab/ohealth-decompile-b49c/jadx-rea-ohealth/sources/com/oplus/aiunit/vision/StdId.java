package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/n7l;", "", "", "duid", "ouid", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.n7l, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class StdId {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String duid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String ouid;

    public StdId(@Nullable String str, @Nullable String str2) {
        this.duid = str;
        this.ouid = str2;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getDuid() {
        return this.duid;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getOuid() {
        return this.ouid;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StdId)) {
            return false;
        }
        StdId stdId = (StdId) other;
        return Intrinsics.areEqual(this.duid, stdId.duid) && Intrinsics.areEqual(this.ouid, stdId.ouid);
    }

    public int hashCode() {
        String str = this.duid;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.ouid;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StdId(duid=" + this.duid + ", ouid=" + this.ouid + ")";
    }
}
