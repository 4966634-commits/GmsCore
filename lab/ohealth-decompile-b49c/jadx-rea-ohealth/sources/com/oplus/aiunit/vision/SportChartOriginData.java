package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/q5k;", "", "", "timestamp", "", "data", "", "state", "<init>", "(JFI)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JFI)Lcom/oplus/aiunit/vision/q5k;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "J", "e", "()J", CmcdData.STREAMING_FORMAT_HLS, "(J)V", "b", UserInfo.SEX_FEMALE, "c", "()F", "f", "(F)V", "I", "d", "g", "(I)V", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.q5k, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class SportChartOriginData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public long timestamp;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public float data;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int state;

    public SportChartOriginData(long j, float f, int i) {
        this.timestamp = j;
        this.data = f;
        this.state = i;
    }

    public static /* synthetic */ SportChartOriginData b(SportChartOriginData sportChartOriginData, long j, float f, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = sportChartOriginData.timestamp;
        }
        if ((i2 & 2) != 0) {
            f = sportChartOriginData.data;
        }
        if ((i2 & 4) != 0) {
            i = sportChartOriginData.state;
        }
        return sportChartOriginData.a(j, f, i);
    }

    @NotNull
    public final SportChartOriginData a(long timestamp, float data, int state) {
        return new SportChartOriginData(timestamp, data, state);
    }

    /* renamed from: c, reason: from getter */
    public final float getData() {
        return this.data;
    }

    /* renamed from: d, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* renamed from: e, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportChartOriginData)) {
            return false;
        }
        SportChartOriginData sportChartOriginData = (SportChartOriginData) other;
        return this.timestamp == sportChartOriginData.timestamp && Float.compare(this.data, sportChartOriginData.data) == 0 && this.state == sportChartOriginData.state;
    }

    public final void f(float f) {
        this.data = f;
    }

    public final void g(int i) {
        this.state = i;
    }

    public final void h(long j) {
        this.timestamp = j;
    }

    public int hashCode() {
        return (((Long.hashCode(this.timestamp) * 31) + Float.hashCode(this.data)) * 31) + Integer.hashCode(this.state);
    }

    @NotNull
    public String toString() {
        return "SportChartOriginData(timestamp=" + this.timestamp + ", data=" + this.data + ", state=" + this.state + ")";
    }

    public /* synthetic */ SportChartOriginData(long j, float f, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, f, (i2 & 4) != 0 ? 0 : i);
    }
}
