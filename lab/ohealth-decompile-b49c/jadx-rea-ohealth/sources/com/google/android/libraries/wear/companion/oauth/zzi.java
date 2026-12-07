package com.google.android.libraries.wear.companion.oauth;

import android.content.Intent;
import android.content.pm.PackageManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes4.dex */
final class zzi extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzj zzb;
    final /* synthetic */ zzg zzc;
    final /* synthetic */ Intent zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzi(zzj zzjVar, zzg zzgVar, Intent intent, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzjVar;
        this.zzc = zzgVar;
        this.zzd = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzi(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws PackageManager.NameNotFoundException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzh zzhVar = new zzh(this.zzb, null);
            this.zza = 1;
            obj = TimeoutKt.withTimeoutOrNull(300000L, zzhVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Unit) obj) != null) {
            this.zzb.zzd(this.zzc, this.zzd);
        }
        return Unit.INSTANCE;
    }
}
