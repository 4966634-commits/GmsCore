package com.google.android.libraries.wear.companion.esim.model;

import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.ActivationError;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.EsimProfile;
import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import com.google.android.libraries.wear.companion.esim.provisioning.CreateSetupFlowError;
import com.google.android.libraries.wear.companion.esim.provisioning.ProvisioningMethod;
import com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.watch.version.VersionInfo;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001:\u0003PQRJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0003H&J\b\u0010#\u001a\u00020\u001fH&J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010%\u001a\u00020&H¦@¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020\u001fH&J\"\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\u00160*2\u0006\u0010-\u001a\u00020\u0013H'J4\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\u00160*2\u0006\u0010-\u001a\u00020\u00132\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010%\u001a\u00020&H&J\u0016\u00100\u001a\b\u0012\u0004\u0012\u0002010*2\u0006\u00102\u001a\u00020\rH&J\u0016\u00103\u001a\b\u0012\u0004\u0012\u0002010*2\u0006\u00102\u001a\u00020\rH&J\u0016\u00104\u001a\b\u0012\u0004\u0012\u0002010*2\u0006\u00102\u001a\u00020\rH&J\u0012\u00105\u001a\u0004\u0018\u00010+2\u0006\u00102\u001a\u00020\rH&J\u0010\u00106\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\rH&J\u0010\u00107\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\rH&J\u001e\u00108\u001a\b\u0012\u0004\u0012\u0002010*2\u0006\u00102\u001a\u00020\r2\u0006\u00109\u001a\u00020\rH&J\b\u0010:\u001a\u00020\rH&J\b\u0010;\u001a\u00020<H&J\b\u0010=\u001a\u00020>H&J\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00032\u0006\u0010@\u001a\u00020\u001aH&J\u0012\u0010A\u001a\u00020\u001f2\b\u0010B\u001a\u0004\u0018\u00010\u0010H&J\b\u0010C\u001a\u00020\u001fH&J\b\u0010D\u001a\u00020\u001aH&J\u0012\u0010E\u001a\u00020\u001a2\b\u0010F\u001a\u0004\u0018\u00010GH&J\b\u0010H\u001a\u00020\u001aH&J2\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\r2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\r2\u0006\u0010M\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010OR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R$\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\f0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u001e\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006R\u001e\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R$\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00170\u00160\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0006R\u0012\u0010\u001b\u001a\u00020\u001aX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006SÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/model/EsimModel;", "", "esimDeviceInfo", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/esim/EsimDeviceInfo;", "getEsimDeviceInfo", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "installedProfiles", "", "Lcom/google/android/libraries/wear/companion/esim/EsimProfile;", "getInstalledProfiles", "deviceInfoPeerIdMap", "", "", "getDeviceInfoPeerIdMap", "activeSubscriptionsForProvisioning", "Lcom/google/android/libraries/wear/companion/esim/PhoneSubscription;", "getActiveSubscriptionsForProvisioning", "supportedSetupFlows", "Lcom/google/android/libraries/wear/companion/esim/provisioning/ProvisioningMethod;", "getSupportedSetupFlows", "activationResult", "Lcom/google/android/libraries/wear/common/result/Result;", "Lcom/google/android/libraries/wear/companion/esim/ActivationError;", "getActivationResult", "isCarrierMismatched", "", "hasEnabledProfile", "getHasEnabledProfile", "()Z", "initialize", "", "peerId", "watchVersionInfoStream", "Lcom/google/android/libraries/wear/companion/watch/version/VersionInfo;", "cleanUpEsimModel", "getEligiblePhoneSubscriptionList", "companionServiceType", "Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$CompanionServiceType;", "(Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$CompanionServiceType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSupportedFlowsValueStream", "createSetupFlow", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/CreateSetupFlowError;", HttpHeaders.METHOD, "entryPoint", "Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$EntryPoint;", "enableProfile", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "iccid", "disableProfile", "deleteProfile", "manageSubscription", "isManageSubscriptionSupported", "isProfileCarrierMatching", "updateProfileNickname", "nickName", "getCarrierName", "getCarrierId", "", "getEsimConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/EsimConfiguration;", "isEsimProvisioningAvailable", "allowQrCode", "setSubscriptionForProvisioning", "phoneSubscription", "checkInstalledProfilesStatusSynchronous", "doesActivePhoneSubscriptionsExist", "doesWatchProfileExistOnPhone", "profile", "Lcom/google/android/libraries/wear/companion/esim/WatchProfileInfo;", "isEnabledProfileMatchedPhoneSubscriptions", "downloadProfile", "Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$DownloadResult;", "activationCode", "confirmationCode", "rebootNeeded", "enableProfileAfterDownload", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DownloadResult", "EntryPoint", "CompanionServiceType", "java.com.google.android.libraries.wear.companion.esim.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface EsimModel {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$CompanionServiceType;", "", "<init>", "(Ljava/lang/String;I)V", "SHARED_NUMBER", "FAMILY_NUMBER", "STANDALONE", "java.com.google.android.libraries.wear.companion.esim.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class CompanionServiceType {
        public static final CompanionServiceType FAMILY_NUMBER;
        public static final CompanionServiceType SHARED_NUMBER;
        public static final CompanionServiceType STANDALONE;
        private static final /* synthetic */ CompanionServiceType[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            CompanionServiceType companionServiceType = new CompanionServiceType("SHARED_NUMBER", 0);
            SHARED_NUMBER = companionServiceType;
            CompanionServiceType companionServiceType2 = new CompanionServiceType("FAMILY_NUMBER", 1);
            FAMILY_NUMBER = companionServiceType2;
            CompanionServiceType companionServiceType3 = new CompanionServiceType("STANDALONE", 2);
            STANDALONE = companionServiceType3;
            CompanionServiceType[] companionServiceTypeArr = {companionServiceType, companionServiceType2, companionServiceType3};
            zza = companionServiceTypeArr;
            zzb = EnumEntriesKt.enumEntries(companionServiceTypeArr);
        }

        private CompanionServiceType(String str, int i) {
        }

        public static EnumEntries<CompanionServiceType> getEntries() {
            return zzb;
        }

        public static CompanionServiceType valueOf(String str) {
            return (CompanionServiceType) Enum.valueOf(CompanionServiceType.class, str);
        }

        public static CompanionServiceType[] values() {
            return (CompanionServiceType[]) zza.clone();
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$DownloadResult;", "", "<init>", "()V", "DownloadedProfile", "AlreadyDownloaded", "ConfirmationCodeNeeded", "EuiccError", "RequestFailed", "Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$DownloadResult$AlreadyDownloaded;", "Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$DownloadResult$ConfirmationCodeNeeded;", "Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$DownloadResult$DownloadedProfile;", "Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$DownloadResult$EuiccError;", "Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$DownloadResult$RequestFailed;", "java.com.google.android.libraries.wear.companion.esim.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class DownloadResult {
        private DownloadResult() {
            throw null;
        }

        public /* synthetic */ DownloadResult(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/model/EsimModel$EntryPoint;", "", "<init>", "(Ljava/lang/String;I)V", "OOBE", "SETTINGS", "java.com.google.android.libraries.wear.companion.esim.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class EntryPoint {
        public static final EntryPoint OOBE;
        public static final EntryPoint SETTINGS;
        private static final /* synthetic */ EntryPoint[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            EntryPoint entryPoint = new EntryPoint("OOBE", 0);
            OOBE = entryPoint;
            EntryPoint entryPoint2 = new EntryPoint("SETTINGS", 1);
            SETTINGS = entryPoint2;
            EntryPoint[] entryPointArr = {entryPoint, entryPoint2};
            zza = entryPointArr;
            zzb = EnumEntriesKt.enumEntries(entryPointArr);
        }

        private EntryPoint(String str, int i) {
        }

        public static EnumEntries<EntryPoint> getEntries() {
            return zzb;
        }

        public static EntryPoint valueOf(String str) {
            return (EntryPoint) Enum.valueOf(EntryPoint.class, str);
        }

        public static EntryPoint[] values() {
            return (EntryPoint[]) zza.clone();
        }
    }

    static /* synthetic */ Object downloadProfile$default(EsimModel esimModel, String str, String str2, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadProfile");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return esimModel.downloadProfile(str, str2, z, z2, continuation);
    }

    void checkInstalledProfilesStatusSynchronous();

    void cleanUpEsimModel();

    @Deprecated(level = DeprecationLevel.WARNING, message = "This API is deprecated.", replaceWith = @ReplaceWith(expression = "createSetupFlow(method, entryPoint, companionServiceType)", imports = {}))
    SingleValueStream<Result<SetupEngine, CreateSetupFlowError>> createSetupFlow(ProvisioningMethod method);

    SingleValueStream<Result<SetupEngine, CreateSetupFlowError>> createSetupFlow(ProvisioningMethod method, EntryPoint entryPoint, CompanionServiceType companionServiceType);

    SingleValueStream<SuccessOrFailure> deleteProfile(String iccid);

    SingleValueStream<SuccessOrFailure> disableProfile(String iccid);

    boolean doesActivePhoneSubscriptionsExist();

    boolean doesWatchProfileExistOnPhone(WatchProfileInfo profile);

    Object downloadProfile(String str, String str2, boolean z, boolean z2, Continuation<? super DownloadResult> continuation);

    SingleValueStream<SuccessOrFailure> enableProfile(String iccid);

    ValueStream<Result<EsimProfile, ActivationError>> getActivationResult();

    ValueStream<List<PhoneSubscription>> getActiveSubscriptionsForProvisioning();

    int getCarrierId();

    String getCarrierName();

    ValueStream<Map<String, EsimDeviceInfo>> getDeviceInfoPeerIdMap();

    Object getEligiblePhoneSubscriptionList(CompanionServiceType companionServiceType, Continuation<? super List<PhoneSubscription>> continuation);

    EsimConfiguration getEsimConfiguration();

    ValueStream<EsimDeviceInfo> getEsimDeviceInfo();

    boolean getHasEnabledProfile();

    ValueStream<List<EsimProfile>> getInstalledProfiles();

    ValueStream<List<ProvisioningMethod>> getSupportedSetupFlows();

    void initialize(String peerId, ValueStream<VersionInfo> watchVersionInfoStream);

    ValueStream<Boolean> isCarrierMismatched();

    boolean isEnabledProfileMatchedPhoneSubscriptions();

    ValueStream<Boolean> isEsimProvisioningAvailable(boolean allowQrCode);

    boolean isManageSubscriptionSupported(String iccid);

    boolean isProfileCarrierMatching(String iccid);

    SetupEngine manageSubscription(String iccid);

    void setSubscriptionForProvisioning(PhoneSubscription phoneSubscription);

    SingleValueStream<SuccessOrFailure> updateProfileNickname(String iccid, String nickName);

    void updateSupportedFlowsValueStream();
}
