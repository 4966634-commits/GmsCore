package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import com.oplus.aiunit.vision.o2r;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzcw extends com.google.android.gms.location.zzq {
    private final o2r zza;

    public zzcw(o2r o2rVar) {
        this.zza = o2rVar;
    }

    @Override // com.google.android.gms.location.zzr
    public final void zzd(LocationAvailability locationAvailability) throws RemoteException {
        this.zza.zza().c(new b(this, locationAvailability));
    }

    @Override // com.google.android.gms.location.zzr
    public final void zze(LocationResult locationResult) throws RemoteException {
        this.zza.zza().c(new a(this, locationResult));
    }

    @Override // com.google.android.gms.location.zzr
    public final void zzf() {
        this.zza.zza().c(new c(this));
    }

    public final zzcw zzg(twa twaVar) {
        this.zza.a(twaVar);
        return this;
    }

    public final void zzh() {
        this.zza.zza().a();
    }
}
