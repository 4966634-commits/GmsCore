package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.EsimProfile;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
final class zzdhh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdic zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ EsimProfile zzd;
    final /* synthetic */ CoroutineDispatcher zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhh(zzdic zzdicVar, String str, EsimProfile esimProfile, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdicVar;
        this.zzc = str;
        this.zzd = esimProfile;
        this.zze = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdhh(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdhh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdic zzdicVar = this.zzb;
            String str = this.zzc;
            zzdks zzdksVar = zzdicVar.zzi;
            Channel channelZza = zzdicVar.zzN.zza();
            String iccid = this.zzd.getWatchInfo().getIccid();
            CoroutineDispatcher coroutineDispatcher = this.zze;
            this.zza = 1;
            if (zzdks.zzi(zzdksVar, str, channelZza, null, iccid, null, coroutineDispatcher, this, 20, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
