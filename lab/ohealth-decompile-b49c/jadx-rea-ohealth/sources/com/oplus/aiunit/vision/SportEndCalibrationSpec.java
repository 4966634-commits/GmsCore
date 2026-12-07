package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.realtime.SportEndCalibrationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJB\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001e\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/t8k;", "", "Lcom/heytap/sports/cast/realtime/SportEndCalibrationType;", "type", "", "currentValue", "minValue", "maxValue", "step", "<init>", "(Lcom/heytap/sports/cast/realtime/SportEndCalibrationType;IIII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/realtime/SportEndCalibrationType;IIII)Lcom/oplus/aiunit/vision/t8k;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/sports/cast/realtime/SportEndCalibrationType;", "g", "()Lcom/heytap/sports/cast/realtime/SportEndCalibrationType;", "b", "I", "c", "e", "d", "f", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.t8k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportEndCalibrationSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportEndCalibrationType type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int currentValue;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int minValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int maxValue;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int step;

    public SportEndCalibrationSpec(@NotNull SportEndCalibrationType type, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.currentValue = i;
        this.minValue = i2;
        this.maxValue = i3;
        this.step = i4;
    }

    public static /* synthetic */ SportEndCalibrationSpec b(SportEndCalibrationSpec sportEndCalibrationSpec, SportEndCalibrationType sportEndCalibrationType, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            sportEndCalibrationType = sportEndCalibrationSpec.type;
        }
        if ((i5 & 2) != 0) {
            i = sportEndCalibrationSpec.currentValue;
        }
        if ((i5 & 4) != 0) {
            i2 = sportEndCalibrationSpec.minValue;
        }
        if ((i5 & 8) != 0) {
            i3 = sportEndCalibrationSpec.maxValue;
        }
        if ((i5 & 16) != 0) {
            i4 = sportEndCalibrationSpec.step;
        }
        int i6 = i4;
        int i7 = i2;
        return sportEndCalibrationSpec.a(sportEndCalibrationType, i, i7, i3, i6);
    }

    @NotNull
    public final SportEndCalibrationSpec a(@NotNull SportEndCalibrationType type, int currentValue, int minValue, int maxValue, int step) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new SportEndCalibrationSpec(type, currentValue, minValue, maxValue, step);
    }

    /* renamed from: c, reason: from getter */
    public final int getCurrentValue() {
        return this.currentValue;
    }

    /* renamed from: d, reason: from getter */
    public final int getMaxValue() {
        return this.maxValue;
    }

    /* renamed from: e, reason: from getter */
    public final int getMinValue() {
        return this.minValue;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportEndCalibrationSpec)) {
            return false;
        }
        SportEndCalibrationSpec sportEndCalibrationSpec = (SportEndCalibrationSpec) other;
        return this.type == sportEndCalibrationSpec.type && this.currentValue == sportEndCalibrationSpec.currentValue && this.minValue == sportEndCalibrationSpec.minValue && this.maxValue == sportEndCalibrationSpec.maxValue && this.step == sportEndCalibrationSpec.step;
    }

    /* renamed from: f, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final SportEndCalibrationType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((this.type.hashCode() * 31) + Integer.hashCode(this.currentValue)) * 31) + Integer.hashCode(this.minValue)) * 31) + Integer.hashCode(this.maxValue)) * 31) + Integer.hashCode(this.step);
    }

    @NotNull
    public String toString() {
        return "SportEndCalibrationSpec(type=" + this.type + ", currentValue=" + this.currentValue + ", minValue=" + this.minValue + ", maxValue=" + this.maxValue + ", step=" + this.step + ")";
    }
}
