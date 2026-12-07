package com.google.android.libraries.wear.companion.watch.impl;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import androidx.core.os.ConfigurationCompat;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.internal.wear_companion.zzbgf;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzblx;
import com.google.android.gms.internal.wear_companion.zzbpe;
import com.google.android.gms.internal.wear_companion.zzbpg;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzbrn;
import com.google.android.gms.internal.wear_companion.zzbto;
import com.google.android.gms.internal.wear_companion.zzbtq;
import com.google.android.gms.internal.wear_companion.zzbuo;
import com.google.android.gms.internal.wear_companion.zzbvt;
import com.google.android.gms.internal.wear_companion.zzbxj;
import com.google.android.gms.internal.wear_companion.zzbxl;
import com.google.android.gms.internal.wear_companion.zzbya;
import com.google.android.gms.internal.wear_companion.zzbyb;
import com.google.android.gms.internal.wear_companion.zzbyw;
import com.google.android.gms.internal.wear_companion.zzbyy;
import com.google.android.gms.internal.wear_companion.zzbzb;
import com.google.android.gms.internal.wear_companion.zzbzc;
import com.google.android.gms.internal.wear_companion.zzcnx;
import com.google.android.gms.internal.wear_companion.zzcow;
import com.google.android.gms.internal.wear_companion.zzcpv;
import com.google.android.gms.internal.wear_companion.zzczl;
import com.google.android.gms.internal.wear_companion.zzdbb;
import com.google.android.gms.internal.wear_companion.zzdbp;
import com.google.android.gms.internal.wear_companion.zzdic;
import com.google.android.gms.internal.wear_companion.zzdid;
import com.google.android.gms.internal.wear_companion.zzdrc;
import com.google.android.gms.internal.wear_companion.zzdrd;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzdsm;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzdtv;
import com.google.android.gms.internal.wear_companion.zzfrd;
import com.google.android.gms.internal.wear_companion.zzfyx;
import com.google.android.gms.internal.wear_companion.zzfzk;
import com.google.android.gms.internal.wear_companion.zzfzu;
import com.google.android.gms.internal.wear_companion.zzhst;
import com.google.android.gms.internal.wear_companion.zzhty;
import com.google.android.gms.internal.wear_companion.zzhwf;
import com.google.android.gms.internal.wear_companion.zzhwq;
import com.google.android.gms.internal.wear_companion.zzhws;
import com.google.android.gms.internal.wear_companion.zzhxh;
import com.google.android.gms.internal.wear_companion.zzhxi;
import com.google.android.gms.internal.wear_companion.zzhxk;
import com.google.android.gms.internal.wear_companion.zzhxz;
import com.google.android.gms.internal.wear_companion.zzhyg;
import com.google.android.gms.internal.wear_companion.zzhyi;
import com.google.android.gms.internal.wear_companion.zzhyv;
import com.google.android.gms.internal.wear_companion.zzhzg;
import com.google.android.gms.internal.wear_companion.zzidk;
import com.google.android.gms.internal.wear_companion.zziic;
import com.google.android.gms.internal.wear_companion.zziiv;
import com.google.android.gms.internal.wear_companion.zzijd;
import com.google.android.gms.internal.wear_companion.zziky;
import com.google.android.gms.internal.wear_companion.zzilr;
import com.google.android.gms.internal.wear_companion.zzimv;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.ConnectionRestrictions;
import com.google.android.gms.wearable.DataItemFilter;
import com.google.android.gms.wearable.NodeClient;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.assistant.GoogleAssistantModel;
import com.google.android.libraries.wear.companion.battery.BatteryModel;
import com.google.android.libraries.wear.companion.calendar.CalendarSyncModel;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.esim.model.EsimModel;
import com.google.android.libraries.wear.companion.featurestates.FeatureStatesModel;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import com.google.android.libraries.wear.companion.watch.RePairResult;
import com.google.android.libraries.wear.companion.watch.UnpairResult;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.android.libraries.wear.protogen.manager.a;
import com.oplus.aiunit.vision.axa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes4.dex */
public final class zzbr implements zzhxi {
    private static final long zzU;
    public static final /* synthetic */ int zza = 0;
    private static final zzy zzb = new zzy(null);
    private final com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzA;
    private final com.google.android.libraries.wear.companion.bondloss.zzb zzB;
    private final zzhws zzC;
    private final zzbyw zzD;
    private final zzbyy zzE;
    private final zzjxg zzF;
    private final zziiv zzG;
    private final zzbpj zzH;
    private final zzijd zzI;
    private final zzbib zzJ;
    private final zzdrd zzK;
    private final com.google.android.libraries.wear.companion.watchfaces.database.zza zzL;
    private final zzhst zzM;
    private final zzbgf zzN;
    private final zzdbp zzO;
    private final Mutex zzP;
    private final Map zzQ;
    private final zzbpg zzR;
    private Job zzS;
    private final CoroutineScope zzT;
    private final zzdrl zzV;
    private final zzhyi zzW;
    private final zzbxl zzX;
    private final zzbtq zzY;
    private final Context zzc;
    private final CoroutineDispatcher zzd;
    private final CoroutineDispatcher zze;
    private final zzblx zzf;
    private final ISdkConfiguration zzg;
    private final ConnectionClient zzh;
    private final zzbjd zzi;
    private final NodeClient zzj;
    private final CdmAssociationManager zzk;
    private final zzhxh zzl;
    private final zzczl zzm;
    private final zzhyv zzn;
    private final zzhty zzo;
    private final NotificationFilteringModel zzp;
    private final a zzq;
    private final zzbjj zzr;
    private final axa zzs;
    private final zzcow zzt;
    private final zzidk zzu;
    private final zzbuo zzv;
    private final CalendarSyncModel zzw;
    private final zzbzb zzx;
    private final BluetoothAdapter zzy;
    private final com.google.android.libraries.wear.companion.setup.model.zza zzz;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzU = Duration.m6224getInWholeMillisecondsimpl(DurationKt.toDuration(60, DurationUnit.SECONDS));
    }

    public zzbr(Context context, CoroutineDispatcher mainDispatcher, CoroutineDispatcher backgroundDispatcher, zzblx callerCoroutineScope, ISdkConfiguration sdkConfiguration, ConnectionClient connectionClient, zzbjd dataClientReader, NodeClient nodeClient, CdmAssociationManager cdmAssociationManager, zzhxh unpairWatchController, zzczl deviceInfoManager, zzhyv watchFacesCommunicator, zzhty tilesCommunicator, NotificationFilteringModel notificationFilteringModel, a settingManager, zzbjj registerableDataClient, axa orderedBackgroundExecutor, zzcow editingSessionIoProvider, zzidk complicationStatesParser, zzbuo auditRecording, CalendarSyncModel calendarSyncModel, zzbzb bluetoothStatusMonitor, BluetoothAdapter bluetoothAdapter, com.google.android.libraries.wear.companion.setup.model.zza connectionTypeModel, com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb watchSetupStatusModel, com.google.android.libraries.wear.companion.bondloss.zzb bondLossListenerManager, zzdrl featureFlags, zzhws configurationManager, zzbyw bluetoothBondCreator, zzbyy bluetoothBondHelper, zzjxg esimModelProvider, zziiv watchFacesPhotosStorageManager, zzbpj eventLogger, zzijd photoSyncManager, zzbib capabilityManager, zzdrd featureStatesFactory, com.google.android.libraries.wear.companion.watchfaces.database.zza styleSchemaDao, zzhyi versionInfoModelFactory, zzbxl batteryModelFactory, zzbtq googleAssistantModelFactory, zzhst speechModelManagerFactory, zzbgf crossStackLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(callerCoroutineScope, "callerCoroutineScope");
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(nodeClient, "nodeClient");
        Intrinsics.checkNotNullParameter(cdmAssociationManager, "cdmAssociationManager");
        Intrinsics.checkNotNullParameter(unpairWatchController, "unpairWatchController");
        Intrinsics.checkNotNullParameter(deviceInfoManager, "deviceInfoManager");
        Intrinsics.checkNotNullParameter(watchFacesCommunicator, "watchFacesCommunicator");
        Intrinsics.checkNotNullParameter(tilesCommunicator, "tilesCommunicator");
        Intrinsics.checkNotNullParameter(notificationFilteringModel, "notificationFilteringModel");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(orderedBackgroundExecutor, "orderedBackgroundExecutor");
        Intrinsics.checkNotNullParameter(editingSessionIoProvider, "editingSessionIoProvider");
        Intrinsics.checkNotNullParameter(complicationStatesParser, "complicationStatesParser");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        Intrinsics.checkNotNullParameter(calendarSyncModel, "calendarSyncModel");
        Intrinsics.checkNotNullParameter(bluetoothStatusMonitor, "bluetoothStatusMonitor");
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(connectionTypeModel, "connectionTypeModel");
        Intrinsics.checkNotNullParameter(watchSetupStatusModel, "watchSetupStatusModel");
        Intrinsics.checkNotNullParameter(bondLossListenerManager, "bondLossListenerManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(configurationManager, "configurationManager");
        Intrinsics.checkNotNullParameter(bluetoothBondCreator, "bluetoothBondCreator");
        Intrinsics.checkNotNullParameter(bluetoothBondHelper, "bluetoothBondHelper");
        Intrinsics.checkNotNullParameter(esimModelProvider, "esimModelProvider");
        Intrinsics.checkNotNullParameter(watchFacesPhotosStorageManager, "watchFacesPhotosStorageManager");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(photoSyncManager, "photoSyncManager");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(featureStatesFactory, "featureStatesFactory");
        Intrinsics.checkNotNullParameter(styleSchemaDao, "styleSchemaDao");
        Intrinsics.checkNotNullParameter(versionInfoModelFactory, "versionInfoModelFactory");
        Intrinsics.checkNotNullParameter(batteryModelFactory, "batteryModelFactory");
        Intrinsics.checkNotNullParameter(googleAssistantModelFactory, "googleAssistantModelFactory");
        Intrinsics.checkNotNullParameter(speechModelManagerFactory, "speechModelManagerFactory");
        Intrinsics.checkNotNullParameter(crossStackLogger, "crossStackLogger");
        this.zzc = context;
        this.zzd = mainDispatcher;
        this.zze = backgroundDispatcher;
        this.zzf = callerCoroutineScope;
        this.zzg = sdkConfiguration;
        this.zzh = connectionClient;
        this.zzi = dataClientReader;
        this.zzj = nodeClient;
        this.zzk = cdmAssociationManager;
        this.zzl = unpairWatchController;
        this.zzm = deviceInfoManager;
        this.zzn = watchFacesCommunicator;
        this.zzo = tilesCommunicator;
        this.zzp = notificationFilteringModel;
        this.zzq = settingManager;
        this.zzr = registerableDataClient;
        this.zzs = orderedBackgroundExecutor;
        this.zzt = editingSessionIoProvider;
        this.zzu = complicationStatesParser;
        this.zzv = auditRecording;
        this.zzw = calendarSyncModel;
        this.zzx = bluetoothStatusMonitor;
        this.zzy = bluetoothAdapter;
        this.zzz = connectionTypeModel;
        this.zzA = watchSetupStatusModel;
        this.zzB = bondLossListenerManager;
        this.zzV = featureFlags;
        this.zzC = configurationManager;
        this.zzD = bluetoothBondCreator;
        this.zzE = bluetoothBondHelper;
        this.zzF = esimModelProvider;
        this.zzG = watchFacesPhotosStorageManager;
        this.zzH = eventLogger;
        this.zzI = photoSyncManager;
        this.zzJ = capabilityManager;
        this.zzK = featureStatesFactory;
        this.zzL = styleSchemaDao;
        this.zzW = versionInfoModelFactory;
        this.zzX = batteryModelFactory;
        this.zzY = googleAssistantModelFactory;
        this.zzM = speechModelManagerFactory;
        this.zzN = crossStackLogger;
        this.zzO = zzdsm.zza().zzb("[WatchApi]:".concat(String.valueOf(zzdtv.zza.zza())));
        this.zzP = MutexKt.Mutex$default(false, 1, null);
        this.zzQ = new LinkedHashMap();
        this.zzR = new zzbpg(null);
        this.zzT = CoroutineScopeKt.CoroutineScope(mainDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f3 A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:14:0x0044, B:50:0x0145, B:51:0x0162, B:37:0x00ed, B:39:0x00f3, B:41:0x00ff, B:43:0x0107, B:47:0x012c, B:52:0x0169, B:53:0x016d, B:55:0x0173, B:57:0x018d, B:58:0x019d, B:60:0x01a5, B:61:0x01b4, B:29:0x009b, B:31:0x00a1, B:32:0x00bb, B:34:0x00c1, B:35:0x00d7, B:36:0x00dd), top: B:69:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0173 A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:14:0x0044, B:50:0x0145, B:51:0x0162, B:37:0x00ed, B:39:0x00f3, B:41:0x00ff, B:43:0x0107, B:47:0x012c, B:52:0x0169, B:53:0x016d, B:55:0x0173, B:57:0x018d, B:58:0x019d, B:60:0x01a5, B:61:0x01b4, B:29:0x009b, B:31:0x00a1, B:32:0x00bb, B:34:0x00c1, B:35:0x00d7, B:36:0x00dd), top: B:69:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a5 A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:14:0x0044, B:50:0x0145, B:51:0x0162, B:37:0x00ed, B:39:0x00f3, B:41:0x00ff, B:43:0x0107, B:47:0x012c, B:52:0x0169, B:53:0x016d, B:55:0x0173, B:57:0x018d, B:58:0x019d, B:60:0x01a5, B:61:0x01b4, B:29:0x009b, B:31:0x00a1, B:32:0x00bb, B:34:0x00c1, B:35:0x00d7, B:36:0x00dd), top: B:69:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b4 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #1 {all -> 0x0049, blocks: (B:14:0x0044, B:50:0x0145, B:51:0x0162, B:37:0x00ed, B:39:0x00f3, B:41:0x00ff, B:43:0x0107, B:47:0x012c, B:52:0x0169, B:53:0x016d, B:55:0x0173, B:57:0x018d, B:58:0x019d, B:60:0x01a5, B:61:0x01b4, B:29:0x009b, B:31:0x00a1, B:32:0x00bb, B:34:0x00c1, B:35:0x00d7, B:36:0x00dd), top: B:69:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0105 -> B:51:0x0162). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0140 -> B:50:0x0145). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzA(List list, Continuation continuation) throws Throwable {
        zzbg zzbgVar;
        final List list2;
        Mutex mutex;
        Set<String> mutableSet;
        Iterator it;
        List listEmptyList;
        List list3;
        final ConnectionConfiguration connectionConfiguration;
        String str;
        Object objZzE;
        Map map;
        if (continuation instanceof zzbg) {
            zzbgVar = (zzbg) continuation;
            int i = zzbgVar.zzh;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbgVar.zzh = i - Integer.MIN_VALUE;
            } else {
                zzbgVar = new zzbg(this, continuation);
            }
        }
        Object obj = zzbgVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbgVar.zzh;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = this.zzP;
                list2 = list;
                zzbgVar.zza = list2;
                zzbgVar.zzb = mutex2;
                zzbgVar.zzh = 1;
                if (mutex2.lock(null, zzbgVar) != coroutine_suspended) {
                    mutex = mutex2;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    str = zzbgVar.zzi;
                    ConnectionConfiguration connectionConfiguration2 = (ConnectionConfiguration) zzbgVar.zze;
                    Iterator it2 = (Iterator) zzbgVar.zzd;
                    Set set = (Set) zzbgVar.zzc;
                    Mutex mutex3 = (Mutex) zzbgVar.zzb;
                    List list4 = (List) zzbgVar.zza;
                    try {
                        ResultKt.throwOnFailure(obj);
                        connectionConfiguration = connectionConfiguration2;
                        it = it2;
                        mutableSet = set;
                        mutex = mutex3;
                        list3 = list4;
                        zzbgVar.zza = list3;
                        zzbgVar.zzb = mutex;
                        zzbgVar.zzc = mutableSet;
                        zzbgVar.zzd = it;
                        zzbgVar.zze = str;
                        zzbgVar.zzi = null;
                        zzbgVar.zzh = 3;
                        objZzE = zzE(str, connectionConfiguration, zzbgVar);
                        if (objZzE != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        mutex3.unlock(null);
                        throw th;
                    }
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) zzbgVar.zze;
                it = (Iterator) zzbgVar.zzd;
                Set set2 = (Set) zzbgVar.zzc;
                mutex = (Mutex) zzbgVar.zzb;
                list3 = (List) zzbgVar.zza;
                ResultKt.throwOnFailure(obj);
                zzcp zzcpVar = (zzcp) obj;
                this.zzQ.put(str, zzcpVar);
                BuildersKt__Builders_commonKt.launch$default(this.zzT, null, null, new zzbi(zzcpVar, null), 3, null);
                List list5 = list3;
                String nodeId = str;
                list2 = list5;
                mutableSet = set2;
                mutableSet.remove(nodeId);
                while (it.hasNext()) {
                    connectionConfiguration = (ConnectionConfiguration) it.next();
                    nodeId = connectionConfiguration.getNodeId();
                    if (nodeId != null) {
                        if (!this.zzQ.containsKey(nodeId)) {
                            this.zzO.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzam
                                @Override // kotlin.jvm.functions.Function0
                                public final /* synthetic */ Object invoke() {
                                    int i3 = zzbr.zza;
                                    ConnectionConfiguration connectionConfiguration3 = connectionConfiguration;
                                    new StringBuilder(String.valueOf(connectionConfiguration3).length() + 20);
                                    Objects.toString(connectionConfiguration3);
                                    return "Found watch config: ".concat(String.valueOf(connectionConfiguration3));
                                }
                            });
                            zzbgVar.zza = list2;
                            zzbgVar.zzb = mutex;
                            zzbgVar.zzc = mutableSet;
                            zzbgVar.zzd = it;
                            zzbgVar.zze = connectionConfiguration;
                            zzbgVar.zzi = nodeId;
                            zzbgVar.zzh = 2;
                            if (zzC(connectionConfiguration, zzbgVar) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list3 = list2;
                            str = nodeId;
                            zzbgVar.zza = list3;
                            zzbgVar.zzb = mutex;
                            zzbgVar.zzc = mutableSet;
                            zzbgVar.zzd = it;
                            zzbgVar.zze = str;
                            zzbgVar.zzi = null;
                            zzbgVar.zzh = 3;
                            objZzE = zzE(str, connectionConfiguration, zzbgVar);
                            if (objZzE != coroutine_suspended) {
                                set2 = mutableSet;
                                obj = objZzE;
                                zzcp zzcpVar2 = (zzcp) obj;
                                this.zzQ.put(str, zzcpVar2);
                                BuildersKt__Builders_commonKt.launch$default(this.zzT, null, null, new zzbi(zzcpVar2, null), 3, null);
                                List list52 = list3;
                                String nodeId2 = str;
                                list2 = list52;
                                mutableSet = set2;
                            }
                            return coroutine_suspended;
                        }
                        mutableSet.remove(nodeId2);
                        while (it.hasNext()) {
                        }
                    }
                }
                for (final String str2 : mutableSet) {
                    this.zzO.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzap
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            int i3 = zzbr.zza;
                            return "Removing unpaired watch config: ".concat(String.valueOf(str2));
                        }
                    });
                    zzcp zzcpVar3 = (zzcp) this.zzQ.remove(str2);
                    if (zzcpVar3 != null) {
                        BuildersKt__Builders_commonKt.launch$default(this.zzT, null, null, new zzbj(zzcpVar3, null), 3, null);
                    }
                }
                map = this.zzQ;
                if (map.isEmpty()) {
                    this.zzO.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzan
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            return zzbr.zzw(this.zza, list2);
                        }
                    });
                    listEmptyList = CollectionsKt.toList(map.values());
                } else {
                    this.zzO.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzao
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            int i3 = zzbr.zza;
                            int size = list2.size();
                            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 53);
                            sb.append("Found ");
                            sb.append(size);
                            sb.append(" configs, but all configs were missing a nodeId");
                            return sb.toString();
                        }
                    });
                    listEmptyList = CollectionsKt.emptyList();
                }
                mutex.unlock(null);
                return listEmptyList;
            }
            Mutex mutex4 = (Mutex) zzbgVar.zzb;
            List list6 = (List) zzbgVar.zza;
            ResultKt.throwOnFailure(obj);
            mutex = mutex4;
            list2 = list6;
            if (!list2.isEmpty()) {
                mutableSet = CollectionsKt.toMutableSet(this.zzQ.keySet());
                it = list2.iterator();
                while (it.hasNext()) {
                }
                while (r1.hasNext()) {
                }
                map = this.zzQ;
                if (map.isEmpty()) {
                }
                mutex.unlock(null);
                return listEmptyList;
            }
            this.zzO.zzg(zzal.zza);
            Map map2 = this.zzQ;
            List list7 = CollectionsKt.toList(map2.values());
            map2.clear();
            Iterator it3 = list7.iterator();
            while (it3.hasNext()) {
                BuildersKt__Builders_commonKt.launch$default(this.zzT, null, null, new zzbh((zzcp) it3.next(), null), 3, null);
            }
            listEmptyList = CollectionsKt.emptyList();
            mutex.unlock(null);
            return listEmptyList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (r5.zze(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzB(List list, Continuation continuation) {
        zzat zzatVar;
        if (continuation instanceof zzat) {
            zzatVar = (zzat) continuation;
            int i = zzatVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzatVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzatVar = new zzat(this, continuation);
            }
        }
        Object obj = zzatVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzatVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.zzO.zzi(zzad.zza);
            com.google.android.libraries.wear.companion.setup.model.zza zzaVar = this.zzz;
            zzatVar.zza = list;
            zzatVar.zzd = 1;
            if (zzaVar.zzc(list, zzatVar) != coroutine_suspended) {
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
        list = (List) zzatVar.zza;
        ResultKt.throwOnFailure(obj);
        com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzbVar = this.zzA;
        zzatVar.zza = null;
        zzatVar.zzd = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        if (r6.zzd(r8, r7, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzC(final ConnectionConfiguration connectionConfiguration, Continuation continuation) {
        zzbq zzbqVar;
        String address;
        Object objZza;
        if (continuation instanceof zzbq) {
            zzbqVar = (zzbq) continuation;
            int i = zzbqVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbqVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbqVar = new zzbq(this, continuation);
            }
        }
        Object obj = zzbqVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbqVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            address = connectionConfiguration.getAddress();
            if (address == null) {
                return Unit.INSTANCE;
            }
            com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzbVar = this.zzA;
            zzbqVar.zza = connectionConfiguration;
            zzbqVar.zze = address;
            zzbqVar.zzd = 1;
            objZza = zzbVar.zza(address, zzbqVar);
            if (objZza != coroutine_suspended) {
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
        String str = zzbqVar.zze;
        ConnectionConfiguration connectionConfiguration2 = (ConnectionConfiguration) zzbqVar.zza;
        ResultKt.throwOnFailure(obj);
        address = str;
        connectionConfiguration = connectionConfiguration2;
        objZza = obj;
        if (((WatchSetupStatus) objZza) == null) {
            this.zzO.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzae
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i3 = zzbr.zza;
                    return "WatchSetupStatus is missing for ".concat(String.valueOf(connectionConfiguration.getNodeId()));
                }
            });
            com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzbVar2 = this.zzA;
            WatchSetupStatus watchSetupStatus = WatchSetupStatus.FINISHED;
            zzbqVar.zza = null;
            zzbqVar.zze = null;
            zzbqVar.zzd = 2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzD(ConnectionConfiguration connectionConfiguration, Continuation continuation) {
        zzau zzauVar;
        ConnectionType connectionType;
        final ConnectionType connectionType2;
        List<DataItemFilter> allowedDataItemFilters;
        if (continuation instanceof zzau) {
            zzauVar = (zzau) continuation;
            int i = zzauVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzauVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzauVar = new zzau(this, continuation);
            }
        }
        Object objZzb = zzauVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzauVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            String address = connectionConfiguration.getAddress();
            if (address == null) {
                connectionType = null;
                if (connectionType == null) {
                    return connectionType;
                }
                if (connectionConfiguration.getRestrictions() == null) {
                    connectionType2 = ConnectionType.TETHERED;
                } else {
                    ConnectionRestrictions restrictions = connectionConfiguration.getRestrictions();
                    if (restrictions == null || (allowedDataItemFilters = restrictions.getAllowedDataItemFilters()) == null) {
                        connectionType2 = ConnectionType.UNTETHERED;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = allowedDataItemFilters.iterator();
                        while (it.hasNext()) {
                            String path = ((DataItemFilter) it.next()).getUri().getPath();
                            if (path != null) {
                                arrayList.add(path);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                if (StringsKt.contains$default((CharSequence) it2.next(), (CharSequence) "setup/restricted", false, 2, (Object) null)) {
                                    connectionType2 = ConnectionType.RESTRICTED;
                                    break;
                                }
                            }
                            connectionType2 = ConnectionType.UNTETHERED;
                        }
                    }
                }
                this.zzO.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzaf
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        int i3 = zzbr.zza;
                        ConnectionType connectionType3 = connectionType2;
                        new StringBuilder(String.valueOf(connectionType3).length() + 56);
                        Objects.toString(connectionType3);
                        return "Couldn't read ConnectionType from db, guessing it to be ".concat(String.valueOf(connectionType3));
                    }
                });
                return connectionType2;
            }
            com.google.android.libraries.wear.companion.setup.model.zza zzaVar = this.zzz;
            zzauVar.zza = connectionConfiguration;
            zzauVar.zzd = 1;
            objZzb = zzaVar.zzb(address, zzauVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            connectionConfiguration = (ConnectionConfiguration) zzauVar.zza;
            ResultKt.throwOnFailure(objZzb);
        }
        connectionType = (ConnectionType) objZzb;
        if (connectionType == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r1v35, types: [com.google.android.libraries.wear.companion.esim.model.EsimModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzE(String str, ConnectionConfiguration connectionConfiguration, Continuation continuation) {
        zzas zzasVar;
        zzdss zzdssVar;
        GoogleAssistantModel googleAssistantModel;
        zzbr zzbrVar;
        String str2;
        zzhyg zzhygVar;
        PackageManager packageManager;
        zzilr zzilrVar;
        zzbrn zzbrnVar;
        zzfrd zzfrdVar;
        zzbvt zzbvtVar;
        zzimv zzimvVar;
        zziic zziicVar;
        zzdbb zzdbbVar;
        String str3;
        zzhwf zzhwfVar;
        BluetoothAdapter bluetoothAdapter;
        zzdic zzdicVar;
        zzfzk zzfzkVar;
        FeatureStatesModel featureStatesModel;
        BatteryModel batteryModel;
        CoroutineDispatcher coroutineDispatcher;
        NodeClient nodeClient;
        ConnectionClient connectionClient;
        ISdkConfiguration iSdkConfiguration;
        zzblx zzblxVar;
        CdmAssociationManager cdmAssociationManager;
        zzczl zzczlVar;
        zzbzb zzbzbVar;
        String str4;
        zzhwq zzhwqVar;
        zzhxz zzhxzVar;
        Object obj;
        ConnectionConfiguration connectionConfiguration2;
        if (continuation instanceof zzas) {
            zzasVar = (zzas) continuation;
            int i = zzasVar.zzn;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzasVar.zzn = i - Integer.MIN_VALUE;
            } else {
                zzasVar = new zzas(this, continuation);
            }
        }
        zzas zzasVar2 = zzasVar;
        Object obj2 = zzasVar2.zzl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzasVar2.zzn;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FeatureStatesModel featureStatesModelZza = this.zzK.zza(str).zza();
            zzhxz zzhxzVar2 = new zzhxz(str);
            zzhwq zzhwqVar2 = new zzhwq(str);
            zzbjd zzbjdVar = this.zzi;
            CoroutineDispatcher coroutineDispatcher2 = this.zzd;
            CoroutineDispatcher coroutineDispatcher3 = this.zze;
            Context context = this.zzc;
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            zzhzg zzhzgVar = new zzhzg(str, zzbjdVar, coroutineDispatcher2, coroutineDispatcher3, resources, this.zzr);
            zzdrl zzdrlVar = this.zzV;
            Locale locale = ConfigurationCompat.getLocales(context.getResources().getConfiguration()).get(0);
            Intrinsics.checkNotNull(locale);
            zzbib zzbibVar = this.zzJ;
            zzhyv zzhyvVar = this.zzn;
            zzijd zzijdVar = this.zzI;
            com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar = this.zzL;
            ISdkConfiguration iSdkConfiguration2 = this.zzg;
            zziic zziicVar2 = new zziic(str, context, coroutineDispatcher2, coroutineDispatcher3, zzdrlVar, locale, zzbibVar, zzhyvVar, zzhzgVar, zzijdVar, zzaVar, iSdkConfiguration2.getMemoryOptimizationConfiguration(), zzhxzVar2.zze(), this.zzt, this.zzu, this.zzN);
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zziic.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(zziicVar2);
            zzhty zzhtyVar = this.zzo;
            axa axaVar = this.zzs;
            Resources resources2 = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
            zzhwf zzhwfVar2 = new zzhwf(str, zzhtyVar, axaVar, resources2, zzhxzVar2.zze(), coroutineDispatcher2, coroutineDispatcher3, iSdkConfiguration2.getMemoryOptimizationConfiguration());
            BatteryModel batteryModelZzb = this.zzX.zzb(str);
            zzfzk zzfzkVar2 = new zzfzk(str, this.zzq, this.zzv, coroutineDispatcher2, this.zzp, new zzfzu(str), new zzfyx(connectionConfiguration.getAddress()), zzdrlVar);
            zzhyg zzhygVarZza = this.zzW.zza(str);
            zzilr zzilrVar2 = new zzilr(str, zzhygVarZza, new zziky(str));
            zzbrn zzbrnVar2 = new zzbrn(str);
            zzbrnVar2.zze();
            zzfrd zzfrdVar2 = new zzfrd(str);
            zzfrdVar2.zzj();
            zzbvt zzbvtVar2 = new zzbvt(str);
            zzbvtVar2.zzl();
            zzimv zzimvVar2 = new zzimv(str);
            GoogleAssistantModel googleAssistantModelZzb = this.zzY.zzb(str);
            zzdic zzdicVarZza = ((zzdid) this.zzF).zzb();
            Intrinsics.checkNotNullExpressionValue(zzdicVarZza, "get(...)");
            zzdicVarZza.initialize(str, zzhygVarZza.getVersionInfo());
            zzdbb zzdbbVar2 = new zzdbb(str, coroutineDispatcher2);
            zzdbbVar2.zze();
            googleAssistantModel = googleAssistantModelZzb;
            String name = connectionConfiguration.getName();
            Intrinsics.checkNotNull(name);
            String address = connectionConfiguration.getAddress();
            NodeClient nodeClient2 = this.zzj;
            ConnectionClient connectionClient2 = this.zzh;
            zzblx zzblxVar2 = this.zzf;
            CdmAssociationManager cdmAssociationManager2 = this.zzk;
            zzczl zzczlVar2 = this.zzm;
            zzbzb zzbzbVar2 = this.zzx;
            PackageManager packageManager2 = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager2, "getPackageManager(...)");
            BluetoothAdapter bluetoothAdapter2 = this.zzy;
            zzasVar2.zzo = str;
            zzasVar2.zza = connectionConfiguration;
            zzasVar2.zzp = (zzdrc) featureStatesModelZza;
            zzasVar2.zzq = zzhxzVar2;
            zzasVar2.zzr = zzhwqVar2;
            zzasVar2.zzs = zziicVar2;
            zzasVar2.zzt = zzhwfVar2;
            zzasVar2.zzu = (zzbxj) batteryModelZzb;
            zzasVar2.zzv = zzfzkVar2;
            zzasVar2.zzw = zzhygVarZza;
            zzasVar2.zzx = zzilrVar2;
            zzasVar2.zzy = zzbrnVar2;
            zzasVar2.zzz = zzfrdVar2;
            zzasVar2.zzA = zzbvtVar2;
            zzasVar2.zzB = zzimvVar2;
            zzasVar2.zzC = (zzbto) googleAssistantModel;
            zzasVar2.zzb = zzdicVarZza;
            zzasVar2.zzD = zzdbbVar2;
            zzasVar2.zzc = null;
            zzasVar2.zzE = name;
            zzasVar2.zzF = address;
            zzasVar2.zzd = iSdkConfiguration2;
            zzasVar2.zze = nodeClient2;
            zzasVar2.zzf = connectionClient2;
            zzasVar2.zzG = zzblxVar2;
            zzasVar2.zzg = cdmAssociationManager2;
            zzasVar2.zzh = zzczlVar2;
            zzasVar2.zzi = coroutineDispatcher2;
            zzasVar2.zzj = zzbzbVar2;
            zzasVar2.zzk = packageManager2;
            zzasVar2.zzH = bluetoothAdapter2;
            zzasVar2.zzn = 1;
            zzbrVar = this;
            Object objZzD = zzbrVar.zzD(connectionConfiguration, zzasVar2);
            if (objZzD == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            zzhygVar = zzhygVarZza;
            packageManager = packageManager2;
            zzilrVar = zzilrVar2;
            zzbrnVar = zzbrnVar2;
            zzfrdVar = zzfrdVar2;
            zzbvtVar = zzbvtVar2;
            zzimvVar = zzimvVar2;
            zziicVar = zziicVar2;
            zzdbbVar = zzdbbVar2;
            str3 = name;
            zzhwfVar = zzhwfVar2;
            bluetoothAdapter = bluetoothAdapter2;
            zzdicVar = zzdicVarZza;
            zzfzkVar = zzfzkVar2;
            featureStatesModel = featureStatesModelZza;
            batteryModel = batteryModelZzb;
            coroutineDispatcher = coroutineDispatcher2;
            nodeClient = nodeClient2;
            connectionClient = connectionClient2;
            iSdkConfiguration = iSdkConfiguration2;
            zzblxVar = zzblxVar2;
            cdmAssociationManager = cdmAssociationManager2;
            zzczlVar = zzczlVar2;
            zzbzbVar = zzbzbVar2;
            str4 = address;
            zzhwqVar = zzhwqVar2;
            zzhxzVar = zzhxzVar2;
            obj = objZzD;
            connectionConfiguration2 = connectionConfiguration;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            BluetoothAdapter bluetoothAdapter3 = zzasVar2.zzH;
            PackageManager packageManager3 = (PackageManager) zzasVar2.zzk;
            zzbzb zzbzbVar3 = (zzbzb) zzasVar2.zzj;
            CoroutineDispatcher coroutineDispatcher4 = (CoroutineDispatcher) zzasVar2.zzi;
            zzczl zzczlVar3 = (zzczl) zzasVar2.zzh;
            CdmAssociationManager cdmAssociationManager3 = (CdmAssociationManager) zzasVar2.zzg;
            zzblx zzblxVar3 = zzasVar2.zzG;
            ConnectionClient connectionClient3 = (ConnectionClient) zzasVar2.zzf;
            NodeClient nodeClient3 = (NodeClient) zzasVar2.zze;
            ISdkConfiguration iSdkConfiguration3 = (ISdkConfiguration) zzasVar2.zzd;
            String str5 = zzasVar2.zzF;
            String str6 = zzasVar2.zzE;
            zzdbb zzdbbVar3 = zzasVar2.zzD;
            obj = obj2;
            ?? r1 = (EsimModel) zzasVar2.zzb;
            googleAssistantModel = zzasVar2.zzC;
            zzimv zzimvVar3 = zzasVar2.zzB;
            zzbvt zzbvtVar3 = zzasVar2.zzA;
            zzfrd zzfrdVar3 = zzasVar2.zzz;
            zzbrn zzbrnVar3 = zzasVar2.zzy;
            zzilr zzilrVar3 = zzasVar2.zzx;
            zzhyg zzhygVar2 = zzasVar2.zzw;
            zzfzk zzfzkVar3 = zzasVar2.zzv;
            zzbxj zzbxjVar = zzasVar2.zzu;
            zzhwf zzhwfVar3 = zzasVar2.zzt;
            zziic zziicVar3 = zzasVar2.zzs;
            zzhwq zzhwqVar3 = zzasVar2.zzr;
            zzhxzVar = zzasVar2.zzq;
            zzdrc zzdrcVar = zzasVar2.zzp;
            ConnectionConfiguration connectionConfiguration3 = (ConnectionConfiguration) zzasVar2.zza;
            String str7 = zzasVar2.zzo;
            ResultKt.throwOnFailure(obj);
            zzbrVar = this;
            connectionConfiguration2 = connectionConfiguration3;
            zzdicVar = r1;
            zzimvVar = zzimvVar3;
            zzbvtVar = zzbvtVar3;
            bluetoothAdapter = bluetoothAdapter3;
            packageManager = packageManager3;
            zzbzbVar = zzbzbVar3;
            coroutineDispatcher = coroutineDispatcher4;
            zzczlVar = zzczlVar3;
            cdmAssociationManager = cdmAssociationManager3;
            str2 = str7;
            zzblxVar = zzblxVar3;
            connectionClient = connectionClient3;
            nodeClient = nodeClient3;
            iSdkConfiguration = iSdkConfiguration3;
            str4 = str5;
            str3 = str6;
            zzdbbVar = zzdbbVar3;
            zzfrdVar = zzfrdVar3;
            zzbrnVar = zzbrnVar3;
            zzilrVar = zzilrVar3;
            zzhygVar = zzhygVar2;
            zzfzkVar = zzfzkVar3;
            batteryModel = zzbxjVar;
            zzhwfVar = zzhwfVar3;
            zziicVar = zziicVar3;
            zzhwqVar = zzhwqVar3;
            featureStatesModel = zzdrcVar;
        }
        GoogleAssistantModel googleAssistantModel2 = googleAssistantModel;
        return new zzcp(str2, str3, str4, iSdkConfiguration, nodeClient, connectionClient, zzblxVar, cdmAssociationManager, zzczlVar, coroutineDispatcher, zzhwqVar, zzbzbVar, packageManager, bluetoothAdapter, zzbrVar.zzA, zzbrVar.zzV, zzbrVar.zzB, zzbrVar.zzE, (ConnectionType) obj, zzcpv.zza(connectionConfiguration2), zzhxzVar.zze().map((Function1) zzag.zza), zzhxzVar.zze().map((Function1) zzah.zza), zziicVar, zzhwfVar, zzfzkVar, batteryModel, zzhygVar, zzbrnVar, zzdicVar, zzilrVar, zzbrVar.zzw, zzfrdVar, zzimvVar, zzbvtVar, googleAssistantModel2, zzdbbVar, zzbrVar.zzG, null, zzbrVar.zzI, featureStatesModel, zzbrVar.zzM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzF(List list, zzbyb zzbybVar) {
        String string;
        List<zzcp> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (zzcp zzcpVar : list2) {
            zzbya zzbyaVar = zzbyb.zza;
            String str = zzcpVar.getMacAddress().get();
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            String address = str;
            Intrinsics.checkNotNullParameter(address, "address");
            try {
                string = zzbyaVar.zza(address).toString();
            } catch (IllegalArgumentException unused) {
                if (zzbyb.zzc) {
                    string = "INVALID_MAC_ADDRESS";
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(address).length() + 21);
                    sb.append("INVALID_MAC_ADDRESS(");
                    sb.append(address);
                    sb.append(")");
                    string = sb.toString();
                }
            }
            arrayList.add(string);
        }
        StringBuilder sb2 = new StringBuilder(zzbybVar.toString().length() + 42 + arrayList.toString().length());
        sb2.append("No paired watch with address ");
        sb2.append(zzbybVar);
        sb2.append(". Found only ");
        sb2.append(arrayList);
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzc(zzbr zzbrVar, Continuation continuation) throws Throwable {
        zzbe zzbeVar;
        Object objZza;
        zzbr zzbrVar2;
        Object obj;
        List list;
        List list2;
        zzbr zzbrVar3;
        if (continuation instanceof zzbe) {
            zzbeVar = (zzbe) continuation;
            int i = zzbeVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbeVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbeVar = new zzbe(zzbrVar, continuation);
            }
        }
        Object objZzA = zzbeVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbeVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzA);
            zzbrVar.zzO.zzg(zzar.zza);
            zzhws zzhwsVar = zzbrVar.zzC;
            zzbeVar.zze = zzbrVar;
            zzbeVar.zzd = 1;
            objZza = zzhwsVar.zza(zzbeVar);
            if (objZza != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) zzbeVar.zza;
                zzbrVar3 = zzbeVar.zze;
                ResultKt.throwOnFailure(objZzA);
                zzbrVar3.zzR.zzb(Result.m4794boximpl(list2));
                return Unit.INSTANCE;
            }
            obj = (List) zzbeVar.zza;
            zzbrVar2 = zzbeVar.zze;
            ResultKt.throwOnFailure(objZzA);
            list = (List) objZzA;
            if (!Intrinsics.areEqual(list, obj)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strOrNull = ((zzcp) it.next()).getMacAddress().orNull();
                    if (strOrNull != null) {
                        arrayList.add(strOrNull);
                    }
                }
                zzbeVar.zze = zzbrVar2;
                zzbeVar.zza = list;
                zzbeVar.zzd = 3;
                if (zzbrVar2.zzB(arrayList, zzbeVar) != coroutine_suspended) {
                    list2 = list;
                    zzbrVar3 = zzbrVar2;
                    zzbrVar3.zzR.zzb(Result.m4794boximpl(list2));
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        zzbrVar = zzbeVar.zze;
        ResultKt.throwOnFailure(objZzA);
        objZza = ((Result) objZzA).getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            zzdbp zzdbpVar = zzbrVar.zzO;
            zzdbpVar.zzf(exc, zzz.zza);
            zzbrVar.zzR.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(exc instanceof ApiException ? WatchApi.PairedWatchesError.API_UNAVAILABLE : WatchApi.PairedWatchesError.UNKNOWN)));
            zzdbpVar.zzg(zzaq.zza);
            Job job = zzbrVar.zzS;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            zzbrVar.zzS = BuildersKt__Builders_commonKt.launch$default(zzbrVar.zzT, null, null, new zzbf(zzbrVar, null), 3, null);
            return Unit.INSTANCE;
        }
        List list3 = (List) objZza;
        Result result = (Result) zzbrVar.zzR.zzc().getCurrentValue();
        if (result != null) {
            Object zza2 = result.getZza();
            obj = (List) (true != (zza2 instanceof com.google.android.libraries.wear.common.result.zza) ? zza2 : null);
        }
        zzbeVar.zze = zzbrVar;
        zzbeVar.zza = obj;
        zzbeVar.zzd = 2;
        objZzA = zzbrVar.zzA(list3, zzbeVar);
        if (objZzA != coroutine_suspended) {
            zzbrVar2 = zzbrVar;
            obj = obj;
            list = (List) objZzA;
            if (!Intrinsics.areEqual(list, obj)) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public static /* synthetic */ SingleValueStream zzg(zzbr zzbrVar, zzhxk zzhxkVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(zzbrVar.zzT, null, null, new zzbp(((i & 16) == 0) & z4, zzhxkVar, zzbrVar, ((i & 2) == 0) & z, ((i & 8) == 0) & z3, (!((i & 4) == 0)) | z2, ((i & 32) == 0) & z5, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    public static /* synthetic */ String zzw(zzbr zzbrVar, List list) {
        int size = zzbrVar.zzQ.size();
        int size2 = list.size();
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 20 + String.valueOf(size2).length() + 8);
        sb.append("Built ");
        sb.append(size);
        sb.append(" watches from ");
        sb.append(size2);
        sb.append(" configs");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhxi, com.google.android.libraries.wear.companion.watch.WatchApi
    public final ValueStream<Result<List<zzcp>, WatchApi.PairedWatchesError>> getPairedWatches() {
        return this.zzR.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.WatchApi
    public final Watch getWatchByPeerId(final String watchPeerId) {
        Intrinsics.checkNotNullParameter(watchPeerId, "watchPeerId");
        Result result = (Result) this.zzR.zza();
        Object obj = null;
        if (result == null) {
            this.zzO.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzaa
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = zzbr.zza;
                    String str = watchPeerId;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 54);
                    sb.append("getWatchByPeerId(");
                    sb.append(str);
                    sb.append("): watch not found due to EMPTY_CACHE");
                    return sb.toString();
                }
            });
            return null;
        }
        Object zza2 = result.getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza2);
        if (objM4798errorOrNullimpl != null) {
            final WatchApi.PairedWatchesError pairedWatchesError = (WatchApi.PairedWatchesError) objM4798errorOrNullimpl;
            this.zzO.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzab
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = zzbr.zza;
                    String str = watchPeerId;
                    int length = String.valueOf(str).length();
                    WatchApi.PairedWatchesError pairedWatchesError2 = pairedWatchesError;
                    StringBuilder sb = new StringBuilder(length + 43 + pairedWatchesError2.toString().length());
                    sb.append("getWatchByPeerId(");
                    sb.append(str);
                    sb.append("): watch not found due to ");
                    sb.append(pairedWatchesError2);
                    return sb.toString();
                }
            });
            return null;
        }
        Iterator it = ((List) zza2).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((zzcp) next).getPeerId(), watchPeerId)) {
                obj = next;
                break;
            }
        }
        zzcp zzcpVar = (zzcp) obj;
        if (zzcpVar == null) {
            this.zzO.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzac
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = zzbr.zza;
                    String str = watchPeerId;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 35);
                    sb.append("getWatchByPeerId(");
                    sb.append(str);
                    sb.append("): watch not found");
                    return sb.toString();
                }
            });
        }
        return zzcpVar;
    }

    @Override // com.google.android.libraries.wear.companion.watch.WatchApi
    public final SingleValueStream<RePairResult> rePairWatch(Watch watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        zzbpj.zzb(this.zzH, zzcnx.zzd, null, 0L, 6, null);
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzT, null, null, new zzbc(watch, this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.WatchApi
    public final void refreshPairedWatches() {
        BuildersKt__Builders_commonKt.launch$default(this.zzT, null, null, new zzbd(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.watch.WatchApi
    public final SingleValueStream<UnpairResult> removeWatchConfiguration(Watch watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        zzbpj.zzb(this.zzH, zzcnx.zzc, null, 0L, 6, null);
        Unit unit = Unit.INSTANCE;
        return zzg(this, (zzhxk) watch, false, false, false, true, false, 32, null);
    }

    @Override // com.google.android.libraries.wear.companion.watch.WatchApi
    public final SingleValueStream<UnpairResult> unpairWatch(Watch watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        return zzg(this, (zzhxk) watch, false, false, false, false, false, 60, null);
    }

    public final Map zza() {
        return this.zzQ;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhxi
    public final Object zzb(Continuation continuation) {
        return zzc(this, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhxi
    @Deprecated(message = "Find by BluetoothAddress instead", replaceWith = @ReplaceWith(expression = "findWatchByBluetoothAddress(BluetoothAddress.checkAddress(address), logErrors)", imports = {}))
    public final zzhxk zzd(String address, boolean z) {
        Intrinsics.checkNotNullParameter(address, "address");
        try {
            return zzh(zzbyb.zza.zza(address), true);
        } catch (IllegalArgumentException e) {
            this.zzO.zzf(e, zzai.zza);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhxi
    /* renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzcp zzh(final zzbyb address, boolean z) {
        Object objCreateFailure;
        Object next;
        Intrinsics.checkNotNullParameter(address, "address");
        Result result = (Result) this.zzR.zzc().getCurrentValue();
        if (result != null) {
            objCreateFailure = result.getZza();
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objCreateFailure);
            if (objM4798errorOrNullimpl != null) {
                objCreateFailure = Result.INSTANCE.createFailure(((WatchApi.PairedWatchesError) objM4798errorOrNullimpl).toString());
            }
        } else {
            objCreateFailure = Result.INSTANCE.createFailure("UNINITIALIZED");
        }
        Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objCreateFailure);
        if (objM4798errorOrNullimpl2 != null) {
            final String str = (String) objM4798errorOrNullimpl2;
            this.zzO.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzaj
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = zzbr.zza;
                    return "Watch list not available: ".concat(str);
                }
            });
            return null;
        }
        final List list = (List) objCreateFailure;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((zzcp) next).getMacAddress().get(), address.zza())) {
                break;
            }
        }
        zzcp zzcpVar = (zzcp) next;
        if (!z || zzcpVar != null) {
            return zzcpVar;
        }
        this.zzO.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzak
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzbr.zzF(list, address);
            }
        });
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhxi
    public final SingleValueStream zzf(zzhxk watch, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        return zzg(this, watch, false, z2, z3, false, false, 48, null);
    }

    public final void zzx(zzbzc bluetoothDevice) {
        Intrinsics.checkNotNullParameter(bluetoothDevice, "bluetoothDevice");
        BuildersKt__Builders_commonKt.launch$default(this.zzT, null, null, new zzbl(bluetoothDevice, this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.watch.WatchApi
    public final SingleValueStream<UnpairResult> unpairWatch(Watch watch, boolean z) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        return zzg(this, (zzhxk) watch, z, true, false, false, false, 56, null);
    }

    @Override // com.google.android.libraries.wear.companion.watch.WatchApi
    public final SingleValueStream<UnpairResult> unpairWatch(Watch watch, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        return zzg(this, (zzhxk) watch, z, z2, false, false, false, 48, null);
    }

    @Override // com.google.android.libraries.wear.companion.watch.WatchApi
    public final SingleValueStream<UnpairResult> unpairWatch(Watch watch, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        return zzg(this, (zzhxk) watch, z, z2, false, false, z3, 16, null);
    }
}
