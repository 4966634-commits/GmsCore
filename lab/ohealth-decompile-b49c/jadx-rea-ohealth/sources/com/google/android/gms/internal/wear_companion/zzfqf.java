package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzfqf implements Function1 {
    final /* synthetic */ zzfrd zza;
    final /* synthetic */ zzfqg zzb;

    public zzfqf(zzfrd zzfrdVar, zzfqg zzfqgVar) {
        this.zza = zzfrdVar;
        this.zzb = zzfqgVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzbkz zzbkzVarZzc = this.zza.zzc();
        String strZza = zzahh.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVarZzc.zzb(strZza, this.zzb);
        return Unit.INSTANCE;
    }
}
