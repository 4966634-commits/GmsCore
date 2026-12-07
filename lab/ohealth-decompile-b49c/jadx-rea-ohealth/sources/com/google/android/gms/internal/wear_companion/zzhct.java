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
final class zzhct extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhcx zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhct(zzhcx zzhcxVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhcxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhct(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhct) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzhcx zzhcxVar = this.zzb;
        zzbla zzblaVar = zzhcxVar.zzd;
        String str = zzhcxVar.zzh;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerId");
            str = null;
        }
        String strZza = zzald.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        this.zza = 1;
        Object objZzd = zzbla.zzd(zzblaVar, str, strZza, null, null, this, 12, null);
        return objZzd == coroutine_suspended ? coroutine_suspended : objZzd;
    }
}
