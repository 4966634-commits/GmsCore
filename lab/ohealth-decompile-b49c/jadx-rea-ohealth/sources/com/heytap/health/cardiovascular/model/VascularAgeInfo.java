package com.heytap.health.cardiovascular.model;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/cardiovascular/model/VascularAgeInfo;", "", "vascularAge", "", "compareSameAge", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getVascularAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCompareSameAge", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/heytap/health/cardiovascular/model/VascularAgeInfo;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class VascularAgeInfo {
    public static final int $stable = 0;

    @Nullable
    private final Integer compareSameAge;

    @Nullable
    private final Integer vascularAge;

    public VascularAgeInfo(@Nullable Integer num, @Nullable Integer num2) {
        this.vascularAge = num;
        this.compareSameAge = num2;
    }

    public static /* synthetic */ VascularAgeInfo copy$default(VascularAgeInfo vascularAgeInfo, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = vascularAgeInfo.vascularAge;
        }
        if ((i & 2) != 0) {
            num2 = vascularAgeInfo.compareSameAge;
        }
        return vascularAgeInfo.copy(num, num2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getVascularAge() {
        return this.vascularAge;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getCompareSameAge() {
        return this.compareSameAge;
    }

    @NotNull
    public final VascularAgeInfo copy(@Nullable Integer vascularAge, @Nullable Integer compareSameAge) {
        return new VascularAgeInfo(vascularAge, compareSameAge);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VascularAgeInfo)) {
            return false;
        }
        VascularAgeInfo vascularAgeInfo = (VascularAgeInfo) other;
        return Intrinsics.areEqual(this.vascularAge, vascularAgeInfo.vascularAge) && Intrinsics.areEqual(this.compareSameAge, vascularAgeInfo.compareSameAge);
    }

    @Nullable
    public final Integer getCompareSameAge() {
        return this.compareSameAge;
    }

    @Nullable
    public final Integer getVascularAge() {
        return this.vascularAge;
    }

    public int hashCode() {
        Integer num = this.vascularAge;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.compareSameAge;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VascularAgeInfo(vascularAge=" + this.vascularAge + ", compareSameAge=" + this.compareSameAge + ")";
    }
}
