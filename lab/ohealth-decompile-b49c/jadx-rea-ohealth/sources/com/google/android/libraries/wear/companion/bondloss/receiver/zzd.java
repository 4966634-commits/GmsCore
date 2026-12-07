package com.google.android.libraries.wear.companion.bondloss.receiver;

import com.google.android.gms.internal.wear_companion.zzhxi;
import com.google.android.libraries.wear.companion.bondloss.BondLossEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ AppProcessBondLossReceiver zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ BondLossEvent zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(AppProcessBondLossReceiver appProcessBondLossReceiver, String str, BondLossEvent bondLossEvent, Continuation continuation) {
        super(2, continuation);
        this.zzb = appProcessBondLossReceiver;
        this.zzc = str;
        this.zzd = bondLossEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzd(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r2.zza(r5, r1, r4) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        com.google.android.libraries.wear.companion.bondloss.zzb zzbVar = null;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zzhxi zzhxiVar = this.zzb.zzc;
        if (zzhxiVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchApiInternal");
            zzhxiVar = null;
        }
        this.zza = 1;
        if (zzhxiVar.zzb(this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        com.google.android.libraries.wear.companion.bondloss.zzb zzbVar2 = this.zzb.zzb;
        if (zzbVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bondLossListenerManager");
        } else {
            zzbVar = zzbVar2;
        }
        String str = this.zzc;
        Intrinsics.checkNotNull(str);
        BondLossEvent bondLossEvent = this.zzd;
        this.zza = 2;
    }
}
