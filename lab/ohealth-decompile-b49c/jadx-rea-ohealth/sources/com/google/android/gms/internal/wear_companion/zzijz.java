package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzijz extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ Boolean zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzikf zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzijz(Boolean bool, String str, zzikf zzikfVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = bool;
        this.zzc = str;
        this.zzd = zzikfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzijz zzijzVar = new zzijz(this.zzb, this.zzc, this.zzd, continuation);
        zzijzVar.zza = obj;
        return zzijzVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzijz) create((zzchn) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzchn zzchnVar = (zzchn) this.zza;
        Boolean bool = this.zzb;
        if (bool == null) {
            String str = this.zzc;
            zzchp zzchpVarZza = zzchp.zza.zza((zzchl) zzchnVar.zzas());
            zzchpVarZza.zzd(zzchpVarZza.zzb(), str);
            return zzchpVarZza.zza();
        }
        String str2 = this.zzc;
        zzchp zzchpVarZza2 = zzchp.zza.zza((zzchl) zzchnVar.zzas());
        zzjnk zzjnkVarZzb = zzchpVarZza2.zzb();
        boolean zBooleanValue = bool.booleanValue();
        zzchi zzchiVarZzb = zzchj.zzb();
        zzchiVarZzb.zza(zBooleanValue);
        zzjjo zzjjoVarZzR = zzchiVarZzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzchpVarZza2.zzc(zzjnkVarZzb, str2, (zzchj) zzjjoVarZzR);
        return zzchpVarZza2.zza();
    }
}
