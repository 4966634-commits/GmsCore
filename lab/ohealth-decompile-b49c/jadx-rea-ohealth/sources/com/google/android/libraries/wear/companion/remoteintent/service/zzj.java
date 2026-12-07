package com.google.android.libraries.wear.companion.remoteintent.service;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzj extends SuspendLambda implements Function2 {
    final /* synthetic */ Intent zza;
    final /* synthetic */ OpenRemoteIntentService zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzj(Intent intent, OpenRemoteIntentService openRemoteIntentService, String str, Continuation continuation) {
        super(2, continuation);
        this.zza = intent;
        this.zzb = openRemoteIntentService;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzj zzjVar = new zzj(this.zza, this.zzb, this.zzc, continuation);
        zzjVar.zzd = obj;
        return zzjVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.zzd, null, null, new zzi(this.zza, this.zzb, this.zzc, null), 3, null);
    }
}
