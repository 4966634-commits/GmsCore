package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.ValueStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbql extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zzbqq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbnk zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbql(zzbqq zzbqqVar, String str, zzbnk zzbnkVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbqqVar;
        this.zzc = str;
        this.zzd = zzbnkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbql(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbql) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        final zzbqq zzbqqVar = this.zzb;
        ValueStream valueStreamZza = zzbqqVar.zzb.zza(this.zzc);
        final zzbnk zzbnkVar = this.zzd;
        valueStreamZza.subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzbqk
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj2) {
                zzbnkVar.zza();
                zzbqqVar.zzz(((Result) obj2).getZza());
                return Unit.INSTANCE;
            }
        });
        CompletableDeferred completableDeferred = zzbqqVar.zzA;
        this.zza = 1;
        Object objAwait = completableDeferred.await(this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }
}
