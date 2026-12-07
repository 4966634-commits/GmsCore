package com.heytap.health.cervical_vertebra.bean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoice;", "Ljava/io/Serializable;", "prepare", "Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoiceItem;", "success", "fail", "<init>", "(Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoiceItem;Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoiceItem;Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoiceItem;)V", "getPrepare", "()Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoiceItem;", "getSuccess", "getFail", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class CalibrationVoice implements Serializable {

    @Nullable
    private final CalibrationVoiceItem fail;

    @Nullable
    private final CalibrationVoiceItem prepare;

    @Nullable
    private final CalibrationVoiceItem success;

    public CalibrationVoice(@Nullable CalibrationVoiceItem calibrationVoiceItem, @Nullable CalibrationVoiceItem calibrationVoiceItem2, @Nullable CalibrationVoiceItem calibrationVoiceItem3) {
        this.prepare = calibrationVoiceItem;
        this.success = calibrationVoiceItem2;
        this.fail = calibrationVoiceItem3;
    }

    public static /* synthetic */ CalibrationVoice copy$default(CalibrationVoice calibrationVoice, CalibrationVoiceItem calibrationVoiceItem, CalibrationVoiceItem calibrationVoiceItem2, CalibrationVoiceItem calibrationVoiceItem3, int i, Object obj) {
        if ((i & 1) != 0) {
            calibrationVoiceItem = calibrationVoice.prepare;
        }
        if ((i & 2) != 0) {
            calibrationVoiceItem2 = calibrationVoice.success;
        }
        if ((i & 4) != 0) {
            calibrationVoiceItem3 = calibrationVoice.fail;
        }
        return calibrationVoice.copy(calibrationVoiceItem, calibrationVoiceItem2, calibrationVoiceItem3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final CalibrationVoiceItem getPrepare() {
        return this.prepare;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final CalibrationVoiceItem getSuccess() {
        return this.success;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final CalibrationVoiceItem getFail() {
        return this.fail;
    }

    @NotNull
    public final CalibrationVoice copy(@Nullable CalibrationVoiceItem prepare, @Nullable CalibrationVoiceItem success, @Nullable CalibrationVoiceItem fail) {
        return new CalibrationVoice(prepare, success, fail);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalibrationVoice)) {
            return false;
        }
        CalibrationVoice calibrationVoice = (CalibrationVoice) other;
        return Intrinsics.areEqual(this.prepare, calibrationVoice.prepare) && Intrinsics.areEqual(this.success, calibrationVoice.success) && Intrinsics.areEqual(this.fail, calibrationVoice.fail);
    }

    @Nullable
    public final CalibrationVoiceItem getFail() {
        return this.fail;
    }

    @Nullable
    public final CalibrationVoiceItem getPrepare() {
        return this.prepare;
    }

    @Nullable
    public final CalibrationVoiceItem getSuccess() {
        return this.success;
    }

    public int hashCode() {
        CalibrationVoiceItem calibrationVoiceItem = this.prepare;
        int iHashCode = (calibrationVoiceItem == null ? 0 : calibrationVoiceItem.hashCode()) * 31;
        CalibrationVoiceItem calibrationVoiceItem2 = this.success;
        int iHashCode2 = (iHashCode + (calibrationVoiceItem2 == null ? 0 : calibrationVoiceItem2.hashCode())) * 31;
        CalibrationVoiceItem calibrationVoiceItem3 = this.fail;
        return iHashCode2 + (calibrationVoiceItem3 != null ? calibrationVoiceItem3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CalibrationVoice(prepare=" + this.prepare + ", success=" + this.success + ", fail=" + this.fail + ")";
    }
}
