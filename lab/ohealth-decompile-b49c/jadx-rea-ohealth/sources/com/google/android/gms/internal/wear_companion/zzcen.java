package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzcen implements Function1 {
    final /* synthetic */ zzcet zza;
    final /* synthetic */ zzceo zzb;

    public zzcen(zzcet zzcetVar, zzceo zzceoVar) {
        this.zza = zzcetVar;
        this.zzb = zzceoVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        this.zza.zzd.zzk(this.zzb);
        return Unit.INSTANCE;
    }
}
