package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import androidx.annotation.VisibleForTesting;
import androidx.work.WorkManager;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import com.google.android.libraries.wear.companion.setup.datasync.DataSyncManager;
import com.google.android.libraries.wear.companion.setup.model.CompanionDeviceData;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.setup.model.ConnectionUserType;
import com.google.android.libraries.wear.companion.setup.steps.factory.SetupState;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.selects.SelectImplementation;

@SuppressLint({"MissingPermission"})
/* loaded from: classes3.dex */
public final class zzgnl implements SetupEngine {
    public static final /* synthetic */ int zzi = 0;
    private CoroutineScope zzA;
    private final zzgfy zzB;
    private final boolean zzC;
    private final long zzD;
    private final long zzE;
    private SetupStep zzF;
    private zzgmd zzG;
    private zzbpg zzH;
    private zzbpg zzI;
    private final ValueStream zzJ;
    private boolean zzK;
    private com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze zzL;
    private Job zzM;
    private Job zzN;
    private final Lazy zzO;
    private boolean zzP;
    private final zzbzc zzR;
    private final zzbhg zzS;
    private final zzdrl zzT;
    public zzbuo zza;
    public zzgnt zzb;
    public com.google.android.libraries.wear.companion.watch.impl.zzbr zzc;
    public zzgja zzd;
    public zzbpj zze;
    public DataSyncManager zzf;
    public zzbnv zzg;
    public WorkManager zzh;
    private final List zzk;
    private final zzgzz zzl;
    private final com.google.android.libraries.wear.companion.setup.status.impl.zzg zzm;
    private final List zzn;
    private final zzgzy zzo;
    private final zzgnx zzp;
    private final CompanionDeviceData.EmulatorData zzq;
    private final boolean zzr;
    private final boolean zzs;
    private final boolean zzt;
    private final boolean zzu;
    private final ConnectionUserType zzv;
    private final ConnectionParams zzw;
    private final boolean zzx;
    private final com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzy;
    private final Integer zzz;
    private static final zzgkh zzj = new zzgkh(null);
    private static final Set zzQ = SetsKt.setOf((Object[]) new zzakd[]{zzakd.STATUS_EXITING_TO_WATCHFACE, zzakd.STATUS_WATCH_FAILURE});

