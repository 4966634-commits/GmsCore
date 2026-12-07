package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.watch.Watch;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcaq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Watch zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcaq(Watch watch, Continuation continuation) {
        super(2, continuation);
        this.zzb = watch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcaq(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcaq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        SingleValueStream<String> manufacturerName = this.zzb.getManufacturerName();
        this.zza = 1;
        Object objAwait = manufacturerName.await(this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }
}
