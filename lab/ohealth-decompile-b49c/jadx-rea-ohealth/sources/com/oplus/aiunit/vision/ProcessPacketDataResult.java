package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/xze;", "", "", "processCode", "nextPacketStartTime", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "d", "(I)V", "c", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.xze, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ProcessPacketDataResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int processCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int nextPacketStartTime;

    public ProcessPacketDataResult(int i, int i2) {
        this.processCode = i;
        this.nextPacketStartTime = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getNextPacketStartTime() {
        return this.nextPacketStartTime;
    }

    /* renamed from: b, reason: from getter */
    public final int getProcessCode() {
        return this.processCode;
    }

    public final void c(int i) {
        this.nextPacketStartTime = i;
    }

    public final void d(int i) {
        this.processCode = i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessPacketDataResult)) {
            return false;
        }
        ProcessPacketDataResult processPacketDataResult = (ProcessPacketDataResult) other;
        return this.processCode == processPacketDataResult.processCode && this.nextPacketStartTime == processPacketDataResult.nextPacketStartTime;
    }

    public int hashCode() {
        return (Integer.hashCode(this.processCode) * 31) + Integer.hashCode(this.nextPacketStartTime);
    }

    @NotNull
    public String toString() {
        return "ProcessPacketDataResult(processCode=" + this.processCode + ", nextPacketStartTime=" + this.nextPacketStartTime + ")";
    }
}
