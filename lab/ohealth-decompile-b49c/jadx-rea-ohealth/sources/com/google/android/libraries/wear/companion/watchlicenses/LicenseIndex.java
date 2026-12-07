package com.google.android.libraries.wear.companion.watchlicenses;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchlicenses/LicenseIndex;", "", "licenseKeys", "", "Lcom/google/android/libraries/wear/companion/watchlicenses/LicenseKey;", "<init>", "(Ljava/util/List;)V", "getLicenseKeys", "()Ljava/util/List;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.watchlicenses_watchlicenses"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LicenseIndex {

    /* renamed from: zza, reason: from toString */
    private final List licenseKeys;

    public LicenseIndex(List<LicenseKey> licenseKeys) {
        Intrinsics.checkNotNullParameter(licenseKeys, "licenseKeys");
        this.licenseKeys = licenseKeys;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LicenseIndex copy$default(LicenseIndex licenseIndex, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = licenseIndex.licenseKeys;
        }
        return licenseIndex.copy(list);
    }

    public final List<LicenseKey> component1() {
        return this.licenseKeys;
    }

    public final LicenseIndex copy(List<LicenseKey> licenseKeys) {
        Intrinsics.checkNotNullParameter(licenseKeys, "licenseKeys");
        return new LicenseIndex(licenseKeys);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LicenseIndex) && Intrinsics.areEqual(this.licenseKeys, ((LicenseIndex) other).licenseKeys);
    }

    public final List<LicenseKey> getLicenseKeys() {
        return this.licenseKeys;
    }

    public int hashCode() {
        return this.licenseKeys.hashCode();
    }

    public String toString() {
        List list = this.licenseKeys;
        StringBuilder sb = new StringBuilder(String.valueOf(list).length() + 26);
        sb.append("LicenseIndex(licenseKeys=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }
}
