package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.protogen.manager.a;

/* loaded from: classes3.dex */
public final class zzeog implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;

    private zzeog(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
    }

    public static zzeog zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        return new zzeog(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzeod((Context) this.zza.zzb(), ((zzeoh) this.zzb).zzb(), (a) this.zzc.zzb(), ((zzbmu) this.zzd).zzb());
    }
}
