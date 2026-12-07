package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes3.dex */
final class zzgnd extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zzgzz zzb;
    final /* synthetic */ zzgnl zzc;
    final /* synthetic */ zzgfy zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgnd(zzgzz zzgzzVar, zzgnl zzgnlVar, zzgfy zzgfyVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgzzVar;
        this.zzc = zzgnlVar;
        this.zzd = zzgfyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgnd zzgndVar = new zzgnd(this.zzb, this.zzc, this.zzd, continuation);
        zzgndVar.zzf = obj;
        return zzgndVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgnd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final CoroutineScope coroutineScope;
        final zzakd zzakdVarZza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.zzf;
            if (this.zzb.zzA()) {
                zzgnm.zza.zzg(zzgna.zza);
                zzgnl zzgnlVar = this.zzc;
                zzgfy zzgfyVar = this.zzd;
                this.zzf = coroutineScope2;
                this.zza = 1;
                Object objZzE = zzgnlVar.zzE(coroutineScope2, zzgfyVar, this);
                if (objZzE != coroutine_suspended) {
                    coroutineScope = coroutineScope2;
                    obj = objZzE;
                    zzakdVarZza = (zzakd) obj;
                }
            } else {
                zzgnm.zza.zzg(zzgnc.zza);
                SharedFlow sharedFlowZza = this.zzd.zza();
                this.zzf = coroutineScope2;
                this.zza = 2;
                Object objFirst = FlowKt.first(sharedFlowZza, this);
                if (objFirst != coroutine_suspended) {
                    coroutineScope = coroutineScope2;
                    obj = objFirst;
                    zzakdVarZza = ((zzake) obj).zza();
                    Intrinsics.checkNotNull(zzakdVarZza);
                }
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            coroutineScope = (CoroutineScope) this.zzf;
            ResultKt.throwOnFailure(obj);
            zzakdVarZza = ((zzake) obj).zza();
            Intrinsics.checkNotNull(zzakdVarZza);
        } else {
            coroutineScope = (CoroutineScope) this.zzf;
            ResultKt.throwOnFailure(obj);
            zzakdVarZza = (zzakd) obj;
        }
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgnb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return CoroutineScopeKt.isActive(coroutineScope) ? "Watch ready for sending resumable events: interruption detection, current state: ".concat(zzfrt.zza(zzakdVarZza)) : "Job listening for interruption is being canceled";
            }
        });
        zzgfy zzgfyVar2 = this.zzd;
        zzgnl zzgnlVar2 = this.zzc;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzgmt(zzgfyVar2, zzgnlVar2, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzgmw(zzgfyVar2, zzgnlVar2, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzgmz(zzgfyVar2, zzgnlVar2, null), 3, null);
        return Unit.INSTANCE;
    }
}
