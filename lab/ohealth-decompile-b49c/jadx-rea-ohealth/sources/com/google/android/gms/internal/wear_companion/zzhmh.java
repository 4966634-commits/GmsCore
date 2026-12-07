package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.ConnectionState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzhmh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhmx zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhmh(zzhmx zzhmxVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhmxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhmh(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhmh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzhxk zzhxkVar = this.zzb.zzk;
        if (zzhxkVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
            zzhxkVar = null;
        }
        Flow<ConnectionState> flow = zzhxkVar.isConnected().toFlow();
        this.zza = 1;
        Object objFirst = FlowKt.first(flow, this);
        return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
    }
}
