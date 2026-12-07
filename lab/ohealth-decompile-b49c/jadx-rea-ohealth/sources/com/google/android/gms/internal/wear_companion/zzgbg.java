package com.google.android.gms.internal.wear_companion;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgbg extends SuspendLambda implements Function2 {
    final /* synthetic */ zzgch zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgbg(zzgch zzgchVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzgchVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgbg(this.zza, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgbg) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        List listZza = this.zza.zze.zza();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : listZza) {
            zzgct zzgctVar = (zzgct) obj2;
            linkedHashMap.put(new zzgab(zzgctVar.zza().getPackageName(), zzgctVar.zza().getType()), obj2);
        }
        return linkedHashMap;
    }
}
