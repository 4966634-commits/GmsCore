package com.google.android.gms.smartdevice.d2d.proto;

import com.google.android.gms.internal.smartdevice.zzct;
import com.google.android.gms.smartdevice.d2d.proto.DependencyError;

/* loaded from: classes3.dex */
final class zzb implements zzct {
    static final zzct zza = new zzb();

    private zzb() {
    }

    @Override // com.google.android.gms.internal.smartdevice.zzct
    public final boolean zza(int i) {
        return DependencyError.ErrorSource.forNumber(i) != null;
    }
}
