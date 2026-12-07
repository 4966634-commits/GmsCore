package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/mv7;", "", "", "distance", RecordCombinedLineChart.KEY_PACE, "state", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "setDistance", "(I)V", "b", "setPace", "c", "setState", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mv7, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class FiveKmCalData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int distance;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int pace;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int state;

    public FiveKmCalData(int i, int i2, int i3) {
        this.distance = i;
        this.pace = i2;
        this.state = i3;
    }

    /* renamed from: a, reason: from getter */
    public final int getDistance() {
        return this.distance;
    }

    /* renamed from: b, reason: from getter */
    public final int getPace() {
        return this.pace;
    }

    /* renamed from: c, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FiveKmCalData)) {
            return false;
        }
        FiveKmCalData fiveKmCalData = (FiveKmCalData) other;
        return this.distance == fiveKmCalData.distance && this.pace == fiveKmCalData.pace && this.state == fiveKmCalData.state;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.distance) * 31) + Integer.hashCode(this.pace)) * 31) + Integer.hashCode(this.state);
    }

    @NotNull
    public String toString() {
        return "FiveKmCalData(distance=" + this.distance + ", pace=" + this.pace + ", state=" + this.state + ")";
    }
}
