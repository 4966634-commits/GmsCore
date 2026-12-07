package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingStatus;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.selects.SelectImplementation;

/* loaded from: classes3.dex */
final class zzfqp extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfrd zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfqp(zzfrd zzfrdVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfrdVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfqp zzfqpVar = new zzfqp(this.zzb, this.zzc, continuation);
        zzfqpVar.zzd = obj;
        return zzfqpVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfqp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            coroutineScope = (CoroutineScope) this.zzd;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.zzd;
            zzfrd zzfrdVar = this.zzb;
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new zzfqm(zzfrdVar, this.zzc, null), 3, null);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new zzfql(zzfrdVar, null), 3, null);
            SelectImplementation selectImplementation = new SelectImplementation(get$context());
            selectImplementation.invoke(deferredAsync$default.getOnAwait(), new zzfqn(null));
            selectImplementation.invoke(deferredAsync$default2.getOnAwait(), new zzfqo(null));
            this.zzd = coroutineScope2;
            this.zza = 1;
            obj = selectImplementation.doSelect(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineScope = coroutineScope2;
        }
        this.zzb.zzu.zzb((PhoneSwitchingStatus) obj);
        JobKt__JobKt.cancelChildren$default(coroutineScope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }
}
