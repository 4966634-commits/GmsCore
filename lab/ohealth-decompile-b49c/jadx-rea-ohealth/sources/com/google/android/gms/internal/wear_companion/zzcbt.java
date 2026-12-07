package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.manager.a;

/* loaded from: classes3.dex */
public final class zzcbt implements zzjsm {
    private final zzjss zza;

    private zzcbt(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcbt zzc(zzjss zzjssVar) {
        return new zzcbt(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcbr zzb() {
        return new zzcbr((a) this.zza.zzb());
    }
}
