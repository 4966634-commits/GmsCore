package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgdy extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzgeh zzb;
    final /* synthetic */ List zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgdy(zzgeh zzgehVar, List list, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgehVar;
        this.zzc = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgdy(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgdy) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (((com.google.android.gms.internal.wear_companion.zzbja) r6).zzd(r3, r5) == r0) goto L13;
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
        zzbjd zzbjdVar = this.zzb.zzb;
        String str = zzgei.zza;
        this.zza = 1;
        obj = zzbjdVar.zzb(str, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzgdx zzgdxVar = new zzgdx(this.zzb, this.zzc, null);
        this.zza = 2;
    }
}
