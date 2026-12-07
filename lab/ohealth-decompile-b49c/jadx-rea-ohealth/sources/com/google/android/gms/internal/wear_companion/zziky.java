package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zziky implements zzily {
    private static final zzikp zzd = new zzikp(null);
    private static final long zzg;
    public zzbjj zza;
    public zzbjd zzb;
    public zzbla zzc;
    private final String zze;
    private final String[] zzf;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzg = DurationKt.toDuration(3, DurationUnit.MINUTES);
    }

    public zziky(String nodeId) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zze = nodeId;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzf = zzbnfVar.zza("LicenseFetcher", sb.toString());
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zziky.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
    }

    public static final /* synthetic */ Object zzd(zziky zzikyVar, String str, Continuation continuation) {
        zzbjj zzbjjVar = zzikyVar.zza;
        if (zzbjjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("registerableDataClient");
            zzbjjVar = null;
        }
        return FlowKt.first(zzbjjVar.zze(zzikyVar.zze, str), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzily
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(zzrk zzrkVar, String str, Continuation continuation) {
        zziks zziksVar;
        if (continuation instanceof zziks) {
            zziksVar = (zziks) continuation;
            int i = zziksVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziksVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziksVar = new zziks(this, continuation);
            }
        }
        Object objCoroutineScope = zziksVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziksVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCoroutineScope);
            zzikx zzikxVar = new zzikx(this, str, zzrkVar, null);
            zziksVar.zzc = 1;
            objCoroutineScope = CoroutineScopeKt.coroutineScope(zzikxVar, zziksVar);
            if (objCoroutineScope == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCoroutineScope);
        }
        return ((Result) objCoroutineScope).getZza();
    }
}
