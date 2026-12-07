package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdas extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdbb zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzbir zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdas(zzdbb zzdbbVar, long j, long j2, zzbir zzbirVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdbbVar;
        this.zzc = j;
        this.zzd = j2;
        this.zze = zzbirVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdas(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdas) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdbb zzdbbVar = this.zzb;
            long j = this.zzc;
            long j2 = this.zzd;
            zzbir zzbirVar = this.zze;
            this.zza = 1;
            if (zzdbbVar.zzP(j, j2, zzbirVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
