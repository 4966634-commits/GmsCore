package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.consent.ConsentInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcvy extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcwm zzb;
    final /* synthetic */ ConsentInfo zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcvy(zzcwm zzcwmVar, ConsentInfo consentInfo, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcwmVar;
        this.zzc = consentInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcvy(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcvy) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcwm zzcwmVar = this.zzb;
            ConsentInfo consentInfo = this.zzc;
            this.zza = 1;
            if (zzcwmVar.zzw(consentInfo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.zzb.zzk.zzb(Result.m4794boximpl(this.zzc));
        return Unit.INSTANCE;
    }
}
