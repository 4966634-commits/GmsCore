package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfxl extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfxm zzb;
    final /* synthetic */ zzafv zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfxl(zzfxm zzfxmVar, zzafv zzafvVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfxmVar;
        this.zzc = zzafvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfxl(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfxl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzfxm zzfxmVar = this.zzb;
            zzafv zzafvVar = this.zzc;
            zzbji zzbjiVar = zzfxmVar.zzc;
            byte[] bArrZzah = zzafvVar.zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            this.zza = 1;
            if (zzbji.zzb(zzbjiVar, "/remote_events/supported_events", bArrZzah, null, false, this, 12, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
