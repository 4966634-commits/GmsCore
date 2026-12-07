package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.gms.internal.wear_companion.zzbiy;
import com.google.android.gms.internal.wear_companion.zzhws;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes4.dex */
public final class zzb implements zzhws {
    private final ConnectionClient zza;
    private final MutableSharedFlow zzb;

    public zzb(ConnectionClient connectionClient) {
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        this.zza = connectionClient;
        this.zzb = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzhws
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zza zzaVar;
        Object objZzc;
        if (continuation instanceof zza) {
            zzaVar = (zza) continuation;
            int i = zzaVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzaVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzaVar = new zza(this, continuation);
            }
        }
        Object obj = zzaVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzaVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<ConnectionConfiguration[]> configs = this.zza.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            zzaVar.zzd = 1;
            objZzc = zzbiy.zzc(configs, zzaVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = zzaVar.zza;
            ResultKt.throwOnFailure(obj);
            return obj2;
        }
        ResultKt.throwOnFailure(obj);
        objZzc = ((Result) obj).getZza();
        if (objZzc == null) {
            objZzc = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
            objZzc = ArraysKt.toList((ConnectionConfiguration[]) objZzc);
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
            MutableSharedFlow mutableSharedFlow = this.zzb;
            zzaVar.zza = objZzc;
            zzaVar.zzd = 2;
            if (mutableSharedFlow.emit((List) objZzc, zzaVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return objZzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhws
    public final /* synthetic */ SharedFlow zzb() {
        return this.zzb;
    }
}
