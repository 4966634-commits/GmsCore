package com.google.android.libraries.wear.companion.wificonnection;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;", "", "ssid", "", "security", "Lcom/google/android/libraries/wear/companion/wificonnection/Security;", "isHidden", "", "<init>", "(Ljava/lang/String;Lcom/google/android/libraries/wear/companion/wificonnection/Security;Z)V", "getSsid", "()Ljava/lang/String;", "getSecurity", "()Lcom/google/android/libraries/wear/companion/wificonnection/Security;", "()Z", "component1", "component2", "component3", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class WifiNetworkInfo {

    /* renamed from: zza, reason: from toString */
    private final String ssid;

    /* renamed from: zzb, reason: from toString */
    private final Security security;

    /* renamed from: zzc, reason: from toString */
    private final boolean isHidden;

    public WifiNetworkInfo(String ssid, Security security, boolean z) {
        Intrinsics.checkNotNullParameter(ssid, "ssid");
        Intrinsics.checkNotNullParameter(security, "security");
        this.ssid = ssid;
        this.security = security;
        this.isHidden = z;
    }

    public static /* synthetic */ WifiNetworkInfo copy$default(WifiNetworkInfo wifiNetworkInfo, String str, Security security, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wifiNetworkInfo.ssid;
        }
        if ((i & 2) != 0) {
            security = wifiNetworkInfo.security;
        }
        if ((i & 4) != 0) {
            z = wifiNetworkInfo.isHidden;
        }
        return wifiNetworkInfo.copy(str, security, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSsid() {
        return this.ssid;
    }

    /* renamed from: component2, reason: from getter */
    public final Security getSecurity() {
        return this.security;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsHidden() {
        return this.isHidden;
    }

    public final WifiNetworkInfo copy(String ssid, Security security, boolean isHidden) {
        Intrinsics.checkNotNullParameter(ssid, "ssid");
        Intrinsics.checkNotNullParameter(security, "security");
        return new WifiNetworkInfo(ssid, security, isHidden);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WifiNetworkInfo)) {
            return false;
        }
        WifiNetworkInfo wifiNetworkInfo = (WifiNetworkInfo) other;
        return Intrinsics.areEqual(this.ssid, wifiNetworkInfo.ssid) && this.security == wifiNetworkInfo.security && this.isHidden == wifiNetworkInfo.isHidden;
    }

    public final Security getSecurity() {
        return this.security;
    }

    public final String getSsid() {
        return this.ssid;
    }

    public int hashCode() {
        return (((this.ssid.hashCode() * 31) + this.security.hashCode()) * 31) + Boolean.hashCode(this.isHidden);
    }

    public final boolean isHidden() {
        return this.isHidden;
    }

    public String toString() {
        String str = this.ssid;
        int length = String.valueOf(str).length();
        Security security = this.security;
        int length2 = String.valueOf(security).length();
        boolean z = this.isHidden;
        StringBuilder sb = new StringBuilder(length + 32 + length2 + 11 + String.valueOf(z).length() + 1);
        sb.append("WifiNetworkInfo(ssid=");
        sb.append(str);
        sb.append(", security=");
        sb.append(security);
        sb.append(", isHidden=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ WifiNetworkInfo(String str, Security security, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, security, z & ((i & 4) == 0));
    }
}
