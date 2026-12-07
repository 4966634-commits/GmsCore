package com.google.android.libraries.wear.companion.invisibleactivity.impl;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;

/* loaded from: classes4.dex */
public final class zzh implements zzjsm {
    private final zzjss zza;

    private zzh(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzh zza(zzjss zzjssVar) {
        return new zzh(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzg((Context) this.zza.zzb());
    }
}
