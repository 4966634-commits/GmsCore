package com.google.android.libraries.wear.companion.watch;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.accounts.GoogleAccountsModel;
import com.google.android.libraries.wear.companion.assistant.GoogleAssistantModel;
import com.google.android.libraries.wear.companion.battery.BatteryModel;
import com.google.android.libraries.wear.companion.bondloss.BondLossEvent;
import com.google.android.libraries.wear.companion.calendar.CalendarSyncModel;
import com.google.android.libraries.wear.companion.deviceusagemetrics.DeviceUsageMetricsModel;
import com.google.android.libraries.wear.companion.esim.model.EsimModel;
import com.google.android.libraries.wear.companion.featurestates.FeatureStatesModel;
import com.google.android.libraries.wear.companion.finder.FinderModel;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingModel;
import com.google.android.libraries.wear.companion.settings.SettingsModel;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import com.google.android.libraries.wear.companion.speech.SpeechModelManager;
import com.google.android.libraries.wear.companion.tiles.model.TilesModel;
import com.google.android.libraries.wear.companion.watch.screeninfo.ScreenDimensions;
import com.google.android.libraries.wear.companion.watch.version.VersionInfoModel;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.google.android.libraries.wear.companion.watchlicenses.LicensesModel;
import com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel;
import com.google.common.base.Optional;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@PublicApi
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 m2\u00020\u0001:\u0001mJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H&J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H&J$\u0010\u0018\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u000e`\u001b0\u0006H&J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006H'J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006H'J\u000e\u0010S\u001a\b\u0012\u0004\u0012\u00020T0\u0006H&J\u0010\u0010j\u001a\u0004\u0018\u00010kH¦@¢\u0006\u0002\u0010lR\u0012\u0010\r\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0011R\u0012\u0010\u001f\u001a\u00020 X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0012\u0010#\u001a\u00020$X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0012\u0010'\u001a\u00020(X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0012\u0010+\u001a\u00020,X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0012\u0010/\u001a\u000200X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0012\u00103\u001a\u000204X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0012\u00107\u001a\u000208X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0012\u0010;\u001a\u00020<X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0012\u0010?\u001a\u00020@X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0012\u0010C\u001a\u00020DX¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0012\u0010G\u001a\u00020HX¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0012\u0010K\u001a\u00020LX¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0012\u0010O\u001a\u00020PX¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0012\u0010U\u001a\u00020VX¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010Y\u001a\u0004\u0018\u00010ZX¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0018\u0010]\u001a\b\u0012\u0004\u0012\u00020^0\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0018\u0010a\u001a\b\u0012\u0004\u0012\u00020b0\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010`R\u0018\u0010d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\be\u0010`R\u0012\u0010f\u001a\u00020gX¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006nÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/Watch;", "", "getPeerId", "", "getDisplayName", "getProductName", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "getManufacturerName", "getHardwareColor", "getMacAddress", "Lcom/google/common/base/Optional;", "getAndroidId", "", "isEmulator", "", "()Z", "isCircular", "()Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "screenDimensions", "Lcom/google/android/libraries/wear/companion/watch/screeninfo/ScreenDimensions;", "getScreenDimensions", "isConnected", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/watch/ConnectionState;", "isConnectionEnabled", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/common/result/FailureOr;", "enableConnection", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "disableConnection", "connectionType", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionType;", "getConnectionType", "()Lcom/google/android/libraries/wear/companion/setup/model/ConnectionType;", "watchFacesModel", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;", "getWatchFacesModel", "()Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;", "tilesModel", "Lcom/google/android/libraries/wear/companion/tiles/model/TilesModel;", "getTilesModel", "()Lcom/google/android/libraries/wear/companion/tiles/model/TilesModel;", "settingsModel", "Lcom/google/android/libraries/wear/companion/settings/SettingsModel;", "getSettingsModel", "()Lcom/google/android/libraries/wear/companion/settings/SettingsModel;", "batteryModel", "Lcom/google/android/libraries/wear/companion/battery/BatteryModel;", "getBatteryModel", "()Lcom/google/android/libraries/wear/companion/battery/BatteryModel;", "versionInfoModel", "Lcom/google/android/libraries/wear/companion/watch/version/VersionInfoModel;", "getVersionInfoModel", "()Lcom/google/android/libraries/wear/companion/watch/version/VersionInfoModel;", "googleAccountsModel", "Lcom/google/android/libraries/wear/companion/accounts/GoogleAccountsModel;", "getGoogleAccountsModel", "()Lcom/google/android/libraries/wear/companion/accounts/GoogleAccountsModel;", "esimModel", "Lcom/google/android/libraries/wear/companion/esim/model/EsimModel;", "getEsimModel", "()Lcom/google/android/libraries/wear/companion/esim/model/EsimModel;", "licensesModel", "Lcom/google/android/libraries/wear/companion/watchlicenses/LicensesModel;", "getLicensesModel", "()Lcom/google/android/libraries/wear/companion/watchlicenses/LicensesModel;", "calendarSyncModel", "Lcom/google/android/libraries/wear/companion/calendar/CalendarSyncModel;", "getCalendarSyncModel", "()Lcom/google/android/libraries/wear/companion/calendar/CalendarSyncModel;", "phoneSwitchingModel", "Lcom/google/android/libraries/wear/companion/phoneswitching/PhoneSwitchingModel;", "getPhoneSwitchingModel", "()Lcom/google/android/libraries/wear/companion/phoneswitching/PhoneSwitchingModel;", "wifiConnectionModel", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiConnectionModel;", "getWifiConnectionModel", "()Lcom/google/android/libraries/wear/companion/wificonnection/WifiConnectionModel;", "deviceUsageMetricsModel", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel;", "getDeviceUsageMetricsModel", "()Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel;", "getNetworkConnectionType", "Lcom/google/android/libraries/wear/companion/watch/NetworkConnectionType;", "googleAssistantModel", "Lcom/google/android/libraries/wear/companion/assistant/GoogleAssistantModel;", "getGoogleAssistantModel", "()Lcom/google/android/libraries/wear/companion/assistant/GoogleAssistantModel;", "finderModel", "Lcom/google/android/libraries/wear/companion/finder/FinderModel;", "getFinderModel", "()Lcom/google/android/libraries/wear/companion/finder/FinderModel;", "setupStatus", "Lcom/google/android/libraries/wear/companion/setup/watchsetupstatus/WatchSetupStatus;", "getSetupStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "bondLossEventStream", "Lcom/google/android/libraries/wear/companion/bondloss/BondLossEvent;", "getBondLossEventStream", "canResumeSetup", "getCanResumeSetup", "featureStateModel", "Lcom/google/android/libraries/wear/companion/featurestates/FeatureStatesModel;", "getFeatureStateModel", "()Lcom/google/android/libraries/wear/companion/featurestates/FeatureStatesModel;", "getSpeechModelManager", "Lcom/google/android/libraries/wear/companion/speech/SpeechModelManager;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "java.com.google.android.libraries.wear.companion.watch_watch"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface Watch {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.zza;
    public static final long INVALID_ANDROID_ID = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/Watch$Companion;", "", "<init>", "()V", "INVALID_ANDROID_ID", "", "java.com.google.android.libraries.wear.companion.watch_watch"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion zza = new Companion();

        private Companion() {
        }
    }

    SingleValueStream<SuccessOrFailure> disableConnection();

    SingleValueStream<SuccessOrFailure> enableConnection();

    SingleValueStream<Long> getAndroidId();

    BatteryModel getBatteryModel();

    ValueStream<BondLossEvent> getBondLossEventStream();

    CalendarSyncModel getCalendarSyncModel();

    ValueStream<Boolean> getCanResumeSetup();

    ConnectionType getConnectionType();

    DeviceUsageMetricsModel getDeviceUsageMetricsModel();

    String getDisplayName();

    EsimModel getEsimModel();

    FeatureStatesModel getFeatureStateModel();

    FinderModel getFinderModel();

    GoogleAccountsModel getGoogleAccountsModel();

    GoogleAssistantModel getGoogleAssistantModel();

    SingleValueStream<String> getHardwareColor();

    LicensesModel getLicensesModel();

    Optional<String> getMacAddress();

    SingleValueStream<String> getManufacturerName();

    SingleValueStream<NetworkConnectionType> getNetworkConnectionType();

    String getPeerId();

    PhoneSwitchingModel getPhoneSwitchingModel();

    SingleValueStream<String> getProductName();

    SingleValueStream<ScreenDimensions> getScreenDimensions();

    SettingsModel getSettingsModel();

    ValueStream<WatchSetupStatus> getSetupStatus();

    Object getSpeechModelManager(Continuation<? super SpeechModelManager> continuation);

    TilesModel getTilesModel();

    VersionInfoModel getVersionInfoModel();

    WatchFacesModel getWatchFacesModel();

    WifiConnectionModel getWifiConnectionModel();

    SingleValueStream<Boolean> isCircular();

    ValueStream<ConnectionState> isConnected();

    SingleValueStream<Result<Boolean, Unit>> isConnectionEnabled();

    boolean isEmulator();
}
