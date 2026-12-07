package com.google.android.gms.internal.wear_companion;

import android.bluetooth.le.ScanRecord;
import android.util.SparseArray;
import com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgwe extends zzbhc {
    final /* synthetic */ zzgwf zza;

    public zzgwe(zzgwf zzgwfVar) {
        this.zza = zzgwfVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhc
    public final void zza(final int i) {
        zzgwg.zza.zzc(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgwc
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i2 = i;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 30);
                sb.append("Bluetooth scan failed. Error: ");
                sb.append(i2);
                return sb.toString();
            }
        });
        this.zza.zzc().zzb(new zzgvt(WatchDiscoverySetupStep.Error.UNKNOWN));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhc
    public final void zzb(int i, final zzbhd result) {
        SparseArray<byte[]> manufacturerSpecificData;
        Intrinsics.checkNotNullParameter(result, "result");
        ScanRecord scanRecordZza = result.zza();
        final byte[] bArr = null;
        if (scanRecordZza != null && (manufacturerSpecificData = scanRecordZza.getManufacturerSpecificData()) != null) {
            bArr = manufacturerSpecificData.get(224);
        }
        zzgwg.zza.zzc(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgwd
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                byte[] bArr2 = bArr;
                new StringBuilder(String.valueOf(bArr2).length() + 40);
                return "discoveryScanCallback manufacturerData: ".concat(String.valueOf(bArr2));
            }
        });
        String strZzc = result.zzb().zzc();
        String strZzb = result.zzb().zzb();
        Intrinsics.checkNotNullExpressionValue(strZzb, "getAddress(...)");
        WatchDiscoverySetupStep.DiscoveredDevice discoveredDevice = new WatchDiscoverySetupStep.DiscoveredDevice(strZzc, strZzb, zzcrz.zzb(bArr), zzcrz.zze(bArr));
        zzgwf zzgwfVar = this.zza;
        if (zzgwfVar.zzc.contains(discoveredDevice)) {
            return;
        }
        zzgwfVar.zzc.add(discoveredDevice);
        zzgwg.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgwb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return "Found new device: ".concat(String.valueOf(result.zzb().zzc()));
            }
        });
        zzgwfVar.zzc().zzb(new zzgvu(zzgwfVar.zzc));
    }
}
