package com.google.android.gms.smartdevice.d2d.proto;

import com.google.android.gms.internal.smartdevice.zzct;

/* loaded from: classes3.dex */
final class zze implements zzct {
    static final zzct zza = new zze();

    private zze() {
    }

    @Override // com.google.android.gms.internal.smartdevice.zzct
    public final boolean zza(int i) {
        return DeviceType.forNumber(i) != null;
    }
}
