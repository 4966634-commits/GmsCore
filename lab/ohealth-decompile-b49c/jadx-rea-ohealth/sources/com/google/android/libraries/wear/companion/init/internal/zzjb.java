package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjsr;
import com.google.android.gms.internal.wear_companion.zzjss;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzjb implements zzjsm {
    private final zziw zza;
    private final zzjss zzb;

    private zzjb(zziw zziwVar, zzjss zzjssVar) {
        this.zza = zziwVar;
        this.zzb = zzjssVar;
    }

    public static zzjb zza(zziw zziwVar, zzjss zzjssVar) {
        return new zzjb(zziwVar, zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.experience.zzk experienceApiInternal = (com.google.android.libraries.wear.companion.experience.zzk) this.zzb.zzb();
        Intrinsics.checkNotNullParameter(experienceApiInternal, "experienceApiInternal");
        zzjsr.zzb(experienceApiInternal);
        return experienceApiInternal;
    }
}
