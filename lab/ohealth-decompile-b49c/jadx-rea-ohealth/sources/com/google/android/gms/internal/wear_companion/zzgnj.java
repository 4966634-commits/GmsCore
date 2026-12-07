package com.google.android.gms.internal.wear_companion;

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
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
final class zzgnj extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzgfy zzb;
    final /* synthetic */ zzgnl zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgnj(zzgfy zzgfyVar, zzgnl zzgnlVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgfyVar;
        this.zzc = zzgnlVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgnj(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgnj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005c, code lost:
    
        if (r6 != r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzgnm.zza.zzg(zzgni.zza);
            SharedFlow sharedFlowZza = this.zzb.zza();
            this.zza = 1;
            obj = FlowKt.first(sharedFlowZza, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        if (i != 1) {
            if (i == 2) {
            }
            final zzake zzakeVar = (zzake) obj;
            zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgnh
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    String strZza = zzgfo.zza(zzakeVar);
                    StringBuilder sb = new StringBuilder(strZza.length() + 33);
                    sb.append("UpdateSetupPhase: ACK received (");
                    sb.append(strZza);
                    sb.append(")");
                    return sb.toString();
                }
            });
            zzgnx zzgnxVar = this.zzc.zzp;
            if (zzgnxVar != null) {
                zzgnxVar.zzd(zzgvh.zzp);
            }
            return Unit.INSTANCE;
        }
        zzgnm.zza.zzg(zzgng.zza);
        Flow flowZzb = this.zzb.zzb();
        this.zza = 3;
        obj = FlowKt.first(flowZzb, this);
        final zzgnl zzgnlVar = this.zzc;
        final zzake zzakeVar2 = (zzake) obj;
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgnf
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzbux zzbuxVarZzc;
                StateFlow stateFlowZzf;
                zzgzz zzgzzVar = zzgnlVar.zzl;
                zzbuv zzbuvVar = null;
                if (zzgzzVar != null && (zzbuxVarZzc = zzgzzVar.zzaq().zzc()) != null && (stateFlowZzf = zzbuxVarZzc.zzf()) != null) {
                    zzbuvVar = (zzbuv) stateFlowZzf.getValue();
                }
                String strZza = zzgfo.zza(zzakeVar2);
                StringBuilder sb = new StringBuilder(strZza.length() + 89 + String.valueOf(zzbuvVar).length());
                sb.append("UpdateSetupPhase: sending critical phase complete, watch ready status: ");
                sb.append(strZza);
                sb.append(", restore status: ");
                sb.append(zzbuvVar);
                return sb.toString();
            }
        });
        zzgfy zzgfyVar = this.zzb;
        this.zza = 2;
        if (zzgfyVar.zzp(this) != coroutine_suspended) {
            zzgnm.zza.zzg(zzgng.zza);
            Flow flowZzb2 = this.zzb.zzb();
            this.zza = 3;
            obj = FlowKt.first(flowZzb2, this);
        }
        return coroutine_suspended;
    }
}
