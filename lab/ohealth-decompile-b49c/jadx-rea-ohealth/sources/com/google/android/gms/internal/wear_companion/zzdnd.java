package com.google.android.gms.internal.wear_companion;

import java.net.URL;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdnd extends SuspendLambda implements Function2 {
    final /* synthetic */ zzdnl zza;
    final /* synthetic */ zzfew zzb;
    final /* synthetic */ URL zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdnd(zzdnl zzdnlVar, zzfew zzfewVar, URL url, Continuation continuation) {
        super(2, continuation);
        this.zza = zzdnlVar;
        this.zzb = zzfewVar;
        this.zzc = url;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdnd(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdnd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return this.zza.zzu(this.zzb, this.zzc);
    }
}
