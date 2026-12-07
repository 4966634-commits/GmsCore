package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhxy extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhxz zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhxy(zzhxz zzhxzVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhxzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhxy(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhxy) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (((com.google.android.gms.internal.wear_companion.zzbja) r5).zze(r2, r4) == r0) goto L13;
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
        zzhxz zzhxzVar = this.zzb;
        zzbjd zzbjdVarZzc = zzhxzVar.zzc();
        String str = zzhxzVar.zze;
        this.zza = 1;
        obj = zzbjdVarZzc.zzf(str, "settings/home_info", this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzhxx zzhxxVar = new zzhxx(this.zzb, null);
        this.zza = 2;
    }
}
