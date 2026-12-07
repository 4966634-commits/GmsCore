package com.google.android.gms.internal.wear_companion;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.gmscheckin.GmsCheckInSetupStep;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
public final class zzhcx extends GmsCheckInSetupStep {
    public static final zzhbi zza = new zzhbi(null);
    private static final zzdbp zzs = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[GMSCheckInSetupStep]");
    private final CoroutineDispatcher zzb;
    private final zzgzz zzc;
    private final zzbla zzd;
    private final zzbkz zze;
    private final zzgnx zzf;
    private StepCompletionProvider zzg;
    private String zzh;
    private final CoroutineScope zzi;
    private final zzbpg zzj;
    private final Object zzk;
    private boolean zzl;
    private boolean zzm;
    private int zzn;
    private final AtomicBoolean zzo;
    private Job zzp;
    private final ValueStream zzq;
    private final Lazy zzr;
    private final zzdrl zzt;

    public zzhcx(CoroutineDispatcher mainDispatcher, zzgzz setupState, zzbla messageClientSender, zzbkz messageClientReceiver, zzgnx zzgnxVar, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzb = mainDispatcher;
        this.zzc = setupState;
        this.zzd = messageClientSender;
        this.zze = messageClientReceiver;
        this.zzf = zzgnxVar;
        this.zzt = featureFlags;
        this.zzi = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        zzbpg zzbpgVar = new zzbpg(GmsCheckInSetupStep.Status.NotStarted.INSTANCE);
        this.zzj = zzbpgVar;
        this.zzk = new Object();
        this.zzo = new AtomicBoolean();
        this.zzq = zzbpgVar.zzc();
        this.zzr = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhbv
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzhcx.zzk(this.zza);
            }
        });
    }

    public static /* synthetic */ zzhcr zzk(final zzhcx zzhcxVar) {
        String str = zzhcxVar.zzh;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerId");
            str = null;
        }
        return new zzhcr(str, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhbl
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzhcx.zzm(this.zza, (GmsCheckInSetupStep.Status) obj);
            }
        }, zzhcxVar.zzb);
    }

    public static /* synthetic */ String zzl(zzhcx zzhcxVar) {
        int i = zzhcxVar.zzn;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 44);
        sb.append("Check in failed unexpectedly after ");
        sb.append(i);
        sb.append(" retries.");
        return sb.toString();
    }

    public static /* synthetic */ Unit zzm(zzhcx zzhcxVar, GmsCheckInSetupStep.Status requestResult) {
        Job job;
        Intrinsics.checkNotNullParameter(requestResult, "requestResult");
        AtomicBoolean atomicBoolean = zzhcxVar.zzo;
        if (atomicBoolean.get()) {
            return Unit.INSTANCE;
        }
        atomicBoolean.set(true);
        if (zzhcxVar.zzb() && (job = zzhcxVar.zzp) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        zzhcxVar.zzr(requestResult);
        return Unit.INSTANCE;
    }

    private final boolean zzn() {
        zzgzz zzgzzVar = this.zzc;
        return (zzgzzVar.isPhoneSwitching() || this.zzl || !zzgzzVar.zzX().contains(zzakr.GMS_CHECKIN)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009b, code lost:
    
        if (zzo(r0) != r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(Continuation continuation) throws zzjkj {
        zzhcv zzhcvVar;
        if (continuation instanceof zzhcv) {
            zzhcvVar = (zzhcv) continuation;
            int i = zzhcvVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhcvVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhcvVar = new zzhcv(this, continuation);
            }
        }
        Object objZzp = zzhcvVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhcvVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzp);
            zzhcvVar.zzc = 1;
            objZzp = zzp(zzhcvVar);
            if (objZzp != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objZzp);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzp);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objZzp);
            this.zzn++;
            zzhcvVar.zzc = 3;
        }
        byte[] bArr = (byte[]) objZzp;
        if (bArr == null) {
            zzr(GmsCheckInSetupStep.Status.Failed.INSTANCE);
            return Unit.INSTANCE;
        }
        zzali zzaliVarZzb = zzali.zzb(bArr);
        Intrinsics.checkNotNullExpressionValue(zzaliVarZzb, "parseFrom(...)");
        zzdbp zzdbpVar = zzs;
        zzdbpVar.zzg(zzhbn.zza);
        int i3 = zzhbw.zza[zzaliVarZzb.zza().ordinal()];
        if (i3 == 1 || i3 == 2) {
            zzdbpVar.zzg(zzhbo.zza);
            zzr(GmsCheckInSetupStep.Status.Success.INSTANCE);
        } else if (i3 == 3) {
            zzdbpVar.zze(zzhbp.zza);
            zzr(GmsCheckInSetupStep.Status.Failed.INSTANCE);
        } else if (i3 == 4) {
            zzdbpVar.zzg(zzhbk.zza);
            this.zzm = true;
            zzbkz zzbkzVar = this.zze;
            String strZza = zzald.zzb.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzbkzVar.zzc(strZza, zzq(), null);
            CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
            this.zzp = completableJobJob$default;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.plus(completableJobJob$default)), null, null, new zzhci(this, null), 3, null);
        } else {
            if (this.zzn < 5) {
                zzdbpVar.zze(zzhbr.zza);
                zzhcvVar.zzc = 2;
                if (DelayKt.delay(5000L, zzhcvVar) != coroutine_suspended) {
                    this.zzn++;
                    zzhcvVar.zzc = 3;
                }
                return coroutine_suspended;
            }
            zzdbpVar.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhbq
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzhcx.zzl(this.zza);
                }
            });
            zzr(GmsCheckInSetupStep.Status.Failed.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(androidx.media3.exoplayer.ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, r2) != r3) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0095 -> B:28:0x0097). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzp(Continuation continuation) {
        zzhcs zzhcsVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        if (continuation instanceof zzhcs) {
            zzhcsVar = (zzhcs) continuation;
            int i5 = zzhcsVar.zze;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zzhcsVar.zze = i5 - Integer.MIN_VALUE;
            } else {
                zzhcsVar = new zzhcs(this, continuation);
            }
        }
        Object obj = zzhcsVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = zzhcsVar.zze;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            i = 0;
            i2 = 3;
            if (i < i2) {
            }
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = zzhcsVar.zzb;
                i3 = zzhcsVar.zza;
                ResultKt.throwOnFailure(obj);
                i = i4 + 1;
                i2 = i3;
                if (i < i2) {
                    return null;
                }
                zzs.zzg(zzhbs.zza);
                zzhcu zzhcuVar = new zzhcu(BuildersKt__Builders_commonKt.async$default(this.zzi, null, null, new zzhct(this, null), 3, null), null);
                zzhcsVar.zza = i2;
                zzhcsVar.zzb = i;
                zzhcsVar.zze = 1;
                Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(60000L, zzhcuVar, zzhcsVar);
                if (objWithTimeoutOrNull != coroutine_suspended) {
                    int i7 = i2;
                    i4 = i;
                    obj = objWithTimeoutOrNull;
                    i3 = i7;
                    bArr = (byte[]) obj;
                    if (bArr == null) {
                        return bArr;
                    }
                    zzs.zze(zzhbt.zza);
                    zzhcsVar.zza = i3;
                    zzhcsVar.zzb = i4;
                    zzhcsVar.zze = 2;
                }
                return coroutine_suspended;
            }
            i4 = zzhcsVar.zzb;
            i3 = zzhcsVar.zza;
            ResultKt.throwOnFailure(obj);
            bArr = (byte[]) obj;
            if (bArr == null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzhcr zzq() {
        return (zzhcr) this.zzr.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzr(GmsCheckInSetupStep.Status status) {
        synchronized (this.zzk) {
            this.zzj.zzb(status);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void zzs() {
        Job job;
        if (this.zzm) {
            zzbkz zzbkzVar = this.zze;
            String strZza = zzald.zzb.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzbkzVar.zzd(strZza, zzq(), null);
        }
        if (!zzb() || (job = this.zzp) == null) {
            return;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void cleanup() {
        zzs();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.gmscheckin.GmsCheckInSetupStep
    public final void finish() {
        if (!(this.zzj.zza() instanceof GmsCheckInSetupStep.Status.Success)) {
            zzgnx zzgnxVar = this.zzf;
            if (zzgnxVar != null) {
                zzgnxVar.zze(this, zzbpm.zzf, true);
            }
            throw new IllegalStateException("Step not in Success state yet, cannot be finished");
        }
        zzs.zzg(zzhbu.zza);
        this.zzl = true;
        zzs();
        StepCompletionProvider stepCompletionProvider = this.zzg;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.gmscheckin.GmsCheckInSetupStep
    public final ValueStream<GmsCheckInSetupStep.Status> getStatus() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return zzn();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzs.zzg(zzhbj.zza);
        this.zzg = stepCompletionProvider;
        this.zzh = this.zzc.zzaq().getPeerId();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        zzhcx zzhcxVar;
        zzgnx zzgnxVar;
        if (!zzb() || (zzgnxVar = this.zzf) == null) {
            zzhcxVar = this;
        } else {
            zzhcxVar = this;
            zzgnxVar.zze(zzhcxVar, zzbpm.zze, false);
        }
        zzhcxVar.zzs();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.gmscheckin.GmsCheckInSetupStep
    public final void startGmsCheckIn() {
        zzs.zzg(zzhbm.zza);
        BuildersKt__Builders_commonKt.launch$default(this.zzi, null, null, new zzhcw(this, null), 3, null);
    }

    public final String toString() {
        boolean zZzn = zzn();
        Object objZza = this.zzj.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zZzn).length() + 39 + String.valueOf(objZza).length() + 1);
        sb.append("GmsCheckInSetupStep(available=");
        sb.append(zZzn);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }

    public final AtomicBoolean zza() {
        return this.zzo;
    }

    @VisibleForTesting
    public final boolean zzb() {
        Job job = this.zzp;
        if (job == null) {
            return false;
        }
        Intrinsics.checkNotNull(job);
        return !job.isCancelled();
    }
}
