package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001f\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b \u0010\u0018¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/wfa;", "", "", "decentralizedSwitch", "intervalRandom", "maxInterval", "discreteTime1", "discreteTime2", "<init>", "(JJJJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "f", "(J)V", "b", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", "e", "j", "g", CmcdData.STREAMING_FORMAT_HLS, "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.wfa, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class IntervalTimeParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public long decentralizedSwitch;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long intervalRandom;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public long maxInterval;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public long discreteTime1;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public long discreteTime2;

    public IntervalTimeParams() {
        this(0L, 0L, 0L, 0L, 0L, 31, null);
    }

    /* renamed from: a, reason: from getter */
    public final long getDecentralizedSwitch() {
        return this.decentralizedSwitch;
    }

    /* renamed from: b, reason: from getter */
    public final long getDiscreteTime1() {
        return this.discreteTime1;
    }

    /* renamed from: c, reason: from getter */
    public final long getDiscreteTime2() {
        return this.discreteTime2;
    }

    /* renamed from: d, reason: from getter */
    public final long getIntervalRandom() {
        return this.intervalRandom;
    }

    /* renamed from: e, reason: from getter */
    public final long getMaxInterval() {
        return this.maxInterval;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntervalTimeParams)) {
            return false;
        }
        IntervalTimeParams intervalTimeParams = (IntervalTimeParams) other;
        return this.decentralizedSwitch == intervalTimeParams.decentralizedSwitch && this.intervalRandom == intervalTimeParams.intervalRandom && this.maxInterval == intervalTimeParams.maxInterval && this.discreteTime1 == intervalTimeParams.discreteTime1 && this.discreteTime2 == intervalTimeParams.discreteTime2;
    }

    public final void f(long j) {
        this.decentralizedSwitch = j;
    }

    public final void g(long j) {
        this.discreteTime1 = j;
    }

    public final void h(long j) {
        this.discreteTime2 = j;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.decentralizedSwitch) * 31) + Long.hashCode(this.intervalRandom)) * 31) + Long.hashCode(this.maxInterval)) * 31) + Long.hashCode(this.discreteTime1)) * 31) + Long.hashCode(this.discreteTime2);
    }

    public final void i(long j) {
        this.intervalRandom = j;
    }

    public final void j(long j) {
        this.maxInterval = j;
    }

    @NotNull
    public String toString() {
        return "IntervalTimeParams(decentralizedSwitch=" + this.decentralizedSwitch + ", intervalRandom=" + this.intervalRandom + ", maxInterval=" + this.maxInterval + ", discreteTime1=" + this.discreteTime1 + ", discreteTime2=" + this.discreteTime2 + ")";
    }

    public IntervalTimeParams(long j, long j2, long j3, long j4, long j5) {
        this.decentralizedSwitch = j;
        this.intervalRandom = j2;
        this.maxInterval = j3;
        this.discreteTime1 = j4;
        this.discreteTime2 = j5;
    }

    public /* synthetic */ IntervalTimeParams(long j, long j2, long j3, long j4, long j5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? 0L : j4, (i & 16) != 0 ? 0L : j5);
    }
}
