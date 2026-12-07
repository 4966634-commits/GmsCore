package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.setup.datasync.DataSyncManager;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes3.dex */
public final class zzgib implements DataSyncManager {
    public static final zzght zza = new zzght(null);
    private static final zzdbp zzf = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[DataItemSyncResumeManager]");
    private final zzgzz zzb;
    private final zzcpx zzc;
    private final CoroutineDispatcher zzd;
    private final CoroutineScope zze;

    public zzgib(zzgzz setupStateInternal, zzcpx connectionManager, CoroutineDispatcher mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zzb = setupStateInternal;
        this.zzc = connectionManager;
        this.zzd = mainCoroutineDispatcher;
        this.zze = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(final boolean z, Continuation continuation) {
        zzghy zzghyVar;
        Object objZzb;
        if (continuation instanceof zzghy) {
            zzghyVar = (zzghy) continuation;
            int i = zzghyVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzghyVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzghyVar = new zzghy(this, continuation);
            }
        }
        zzghy zzghyVar2 = zzghyVar;
        Object obj = zzghyVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzghyVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzdbp zzdbpVar = zzf;
            zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzghw
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzght zzghtVar = zzgib.zza;
                    boolean z2 = z;
                    StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 34);
                    sb.append("Setting data item sync enabled to ");
                    sb.append(z2);
                    return sb.toString();
                }
            });
            zzgia zzgiaVar = new zzgia(this, z, null);
            zzghyVar2.zza = z;
            zzghyVar2.zzd = 1;
            objZzb = zzcjl.zzb(zzdbpVar, 1000L, 4000L, 2.0d, zzgiaVar, zzghyVar2);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = zzghyVar2.zza;
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
        }
        if (Result.m4803isSuccessimpl(objZzb)) {
            zzf.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzghu
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzght zzghtVar = zzgib.zza;
                    boolean z2 = z;
                    StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 47);
                    sb.append("Data item sync enabled successfully changed to ");
                    sb.append(z2);
                    return sb.toString();
                }
            });
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            zzf.zzg(zzghv.zza);
        }
        return Result.m4803isSuccessimpl(objZzb) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
    }

    @Override // com.google.android.libraries.wear.companion.setup.datasync.DataSyncManager
    public final SingleValueStream<SuccessOrFailure> resumeDataSync() {
        return zzcjo.zza(BuildersKt__Builders_commonKt.async$default(this.zze, null, null, new zzghx(this, null), 3, null), EmptyCoroutineContext.INSTANCE);
    }
}
