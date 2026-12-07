package com.google.android.libraries.wear.companion.watchlicenses;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchlicenses/SystemLicensePartitionResult;", "", "partitions", "", "", "<init>", "(Ljava/util/List;)V", "getPartitions", "()Ljava/util/List;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.watchlicenses_watchlicenses"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SystemLicensePartitionResult {

    /* renamed from: zza, reason: from toString */
    private final List partitions;

    public SystemLicensePartitionResult(List<String> partitions) {
        Intrinsics.checkNotNullParameter(partitions, "partitions");
        this.partitions = partitions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SystemLicensePartitionResult copy$default(SystemLicensePartitionResult systemLicensePartitionResult, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = systemLicensePartitionResult.partitions;
        }
        return systemLicensePartitionResult.copy(list);
    }

    public final List<String> component1() {
        return this.partitions;
    }

    public final SystemLicensePartitionResult copy(List<String> partitions) {
        Intrinsics.checkNotNullParameter(partitions, "partitions");
        return new SystemLicensePartitionResult(partitions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SystemLicensePartitionResult) && Intrinsics.areEqual(this.partitions, ((SystemLicensePartitionResult) other).partitions);
    }

    public final List<String> getPartitions() {
        return this.partitions;
    }

    public int hashCode() {
        return this.partitions.hashCode();
    }

    public String toString() {
        List list = this.partitions;
        StringBuilder sb = new StringBuilder(String.valueOf(list).length() + 41);
        sb.append("SystemLicensePartitionResult(partitions=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }
}
