package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgnk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzgnl zzb;
    final /* synthetic */ zzbyb zzc;
    final /* synthetic */ WatchSetupStatus zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgnk(zzgnl zzgnlVar, zzbyb zzbybVar, WatchSetupStatus watchSetupStatus, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgnlVar;
        this.zzc = zzbybVar;
        this.zzd = watchSetupStatus;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgnk(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgnk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzbyb zzbybVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzgnl zzgnlVar = this.zzb;
            if (zzgnlVar.zzy != null && (zzbybVar = this.zzc) != null) {
                WatchSetupStatus watchSetupStatus = this.zzd;
                com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzbVar = zzgnlVar.zzy;
                String strZza = zzbybVar.zza();
                this.zza = 1;
                if (zzbVar.zzd(strZza, watchSetupStatus, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
