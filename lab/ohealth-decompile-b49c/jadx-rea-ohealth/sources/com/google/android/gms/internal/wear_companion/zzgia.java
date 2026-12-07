package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzgia extends SuspendLambda implements Function1 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzgib zzb;
    final /* synthetic */ boolean zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgia(zzgib zzgibVar, boolean z, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzgibVar;
        this.zzc = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzgia(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzgia) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzh;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzh = ((Result) obj).getZza();
        } else {
            final boolean z = this.zzc;
            zzgib.zzf.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzghz
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    boolean z2 = z;
                    StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 44);
                    sb.append("Attempting to set data item sync enabled to ");
                    sb.append(z2);
                    return sb.toString();
                }
            });
            zzgib zzgibVar = this.zzb;
            zzbzc zzbzcVarZzao = zzgibVar.zzb.zzao();
            if (zzbzcVarZzao == null) {
                throw new IllegalStateException("Bluetooth device not set");
            }
            zzcpx zzcpxVar = zzgibVar.zzc;
            String strZza = zzbzcVarZzao.zza().zza();
            this.zza = 1;
            objZzh = zzcpxVar.zzh(strZza, z, this);
            if (objZzh == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m4794boximpl(objZzh);
    }
}
