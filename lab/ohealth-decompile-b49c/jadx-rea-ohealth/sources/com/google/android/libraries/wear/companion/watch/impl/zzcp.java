package com.google.android.libraries.wear.companion.watch.impl;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzakd;
import com.google.android.gms.internal.wear_companion.zzbiy;
import com.google.android.gms.internal.wear_companion.zzblx;
import com.google.android.gms.internal.wear_companion.zzbna;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbnf;
import com.google.android.gms.internal.wear_companion.zzbng;
import com.google.android.gms.internal.wear_companion.zzbpe;
import com.google.android.gms.internal.wear_companion.zzbpg;
import com.google.android.gms.internal.wear_companion.zzbrn;
import com.google.android.gms.internal.wear_companion.zzbux;
import com.google.android.gms.internal.wear_companion.zzbyy;
import com.google.android.gms.internal.wear_companion.zzbzb;
import com.google.android.gms.internal.wear_companion.zzcjo;
import com.google.android.gms.internal.wear_companion.zzcpw;
import com.google.android.gms.internal.wear_companion.zzcwv;
import com.google.android.gms.internal.wear_companion.zzczl;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzdtv;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfrd;
import com.google.android.gms.internal.wear_companion.zzfre;
import com.google.android.gms.internal.wear_companion.zzhst;
import com.google.android.gms.internal.wear_companion.zzhwk;
import com.google.android.gms.internal.wear_companion.zzhxk;
import com.google.android.gms.internal.wear_companion.zziic;
import com.google.android.gms.internal.wear_companion.zziiv;
import com.google.android.gms.internal.wear_companion.zzijd;
import com.google.android.gms.internal.wear_companion.zzimw;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.NodeClient;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.accounts.GoogleAccountsModel;
import com.google.android.libraries.wear.companion.assistant.GoogleAssistantModel;
import com.google.android.libraries.wear.companion.battery.BatteryModel;
import com.google.android.libraries.wear.companion.bondloss.BondLossEvent;
import com.google.android.libraries.wear.companion.calendar.CalendarSyncModel;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.deviceusagemetrics.DeviceUsageMetricsModel;
import com.google.android.libraries.wear.companion.esim.model.EsimModel;
import com.google.android.libraries.wear.companion.featurestates.FeatureStatesModel;
import com.google.android.libraries.wear.companion.finder.FinderModel;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingModel;
import com.google.android.libraries.wear.companion.settings.SettingsModel;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import com.google.android.libraries.wear.companion.speech.SpeechModelManager;
import com.google.android.libraries.wear.companion.tiles.model.TilesModel;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.NetworkConnectionType;
import com.google.android.libraries.wear.companion.watch.screeninfo.ScreenDimensions;
import com.google.android.libraries.wear.companion.watch.version.VersionInfoModel;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.google.android.libraries.wear.companion.watchlicenses.LicensesModel;
import com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel;
import com.google.common.base.Optional;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes4.dex */
public final class zzcp implements zzhxk {
    private static final long zzY;
    private static final Set zzZ;
    public static final zzbu zza = new zzbu(null);
    private static final Set zzaa;
    private final VersionInfoModel zzA;
    private final zzbrn zzB;
    private final EsimModel zzC;
    private final LicensesModel zzD;
    private final CalendarSyncModel zzE;
    private final zzfrd zzF;
    private final zzimw zzG;
    private final zzbux zzH;
    private final GoogleAssistantModel zzI;
    private final DeviceUsageMetricsModel zzJ;
    private final zziiv zzK;
    private final FinderModel zzL;
    private final zzijd zzM;
    private final FeatureStatesModel zzN;
    private final zzhst zzO;
    private final String[] zzP;
    private final String zzQ;
    private final NodeClient.OnConnectedNodesListener zzR;
    private zzcwv zzS;
    private final MutableSharedFlow zzT;
    private Job zzU;
    private final zzbpg zzV;
    private final Lazy zzW;
    private ValueStream zzX;
    private final zzdrl zzab;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final ISdkConfiguration zze;
    private final NodeClient zzf;
    private final ConnectionClient zzg;
    private final zzblx zzh;
    private final CdmAssociationManager zzi;
    private final zzczl zzj;
    private final CoroutineDispatcher zzk;
    private final zzhwk zzl;
    private final zzbzb zzm;
    private final PackageManager zzn;
    private final BluetoothAdapter zzo;
    private final com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzp;
    private final com.google.android.libraries.wear.companion.bondloss.zzb zzq;
    private final zzbyy zzr;
    private final ConnectionType zzs;
    private final boolean zzt;
    private final SingleValueStream zzu;
    private final SingleValueStream zzv;
    private final zziic zzw;
    private final TilesModel zzx;
    private final SettingsModel zzy;
    private final BatteryModel zzz;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzY = DurationKt.toDuration(10, DurationUnit.SECONDS);
        zzZ = SetsKt.setOf((Object[]) new zzakd[]{zzakd.STATUS_CRITICAL_PHASE_COMPLETE, zzakd.STATUS_EXITING_TO_WATCHFACE, zzakd.COMPLETE, zzakd.OOBE_DONE});
        zzaa = SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.ABORTED});
    }

    public zzcp(String nodeId, String connectionConfigName, String str, ISdkConfiguration sdkConfiguration, NodeClient nodeClient, ConnectionClient connectionClient, zzblx callerCoroutineScope, CdmAssociationManager cdmAssociationManager, zzczl deviceInfoManager, CoroutineDispatcher mainDispatcher, zzhwk watchDeviceInfoModel, zzbzb bluetoothStatusMonitor, PackageManager packageManager, BluetoothAdapter bluetoothAdapter, com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb watchSetupStatusModel, zzdrl featureFlags, com.google.android.libraries.wear.companion.bondloss.zzb bondLossListenerManager, zzbyy btBondHelper, ConnectionType connectionType, boolean z, SingleValueStream isCircular, SingleValueStream screenDimensions, zziic watchFacesModel, TilesModel tilesModel, SettingsModel settingsModel, BatteryModel batteryModel, VersionInfoModel versionInfoModel, zzbrn googleAccountsModel, EsimModel esimModel, LicensesModel licensesModel, CalendarSyncModel calendarSyncModel, zzfrd phoneSwitchingModel, zzimw wifiConnectionModel, zzbux restoreModel, GoogleAssistantModel googleAssistantModel, DeviceUsageMetricsModel deviceUsageMetricsModel, zziiv watchFacesPhotosStorageManager, FinderModel finderModel, zzijd photoSyncManager, FeatureStatesModel featureStateModel, zzhst speechModelManagerFactory) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(connectionConfigName, "connectionConfigName");
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        Intrinsics.checkNotNullParameter(nodeClient, "nodeClient");
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(callerCoroutineScope, "callerCoroutineScope");
        Intrinsics.checkNotNullParameter(cdmAssociationManager, "cdmAssociationManager");
        Intrinsics.checkNotNullParameter(deviceInfoManager, "deviceInfoManager");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(watchDeviceInfoModel, "watchDeviceInfoModel");
        Intrinsics.checkNotNullParameter(bluetoothStatusMonitor, "bluetoothStatusMonitor");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(watchSetupStatusModel, "watchSetupStatusModel");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(bondLossListenerManager, "bondLossListenerManager");
        Intrinsics.checkNotNullParameter(btBondHelper, "btBondHelper");
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        Intrinsics.checkNotNullParameter(isCircular, "isCircular");
        Intrinsics.checkNotNullParameter(screenDimensions, "screenDimensions");
        Intrinsics.checkNotNullParameter(watchFacesModel, "watchFacesModel");
        Intrinsics.checkNotNullParameter(tilesModel, "tilesModel");
        Intrinsics.checkNotNullParameter(settingsModel, "settingsModel");
        Intrinsics.checkNotNullParameter(batteryModel, "batteryModel");
        Intrinsics.checkNotNullParameter(versionInfoModel, "versionInfoModel");
        Intrinsics.checkNotNullParameter(googleAccountsModel, "googleAccountsModel");
        Intrinsics.checkNotNullParameter(esimModel, "esimModel");
        Intrinsics.checkNotNullParameter(licensesModel, "licensesModel");
        Intrinsics.checkNotNullParameter(calendarSyncModel, "calendarSyncModel");
        Intrinsics.checkNotNullParameter(phoneSwitchingModel, "phoneSwitchingModel");
        Intrinsics.checkNotNullParameter(wifiConnectionModel, "wifiConnectionModel");
        Intrinsics.checkNotNullParameter(restoreModel, "restoreModel");
        Intrinsics.checkNotNullParameter(googleAssistantModel, "googleAssistantModel");
        Intrinsics.checkNotNullParameter(deviceUsageMetricsModel, "deviceUsageMetricsModel");
        Intrinsics.checkNotNullParameter(watchFacesPhotosStorageManager, "watchFacesPhotosStorageManager");
        Intrinsics.checkNotNullParameter(photoSyncManager, "photoSyncManager");
        Intrinsics.checkNotNullParameter(featureStateModel, "featureStateModel");
        Intrinsics.checkNotNullParameter(speechModelManagerFactory, "speechModelManagerFactory");
        this.zzb = nodeId;
        this.zzc = connectionConfigName;
        this.zzd = str;
        this.zze = sdkConfiguration;
        this.zzf = nodeClient;
        this.zzg = connectionClient;
        this.zzh = callerCoroutineScope;
        this.zzi = cdmAssociationManager;
        this.zzj = deviceInfoManager;
        this.zzk = mainDispatcher;
        this.zzl = watchDeviceInfoModel;
        this.zzm = bluetoothStatusMonitor;
        this.zzn = packageManager;
        this.zzo = bluetoothAdapter;
        this.zzp = watchSetupStatusModel;
        this.zzab = featureFlags;
        this.zzq = bondLossListenerManager;
        this.zzr = btBondHelper;
        this.zzs = connectionType;
        this.zzt = z;
        this.zzu = isCircular;
        this.zzv = screenDimensions;
        this.zzw = watchFacesModel;
        this.zzx = tilesModel;
        this.zzy = settingsModel;
        this.zzz = batteryModel;
        this.zzA = versionInfoModel;
        this.zzB = googleAccountsModel;
        this.zzC = esimModel;
        this.zzD = licensesModel;
        this.zzE = calendarSyncModel;
        this.zzF = phoneSwitchingModel;
        this.zzG = wifiConnectionModel;
        this.zzH = restoreModel;
        this.zzI = googleAssistantModel;
        this.zzJ = deviceUsageMetricsModel;
        this.zzK = watchFacesPhotosStorageManager;
        this.zzL = finderModel;
        this.zzM = photoSyncManager;
        this.zzN = featureStateModel;
        this.zzO = speechModelManagerFactory;
        zzbnf zzbnfVar = zzbng.zza;
        zzdtv zzdtvVar = zzdtv.zza;
        String strZza = zzdtvVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 3 + String.valueOf(strZza).length());
        sb.append("[");
        sb.append(nodeId);
        sb.append("]:");
        sb.append(strZza);
        this.zzP = zzbnfVar.zza("WatchImpl", sb.toString());
        Intrinsics.checkNotNullParameter(this, "<this>");
        String strZza2 = zzdtvVar.zza();
        String strZza3 = zzbna.zza(this);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strZza2).length() + 1 + String.valueOf(strZza3).length());
        sb2.append(strZza2);
        sb2.append(":");
        sb2.append(strZza3);
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder(String.valueOf(nodeId).length() + 12 + string.length());
        sb3.append("WatchImpl(");
        sb3.append(nodeId);
        sb3.append(")@");
        sb3.append(string);
        this.zzQ = sb3.toString();
        this.zzR = new NodeClient.OnConnectedNodesListener() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzbw
            @Override // com.google.android.gms.wearable.NodeClient.OnConnectedNodesListener, com.google.android.gms.wearable.zzs
            public final /* synthetic */ void onConnectedNodes(List list) {
                zzcp.zzK(this.zza, list);
            }
        };
        this.zzT = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this.zzV = new zzbpg(ConnectionState.DISCONNECTED);
        this.zzW = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzbv
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzcp.zzD(this.zza);
            }
        });
    }

    public static /* synthetic */ ValueStream zzD(zzcp zzcpVar) {
        String address = zzcpVar.zzd;
        if (address == null) {
            address = zzcpVar.zzo.getAddress();
        }
        com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzbVar = zzcpVar.zzp;
        Intrinsics.checkNotNull(address);
        return zzcjo.zzc(FlowKt.distinctUntilChanged(new zzbz(zzbVar.zzc(address), zzcpVar)), SharingStarted.INSTANCE.getEagerly(), EmptyCoroutineContext.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzF(Continuation continuation) {
        zzco zzcoVar;
        List listCreateFailure;
        if (continuation instanceof zzco) {
            zzcoVar = (zzco) continuation;
            int i = zzcoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcoVar = new zzco(this, continuation);
            }
        }
        Object obj = zzcoVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcoVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<List<Node>> connectedNodes = this.zzf.getConnectedNodes();
            Intrinsics.checkNotNullExpressionValue(connectedNodes, "getConnectedNodes(...)");
            zzcoVar.zzc = 1;
            Object objZzc = zzbiy.zzc(connectedNodes, zzcoVar);
            listCreateFailure = objZzc;
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            listCreateFailure = ((Result) obj).getZza();
        }
        if (listCreateFailure == 0) {
            listCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        if (Result.m4803isSuccessimpl(listCreateFailure)) {
            zzG(listCreateFailure);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(listCreateFailure);
        if (objM4798errorOrNullimpl != null) {
            String[] strArr = this.zzP;
            Exception exc = (Exception) objM4798errorOrNullimpl;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Failed to update connected nodes", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzG(List list) {
        Object next;
        ConnectionState connectionState;
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Node) next).getId(), this.zzb)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Node node = (Node) next;
        if (node != null) {
            Intrinsics.checkNotNullParameter(node, "<this>");
            connectionState = node.isNearby() ? ConnectionState.BLUETOOTH : node.getHopCount() == Integer.MAX_VALUE ? ConnectionState.DISCONNECTED : ConnectionState.CLOUD;
            if (connectionState == null) {
                connectionState = ConnectionState.DISCONNECTED;
            }
        }
        if (!zzcpw.zza(this.zzn, 222412000L)) {
            zzJ(connectionState);
        }
        zzbpg zzbpgVar = this.zzV;
        ConnectionState connectionState2 = (ConnectionState) zzbpgVar.zza();
        if (connectionState != connectionState2) {
            String[] strArr = this.zzP;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(connectionState2).length() + 28 + String.valueOf(connectionState).length());
                sb.append("Connection type changed ");
                sb.append(connectionState2);
                sb.append(" -> ");
                sb.append(connectionState);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.i(strArr[0], sb2.toString());
                }
            }
            zzbpgVar.zzb(connectionState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        if (r13 != r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0128, code lost:
    
        if (r13.zzc(r12, null, r5) == r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0115 A[PHI: r13
  0x0115: PHI (r13v16 java.lang.Object) = (r13v10 java.lang.Object), (r13v1 java.lang.Object) binds: [B:37:0x0113, B:18:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzH(Continuation continuation) {
        zzcc zzccVar;
        if (continuation instanceof zzcc) {
            zzccVar = (zzcc) continuation;
            int i = zzccVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzccVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzccVar = new zzcc(this, continuation);
            }
        }
        zzcc zzccVar2 = zzccVar;
        Object objZzd = zzccVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzccVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            zziiv zziivVar = this.zzK;
            String str = this.zzb;
            zzccVar2.zzc = 1;
            objZzd = zziivVar.zzd(str, zzccVar2);
            if (objZzd != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objZzd);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(objZzd);
                if (((Boolean) objZzd).booleanValue()) {
                    zzijd zzijdVar = this.zzM;
                    String str2 = this.zzb;
                    zzccVar2.zzc = 4;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objZzd);
            String[] strArr = this.zzP;
            SuccessOrFailure successOrFailure = (SuccessOrFailure) objZzd;
            String str3 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                String str4 = this.zzb;
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 24 + String.valueOf(successOrFailure).length());
                sb.append("deletePhotosResult for ");
                sb.append(str4);
                sb.append(zzfjs.zzaO);
                sb.append(successOrFailure);
                for (String str5 : StringsKt.chunked(sb.toString(), length)) {
                    String str6 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb2.append(str6);
                    sb2.append(" ");
                    sb2.append(str5);
                    Log.d(strArr[0], sb2.toString());
                }
            }
            zzijd zzijdVar2 = this.zzM;
            String str7 = this.zzb;
            zzccVar2.zzc = 3;
            objZzd = zzijdVar2.zzb(str7, zzccVar2);
            if (objZzd != coroutine_suspended) {
                if (((Boolean) objZzd).booleanValue()) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(objZzd);
        if (((Map) objZzd).isEmpty()) {
            zzijd zzijdVar22 = this.zzM;
            String str72 = this.zzb;
            zzccVar2.zzc = 3;
            objZzd = zzijdVar22.zzb(str72, zzccVar2);
            if (objZzd != coroutine_suspended) {
            }
        } else {
            zziiv zziivVar2 = this.zzK;
            String str8 = this.zzb;
            zzccVar2.zzc = 2;
            objZzd = zziiv.zzm(zziivVar2, str8, null, null, zzccVar2, 6, null);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (zzF(r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzI(Continuation continuation) {
        zzca zzcaVar;
        if (continuation instanceof zzca) {
            zzcaVar = (zzca) continuation;
            int i = zzcaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcaVar = new zzca(this, continuation);
            }
        }
        Object obj = zzcaVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcaVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long j = zzY;
            zzcaVar.zzc = 1;
            if (DelayKt.m6353delayVtjQ1oo(j, zzcaVar) != coroutine_suspended) {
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
        ResultKt.throwOnFailure(obj);
        zzcaVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzJ(ConnectionState connectionState) {
        String str;
        if (!this.zze.getConnectConfiguration().getFastReconnectEnabled() || (str = this.zzd) == null) {
            return;
        }
        this.zzi.zzg(str, connectionState == ConnectionState.BLUETOOTH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzK(zzcp zzcpVar, List nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        String[] strArr = zzcpVar.zzP;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("onConnectedNodes", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzcpVar.zzG(nodes);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00da, code lost:
    
        if (r15 != r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0165, code lost:
    
        if (r14.zzw.zze(r0) != r1) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015b A[PHI: r14
  0x015b: PHI (r14v3 com.google.android.libraries.wear.companion.watch.impl.zzcp) = 
  (r14v1 com.google.android.libraries.wear.companion.watch.impl.zzcp)
  (r14v8 com.google.android.libraries.wear.companion.watch.impl.zzcp)
 binds: [B:49:0x0159, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzg(zzcp zzcpVar, Continuation continuation) {
        zzcb zzcbVar;
        Object objZzc;
        if (continuation instanceof zzcb) {
            zzcbVar = (zzcb) continuation;
            int i = zzcbVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcbVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcbVar = new zzcb(zzcpVar, continuation);
            }
        }
        Object obj = zzcbVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcbVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr = zzcpVar.zzP;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("cleanup", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            Job job = zzcpVar.zzU;
            if (job == null || !job.isCompleted()) {
                zzcbVar.zzd = zzcpVar;
                zzcbVar.zzc = 2;
                if (zzcpVar.zzH(zzcbVar) != coroutine_suspended) {
                    zzcbVar.zzd = zzcpVar;
                    zzcbVar.zzc = 3;
                }
            } else {
                nkm<Boolean> nkmVarRemoveConnectedNodesListener = zzcpVar.zzf.removeConnectedNodesListener(zzcpVar.zzR);
                Intrinsics.checkNotNullExpressionValue(nkmVarRemoveConnectedNodesListener, "removeConnectedNodesListener(...)");
                zzcbVar.zzd = zzcpVar;
                zzcbVar.zzc = 1;
                objZzc = zzbiy.zzc(nkmVarRemoveConnectedNodesListener, zzcbVar);
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            zzcpVar = zzcbVar.zzd;
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzcpVar = zzcbVar.zzd;
                ResultKt.throwOnFailure(obj);
                zzdrl zzdrlVar = zzcpVar.zzab;
                zzcpVar.zzC.cleanUpEsimModel();
                return Unit.INSTANCE;
            }
            zzcpVar = zzcbVar.zzd;
            ResultKt.throwOnFailure(obj);
            zzcbVar.zzd = zzcpVar;
            zzcbVar.zzc = 3;
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr2 = zzcpVar.zzP;
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str4 : StringsKt.chunked("Failed to remove connected nodes listener", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.w(strArr2[0], sb2.toString(), exc);
                }
            }
        }
        zzcwv zzcwvVar = zzcpVar.zzS;
        if (zzcwvVar != null) {
            zzcwvVar.zzc();
        }
        Job job2 = zzcpVar.zzU;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        zzcpVar.zzU = null;
        zzcbVar.zzd = zzcpVar;
        zzcbVar.zzc = 2;
        if (zzcpVar.zzH(zzcbVar) != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SingleValueStream<SuccessOrFailure> disableConnection() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzh.zza(), null, null, new zzcd(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SingleValueStream<SuccessOrFailure> enableConnection() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzh.zza(), null, null, new zzce(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SingleValueStream<Long> getAndroidId() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzk), null, null, new zzcf(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final BatteryModel getBatteryModel() {
        return this.zzz;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final ValueStream<BondLossEvent> getBondLossEventStream() {
        if (this.zzX == null) {
            this.zzX = zzcjo.zze(this.zzT, EmptyCoroutineContext.INSTANCE);
        }
        ValueStream<BondLossEvent> valueStream = this.zzX;
        Intrinsics.checkNotNull(valueStream);
        return valueStream;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final CalendarSyncModel getCalendarSyncModel() {
        return this.zzE;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final ValueStream<Boolean> getCanResumeSetup() {
        return (ValueStream) this.zzW.getValue();
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final ConnectionType getConnectionType() {
        return this.zzs;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final DeviceUsageMetricsModel getDeviceUsageMetricsModel() {
        return this.zzJ;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    @SuppressLint({"MissingPermission"})
    public final String getDisplayName() {
        String str = this.zzd;
        if (str == null) {
            String[] strArr = this.zzP;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str2 : StringsKt.chunked("MAC address not available. Falling back to connection config", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.i(strArr[0], sb.toString());
                }
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            String alias = null;
            try {
                alias = this.zzo.getRemoteDevice(str).getAlias();
            } catch (IllegalArgumentException e) {
                String[] strArr2 = this.zzP;
                if (Log.isLoggable(strArr2[0], 6)) {
                    for (String str4 : StringsKt.chunked("Invalid bluetooth address.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str5 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb2.append(str5);
                        sb2.append(" ");
                        sb2.append(str4);
                        Log.e(strArr2[0], sb2.toString(), e);
                    }
                }
            } catch (SecurityException e2) {
                String[] strArr3 = this.zzP;
                if (Log.isLoggable(strArr3[0], 6)) {
                    for (String str6 : StringsKt.chunked("Failed to get alias due to missing permission", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                        String str7 = strArr3[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb3.append(str7);
                        sb3.append(" ");
                        sb3.append(str6);
                        Log.e(strArr3[0], sb3.toString(), e2);
                    }
                }
            }
            if (alias != null) {
                return alias;
            }
            String[] strArr4 = this.zzP;
            if (Log.isLoggable(strArr4[0], 5)) {
                for (String str8 : StringsKt.chunked("Failed to obtain alias. Falling back to connection config", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                    String str9 = strArr4[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb4.append(str9);
                    sb4.append(" ");
                    sb4.append(str8);
                    Log.w(strArr4[0], sb4.toString());
                }
            }
        }
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final EsimModel getEsimModel() {
        return this.zzC;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final FeatureStatesModel getFeatureStateModel() {
        return this.zzN;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final FinderModel getFinderModel() {
        return this.zzL;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final /* synthetic */ GoogleAccountsModel getGoogleAccountsModel() {
        return this.zzB;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final GoogleAssistantModel getGoogleAssistantModel() {
        return this.zzI;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SingleValueStream<String> getHardwareColor() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzk), null, null, new zzcg(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final LicensesModel getLicensesModel() {
        return this.zzD;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final Optional<String> getMacAddress() {
        Optional<String> optionalFromNullable = Optional.fromNullable(this.zzd);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable, "fromNullable(...)");
        return optionalFromNullable;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SingleValueStream<String> getManufacturerName() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzk), null, null, new zzch(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SingleValueStream<NetworkConnectionType> getNetworkConnectionType() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzk), null, null, new zzcj(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final String getPeerId() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final /* synthetic */ PhoneSwitchingModel getPhoneSwitchingModel() {
        return this.zzF;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SingleValueStream<String> getProductName() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzk), null, null, new zzck(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SingleValueStream<ScreenDimensions> getScreenDimensions() {
        return this.zzv;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SettingsModel getSettingsModel() {
        return this.zzy;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final ValueStream<WatchSetupStatus> getSetupStatus() {
        String address = this.zzd;
        if (address == null) {
            address = this.zzo.getAddress();
        }
        com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzbVar = this.zzp;
        Intrinsics.checkNotNull(address);
        return zzcjo.zzc(FlowKt.filterNotNull(zzbVar.zzb(address)), SharingStarted.INSTANCE.getEagerly(), EmptyCoroutineContext.INSTANCE);
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final Object getSpeechModelManager(Continuation<? super SpeechModelManager> continuation) {
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final TilesModel getTilesModel() {
        return this.zzx;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final VersionInfoModel getVersionInfoModel() {
        return this.zzA;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final /* synthetic */ WatchFacesModel getWatchFacesModel() {
        return this.zzw;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final /* synthetic */ WifiConnectionModel getWifiConnectionModel() {
        return this.zzG;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SingleValueStream<Boolean> isCircular() {
        return this.zzu;
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final ValueStream<ConnectionState> isConnected() {
        return this.zzV.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final SingleValueStream<Result<Boolean, Unit>> isConnectionEnabled() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzh.zza(), null, null, new zzcn(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watch.Watch
    public final boolean isEmulator() {
        return this.zzt;
    }

    public final String toString() {
        return this.zzQ;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhxk
    public final String zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhxk
    public final zzimw zzb() {
        return this.zzG;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhxk
    public final zzbux zzc() {
        return this.zzH;
    }

    public final NodeClient.OnConnectedNodesListener zzd() {
        return this.zzR;
    }

    public final void zze() {
        String[] strArr = this.zzP;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("initialize", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        if (this.zzU == null) {
            this.zzU = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzk), null, null, new zzcm(this, null), 3, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhxk
    public final Object zzf(Continuation continuation) {
        return zzg(this, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhxk
    public final /* synthetic */ zzfre zzh() {
        return this.zzF;
    }
}
