package com.google.android.gms.internal.wear_companion;

import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzbhb extends ScanCallback {
    final /* synthetic */ zzbhc zza;

    public /* synthetic */ zzbhb(zzbhc zzbhcVar, byte[] bArr) {
        Objects.requireNonNull(zzbhcVar);
        this.zza = zzbhcVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onBatchScanResults(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zzbhd.zzc((ScanResult) it.next()));
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i) {
        this.zza.zza(i);
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i, ScanResult scanResult) {
        this.zza.zzb(i, zzbhd.zzc(scanResult));
    }
}
