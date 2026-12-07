package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes3.dex */
final class zzddf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzddj zzb;
    final /* synthetic */ WatchProfileInfo zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzddf(zzddj zzddjVar, WatchProfileInfo watchProfileInfo, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzddjVar;
        this.zzc = watchProfileInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzddf(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzddf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzddj zzddjVar = this.zzb;
            Object objZzE = zzddjVar.zzc.zzE();
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzE);
            if (objM4798errorOrNullimpl != null) {
                objZzE = "-1";
            }
            MutableSharedFlow mutableSharedFlowZza = zzddjVar.zzd.zza();
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to((String) objZzE, SetsKt.setOf(this.zzc.getIccid())));
            this.zza = 1;
            if (mutableSharedFlowZza.emit(mapMapOf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
