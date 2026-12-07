package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzbyg implements Function1 {
    final /* synthetic */ zzbyw zza;
    final /* synthetic */ zzbyh zzb;

    public zzbyg(zzbyw zzbywVar, zzbyh zzbyhVar) {
        this.zza = zzbywVar;
        this.zzb = zzbyhVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        this.zza.zzd.unregisterReceiver(this.zzb);
        return Unit.INSTANCE;
    }
}
