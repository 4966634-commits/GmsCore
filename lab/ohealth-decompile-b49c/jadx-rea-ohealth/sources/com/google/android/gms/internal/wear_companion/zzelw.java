package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
final class zzelw extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzelx zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzaay zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzelw(zzelx zzelxVar, String str, zzaay zzaayVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzelxVar;
        this.zzc = str;
        this.zzd = zzaayVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzelw(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzelw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzelx zzelxVar = this.zzb;
            String str = this.zzc;
            zzaay zzaayVar = this.zzd;
            Flow flow = zzelxVar.zzg;
            zzelv zzelvVar = new zzelv(zzelxVar, str, zzaayVar);
            this.zza = 1;
            if (flow.collect(zzelvVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
