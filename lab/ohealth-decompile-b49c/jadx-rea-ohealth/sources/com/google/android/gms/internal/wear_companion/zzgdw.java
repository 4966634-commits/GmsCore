package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgdw extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzgeh zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgdw(String str, zzgeh zzgehVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = str;
        this.zzc = zzgehVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgdw(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgdw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String str = this.zzb;
            String strValueOf = String.valueOf(zzgei.zza);
            zzbjd zzbjdVar = this.zzc.zzb;
            this.zza = 1;
            obj = zzbjdVar.zze(strValueOf.concat(String.valueOf(str)), this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i != 1) {
            return obj;
        }
        zzgdv zzgdvVar = new zzgdv(this.zzc, null);
        this.zza = 2;
        Object objZzf = ((zzbja) obj).zzf(zzgdvVar, this);
        return objZzf == coroutine_suspended ? coroutine_suspended : objZzf;
    }
}
