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
final class zzheh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhep zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzheh(zzhep zzhepVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhepVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzheh(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzheh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzhep zzhepVar = this.zzb;
        zzbla zzblaVar = zzhepVar.zzc;
        String str = zzhepVar.zzj;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerId");
            str = null;
        }
        String strZza = zzalt.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        this.zza = 1;
        Object objZzd = zzbla.zzd(zzblaVar, str, strZza, null, null, this, 12, null);
        return objZzd == coroutine_suspended ? coroutine_suspended : objZzd;
    }
}
