package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zziej extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzieq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ zzaso zze;
    final /* synthetic */ int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziej(zzieq zzieqVar, String str, int i, zzaso zzasoVar, int i2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzieqVar;
        this.zzc = str;
        this.zzd = i;
        this.zze = zzasoVar;
        this.zzf = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziej(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziej) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        String str = this.zzc;
        zzibs zzibsVar = zzieqVar.zzf;
        int favoriteId = zzieqVar.zzb.getFavoriteId();
        int i2 = this.zzd;
        zzaso zzasoVar = this.zze;
        int i3 = this.zzf;
        this.zza = 1;
        Object objZzb = zzibsVar.zzb(str, favoriteId, i2, zzasoVar, i3, this);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }
}
