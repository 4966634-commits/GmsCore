package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000bR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\u0005¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/p3h;", "", "", "mMaxRetry", "<init>", "(I)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "c", "mRemainRetry", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.p3h, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class RetryOpt {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int mMaxRetry;

    /* renamed from: b, reason: from kotlin metadata */
    public int mRemainRetry;

    public RetryOpt(int i) {
        this.mMaxRetry = i;
        this.mRemainRetry = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getMMaxRetry() {
        return this.mMaxRetry;
    }

    /* renamed from: b, reason: from getter */
    public final int getMRemainRetry() {
        return this.mRemainRetry;
    }

    public final void c(int i) {
        this.mRemainRetry = i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RetryOpt) && this.mMaxRetry == ((RetryOpt) other).mMaxRetry;
    }

    public int hashCode() {
        return this.mMaxRetry;
    }

    @NotNull
    public String toString() {
        return "RetryOpt(mMaxRetry=" + this.mMaxRetry + ")";
    }
}
