package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.wificonnection.common.ConnectedWifiSyncingState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes3.dex */
final class zzinj extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzink zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzinj(zzink zzinkVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzinkVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzinj(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzinj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006d, code lost:
    
        if (r8.emit(r1, r7) != r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009c, code lost:
    
        if (r8.emit(r1, r7) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[PHI: r8
  0x004a: PHI (r8v8 java.lang.Object) = (r8v7 java.lang.Object), (r8v0 java.lang.Object) binds: [B:13:0x0048, B:6:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzink zzinkVar = this.zzb;
            zzinkVar.zze.zzg(zzini.zza);
            MutableStateFlow mutableStateFlowZzC = zzinkVar.zza.zzC();
            ConnectedWifiSyncingState connectedWifiSyncingState = ConnectedWifiSyncingState.IN_PROGRESS;
            this.zza = 1;
            if (mutableStateFlowZzC.emit(connectedWifiSyncingState, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            if (i == 2) {
                if (((SuccessOrFailure) obj).isSuccess()) {
                    zzink zzinkVar2 = this.zzb;
                    zzinkVar2.zze.zzg(zzinh.zza);
                    MutableStateFlow mutableStateFlowZzC2 = zzinkVar2.zza.zzC();
                    ConnectedWifiSyncingState connectedWifiSyncingState2 = ConnectedWifiSyncingState.SUCCESS;
                    this.zza = 3;
                } else {
                    zzink zzinkVar3 = this.zzb;
                    zzinkVar3.zze.zze(zzing.zza);
                    MutableStateFlow mutableStateFlowZzC3 = zzinkVar3.zza.zzC();
                    ConnectedWifiSyncingState connectedWifiSyncingState3 = ConnectedWifiSyncingState.FAILURE;
                    this.zza = 4;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                zzbpj.zzb(this.zzb.zzd, zzcon.zzb, null, 0L, 6, null);
            } else {
                zzbpj.zzb(this.zzb.zzd, zzcon.zza, null, 0L, 6, null);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        zzink zzinkVar4 = this.zzb;
        String str = this.zzc;
        zzimx zzimxVar = zzinkVar4.zzb;
        this.zza = 2;
        obj = zzimxVar.zza(str, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
    }
}