    public zzgnl(List setupStepModels, zzgzz zzgzzVar, com.google.android.libraries.wear.companion.setup.status.impl.zzg zzgVar, zzbzc zzbzcVar, List list, zzgzy zzgzyVar, zzgnx zzgnxVar, CompanionDeviceData.EmulatorData emulatorData, boolean z, boolean z2, boolean z3, boolean z4, ConnectionUserType connectionUserType, ConnectionParams connectionParams, boolean z5, zzbhg clock, com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzbVar, Integer num, CoroutineScope coroutineScope, zzdrl zzdrlVar, zzgfy zzgfyVar, boolean z6, long j, long j2) {
        Intrinsics.checkNotNullParameter(setupStepModels, "setupStepModels");
        Intrinsics.checkNotNullParameter(connectionUserType, "connectionUserType");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.zzk = setupStepModels;
        this.zzl = zzgzzVar;
        this.zzm = zzgVar;
        this.zzR = zzbzcVar;
        this.zzn = list;
        this.zzo = zzgzyVar;
        this.zzp = zzgnxVar;
        this.zzq = emulatorData;
        this.zzr = z;
        this.zzs = z2;
        this.zzt = z3;
        this.zzu = z4;
        this.zzv = connectionUserType;
        this.zzw = connectionParams;
        this.zzx = z5;
        this.zzS = clock;
        this.zzy = zzbVar;
        this.zzz = num;
        this.zzA = coroutineScope;
        this.zzT = zzdrlVar;
        this.zzB = zzgfyVar;
        this.zzC = z6;
        this.zzD = j;
        this.zzE = j2;
        this.zzH = new zzbpg(null);
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzI = zzbpgVar;
        this.zzJ = zzbpgVar.zzc();
        this.zzL = com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze.zza;
        this.zzO = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) zzglx.zza);
    }

    public static /* synthetic */ String zzA(zzgnl zzgnlVar) {
        SetupStep setupStep = zzgnlVar.zzF;
        new StringBuilder(String.valueOf(setupStep).length() + 21);
        Objects.toString(setupStep);
        return "Moving to next step: ".concat(String.valueOf(setupStep));
    }

    public static /* synthetic */ String zzB(zzgnl zzgnlVar) {
        String strZzC = zzgnlVar.zzC();
        StringBuilder sb = new StringBuilder(String.valueOf(strZzC).length() + 10);
        sb.append("(");
        sb.append(strZzC);
        sb.append(") cleanup");
        return sb.toString();
    }

    private final String zzC() {
        zzgzz zzgzzVar = this.zzl;
        if (zzgzzVar != null) {
            return zzgzzVar.zzai();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzD(SetupEngine.TransitionHint transitionHint) {
        MutableSharedFlow mutableSharedFlowZza;
        zzgmd zzgmdVar = this.zzG;
        if (zzgmdVar != null) {
            zzgmdVar.zza();
        }
        SetupStep setupStep = this.zzF;
        if (setupStep != null) {
            setupStep.onStepStopped();
            Unit unit = Unit.INSTANCE;
            zzgnm.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgkr
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzgnl.zzw(this.zza);
                }
            });
            zzK(zzbpo.zzb, zzbpp.zzg);
        }
        this.zzF = zzb().zza();
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgks
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgnl.zzx(this.zza);
            }
        });
        SetupStep setupStep2 = this.zzF;
        if (setupStep2 != null) {
            this.zzG = new zzgmd(this);
            Intrinsics.checkNotNull(setupStep2);
            zzgmd zzgmdVar2 = this.zzG;
            Intrinsics.checkNotNull(zzgmdVar2);
            setupStep2.onStepStarted(zzgmdVar2);
            zzK(zzbpo.zza, null);
        } else {
            if (zzb().zzd()) {
                com.google.android.libraries.wear.companion.setup.status.impl.zzg zzgVar = this.zzm;
                if (zzgVar != null && (mutableSharedFlowZza = zzgVar.zza()) != null) {
                    mutableSharedFlowZza.tryEmit(zzgpt.zzb);
                }
                this.zzI.zzb(new SetupEngine.LifecycleEvent.Finished(Instant.now().toEpochMilli()));
                zzgnx zzgnxVar = this.zzp;
                if (zzgnxVar != null) {
                    zzgnxVar.zzb(true);
                }
            }
            this.zzG = null;
            zze();
        }
        zzbpg zzbpgVar = this.zzH;
        SetupStep setupStep3 = this.zzF;
        zzbpgVar.zzb(new SetupEngine.SetupStepChange(setupStep3, transitionHint, setupStep3 != null ? SetupEngine.Status.IN_PROGRESS : zzb().zzd() ? SetupEngine.Status.FINISHED : SetupEngine.Status.NOT_STARTED));
        SetupStep setupStep4 = this.zzF;
        zzdrl zzdrlVar = this.zzT;
        zzgzz zzgzzVar = this.zzl;
        if (!zzgps.zzb(zzdrlVar, zzgzzVar)) {
            zzgnm.zza.zze(zzgkt.zza);
            return;
        }
        if (zzgzzVar == null) {
            throw new IllegalStateException("setupStateInternal cannot be null when resumable setup is supported");
        }
        zzgfy zzgfyVar = this.zzB;
        if (zzgfyVar == null) {
            zzgnm.zza.zze(zzgku.zza);
            return;
        }
        if (setupStep4 == null) {
            return;
        }
        final int i = -1;
        int i2 = 0;
        if (this.zzN != null) {
            zzgnm.zza.zzg(zzgkv.zza);
        } else if (!zzgzzVar.zzA()) {
            List list = this.zzk;
            Iterator it = list.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (Intrinsics.areEqual(((zzgnv) it.next()).zza(), setupStep4)) {
                    break;
                } else {
                    i3++;
                }
            }
            Iterator it2 = list.iterator();
            final int i4 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i4 = -1;
                    break;
                } else if (((zzgnv) it2.next()).zza() instanceof WatchConnectionSetupStep) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0 || i3 <= i4) {
                zzgnm.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgkw
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        int i5 = zzgnl.zzi;
                        return "Not listening for interruption: ".concat(i4 < 0 ? "no watch connection step" : "watch connection step not complete");
                    }
                });
            } else {
                this.zzN = BuildersKt__Builders_commonKt.launch$default(this.zzA, null, null, new zzgnd(zzgzzVar, this, zzgfyVar, null), 3, null);
            }
        }
        if (zzgzzVar.zzA()) {
            return;
        }
        if (this.zzM != null) {
            zzgnm.zza.zzg(zzglf.zza);
            return;
        }
        Integer num = this.zzz;
        if (num == null || num.intValue() < 0) {
            zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglg
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzgnl.zzz(this.zza);
                }
            });
            return;
        }
        Iterator it3 = this.zzk.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(((zzgnv) it3.next()).zza(), setupStep4)) {
                i = i2;
                break;
            }
            i2++;
        }
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglh
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i5 = zzgnl.zzi;
                int i6 = i;
                StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 28);
                sb.append("UpdateSetupPhase: stepIndex=");
                sb.append(i6);
                return sb.toString();
            }
        });
        if (i > num.intValue()) {
            zzgnm.zza.zzg(zzgli.zza);
            this.zzM = BuildersKt__Builders_commonKt.launch$default(this.zzA, null, null, new zzgnj(zzgfyVar, this, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzE(CoroutineScope coroutineScope, zzgfy zzgfyVar, Continuation continuation) {
        zzgmf zzgmfVar;
        Object obj;
        if (continuation instanceof zzgmf) {
            zzgmfVar = (zzgmf) continuation;
            int i = zzgmfVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgmfVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgmfVar = new zzgmf(this, continuation);
            }
        }
        Object obj2 = zzgmfVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgmfVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new zzgmp(zzgfyVar, null), 3, null);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new zzgmm(zzgfyVar, null), 3, null);
            Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new zzgmg(zzgfyVar, null), 3, null);
            Deferred deferredAsync$default4 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new zzgmn(zzgfyVar, null), 3, null);
            Deferred deferredAsync$default5 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new zzgmo(zzgfyVar, null), 3, null);
            SelectImplementation selectImplementation = new SelectImplementation(zzgmfVar.getContext());
            selectImplementation.invoke(deferredAsync$default.getOnAwait(), new zzgmh(null));
            selectImplementation.invoke(deferredAsync$default2.getOnAwait(), new zzgmi(null));
            selectImplementation.invoke(deferredAsync$default5.getOnAwait(), new zzgmj(null));
            selectImplementation.invoke(deferredAsync$default4.getOnAwait(), new zzgmk(null));
            selectImplementation.invoke(deferredAsync$default3.getOnAwait(), new zzgml(null));
            zzgmfVar.zzc = 1;
            Object objDoSelect = selectImplementation.doSelect(zzgmfVar);
            obj = objDoSelect;
            if (objDoSelect != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzakd zzakdVar = zzgmfVar.zzd;
            ResultKt.throwOnFailure(obj2);
            return zzakdVar;
        }
        ResultKt.throwOnFailure(obj2);
        obj = obj2;
        Intrinsics.checkNotNullExpressionValue(obj, "select(...)");
        final zzakd zzakdVar2 = (zzakd) obj;
        int i3 = zzgme.zzb[zzakdVar2.ordinal()];
        if (i3 == 1) {
            zzG(zzakdVar2);
            return zzakdVar2;
        }
        if (i3 == 2) {
            this.zzP = true;
            zzG(zzakdVar2);
            return zzakdVar2;
        }
        if (i3 == 3) {
            this.zzP = true;
            zzF(zzakdVar2);
            return zzakdVar2;
        }
        if (i3 != 4 && i3 != 5) {
            zzgnm.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgkx
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i4 = zzgnl.zzi;
                    String strZza = zzfrt.zza(zzakdVar2);
                    StringBuilder sb = new StringBuilder(strZza.length() + 57);
                    sb.append("Resumed OOBE entrance state cannot be ");
                    sb.append(strZza);
                    sb.append(", stopping channel.");
                    return sb.toString();
                }
            });
            zzF(zzakdVar2);
            return zzakdVar2;
        }
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgky
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i4 = zzgnl.zzi;
                String strZza = zzfrt.zza(zzakdVar2);
                StringBuilder sb = new StringBuilder(strZza.length() + 31);
                sb.append("Report initial failure state: ");
                sb.append(strZza);
                sb.append(".");
                return sb.toString();
            }
        });
        zzgmfVar.zzd = zzakdVar2;
        zzgmfVar.zzc = 2;
        return zzd(this, zzakdVar2, null, zzgmfVar, 2, null) != coroutine_suspended ? zzakdVar2 : coroutine_suspended;
    }

    private final void zzF(final zzakd zzakdVar) {
        zzgfy zzgfyVar = this.zzB;
        if (zzgfyVar != null) {
            zzgfyVar.zzr();
        }
        Job job = this.zzN;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgkz
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgnl.zzi;
                String strZza = zzfrt.zza(zzakdVar);
                StringBuilder sb = new StringBuilder(strZza.length() + 39);
                sb.append("Channel closed after receiving status ");
                sb.append(strZza);
                sb.append(".");
                return sb.toString();
            }
        });
    }

    private final void zzG(final zzakd zzakdVar) {
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgla
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgnl.zzi;
                String strZza = zzfrt.zza(zzakdVar);
                StringBuilder sb = new StringBuilder(strZza.length() + 55);
                sb.append("Mark channel as revived in a resumed setup by message ");
                sb.append(strZza);
                sb.append(".");
                return sb.toString();
            }
        });
        zzgzz zzgzzVar = this.zzl;
        if (zzgzzVar != null) {
            zzgzzVar.zzK(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzH(final zzakd zzakdVar, final zzgfv zzgfvVar, Continuation continuation) {
        zzgne zzgneVar;
        int i;
        final long epochMilli;
        final zzgnl zzgnlVar;
        boolean z;
        int i2;
        long j;
        zzgfy zzgfyVar;
        Job job;
        if (continuation instanceof zzgne) {
            zzgneVar = (zzgne) continuation;
            int i3 = zzgneVar.zze;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzgneVar.zze = i3 - Integer.MIN_VALUE;
            } else {
                zzgneVar = new zzgne(this, continuation);
            }
        }
        Object obj = zzgneVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzgneVar.zze;
        final boolean z2 = false;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!CollectionsKt.contains(zzQ, zzakdVar) && zzgfvVar == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(zzakdVar).length() + 71);
                sb.append("Cannot report interrupted status with state: ");
                sb.append(zzakdVar);
                sb.append(", heartbeatLostEvent: ");
                sb.append((Object) null);
                throw new IllegalStateException(sb.toString());
            }
            zzgzz zzgzzVar = this.zzl;
            if (zzgzzVar == null) {
                throw new IllegalStateException("setupStateInternal cannot be null when resumable setup is supported");
            }
            i = (!zzgzzVar.zzA() || zzgzzVar.zzJ()) ? 0 : 1;
            if (i != 0 && zzgfvVar != null) {
                new StringBuilder(zzgfvVar.toString().length() + 77);
                zzgfvVar.toString();
                throw new IllegalStateException("In a resumed OOBE with no channel revived, cannot report heartbeatLostEvent: ".concat(zzgfvVar.toString()));
            }
            epochMilli = Instant.now().toEpochMilli();
            zzgnlVar = this;
            zzgnm.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglb
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzgnl.zzy(this.zza, epochMilli, zzakdVar, zzgfvVar);
                }
            });
            z = zzakdVar == zzakd.STATUS_EXITING_TO_WATCHFACE;
            if (!z) {
                zzgneVar.zza = i;
                zzgneVar.zzb = epochMilli;
                zzgneVar.zze = 1;
                Object objZzI = zzgnlVar.zzI(zzgneVar);
                if (objZzI == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = i;
                j = epochMilli;
                obj = objZzI;
            }
            i2 = i;
            j = epochMilli;
            zzgnm.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglc
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i5 = zzgnl.zzi;
                    boolean z3 = z2;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(z3).length() + 72);
                    sb2.append("Halting heartbeats after interruption detected. Factory reset required: ");
                    sb2.append(z3);
                    return sb2.toString();
                }
            });
            zzgfyVar = zzgnlVar.zzB;
            if (zzgfyVar != null) {
                zzgfyVar.zzr();
            }
            if (i2 == 0 || !z) {
                zzgnlVar.zzI.zzb(new SetupEngine.LifecycleEvent.Interrupted(j, z2));
            } else {
                zzgnm.zza.zzg(zzgld.zza);
            }
            job = zzgnlVar.zzN;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            return Unit.INSTANCE;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j = zzgneVar.zzb;
        i2 = zzgneVar.zza;
        ResultKt.throwOnFailure(obj);
        zzgnlVar = this;
        if (((Boolean) obj).booleanValue()) {
            z = false;
            z2 = true;
            zzgnm.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglc
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i5 = zzgnl.zzi;
                    boolean z3 = z2;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(z3).length() + 72);
                    sb2.append("Halting heartbeats after interruption detected. Factory reset required: ");
                    sb2.append(z3);
                    return sb2.toString();
                }
            });
            zzgfyVar = zzgnlVar.zzB;
            if (zzgfyVar != null) {
            }
            if (i2 == 0) {
                zzgnlVar.zzI.zzb(new SetupEngine.LifecycleEvent.Interrupted(j, z2));
            }
            job = zzgnlVar.zzN;
            if (job != null) {
            }
            return Unit.INSTANCE;
        }
        epochMilli = j;
        i = i2;
        z = false;
        i2 = i;
        j = epochMilli;
        zzgnm.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglc
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i5 = zzgnl.zzi;
                boolean z3 = z2;
                StringBuilder sb2 = new StringBuilder(String.valueOf(z3).length() + 72);
                sb2.append("Halting heartbeats after interruption detected. Factory reset required: ");
                sb2.append(z3);
                return sb2.toString();
            }
        });
        zzgfyVar = zzgnlVar.zzB;
        if (zzgfyVar != null) {
        }
        if (i2 == 0) {
        }
        job = zzgnlVar.zzN;
        if (job != null) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzI(Continuation continuation) {
        zzgmq zzgmqVar;
        zzhxk zzhxkVarZzd;
        if (continuation instanceof zzgmq) {
            zzgmqVar = (zzgmq) continuation;
            int i = zzgmqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgmqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgmqVar = new zzgmq(this, continuation);
            }
        }
        Object objFirst = zzgmqVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgmqVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFirst);
            zzgzz zzgzzVar = this.zzl;
            if (zzgzzVar == null || (zzhxkVarZzd = zzgzzVar.zzd()) == null) {
                zzgnm.zza.zze(zzgle.zza);
                return Boxing.boxBoolean(true);
            }
            Flow<Boolean> flow = zzhxkVarZzd.getCanResumeSetup().toFlow();
            zzgmqVar.zzc = 1;
            objFirst = FlowKt.first(flow, zzgmqVar);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFirst);
        }
        return Boxing.boxBoolean(!((Boolean) objFirst).booleanValue());
    }

    private final String zzJ(long j) {
        String str = ((SimpleDateFormat) this.zzO.getValue()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzK(zzbpo zzbpoVar, zzbpp zzbppVar) {
        SetupStep setupStep = this.zzF;
        if (setupStep == null) {
            zzgnm.zza.zze(zzglp.zza);
            return;
        }
        zzgnx zzgnxVar = this.zzp;
        if (zzgnxVar != null) {
            zzgnxVar.zzc(setupStep, zzbpoVar, zzbppVar);
        }
    }

    public static /* synthetic */ Object zzd(zzgnl zzgnlVar, zzakd zzakdVar, zzgfv zzgfvVar, Continuation continuation, int i, Object obj) {
        if (1 == (i & 1)) {
            zzakdVar = null;
        }
        if ((i & 2) != 0) {
            zzgfvVar = null;
        }
        return zzgnlVar.zzH(zzakdVar, zzgfvVar, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void zzn(final zzgnl zzgnlVar) {
        if (zzgnlVar.zzP) {
            zzgnlVar.zzP = false;
            if (!zzgnlVar.zzb().zzg(zzglj.zza)) {
                zzgnlVar.zzb().zzf();
            }
        }
        zzgnlVar.zzD(SetupEngine.TransitionHint.FORWARD);
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglk
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgnl.zzA(this.zza);
            }
        });
    }

    public static final /* synthetic */ boolean zzo(zzgnl zzgnlVar) {
        if (!zzgnlVar.zzb().zze()) {
            zzgnm.zza.zze(zzglm.zza);
            return false;
        }
        zzgnm.zza.zzg(zzgll.zza);
        zzgnlVar.zzK(zzbpo.zzb, zzbpp.zze);
        zzgnlVar.zzb().zzh();
        zzgnlVar.zzD(SetupEngine.TransitionHint.BACKWARD);
        return true;
    }

    public static final /* synthetic */ void zzq(zzgnl zzgnlVar, final zzbpn zzbpnVar) {
        SetupStep setupStep = zzgnlVar.zzF;
        if (setupStep == null) {
            zzgnm.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglq
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = zzgnl.zzi;
                    zzbpn zzbpnVar2 = zzbpnVar;
                    String strZza = zzbpnVar2.zza();
                    int length = strZza.length();
                    String strZzb = zzbpnVar2.zzb();
                    StringBuilder sb = new StringBuilder(length + 86 + strZzb.length());
                    sb.append("Trying to log step error when there is no valid current step, ErrorCode=");
                    sb.append(strZza);
                    sb.append(", Description=");
                    sb.append(strZzb);
                    return sb.toString();
                }
            });
            return;
        }
        zzgnx zzgnxVar = zzgnlVar.zzp;
        if (zzgnxVar != null) {
            zzgnxVar.zze(setupStep, zzbpnVar, false);
        }
    }

    public static /* synthetic */ String zzs(zzgnl zzgnlVar) {
        String strZza = zzgnlVar.zzo.zza();
        boolean z = zzgnlVar.zzK;
        zzbzc zzbzcVar = zzgnlVar.zzR;
        int length = String.valueOf(zzbzcVar).length();
        StringBuilder sb = new StringBuilder(length + 42 + strZza.length() + 30 + String.valueOf(z).length());
        sb.append("Initializing SetupEngine for device: ");
        sb.append(zzbzcVar);
        sb.append(", id=");
        sb.append(strZza);
        sb.append(", isPhoneSwitchingViaFastPair=");
        sb.append(z);
        return sb.toString();
    }

    public static /* synthetic */ String zzt(zzgnl zzgnlVar) {
        zzbzc zzbzcVar = zzgnlVar.zzR;
        StringBuilder sb = new StringBuilder(String.valueOf(zzbzcVar).length() + 38);
        sb.append("Initializing SetupEngine for device: ");
        sb.append(zzbzcVar);
        sb.append(" ");
        return sb.toString();
    }

    public static /* synthetic */ String zzu(zzgnl zzgnlVar) {
        CompanionDeviceData.EmulatorData emulatorData = zzgnlVar.zzq;
        String name = emulatorData.getName();
        String zzc = emulatorData.getZzc();
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 44 + zzc.length());
        sb.append("Initializing SetupEngine for emulator: ");
        sb.append(name);
        sb.append(", id=");
        sb.append(zzc);
        return sb.toString();
    }

    public static /* synthetic */ String zzv(zzgnl zzgnlVar) {
        ConnectionUserType connectionUserType;
        zzgzz zzgzzVar = zzgnlVar.zzl;
        ConnectionType zzb = null;
        if (zzgzzVar != null && (connectionUserType = zzgzzVar.getConnectionUserType()) != null) {
            zzb = connectionUserType.getZzb();
        }
        new StringBuilder(String.valueOf(zzb).length() + 35);
        Objects.toString(zzb);
        return "Starting setup for connection type ".concat(String.valueOf(zzb));
    }

    public static /* synthetic */ String zzw(zzgnl zzgnlVar) {
        SetupStep setupStep = zzgnlVar.zzF;
        new StringBuilder(String.valueOf(setupStep).length() + 8);
        Objects.toString(setupStep);
        return "Stopped ".concat(String.valueOf(setupStep));
    }

    public static /* synthetic */ String zzx(zzgnl zzgnlVar) {
        String strZzC = zzgnlVar.zzC();
        SetupStep setupStep = zzgnlVar.zzF;
        StringBuilder sb = new StringBuilder(String.valueOf(strZzC).length() + 27 + String.valueOf(setupStep).length());
        sb.append("(");
        sb.append(strZzC);
        sb.append(") Updated current step to ");
        sb.append(setupStep);
        return sb.toString();
    }

    public static /* synthetic */ String zzy(zzgnl zzgnlVar, long j, zzakd zzakdVar, zzgfv zzgfvVar) {
        String strZzJ = zzgnlVar.zzJ(j);
        if (zzakdVar != null) {
            int i = zzgme.zzb[zzakdVar.ordinal()];
            if (i == 4) {
                return "Exited to watch face at ".concat(String.valueOf(strZzJ));
            }
            if (i == 5) {
                return "Watch encountered failure at ".concat(String.valueOf(strZzJ));
            }
        }
        Intrinsics.checkNotNull(zzgfvVar);
        String strZzJ2 = zzgnlVar.zzJ(zzgfvVar.zza());
        StringBuilder sb = new StringBuilder(String.valueOf(strZzJ).length() + 38 + String.valueOf(strZzJ2).length());
        sb.append("Heartbeat loss at ");
        sb.append(strZzJ);
        sb.append(", last heartbeat at ");
        sb.append(strZzJ2);
        return sb.toString();
    }

    public static /* synthetic */ String zzz(zzgnl zzgnlVar) {
        Integer num = zzgnlVar.zzz;
        new StringBuilder(String.valueOf(num).length() + 74);
        return "UpdateSetupPhase: skipped - no critical phase steps, last critical index: ".concat(String.valueOf(num));
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngine
    public final void abort(final String reason, final boolean z) {
        zzbzc zzbzcVarZzao;
        MutableSharedFlow mutableSharedFlowZza;
        zzgzz zzgzzVar;
        zzbzc zzbzcVarZzao2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        zzgnm.zza.zzh(new zzgki(reason), new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgkl
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgnl.zzi;
                boolean z2 = z;
                int length = String.valueOf(z2).length();
                String str = reason;
                StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(str).length());
                sb.append("Aborting setup (reset=");
                sb.append(z2);
                sb.append("): ");
                sb.append(str);
                return sb.toString();
            }
        });
        zzK(zzbpo.zzb, zzbpp.zzf);
        this.zzI.zzb(new SetupEngine.LifecycleEvent.Aborted(Instant.now().toEpochMilli()));
        zzgnx zzgnxVar = this.zzp;
        if (zzgnxVar != null) {
            zzgnxVar.zzb(false);
        }
        if (z && (zzgzzVar = this.zzl) != null && (zzbzcVarZzao2 = zzgzzVar.zzao()) != null) {
            com.google.android.libraries.wear.companion.watch.impl.zzbr zzbrVar = this.zzc;
            if (zzbrVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("watchApiImpl");
                zzbrVar = null;
            }
            zzbrVar.zzx(zzbzcVarZzao2);
        }
        com.google.android.libraries.wear.companion.setup.status.impl.zzg zzgVar = this.zzm;
        if (zzgVar != null && (mutableSharedFlowZza = zzgVar.zza()) != null) {
            mutableSharedFlowZza.tryEmit(zzgpt.zzc);
        }
        zzgzz zzgzzVar2 = this.zzl;
        BuildersKt__Builders_commonKt.launch$default(this.zzA, null, null, new zzgnk(this, (zzgzzVar2 == null || (zzbzcVarZzao = zzgzzVar2.zzao()) == null) ? null : zzbzcVarZzao.zza(), WatchSetupStatus.ABORTED, null), 3, null);
        zzb().zzi();
        zzD(SetupEngine.TransitionHint.FORWARD);
        this.zzH = new zzbpg(null);
        zze();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngine
    public final ValueStream<SetupEngine.SetupStepChange> getCurrentStep() {
        return this.zzH.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngine
    public final DataSyncManager getDataSyncManager() {
        DataSyncManager dataSyncManager = this.zzf;
        if (dataSyncManager != null) {
            return dataSyncManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataSyncManager");
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngine
    public final ValueStream<SetupEngine.LifecycleEvent> getEngineLifecycleEvents() {
        return this.zzJ;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngine
    public final SetupStep getLastCriticalPhaseStep() {
        Integer num = this.zzz;
        if (num != null) {
            return ((zzgnv) this.zzk.get(num.intValue())).zza();
        }
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngine
    public final SetupState getSetupState() {
        return this.zzl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.google.android.gms.internal.wear_companion.zziyd] */
    /* JADX WARN: Type inference failed for: r4v22, types: [T, com.google.android.gms.internal.wear_companion.zziyd] */
    @Override // com.google.android.libraries.wear.companion.setup.SetupEngine
    public final void start() {
        MutableSharedFlow mutableSharedFlowZza;
        boolean z;
        ConnectionUserType connectionUserType;
        final long epochMilli = Instant.now().toEpochMilli();
        zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglt
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgnl.zzv(this.zza);
            }
        });
        if (this.zzF != null) {
            throw new IllegalStateException("Setup flow already in progress");
        }
        zzgnx zzgnxVar = this.zzp;
        if (zzgnxVar != null) {
            zzgnxVar.zza(epochMilli);
            Unit unit = Unit.INSTANCE;
        }
        zzgzz zzgzzVar = this.zzl;
        ConnectionType zzb = null;
        if (zzgzzVar != null && (connectionUserType = zzgzzVar.getConnectionUserType()) != null) {
            zzb = connectionUserType.getZzb();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (zzb == ConnectionType.UNTETHERED) {
            objectRef.element = zziyd.STANDALONE;
        } else if (zzb == ConnectionType.RESTRICTED) {
            objectRef.element = zziyd.RESTRICTED;
        }
        if (this.zzK) {
            com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze zzeVar = this.zzL;
            objectRef.element = zzeVar == com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze.zzc ? zziyd.WATCH_TRANSFER : zziyd.PHONE_SWITCHING;
            int i = zzgme.zza[zzeVar.ordinal()];
            if (i == 1) {
                z = zzgnxVar == null;
                zzgnm.zza.zzi(zzgkn.zza);
                if (zzgnxVar != null) {
                    zzgnxVar.zzd(zzcol.zzl);
                }
            } else if (i == 2) {
                z = zzgnxVar == null;
                zzgnm.zza.zzi(zzgko.zza);
                if (zzgnxVar != null) {
                    zzgnxVar.zzd(zzcol.zzm);
                }
            } else if (i == 3) {
                z = zzgnxVar == null;
                zzgnm.zza.zzi(zzgkp.zza);
                if (zzgnxVar != null) {
                    zzgnxVar.zzd(zzcol.zzn);
                }
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                z = zzgnxVar == null;
                zzgnm.zza.zzi(zzgkq.zza);
            }
            if (true != z) {
                zzgnxVar.zzd(zzcol.zze);
            }
        }
        if (((zziyd) objectRef.element) != null && zzgnxVar != null) {
            zzgnxVar.zzg(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgkm
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    zzixx updateDimensions = (zzixx) obj;
                    int i2 = zzgnl.zzi;
                    Intrinsics.checkNotNullParameter(updateDimensions, "$this$updateDimensions");
                    updateDimensions.zzh((zziyd) objectRef.element);
                    Intrinsics.checkNotNullExpressionValue(updateDimensions, "setSetupType(...)");
                    return updateDimensions;
                }
            });
        }
        this.zzI.zzb(new SetupEngine.LifecycleEvent.Started(epochMilli));
        zzb().zzc();
        zzD(SetupEngine.TransitionHint.FORWARD);
        com.google.android.libraries.wear.companion.setup.status.impl.zzg zzgVar = this.zzm;
        if (zzgVar != null && (mutableSharedFlowZza = zzgVar.zza()) != null) {
            mutableSharedFlowZza.tryEmit(zzgpt.zza);
        }
        zza().zza(zzdc.OOBE);
        if (zzgzzVar == null) {
            zzgnm.zza.zzi(zzglv.zza);
        } else if (zzgzzVar.zzA()) {
            zzgnm.zza.zzi(zzgkk.zza);
        } else {
            zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglw
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i2 = zzgnl.zzi;
                    long j = epochMilli;
                    StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 36);
                    sb.append("Update original session start time: ");
                    sb.append(j);
                    return sb.toString();
                }
            });
            zzgzzVar.zzae(epochMilli);
        }
        ValueStream valueStreamZzc = this.zzH.zzc();
        List<zzgnw> list = this.zzn;
        if (list != null) {
            for (final zzgnw zzgnwVar : list) {
                valueStreamZzc.subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzglu
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj) {
                        SetupEngine.SetupStepChange it = (SetupEngine.SetupStepChange) obj;
                        int i2 = zzgnl.zzi;
                        Intrinsics.checkNotNullParameter(it, "it");
                        zzgnwVar.zza(it);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    public final String toString() {
        SetupStep setupStep = this.zzF;
        int length = String.valueOf(setupStep).length();
        zzgzz zzgzzVar = this.zzl;
        StringBuilder sb = new StringBuilder(length + 41 + String.valueOf(zzgzzVar).length() + 1);
        sb.append("SetupEngineImpl(currentStep=");
        sb.append(setupStep);
        sb.append(", setupState=");
        sb.append(zzgzzVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzbuo zza() {
        zzbuo zzbuoVar = this.zza;
        if (zzbuoVar != null) {
            return zzbuoVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("auditRecording");
        return null;
    }

    public final zzgnt zzb() {
        zzgnt zzgntVar = this.zzb;
        if (zzgntVar != null) {
            return zzgntVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("setupStateMachine");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r0.intValue() < kotlin.collections.CollectionsKt.getLastIndex(r4.zzk)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzc() {
        zzdss zzdssVar;
        zzgzy zzgzyVar;
        Integer num = this.zzz;
        if (num != null) {
            if (num.intValue() >= 0) {
            }
            int size = this.zzk.size();
            StringBuilder sb = new StringBuilder(num.toString().length() + 59 + String.valueOf(size).length());
            sb.append("Invalid last critical Phase Step Index: ");
            sb.append(num);
            sb.append(", step model size: ");
            sb.append(size);
            throw new IllegalStateException(sb.toString());
        }
        if (this.zzF != null) {
            throw new IllegalStateException("Setup flow already in progress");
        }
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzgnl.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        zzgzz zzgzzVar = this.zzl;
        if (zzgzzVar != null) {
            zzgzzVar.zzah();
        }
        if (zzgzzVar != null) {
            zzgzzVar.zzB(this.zzC);
        }
        if (zzgzzVar != null) {
            zzgzzVar.zzo(this.zzr);
        }
        if (zzgzzVar != null) {
            zzgzzVar.zza(this.zzs);
        }
        if (zzgzzVar != null) {
            zzgzzVar.zzv(this.zzt);
        }
        if (zzgzzVar != null) {
            zzgzzVar.zzx(this.zzu);
        }
        if (zzgzzVar != null) {
            zzgzzVar.zzp(this.zzv);
        }
        if (zzgzzVar != null) {
            zzgzzVar.zzE(this.zzw);
        }
        if (zzgzzVar != null) {
            zzgzzVar.zzG(this.zzx);
        }
        zzbzc zzbzcVar = this.zzR;
        if (zzbzcVar != null && (zzgzyVar = this.zzo) != null) {
            if (zzgzzVar != null) {
                zzgzzVar.zzap(zzbzcVar);
            }
            if (zzgzzVar != null) {
                zzgzzVar.zzc(zzgzyVar);
            }
            Byte bZzc = zzgzyVar.zzc();
            if (bZzc != null) {
                byte bByteValue = bZzc.byteValue();
                boolean z = zzcrz.zza(bByteValue) instanceof com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzh;
                this.zzK = z;
                if (zzgzzVar != null) {
                    zzgzzVar.zza(z);
                }
                if (zzgzzVar != null) {
                    zzgzzVar.zzaj(zzcrz.zzd(bByteValue));
                }
            }
            com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze zzeVarZzd = zzgzyVar.zzd();
            if (zzeVarZzd != null) {
                this.zzL = zzeVarZzd;
            }
            zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgkj
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzgnl.zzs(this.zza);
                }
            });
        } else if (zzbzcVar != null) {
            zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzglo
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzgnl.zzt(this.zza);
                }
            });
            if (zzgzzVar != null) {
                zzgzzVar.zzap(zzbzcVar);
            }
        } else {
            CompanionDeviceData.EmulatorData emulatorData = this.zzq;
            if (emulatorData != null) {
                if (zzgzzVar != null) {
                    zzgzzVar.zzi(emulatorData);
                }
                zzgnm.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgls
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        return zzgnl.zzu(this.zza);
                    }
                });
            } else {
                zzgnm.zza.zzg(zzglr.zza);
            }
        }
        zzb().zzb(this.zzk);
    }

    @VisibleForTesting
    public final void zze() {
        zzgnm.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgln
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgnl.zzB(this.zza);
            }
        });
        Iterator it = this.zzk.iterator();
        while (it.hasNext()) {
            ((zzgnv) it.next()).zza().cleanup();
        }
        zza().zza(zzdc.SETTINGS);
        zzgzz zzgzzVar = this.zzl;
        if (zzgzzVar != null) {
            zzgzzVar.zzah();
        }
        zzgja zzgjaVar = this.zzd;
        if (zzgjaVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitSetupManager");
            zzgjaVar = null;
        }
        zzgjaVar.zzg();
        Job job = this.zzM;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.zzN;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        zzgfy zzgfyVar = this.zzB;
        if (zzgfyVar != null) {
            zzgfyVar.zzh();
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ zzgnl(java.util.List r30, com.google.android.gms.internal.wear_companion.zzgzz r31, com.google.android.libraries.wear.companion.setup.status.impl.zzg r32, com.google.android.gms.internal.wear_companion.zzbzc r33, java.util.List r34, com.google.android.gms.internal.wear_companion.zzgzy r35, com.google.android.gms.internal.wear_companion.zzgnx r36, com.google.android.libraries.wear.companion.setup.model.CompanionDeviceData.EmulatorData r37, boolean r38, boolean r39, boolean r40, boolean r41, com.google.android.libraries.wear.companion.setup.model.ConnectionUserType r42, com.google.android.libraries.wear.companion.connectionparams.ConnectionParams r43, boolean r44, com.google.android.gms.internal.wear_companion.zzbhg r45, com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb r46, java.lang.Integer r47, kotlinx.coroutines.CoroutineScope r48, com.google.android.gms.internal.wear_companion.zzdrl r49, com.google.android.gms.internal.wear_companion.zzgfy r50, boolean r51, long r52, long r54, int r56, kotlin.jvm.internal.DefaultConstructorMarker r57) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wear_companion.zzgnl.<init>(java.util.List, com.google.android.gms.internal.wear_companion.zzgzz, com.google.android.libraries.wear.companion.setup.status.impl.zzg, com.google.android.gms.internal.wear_companion.zzbzc, java.util.List, com.google.android.gms.internal.wear_companion.zzgzy, com.google.android.gms.internal.wear_companion.zzgnx, com.google.android.libraries.wear.companion.setup.model.CompanionDeviceData$EmulatorData, boolean, boolean, boolean, boolean, com.google.android.libraries.wear.companion.setup.model.ConnectionUserType, com.google.android.libraries.wear.companion.connectionparams.ConnectionParams, boolean, com.google.android.gms.internal.wear_companion.zzbhg, com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb, java.lang.Integer, kotlinx.coroutines.CoroutineScope, com.google.android.gms.internal.wear_companion.zzdrl, com.google.android.gms.internal.wear_companion.zzgfy, boolean, long, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
