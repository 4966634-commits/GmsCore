package com.google.android.libraries.wear.companion.companiondevicemanager.service;

import com.google.android.gms.internal.wear_companion.zzbyb;
import com.google.android.gms.internal.wear_companion.zzctu;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ WearCompanionDeviceService zzb;
    final /* synthetic */ zzbyb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(WearCompanionDeviceService wearCompanionDeviceService, zzbyb zzbybVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = wearCompanionDeviceService;
        this.zzc = zzbybVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzf(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzctu zzctuVar = this.zzb.zzd;
            if (zzctuVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controller");
                zzctuVar = null;
            }
            zzbyb zzbybVar = this.zzc;
            this.zza = 1;
            if (zzctuVar.zzc(zzbybVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
