package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.calendar.Calendar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzccv extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcda zzb;
    final /* synthetic */ Calendar zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzccv(zzcda zzcdaVar, Calendar calendar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcdaVar;
        this.zzc = calendar;
        this.zzd = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzccv(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzccv) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcda zzcdaVar = this.zzb;
            Calendar calendar = this.zzc;
            zzbpe zzbpeVar = this.zzd;
            SendChannel sendChannel = zzcdaVar.zzd;
            zzcct zzcctVar = new zzcct(calendar, zzccs.zzb, zzbpeVar);
            this.zza = 1;
            if (sendChannel.send(zzcctVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
