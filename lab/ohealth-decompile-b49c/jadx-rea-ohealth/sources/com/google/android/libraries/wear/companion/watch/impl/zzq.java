package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;

/* loaded from: classes4.dex */
public final class zzq implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzq(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzq zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzq(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzp zzb() {
        return new zzp((zzbkz) this.zza.zzb(), (zzbla) this.zzb.zzb());
    }
}
