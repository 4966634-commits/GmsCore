package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzdoi extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdok zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdoi(zzdok zzdokVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdokVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdoi(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdoi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            SendChannel sendChannel = this.zzb.zzb;
            com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzl zzlVar = com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzl.zza;
            this.zza = 1;
            if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(sendChannel, zzlVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
