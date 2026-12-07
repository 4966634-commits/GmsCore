package com.google.android.gms.maps;

import com.google.android.gms.maps.a;

/* loaded from: classes3.dex */
final class zzab extends com.google.android.gms.maps.internal.zzc {
    private final a.InterfaceC0203a zza;

    public zzab(a.InterfaceC0203a interfaceC0203a) {
        this.zza = interfaceC0203a;
    }

    @Override // com.google.android.gms.maps.internal.zzd
    public final void zzb() {
        this.zza.onCancel();
    }

    @Override // com.google.android.gms.maps.internal.zzd
    public final void zzc() {
        this.zza.onFinish();
    }
}
