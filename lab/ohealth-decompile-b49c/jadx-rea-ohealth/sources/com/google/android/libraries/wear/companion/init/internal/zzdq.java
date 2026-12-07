package com.google.android.libraries.wear.companion.init.internal;

/* loaded from: classes4.dex */
final class zzdq implements com.google.android.libraries.wear.companion.companiondevicemanager.service.zzg {
    private final zzbg zza;

    public /* synthetic */ zzdq(zzbg zzbgVar, byte[] bArr) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.service.zzg
    public final com.google.android.libraries.wear.companion.companiondevicemanager.service.zzh zza() {
        return new zzdr(this.zza);
    }
}
