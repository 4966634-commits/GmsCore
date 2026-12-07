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
final class zzdob extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdog zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdob(zzdog zzdogVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdogVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdob(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdob) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdog zzdogVar = this.zzb;
            String str = this.zzc;
            SendChannel sendChannel = zzdogVar.zzb;
            if (str == null) {
                str = "";
            }
            com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzn zznVar = new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzn(str);
            this.zza = 1;
            if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(sendChannel, zznVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
