package com.google.android.libraries.wear.companion.calling.service;

import android.content.ContentResolver;
import android.telecom.Call;
import com.google.android.gms.internal.wear_companion.zzceh;
import com.google.android.gms.internal.wear_companion.zzcej;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzi extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ BridgingInCallService zzb;
    final /* synthetic */ Call zzc;
    final /* synthetic */ zzb zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzi(BridgingInCallService bridgingInCallService, Call call, zzb zzbVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = bridgingInCallService;
        this.zzc = call;
        this.zzd = zzbVar;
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
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            BridgingInCallService bridgingInCallService = this.zzb;
            Call call = this.zzc;
            zzcej zzcejVarZzd = bridgingInCallService.zzd();
            ContentResolver contentResolver = bridgingInCallService.zze;
            if (contentResolver == null) {
                Intrinsics.throwUninitializedPropertyAccessException("queryContentResolver");
                contentResolver = null;
            }
            this.zza = 1;
            obj = zzcejVarZzd.zza(call, contentResolver, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzb zzbVar = this.zzd;
        zzbVar.zzd((zzceh) obj);
        BridgingInCallService bridgingInCallService2 = this.zzb;
        zzo zzoVar = (zzo) bridgingInCallService2.getZzj().get(this.zzc);
        if (zzoVar != null) {
            zzoVar.zzl(zzbVar);
            zzoVar.zzk(true);
            bridgingInCallService2.zza().zzc(zzoVar);
        }
        return Unit.INSTANCE;
    }
}
