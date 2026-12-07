package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemBuffer;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzbjr extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbjt zzc;
    final /* synthetic */ Function2 zzd;
    final /* synthetic */ zzbkc zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbjr(zzbjt zzbjtVar, Function2 function2, zzbkc zzbkcVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbjtVar;
        this.zzd = function2;
        this.zze = zzbkcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbjr(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbjr) create((DataItemBuffer) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator<DataItem> it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            it = (Iterator) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            it = this.zzc.zzb.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        }
        while (it.hasNext()) {
            DataItem next = it.next();
            Function2 function2 = this.zzd;
            zzbkc zzbkcVar = this.zze;
            Intrinsics.checkNotNull(next);
            zzbjb zzbjbVarZza = zzbkcVar.zza(next);
            this.zza = it;
            this.zzb = 1;
            if (function2.invoke(zzbjbVarZza, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
