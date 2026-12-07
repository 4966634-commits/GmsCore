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

/* loaded from: classes3.dex */
final class zzemn extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzemq zzd;
    final /* synthetic */ zzaar zze;
    final /* synthetic */ zzenb zzf;
    final /* synthetic */ MediaRoute2Info zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzemn(zzemq zzemqVar, zzaar zzaarVar, zzenb zzenbVar, MediaRoute2Info mediaRoute2Info, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzemqVar;
        this.zze = zzaarVar;
        this.zzf = zzenbVar;
        this.zzg = mediaRoute2Info;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzemn(this.zzd, this.zze, this.zzf, this.zzg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzemn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzemq zzemqVar;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzc != 0) {
            str = (String) this.zzb;
            zzemqVar = (zzemq) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzemqVar = this.zzd;
            String strZza = this.zze.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
            zzenb zzenbVar = this.zzf;
            MediaRoute2Info mediaRoute2Info = this.zzg;
            this.zza = zzemqVar;
            this.zzb = strZza;
            this.zzc = 1;
            Object objZzb = zzenbVar.zzb(mediaRoute2Info, this);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strZza;
            obj = objZzb;
        }
        return zzemqVar.zzo(str, ((Boolean) obj).booleanValue() ? zzabn.zzb : zzabn.zzc, this.zzf);
    }
}
