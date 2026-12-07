package com.heytap.health.menstrual.data;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/menstrual/data/SentSymptomDataInfo;", "", "symptomDataBase64", "", "macAddress", "cycleDays", "", "periodDays", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getSymptomDataBase64", "()Ljava/lang/String;", "getMacAddress", "getCycleDays", "()I", "getPeriodDays", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "menstrual_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class SentSymptomDataInfo {
    private final int cycleDays;

    @NotNull
    private final String macAddress;
    private final int periodDays;

    @NotNull
    private final String symptomDataBase64;

    public SentSymptomDataInfo(@NotNull String symptomDataBase64, @NotNull String macAddress, int i, int i2) {
        Intrinsics.checkNotNullParameter(symptomDataBase64, "symptomDataBase64");
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        this.symptomDataBase64 = symptomDataBase64;
        this.macAddress = macAddress;
        this.cycleDays = i;
        this.periodDays = i2;
    }

    public static /* synthetic */ SentSymptomDataInfo copy$default(SentSymptomDataInfo sentSymptomDataInfo, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sentSymptomDataInfo.symptomDataBase64;
        }
        if ((i3 & 2) != 0) {
            str2 = sentSymptomDataInfo.macAddress;
        }
        if ((i3 & 4) != 0) {
            i = sentSymptomDataInfo.cycleDays;
        }
        if ((i3 & 8) != 0) {
            i2 = sentSymptomDataInfo.periodDays;
        }
        return sentSymptomDataInfo.copy(str, str2, i, i2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSymptomDataBase64() {
        return this.symptomDataBase64;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMacAddress() {
        return this.macAddress;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCycleDays() {
        return this.cycleDays;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPeriodDays() {
        return this.periodDays;
    }

    @NotNull
    public final SentSymptomDataInfo copy(@NotNull String symptomDataBase64, @NotNull String macAddress, int cycleDays, int periodDays) {
        Intrinsics.checkNotNullParameter(symptomDataBase64, "symptomDataBase64");
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        return new SentSymptomDataInfo(symptomDataBase64, macAddress, cycleDays, periodDays);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SentSymptomDataInfo)) {
            return false;
        }
        SentSymptomDataInfo sentSymptomDataInfo = (SentSymptomDataInfo) other;
        return Intrinsics.areEqual(this.symptomDataBase64, sentSymptomDataInfo.symptomDataBase64) && Intrinsics.areEqual(this.macAddress, sentSymptomDataInfo.macAddress) && this.cycleDays == sentSymptomDataInfo.cycleDays && this.periodDays == sentSymptomDataInfo.periodDays;
    }

    public final int getCycleDays() {
        return this.cycleDays;
    }

    @NotNull
    public final String getMacAddress() {
        return this.macAddress;
    }

    public final int getPeriodDays() {
        return this.periodDays;
    }

    @NotNull
    public final String getSymptomDataBase64() {
        return this.symptomDataBase64;
    }

    public int hashCode() {
        return (((((this.symptomDataBase64.hashCode() * 31) + this.macAddress.hashCode()) * 31) + Integer.hashCode(this.cycleDays)) * 31) + Integer.hashCode(this.periodDays);
    }

    @NotNull
    public String toString() {
        return "SentSymptomDataInfo(symptomDataBase64=" + this.symptomDataBase64 + ", macAddress=" + this.macAddress + ", cycleDays=" + this.cycleDays + ", periodDays=" + this.periodDays + ")";
    }
}
