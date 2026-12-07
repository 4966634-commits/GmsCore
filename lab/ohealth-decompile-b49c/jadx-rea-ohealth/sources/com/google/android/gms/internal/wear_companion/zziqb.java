package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziqb extends zziqe {
    final /* synthetic */ zziqe zza;
    final /* synthetic */ zziqe zzb;

    public zziqb(zziqe zziqeVar, zziqe zziqeVar2) {
        this.zza = zziqeVar;
        this.zzb = zziqeVar2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqe
    public final void zzb() {
        try {
            this.zza.zzb();
        } finally {
            this.zzb.zzb();
        }
    }
}
