package com.google.android.libraries.wear.companion.contacts.impl;

import android.content.ContentResolver;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;

/* loaded from: classes4.dex */
public final class zzl implements zzjsm {
    private final zzjss zza;

    private zzl(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzl zzc(zzjss zzjssVar) {
        return new zzl(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzk zzb() {
        return new zzk((ContentResolver) this.zza.zzb());
    }
}
