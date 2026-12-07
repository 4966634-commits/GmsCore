package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/rgj;", "", "", "min", "max", "", "drawZeroAuxLine", "<init>", "(FFZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "c", "()F", "b", "Z", "()Z", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.rgj, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SlopeAxisConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float min;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float max;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean drawZeroAuxLine;

    public SlopeAxisConfig() {
        this(0.0f, 0.0f, false, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getDrawZeroAuxLine() {
        return this.drawZeroAuxLine;
    }

    /* renamed from: b, reason: from getter */
    public final float getMax() {
        return this.max;
    }

    /* renamed from: c, reason: from getter */
    public final float getMin() {
        return this.min;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlopeAxisConfig)) {
            return false;
        }
        SlopeAxisConfig slopeAxisConfig = (SlopeAxisConfig) other;
        return Float.compare(this.min, slopeAxisConfig.min) == 0 && Float.compare(this.max, slopeAxisConfig.max) == 0 && this.drawZeroAuxLine == slopeAxisConfig.drawZeroAuxLine;
    }

    public int hashCode() {
        return (((Float.hashCode(this.min) * 31) + Float.hashCode(this.max)) * 31) + Boolean.hashCode(this.drawZeroAuxLine);
    }

    @NotNull
    public String toString() {
        return "SlopeAxisConfig(min=" + this.min + ", max=" + this.max + ", drawZeroAuxLine=" + this.drawZeroAuxLine + ")";
    }

    public SlopeAxisConfig(float f, float f2, boolean z) {
        this.min = f;
        this.max = f2;
        this.drawZeroAuxLine = z;
    }

    public /* synthetic */ SlopeAxisConfig(float f, float f2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? -10.0f : f, (i & 2) != 0 ? 40.0f : f2, (i & 4) != 0 ? false : z);
    }
}
