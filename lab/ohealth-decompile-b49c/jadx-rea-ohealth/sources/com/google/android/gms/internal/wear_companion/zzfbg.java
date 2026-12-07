package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzfbg implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzfbg(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzfbg zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzfbg(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfbe zzb() {
        return new zzfbe((Context) this.zza.zzb(), (zzfcg) this.zzb.zzb());
    }
}
