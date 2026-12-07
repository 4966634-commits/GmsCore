package com.google.android.gms.wearable.internal;

import android.annotation.SuppressLint;
import com.google.android.gms.wearable.ConsentInfo;
import java.time.Instant;

/* loaded from: classes3.dex */
final class zzga implements ConsentInfo {
    private final zzgc zza;

    public zzga(zzgc zzgcVar) {
        this.zza = zzgcVar;
    }

    @Override // com.google.android.gms.wearable.ConsentInfo
    public final Instant getLastUpdateRequestedTime() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.wearable.ConsentInfo
    public final String getNodeId() {
        return this.zza.zzg;
    }

    @Override // com.google.android.gms.wearable.ConsentInfo
    @SuppressLint({"SwitchIntDef"})
    public final boolean hasOptIn(int i) {
        if (i == 1) {
            return this.zza.zzc;
        }
        if (i == 2) {
            return this.zza.zzd;
        }
        if (i != 3) {
            return false;
        }
        return this.zza.zze;
    }

    @Override // com.google.android.gms.wearable.ConsentInfo
    public final boolean hasTermOfServiceConsent() {
        return this.zza.zzb;
    }
}
