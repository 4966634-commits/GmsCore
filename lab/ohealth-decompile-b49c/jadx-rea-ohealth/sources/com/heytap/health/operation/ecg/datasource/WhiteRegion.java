package com.heytap.health.operation.ecg.datasource;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/operation/ecg/datasource/WhiteRegion;", "", "regionList", "", "", "<init>", "([Ljava/lang/String;)V", "getRegionList", "()[Ljava/lang/String;", "[Ljava/lang/String;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "component1", "copy", "([Ljava/lang/String;)Lcom/heytap/health/operation/ecg/datasource/WhiteRegion;", "toString", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class WhiteRegion {

    @NotNull
    private final String[] regionList;

    public WhiteRegion(@NotNull String[] regionList) {
        Intrinsics.checkNotNullParameter(regionList, "regionList");
        this.regionList = regionList;
    }

    public static /* synthetic */ WhiteRegion copy$default(WhiteRegion whiteRegion, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            strArr = whiteRegion.regionList;
        }
        return whiteRegion.copy(strArr);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String[] getRegionList() {
        return this.regionList;
    }

    @NotNull
    public final WhiteRegion copy(@NotNull String[] regionList) {
        Intrinsics.checkNotNullParameter(regionList, "regionList");
        return new WhiteRegion(regionList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(WhiteRegion.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.operation.ecg.datasource.WhiteRegion");
        return Arrays.equals(this.regionList, ((WhiteRegion) other).regionList);
    }

    @NotNull
    public final String[] getRegionList() {
        return this.regionList;
    }

    public int hashCode() {
        return Arrays.hashCode(this.regionList);
    }

    @NotNull
    public String toString() {
        return "WhiteRegion(regionList=" + Arrays.toString(this.regionList) + ")";
    }
}
