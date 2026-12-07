package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* loaded from: classes3.dex */
final class zzetu extends SuspendLambda implements Function3 {
    /* synthetic */ Object zza;
    /* synthetic */ boolean zzb;
    final /* synthetic */ zzetp zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzetu(zzetp zzetpVar, Continuation continuation) {
        super(3, continuation);
        this.zzc = zzetpVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        zzetu zzetuVar = new zzetu(this.zzc, (Continuation) obj3);
        zzetuVar.zza = (List) obj;
        zzetuVar.zzb = zBooleanValue;
        return zzetuVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        List list = (List) this.zza;
        zzetp zzetpVar = this.zzc;
        return new zzetr(zzetpVar.zza(), zzetpVar.zzb(), list, this.zzb);
    }
}
