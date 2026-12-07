package com.google.android.libraries.wear.companion.timesync.impl;

import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;

/* loaded from: classes4.dex */
public final class zzai implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzai(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzai zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzai(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzag zzb() {
        return new zzag((zzbla) this.zza.zzb(), (zzbji) this.zzb.zzb(), zzbmt.zzc());
    }
}
