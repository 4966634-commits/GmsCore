package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/fkf;", "", "", "quietSwitch", "", "highValue", "lowValue", "<init>", "(ZII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "I", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fkf, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class QuietHeartRateSetting {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean quietSwitch;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int highValue;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int lowValue;

    public QuietHeartRateSetting(boolean z, int i, int i2) {
        this.quietSwitch = z;
        this.highValue = i;
        this.lowValue = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getHighValue() {
        return this.highValue;
    }

    /* renamed from: b, reason: from getter */
    public final int getLowValue() {
        return this.lowValue;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getQuietSwitch() {
        return this.quietSwitch;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuietHeartRateSetting)) {
            return false;
        }
        QuietHeartRateSetting quietHeartRateSetting = (QuietHeartRateSetting) other;
        return this.quietSwitch == quietHeartRateSetting.quietSwitch && this.highValue == quietHeartRateSetting.highValue && this.lowValue == quietHeartRateSetting.lowValue;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.quietSwitch) * 31) + Integer.hashCode(this.highValue)) * 31) + Integer.hashCode(this.lowValue);
    }

    @NotNull
    public String toString() {
        return "QuietHeartRateSetting(quietSwitch=" + this.quietSwitch + ", highValue=" + this.highValue + ", lowValue=" + this.lowValue + ")";
    }
}
