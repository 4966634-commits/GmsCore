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
final class zzdoa extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzdog zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdoa(int i, zzdog zzdogVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = i;
        this.zzc = zzdogVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdoa(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdoa) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            int i2 = this.zzb;
            zzdog zzdogVar = this.zzc;
            com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzs zzsVarZza = zzdno.zza.zza(i2, zzdogVar.zzd);
            SendChannel sendChannel = zzdogVar.zzb;
            com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzo zzoVar = new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzo(zzsVarZza);
            this.zza = 1;
            if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(sendChannel, zzoVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
