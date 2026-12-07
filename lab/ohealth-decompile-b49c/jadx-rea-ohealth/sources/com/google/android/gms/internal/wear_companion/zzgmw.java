package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes3.dex */
final class zzgmw extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzgfy zzb;
    final /* synthetic */ zzgnl zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgmw(zzgfy zzgfyVar, zzgnl zzgnlVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgfyVar;
        this.zzc = zzgnlVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgmw(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgmw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0045, code lost:
    
        if (com.google.android.gms.internal.wear_companion.zzgnl.zzd(r3, r4, null, r9, 2, null) == r0) goto L13;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zzgnm.zza.zzg(zzgmv.zza);
        SharedFlow sharedFlowZze = this.zzb.zze();
        this.zza = 1;
        obj = FlowKt.first(sharedFlowZze, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        final zzake zzakeVar = (zzake) obj;
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgmu
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return "Watch failure event: ".concat(zzgfo.zza(zzakeVar));
            }
        });
        zzgnl zzgnlVar = this.zzc;
        zzakd zzakdVarZza = zzakeVar.zza();
        this.zza = 2;
    }
}
