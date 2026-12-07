package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.protogen.manager.a;

/* loaded from: classes3.dex */
public final class zzfcc implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzfcc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzfcc zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzfcc(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzfca((a) this.zza.zzb(), ((zzbmu) this.zzb).zzb(), (Context) this.zzc.zzb());
    }
}
