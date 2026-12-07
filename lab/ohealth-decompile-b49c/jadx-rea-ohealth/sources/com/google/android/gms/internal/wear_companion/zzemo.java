package com.google.android.gms.internal.wear_companion;

import android.media.MediaRoute2Info;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzemo extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzemq zzb;
    final /* synthetic */ zzaar zzc;
    final /* synthetic */ zzenb zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ MediaRoute2Info zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzemo(zzemq zzemqVar, zzaar zzaarVar, zzenb zzenbVar, String str, MediaRoute2Info mediaRoute2Info, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzemqVar;
        this.zzc = zzaarVar;
        this.zzd = zzenbVar;
        this.zze = str;
        this.zzf = mediaRoute2Info;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzemo(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzemo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzaau zzaauVarZzo;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            if (this.zza != 0) {
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                long j = zzemq.zzh;
                zzemn zzemnVar = new zzemn(this.zzb, this.zzc, this.zzd, this.zzf, null);
                this.zza = 1;
                obj = TimeoutKt.m6362withTimeoutKLykuaI(j, zzemnVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            zzaauVarZzo = (zzaau) obj;
        } catch (TimeoutCancellationException unused) {
            zzemq zzemqVar = this.zzb;
            String strZza = this.zzc.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
            zzaauVarZzo = zzemqVar.zzo(strZza, zzabn.zzh, this.zzd);
        }
        this.zzb.zzm(this.zze, zzaauVarZzo);
        return Unit.INSTANCE;
    }
}
