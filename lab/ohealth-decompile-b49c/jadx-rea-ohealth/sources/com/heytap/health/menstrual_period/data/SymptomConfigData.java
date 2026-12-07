package com.heytap.health.menstrual_period.data;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomConfigData;", "", "type", "", "subType", "", "Lcom/heytap/health/menstrual_period/data/SymptomSubTypeData;", "<init>", "(ILjava/util/List;)V", "getType", "()I", "getSubType", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class SymptomConfigData {
    public static final int $stable = 8;

    @NotNull
    private final List<SymptomSubTypeData> subType;
    private final int type;

    public SymptomConfigData(int i, @NotNull List<SymptomSubTypeData> subType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        this.type = i;
        this.subType = subType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SymptomConfigData copy$default(SymptomConfigData symptomConfigData, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = symptomConfigData.type;
        }
        if ((i2 & 2) != 0) {
            list = symptomConfigData.subType;
        }
        return symptomConfigData.copy(i, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    public final List<SymptomSubTypeData> component2() {
        return this.subType;
    }

    @NotNull
    public final SymptomConfigData copy(int type, @NotNull List<SymptomSubTypeData> subType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        return new SymptomConfigData(type, subType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SymptomConfigData)) {
            return false;
        }
        SymptomConfigData symptomConfigData = (SymptomConfigData) other;
        return this.type == symptomConfigData.type && Intrinsics.areEqual(this.subType, symptomConfigData.subType);
    }

    @NotNull
    public final List<SymptomSubTypeData> getSubType() {
        return this.subType;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (Integer.hashCode(this.type) * 31) + this.subType.hashCode();
    }

    @NotNull
    public String toString() {
        return "SymptomConfigData(type=" + this.type + ", subType=" + this.subType + ")";
    }
}
