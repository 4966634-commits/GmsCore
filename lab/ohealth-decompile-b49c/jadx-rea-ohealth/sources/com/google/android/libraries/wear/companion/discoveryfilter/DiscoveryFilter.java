package com.google.android.libraries.wear.companion.discoveryfilter;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J@\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0010\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/google/android/libraries/wear/companion/discoveryfilter/DiscoveryFilter;", "", "advertisingGroup", "", ServiceNodeBundleKeys.DEVICE_NAME, "", "includeWear2Devices", "", "advertisingGroups", "", "<init>", "(Ljava/lang/Byte;Ljava/lang/String;ZLjava/util/List;)V", "getAdvertisingGroup$annotations", "()V", "getAdvertisingGroup", "()Ljava/lang/Byte;", "Ljava/lang/Byte;", "getDeviceName", "()Ljava/lang/String;", "getIncludeWear2Devices", "()Z", "getAdvertisingGroups", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Byte;Ljava/lang/String;ZLjava/util/List;)Lcom/google/android/libraries/wear/companion/discoveryfilter/DiscoveryFilter;", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.discoveryfilter_discoveryfilter"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DiscoveryFilter {

    /* renamed from: zza, reason: from toString */
    private final Byte advertisingGroup;

    /* renamed from: zzb, reason: from toString */
    private final String deviceName;

    /* renamed from: zzc, reason: from toString */
    private final boolean includeWear2Devices;

    /* renamed from: zzd, reason: from toString */
    private final List advertisingGroups;

    @JvmOverloads
    public DiscoveryFilter() {
        this(null, null, false, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiscoveryFilter copy$default(DiscoveryFilter discoveryFilter, Byte b, String str, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            b = discoveryFilter.advertisingGroup;
        }
        if ((i & 2) != 0) {
            str = discoveryFilter.deviceName;
        }
        if ((i & 4) != 0) {
            z = discoveryFilter.includeWear2Devices;
        }
        if ((i & 8) != 0) {
            list = discoveryFilter.advertisingGroups;
        }
        return discoveryFilter.copy(b, str, z, list);
    }

    @Deprecated(message = "Use advertisingGroups instead")
    public static /* synthetic */ void getAdvertisingGroup$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Byte getAdvertisingGroup() {
        return this.advertisingGroup;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIncludeWear2Devices() {
        return this.includeWear2Devices;
    }

    public final List<Byte> component4() {
        return this.advertisingGroups;
    }

    public final DiscoveryFilter copy(Byte advertisingGroup, String deviceName, boolean includeWear2Devices, List<Byte> advertisingGroups) {
        Intrinsics.checkNotNullParameter(advertisingGroups, "advertisingGroups");
        return new DiscoveryFilter(advertisingGroup, deviceName, includeWear2Devices, advertisingGroups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryFilter)) {
            return false;
        }
        DiscoveryFilter discoveryFilter = (DiscoveryFilter) other;
        return Intrinsics.areEqual(this.advertisingGroup, discoveryFilter.advertisingGroup) && Intrinsics.areEqual(this.deviceName, discoveryFilter.deviceName) && this.includeWear2Devices == discoveryFilter.includeWear2Devices && Intrinsics.areEqual(this.advertisingGroups, discoveryFilter.advertisingGroups);
    }

    public final Byte getAdvertisingGroup() {
        return this.advertisingGroup;
    }

    public final List<Byte> getAdvertisingGroups() {
        return this.advertisingGroups;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final boolean getIncludeWear2Devices() {
        return this.includeWear2Devices;
    }

    public int hashCode() {
        Byte b = this.advertisingGroup;
        int iHashCode = b == null ? 0 : b.hashCode();
        String str = this.deviceName;
        return (((((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.includeWear2Devices)) * 31) + this.advertisingGroups.hashCode();
    }

    public String toString() {
        Byte b = this.advertisingGroup;
        int length = String.valueOf(b).length();
        String str = this.deviceName;
        int length2 = String.valueOf(str).length();
        boolean z = this.includeWear2Devices;
        int length3 = String.valueOf(z).length();
        List list = this.advertisingGroups;
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 22 + length3 + 20 + String.valueOf(list).length() + 1);
        sb.append("DiscoveryFilter(advertisingGroup=");
        sb.append(b);
        sb.append(", deviceName=");
        sb.append(str);
        sb.append(", includeWear2Devices=");
        sb.append(z);
        sb.append(", advertisingGroups=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    @JvmOverloads
    public DiscoveryFilter(Byte b) {
        this(b, null, false, null, 14, null);
    }

    @JvmOverloads
    public DiscoveryFilter(Byte b, String str) {
        this(b, str, false, null, 12, null);
    }

    @JvmOverloads
    public DiscoveryFilter(Byte b, String str, boolean z) {
        this(b, str, z, null, 8, null);
    }

    @JvmOverloads
    public DiscoveryFilter(Byte b, String str, boolean z, List<Byte> advertisingGroups) {
        Intrinsics.checkNotNullParameter(advertisingGroups, "advertisingGroups");
        this.advertisingGroup = b;
        this.deviceName = str;
        this.includeWear2Devices = z;
        this.advertisingGroups = advertisingGroups;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DiscoveryFilter(Byte b, String str, boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        list = (i & 8) != 0 ? new ArrayList() : list;
        int i2 = i & 2;
        boolean z2 = (i & 4) == 0;
        int i3 = i & 1;
        boolean z3 = z & z2;
        this(1 == i3 ? null : b, i2 != 0 ? null : str, z3, list);
    }
}
