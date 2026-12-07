package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzflo extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzf = 0;
    Object zza;
    int zzb;
    final /* synthetic */ zzflr zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzbpe zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzflo(zzflr zzflrVar, boolean z, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzflrVar;
        this.zzd = z;
        this.zze = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzflo(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzflo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        if (r1.zzA(r2, r4) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuccessOrFailure successOrFailure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final zzflr zzflrVar = this.zzc;
            final boolean z = this.zzd;
            Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfln
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    zzank zzankVar = (zzank) obj2;
                    boolean z2 = z;
                    if (zzflrVar.zzf) {
                        zzankVar.zzc(z2);
                        Intrinsics.checkNotNull(zzankVar);
                        return zzankVar;
                    }
                    zzankVar.zzb(z2);
                    Intrinsics.checkNotNull(zzankVar);
                    return zzankVar;
                }
            };
            this.zzb = 1;
            obj = zzflrVar.zzy(function1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            successOrFailure = (SuccessOrFailure) this.zza;
            ResultKt.throwOnFailure(obj);
            this.zze.zzb(successOrFailure);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        SuccessOrFailure successOrFailure2 = (SuccessOrFailure) obj;
        if (successOrFailure2.isSuccess()) {
            zzflr zzflrVar2 = this.zzc;
            boolean z2 = this.zzd;
            this.zza = successOrFailure2;
            this.zzb = 2;
        }
        successOrFailure = successOrFailure2;
        this.zze.zzb(successOrFailure);
        return Unit.INSTANCE;
    }
}
