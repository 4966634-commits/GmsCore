package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgrh extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzgro zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgrh(zzgro zzgroVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgroVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgrh(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgrh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            SingleValueStream singleValueStreamZza = this.zzb.zzi.zza();
            this.zza = 1;
            obj = singleValueStreamZza.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final Object value = ((Result) obj).getValue();
        if (!Result.m4896isSuccessimpl(value)) {
            zzgro.zzt.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgrg
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(value);
                    StringBuilder sb = new StringBuilder(String.valueOf(thM4892exceptionOrNullimpl).length() + 52);
                    sb.append("Received failure retrieving app theme ");
                    sb.append(thM4892exceptionOrNullimpl);
                    sb.append(" using default");
                    return sb.toString();
                }
            });
            return null;
        }
        zzgro.zzt.zzg(zzgrf.zza);
        if (true == Result.m4895isFailureimpl(value)) {
            value = null;
        }
        return (StyleConfiguration) value;
    }
}
