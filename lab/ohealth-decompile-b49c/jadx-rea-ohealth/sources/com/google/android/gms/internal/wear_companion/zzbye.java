package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzbye implements Function1 {
    final /* synthetic */ zzbyw zza;
    final /* synthetic */ zzbyf zzb;

    public zzbye(zzbyw zzbywVar, zzbyf zzbyfVar) {
        this.zza = zzbywVar;
        this.zzb = zzbyfVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        this.zza.zzd.unregisterReceiver(this.zzb);
        return Unit.INSTANCE;
    }
}
