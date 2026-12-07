package com.google.android.libraries.wear.companion.locale.impl;

import com.google.android.gms.internal.wear_companion.zzdsy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ LocaleChangedReceiver zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(LocaleChangedReceiver localeChangedReceiver, Continuation continuation) {
        super(2, continuation);
        this.zzb = localeChangedReceiver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzd(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdsy zzdsyVar = this.zzb.zzb;
            if (zzdsyVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localeUpdater");
                zzdsyVar = null;
            }
            this.zza = 1;
            if (zzdsyVar.zza(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
