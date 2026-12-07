package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.manager.a;

/* loaded from: classes3.dex */
public final class zzccb implements zzjsm {
    private final zzjss zza;

    private zzccb(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzccb zzc(zzjss zzjssVar) {
        return new zzccb(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcbz zzb() {
        return new zzcbz((a) this.zza.zzb());
    }
}
