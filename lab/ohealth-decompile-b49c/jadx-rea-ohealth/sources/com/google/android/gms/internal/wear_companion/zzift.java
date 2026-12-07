package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzift extends SuspendLambda implements Function2 {
    final /* synthetic */ zziic zza;
    final /* synthetic */ WatchFace zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzift(zziic zziicVar, WatchFace watchFace, Continuation continuation) {
        super(2, continuation);
        this.zza = zziicVar;
        this.zzb = watchFace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzift(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzift) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zziic zziicVar = this.zza;
        zzhyv zzhyvVar = zziicVar.zzl;
        String str = zziicVar.zzf;
        WatchFace watchFace = this.zzb;
        zzhyvVar.zzk(str, new ComponentName(watchFace.getPackageName(), watchFace.getClassName()), null);
        return Unit.INSTANCE;
    }
}
