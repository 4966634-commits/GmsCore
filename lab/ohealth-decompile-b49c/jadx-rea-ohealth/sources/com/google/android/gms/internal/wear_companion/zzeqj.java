package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.protogen.manager.a;

/* loaded from: classes3.dex */
public final class zzeqj implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzeqj(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzeqj zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzeqj(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzeqi((Context) this.zza.zzb(), (a) this.zzb.zzb(), zzbmt.zzc());
    }
}
