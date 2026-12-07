package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzeix implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzeix(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzeix zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzeix(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeiw zzb() {
        return new zzeiw((Context) this.zza.zzb(), zzbmt.zzc(), ((zzejn) this.zzc).zzb());
    }
}
