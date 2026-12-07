package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
final class zzhwd extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzhwf zzb;
    final /* synthetic */ zzhtw zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhwd(zzhwf zzhwfVar, zzhtw zzhtwVar, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzhwfVar;
        this.zzc = zzhtwVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzhwd(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzhwd) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzhwf zzhwfVar = this.zzb;
        CoroutineDispatcher coroutineDispatcher = zzhwfVar.zzh;
        zzhwc zzhwcVar = new zzhwc(zzhwfVar, this.zzc, null);
        this.zza = 1;
        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, zzhwcVar, this);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }
}
