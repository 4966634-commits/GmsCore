package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhqt extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzhrb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhqt(zzhrb zzhrbVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhrbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhqt(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhqt) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzhrb zzhrbVar = this.zzb;
            this.zza = 1;
            if (zzhrbVar.zzE(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzhrc.zza.zzg(zzhqs.zza);
        zzhrb zzhrbVar2 = this.zzb;
        zzbpg zzbpgVar = zzhrbVar2.zzA;
        String str = zzhrbVar2.zzy;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
            str = null;
        }
        zzbpgVar.zzb(new WatchConnectionSetupStep.Status.Success(str));
        return Unit.INSTANCE;
    }
}
