package com.google.android.libraries.wear.companion.wificonnection;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\bHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkListingInfo;", "", "networkInfo", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;", "isConnected", "", "isSaved", "signalStrength", "", "<init>", "(Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;ZZI)V", "getNetworkInfo", "()Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;", "()Z", "getSignalStrength", "()I", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class WifiNetworkListingInfo {

    /* renamed from: zza, reason: from toString */
    private final WifiNetworkInfo networkInfo;

    /* renamed from: zzb, reason: from toString */
    private final boolean isConnected;

    /* renamed from: zzc, reason: from toString */
    private final boolean isSaved;

    /* renamed from: zzd, reason: from toString */
    private final int signalStrength;

    public WifiNetworkListingInfo(WifiNetworkInfo networkInfo, boolean z, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(networkInfo, "networkInfo");
        this.networkInfo = networkInfo;
        this.isConnected = z;
        this.isSaved = z2;
        this.signalStrength = i;
    }

    public static /* synthetic */ WifiNetworkListingInfo copy$default(WifiNetworkListingInfo wifiNetworkListingInfo, WifiNetworkInfo wifiNetworkInfo, boolean z, boolean z2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wifiNetworkInfo = wifiNetworkListingInfo.networkInfo;
        }
        if ((i2 & 2) != 0) {
            z = wifiNetworkListingInfo.isConnected;
        }
        if ((i2 & 4) != 0) {
            z2 = wifiNetworkListingInfo.isSaved;
        }
        if ((i2 & 8) != 0) {
            i = wifiNetworkListingInfo.signalStrength;
        }
        return wifiNetworkListingInfo.copy(wifiNetworkInfo, z, z2, i);
    }

    /* renamed from: component1, reason: from getter */
    public final WifiNetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsConnected() {
        return this.isConnected;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsSaved() {
        return this.isSaved;
    }

    /* renamed from: component4, reason: from getter */
    public final int getSignalStrength() {
        return this.signalStrength;
    }

    public final WifiNetworkListingInfo copy(WifiNetworkInfo networkInfo, boolean isConnected, boolean isSaved, int signalStrength) {
        Intrinsics.checkNotNullParameter(networkInfo, "networkInfo");
        return new WifiNetworkListingInfo(networkInfo, isConnected, isSaved, signalStrength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WifiNetworkListingInfo)) {
            return false;
        }
        WifiNetworkListingInfo wifiNetworkListingInfo = (WifiNetworkListingInfo) other;
        return Intrinsics.areEqual(this.networkInfo, wifiNetworkListingInfo.networkInfo) && this.isConnected == wifiNetworkListingInfo.isConnected && this.isSaved == wifiNetworkListingInfo.isSaved && this.signalStrength == wifiNetworkListingInfo.signalStrength;
    }

    public final WifiNetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    public final int getSignalStrength() {
        return this.signalStrength;
    }

    public int hashCode() {
        return (((((this.networkInfo.hashCode() * 31) + Boolean.hashCode(this.isConnected)) * 31) + Boolean.hashCode(this.isSaved)) * 31) + Integer.hashCode(this.signalStrength);
    }

    public final boolean isConnected() {
        return this.isConnected;
    }

    public final boolean isSaved() {
        return this.isSaved;
    }

    public String toString() {
        WifiNetworkInfo wifiNetworkInfo = this.networkInfo;
        int length = String.valueOf(wifiNetworkInfo).length();
        boolean z = this.isConnected;
        int length2 = String.valueOf(z).length();
        boolean z2 = this.isSaved;
        int length3 = String.valueOf(z2).length();
        int i = this.signalStrength;
        StringBuilder sb = new StringBuilder(length + 49 + length2 + 10 + length3 + 17 + String.valueOf(i).length() + 1);
        sb.append("WifiNetworkListingInfo(networkInfo=");
        sb.append(wifiNetworkInfo);
        sb.append(", isConnected=");
        sb.append(z);
        sb.append(", isSaved=");
        sb.append(z2);
        sb.append(", signalStrength=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }
}
