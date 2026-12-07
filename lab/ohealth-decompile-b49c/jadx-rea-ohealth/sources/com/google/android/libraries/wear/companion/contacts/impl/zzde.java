package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzbij;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;

/* loaded from: classes4.dex */
public final class zzde implements zzjsm {
    private final zzjss zza;

    private zzde(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzde zzc(zzjss zzjssVar) {
        return new zzde(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdd zzb() {
        return new zzdd(((zzbij) this.zza).zzb());
    }
}
