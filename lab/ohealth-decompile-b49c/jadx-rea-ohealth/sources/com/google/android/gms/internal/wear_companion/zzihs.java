package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzihs extends SuspendLambda implements Function2 {
    final /* synthetic */ zziic zza;
    final /* synthetic */ FavoriteWatchFace zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzihs(zziic zziicVar, FavoriteWatchFace favoriteWatchFace, Continuation continuation) {
        super(2, continuation);
        this.zza = zziicVar;
        this.zzb = favoriteWatchFace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzihs(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzihs) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        FavoriteWatchFace favoriteWatchFace = this.zzb;
        zziic zziicVar = this.zza;
        zziicVar.zzl.zzn(zziicVar.zzf, favoriteWatchFace.getFavoriteId());
        return Unit.INSTANCE;
    }
}
