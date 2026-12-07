package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzdxs implements Function1 {
    static final /* synthetic */ zzdxs zza = new zzdxs();

    private /* synthetic */ zzdxs() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzdxq it = (zzdxq) obj;
        zzdyg zzdygVar = zzdyg.zza;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer numZzb = it.zzb();
        boolean z = false;
        if (numZzb != null && numZzb.intValue() == 3) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
