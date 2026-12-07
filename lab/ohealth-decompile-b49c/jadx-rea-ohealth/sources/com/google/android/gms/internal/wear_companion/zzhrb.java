package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.clockwork.api.common.settings.LocationApi;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import com.google.android.libraries.wear.companion.init.configuration.ConnectConfiguration;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import com.google.android.libraries.wear.companion.watch.impl.PairedWatchesBroadcastReceiver;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import com.oplus.aiunit.vision.nkm;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzhrb extends WatchConnectionSetupStep {
    private final zzbpg zzA;
    private final ValueStream zzB;
    private final zzdrl zzC;
    private zzbzc zzD;
    private final Context zza;
    private final zzgzz zzb;
    private final a zzc;
    private final ConnectionClient zzd;
    private final zzhxi zze;
    private final zzgfy zzf;
    private final zzhwh zzg;
    private final zzbuo zzh;
    private final CoroutineDispatcher zzi;
    private final zzgnx zzj;
    private final zzhao zzk;
    private final zzhtn zzl;
    private final zzdsy zzm;
    private final com.google.android.libraries.wear.companion.setup.model.zza zzn;
    private final com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzo;
    private final zzcwp zzp;
    private final zzfyj zzq;
    private final ConnectConfiguration zzr;
    private final PackageManager zzs;
    private StepCompletionProvider zzt;
    private final CoroutineScope zzu;
    private Job zzv;
    private Job zzw;
    private ConnectionConfiguration zzx;
    private String zzy;
    private boolean zzz;

    public zzhrb(Context appContext, zzgzz setupState, a settingManager, ConnectionClient connectionClient, zzhxi watchApi, zzgfy setupChannelController, zzhwh timeSyncManager, zzbuo auditRecording, CoroutineDispatcher mainDispatcher, zzgnx setupLogger, zzhao frpStatusManager, zzhtn tetherConfigManager, zzdsy localeUpdater, zzdrl featureFlags, com.google.android.libraries.wear.companion.setup.model.zza connectionTypeModel, com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb watchSetupStatusModel, zzcwp consentManager, zzfyj rowLe, ConnectConfiguration connectConfiguration, PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(setupChannelController, "setupChannelController");
        Intrinsics.checkNotNullParameter(timeSyncManager, "timeSyncManager");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(frpStatusManager, "frpStatusManager");
        Intrinsics.checkNotNullParameter(tetherConfigManager, "tetherConfigManager");
        Intrinsics.checkNotNullParameter(localeUpdater, "localeUpdater");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(connectionTypeModel, "connectionTypeModel");
        Intrinsics.checkNotNullParameter(watchSetupStatusModel, "watchSetupStatusModel");
        Intrinsics.checkNotNullParameter(consentManager, "consentManager");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        this.zza = appContext;
        this.zzb = setupState;
        this.zzc = settingManager;
        this.zzd = connectionClient;
        this.zze = watchApi;
        this.zzf = setupChannelController;
        this.zzg = timeSyncManager;
        this.zzh = auditRecording;
        this.zzi = mainDispatcher;
        this.zzj = setupLogger;
        this.zzk = frpStatusManager;
        this.zzl = tetherConfigManager;
        this.zzm = localeUpdater;
        this.zzC = featureFlags;
        this.zzn = connectionTypeModel;
        this.zzo = watchSetupStatusModel;
        this.zzp = consentManager;
        this.zzq = rowLe;
        this.zzr = connectConfiguration;
        this.zzs = packageManager;
        this.zzu = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        zzbpg zzbpgVar = new zzbpg(WatchConnectionSetupStep.Status.NotStarted.INSTANCE);
        this.zzA = zzbpgVar;
        this.zzB = zzbpgVar.zzc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b6, code lost:
    
        if (zzB(r0) != r1) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.wear_companion.zzbnk] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.google.android.gms.internal.wear_companion.zzbnk] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.android.gms.internal.wear_companion.zzhrb] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzA(Continuation continuation) {
        zzhqz zzhqzVar;
        zzbnk zzbnkVar;
        if (continuation instanceof zzhqz) {
            zzhqzVar = (zzhqz) continuation;
            int i = zzhqzVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhqzVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhqzVar = new zzhqz(this, continuation);
            }
        }
        Object obj = zzhqzVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = zzhqzVar.zzd;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                zzhrc.zza.zzg(zzhpn.zza);
                zzbnk zzbnkVarZza = zzbnj.zza("WatchConnectionStep::syncTimeOnWatch");
                zzgfy zzgfyVar = this.zzf;
                zzhqzVar.zza = zzbnkVarZza;
                zzhqzVar.zzd = 1;
                zzbnkVar = zzbnkVarZza;
                if (zzgfyVar.zzm(zzhqzVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (r2 == 1) {
                zzbnk zzbnkVar2 = (zzbnk) zzhqzVar.zza;
                ResultKt.throwOnFailure(obj);
                zzbnkVar = zzbnkVar2;
            } else {
                if (r2 != 2 && r2 != 3) {
                    if (r2 == 4) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (r2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                zzbnk zzbnkVar3 = (zzbnk) zzhqzVar.zza;
                ResultKt.throwOnFailure(obj);
                r2 = zzbnkVar3;
                Unit unit = Unit.INSTANCE;
                r2.zza();
                zzhrc.zza.zzg(zzhpo.zza);
                this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zzf.zza()));
                zzhqzVar.zza = null;
                zzhqzVar.zzd = 5;
            }
            zzhwh zzhwhVar = this.zzg;
            String str = this.zzy;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
                str = null;
            }
            zzhqzVar.zza = zzbnkVar;
            zzhqzVar.zzd = 3;
            r2 = zzbnkVar;
            if (zzhwhVar.zzc(str, zzhqzVar) != coroutine_suspended) {
                Unit unit2 = Unit.INSTANCE;
                r2.zza();
                zzhrc.zza.zzg(zzhpo.zza);
                this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zzf.zza()));
                zzhqzVar.zza = null;
                zzhqzVar.zzd = 5;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            r2.zza();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        if (zzC(r0) == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.wear_companion.zzbnk] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.google.android.gms.internal.wear_companion.zzbnk] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.gms.internal.wear_companion.zzhrb] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzB(Continuation continuation) {
        zzhqy zzhqyVar;
        if (continuation instanceof zzhqy) {
            zzhqyVar = (zzhqy) continuation;
            int i = zzhqyVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhqyVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhqyVar = new zzhqy(this, continuation);
            }
        }
        Object obj = zzhqyVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = zzhqyVar.zzd;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                zzhrc.zza.zzg(zzhpp.zza);
                zzbnk zzbnkVarZza = zzbnj.zza("WatchConnectionStep::syncLanguageOnWatch");
                zzdsy zzdsyVar = this.zzm;
                zzhqyVar.zza = zzbnkVarZza;
                zzhqyVar.zzd = 1;
                r2 = zzbnkVarZza;
                if (zzdsyVar.zza(zzhqyVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            zzbnk zzbnkVar = (zzbnk) zzhqyVar.zza;
            ResultKt.throwOnFailure(obj);
            r2 = zzbnkVar;
            Unit unit = Unit.INSTANCE;
            r2.zza();
            zzhrc.zza.zzg(zzhpq.zza);
            this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zzg.zza()));
            zzhqyVar.zza = null;
            zzhqyVar.zzd = 2;
        } catch (Throwable th) {
            r2.zza();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzC(Continuation continuation) throws Throwable {
        zzhqu zzhquVar;
        Throwable th;
        zzbnk zzbnkVar;
        if (continuation instanceof zzhqu) {
            zzhquVar = (zzhqu) continuation;
            int i = zzhquVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhquVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhquVar = new zzhqu(this, continuation);
            }
        }
        Object obj = zzhquVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhquVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzhrc.zza.zzg(zzhpr.zza);
            zzbnk zzbnkVarZza = zzbnj.zza("WatchConnectionStep::refreshWatchApi");
            try {
                zzhxi zzhxiVar = this.zze;
                zzhquVar.zza = zzbnkVarZza;
                zzhquVar.zzd = 1;
                if (zzhxiVar.zzb(zzhquVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzbnkVar = zzbnkVarZza;
            } catch (Throwable th2) {
                th = th2;
                zzbnkVar = zzbnkVarZza;
                zzbnkVar.zza();
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbnkVar = (zzbnk) zzhquVar.zza;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                zzbnkVar.zza();
                throw th;
            }
        }
        PairedWatchesBroadcastReceiver.zza.zza(this.zza);
        Unit unit = Unit.INSTANCE;
        zzbnkVar.zza();
        zzhrc.zza.zzg(zzhpv.zza);
        zzgzz zzgzzVar = this.zzb;
        zzhxi zzhxiVar2 = this.zze;
        zzbzc zzbzcVar = this.zzD;
        String str = null;
        if (zzbzcVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
            zzbzcVar = null;
        }
        zzgzzVar.zze(zzhxiVar2.zzh(zzbzcVar.zza(), true));
        if (zzgzzVar.zzd() == null) {
            zzhrc.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhps
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzhrb.zzr(this.zza);
                }
            });
        }
        this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zzh.zza()));
        if (zzgzzVar.zzH()) {
            zzhrc.zza.zzg(zzhpw.zza);
            zzbnk zzbnkVarZza2 = zzbnj.zza("WatchConnectionStep::recordWatchSpecificOptins");
            try {
                String str2 = this.zzy;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
                    str2 = null;
                }
                zzfzy zzfzyVar = new zzfzy(str2, this.zzc, this.zzh, this.zzi);
                WatchSpecificSetting<Boolean> SETTING_COMBINED_LOCATION = LocationApi.SETTING_COMBINED_LOCATION;
                Intrinsics.checkNotNullExpressionValue(SETTING_COMBINED_LOCATION, "SETTING_COMBINED_LOCATION");
                zzfzyVar.set(SETTING_COMBINED_LOCATION, Boolean.valueOf(zzgzzVar.zzf()));
                WatchSpecificSetting SETTING_NETWORK_LOCATION_OPT_IN = LocationApi.zza;
                Intrinsics.checkNotNullExpressionValue(SETTING_NETWORK_LOCATION_OPT_IN, "SETTING_NETWORK_LOCATION_OPT_IN");
                zzfzyVar.set(SETTING_NETWORK_LOCATION_OPT_IN, Boolean.valueOf(zzgzzVar.zzf()));
                zzbnkVarZza2.zza();
                BuildersKt__Builders_commonKt.launch$default(this.zzu, null, null, new zzhqt(this, null), 3, null);
            } catch (Throwable th4) {
                zzbnkVarZza2.zza();
                throw th4;
            }
        } else {
            zzhrc.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhpu
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzhrb.zzs(this.zza);
                }
            });
            zzbpg zzbpgVar = this.zzA;
            String str3 = this.zzy;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
            } else {
                str = str3;
            }
            zzbpgVar.zzb(new WatchConnectionSetupStep.Status.Success(str));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (r8.zzd(r9, r2, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzD(Continuation continuation) {
        zzhqx zzhqxVar;
        zzbyb zzbybVar;
        if (continuation instanceof zzhqx) {
            zzhqxVar = (zzhqx) continuation;
            int i = zzhqxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhqxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhqxVar = new zzhqx(this, continuation);
            }
        }
        Object obj = zzhqxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhqxVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzhrc.zza.zzi(zzhpx.zza);
            zzbzc zzbzcVar = this.zzD;
            if (zzbzcVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                zzbzcVar = null;
            }
            com.google.android.libraries.wear.companion.setup.model.zza zzaVar = this.zzn;
            zzbyb zzbybVarZza = zzbzcVar.zza();
            String strZza = zzbybVarZza.zza();
            ConnectionType zzb = this.zzb.getConnectionUserType().getZzb();
            zzhqxVar.zzd = zzbybVarZza;
            zzhqxVar.zzc = 1;
            if (zzaVar.zza(strZza, zzb, zzhqxVar) != coroutine_suspended) {
                zzbybVar = zzbybVarZza;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        zzbybVar = zzhqxVar.zzd;
        ResultKt.throwOnFailure(obj);
        com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzbVar = this.zzo;
        String strZza2 = zzbybVar.zza();
        WatchSetupStatus watchSetupStatus = WatchSetupStatus.STARTED;
        zzhqxVar.zzd = null;
        zzhqxVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzE(Continuation continuation) {
        zzhqq zzhqqVar;
        final Object objZzi;
        if (continuation instanceof zzhqq) {
            zzhqqVar = (zzhqq) continuation;
            int i = zzhqqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhqqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhqqVar = new zzhqq(this, continuation);
            }
        }
        Object obj = zzhqqVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhqqVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.zzq.zza()) {
                zzhrc.zza.zzg(zzhpy.zza);
                return Unit.INSTANCE;
            }
            zzcwp zzcwpVar = this.zzp;
            String str = this.zzy;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
                str = null;
            }
            zzhqqVar.zzc = 1;
            objZzi = zzcwpVar.zzi(str, zzhqqVar);
            if (objZzi == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzi = ((Result) obj).getZza();
        }
        zzhrc.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhpz
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return "ConsentsPerWatch: migrateToConsentsPerWatch ".concat(Result.m4810toStringimpl(objZzi));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ String zzp(zzhrb zzhrbVar) {
        ConnectionConfiguration connectionConfiguration = zzhrbVar.zzx;
        if (connectionConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionConfig");
            connectionConfiguration = null;
        }
        new StringBuilder(String.valueOf(connectionConfiguration).length() + 34);
        Objects.toString(connectionConfiguration);
        return "Creating ConnectionConfiguration: ".concat(String.valueOf(connectionConfiguration));
    }

    public static /* synthetic */ String zzq(zzhrb zzhrbVar) {
        ConnectionConfiguration connectionConfiguration = zzhrbVar.zzx;
        if (connectionConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionConfig");
            connectionConfiguration = null;
        }
        new StringBuilder(String.valueOf(connectionConfiguration).length() + 30);
        Objects.toString(connectionConfiguration);
        return "Force enabling connection for ".concat(String.valueOf(connectionConfiguration));
    }

    public static /* synthetic */ String zzr(zzhrb zzhrbVar) {
        zzbzc zzbzcVar = zzhrbVar.zzD;
        if (zzbzcVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
            zzbzcVar = null;
        }
        zzbyb zzbybVarZza = zzbzcVar.zza();
        new StringBuilder(zzbybVarZza.toString().length() + 29);
        zzbybVarZza.toString();
        return "No paired watch with address ".concat(zzbybVarZza.toString());
    }

    public static /* synthetic */ String zzs(zzhrb zzhrbVar) {
        boolean zZzH = zzhrbVar.zzb.zzH();
        StringBuilder sb = new StringBuilder(String.valueOf(zZzH).length() + 59);
        sb.append("setupState.hasTosBeenShown is ");
        sb.append(zZzH);
        sb.append(", not recording watch opt ins");
        return sb.toString();
    }

    private final boolean zzt() {
        return (this.zzb.isPhoneSwitching() || this.zzz) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0123, code lost:
    
        if (zzv(r0) == r1) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzu(Continuation continuation) throws Throwable {
        zzhqv zzhqvVar;
        zzbnk zzbnkVarZza;
        Object objZzc;
        final ConnectionConfiguration connectionConfiguration;
        String name;
        zzbnk zzbnkVar;
        Object obj;
        if (continuation instanceof zzhqv) {
            zzhqvVar = (zzhqv) continuation;
            int i = zzhqvVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhqvVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzhqvVar = new zzhqv(this, continuation);
            }
        }
        Object obj2 = zzhqvVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhqvVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            zzbnkVarZza = zzbnj.zza("WatchConnectionStep::checkOldConnectionConfig");
            zzhrc.zza.zzg(zzhpt.zza);
            nkm<ConnectionConfiguration[]> configs = this.zzd.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            zzhqvVar.zza = zzbnkVarZza;
            zzhqvVar.zze = 1;
            objZzc = zzbiy.zzc(configs, zzhqvVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            zzbnkVarZza = (zzbnk) zzhqvVar.zza;
            ResultKt.throwOnFailure(obj2);
            objZzc = ((Result) obj2).getZza();
        } else {
            if (i2 == 2) {
                Object obj3 = zzhqvVar.zza;
                ResultKt.throwOnFailure(obj2);
                objZzc = obj3;
                if (Result.m4803isSuccessimpl(objZzc)) {
                    ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZzc;
                    if (connectionConfigurationArr != null) {
                        for (int i3 = 0; i3 < connectionConfigurationArr.length; i3++) {
                            connectionConfiguration = connectionConfigurationArr[i3];
                            String address = connectionConfiguration.getAddress();
                            zzbzc zzbzcVar = this.zzD;
                            if (zzbzcVar == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                                zzbzcVar = null;
                            }
                            if (Intrinsics.areEqual(address, zzbzcVar.zza().zza())) {
                                break;
                            }
                        }
                    }
                    connectionConfiguration = null;
                    if (connectionConfiguration == null || (name = connectionConfiguration.getName()) == null) {
                        zzhqvVar.zza = objZzc;
                        zzhqvVar.zzb = null;
                        zzhqvVar.zze = 4;
                    } else {
                        zzbnk zzbnkVarZza2 = zzbnj.zza("WatchConnectionStep::removeOldConnectionConfig");
                        try {
                            zzhrc.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhqb
                                @Override // kotlin.jvm.functions.Function0
                                public final /* synthetic */ Object invoke() {
                                    ConnectionConfiguration connectionConfiguration2 = connectionConfiguration;
                                    new StringBuilder(connectionConfiguration2.toString().length() + 37);
                                    connectionConfiguration2.toString();
                                    return "Removing old ConnectionConfiguration ".concat(connectionConfiguration2.toString());
                                }
                            });
                            nkm<Void> nkmVarRemoveConfig = this.zzd.removeConfig(name);
                            Intrinsics.checkNotNullExpressionValue(nkmVarRemoveConfig, "removeConfig(...)");
                            zzhqvVar.zza = objZzc;
                            zzhqvVar.zzb = zzbnkVarZza2;
                            zzhqvVar.zze = 3;
                            if (zzbiy.zzb(nkmVarRemoveConfig, zzhqvVar) != coroutine_suspended) {
                                obj = objZzc;
                                zzbnkVar = zzbnkVarZza2;
                                zzbnkVar.zza();
                                objZzc = obj;
                                zzhqvVar.zza = objZzc;
                                zzhqvVar.zzb = null;
                                zzhqvVar.zze = 4;
                            }
                        } catch (Throwable th) {
                            th = th;
                            zzbnkVar = zzbnkVarZza2;
                            zzbnkVar.zza();
                            throw th;
                        }
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
                return Unit.INSTANCE;
            }
            zzbnkVar = (zzbnk) zzhqvVar.zzb;
            obj = zzhqvVar.zza;
            try {
                ResultKt.throwOnFailure(obj2);
                ((Result) obj2).getZza();
                zzbnkVar.zza();
                objZzc = obj;
                zzhqvVar.zza = objZzc;
                zzhqvVar.zzb = null;
                zzhqvVar.zze = 4;
            } catch (Throwable th2) {
                th = th2;
                zzbnkVar.zza();
                throw th;
            }
        }
        zzbnkVarZza.zza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            zzhrc.zza.zze(zzhqa.zza);
            zzhqvVar.zza = objZzc;
            zzhqvVar.zze = 2;
            if (zzv(zzhqvVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0149, code lost:
    
        if (zzw(r0) != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @SuppressLint({"RestrictedApi", "MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzv(Continuation continuation) {
        zzhqn zzhqnVar;
        zzbnk zzbnkVarZza;
        Object objZzb;
        Object obj;
        Object objM4798errorOrNullimpl;
        if (continuation instanceof zzhqn) {
            zzhqnVar = (zzhqn) continuation;
            int i = zzhqnVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhqnVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhqnVar = new zzhqn(this, continuation);
            }
        }
        Object obj2 = zzhqnVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhqnVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            zzgzz zzgzzVar = this.zzb;
            zzbnkVarZza = zzbnj.zza("WatchConnectionStep::createConnectionConfig");
            boolean z = !zzgzzVar.zzu();
            ConnectionConfiguration.Builder builder = ConnectionConfiguration.builder();
            zzbzc zzbzcVar = this.zzD;
            ConnectionConfiguration connectionConfiguration = null;
            if (zzbzcVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                zzbzcVar = null;
            }
            ConnectionConfiguration.Builder name = builder.setName(zzbzcVar.zzb());
            zzbzc zzbzcVar2 = this.zzD;
            if (zzbzcVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                zzbzcVar2 = null;
            }
            ConnectionConfiguration.Builder dataItemSyncEnabled = name.setAddress(zzbzcVar2.zza().zza()).setType(5).setRole(1).setConnectionEnabled(true).setDataItemSyncEnabled(z);
            if (com.google.android.libraries.wear.companion.setup.model.zzb.zza(zzgzzVar.getConnectionUserType())) {
                final ConnectionParams connectionParamsZzb = zzcuy.zzb(zzcuy.zza(zzgzzVar.getConnectionUserType().getZzb(), true), zzgzzVar.zzD());
                zzhrc.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhqc
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        ConnectionParams connectionParams = connectionParamsZzb;
                        new StringBuilder(connectionParams.toString().length() + 26);
                        connectionParams.toString();
                        return "Setting ConnectionParams: ".concat(connectionParams.toString());
                    }
                });
                dataItemSyncEnabled.setRestrictions(zzcuy.zzd(connectionParamsZzb));
            }
            ConnectionConfiguration.Builder maxSupportedRemoteAndroidSdkVersion = dataItemSyncEnabled.setMaxSupportedRemoteAndroidSdkVersion(35);
            ConnectConfiguration connectConfiguration = this.zzr;
            ConnectionConfiguration.Builder skipConnectingIfDeviceNotBonded = maxSupportedRemoteAndroidSdkVersion.setSkipConnectingIfDeviceNotBonded(connectConfiguration.getSkipConnectIfNotBonded());
            if (!zzcpw.zza(this.zzs, 251500000L)) {
                skipConnectingIfDeviceNotBonded.setRemoveConnectionWhenBondRemovedByUser(connectConfiguration.getRemoveConnectionConfigurationIfBondRemovedByUser());
            }
            ConnectionConfiguration connectionConfigurationBuild = skipConnectingIfDeviceNotBonded.build();
            Intrinsics.checkNotNullExpressionValue(connectionConfigurationBuild, "build(...)");
            this.zzx = connectionConfigurationBuild;
            zzhrc.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhqd
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzhrb.zzp(this.zza);
                }
            });
            ConnectionClient connectionClient = this.zzd;
            ConnectionConfiguration connectionConfiguration2 = this.zzx;
            if (connectionConfiguration2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connectionConfig");
            } else {
                connectionConfiguration = connectionConfiguration2;
            }
            nkm<Void> nkmVarPutConfig = connectionClient.putConfig(connectionConfiguration);
            Intrinsics.checkNotNullExpressionValue(nkmVarPutConfig, "putConfig(...)");
            zzhqnVar.zza = zzbnkVarZza;
            zzhqnVar.zzd = 1;
            objZzb = zzbiy.zzb(nkmVarPutConfig, zzhqnVar);
            if (objZzb != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = zzhqnVar.zza;
            ResultKt.throwOnFailure(obj2);
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj);
            if (objM4798errorOrNullimpl != null) {
                zzhrc.zza.zzd((Exception) objM4798errorOrNullimpl, zzhqf.zza);
                this.zzA.zzb(new WatchConnectionSetupStep.Status.Failed(WatchConnectionSetupStep.Error.API_ERROR));
                this.zzj.zze(this, zzbpm.zzb, false);
            }
            return Unit.INSTANCE;
        }
        zzbnkVarZza = (zzbnk) zzhqnVar.zza;
        ResultKt.throwOnFailure(obj2);
        objZzb = ((Result) obj2).getZza();
        zzbnkVarZza.zza();
        if (Result.m4803isSuccessimpl(objZzb)) {
            zzhrc.zza.zzg(zzhqe.zza);
            this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zza.zza()));
            zzhqnVar.zza = objZzb;
            zzhqnVar.zzd = 2;
        }
        obj = objZzb;
        objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj);
        if (objM4798errorOrNullimpl != null) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0147, code lost:
    
        if (zzx(r3) != r4) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a9, code lost:
    
        if (r0 == r4) goto L74;
     */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0202: INVOKE (r14 I:com.google.android.gms.internal.wear_companion.zzbnk) VIRTUAL call: com.google.android.gms.internal.wear_companion.zzbnk.zza():void A[MD:():void (m)], block:B:78:0x0202 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[Catch: all -> 0x004f, TRY_ENTER, TryCatch #0 {all -> 0x004f, blocks: (B:15:0x0041, B:65:0x01ab, B:67:0x01b1, B:70:0x01c2, B:72:0x01c8, B:73:0x01d3, B:32:0x00aa, B:35:0x00c9, B:36:0x00d6, B:38:0x00dc, B:40:0x00e5, B:42:0x00ef, B:43:0x00f5, B:49:0x010d, B:51:0x0113, B:53:0x0149, B:56:0x014f, B:60:0x0170, B:62:0x0182, B:63:0x0188, B:46:0x0106, B:75:0x01db, B:22:0x0068, B:25:0x0074, B:28:0x0086), top: B:80:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9 A[Catch: all -> 0x004f, TryCatch #0 {all -> 0x004f, blocks: (B:15:0x0041, B:65:0x01ab, B:67:0x01b1, B:70:0x01c2, B:72:0x01c8, B:73:0x01d3, B:32:0x00aa, B:35:0x00c9, B:36:0x00d6, B:38:0x00dc, B:40:0x00e5, B:42:0x00ef, B:43:0x00f5, B:49:0x010d, B:51:0x0113, B:53:0x0149, B:56:0x014f, B:60:0x0170, B:62:0x0182, B:63:0x0188, B:46:0x0106, B:75:0x01db, B:22:0x0068, B:25:0x0074, B:28:0x0086), top: B:80:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc A[Catch: all -> 0x004f, TryCatch #0 {all -> 0x004f, blocks: (B:15:0x0041, B:65:0x01ab, B:67:0x01b1, B:70:0x01c2, B:72:0x01c8, B:73:0x01d3, B:32:0x00aa, B:35:0x00c9, B:36:0x00d6, B:38:0x00dc, B:40:0x00e5, B:42:0x00ef, B:43:0x00f5, B:49:0x010d, B:51:0x0113, B:53:0x0149, B:56:0x014f, B:60:0x0170, B:62:0x0182, B:63:0x0188, B:46:0x0106, B:75:0x01db, B:22:0x0068, B:25:0x0074, B:28:0x0086), top: B:80:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0182 A[Catch: all -> 0x004f, TryCatch #0 {all -> 0x004f, blocks: (B:15:0x0041, B:65:0x01ab, B:67:0x01b1, B:70:0x01c2, B:72:0x01c8, B:73:0x01d3, B:32:0x00aa, B:35:0x00c9, B:36:0x00d6, B:38:0x00dc, B:40:0x00e5, B:42:0x00ef, B:43:0x00f5, B:49:0x010d, B:51:0x0113, B:53:0x0149, B:56:0x014f, B:60:0x0170, B:62:0x0182, B:63:0x0188, B:46:0x0106, B:75:0x01db, B:22:0x0068, B:25:0x0074, B:28:0x0086), top: B:80:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c8 A[Catch: all -> 0x004f, TryCatch #0 {all -> 0x004f, blocks: (B:15:0x0041, B:65:0x01ab, B:67:0x01b1, B:70:0x01c2, B:72:0x01c8, B:73:0x01d3, B:32:0x00aa, B:35:0x00c9, B:36:0x00d6, B:38:0x00dc, B:40:0x00e5, B:42:0x00ef, B:43:0x00f5, B:49:0x010d, B:51:0x0113, B:53:0x0149, B:56:0x014f, B:60:0x0170, B:62:0x0182, B:63:0x0188, B:46:0x0106, B:75:0x01db, B:22:0x0068, B:25:0x0074, B:28:0x0086), top: B:80:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01db A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #0 {all -> 0x004f, blocks: (B:15:0x0041, B:65:0x01ab, B:67:0x01b1, B:70:0x01c2, B:72:0x01c8, B:73:0x01d3, B:32:0x00aa, B:35:0x00c9, B:36:0x00d6, B:38:0x00dc, B:40:0x00e5, B:42:0x00ef, B:43:0x00f5, B:49:0x010d, B:51:0x0113, B:53:0x0149, B:56:0x014f, B:60:0x0170, B:62:0x0182, B:63:0x0188, B:46:0x0106, B:75:0x01db, B:22:0x0068, B:25:0x0074, B:28:0x0086), top: B:80:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01a9 -> B:65:0x01ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x01bf -> B:70:0x01c2). Please report as a decompilation issue!!! */
    @SuppressLint({"RestrictedApi", "MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzw(Continuation continuation) {
        zzhqo zzhqoVar;
        zzbnk zzbnkVarZza;
        zzbnk zzbnkVarZza2;
        zzbnk zzbnkVar;
        int i;
        int i2;
        int i3;
        zzbnk zzbnkVar2;
        Object obj;
        ConnectionConfiguration connectionConfiguration;
        char c;
        Object objZzb;
        Object objCreateFailure;
        final ConnectionConfiguration connectionConfiguration2;
        int i4 = 1;
        if (continuation instanceof zzhqo) {
            zzhqoVar = (zzhqo) continuation;
            int i5 = zzhqoVar.zzh;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zzhqoVar.zzh = i5 - Integer.MIN_VALUE;
            } else {
                zzhqoVar = new zzhqo(this, continuation);
            }
        }
        Object obj2 = zzhqoVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = zzhqoVar.zzh;
        char c2 = 4;
        try {
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj2);
                zzhrc.zza.zzg(zzhqg.zza);
                zzbnkVarZza2 = zzbnj.zza("WatchConnectionStep::findConnectionConfig");
                zzbnkVar = zzbnkVarZza2;
                i = 20;
                i2 = 0;
                if (i2 < i) {
                }
            } else if (i6 == 1) {
                i2 = zzhqoVar.zze;
                i = zzhqoVar.zzd;
                zzbnkVarZza2 = (zzbnk) zzhqoVar.zzb;
                zzbnkVar = (zzbnk) zzhqoVar.zza;
                ResultKt.throwOnFailure(obj2);
                objCreateFailure = ((Result) obj2).getZza();
                if (objCreateFailure == null) {
                }
                if (Result.m4803isSuccessimpl(objCreateFailure)) {
                }
            } else {
                if (i6 == 2) {
                    zzbnkVar = (zzbnk) zzhqoVar.zza;
                    ResultKt.throwOnFailure(obj2);
                    Unit unit = Unit.INSTANCE;
                    zzbnkVar.zza();
                    return unit;
                }
                if (i6 == 3) {
                    i2 = zzhqoVar.zze;
                    i = zzhqoVar.zzd;
                    obj = zzhqoVar.zzc;
                    zzbnkVar2 = (zzbnk) zzhqoVar.zzb;
                    zzbnkVar = (zzbnk) zzhqoVar.zza;
                    ResultKt.throwOnFailure(obj2);
                    i3 = 1;
                    zzhrc.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhpb
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            return zzhrb.zzq(this.zza);
                        }
                    });
                    ConnectionClient connectionClient = this.zzd;
                    connectionConfiguration = this.zzx;
                    if (connectionConfiguration == null) {
                    }
                    String name = connectionConfiguration.getName();
                    Intrinsics.checkNotNull(name);
                    nkm<Void> nkmVarEnableConnection = connectionClient.enableConnection(name);
                    Intrinsics.checkNotNullExpressionValue(nkmVarEnableConnection, "enableConnection(...)");
                    zzhqoVar.zza = zzbnkVar;
                    zzhqoVar.zzb = zzbnkVar2;
                    zzhqoVar.zzc = obj;
                    zzhqoVar.zzd = i;
                    zzhqoVar.zze = i2;
                    c = 4;
                    zzhqoVar.zzh = 4;
                    objZzb = zzbiy.zzb(nkmVarEnableConnection, zzhqoVar);
                } else {
                    if (i6 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = zzhqoVar.zze;
                    i = zzhqoVar.zzd;
                    obj = zzhqoVar.zzc;
                    zzbnkVar2 = (zzbnk) zzhqoVar.zzb;
                    zzbnkVar = (zzbnk) zzhqoVar.zza;
                    ResultKt.throwOnFailure(obj2);
                    objZzb = ((Result) obj2).getZza();
                    i3 = 1;
                    c = 4;
                    Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
                    if (objM4798errorOrNullimpl != null) {
                        zzhrc.zza.zzf((Exception) objM4798errorOrNullimpl, zzhpc.zza);
                    }
                    objCreateFailure = obj;
                    zzbnkVarZza2 = zzbnkVar2;
                    Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objCreateFailure);
                    if (objM4798errorOrNullimpl2 != null) {
                        zzhrc.zza.zzd((Exception) objM4798errorOrNullimpl2, zzhpd.zza);
                    }
                    i2++;
                    c2 = c;
                    i4 = i3;
                    if (i2 < i) {
                        nkm<ConnectionConfiguration[]> configs = this.zzd.getConfigs();
                        Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
                        zzhqoVar.zza = zzbnkVar;
                        zzhqoVar.zzb = zzbnkVarZza2;
                        zzhqoVar.zzc = null;
                        zzhqoVar.zzd = i;
                        zzhqoVar.zze = i2;
                        zzhqoVar.zzh = i4;
                        objCreateFailure = zzbiy.zzc(configs, zzhqoVar);
                        if (objCreateFailure != coroutine_suspended) {
                            if (objCreateFailure == null) {
                                objCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
                            }
                            if (Result.m4803isSuccessimpl(objCreateFailure)) {
                                i3 = i4;
                                c = c2;
                                Object objM4798errorOrNullimpl22 = Result.m4798errorOrNullimpl(objCreateFailure);
                                if (objM4798errorOrNullimpl22 != null) {
                                }
                                i2++;
                                c2 = c;
                                i4 = i3;
                                if (i2 < i) {
                                    Unit unit2 = Unit.INSTANCE;
                                    zzbnkVar.zza();
                                    zzhrc.zza.zzc(zzhoy.zza);
                                    this.zzj.zze(this, zzbpm.zzc, false);
                                    this.zzA.zzb(new WatchConnectionSetupStep.Status.Failed(WatchConnectionSetupStep.Error.API_ERROR));
                                    return Unit.INSTANCE;
                                }
                            } else {
                                ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objCreateFailure;
                                int length = connectionConfigurationArr.length;
                                i3 = i4;
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= length) {
                                        connectionConfiguration2 = null;
                                        break;
                                    }
                                    ConnectionConfiguration connectionConfiguration3 = connectionConfigurationArr[i7];
                                    String address = connectionConfiguration3.getAddress();
                                    zzbzc zzbzcVar = this.zzD;
                                    if (zzbzcVar == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                                        zzbzcVar = null;
                                    }
                                    if (Intrinsics.areEqual(address, zzbzcVar.zza().zza())) {
                                        connectionConfiguration2 = connectionConfiguration3;
                                        break;
                                    }
                                    i7++;
                                }
                                if (connectionConfiguration2 == null || !connectionConfiguration2.isConnected()) {
                                    zzhrc.zza.zzg(zzhoz.zza);
                                    zzhqoVar.zza = zzbnkVar;
                                    zzhqoVar.zzb = zzbnkVarZza2;
                                    zzhqoVar.zzc = objCreateFailure;
                                    zzhqoVar.zzd = i;
                                    zzhqoVar.zze = i2;
                                    zzhqoVar.zzh = 3;
                                    if (DelayKt.delay(5000L, zzhqoVar) != coroutine_suspended) {
                                        zzbnkVar2 = zzbnkVarZza2;
                                        obj = objCreateFailure;
                                        zzhrc.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhpb
                                            @Override // kotlin.jvm.functions.Function0
                                            public final /* synthetic */ Object invoke() {
                                                return zzhrb.zzq(this.zza);
                                            }
                                        });
                                        ConnectionClient connectionClient2 = this.zzd;
                                        connectionConfiguration = this.zzx;
                                        if (connectionConfiguration == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("connectionConfig");
                                            connectionConfiguration = null;
                                        }
                                        String name2 = connectionConfiguration.getName();
                                        Intrinsics.checkNotNull(name2);
                                        nkm<Void> nkmVarEnableConnection2 = connectionClient2.enableConnection(name2);
                                        Intrinsics.checkNotNullExpressionValue(nkmVarEnableConnection2, "enableConnection(...)");
                                        zzhqoVar.zza = zzbnkVar;
                                        zzhqoVar.zzb = zzbnkVar2;
                                        zzhqoVar.zzc = obj;
                                        zzhqoVar.zzd = i;
                                        zzhqoVar.zze = i2;
                                        c = 4;
                                        zzhqoVar.zzh = 4;
                                        objZzb = zzbiy.zzb(nkmVarEnableConnection2, zzhqoVar);
                                    }
                                } else {
                                    zzbnkVarZza2.zza();
                                    zzhrc.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhpa
                                        @Override // kotlin.jvm.functions.Function0
                                        public final /* synthetic */ Object invoke() {
                                            ConnectionConfiguration connectionConfiguration4 = connectionConfiguration2;
                                            new StringBuilder(connectionConfiguration4.toString().length() + 31);
                                            connectionConfiguration4.toString();
                                            return "Found connected configuration: ".concat(connectionConfiguration4.toString());
                                        }
                                    });
                                    this.zzx = connectionConfiguration2;
                                    this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zzb.zza()));
                                    String peerNodeId = connectionConfiguration2.getPeerNodeId();
                                    Intrinsics.checkNotNull(peerNodeId);
                                    this.zzy = peerNodeId;
                                    zzhqoVar.zza = zzbnkVar;
                                    zzhqoVar.zzb = null;
                                    zzhqoVar.zzh = 2;
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                }
            }
        } catch (Throwable th) {
            zzbnkVarZza.zza();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0132, code lost:
    
        if (zzy(r2) != r3) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.google.android.gms.internal.wear_companion.zzhrb] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.android.gms.internal.wear_companion.zzbnk] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.gms.internal.wear_companion.zzbnk] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzx(Continuation continuation) {
        zzhra zzhraVar;
        zzbnk zzbnkVarZza;
        Unit unit;
        String str;
        zzgfy zzgfyVar;
        if (continuation instanceof zzhra) {
            zzhraVar = (zzhra) continuation;
            int i = zzhraVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhraVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhraVar = new zzhra(this, continuation);
            }
        }
        Object obj = zzhraVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r4 = zzhraVar.zzd;
        try {
            if (r4 == 0) {
                ResultKt.throwOnFailure(obj);
                zzhrc.zza.zzg(zzhpe.zza);
                zzbnkVarZza = zzbnj.zza("WatchConnectionStep::waitForWatchReady");
                zzhraVar.zza = zzbnkVarZza;
                zzhraVar.zzd = 1;
                if (zzgps.zzb(this.zzC, this.zzb)) {
                    this.zzf.zzh();
                    Job job = this.zzw;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.zzw = BuildersKt__Builders_commonKt.launch$default(this.zzu, null, null, new zzhqm(this, null), 3, null);
                    unit = Unit.INSTANCE;
                } else {
                    zzhrc.zza.zze(zzhph.zza);
                    unit = Unit.INSTANCE;
                }
                if (unit != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (r4 == 1) {
                zzbnkVarZza = (zzbnk) zzhraVar.zza;
                ResultKt.throwOnFailure(obj);
            } else {
                if (r4 == 2) {
                    zzbnk zzbnkVar = (zzbnk) zzhraVar.zza;
                    ResultKt.throwOnFailure(obj);
                    r4 = zzbnkVar;
                    Unit unit2 = Unit.INSTANCE;
                    r4.zza();
                    zzhrc.zza.zzg(zzhpg.zza);
                    zzhao zzhaoVar = this.zzk;
                    str = this.zzy;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
                        str = null;
                    }
                    zzhaoVar.zzb(str);
                    this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zzc.zza()));
                    zzhrc.zza.zzg(zzhpf.zza);
                    zzgfyVar = this.zzf;
                    zzhraVar.zza = null;
                    zzhraVar.zzd = 4;
                    if (zzgfyVar.zzm(zzhraVar) != coroutine_suspended) {
                        zzhraVar.zzd = 5;
                    }
                    return coroutine_suspended;
                }
                if (r4 == 3) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (r4 != 4) {
                    if (r4 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                zzhraVar.zzd = 5;
            }
            zzgfy zzgfyVar2 = this.zzf;
            String str2 = this.zzy;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
                str2 = null;
            }
            zzbzc zzbzcVar = this.zzD;
            if (zzbzcVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                zzbzcVar = null;
            }
            String strZza = zzbzcVar.zza().zza();
            zzgfx zzgfxVar = zzgfy.zza;
            zzgfyVar2.zzg(str2, strZza, new zzgfz(false, false, false, false, 15, null));
            zzhraVar.zza = zzbnkVarZza;
            zzhraVar.zzd = 2;
            r4 = zzbnkVarZza;
            if (zzgfyVar2.zzi(zzhraVar) != coroutine_suspended) {
                Unit unit22 = Unit.INSTANCE;
                r4.zza();
                zzhrc.zza.zzg(zzhpg.zza);
                zzhao zzhaoVar2 = this.zzk;
                str = this.zzy;
                if (str == null) {
                }
                zzhaoVar2.zzb(str);
                this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zzc.zza()));
                zzhrc.zza.zzg(zzhpf.zza);
                zzgfyVar = this.zzf;
                zzhraVar.zza = null;
                zzhraVar.zzd = 4;
                if (zzgfyVar.zzm(zzhraVar) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            r4.zza();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0090, code lost:
    
        if (zzz(r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzy(Continuation continuation) throws Throwable {
        zzhqp zzhqpVar;
        zzbnk zzbnkVar;
        zzgzz zzgzzVar;
        if (continuation instanceof zzhqp) {
            zzhqpVar = (zzhqp) continuation;
            int i = zzhqpVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhqpVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzhqpVar = new zzhqp(this, continuation);
            }
        }
        Object obj = zzhqpVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhqpVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzhrc.zza.zzg(zzhpj.zza);
            zzbnk zzbnkVarZza = zzbnj.zza("WatchConnectionStep::getSetupCapabilities");
            try {
                zzgzzVar = this.zzb;
                zzgfy zzgfyVar = this.zzf;
                zzhqpVar.zza = zzbnkVarZza;
                zzhqpVar.zzb = zzgzzVar;
                zzhqpVar.zze = 1;
                Object objZzk = zzgfyVar.zzk(zzhqpVar);
                if (objZzk != coroutine_suspended) {
                    zzbnkVar = zzbnkVarZza;
                    obj = objZzk;
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                th = th;
                zzbnkVar = zzbnkVarZza;
                zzbnkVar.zza();
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        zzgzzVar = (zzgzz) zzhqpVar.zzb;
        zzbnkVar = (zzbnk) zzhqpVar.zza;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Throwable th2) {
            th = th2;
            zzbnkVar.zza();
            throw th;
        }
        zzgzzVar.zzY(zzipa.zza((Collection) obj));
        Unit unit = Unit.INSTANCE;
        zzbnkVar.zza();
        this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zzd.zza()));
        zzhqpVar.zza = null;
        zzhqpVar.zzb = null;
        zzhqpVar.zze = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e0, code lost:
    
        if (zzA(r0) == r1) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0119 A[Catch: all -> 0x0136, TryCatch #0 {all -> 0x0136, blocks: (B:58:0x0105, B:60:0x0119, B:65:0x0138, B:53:0x00ed, B:55:0x00f3, B:56:0x00f9), top: B:74:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0138 A[Catch: all -> 0x0136, TRY_LEAVE, TryCatch #0 {all -> 0x0136, blocks: (B:58:0x0105, B:60:0x0119, B:65:0x0138, B:53:0x00ed, B:55:0x00f3, B:56:0x00f9), top: B:74:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzz(Continuation continuation) throws Throwable {
        zzhqw zzhqwVar;
        final ConnectionType zzb;
        final zzakr zzakrVar;
        zzbnk zzbnkVarZza;
        Throwable th;
        zzbnk zzbnkVar;
        Object objZza;
        final SuccessOrFailure successOrFailure;
        if (continuation instanceof zzhqw) {
            zzhqwVar = (zzhqw) continuation;
            int i = zzhqwVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhqwVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzhqwVar = new zzhqw(this, continuation);
            }
        }
        Object obj = zzhqwVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhqwVar.zze;
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i2 != 3) {
                if (i2 != 4 && i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzbnkVar = (zzbnk) zzhqwVar.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    zzbnkVar.zza();
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    zzbnkVar.zza();
                    throw th;
                }
            }
            zzbnk zzbnkVar2 = (zzbnk) zzhqwVar.zzb;
            ConnectionType connectionType = (ConnectionType) zzhqwVar.zza;
            try {
                ResultKt.throwOnFailure(obj);
                objZza = obj;
                zzbnkVarZza = zzbnkVar2;
                zzb = connectionType;
                successOrFailure = (SuccessOrFailure) objZza;
                zzhrc.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhpm
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        boolean zIsSuccess = successOrFailure.isSuccess();
                        ConnectionType connectionType2 = zzb;
                        StringBuilder sb = new StringBuilder(String.valueOf(connectionType2).length() + 53 + String.valueOf(zIsSuccess).length());
                        sb.append("setting tether config, connection type: ");
                        sb.append(connectionType2);
                        sb.append(", succeeded: ");
                        sb.append(zIsSuccess);
                        return sb.toString();
                    }
                });
                if (!successOrFailure.isSuccess()) {
                    this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zze.zza()));
                    zzhqwVar.zza = zzbnkVarZza;
                    zzhqwVar.zzb = null;
                    zzhqwVar.zze = 5;
                    if (zzA(zzhqwVar) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                this.zzA.zzb(new WatchConnectionSetupStep.Status.Failed(WatchConnectionSetupStep.Error.UNKNOWN));
                zzbnkVar = zzbnkVarZza;
                Unit unit2 = Unit.INSTANCE;
                zzbnkVar.zza();
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                zzbnkVar = zzbnkVar2;
                zzbnkVar.zza();
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        zzgzz zzgzzVar = this.zzb;
        zzb = zzgzzVar.getConnectionUserType().getZzb();
        int i3 = zzhqi.zza[zzb.ordinal()];
        if (i3 == 1) {
            zzakrVar = null;
        } else if (i3 == 2) {
            zzakrVar = zzakr.TETHER_CONFIG;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            zzakrVar = zzakr.RESTRICTED_CONNECTIVITY;
        }
        if (zzakrVar != null && !zzgzzVar.zzX().contains(zzakrVar)) {
            zzhrc.zza.zzc(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhpk
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzakr zzakrVar2 = zzakrVar;
                    int length = zzakrVar2.toString().length();
                    ConnectionType connectionType2 = zzb;
                    StringBuilder sb = new StringBuilder(length + 32 + String.valueOf(connectionType2).length() + 17);
                    sb.append(zzakrVar2);
                    sb.append(" is required for ConnectionType ");
                    sb.append(connectionType2);
                    sb.append(", but not present");
                    return sb.toString();
                }
            });
            this.zzA.zzb(new WatchConnectionSetupStep.Status.Failed(WatchConnectionSetupStep.Error.SYSTEM_UPDATE_REQUIRED));
            return Unit.INSTANCE;
        }
        if (zzgzzVar.zzX().contains(zzakr.TETHER_CONFIG)) {
            zzbnkVarZza = zzbnj.zza("WatchConnectionStep::setTetherConfigOnWatch");
            try {
                zzhtn zzhtnVar = this.zzl;
                String str = this.zzy;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
                    str = null;
                }
                zzhqwVar.zza = zzb;
                zzhqwVar.zzb = zzbnkVarZza;
                zzhqwVar.zze = 3;
                objZza = zzhtnVar.zza(str, zzb, zzhqwVar);
                if (objZza != coroutine_suspended) {
                    successOrFailure = (SuccessOrFailure) objZza;
                    zzhrc.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhpm
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            boolean zIsSuccess = successOrFailure.isSuccess();
                            ConnectionType connectionType2 = zzb;
                            StringBuilder sb = new StringBuilder(String.valueOf(connectionType2).length() + 53 + String.valueOf(zIsSuccess).length());
                            sb.append("setting tether config, connection type: ");
                            sb.append(connectionType2);
                            sb.append(", succeeded: ");
                            sb.append(zIsSuccess);
                            return sb.toString();
                        }
                    });
                    if (!successOrFailure.isSuccess()) {
                    }
                    zzbnkVar = zzbnkVarZza;
                    Unit unit22 = Unit.INSTANCE;
                    zzbnkVar.zza();
                    return Unit.INSTANCE;
                }
            } catch (Throwable th4) {
                th = th4;
                zzbnkVar = zzbnkVarZza;
                zzbnkVar.zza();
                throw th;
            }
        } else {
            zzhrc.zza.zzj(zzhpl.zza);
            this.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(zzhow.zze.zza()));
            zzhqwVar.zze = 2;
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void cleanup() {
        Job job = this.zzw;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep
    public final void finish() {
        if (!(this.zzA.zza() instanceof WatchConnectionSetupStep.Status.Success)) {
            this.zzj.zze(this, zzbpm.zzf, true);
            throw new IllegalStateException("Step not in Success state yet, cannot be finished");
        }
        this.zzz = true;
        zzhrc.zza.zzg(zzhpi.zza);
        StepCompletionProvider stepCompletionProvider = this.zzt;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep
    public final ValueStream<WatchConnectionSetupStep.Status> getStatus() {
        return this.zzB;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return zzt();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzhrc.zza.zzg(zzhqh.zza);
        this.zzt = stepCompletionProvider;
        zzbzc zzbzcVarZzao = this.zzb.zzao();
        Intrinsics.checkNotNull(zzbzcVarZzao);
        this.zzD = zzbzcVarZzao;
        this.zzv = BuildersKt__Builders_commonKt.launch$default(this.zzu, null, null, new zzhqr(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        Job job = this.zzv;
        if (job == null || !job.isActive()) {
            return;
        }
        zzhrc.zza.zze(zzhox.zza);
        Job job2 = this.zzv;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.zzj.zze(this, zzbpm.zze, false);
    }

    public final String toString() {
        boolean zZzt = zzt();
        Object objZza = this.zzA.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zZzt).length() + 44 + String.valueOf(objZza).length() + 1);
        sb.append("WatchConnectionSetupStep(available=");
        sb.append(zZzt);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
