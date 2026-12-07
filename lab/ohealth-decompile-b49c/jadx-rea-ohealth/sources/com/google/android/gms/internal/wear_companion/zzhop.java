package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhop extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzhou zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhop(zzhou zzhouVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhouVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhop(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhop) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            SingleValueStream<SuccessOrFailure> singleValueStreamRequestReportingConsentOptOut = this.zzb.zze.requestReportingConsentOptOut();
            this.zza = 1;
            obj = singleValueStreamRequestReportingConsentOptOut.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final SuccessOrFailure successOrFailure = (SuccessOrFailure) obj;
        zzhov.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhoo
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                SuccessOrFailure successOrFailure2 = successOrFailure;
                new StringBuilder(String.valueOf(successOrFailure2).length() + 35);
                Objects.toString(successOrFailure2);
                return "Diagnostic logging opt-out result: ".concat(String.valueOf(successOrFailure2));
            }
        });
        return Unit.INSTANCE;
    }
}
