package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfmx extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ SingleValueStream zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ zzfmy zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfmx(SingleValueStream singleValueStream, zzbpe zzbpeVar, zzfmy zzfmyVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = singleValueStream;
        this.zzc = zzbpeVar;
        this.zzd = zzfmyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfmx(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfmx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            SingleValueStream singleValueStream = this.zzb;
            this.zza = 1;
            obj = singleValueStream.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.zzc.zzb(obj);
        this.zzd.zzg.set(false);
        return Unit.INSTANCE;
    }
}
