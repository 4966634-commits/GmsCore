package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhkm extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhks zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhkm(zzhks zzhksVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhksVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhkm(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhkm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzhks zzhksVar = this.zzb;
        RestoreSetupStep.Status.Skipped skipped = RestoreSetupStep.Status.Skipped.INSTANCE;
        this.zza = 1;
        Object objZzo = zzhksVar.zzo(skipped, this);
        return objZzo == coroutine_suspended ? coroutine_suspended : objZzo;
    }
}
