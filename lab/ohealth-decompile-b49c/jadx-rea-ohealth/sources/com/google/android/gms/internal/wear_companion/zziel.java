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
final class zziel extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzieq zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ zzaso zzd;
    final /* synthetic */ int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziel(zzieq zzieqVar, int i, zzaso zzasoVar, int i2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzieqVar;
        this.zzc = i;
        this.zzd = zzasoVar;
        this.zze = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziel(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziel) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzieq zzieqVar = this.zzb;
        zzibs zzibsVar = zzieqVar.zzf;
        int favoriteId = zzieqVar.zzb.getFavoriteId();
        int i2 = this.zzc;
        zzaso zzasoVar = this.zzd;
        int i3 = this.zze;
        String string = zzieqVar.zzb.zzd().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.zza = 1;
        Object objZza = zzibsVar.zza(favoriteId, i2, zzasoVar, i3, string, this);
        return objZza == coroutine_suspended ? coroutine_suspended : objZza;
    }
}
