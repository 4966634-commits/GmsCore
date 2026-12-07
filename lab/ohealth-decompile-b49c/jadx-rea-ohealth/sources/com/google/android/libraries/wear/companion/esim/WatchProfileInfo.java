package com.google.android.libraries.wear.companion.esim;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006!"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/WatchProfileInfo;", "", "iccid", "", "carrierId", "", "carrierName", "mccMnc", "enabled", "", "downloaded", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZ)V", "getIccid", "()Ljava/lang/String;", "getCarrierId", "()I", "getCarrierName", "getMccMnc", "getEnabled", "()Z", "getDownloaded", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class WatchProfileInfo {

    /* renamed from: zza, reason: from toString */
    private final String iccid;

    /* renamed from: zzb, reason: from toString */
    private final int carrierId;

    /* renamed from: zzc, reason: from toString */
    private final String carrierName;

    /* renamed from: zzd, reason: from toString */
    private final String mccMnc;

    /* renamed from: zze, reason: from toString */
    private final boolean enabled;

    /* renamed from: zzf, reason: from toString */
    private final boolean downloaded;

    public WatchProfileInfo(String iccid, int i, String carrierName, String mccMnc, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(carrierName, "carrierName");
        Intrinsics.checkNotNullParameter(mccMnc, "mccMnc");
        this.iccid = iccid;
        this.carrierId = i;
        this.carrierName = carrierName;
        this.mccMnc = mccMnc;
        this.enabled = z;
        this.downloaded = z2;
    }

    public static /* synthetic */ WatchProfileInfo copy$default(WatchProfileInfo watchProfileInfo, String str, int i, String str2, String str3, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = watchProfileInfo.iccid;
        }
        if ((i2 & 2) != 0) {
            i = watchProfileInfo.carrierId;
        }
        if ((i2 & 4) != 0) {
            str2 = watchProfileInfo.carrierName;
        }
        if ((i2 & 8) != 0) {
            str3 = watchProfileInfo.mccMnc;
        }
        if ((i2 & 16) != 0) {
            z = watchProfileInfo.enabled;
        }
        if ((i2 & 32) != 0) {
            z2 = watchProfileInfo.downloaded;
        }
        boolean z3 = z;
        boolean z4 = z2;
        return watchProfileInfo.copy(str, i, str2, str3, z3, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIccid() {
        return this.iccid;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCarrierId() {
        return this.carrierId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCarrierName() {
        return this.carrierName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMccMnc() {
        return this.mccMnc;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getDownloaded() {
        return this.downloaded;
    }

    public final WatchProfileInfo copy(String iccid, int carrierId, String carrierName, String mccMnc, boolean enabled, boolean downloaded) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(carrierName, "carrierName");
        Intrinsics.checkNotNullParameter(mccMnc, "mccMnc");
        return new WatchProfileInfo(iccid, carrierId, carrierName, mccMnc, enabled, downloaded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchProfileInfo)) {
            return false;
        }
        WatchProfileInfo watchProfileInfo = (WatchProfileInfo) other;
        return Intrinsics.areEqual(this.iccid, watchProfileInfo.iccid) && this.carrierId == watchProfileInfo.carrierId && Intrinsics.areEqual(this.carrierName, watchProfileInfo.carrierName) && Intrinsics.areEqual(this.mccMnc, watchProfileInfo.mccMnc) && this.enabled == watchProfileInfo.enabled && this.downloaded == watchProfileInfo.downloaded;
    }

    public final int getCarrierId() {
        return this.carrierId;
    }

    public final String getCarrierName() {
        return this.carrierName;
    }

    public final boolean getDownloaded() {
        return this.downloaded;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getIccid() {
        return this.iccid;
    }

    public final String getMccMnc() {
        return this.mccMnc;
    }

    public int hashCode() {
        return (((((((((this.iccid.hashCode() * 31) + Integer.hashCode(this.carrierId)) * 31) + this.carrierName.hashCode()) * 31) + this.mccMnc.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.downloaded);
    }

    public String toString() {
        String str = this.iccid;
        int length = String.valueOf(str).length();
        int i = this.carrierId;
        int length2 = String.valueOf(i).length();
        String str2 = this.carrierName;
        int length3 = String.valueOf(str2).length();
        String str3 = this.mccMnc;
        int length4 = String.valueOf(str3).length();
        boolean z = this.enabled;
        int length5 = String.valueOf(z).length();
        boolean z2 = this.downloaded;
        StringBuilder sb = new StringBuilder(length + 35 + length2 + 14 + length3 + 9 + length4 + 10 + length5 + 13 + String.valueOf(z2).length() + 1);
        sb.append("WatchProfileInfo(iccid=");
        sb.append(str);
        sb.append(", carrierId=");
        sb.append(i);
        sb.append(", carrierName=");
        sb.append(str2);
        sb.append(", mccMnc=");
        sb.append(str3);
        sb.append(", enabled=");
        sb.append(z);
        sb.append(", downloaded=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ WatchProfileInfo(String str, int i, String str2, String str3, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, str3, z, z2 | (!((i2 & 32) == 0)));
    }
}
