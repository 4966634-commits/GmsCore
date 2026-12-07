package com.google.android.libraries.wear.companion.locale.impl;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;
import com.google.android.libraries.wear.protogen.manager.a;

/* loaded from: classes4.dex */
public final class zzl implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzl(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzl zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzl(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzk zzb() {
        return new zzk((Context) this.zza.zzb(), (a) this.zzb.zzb());
    }
}
