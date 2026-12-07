package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzetl implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzetl(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzetl zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzetl(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzetk zzb() {
        return new zzetk((Context) this.zza.zzb(), ((com.google.android.libraries.wear.companion.init.internal.zzje) this.zzb).zza());
    }
}
