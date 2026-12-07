package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.work.WorkManager;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.enterprise.EnterpriseApi;
import com.google.android.libraries.wear.companion.init.configuration.CdmConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ConnectConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.StepType;
import com.google.android.libraries.wear.protogen.manager.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzgzu implements zzhac {
    private final zzdsw zzA;
    private final EnterpriseApi zzB;
    private final BluetoothAdapter zzC;
    private final StyleConfiguration zzD;
    private final zzbla zzE;
    private final Context zzF;
    private final zzfyj zzG;
    private final zzbpj zzH;
    private final zzcgs zzI;
    private final zzgnx zzJ;
    private final zzcte zzK;
    private final zzbib zzL;
    private final CdmConfiguration zzM;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzN;
    private final zzbkz zzO;
    private final zzhao zzP;
    private final zzcpx zzQ;
    private final zzhtn zzR;
    private final zzfop zzS;
    private final zzbtg zzT;
    private final com.google.android.libraries.wear.companion.accounts.internal.zzc zzU;
    private final zzgja zzV;
    private final zzcyr zzW;
    private final zzdsy zzX;
    private final zzhkx zzY;
    private final PackageManager zzZ;
    private final zzgzz zza;
    private final com.google.android.libraries.wear.companion.setup.model.zza zzaa;
    private final com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzab;
    private final zzghr zzac;
    private final com.google.android.libraries.wear.companion.experience.zzk zzad;
    private final zzcwp zzae;
    private final ConnectConfiguration zzaf;
    private final zzbnv zzag;
    private final WorkManager zzah;
    private final zzijd zzai;
    private final zzdrl zzaj;
    private final zzbhg zzak;
    private final zzfkk zzb;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzc;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzd;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zze;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzf;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzg;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzh;
    private final zzfkk zzi;
    private final zzflr zzj;
    private final zzfkk zzk;
    private final zzfld zzl;
    private final zzgvw zzm;
    private final CdmAssociationManager zzn;
    private final zzbyw zzo;
    private final zzbyy zzp;
    private final BluetoothAdapter zzq;
    private final zzhwh zzr;
    private final zzgfy zzs;
    private final ConnectionClient zzt;
    private final com.google.android.libraries.wear.companion.watch.impl.zzbr zzu;
    private final zzdts zzv;
    private final a zzw;
    private final zzbuo zzx;
    private final CoroutineDispatcher zzy;
    private final CoroutineDispatcher zzz;

    public zzgzu(zzgzz setupStateInternal, zzfkk notificationAccessManager, com.google.android.libraries.wear.companion.optin.permissions.zza bluetoothPermissionManager, com.google.android.libraries.wear.companion.optin.permissions.zza calendarPermissionManager, com.google.android.libraries.wear.companion.optin.permissions.zza contactsPermissionManager, com.google.android.libraries.wear.companion.optin.permissions.zza locationPermissionManager, com.google.android.libraries.wear.companion.optin.permissions.zza phonePermissionManager, com.google.android.libraries.wear.companion.optin.permissions.zza smsPermissionManager, zzfkk disableBatteryOptimizationManager, zzflr loggingConsentApi, zzfkk wifiSyncManager, zzfld cloudSyncManager, zzgvw discoveryScanner, CdmAssociationManager cdmAssociationManager, zzbyw btBondCreator, zzbyy btBondHelper, BluetoothAdapter btAdapter, zzhwh timeSyncManager, zzgfy setupChannelController, ConnectionClient connectionClient, com.google.android.libraries.wear.companion.watch.impl.zzbr watchApiImpl, zzdts lockScreenManager, a settingManager, zzbuo auditRecording, CoroutineDispatcher mainDispatcher, CoroutineDispatcher backgroundDispatcher, zzdsw invisibleActivityProvider, EnterpriseApi enterpriseApi, BluetoothAdapter bluetoothAdapter, StyleConfiguration styleConfiguration, zzbla messageClientSender, Context appContext, zzfyj rowLe, zzbpj eventLogger, zzcgs chinaPersistentServiceStarter, zzgnx setupLogger, zzcte cdmPermissionSyncer, zzbib capabilityManager, CdmConfiguration cdmConfiguration, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfig, zzbkz messageClientReceiver, zzhao frpStatusManager, zzcpx connectionManager, zzhtn tetherConfigManager, zzfop payController, zzbtg googleAssistantIntentProvider, com.google.android.libraries.wear.companion.accounts.internal.zzc accountsTransferController, zzgja exitSetupManager, zzcyr dataSyncCompletionManager, zzdrl featureFlags, zzdsy localeUpdater, zzhkx restoreStatusMessageClient, PackageManager packageManager, com.google.android.libraries.wear.companion.setup.model.zza connectionTypeModel, com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb watchSetupStatusModel, zzghr connectionRestrictionsManager, com.google.android.libraries.wear.companion.experience.zzk experienceApiInternal, zzcwp consentManager, ConnectConfiguration connectConfiguration, zzbnv appUpdatePauser, WorkManager workManager, zzijd photoSyncManager, zzbhg clock) {
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(notificationAccessManager, "notificationAccessManager");
        Intrinsics.checkNotNullParameter(bluetoothPermissionManager, "bluetoothPermissionManager");
        Intrinsics.checkNotNullParameter(calendarPermissionManager, "calendarPermissionManager");
        Intrinsics.checkNotNullParameter(contactsPermissionManager, "contactsPermissionManager");
        Intrinsics.checkNotNullParameter(locationPermissionManager, "locationPermissionManager");
        Intrinsics.checkNotNullParameter(phonePermissionManager, "phonePermissionManager");
        Intrinsics.checkNotNullParameter(smsPermissionManager, "smsPermissionManager");
        Intrinsics.checkNotNullParameter(disableBatteryOptimizationManager, "disableBatteryOptimizationManager");
        Intrinsics.checkNotNullParameter(loggingConsentApi, "loggingConsentApi");
        Intrinsics.checkNotNullParameter(wifiSyncManager, "wifiSyncManager");
        Intrinsics.checkNotNullParameter(cloudSyncManager, "cloudSyncManager");
        Intrinsics.checkNotNullParameter(discoveryScanner, "discoveryScanner");
        Intrinsics.checkNotNullParameter(cdmAssociationManager, "cdmAssociationManager");
        Intrinsics.checkNotNullParameter(btBondCreator, "btBondCreator");
        Intrinsics.checkNotNullParameter(btBondHelper, "btBondHelper");
        Intrinsics.checkNotNullParameter(btAdapter, "btAdapter");
        Intrinsics.checkNotNullParameter(timeSyncManager, "timeSyncManager");
        Intrinsics.checkNotNullParameter(setupChannelController, "setupChannelController");
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(watchApiImpl, "watchApiImpl");
        Intrinsics.checkNotNullParameter(lockScreenManager, "lockScreenManager");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(enterpriseApi, "enterpriseApi");
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(chinaPersistentServiceStarter, "chinaPersistentServiceStarter");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(cdmPermissionSyncer, "cdmPermissionSyncer");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(carrierConfig, "carrierConfig");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(frpStatusManager, "frpStatusManager");
        Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
        Intrinsics.checkNotNullParameter(tetherConfigManager, "tetherConfigManager");
        Intrinsics.checkNotNullParameter(payController, "payController");
        Intrinsics.checkNotNullParameter(googleAssistantIntentProvider, "googleAssistantIntentProvider");
        Intrinsics.checkNotNullParameter(accountsTransferController, "accountsTransferController");
        Intrinsics.checkNotNullParameter(exitSetupManager, "exitSetupManager");
        Intrinsics.checkNotNullParameter(dataSyncCompletionManager, "dataSyncCompletionManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(localeUpdater, "localeUpdater");
        Intrinsics.checkNotNullParameter(restoreStatusMessageClient, "restoreStatusMessageClient");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(connectionTypeModel, "connectionTypeModel");
        Intrinsics.checkNotNullParameter(watchSetupStatusModel, "watchSetupStatusModel");
        Intrinsics.checkNotNullParameter(connectionRestrictionsManager, "connectionRestrictionsManager");
        Intrinsics.checkNotNullParameter(experienceApiInternal, "experienceApiInternal");
        Intrinsics.checkNotNullParameter(consentManager, "consentManager");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(appUpdatePauser, "appUpdatePauser");
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        Intrinsics.checkNotNullParameter(photoSyncManager, "photoSyncManager");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zza = setupStateInternal;
        this.zzb = notificationAccessManager;
        this.zzc = bluetoothPermissionManager;
        this.zzd = calendarPermissionManager;
        this.zze = contactsPermissionManager;
        this.zzf = locationPermissionManager;
        this.zzg = phonePermissionManager;
        this.zzh = smsPermissionManager;
        this.zzi = disableBatteryOptimizationManager;
        this.zzj = loggingConsentApi;
        this.zzk = wifiSyncManager;
        this.zzl = cloudSyncManager;
        this.zzm = discoveryScanner;
        this.zzn = cdmAssociationManager;
        this.zzo = btBondCreator;
        this.zzp = btBondHelper;
        this.zzq = btAdapter;
        this.zzr = timeSyncManager;
        this.zzs = setupChannelController;
        this.zzt = connectionClient;
        this.zzu = watchApiImpl;
        this.zzv = lockScreenManager;
        this.zzw = settingManager;
        this.zzx = auditRecording;
        this.zzy = mainDispatcher;
        this.zzz = backgroundDispatcher;
        this.zzA = invisibleActivityProvider;
        this.zzB = enterpriseApi;
        this.zzC = bluetoothAdapter;
        this.zzD = styleConfiguration;
        this.zzE = messageClientSender;
        this.zzF = appContext;
        this.zzG = rowLe;
        this.zzH = eventLogger;
        this.zzI = chinaPersistentServiceStarter;
        this.zzJ = setupLogger;
        this.zzK = cdmPermissionSyncer;
        this.zzL = capabilityManager;
        this.zzM = cdmConfiguration;
        this.zzN = carrierConfig;
        this.zzO = messageClientReceiver;
        this.zzP = frpStatusManager;
        this.zzQ = connectionManager;
        this.zzR = tetherConfigManager;
        this.zzS = payController;
        this.zzT = googleAssistantIntentProvider;
        this.zzU = accountsTransferController;
        this.zzV = exitSetupManager;
        this.zzW = dataSyncCompletionManager;
        this.zzaj = featureFlags;
        this.zzX = localeUpdater;
        this.zzY = restoreStatusMessageClient;
        this.zzZ = packageManager;
        this.zzaa = connectionTypeModel;
        this.zzab = watchSetupStatusModel;
        this.zzac = connectionRestrictionsManager;
        this.zzad = experienceApiInternal;
        this.zzae = consentManager;
        this.zzaf = connectConfiguration;
        this.zzag = appUpdatePauser;
        this.zzah = workManager;
        this.zzai = photoSyncManager;
        this.zzak = clock;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhac
    @SuppressLint({"RestrictedApi"})
    public final SetupStep zza(final StepType stepType) {
        Intrinsics.checkNotNullParameter(stepType, "stepType");
        zzgzv.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgzs
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                StepType stepType2 = stepType;
                StringBuilder sb = new StringBuilder(String.valueOf(stepType2).length() + 9);
                sb.append("getStep(");
                sb.append(stepType2);
                sb.append(")");
                return sb.toString();
            }
        });
        switch (zzgzt.zza[stepType.ordinal()]) {
            case 1:
                return new zzhou(this.zzF, this.zza, this.zzG, this.zzj, this.zzae, this.zzl, this.zzk, this.zzx, this.zzA, this.zzy, this.zzt, this.zzD, this.zzL, this.zzJ, this.zzaj);
            case 2:
                return new zzhod(this.zzF, this.zza, this.zzG, this.zzj, this.zzae, this.zzl, this.zzk, this.zzx, this.zzA, this.zzy, this.zzt, this.zzD, this.zzL, this.zzJ, this.zzaj);
            case 3:
                return new zzgvr(this.zzm, this.zzq, this.zza, this.zzJ, this.zzQ, this.zzZ);
            case 4:
                return new zzhfn(this.zzF, this.zzo, this.zzp, this.zzq, this.zza, this.zzy, this.zzJ);
            case 5:
                return new zzgul(this.zzF, this.zzn, this.zza, this.zzJ);
            case 6:
                return new zzgvg(this.zzF, this.zzn, this.zzC, this.zza, this.zzJ, this.zzQ, this.zzZ, this.zzz, this.zzag, this.zzaj, this.zzah);
            case 7:
                return new zzhrb(this.zzF, this.zza, this.zzw, this.zzt, this.zzu, this.zzs, this.zzr, this.zzx, this.zzy, this.zzJ, this.zzP, this.zzR, this.zzX, this.zzaj, this.zzaa, this.zzab, this.zzae, this.zzG, this.zzaf, this.zzZ);
            case 8:
                return new zzgwz(this.zzF, this.zzt, this.zzu, this.zzy, this.zza);
            case 9:
                return new zzhak(this.zzP, this.zza, this.zzy, this.zzaj, this.zzU);
            case 10:
                return new zzgqa(this.zza, this.zzB, this.zzy, this.zzJ, this.zzU);
            case 11:
                return new zzhfv(this.zzad, this.zzy);
            case 12:
                return new zzhdc(this.zzv, this.zzy, this.zza, this.zzJ);
            case 13:
                return new zzhri(this.zzy, this.zzE, this.zza);
            case 14:
                return new zzhdk(this.zzb);
            case 15:
                return new zzgsu(this.zzi);
            case 16:
                return new zzgro(this.zza, this.zzJ, this.zzy, this.zzH, this.zzA, this.zzF, this.zzad, this.zzaj);
            case 17:
                return new zzhgv(this.zza, this.zzS, this.zzA, this.zzJ);
            case 18:
                return new zzgto(this.zzM, this.zza, this.zzK, this.zzA, this.zzL, this.zzy, this.zzaj);
            case 19:
                return new zzhhd(this.zzc, this.zzF, this.zza);
            case 20:
                return new zzhhh(this.zzd, this.zzJ);
            case 21:
                return new zzhhl(this.zze);
            case 22:
                return new zzhhp(this.zzf);
            case 23:
                return new zzhht(this.zzg);
            case 24:
                return new zzhhx(this.zzh);
            case 25:
                return new zzgyw(this.zzs, this.zzy, this.zza, this.zzE, this.zzO, this.zzV, this.zzW, this.zzaj, this.zzab, this.zzac, this.zzai, this.zzz, this.zzJ);
            case 26:
                return new zzgxb(this.zza, this.zzN, this.zzJ);
            case 27:
                return new zzgtw(this.zzI, this.zzy, this.zza);
            case 28:
                return new zzhju(this.zzF, this.zza, this.zzw, this.zzQ, this.zzu, this.zzr, this.zzx, this.zzy, this.zzJ, this.zzaf, this.zzab, this.zzaj, this.zzl, this.zzZ);
            case 29:
                return new zzhks(this.zza, this.zzy, this.zzY, this.zzJ, this.zzaj, this.zzak);
            case 30:
                return new zzhcx(this.zzy, this.zza, this.zzE, this.zzO, this.zzJ, this.zzaj);
            case 31:
                return new zzhep(this.zzE, this.zzO, this.zzy, this.zza, this.zzJ, this.zzV, this.zzaj);
            case 32:
                return new zzgsm(this.zzZ, this.zza, this.zzJ, this.zzA, this.zzT, this.zzad, this.zzy);
            case 33:
                return new zzhrp(this.zza, this.zzJ, this.zzy);
            case 34:
                return new zzhmx(this.zza, this.zzy, this.zzu, this.zzaj, this.zzS, this.zzs, this.zzJ, this.zzad);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
