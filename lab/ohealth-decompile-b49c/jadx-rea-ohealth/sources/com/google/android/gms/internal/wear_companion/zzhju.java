package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.media3.common.C;
import com.google.android.clockwork.api.common.settings.LocationApi;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.init.configuration.ConnectConfiguration;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import com.google.android.libraries.wear.companion.watch.impl.PairedWatchesBroadcastReceiver;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Objects;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzhju extends PhoneSwitchingSetupStep {
    private final Context zza;
    private final zzgzz zzb;
    private final a zzc;
    private final zzcpx zzd;
    private final zzhxi zze;
    private final zzhwh zzf;
    private final zzbuo zzg;
    private final CoroutineDispatcher zzh;
    private final zzgnx zzi;
    private final ConnectConfiguration zzj;
    private final com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzk;
    private final zzfld zzl;
    private final PackageManager zzm;
    private StepCompletionProvider zzn;
    private ConnectionConfiguration zzo;
    private String zzp;
    private boolean zzq;
    private final CoroutineScope zzr;
    private Job zzs;
    private Job zzt;
    private final zzbpg zzu;
    private final ValueStream zzv;
    private final zzdrl zzw;
    private zzbzc zzx;

    public zzhju(Context appContext, zzgzz setupState, a settingManager, zzcpx connectionManager, zzhxi watchApi, zzhwh timeSyncManager, zzbuo auditRecording, CoroutineDispatcher mainDispatcher, zzgnx zzgnxVar, ConnectConfiguration connectConfiguration, com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb watchSetupStatusModel, zzdrl featureFlags, zzfld cloudSyncManager, PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(timeSyncManager, "timeSyncManager");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(watchSetupStatusModel, "watchSetupStatusModel");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(cloudSyncManager, "cloudSyncManager");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        this.zza = appContext;
        this.zzb = setupState;
        this.zzc = settingManager;
        this.zzd = connectionManager;
        this.zze = watchApi;
        this.zzf = timeSyncManager;
        this.zzg = auditRecording;
        this.zzh = mainDispatcher;
        this.zzi = zzgnxVar;
        this.zzj = connectConfiguration;
        this.zzk = watchSetupStatusModel;
        this.zzw = featureFlags;
        this.zzl = cloudSyncManager;
        this.zzm = packageManager;
        this.zzr = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        zzbpg zzbpgVar = new zzbpg(PhoneSwitchingSetupStep.Status.NotStarted.INSTANCE);
        this.zzu = zzbpgVar;
        this.zzv = zzbpgVar.zzc();
    }

    public static /* synthetic */ String zzk(zzhju zzhjuVar) {
        ConnectionConfiguration connectionConfiguration = zzhjuVar.zzo;
        if (connectionConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionConfig");
            connectionConfiguration = null;
        }
        new StringBuilder(String.valueOf(connectionConfiguration).length() + 34);
        Objects.toString(connectionConfiguration);
        return "Creating ConnectionConfiguration: ".concat(String.valueOf(connectionConfiguration));
    }

    public static /* synthetic */ String zzl(zzhju zzhjuVar) {
        ConnectionConfiguration connectionConfiguration = zzhjuVar.zzo;
        if (connectionConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionConfig");
            connectionConfiguration = null;
        }
        new StringBuilder(String.valueOf(connectionConfiguration).length() + 30);
        Objects.toString(connectionConfiguration);
        return "Force enabling connection for ".concat(String.valueOf(connectionConfiguration));
    }

    public static /* synthetic */ String zzm(zzhju zzhjuVar) {
        zzbzc zzbzcVar = zzhjuVar.zzx;
        if (zzbzcVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
            zzbzcVar = null;
        }
        zzbyb zzbybVarZza = zzbzcVar.zza();
        new StringBuilder(zzbybVarZza.toString().length() + 29);
        zzbybVarZza.toString();
        return "No paired watch with address ".concat(zzbybVarZza.toString());
    }

    private final boolean zzo() {
        return this.zzb.isPhoneSwitching() && !this.zzq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzp(Continuation continuation) {
        zzhjv.zza.zzi(zzhit.zza);
        zzbzc zzbzcVar = this.zzx;
        if (zzbzcVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
            zzbzcVar = null;
        }
        Object objZzd = this.zzk.zzd(zzbzcVar.zza().zza(), WatchSetupStatus.STARTED, continuation);
        return objZzd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzd : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012c, code lost:
    
        if (zzr(r0) == r1) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:19:0x0049, B:46:0x00ea, B:48:0x00f0, B:43:0x00c6), top: B:65:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0113 A[PHI: r2
  0x0113: PHI (r2v17 java.lang.Object) = (r2v5 java.lang.Object), (r2v14 java.lang.Object), (r2v22 java.lang.Object) binds: [B:56:0x0112, B:54:0x010f, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.google.android.gms.internal.wear_companion.zzhju] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.wear_companion.zzbnk] */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.google.android.gms.internal.wear_companion.zzbnk] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzq(Continuation continuation) {
        zzhjs zzhjsVar;
        zzbnk zzbnkVarZza;
        Object objZza;
        Object obj;
        final ConnectionConfiguration connectionConfiguration;
        Object obj2;
        Object zza;
        Object objM4798errorOrNullimpl;
        Object objM4798errorOrNullimpl2;
        if (continuation instanceof zzhjs) {
            zzhjsVar = (zzhjs) continuation;
            int i = zzhjsVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhjsVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzhjsVar = new zzhjs(this, continuation);
            }
        }
        Object obj3 = zzhjsVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = zzhjsVar.zze;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj3);
                zzbnkVarZza = zzbnj.zza("PhoneSwitchingStep::checkOldConnectionConfig");
                zzhjv.zza.zzg(zzhiu.zza);
                zzcpx zzcpxVar = this.zzd;
                zzhjsVar.zza = zzbnkVarZza;
                zzhjsVar.zze = 1;
                objZza = zzcpxVar.zza(zzhjsVar);
                if (objZza != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    if (r2 != 3) {
                        if (r2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj3);
                        return Unit.INSTANCE;
                    }
                    obj = zzhjsVar.zza;
                    ResultKt.throwOnFailure(obj3);
                    objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(obj);
                    if (objM4798errorOrNullimpl2 != null) {
                        zzhjv.zza.zzf((Exception) objM4798errorOrNullimpl2, zzhiv.zza);
                        zzhjsVar.zza = obj;
                        zzhjsVar.zze = 4;
                    }
                    return Unit.INSTANCE;
                }
                zzbnk zzbnkVar = (zzbnk) zzhjsVar.zzb;
                obj2 = zzhjsVar.zza;
                ResultKt.throwOnFailure(obj3);
                zza = ((Result) obj3).getZza();
                r2 = zzbnkVar;
                objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
                if (objM4798errorOrNullimpl != null) {
                    zzhjv.zza.zzf((Exception) objM4798errorOrNullimpl, zzhix.zza);
                }
                r2.zza();
                obj = obj2;
                zzhjsVar.zza = obj;
                zzhjsVar.zzb = null;
                zzhjsVar.zze = 3;
                if (zzr(zzhjsVar) != coroutine_suspended) {
                    objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(obj);
                    if (objM4798errorOrNullimpl2 != null) {
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            zzbnkVarZza = (zzbnk) zzhjsVar.zza;
            ResultKt.throwOnFailure(obj3);
            objZza = ((Result) obj3).getZza();
            zzbnkVarZza.zza();
            if (!Result.m4803isSuccessimpl(objZza)) {
                obj = objZza;
                objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(obj);
                if (objM4798errorOrNullimpl2 != null) {
                }
                return Unit.INSTANCE;
            }
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZza;
            int length = connectionConfigurationArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    connectionConfiguration = null;
                    break;
                }
                connectionConfiguration = connectionConfigurationArr[i2];
                String address = connectionConfiguration.getAddress();
                zzbzc zzbzcVar = this.zzx;
                if (zzbzcVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                    zzbzcVar = null;
                }
                if (Intrinsics.areEqual(address, zzbzcVar.zza().zza())) {
                    break;
                }
                i2++;
            }
            if ((connectionConfiguration != null ? connectionConfiguration.getName() : null) == null) {
                obj = objZza;
                zzhjsVar.zza = obj;
                zzhjsVar.zzb = null;
                zzhjsVar.zze = 3;
                if (zzr(zzhjsVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            zzbnk zzbnkVarZza2 = zzbnj.zza("PhoneSwitchingStep::removeOldConnectionConfig");
            zzhjv.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhiw
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    ConnectionConfiguration connectionConfiguration2 = connectionConfiguration;
                    new StringBuilder(String.valueOf(connectionConfiguration2).length() + 37);
                    Objects.toString(connectionConfiguration2);
                    return "Removing old ConnectionConfiguration ".concat(String.valueOf(connectionConfiguration2));
                }
            });
            zzcpx zzcpxVar2 = this.zzd;
            String name = connectionConfiguration.getName();
            Intrinsics.checkNotNull(name);
            zzhjsVar.zza = objZza;
            zzhjsVar.zzb = zzbnkVarZza2;
            zzhjsVar.zze = 2;
            Object objZzb = zzcpxVar2.zzb(name, zzhjsVar);
            if (objZzb != coroutine_suspended) {
                obj2 = objZza;
                zza = objZzb;
                r2 = zzbnkVarZza2;
                objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
                if (objM4798errorOrNullimpl != null) {
                }
                r2.zza();
                obj = obj2;
                zzhjsVar.zza = obj;
                zzhjsVar.zzb = null;
                zzhjsVar.zze = 3;
                if (zzr(zzhjsVar) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            r2.zza();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @SuppressLint({"RestrictedApi", "MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzr(Continuation continuation) {
        zzhjb zzhjbVar;
        zzbnk zzbnkVar;
        Object zza;
        if (continuation instanceof zzhjb) {
            zzhjbVar = (zzhjb) continuation;
            int i = zzhjbVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhjbVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhjbVar = new zzhjb(this, continuation);
            }
        }
        Object obj = zzhjbVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhjbVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzbnk zzbnkVarZza = zzbnj.zza("PhoneSwitchingStep::createConnectionConfig");
            zzbzc zzbzcVar = this.zzx;
            ConnectionConfiguration connectionConfiguration = null;
            if (zzbzcVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                zzbzcVar = null;
            }
            String strZzb = zzbzcVar.zzb();
            zzbzc zzbzcVar2 = this.zzx;
            if (zzbzcVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                zzbzcVar2 = null;
            }
            this.zzo = new ConnectionConfiguration(strZzb, zzbzcVar2.zza().zza(), 5, 1, true, true);
            if (!zzcpw.zza(this.zzm, 251500000L)) {
                ConnectionConfiguration connectionConfiguration2 = this.zzo;
                if (connectionConfiguration2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connectionConfig");
                    connectionConfiguration2 = null;
                }
                connectionConfiguration2.setRemoveConnectionWhenBondRemovedByUser(this.zzj.getRemoveConnectionConfigurationIfBondRemovedByUser());
            }
            ConnectionConfiguration connectionConfiguration3 = this.zzo;
            if (connectionConfiguration3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connectionConfig");
                connectionConfiguration3 = null;
            }
            connectionConfiguration3.setSkipConnectingIfDeviceNotBonded(this.zzj.getSkipConnectIfNotBonded());
            zzhjv.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhiy
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzhju.zzk(this.zza);
                }
            });
            this.zzt = BuildersKt__Builders_commonKt.launch$default(this.zzr, null, CoroutineStart.UNDISPATCHED, new zzhjn(this, null), 1, null);
            zzcpx zzcpxVar = this.zzd;
            ConnectionConfiguration connectionConfiguration4 = this.zzo;
            if (connectionConfiguration4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connectionConfig");
            } else {
                connectionConfiguration = connectionConfiguration4;
            }
            zzhjbVar.zza = zzbnkVarZza;
            zzhjbVar.zzd = 1;
            Object objZzc = zzcpxVar.zzc(connectionConfiguration, zzhjbVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzbnkVar = zzbnkVarZza;
            zza = objZzc;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbnkVar = (zzbnk) zzhjbVar.zza;
            ResultKt.throwOnFailure(obj);
            zza = ((Result) obj).getZza();
        }
        zzbnkVar.zza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl != null) {
            zzhjv.zza.zzd((Exception) objM4798errorOrNullimpl, zzhiz.zza);
            zzbpg zzbpgVar = this.zzu;
            if (!(zzbpgVar.zza() instanceof PhoneSwitchingSetupStep.Status.Failed)) {
                zzbpgVar.zzb(new PhoneSwitchingSetupStep.Status.Failed(PhoneSwitchingSetupStep.Error.API_ERROR));
            }
            zzgnx zzgnxVar = this.zzi;
            if (zzgnxVar != null) {
                zzgnxVar.zze(this, zzbpm.zzb, false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0132, code lost:
    
        if (zzt(r2) != r7) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1 A[Catch: all -> 0x0056, TRY_ENTER, TryCatch #1 {all -> 0x0056, blocks: (B:15:0x0041, B:76:0x01c2, B:78:0x01c8, B:79:0x01d3, B:33:0x00b1, B:35:0x00c5, B:37:0x00cb, B:39:0x00d4, B:41:0x00de, B:42:0x00e4, B:48:0x00fc, B:50:0x0102, B:52:0x0134, B:55:0x013a, B:59:0x015b, B:61:0x016d, B:62:0x0173, B:45:0x00f5, B:81:0x01db, B:23:0x006f, B:26:0x007b, B:29:0x008d), top: B:91:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb A[Catch: all -> 0x0056, TryCatch #1 {all -> 0x0056, blocks: (B:15:0x0041, B:76:0x01c2, B:78:0x01c8, B:79:0x01d3, B:33:0x00b1, B:35:0x00c5, B:37:0x00cb, B:39:0x00d4, B:41:0x00de, B:42:0x00e4, B:48:0x00fc, B:50:0x0102, B:52:0x0134, B:55:0x013a, B:59:0x015b, B:61:0x016d, B:62:0x0173, B:45:0x00f5, B:81:0x01db, B:23:0x006f, B:26:0x007b, B:29:0x008d), top: B:91:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016d A[Catch: all -> 0x0056, TryCatch #1 {all -> 0x0056, blocks: (B:15:0x0041, B:76:0x01c2, B:78:0x01c8, B:79:0x01d3, B:33:0x00b1, B:35:0x00c5, B:37:0x00cb, B:39:0x00d4, B:41:0x00de, B:42:0x00e4, B:48:0x00fc, B:50:0x0102, B:52:0x0134, B:55:0x013a, B:59:0x015b, B:61:0x016d, B:62:0x0173, B:45:0x00f5, B:81:0x01db, B:23:0x006f, B:26:0x007b, B:29:0x008d), top: B:91:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019a A[Catch: all -> 0x01b2, TryCatch #0 {all -> 0x01b2, blocks: (B:65:0x0194, B:67:0x019a, B:69:0x01a9), top: B:89:0x0194 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c8 A[Catch: all -> 0x0056, TryCatch #1 {all -> 0x0056, blocks: (B:15:0x0041, B:76:0x01c2, B:78:0x01c8, B:79:0x01d3, B:33:0x00b1, B:35:0x00c5, B:37:0x00cb, B:39:0x00d4, B:41:0x00de, B:42:0x00e4, B:48:0x00fc, B:50:0x0102, B:52:0x0134, B:55:0x013a, B:59:0x015b, B:61:0x016d, B:62:0x0173, B:45:0x00f5, B:81:0x01db, B:23:0x006f, B:26:0x007b, B:29:0x008d), top: B:91:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01db A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:15:0x0041, B:76:0x01c2, B:78:0x01c8, B:79:0x01d3, B:33:0x00b1, B:35:0x00c5, B:37:0x00cb, B:39:0x00d4, B:41:0x00de, B:42:0x00e4, B:48:0x00fc, B:50:0x0102, B:52:0x0134, B:55:0x013a, B:59:0x015b, B:61:0x016d, B:62:0x0173, B:45:0x00f5, B:81:0x01db, B:23:0x006f, B:26:0x007b, B:29:0x008d), top: B:91:0x0029 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x018d -> B:17:0x0052). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01bf -> B:76:0x01c2). Please report as a decompilation issue!!! */
    @SuppressLint({"RestrictedApi", "MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzs(Continuation continuation) throws Throwable {
        zzhjo zzhjoVar;
        zzbnk zzbnkVarZza;
        zzbnk zzbnkVar;
        int i;
        int i2;
        int i3;
        zzbnk zzbnkVar2;
        Object obj;
        ConnectionConfiguration connectionConfiguration;
        char c;
        Object objZze;
        Object objZza;
        final ConnectionConfiguration connectionConfiguration2;
        int i4 = 1;
        if (continuation instanceof zzhjo) {
            zzhjoVar = (zzhjo) continuation;
            int i5 = zzhjoVar.zzh;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zzhjoVar.zzh = i5 - Integer.MIN_VALUE;
            } else {
                zzhjoVar = new zzhjo(this, continuation);
            }
        }
        Object obj2 = zzhjoVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = zzhjoVar.zzh;
        char c2 = 4;
        try {
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj2);
                zzhjv.zza.zzg(zzhia.zza);
                zzbnkVarZza = zzbnj.zza("PhoneSwitchingStep::findConnectionConfig");
                zzbnkVar = zzbnkVarZza;
                i = 30;
                i2 = 0;
                if (i2 >= i) {
                }
            } else if (i6 == 1) {
                i2 = zzhjoVar.zze;
                i = zzhjoVar.zzd;
                zzbnkVarZza = (zzbnk) zzhjoVar.zzb;
                zzbnkVar = (zzbnk) zzhjoVar.zza;
                ResultKt.throwOnFailure(obj2);
                objZza = ((Result) obj2).getZza();
                if (Result.m4803isSuccessimpl(objZza)) {
                }
            } else {
                if (i6 == 2) {
                    zzbnkVar = (zzbnk) zzhjoVar.zza;
                    ResultKt.throwOnFailure(obj2);
                    Unit unit = Unit.INSTANCE;
                    zzbnkVar.zza();
                    return unit;
                }
                if (i6 == 3) {
                    i2 = zzhjoVar.zze;
                    i = zzhjoVar.zzd;
                    obj = zzhjoVar.zzc;
                    zzbnkVar2 = (zzbnk) zzhjoVar.zzb;
                    zzbnkVar = (zzbnk) zzhjoVar.zza;
                    ResultKt.throwOnFailure(obj2);
                    i3 = 1;
                    zzhjv.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhie
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            return zzhju.zzl(this.zza);
                        }
                    });
                    zzcpx zzcpxVar = this.zzd;
                    connectionConfiguration = this.zzo;
                    if (connectionConfiguration == null) {
                    }
                    String name = connectionConfiguration.getName();
                    Intrinsics.checkNotNull(name);
                    zzhjoVar.zza = zzbnkVar;
                    zzhjoVar.zzb = zzbnkVar2;
                    zzhjoVar.zzc = obj;
                    zzhjoVar.zzd = i;
                    zzhjoVar.zze = i2;
                    c = 4;
                    zzhjoVar.zzh = 4;
                    objZze = zzcpxVar.zze(name, zzhjoVar);
                    if (objZze != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i6 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i7 = zzhjoVar.zze;
                i = zzhjoVar.zzd;
                obj = zzhjoVar.zzc;
                zzbnk zzbnkVar3 = (zzbnk) zzhjoVar.zzb;
                zzbnk zzbnkVar4 = (zzbnk) zzhjoVar.zza;
                ResultKt.throwOnFailure(obj2);
                objZze = ((Result) obj2).getZza();
                i3 = 1;
                c = 4;
                zzbnk zzbnkVar5 = zzbnkVar3;
                zzbnk zzbnkVar6 = zzbnkVar4;
                zzhjo zzhjoVar2 = zzhjoVar;
                int i8 = i7;
                int i9 = i;
                Object obj3 = obj;
                try {
                    Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZze);
                    if (objM4798errorOrNullimpl != null) {
                        zzhjv.zza.zzf((Exception) objM4798errorOrNullimpl, zzhif.zza);
                        zzgnx zzgnxVar = this.zzi;
                        if (zzgnxVar != null) {
                            zzgnxVar.zze(this, zzbpm.zzaa, false);
                        }
                    }
                    zzhjoVar = zzhjoVar2;
                    i2 = i8;
                    i = i9;
                    objZza = obj3;
                    zzbnkVarZza = zzbnkVar5;
                    zzbnkVar = zzbnkVar6;
                    Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objZza);
                    if (objM4798errorOrNullimpl2 != null) {
                        zzhjv.zza.zzf((Exception) objM4798errorOrNullimpl2, zzhig.zza);
                    }
                    i2++;
                    c2 = c;
                    i4 = i3;
                    if (i2 >= i) {
                        zzcpx zzcpxVar2 = this.zzd;
                        zzhjoVar.zza = zzbnkVar;
                        zzhjoVar.zzb = zzbnkVarZza;
                        zzhjoVar.zzc = null;
                        zzhjoVar.zzd = i;
                        zzhjoVar.zze = i2;
                        zzhjoVar.zzh = i4;
                        objZza = zzcpxVar2.zza(zzhjoVar);
                        if (objZza != coroutine_suspended) {
                            if (Result.m4803isSuccessimpl(objZza)) {
                                i3 = i4;
                                c = c2;
                                Object objM4798errorOrNullimpl22 = Result.m4798errorOrNullimpl(objZza);
                                if (objM4798errorOrNullimpl22 != null) {
                                }
                                i2++;
                                c2 = c;
                                i4 = i3;
                                if (i2 >= i) {
                                }
                            } else {
                                ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZza;
                                int length = connectionConfigurationArr.length;
                                i3 = i4;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= length) {
                                        connectionConfiguration2 = null;
                                        break;
                                    }
                                    ConnectionConfiguration connectionConfiguration3 = connectionConfigurationArr[i10];
                                    String address = connectionConfiguration3.getAddress();
                                    zzbzc zzbzcVar = this.zzx;
                                    if (zzbzcVar == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                                        zzbzcVar = null;
                                    }
                                    if (Intrinsics.areEqual(address, zzbzcVar.zza().zza())) {
                                        connectionConfiguration2 = connectionConfiguration3;
                                        break;
                                    }
                                    i10++;
                                }
                                if (connectionConfiguration2 == null || !connectionConfiguration2.isConnected()) {
                                    zzhjv.zza.zzg(zzhic.zza);
                                    zzhjoVar.zza = zzbnkVar;
                                    zzhjoVar.zzb = zzbnkVarZza;
                                    zzhjoVar.zzc = objZza;
                                    zzhjoVar.zzd = i;
                                    zzhjoVar.zze = i2;
                                    zzhjoVar.zzh = 3;
                                    if (DelayKt.delay(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, zzhjoVar) != coroutine_suspended) {
                                        zzbnkVar2 = zzbnkVarZza;
                                        obj = objZza;
                                        zzhjv.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhie
                                            @Override // kotlin.jvm.functions.Function0
                                            public final /* synthetic */ Object invoke() {
                                                return zzhju.zzl(this.zza);
                                            }
                                        });
                                        zzcpx zzcpxVar3 = this.zzd;
                                        connectionConfiguration = this.zzo;
                                        if (connectionConfiguration == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("connectionConfig");
                                            connectionConfiguration = null;
                                        }
                                        String name2 = connectionConfiguration.getName();
                                        Intrinsics.checkNotNull(name2);
                                        zzhjoVar.zza = zzbnkVar;
                                        zzhjoVar.zzb = zzbnkVar2;
                                        zzhjoVar.zzc = obj;
                                        zzhjoVar.zzd = i;
                                        zzhjoVar.zze = i2;
                                        c = 4;
                                        zzhjoVar.zzh = 4;
                                        objZze = zzcpxVar3.zze(name2, zzhjoVar);
                                        if (objZze != coroutine_suspended) {
                                            zzhjoVar2 = zzhjoVar;
                                            i8 = i2;
                                            zzbnkVar5 = zzbnkVar2;
                                            zzbnkVar6 = zzbnkVar;
                                            int i92 = i;
                                            Object obj32 = obj;
                                            Object objM4798errorOrNullimpl3 = Result.m4798errorOrNullimpl(objZze);
                                            if (objM4798errorOrNullimpl3 != null) {
                                            }
                                            zzhjoVar = zzhjoVar2;
                                            i2 = i8;
                                            i = i92;
                                            objZza = obj32;
                                            zzbnkVarZza = zzbnkVar5;
                                            zzbnkVar = zzbnkVar6;
                                            Object objM4798errorOrNullimpl222 = Result.m4798errorOrNullimpl(objZza);
                                            if (objM4798errorOrNullimpl222 != null) {
                                            }
                                            i2++;
                                            c2 = c;
                                            i4 = i3;
                                            if (i2 >= i) {
                                                Unit unit2 = Unit.INSTANCE;
                                                zzbnkVar.zza();
                                                zzhjv.zza.zzc(zzhib.zza);
                                                zzgnx zzgnxVar2 = this.zzi;
                                                if (zzgnxVar2 != null) {
                                                    zzgnxVar2.zze(this, zzbpm.zzc, false);
                                                }
                                                this.zzu.zzb(new PhoneSwitchingSetupStep.Status.Failed(PhoneSwitchingSetupStep.Error.API_ERROR));
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }
                                } else {
                                    zzbnkVarZza.zza();
                                    zzhjv.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhid
                                        @Override // kotlin.jvm.functions.Function0
                                        public final /* synthetic */ Object invoke() {
                                            ConnectionConfiguration connectionConfiguration4 = connectionConfiguration2;
                                            new StringBuilder(connectionConfiguration4.toString().length() + 31);
                                            connectionConfiguration4.toString();
                                            return "Found connected configuration: ".concat(connectionConfiguration4.toString());
                                        }
                                    });
                                    this.zzo = connectionConfiguration2;
                                    this.zzu.zzb(new PhoneSwitchingSetupStep.Status.InProgress(PhoneSwitchingSetupStep.Task.FIND_CONNECTION_CONFIG));
                                    String peerNodeId = connectionConfiguration2.getPeerNodeId();
                                    Intrinsics.checkNotNull(peerNodeId);
                                    this.zzp = peerNodeId;
                                    zzhjoVar.zza = zzbnkVar;
                                    zzhjoVar.zzb = null;
                                    zzhjoVar.zzh = 2;
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                } catch (Throwable th) {
                    th = th;
                    zzbnk zzbnkVar7 = zzbnkVar6;
                    zzbnkVar7.zza();
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (zzu(r0) == r1) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.wear_companion.zzbnk] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.google.android.gms.internal.wear_companion.zzbnk] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.android.gms.internal.wear_companion.zzhju] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzt(Continuation continuation) {
        zzhjt zzhjtVar;
        if (continuation instanceof zzhjt) {
            zzhjtVar = (zzhjt) continuation;
            int i = zzhjtVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhjtVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhjtVar = new zzhjt(this, continuation);
            }
        }
        Object obj = zzhjtVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = zzhjtVar.zzd;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                zzhjv.zza.zzg(zzhih.zza);
                zzbnk zzbnkVarZza = zzbnj.zza("PhoneSwitchingStep::syncTimeOnWatch");
                zzhwh zzhwhVar = this.zzf;
                String str = this.zzp;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
                    str = null;
                }
                zzhjtVar.zza = zzbnkVarZza;
                zzhjtVar.zzd = 1;
                r2 = zzbnkVarZza;
                if (zzhwhVar.zzc(str, zzhjtVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (r2 != 1 && r2 != 2) {
                if (r2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            zzbnk zzbnkVar = (zzbnk) zzhjtVar.zza;
            ResultKt.throwOnFailure(obj);
            r2 = zzbnkVar;
            Unit unit = Unit.INSTANCE;
            r2.zza();
            zzhjv.zza.zzg(zzhii.zza);
            this.zzu.zzb(new PhoneSwitchingSetupStep.Status.InProgress(PhoneSwitchingSetupStep.Task.SYNC_TIME_ON_WATCH));
            zzhjtVar.zza = null;
            zzhjtVar.zzd = 3;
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
    public final Object zzu(Continuation continuation) throws Throwable {
        zzhjr zzhjrVar;
        Throwable th;
        zzbnk zzbnkVar;
        if (continuation instanceof zzhjr) {
            zzhjrVar = (zzhjr) continuation;
            int i = zzhjrVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhjrVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhjrVar = new zzhjr(this, continuation);
            }
        }
        Object obj = zzhjrVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhjrVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzhjv.zza.zzg(zzhij.zza);
            zzbnk zzbnkVarZza = zzbnj.zza("PhoneSwitchingStep::refreshWatchApi");
            try {
                zzhxi zzhxiVar = this.zze;
                zzhjrVar.zza = zzbnkVarZza;
                zzhjrVar.zzd = 1;
                if (zzhxiVar.zzb(zzhjrVar) == coroutine_suspended) {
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
            zzbnkVar = (zzbnk) zzhjrVar.zza;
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
        zzhjv.zza.zzg(zzhim.zza);
        zzgzz zzgzzVar = this.zzb;
        zzhxi zzhxiVar2 = this.zze;
        zzbzc zzbzcVar = this.zzx;
        String str = null;
        if (zzbzcVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
            zzbzcVar = null;
        }
        zzgzzVar.zze(zzhxiVar2.zzh(zzbzcVar.zza(), true));
        if (zzgzzVar.zzd() == null) {
            zzhjv.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhil
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzhju.zzm(this.zza);
                }
            });
        }
        this.zzu.zzb(new PhoneSwitchingSetupStep.Status.InProgress(PhoneSwitchingSetupStep.Task.REFRESH_WATCH_API));
        zzhjv.zza.zzg(zzhin.zza);
        zzbnk zzbnkVarZza2 = zzbnj.zza("PhoneSwitchingStep::recordWatchSpecificOptins");
        try {
            String str2 = this.zzp;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
                str2 = null;
            }
            zzfzy zzfzyVar = new zzfzy(str2, this.zzc, this.zzg, this.zzh);
            zzhjv.zza.zzg(zzhip.zza);
            WatchSpecificSetting<Boolean> SETTING_COMBINED_LOCATION = LocationApi.SETTING_COMBINED_LOCATION;
            Intrinsics.checkNotNullExpressionValue(SETTING_COMBINED_LOCATION, "SETTING_COMBINED_LOCATION");
            zzfzyVar.set(SETTING_COMBINED_LOCATION, Boolean.valueOf(zzgzzVar.zzf()));
            zzhjv.zza.zzg(zzhiq.zza);
            WatchSpecificSetting SETTING_NETWORK_LOCATION_OPT_IN = LocationApi.zza;
            Intrinsics.checkNotNullExpressionValue(SETTING_NETWORK_LOCATION_OPT_IN, "SETTING_NETWORK_LOCATION_OPT_IN");
            zzfzyVar.set(SETTING_NETWORK_LOCATION_OPT_IN, Boolean.valueOf(zzgzzVar.zzf()));
            zzhjv.zza.zzg(zzhir.zza);
            BuildersKt__Builders_commonKt.launch$default(this.zzr, null, null, new zzhjq(this, null), 3, null);
            zzbnkVarZza2.zza();
            zzhjv.zza.zzg(zzhio.zza);
            zzbpg zzbpgVar = this.zzu;
            String str3 = this.zzp;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
            } else {
                str = str3;
            }
            zzbpgVar.zzb(new PhoneSwitchingSetupStep.Status.Success(str));
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            zzbnkVarZza2.zza();
            throw th4;
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep
    public final void finish() {
        if (!(this.zzu.zza() instanceof PhoneSwitchingSetupStep.Status.Success)) {
            zzgnx zzgnxVar = this.zzi;
            if (zzgnxVar != null) {
                zzgnxVar.zze(this, zzbpm.zzf, true);
            }
            throw new IllegalStateException("Step not in Success state yet, cannot be finished");
        }
        this.zzq = true;
        zzhjv.zza.zzg(zzhis.zza);
        StepCompletionProvider stepCompletionProvider = this.zzn;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep
    public final ValueStream<PhoneSwitchingSetupStep.Status> getStatus() {
        return this.zzv;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return zzo();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzhjv.zza.zzg(zzhja.zza);
        this.zzn = stepCompletionProvider;
        zzbzc zzbzcVarZzao = this.zzb.zzao();
        Intrinsics.checkNotNull(zzbzcVarZzao);
        this.zzx = zzbzcVarZzao;
        this.zzs = BuildersKt__Builders_commonKt.launch$default(this.zzr, null, null, new zzhjp(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        zzhjv.zza.zzg(zzhhz.zza);
        Job job = this.zzt;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.zzs;
        if (job2 == null || !job2.isActive()) {
            return;
        }
        zzhjv.zza.zze(zzhik.zza);
        Job job3 = this.zzs;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        zzgnx zzgnxVar = this.zzi;
        if (zzgnxVar != null) {
            zzgnxVar.zze(this, zzbpm.zze, false);
        }
    }

    public final String toString() {
        boolean zZzo = zzo();
        Object objZza = this.zzu.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zZzo).length() + 43 + String.valueOf(objZza).length() + 1);
        sb.append("PhoneSwitchingSetupStep(available=");
        sb.append(zZzo);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
