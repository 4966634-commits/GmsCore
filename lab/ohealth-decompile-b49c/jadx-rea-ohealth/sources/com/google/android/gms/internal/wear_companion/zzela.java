package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;

/* loaded from: classes3.dex */
public final class zzela implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzela(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzela zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzela(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeky zzb() {
        return new zzeky((Context) this.zza.zzb(), (ComponentName) this.zzb.zzb());
    }
}
