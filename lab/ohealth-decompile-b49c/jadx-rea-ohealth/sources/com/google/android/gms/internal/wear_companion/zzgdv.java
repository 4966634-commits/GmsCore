package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzgdv extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzgeh zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgdv(zzgeh zzgehVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgehVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgdv zzgdvVar = new zzgdv(this.zzc, continuation);
        zzgdvVar.zzb = obj;
        return zzgdvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgdv) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzbjb zzbjbVar = (zzbjb) this.zzb;
        if (zzbjbVar == null) {
            return null;
        }
        zzgeh zzgehVar = this.zzc;
        zzcd zzcdVarZzg = zzcd.zzg(zzbjbVar.zzb());
        Intrinsics.checkNotNullExpressionValue(zzcdVarZzg, "parseFrom(...)");
        Map mapZzc = zzbjbVar.zzc();
        this.zza = 1;
        Object objZzm = zzgehVar.zzm(zzcdVarZzg, mapZzc, this);
        return objZzm == coroutine_suspended ? coroutine_suspended : objZzm;
    }
}
