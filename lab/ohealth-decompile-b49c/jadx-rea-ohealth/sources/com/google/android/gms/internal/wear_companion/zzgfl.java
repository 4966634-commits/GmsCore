package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ShareKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* loaded from: classes3.dex */
public final class zzgfl implements zzget {
    public static final zzgfc zza = new zzgfc(null);
    private static final String zzg = zzbni.zza.zza(zzgfl.class);
    private final zzbjd zzb;
    private final zzbjj zzc;
    private final SharedFlow zzd;
    private final Flow zze;
    private final Flow zzf;

    public zzgfl(zzbjd dataClientReader, zzbjj liveListenerDataClient, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(liveListenerDataClient, "liveListenerDataClient");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zzb = dataClientReader;
        this.zzc = liveListenerDataClient;
        this.zzd = FlowKt__ShareKt.shareIn$default(FlowKt.callbackFlow(new zzgff(this, null)), CoroutineScopeKt.CoroutineScope(dispatcher), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), 0, 4, null);
        this.zze = FlowKt.flow(new zzgfj(this, null));
        this.zzf = FlowKt.flow(new zzgfk(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(Continuation continuation) {
        zzgfg zzgfgVar;
        if (continuation instanceof zzgfg) {
            zzgfgVar = (zzgfg) continuation;
            int i = zzgfgVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgfgVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzgfgVar = new zzgfg(this, continuation);
            }
        }
        Object objZzb = zzgfgVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgfgVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            zzbjd zzbjdVar = this.zzb;
            zzgfgVar.zzd = 1;
            objZzb = zzbjdVar.zzb("/NotificationTimeTracker/", zzgfgVar);
            if (objZzb != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list = (List) zzgfgVar.zza;
            ResultKt.throwOnFailure(objZzb);
            return list;
        }
        ResultKt.throwOnFailure(objZzb);
        ArrayList arrayList = new ArrayList();
        zzgfh zzgfhVar = new zzgfh(arrayList, null);
        zzgfgVar.zza = arrayList;
        zzgfgVar.zzd = 2;
        return ((zzbja) objZzb).zzc(zzgfhVar, zzgfgVar) == coroutine_suspended ? coroutine_suspended : arrayList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzget
    public final Flow zza() {
        return this.zzf;
    }
}
