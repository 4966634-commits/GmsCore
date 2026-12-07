package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.location.zzt;
import com.oplus.aiunit.vision.o2r;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzcz extends zzt {
    private final o2r zza;

    public zzcz(o2r o2rVar) {
        this.zza = o2rVar;
    }

    @Override // com.google.android.gms.location.zzu
    public final void zzd(Location location) {
        this.zza.zza().c(new d(this, location));
    }

    @Override // com.google.android.gms.location.zzu
    public final void zze() {
        this.zza.zza().c(new e(this));
    }

    public final zzcz zzf(twa twaVar) {
        this.zza.a(twaVar);
        return this;
    }

    public final void zzg() {
        this.zza.zza().a();
    }
}
