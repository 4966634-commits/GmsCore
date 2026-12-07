package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzdbn;
import com.google.android.gms.internal.wear_companion.zzdbo;

/* loaded from: classes4.dex */
final class zzcy implements zzdbn {
    private final zzbg zza;

    public /* synthetic */ zzcy(zzbg zzbgVar, byte[] bArr) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbn
    public final zzdbo zza() {
        return new zzcz(this.zza);
    }
}
