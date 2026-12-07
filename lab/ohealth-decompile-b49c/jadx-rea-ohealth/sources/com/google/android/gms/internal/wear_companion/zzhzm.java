package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzhzm extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ Ref.ObjectRef zzb;
    final /* synthetic */ zziaq zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzm(Ref.ObjectRef objectRef, zziaq zziaqVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = objectRef;
        this.zzc = zziaqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhzm zzhzmVar = new zzhzm(this.zzb, this.zzc, continuation);
        zzhzmVar.zza = obj;
        return zzhzmVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhzm) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DataItem dataItem = (DataItem) this.zza;
        this.zzb.element = dataItem != null ? this.zzc.zzR(dataItem) : 0;
        return Unit.INSTANCE;
    }
}
