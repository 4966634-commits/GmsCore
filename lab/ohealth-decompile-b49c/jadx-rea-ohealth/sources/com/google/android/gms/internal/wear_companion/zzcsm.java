package com.google.android.gms.internal.wear_companion;

import android.companion.AssociationRequest;
import androidx.activity.ComponentActivity;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcsm extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcsw zzb;
    final /* synthetic */ ComponentActivity zzc;
    final /* synthetic */ AssociationRequest zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcsm(zzcsw zzcswVar, ComponentActivity componentActivity, AssociationRequest associationRequest, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcswVar;
        this.zzc = componentActivity;
        this.zzd = associationRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcsm(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcsm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzx;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzx = ((Result) obj).getZza();
        } else {
            zzcsw zzcswVar = this.zzb;
            ComponentActivity componentActivity = this.zzc;
            AssociationRequest associationRequest = this.zzd;
            this.zza = 1;
            objZzx = zzcswVar.zzx(componentActivity, associationRequest, this);
            if (objZzx == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m4794boximpl(objZzx);
    }
}
