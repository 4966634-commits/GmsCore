package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;

/* loaded from: classes4.dex */
public final class zzal implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzal(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzal zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzal(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzak zzb() {
        return new zzak((zzbjd) this.zza.zzb(), (zzbji) this.zzb.zzb());
    }
}
