package com.google.android.libraries.wear.companion.init.internal;

import android.content.pm.PackageManager;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjsr;

/* loaded from: classes4.dex */
public final class zzc implements zzjsm {
    private final zza zza;

    private zzc(zza zzaVar) {
        this.zza = zzaVar;
    }

    public static zzc zzc(zza zzaVar) {
        return new zzc(zzaVar);
    }

    public static PackageManager zzd(zza zzaVar) {
        PackageManager packageManagerZzc = zzaVar.zzc();
        zzjsr.zzb(packageManagerZzc);
        return packageManagerZzc;
    }

    public final PackageManager zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
