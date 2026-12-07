package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzeeu {
    final /* synthetic */ zzegc zza;
    private final zzeee zzb;
    private final zzeez zzc;
    private final zzeez zzd;

    public zzeeu(zzegc zzegcVar, zzeee mediaArtwork) {
        Intrinsics.checkNotNullParameter(mediaArtwork, "mediaArtwork");
        this.zza = zzegcVar;
        this.zzb = mediaArtwork;
        zzeez zzeezVar = new zzeez(new zzeet(this, zzegcVar, null));
        this.zzc = new zzeez(new zzeer(zzeezVar, zzegcVar, null));
        this.zzd = new zzeez(new zzees(zzeezVar, zzegcVar, null));
    }

    public final zzeee zza() {
        return this.zzb;
    }

    public final zzeez zzb() {
        return this.zzc;
    }

    public final zzeez zzc() {
        return this.zzd;
    }
}
