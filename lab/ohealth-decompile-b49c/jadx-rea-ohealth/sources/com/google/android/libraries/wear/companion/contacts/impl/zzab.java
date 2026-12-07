package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.wearable.DataItem;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
final class zzab extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ List zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzab(List list, Continuation continuation) {
        super(2, continuation);
        this.zzb = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzab zzabVar = new zzab(this.zzb, continuation);
        zzabVar.zza = obj;
        return zzabVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzab) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.zzb.add((DataItem) this.zza);
        return Unit.INSTANCE;
    }
}
