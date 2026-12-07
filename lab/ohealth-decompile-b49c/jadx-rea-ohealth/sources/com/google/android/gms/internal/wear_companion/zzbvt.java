package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.wearable.WearBackupClient;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.accounts.GoogleAccount;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.tfd;
import java.time.Instant;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzbvt implements zzbux {
    private static final zzbvb zzh = new zzbvb(null);
    private static final long zzn;
    public zzbmi zza;
    public WearBackupClient zzb;
    public zzdsw zzc;
    public PackageManager zzd;
    public zzdrl zze;
    public zzcrn zzf;
    public zzbhg zzg;
    private final String zzi;
    private final String[] zzj;
    private zzbva zzk;
    private Job zzl;
    private final MutableStateFlow zzm;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzn = DurationKt.toDuration(5, DurationUnit.MINUTES);
    }

    public zzbvt(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zzi = nodeId;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzj = zzbnfVar.zza("WearRestoreModel", sb.toString());
        this.zzm = StateFlowKt.MutableStateFlow(zzbuv.zza);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzA(zzbvt zzbvtVar, Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        String[] strArr = zzbvtVar.zzj;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("Failed to get hasAvailableBackups", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString(), e);
            }
        }
    }

    private final void zzs(long j) {
        Job job = this.zzl;
        if (job == null) {
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("ListenToFinish job already reset", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        if (!job.isCompleted()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzh().zza()), null, null, new zzbvj(this, j, job, null), 3, null);
            return;
        }
        String[] strArr2 = this.zzj;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str3 : StringsKt.chunked("ListenToFinish job already completed", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzt(long j, Boolean bool) {
        long jZzc;
        Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
        Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            zzdrl zzdrlVar = this.zze;
            if (zzdrlVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureFlags");
                zzdrlVar = null;
            }
            jZzc = zzdrlVar.zzc();
        } else {
            jZzc = zzn;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Use timeout from start: ".concat(String.valueOf(Duration.m6253toStringimpl(jZzc))), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        Instant instantPlusMillis = instantOfEpochMilli.plusMillis(Duration.m6224getInWholeMillisecondsimpl(jZzc));
        Intrinsics.checkNotNullExpressionValue(instantPlusMillis, "plusMillis(...)");
        if (this.zzg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clock");
        }
        Instant start = Instant.now();
        Intrinsics.checkNotNull(start);
        Intrinsics.checkNotNullParameter(instantPlusMillis, "<this>");
        Intrinsics.checkNotNullParameter(start, "start");
        java.time.Duration durationBetween = java.time.Duration.between(start, instantPlusMillis);
        Intrinsics.checkNotNullExpressionValue(durationBetween, "between(...)");
        long jM6242plusLRDsOJo = Duration.m6242plusLRDsOJo(DurationKt.toDuration(durationBetween.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration(durationBetween.getNano(), DurationUnit.NANOSECONDS));
        if (!Duration.m6240isPositiveimpl(jM6242plusLRDsOJo) && Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(instantOfEpochMilli).length() + 35 + String.valueOf(start).length() + 37);
            sb2.append("Detected restore started at ");
            sb2.append(instantOfEpochMilli);
            sb2.append(", now: ");
            sb2.append(start);
            sb2.append(". Estimate restore already completed.");
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.i(strArr[0], sb3.toString());
            }
        }
        return jM6242plusLRDsOJo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzu(String str, Continuation continuation) {
        zzbvl zzbvlVar;
        Object objZzc;
        if (continuation instanceof zzbvl) {
            zzbvlVar = (zzbvl) continuation;
            int i = zzbvlVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbvlVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbvlVar = new zzbvl(this, continuation);
            }
        }
        Object obj = zzbvlVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbvlVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!zzcpw.zza(zzj(), 244912000L)) {
                String[] strArr = this.zzj;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str2 : StringsKt.chunked("GMS version too low to query Restore ongoing status", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(str2);
                        Log.w(strArr[0], sb.toString());
                    }
                }
                return null;
            }
            nkm<Boolean> nkmVarIsRestoreOngoing = zzi().isRestoreOngoing(str);
            Intrinsics.checkNotNullExpressionValue(nkmVarIsRestoreOngoing, "isRestoreOngoing(...)");
            zzbvlVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarIsRestoreOngoing, zzbvlVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            String[] strArr2 = this.zzj;
            Exception exc = (Exception) objM4798errorOrNullimpl;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str4 : StringsKt.chunked("Failed to query Restore ongoing status from GMS", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.e(strArr2[0], sb2.toString(), exc);
                }
            }
            return null;
        }
        Boolean bool = (Boolean) objZzc;
        String[] strArr3 = this.zzj;
        if (Log.isLoggable(strArr3[0], 4)) {
            int length = (4063 - strArr3[1].length()) - strArr3[0].length();
            new StringBuilder(String.valueOf(bool).length() + 43);
            for (String str6 : StringsKt.chunked("Received Restore status form GMS, ongoing: ".concat(String.valueOf(bool)), length)) {
                String str7 = strArr3[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb3.append(str7);
                sb3.append(" ");
                sb3.append(str6);
                Log.i(strArr3[0], sb3.toString());
            }
        }
        return bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzv() {
        MutableStateFlow mutableStateFlow = this.zzm;
        Object value = mutableStateFlow.getValue();
        zzbuv zzbuvVar = zzbuv.zze;
        if (value != zzbuvVar) {
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Force status to be FINISHED", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            mutableStateFlow.setValue(zzbuvVar);
        }
        String[] strArr2 = this.zzj;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str3 : StringsKt.chunked("Cancel ListenToFinish job", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        Job job = this.zzl;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzl = null;
    }

    private final Object zzw(String str, boolean z, boolean z2, Continuation continuation) {
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            Object value = this.zzm.getValue();
            StringBuilder sb = new StringBuilder(String.valueOf(value).length() + 36 + String.valueOf(str).length() + 23 + String.valueOf(z).length() + 22);
            sb.append("startSession: status: ");
            sb.append(value);
            sb.append(", accountName=");
            sb.append(str);
            sb.append(", watchConnectedToWifi=");
            sb.append(z);
            sb.append(", requireCharging=true");
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.d(strArr[0], sb2.toString());
            }
        }
        zzx();
        return zzy(str, z, true, continuation);
    }

    private final void zzx() {
        if (this.zzl == null) {
            zzcrn zzcrnVar = this.zzf;
            if (zzcrnVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restoreListenerManager");
                zzcrnVar = null;
            }
            this.zzl = FlowKt.launchIn(FlowKt.onEach(new zzbvr(zzcrnVar.zza(this.zzi), this), new zzbvs(this, null)), CoroutineScopeKt.CoroutineScope(zzh().zza()));
            return;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("Already scheduled listen to finish job", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    private final Object zzy(String str, boolean z, boolean z2, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        zzdsw zzdswVar = this.zzc;
        if (zzdswVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invisibleActivityProvider");
            zzdswVar = null;
        }
        zzdswVar.zza(new zzbvn(this, cancellableContinuationImpl, str, z, true));
        cancellableContinuationImpl.invokeOnCancellation(zzbvo.zza);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzz(zzbvt zzbvtVar, Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        String[] strArr = zzbvtVar.zzj;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("Restore supported query failed.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString(), e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbux
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zzbvk zzbvkVar;
        Object objZzc;
        if (continuation instanceof zzbvk) {
            zzbvkVar = (zzbvk) continuation;
            int i = zzbvkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbvkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbvkVar = new zzbvk(this, continuation);
            }
        }
        Object obj = zzbvkVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbvkVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!zzcpw.zza(zzj(), 230512000L)) {
                String[] strArr = this.zzj;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str : StringsKt.chunked("GMS version too low, isRestoreEnabled=false", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.w(strArr[0], sb.toString());
                    }
                }
                return Boxing.boxBoolean(false);
            }
            nkm<Boolean> nkmVarD = zzi().isRestoreSupported().d(new tfd() { // from class: com.google.android.gms.internal.wear_companion.zzbvd
                @Override // com.oplus.aiunit.vision.tfd
                public final /* synthetic */ void onFailure(Exception exc) {
                    zzbvt.zzz(this.zza, exc);
                }
            });
            Intrinsics.checkNotNullExpressionValue(nkmVarD, "addOnFailureListener(...)");
            zzbvkVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarD, zzbvkVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        if (true == (objZzc instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZzc = null;
        }
        Boolean bool = (Boolean) objZzc;
        return bool != null ? Boxing.boxBoolean(bool.booleanValue()) : Boxing.boxBoolean(false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbux
    public final Object zzb(String str, boolean z, boolean z2, Continuation continuation) {
        this.zzm.setValue(zzbuv.zzb);
        return zzw(str, z, true, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbux
    public final Object zzc(String str, boolean z, boolean z2, Continuation continuation) {
        MutableStateFlow mutableStateFlow = this.zzm;
        if (mutableStateFlow.getValue() != zzbuv.zzc) {
            throw new IllegalStateException("There is no paused restore session to resume");
        }
        mutableStateFlow.setValue(zzbuv.zzd);
        return zzw(str, z, true, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f6, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r14 != null ? r14.zzb() : null, r13) == false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbux
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(String str, Continuation continuation) {
        zzbvg zzbvgVar;
        Object obj;
        zzbvt zzbvtVar;
        if (continuation instanceof zzbvg) {
            zzbvgVar = (zzbvg) continuation;
            int i = zzbvgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbvgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbvgVar = new zzbvg(this, continuation);
            }
        }
        Object obj2 = zzbvgVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbvgVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                String str2 = this.zzi;
                String string = new GoogleAccount(str, "UNSET").toString();
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 47 + string.length());
                sb.append("fetchHasAvailableBackups, nodeId=");
                sb.append(str2);
                sb.append(", accountName=");
                sb.append(string);
                for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArr[0], sb2.toString());
                }
            }
            zzbva zzbvaVar = this.zzk;
            String strZza = zzbvaVar != null ? zzbvaVar.zza() : null;
            String str5 = this.zzi;
            if (Intrinsics.areEqual(strZza, str5)) {
                zzbva zzbvaVar2 = this.zzk;
            }
            nkm<Boolean> nkmVarD = zzi().hasAvailableBackups(str5, str).d(new tfd() { // from class: com.google.android.gms.internal.wear_companion.zzbvc
                @Override // com.oplus.aiunit.vision.tfd
                public final /* synthetic */ void onFailure(Exception exc) {
                    zzbvt.zzA(this.zza, exc);
                }
            });
            Intrinsics.checkNotNullExpressionValue(nkmVarD, "addOnFailureListener(...)");
            zzbvgVar.zzd = str;
            zzbvgVar.zze = this;
            zzbvgVar.zzc = 1;
            Object objZzc = zzbiy.zzc(nkmVarD, zzbvgVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objZzc;
            zzbvtVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbvt zzbvtVar2 = zzbvgVar.zze;
            String str6 = zzbvgVar.zzd;
            ResultKt.throwOnFailure(obj2);
            Object zza = ((Result) obj2).getZza();
            zzbvtVar = zzbvtVar2;
            str = str6;
            obj = zza;
        }
        if (true == (obj instanceof com.google.android.libraries.wear.common.result.zza)) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        zzbvtVar.zzk = bool != null ? new zzbva(this.zzi, str, bool.booleanValue()) : null;
        zzbva zzbvaVar3 = this.zzk;
        if (zzbvaVar3 != null) {
            return Boxing.boxBoolean(zzbvaVar3.zzc());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbux
    public final void zze(long j) {
        if (j > 0) {
            this.zzm.setValue(zzbuv.zzb);
            zzx();
            zzs(j);
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 54);
            sb.append("Meaningless start time for estimating finish timeout: ");
            sb.append(j);
            throw new IllegalStateException(sb.toString());
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbux
    public final /* synthetic */ StateFlow zzf() {
        return this.zzm;
    }

    public final String[] zzg() {
        return this.zzj;
    }

    public final zzbmi zzh() {
        zzbmi zzbmiVar = this.zza;
        if (zzbmiVar != null) {
            return zzbmiVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
        return null;
    }

    public final WearBackupClient zzi() {
        WearBackupClient wearBackupClient = this.zzb;
        if (wearBackupClient != null) {
            return wearBackupClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wearBackupClient");
        return null;
    }

    public final PackageManager zzj() {
        PackageManager packageManager = this.zzd;
        if (packageManager != null) {
            return packageManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("packageManager");
        return null;
    }

    public final MutableStateFlow zzk() {
        return this.zzm;
    }

    public final void zzl() {
        zzdss zzdssVar;
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("initialize", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzbvt.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
    }
}
