package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzgcl extends SuspendLambda implements Function1 {
    final /* synthetic */ zzgcn zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ boolean zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgcl(zzgcn zzgcnVar, int i, int i2, boolean z, Continuation continuation) {
        super(1, continuation);
        this.zza = zzgcnVar;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzgcl(this.zza, this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzgcl) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            zzgcn zzgcnVar = this.zza;
            zzgcnVar.zzd.setComponentEnabledSetting(zzgcnVar.zzc, this.zzb, this.zzc);
            objCreateFailure = zzgcnVar.zzh() == this.zzd ? Unit.INSTANCE : Result.INSTANCE.createFailure(new IllegalStateException("Setting did not change"));
        } catch (RuntimeException e) {
            objCreateFailure = Result.INSTANCE.createFailure(e);
        }
        return Result.m4794boximpl(objCreateFailure);
    }
}
