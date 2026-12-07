package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/jg7;", "", "", "data", "dataLow", "dataHigh", "", "type", "<init>", "(FFFI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "()F", "b", "c", "d", "I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.jg7, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class FatMaxNotifyArgs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float data;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float dataLow;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float dataHigh;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int type;

    public FatMaxNotifyArgs(float f, float f2, float f3, int i) {
        this.data = f;
        this.dataLow = f2;
        this.dataHigh = f3;
        this.type = i;
    }

    /* renamed from: a, reason: from getter */
    public final float getData() {
        return this.data;
    }

    /* renamed from: b, reason: from getter */
    public final float getDataHigh() {
        return this.dataHigh;
    }

    /* renamed from: c, reason: from getter */
    public final float getDataLow() {
        return this.dataLow;
    }

    /* renamed from: d, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FatMaxNotifyArgs)) {
            return false;
        }
        FatMaxNotifyArgs fatMaxNotifyArgs = (FatMaxNotifyArgs) other;
        return Float.compare(this.data, fatMaxNotifyArgs.data) == 0 && Float.compare(this.dataLow, fatMaxNotifyArgs.dataLow) == 0 && Float.compare(this.dataHigh, fatMaxNotifyArgs.dataHigh) == 0 && this.type == fatMaxNotifyArgs.type;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.data) * 31) + Float.hashCode(this.dataLow)) * 31) + Float.hashCode(this.dataHigh)) * 31) + Integer.hashCode(this.type);
    }

    @NotNull
    public String toString() {
        return "FatMaxNotifyArgs(data=" + this.data + ", dataLow=" + this.dataLow + ", dataHigh=" + this.dataHigh + ", type=" + this.type + ")";
    }
}
