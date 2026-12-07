package com.google.android.gms.maps;

/* loaded from: classes3.dex */
final class zzt extends com.google.android.gms.maps.internal.zzj {
    final /* synthetic */ b zza;

    public zzt(a aVar, b bVar) {
        this.zza = bVar;
    }

    @Override // com.google.android.gms.maps.internal.ILocationSourceDelegate
    public final void activate(com.google.android.gms.maps.internal.zzaj zzajVar) {
        this.zza.activate(new k(this, zzajVar));
    }

    @Override // com.google.android.gms.maps.internal.ILocationSourceDelegate
    public final void deactivate() {
        this.zza.deactivate();
    }
}
