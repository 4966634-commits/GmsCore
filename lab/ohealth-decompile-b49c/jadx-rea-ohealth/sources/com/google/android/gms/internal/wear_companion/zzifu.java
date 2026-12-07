package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceFlavor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzifu extends SuspendLambda implements Function2 {
    final /* synthetic */ zziic zza;
    final /* synthetic */ WatchFace zzb;
    final /* synthetic */ WatchFaceFlavor zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzifu(zziic zziicVar, WatchFace watchFace, WatchFaceFlavor watchFaceFlavor, Continuation continuation) {
        super(2, continuation);
        this.zza = zziicVar;
        this.zzb = watchFace;
        this.zzc = watchFaceFlavor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzifu(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzifu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        WatchFace watchFace = this.zzb;
        zziic zziicVar = this.zza;
        zziicVar.zzl.zzk(zziicVar.zzf, new ComponentName(watchFace.getPackageName(), watchFace.getClassName()), this.zzc.getId());
        return Unit.INSTANCE;
    }
}
