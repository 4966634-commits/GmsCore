package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep;
import com.google.android.libraries.wear.companion.wificonnection.WifiSyncingState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzhro extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzhrp zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhro(zzhrp zzhrpVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhrpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhro zzhroVar = new zzhro(this.zzb, continuation);
        zzhroVar.zza = obj;
        return zzhroVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhro) create((WifiSyncingState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (((WifiSyncingState) this.zza) instanceof WifiSyncingState.Synced) {
            this.zzb.zzi.zzb(WifiConnectionSetupStep.Status.CONNECTED);
        }
        return Unit.INSTANCE;
    }
}
