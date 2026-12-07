package com.google.android.gms.internal.wear_companion;

import android.bluetooth.le.ScanFilter;
import com.google.android.libraries.wear.companion.discoveryfilter.DiscoveryFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcry {
    public static final zzcry zza = new zzcry();

    private zzcry() {
    }

    public final List zza(DiscoveryFilter discoveryFilter, boolean z) {
        List<Byte> advertisingGroups;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (discoveryFilter == null || (advertisingGroups = discoveryFilter.getAdvertisingGroups()) == null || advertisingGroups.isEmpty()) {
            if ((discoveryFilter != null ? discoveryFilter.getAdvertisingGroup() : null) != null) {
                Byte advertisingGroup = discoveryFilter.getAdvertisingGroup();
                Intrinsics.checkNotNull(advertisingGroup);
                arrayList2.add(advertisingGroup);
            }
        } else {
            arrayList2.addAll(discoveryFilter.getAdvertisingGroups());
        }
        if (arrayList2.isEmpty()) {
            ScanFilter.Builder builder = new ScanFilter.Builder();
            if (z) {
                builder.setManufacturerData(224, zzcrx.zzc(), zzcrx.zza());
            } else {
                builder.setManufacturerData(224, zzcrx.zzb(), zzcrx.zza());
            }
            if ((discoveryFilter != null ? discoveryFilter.getDeviceName() : null) != null) {
                builder.setDeviceName(discoveryFilter.getDeviceName());
            }
            ScanFilter scanFilterBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(scanFilterBuild, "build(...)");
            arrayList.add(scanFilterBuild);
            return arrayList;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            byte bByteValue = ((Number) it.next()).byteValue();
            ScanFilter.Builder builder2 = new ScanFilter.Builder();
            if (z) {
                builder2.setManufacturerData(224, ArraysKt.plus(zzcrx.zzf(), bByteValue), zzcrx.zzd());
            } else {
                builder2.setManufacturerData(224, ArraysKt.plus(zzcrx.zze(), bByteValue), zzcrx.zzd());
            }
            if ((discoveryFilter != null ? discoveryFilter.getDeviceName() : null) != null) {
                builder2.setDeviceName(discoveryFilter.getDeviceName());
            }
            ScanFilter scanFilterBuild2 = builder2.build();
            Intrinsics.checkNotNullExpressionValue(scanFilterBuild2, "build(...)");
            arrayList.add(scanFilterBuild2);
        }
        return arrayList;
    }

    public final ScanFilter zzb(DiscoveryFilter discoveryFilter, boolean z) {
        ScanFilter.Builder builder = new ScanFilter.Builder();
        if (z) {
            builder.setManufacturerData(224, zzcrx.zzk(), zzcrx.zzl());
        } else {
            builder.setManufacturerData(224, zzcrx.zzi(), zzcrx.zzj());
        }
        if (discoveryFilter.getDeviceName() != null) {
            builder.setDeviceName(discoveryFilter.getDeviceName());
        }
        ScanFilter scanFilterBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(scanFilterBuild, "build(...)");
        return scanFilterBuild;
    }
}
