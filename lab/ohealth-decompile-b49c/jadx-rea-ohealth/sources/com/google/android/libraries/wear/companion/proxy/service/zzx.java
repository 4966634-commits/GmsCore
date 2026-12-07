package com.google.android.libraries.wear.companion.proxy.service;

import com.google.android.gms.internal.wear_companion.zzbmz;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcom;
import com.google.android.gms.internal.wear_companion.zzdbp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes4.dex */
final class zzx extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ WearProxyService zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzx(WearProxyService wearProxyService, Continuation continuation) {
        super(2, continuation);
        this.zzb = wearProxyService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzx(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdbp zzdbpVar = this.zzb.zzj;
            if (zzdbpVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("log");
                zzdbpVar = null;
            }
            zzdbpVar.zzi(zzw.zza);
            long j = WearProxyService.zzs;
            this.zza = 1;
            if (DelayKt.m6353delayVtjQ1oo(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        WearProxyService wearProxyService = this.zzb;
        zzbmz.zza(wearProxyService.zzk, "STOPPED - no paired watches");
        zzbpj.zzb(wearProxyService.zza(), zzcom.zzk, null, 0L, 6, null);
        wearProxyService.stopSelf();
        return Unit.INSTANCE;
    }
}
