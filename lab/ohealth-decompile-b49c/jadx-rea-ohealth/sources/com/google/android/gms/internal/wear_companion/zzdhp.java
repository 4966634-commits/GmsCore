package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdhp extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdic zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhp(zzdic zzdicVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdhp(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdhp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdic zzdicVar = this.zzb;
            zzdey zzdeyVar = zzdicVar.zzb;
            String str = zzdicVar.zzD;
            String str2 = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                str = null;
            }
            zzdeyVar.zza(str, zzdicVar.zzk);
            zzdey zzdeyVar2 = zzdicVar.zzb;
            String str3 = zzdicVar.zzD;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeId");
            } else {
                str2 = str3;
            }
            this.zza = 1;
            obj = zzdeyVar2.zze(str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) obj;
        if (esimDeviceInfo != null) {
            this.zzb.zzW(esimDeviceInfo);
        }
        return Unit.INSTANCE;
    }
}
