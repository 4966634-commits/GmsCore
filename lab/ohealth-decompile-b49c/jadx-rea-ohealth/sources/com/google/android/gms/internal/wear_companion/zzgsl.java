package com.google.android.gms.internal.wear_companion;

import androidx.activity.ComponentActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgsl extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgsm zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgsl(zzgsm zzgsmVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgsmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgsl(this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgsl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzgsm zzgsmVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            zzgsmVar = (zzgsm) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzgsm zzgsmVar2 = this.zzc;
            this.zza = zzgsmVar2;
            this.zzb = 1;
            Object objZzl = zzgsmVar2.zzl(this);
            if (objZzl == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objZzl;
            zzgsmVar = zzgsmVar2;
        }
        zzgsmVar.zzf.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzgsf
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                zzgsm.zzr(this.zza, styleConfiguration, componentActivity, zzeVar);
            }
        });
        return Unit.INSTANCE;
    }
}
