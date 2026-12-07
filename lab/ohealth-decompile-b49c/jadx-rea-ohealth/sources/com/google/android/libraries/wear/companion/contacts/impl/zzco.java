package com.google.android.libraries.wear.companion.contacts.impl;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbsp;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;

/* loaded from: classes4.dex */
public final class zzco implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzco(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzco zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzco(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcn zzb() {
        return new zzcn((Context) this.zza.zzb(), ((com.google.android.libraries.wear.companion.init.internal.zzc) this.zzb).zza(), ((zzbsp) this.zzc).zzb());
    }
}
