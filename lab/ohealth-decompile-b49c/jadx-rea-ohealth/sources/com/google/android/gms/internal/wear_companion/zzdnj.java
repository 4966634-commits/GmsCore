package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
final class zzdnj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdnl zzb;
    final /* synthetic */ com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzv zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdnj(zzdnl zzdnlVar, com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzv zzvVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdnlVar;
        this.zzc = zzvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdnj(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdnj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdnl zzdnlVar = this.zzb;
            com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzv zzvVar = this.zzc;
            zzdks zzdksVar = zzdnlVar.zzd;
            String str = zzdnlVar.zzc;
            String strZza = ((com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzr) zzvVar).zza();
            Channel channelZza = zzdnlVar.zzz.zza();
            zzdly zzdlyVarZzd = zzdnlVar.zzh.zzd();
            this.zza = 1;
            if (zzdksVar.zzk(str, strZza, channelZza, zzdlyVarZzd, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
