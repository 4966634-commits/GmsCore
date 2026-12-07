package com.google.android.gms.internal.wear_companion;

import java.time.Instant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzery extends SuspendLambda implements Function2 {
    Object zza;
    long zzb;
    int zzc;
    final /* synthetic */ zzerv zzd;
    final /* synthetic */ zzesa zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzery(zzerv zzervVar, zzesa zzesaVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzervVar;
        this.zze = zzesaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzery(this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzery) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0060, code lost:
    
        if (((com.google.android.gms.internal.wear_companion.zzbja) r9).zze(r1, r8) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strValueOf = String.valueOf(this.zzd.zzb());
            zzesa zzesaVar = this.zze;
            long epochMilli = Instant.now().toEpochMilli();
            zzbjd zzbjdVar = zzesaVar.zzb;
            String strConcat = "/bridge_mode/dismissal/".concat(strValueOf);
            this.zza = strConcat;
            this.zzb = epochMilli;
            this.zzc = 1;
            Object objZzg = zzbjdVar.zzg(strConcat, this);
            if (objZzg != coroutine_suspended) {
                j = epochMilli;
                str = strConcat;
                obj = objZzg;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        long j2 = this.zzb;
        str = (String) this.zza;
        ResultKt.throwOnFailure(obj);
        j = j2;
        zzerx zzerxVar = new zzerx(this.zze, str, this.zzd, j, null);
        this.zza = null;
        this.zzc = 2;
    }
}
