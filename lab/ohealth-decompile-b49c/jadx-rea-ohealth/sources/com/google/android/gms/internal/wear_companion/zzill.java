package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watchlicenses.SystemLicensePartitionResult;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzill extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzilr zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzill(zzilr zzilrVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzilrVar;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzill(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzill) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzilr zzilrVar = this.zzb;
            this.zza = 1;
            obj = zzilrVar.zzo(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        this.zzc.zzb(Result.m4794boximpl(list.isEmpty() ? Result.INSTANCE.createFailure(Unit.INSTANCE) : new SystemLicensePartitionResult(list)));
        return Unit.INSTANCE;
    }
}
