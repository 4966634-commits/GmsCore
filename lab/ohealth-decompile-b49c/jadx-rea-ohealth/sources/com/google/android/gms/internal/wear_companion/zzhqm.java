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
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes3.dex */
final class zzhqm extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzhrb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhqm(zzhrb zzhrbVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhrbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhqm(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhqm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x004e, code lost:
    
        if (r4.zzo(r3) == r0) goto L13;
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
        zzhrc.zza.zzg(zzhql.zza);
        SharedFlow sharedFlowZza = this.zzb.zzf.zza();
        this.zza = 1;
        obj = FlowKt.first(sharedFlowZza, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        final zzake zzakeVar = (zzake) obj;
        zzhrc.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhqj
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzake zzakeVar2 = zzakeVar;
                new StringBuilder(String.valueOf(zzakeVar2).length() + 32);
                Objects.toString(zzakeVar2);
                return "Watch Ready Resumable received: ".concat(String.valueOf(zzakeVar2));
            }
        });
        zzhrb zzhrbVar = this.zzb;
        zzhrbVar.zzj.zzg(zzhqk.zza);
        zzgfy zzgfyVar = zzhrbVar.zzf;
        this.zza = 2;
    }
}
