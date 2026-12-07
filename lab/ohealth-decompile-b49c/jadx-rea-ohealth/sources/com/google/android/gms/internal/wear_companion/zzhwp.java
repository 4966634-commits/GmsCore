package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhwp extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhwq zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhwp(zzhwq zzhwqVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhwqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhwp(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhwp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        zzhwq zzhwqVar = this.zzb;
        zzbjd zzbjdVarZze = zzhwqVar.zze();
        String str = zzhwqVar.zze;
        this.zza = 1;
        obj = zzbjdVarZze.zzf(str, "/setup/oem_setup_info", this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzhwo zzhwoVar = new zzhwo(this.zzb, null);
        this.zza = 2;
    }
}
