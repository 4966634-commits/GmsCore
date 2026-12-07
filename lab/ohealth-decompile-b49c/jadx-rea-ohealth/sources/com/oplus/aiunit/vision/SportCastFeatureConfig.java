package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/v0k;", "", "", "gpsSupportOption", "countdown321Option", "calibrationSupportOption", "calibrationDataType", "hrZonesVersion", "<init>", "(IIILjava/lang/Integer;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getGpsSupportOption", "b", "getCountdown321Option", "c", "getCalibrationSupportOption", "d", "Ljava/lang/Integer;", "getCalibrationDataType", "()Ljava/lang/Integer;", "e", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.v0k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastFeatureConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int gpsSupportOption;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int countdown321Option;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int calibrationSupportOption;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer calibrationDataType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int hrZonesVersion;

    public SportCastFeatureConfig(int i, int i2, int i3, @Nullable Integer num, int i4) {
        this.gpsSupportOption = i;
        this.countdown321Option = i2;
        this.calibrationSupportOption = i3;
        this.calibrationDataType = num;
        this.hrZonesVersion = i4;
    }

    /* renamed from: a, reason: from getter */
    public final int getHrZonesVersion() {
        return this.hrZonesVersion;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastFeatureConfig)) {
            return false;
        }
        SportCastFeatureConfig sportCastFeatureConfig = (SportCastFeatureConfig) other;
        return this.gpsSupportOption == sportCastFeatureConfig.gpsSupportOption && this.countdown321Option == sportCastFeatureConfig.countdown321Option && this.calibrationSupportOption == sportCastFeatureConfig.calibrationSupportOption && Intrinsics.areEqual(this.calibrationDataType, sportCastFeatureConfig.calibrationDataType) && this.hrZonesVersion == sportCastFeatureConfig.hrZonesVersion;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.gpsSupportOption) * 31) + Integer.hashCode(this.countdown321Option)) * 31) + Integer.hashCode(this.calibrationSupportOption)) * 31;
        Integer num = this.calibrationDataType;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.hrZonesVersion);
    }

    @NotNull
    public String toString() {
        return "SportCastFeatureConfig(gpsSupportOption=" + this.gpsSupportOption + ", countdown321Option=" + this.countdown321Option + ", calibrationSupportOption=" + this.calibrationSupportOption + ", calibrationDataType=" + this.calibrationDataType + ", hrZonesVersion=" + this.hrZonesVersion + ")";
    }
}
