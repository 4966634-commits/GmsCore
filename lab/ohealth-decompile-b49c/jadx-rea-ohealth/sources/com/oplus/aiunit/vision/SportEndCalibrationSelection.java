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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/s8k;", "", "Lcom/heytap/sports/cast/realtime/SportEndCalibrationType;", "type", "", "value", "<init>", "(Lcom/heytap/sports/cast/realtime/SportEndCalibrationType;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/realtime/SportEndCalibrationType;", "()Lcom/heytap/sports/cast/realtime/SportEndCalibrationType;", "b", "I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.s8k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportEndCalibrationSelection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportEndCalibrationType type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int value;

    public SportEndCalibrationSelection(@NotNull SportEndCalibrationType type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.value = i;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SportEndCalibrationType getType() {
        return this.type;
    }

    /* renamed from: b, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportEndCalibrationSelection)) {
            return false;
        }
        SportEndCalibrationSelection sportEndCalibrationSelection = (SportEndCalibrationSelection) other;
        return this.type == sportEndCalibrationSelection.type && this.value == sportEndCalibrationSelection.value;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + Integer.hashCode(this.value);
    }

    @NotNull
    public String toString() {
        return "SportEndCalibrationSelection(type=" + this.type + ", value=" + this.value + ")";
    }
}
