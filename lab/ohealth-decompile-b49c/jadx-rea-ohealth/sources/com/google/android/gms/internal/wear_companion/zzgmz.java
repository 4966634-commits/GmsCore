package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzgmz extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzgfy zzb;
    final /* synthetic */ zzgnl zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgmz(zzgfy zzgfyVar, zzgnl zzgnlVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgfyVar;
        this.zzc = zzgnlVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgmz(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgmz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x004c, code lost:
    
        if (com.google.android.gms.internal.wear_companion.zzgnl.zzd(r1, null, r3, r7, 1, null) == r0) goto L13;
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
        zzgnm.zza.zzg(zzgmy.zza);
        zzgfy zzgfyVar = this.zzb;
        zzgnl zzgnlVar = this.zzc;
        Flow flowZzq = zzgfyVar.zzq(zzgnlVar.zzD, zzgnlVar.zzE);
        this.zza = 1;
        obj = FlowKt.first(flowZzq, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        final zzgfv zzgfvVar = (zzgfv) obj;
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgmx
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgfv zzgfvVar2 = zzgfvVar;
                new StringBuilder(String.valueOf(zzgfvVar2).length() + 25);
                Objects.toString(zzgfvVar2);
                return "Heartbeat failure event: ".concat(String.valueOf(zzgfvVar2));
            }
        });
        zzgnl zzgnlVar2 = this.zzc;
        this.zza = 2;
    }
}
