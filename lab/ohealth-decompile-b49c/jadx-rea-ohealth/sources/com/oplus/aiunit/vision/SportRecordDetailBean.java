package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/ckk;", "", "", "dataJson", "", "maxHeartRate", "bestStepRate", "<init>", "(Ljava/lang/String;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "setDataJson", "(Ljava/lang/String;)V", "I", "c", "setMaxHeartRate", "(I)V", "setBestStepRate", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ckk, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class SportRecordDetailBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String dataJson;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int maxHeartRate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int bestStepRate;

    public SportRecordDetailBean(@NotNull String dataJson, int i, int i2) {
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        this.dataJson = dataJson;
        this.maxHeartRate = i;
        this.bestStepRate = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getBestStepRate() {
        return this.bestStepRate;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDataJson() {
        return this.dataJson;
    }

    /* renamed from: c, reason: from getter */
    public final int getMaxHeartRate() {
        return this.maxHeartRate;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportRecordDetailBean)) {
            return false;
        }
        SportRecordDetailBean sportRecordDetailBean = (SportRecordDetailBean) other;
        return Intrinsics.areEqual(this.dataJson, sportRecordDetailBean.dataJson) && this.maxHeartRate == sportRecordDetailBean.maxHeartRate && this.bestStepRate == sportRecordDetailBean.bestStepRate;
    }

    public int hashCode() {
        return (((this.dataJson.hashCode() * 31) + Integer.hashCode(this.maxHeartRate)) * 31) + Integer.hashCode(this.bestStepRate);
    }

    @NotNull
    public String toString() {
        return "SportRecordDetailBean(dataJson=" + this.dataJson + ", maxHeartRate=" + this.maxHeartRate + ", bestStepRate=" + this.bestStepRate + ")";
    }
}
