package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcfx extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcfy zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcfx(zzcfy zzcfyVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcfyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcfx(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcfx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzcfx zzcfxVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            zzcfxVar = this;
        } else {
            zzbib zzbibVar = this.zzb.zza;
            String strZza = zzfs.zzi.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            this.zza = 1;
            zzcfxVar = this;
            obj = zzbibVar.zzc(strZza, false, zzcfxVar);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzcfxVar.zzb.zzb().zzb((Set) obj);
        return Unit.INSTANCE;
    }
}
