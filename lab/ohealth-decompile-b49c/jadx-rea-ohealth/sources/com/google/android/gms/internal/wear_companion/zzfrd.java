package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.OpenForTesting;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.phoneswitching.EnablePhoneSwitchingError;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingAvailability;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingDataSyncError;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingStatus;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@OpenForTesting
/* loaded from: classes3.dex */
public final class zzfrd implements zzfre {
    private static final long zzA;
    public static final zzfpx zza = new zzfpx(null);
    private static final long zzz;
    public com.google.android.libraries.wear.companion.accounts.internal.zzd zzb;
    public zzbmi zzc;
    public zzbib zzd;
    public zzbla zze;
    public zzbkz zzf;
    public zzcpx zzg;
    public WatchApi zzh;
    public zzcta zzi;
    public zzbpj zzj;
    public zzcyr zzk;
    public zziiv zzl;
    public zzijd zzm;
    public com.google.android.libraries.wear.companion.watchfaces.database.zza zzn;
    public zzdrl zzo;
    private final String zzp;
    private final String[] zzq;
    private Job zzr;
    private Job zzs;
    private final zzboq zzt;
    private final zzbpg zzu;
    private final Lazy zzv;
    private zzahf zzw;
    private final ValueStream zzx;
    private final ValueStream zzy;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        zzz = DurationKt.toDuration(90, durationUnit);
        zzA = DurationKt.toDuration(1, durationUnit);
    }

    public zzfrd(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zzp = nodeId;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzq = zzbnfVar.zza("PhoneSwitchingModel", sb.toString());
        zzboq zzboqVar = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfpy
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzfrd.zzu(this.zza);
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfpz
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzfrd.zzv(this.zza);
            }
        }, null);
        this.zzt = zzboqVar;
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzu = zzbpgVar;
        this.zzv = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfqb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzbmi zzbmiVar = this.zza.zzc;
                if (zzbmiVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
                    zzbmiVar = null;
                }
                return CoroutineScopeKt.CoroutineScope(zzbmiVar.zza());
            }
        });
        this.zzx = zzboqVar.zzc();
        this.zzy = zzbpgVar.zzc();
    }

    private final void zzA(zzahf zzahfVar) {
        if (zzahfVar != null) {
            int i = zzfqe.zzb[zzahfVar.ordinal()];
            if (i == 1) {
                zzbpj.zzb(zzf(), zzcol.zzo, null, 0L, 6, null);
                return;
            }
            if (i == 3) {
                zzbpj.zzb(zzf(), zzcol.zzr, null, 0L, 6, null);
                return;
            }
            if (i == 4) {
                zzbpj.zzb(zzf(), zzcol.zzt, null, 0L, 6, null);
                return;
            }
            if (i == 5) {
                zzbpj.zzb(zzf(), zzcol.zzu, null, 0L, 6, null);
                return;
            } else if (i == 6) {
                zzbpj.zzb(zzf(), zzcol.zzv, null, 0L, 6, null);
                return;
            } else if (i == 7) {
                zzbpj.zzb(zzf(), zzcol.zzs, null, 0L, 6, null);
                return;
            }
        }
        String[] strArr = this.zzq;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(zzahfVar).length() + 29);
            Objects.toString(zzahfVar);
            for (String str : StringsKt.chunked("Logging no event for status: ".concat(String.valueOf(zzahfVar)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
    }

    private final Object zzB(Continuation continuation) {
        zzbpg zzbpgVar = this.zzu;
        zzbpgVar.zzb(PhoneSwitchingStatus.STARTED);
        WatchApi watchApi = this.zzh;
        if (watchApi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchApi");
            watchApi = null;
        }
        Watch watchByPeerId = watchApi.getWatchByPeerId(this.zzp);
        if (watchByPeerId != null && watchByPeerId.getMacAddress().isPresent()) {
            String str = watchByPeerId.getMacAddress().get();
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            BuildersKt__Builders_commonKt.launch$default(zzx(), null, null, new zzfqp(this, str, null), 3, null);
            return Unit.INSTANCE;
        }
        String[] strArr = this.zzq;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str2 : StringsKt.chunked("Could not register listener for address; watch is null or has no MAC address", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.w(strArr[0], sb.toString());
            }
        }
        zzbpgVar.zzb(PhoneSwitchingStatus.ABORTED);
        return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.UNKNOWN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzC(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        zzfqg zzfqgVar = new zzfqg(this, cancellableContinuationImpl);
        zzbkz zzbkzVarZzc = zzc();
        String strZza = zzahh.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVarZzc.zza(strZza, zzfqgVar);
        cancellableContinuationImpl.invokeOnCancellation(new zzfqf(this, zzfqgVar));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    private final Job zzD() {
        String[] strArr = this.zzq;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Capability Listener: start listening to capability callback flow", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        return FlowKt.launchIn(FlowKt.flowCombine(FlowKt.callbackFlow(new zzfqv(this, null)), zza().zzc().map(zzfqa.zza).toFlow(), new zzfrc(this, null)), zzx());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        if (r13 != r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0157, code lost:
    
        if (r12.zzh(r5) == r0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0120 A[PHI: r13
  0x0120: PHI (r13v16 java.lang.Object) = (r13v10 java.lang.Object), (r13v1 java.lang.Object) binds: [B:35:0x011e, B:16:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0144 A[PHI: r13
  0x0144: PHI (r13v23 java.lang.Object) = (r13v22 java.lang.Object), (r13v1 java.lang.Object) binds: [B:41:0x0142, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzE(Continuation continuation) {
        zzfra zzfraVar;
        if (continuation instanceof zzfra) {
            zzfraVar = (zzfra) continuation;
            int i = zzfraVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfraVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzfraVar = new zzfra(this, continuation);
            }
        }
        zzfra zzfraVar2 = zzfraVar;
        Object objZzd = zzfraVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (zzfraVar2.zzc) {
            case 0:
                ResultKt.throwOnFailure(objZzd);
                zzw();
                zziiv zziivVarZzg = zzg();
                String str = this.zzp;
                zzfraVar2.zzc = 1;
                objZzd = zziivVarZzg.zzd(str, zzfraVar2);
                if (objZzd != coroutine_suspended) {
                    if (((Map) objZzd).isEmpty()) {
                        zziiv zziivVarZzg2 = zzg();
                        String str2 = this.zzp;
                        zzfraVar2.zzc = 2;
                        objZzd = zziiv.zzm(zziivVarZzg2, str2, null, null, zzfraVar2, 6, null);
                        break;
                    } else {
                        zzijd zzijdVarZzh = zzh();
                        String str3 = this.zzp;
                        zzfraVar2.zzc = 3;
                        objZzd = zzijdVarZzh.zzb(str3, zzfraVar2);
                        if (objZzd != coroutine_suspended) {
                            if (((Boolean) objZzd).booleanValue()) {
                                zzijd zzijdVarZzh2 = zzh();
                                String str4 = this.zzp;
                                zzfraVar2.zzc = 4;
                                if (zzijdVarZzh2.zzc(str4, null, zzfraVar2) != coroutine_suspended) {
                                }
                            }
                            com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVarZzi = zzi();
                            zzfraVar2.zzc = 5;
                            objZzd = zzaVarZzi.zzf(zzfraVar2);
                            if (objZzd != coroutine_suspended) {
                                if (((Boolean) objZzd).booleanValue()) {
                                    com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVarZzi2 = zzi();
                                    zzfraVar2.zzc = 6;
                                    break;
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(objZzd);
                if (((Map) objZzd).isEmpty()) {
                }
                return coroutine_suspended;
            case 2:
                ResultKt.throwOnFailure(objZzd);
                String[] strArr = this.zzq;
                SuccessOrFailure successOrFailure = (SuccessOrFailure) objZzd;
                String str5 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    String str6 = this.zzp;
                    StringBuilder sb = new StringBuilder(String.valueOf(str6).length() + 49 + String.valueOf(successOrFailure).length());
                    sb.append("deletePhotosResult on terminate association for ");
                    sb.append(str6);
                    sb.append(zzfjs.zzaO);
                    sb.append(successOrFailure);
                    for (String str7 : StringsKt.chunked(sb.toString(), length)) {
                        String str8 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb2.append(str8);
                        sb2.append(" ");
                        sb2.append(str7);
                        Log.d(strArr[0], sb2.toString());
                    }
                }
                zzijd zzijdVarZzh3 = zzh();
                String str32 = this.zzp;
                zzfraVar2.zzc = 3;
                objZzd = zzijdVarZzh3.zzb(str32, zzfraVar2);
                if (objZzd != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                ResultKt.throwOnFailure(objZzd);
                if (((Boolean) objZzd).booleanValue()) {
                }
                com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVarZzi3 = zzi();
                zzfraVar2.zzc = 5;
                objZzd = zzaVarZzi3.zzf(zzfraVar2);
                if (objZzd != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                ResultKt.throwOnFailure(objZzd);
                com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVarZzi32 = zzi();
                zzfraVar2.zzc = 5;
                objZzd = zzaVarZzi32.zzf(zzfraVar2);
                if (objZzd != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 5:
                ResultKt.throwOnFailure(objZzd);
                if (((Boolean) objZzd).booleanValue()) {
                }
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(objZzd);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzl(zzfrd zzfrdVar, boolean z, Continuation continuation) {
        zzfqq zzfqqVar;
        Flow flow;
        Object objM6363withTimeoutOrNullKLykuaI;
        PhoneSwitchingAvailability phoneSwitchingAvailability;
        zzfrd zzfrdVar2;
        boolean z2;
        int i;
        zzfrd zzfrdVar3 = zzfrdVar;
        boolean z3 = z;
        if (continuation instanceof zzfqq) {
            zzfqqVar = (zzfqq) continuation;
            int i2 = zzfqqVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzfqqVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzfqqVar = new zzfqq(zzfrdVar3, continuation);
            }
        }
        Object objFirst = zzfqqVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzfqqVar.zze;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objFirst);
            if (z3) {
                zzbpj.zzb(zzfrdVar3.zzf(), zzcol.zzd, null, 0L, 6, null);
            } else {
                zzbpj.zzb(zzfrdVar3.zzf(), zzcol.zzc, null, 0L, 6, null);
            }
            flow = zzfrdVar3.zzx.toFlow();
            long j = zzA;
            zzfqs zzfqsVar = new zzfqs(flow, null);
            zzfqqVar.zzf = zzfrdVar3;
            zzfqqVar.zza = flow;
            zzfqqVar.zzb = z3;
            zzfqqVar.zze = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzfqsVar, zzfqqVar);
            if (objM6363withTimeoutOrNullKLykuaI != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objFirst);
                return ((Result) objFirst).getZza();
            }
            z2 = zzfqqVar.zzb;
            zzfrdVar2 = zzfqqVar.zzf;
            ResultKt.throwOnFailure(objFirst);
            phoneSwitchingAvailability = (PhoneSwitchingAvailability) objFirst;
            zzfrd zzfrdVar4 = zzfrdVar2;
            z3 = z2;
            zzfrdVar3 = zzfrdVar4;
            i = zzfqe.zza[phoneSwitchingAvailability.ordinal()];
            if (i == 1) {
                zzfqqVar.zzf = null;
                zzfqqVar.zza = null;
                zzfqqVar.zze = 3;
                Object objZzy = zzfrdVar3.zzy(z3, zzfqqVar);
                return objZzy == coroutine_suspended ? coroutine_suspended : objZzy;
            }
            if (i == 2) {
                String[] strArr = zzfrdVar3.zzq;
                String str = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    for (String str2 : StringsKt.chunked("Cannot enable phone switching - NO_GOOGLE_ACCOUNT", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(str2);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.NO_GOOGLE_ACCOUNT);
            }
            String[] strArr2 = zzfrdVar3.zzq;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                new StringBuilder(String.valueOf(phoneSwitchingAvailability).length() + 32);
                phoneSwitchingAvailability.toString();
                for (String str5 : StringsKt.chunked("Cannot enable phone switching - ".concat(String.valueOf(phoneSwitchingAvailability)), length)) {
                    String str6 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb2.append(str6);
                    sb2.append(" ");
                    sb2.append(str5);
                    Log.d(strArr2[0], sb2.toString());
                }
            }
            return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.UNAVAILABLE);
        }
        boolean z4 = zzfqqVar.zzb;
        Flow flow2 = (Flow) zzfqqVar.zza;
        zzfrd zzfrdVar5 = zzfqqVar.zzf;
        ResultKt.throwOnFailure(objFirst);
        z3 = z4;
        zzfrdVar3 = zzfrdVar5;
        objM6363withTimeoutOrNullKLykuaI = objFirst;
        flow = flow2;
        phoneSwitchingAvailability = (PhoneSwitchingAvailability) objM6363withTimeoutOrNullKLykuaI;
        if (phoneSwitchingAvailability == null) {
            zzfqqVar.zzf = zzfrdVar3;
            zzfqqVar.zza = null;
            zzfqqVar.zzb = z3;
            zzfqqVar.zze = 2;
            objFirst = FlowKt.first(flow, zzfqqVar);
            if (objFirst != coroutine_suspended) {
                boolean z5 = z3;
                zzfrdVar2 = zzfrdVar3;
                z2 = z5;
                phoneSwitchingAvailability = (PhoneSwitchingAvailability) objFirst;
                zzfrd zzfrdVar42 = zzfrdVar2;
                z3 = z2;
                zzfrdVar3 = zzfrdVar42;
                i = zzfqe.zza[phoneSwitchingAvailability.ordinal()];
                if (i == 1) {
                }
            }
        } else {
            i = zzfqe.zza[phoneSwitchingAvailability.ordinal()];
            if (i == 1) {
            }
        }
    }

    public static /* synthetic */ Unit zzu(zzfrd zzfrdVar) {
        zzfrdVar.zzr = zzfrdVar.zzD();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzv(zzfrd zzfrdVar) {
        Job job = zzfrdVar.zzr;
        if (job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availabilityJob");
            job = null;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private final CoroutineScope zzx() {
        return (CoroutineScope) this.zzv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzy(boolean z, Continuation continuation) {
        zzfrb zzfrbVar;
        zzbla zzblaVar;
        if (continuation instanceof zzfrb) {
            zzfrbVar = (zzfrb) continuation;
            int i = zzfrbVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfrbVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzfrbVar = new zzfrb(this, continuation);
            }
        }
        zzfrb zzfrbVar2 = zzfrbVar;
        Object objZzd = zzfrbVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfrbVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            zzbla zzblaVar2 = this.zze;
            if (zzblaVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageClientSender");
                zzblaVar = null;
            } else {
                zzblaVar = zzblaVar2;
            }
            String str = this.zzp;
            String strZza = zzagy.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzaha zzahaVarZza = zzahb.zza();
            zzahaVarZza.zza(z);
            byte[] bArrZzah = ((zzahb) zzahaVarZza.zzR()).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzfrbVar2.zza = z;
            zzfrbVar2.zzd = 1;
            objZzd = zzbla.zzd(zzblaVar, str, strZza, bArrZzah, null, zzfrbVar2, 8, null);
            if (objZzd != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objZzd);
                return ((Result) objZzd).getZza();
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzd);
            return ((Result) objZzd).getZza();
        }
        z = zzfrbVar2.zza;
        ResultKt.throwOnFailure(objZzd);
        byte[] bArr = (byte[]) objZzd;
        zzahg zzahgVarZzb = bArr != null ? zzahg.zzb(bArr) : null;
        zzA(zzahgVarZzb != null ? zzahgVarZzb.zza() : null);
        zzahf zzahfVarZza = zzahgVarZzb != null ? zzahgVarZzb.zza() : null;
        if (zzahfVarZza != null) {
            int i3 = zzfqe.zzb[zzahfVarZza.ordinal()];
            if (i3 == 1) {
                if (z) {
                    String[] strArr = this.zzq;
                    if (Log.isLoggable(strArr[0], 6)) {
                        for (String str2 : StringsKt.chunked("User confirmation was required but never requested.", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str3 = strArr[1];
                            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                            sb.append(str3);
                            sb.append(" ");
                            sb.append(str2);
                            Log.e(strArr[0], sb.toString());
                        }
                    }
                    return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.UNKNOWN);
                }
                zzfrbVar2.zzd = 2;
                Object objZzB = zzB(zzfrbVar2);
                if (objZzB != coroutine_suspended) {
                    return objZzB;
                }
            } else if (i3 == 2) {
                zzfrbVar2.zzd = 3;
                Object objZzz = zzz(zzfrbVar2);
                if (objZzz != coroutine_suspended) {
                    return objZzz;
                }
            } else {
                if (i3 == 3) {
                    return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.LOW_BATTERY);
                }
                if (i3 == 4) {
                    return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.WATCH_LOCKED);
                }
                if (i3 == 5) {
                    return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.WATCH_FRP_LOCKED);
                }
            }
            return coroutine_suspended;
        }
        return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.UNKNOWN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzz(Continuation continuation) {
        zzfqh zzfqhVar;
        zzfrd zzfrdVar;
        int i;
        if (continuation instanceof zzfqh) {
            zzfqhVar = (zzfqh) continuation;
            int i2 = zzfqhVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzfqhVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzfqhVar = new zzfqh(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzfqhVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzfqhVar.zzc;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            String[] strArr = this.zzq;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("PENDING received, waiting for user confirmation from watch.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            long j = zzz;
            zzfqi zzfqiVar = new zzfqi(this, null);
            zzfqhVar.zzd = this;
            zzfqhVar.zzc = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzfqiVar, zzfqhVar);
            if (objM6363withTimeoutOrNullKLykuaI != coroutine_suspended) {
                zzfrdVar = this;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            return ((Result) objM6363withTimeoutOrNullKLykuaI).getZza();
        }
        zzfrdVar = zzfqhVar.zzd;
        ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
        zzfrdVar.zzw = (zzahf) objM6363withTimeoutOrNullKLykuaI;
        String[] strArr2 = this.zzq;
        if (Log.isLoggable(strArr2[0], 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            zzahf zzahfVar = this.zzw;
            new StringBuilder(String.valueOf(zzahfVar).length() + 17);
            Objects.toString(zzahfVar);
            for (String str3 : StringsKt.chunked("userConfirmation=".concat(String.valueOf(zzahfVar)), length)) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        zzA(this.zzw);
        zzahf zzahfVar2 = this.zzw;
        if (zzahfVar2 == null || (i = zzfqe.zzb[zzahfVar2.ordinal()]) == -1) {
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str5 : StringsKt.chunked("Waiting for watch transfer response timed out.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str6 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.w(strArr2[0], sb3.toString());
                }
            }
            return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.UNKNOWN);
        }
        if (i == 1) {
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str7 : StringsKt.chunked("User accepted watch transfer", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str8 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb4.append(str8);
                    sb4.append(" ");
                    sb4.append(str7);
                    Log.i(strArr2[0], sb4.toString());
                }
            }
            zzfqhVar.zzd = null;
            zzfqhVar.zzc = 2;
            Object objZzB = zzB(zzfqhVar);
            return objZzB == coroutine_suspended ? coroutine_suspended : objZzB;
        }
        if (i == 3) {
            return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.LOW_BATTERY);
        }
        if (i == 4) {
            return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.WATCH_LOCKED);
        }
        if (i == 5) {
            return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.WATCH_FRP_LOCKED);
        }
        if (i != 6) {
            return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.UNKNOWN);
        }
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str9 : StringsKt.chunked("User declined to transfer watch", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str10 = strArr2[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                sb5.append(str10);
                sb5.append(" ");
                sb5.append(str9);
                Log.i(strArr2[0], sb5.toString());
            }
        }
        return Result.INSTANCE.createFailure(EnablePhoneSwitchingError.UNKNOWN);
    }

    @Override // com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingModel
    public final SingleValueStream<Result<Unit, PhoneSwitchingDataSyncError>> awaitDataSyncComplete(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        zzw();
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(zzx(), null, null, new zzfqj(this, nodeId, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingModel
    public final SingleValueStream<Result<Unit, EnablePhoneSwitchingError>> enable() {
        Job job = this.zzs;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(zzx(), null, null, new zzfqk(this, null), 3, null);
        this.zzs = deferredAsync$default;
        return zzcjo.zza(deferredAsync$default, EmptyCoroutineContext.INSTANCE);
    }

    @Override // com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingModel
    public final ValueStream<PhoneSwitchingAvailability> getPhoneSwitchingAvailability() {
        return this.zzx;
    }

    @Override // com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingModel
    public final ValueStream<PhoneSwitchingStatus> getPhoneSwitchingStatus() {
        return this.zzy;
    }

    public final com.google.android.libraries.wear.companion.accounts.internal.zzd zza() {
        com.google.android.libraries.wear.companion.accounts.internal.zzd zzdVar = this.zzb;
        if (zzdVar != null) {
            return zzdVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("getAccountsController");
        return null;
    }

    public final zzbib zzb() {
        zzbib zzbibVar = this.zzd;
        if (zzbibVar != null) {
            return zzbibVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("capabilityManager");
        return null;
    }

    public final zzbkz zzc() {
        zzbkz zzbkzVar = this.zzf;
        if (zzbkzVar != null) {
            return zzbkzVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageClientReceiver");
        return null;
    }

    public final zzcpx zzd() {
        zzcpx zzcpxVar = this.zzg;
        if (zzcpxVar != null) {
            return zzcpxVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
        return null;
    }

    public final zzcta zze() {
        zzcta zzctaVar = this.zzi;
        if (zzctaVar != null) {
            return zzctaVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("companionDeviceManagerWrapper");
        return null;
    }

    public final zzbpj zzf() {
        zzbpj zzbpjVar = this.zzj;
        if (zzbpjVar != null) {
            return zzbpjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventLogger");
        return null;
    }

    public final zziiv zzg() {
        zziiv zziivVar = this.zzl;
        if (zziivVar != null) {
            return zziivVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("watchFacesPhotosStorageManager");
        return null;
    }

    public final zzijd zzh() {
        zzijd zzijdVar = this.zzm;
        if (zzijdVar != null) {
            return zzijdVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoSyncManager");
        return null;
    }

    public final com.google.android.libraries.wear.companion.watchfaces.database.zza zzi() {
        com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar = this.zzn;
        if (zzaVar != null) {
            return zzaVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("styleSchemaDao");
        return null;
    }

    public final void zzj() {
        zzdss zzdssVar;
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzfrd.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        zza().zzd(this.zzp);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfre
    public final Object zzk(boolean z, Continuation continuation) {
        return zzl(this, z, continuation);
    }

    public final zzdrl zzw() {
        zzdrl zzdrlVar = this.zzo;
        if (zzdrlVar != null) {
            return zzdrlVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureFlags");
        return null;
    }
}
