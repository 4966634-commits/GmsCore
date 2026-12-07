package com.google.android.libraries.wear.companion.init;

import android.app.Application;
import android.content.Context;
import androidx.media3.exoplayer.offline.DownloadService;
import com.google.android.gms.internal.wear_companion.zzdsi;
import com.google.android.gms.internal.wear_companion.zzdsj;
import com.google.android.gms.internal.wear_companion.zzdsk;
import com.google.android.gms.internal.wear_companion.zzdsn;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.apiprovider.CompanionApiProvider;
import com.google.android.libraries.wear.companion.init.api.CompanionSdkApi;
import com.google.android.libraries.wear.companion.init.configuration.CompanionUpgradeConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.DeviceUsageMetricsSyncConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.NotificationConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ProxyConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.SdkConfiguration;
import com.google.android.libraries.wear.companion.init.internal.zzg;
import com.google.android.libraries.wear.companion.init.requirements.SdkRequirements;
import com.google.android.libraries.wear.companion.process.SdkProcess;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u0096\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u0096\u0001J\u0011\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u0096\u0001R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/CompanionSdk;", "Lcom/google/android/libraries/wear/companion/init/api/CompanionSdkApi;", "<init>", "()V", "sdkVersion", "", "getSdkVersion$annotations", "getSdkVersion", "()Ljava/lang/String;", DownloadService.KEY_REQUIREMENTS, "Lcom/google/android/libraries/wear/companion/init/requirements/SdkRequirements;", "getRequirements$annotations", "getRequirements", "()Lcom/google/android/libraries/wear/companion/init/requirements/SdkRequirements;", "disableBackgroundComponentsInitialization", "", "context", "Landroid/content/Context;", "getApiProvider", "Lcom/google/android/libraries/wear/companion/apiprovider/CompanionApiProvider;", "getProcess", "Lcom/google/android/libraries/wear/companion/process/SdkProcess;", "initialize", "configuration", "Lcom/google/android/libraries/wear/companion/init/configuration/SdkConfiguration;", "isInitialized", "", "java.com.google.android.libraries.wear.companion.init_init"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CompanionSdk implements CompanionSdkApi {
    public static final CompanionSdk INSTANCE = new CompanionSdk();
    private static final String zzb = "6.1.9-eap01";
    private static final SdkRequirements zzc = SdkRequirements.INSTANCE;
    private final /* synthetic */ zzdsn zza = zzdsn.zza;

    private CompanionSdk() {
    }

    public static final SdkRequirements getRequirements() {
        return zzc;
    }

    @JvmStatic
    public static /* synthetic */ void getRequirements$annotations() {
    }

    public static final String getSdkVersion() {
        return zzb;
    }

    @JvmStatic
    public static /* synthetic */ void getSdkVersion$annotations() {
    }

    @Override // com.google.android.libraries.wear.companion.init.api.CompanionSdkApi
    public void disableBackgroundComponentsInitialization(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        zzg.zza.zza(context, false);
    }

    @Override // com.google.android.libraries.wear.companion.init.api.CompanionSdkApi
    public CompanionApiProvider getApiProvider() {
        return this.zza.getApiProvider();
    }

    @Override // com.google.android.libraries.wear.companion.init.api.CompanionSdkApi
    public SdkProcess getProcess() {
        return this.zza.getProcess();
    }

    @Override // com.google.android.libraries.wear.companion.init.api.CompanionSdkApi
    public void initialize(SdkConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(configuration, "<this>");
        Application application = configuration.getApplication();
        ProxyConfiguration proxyConfiguration = configuration.getProxyConfiguration();
        NotificationConfiguration notificationConfiguration = configuration.getNotificationConfiguration();
        Intrinsics.checkNotNullParameter(notificationConfiguration, "<this>");
        this.zza.zza(new zzdsk(application, proxyConfiguration, new zzdsj(notificationConfiguration.getZza(), notificationConfiguration.getZzb(), notificationConfiguration.getAutoflushPackages(), notificationConfiguration.getZzd(), notificationConfiguration.getZze(), notificationConfiguration.getZzf(), null, 0L, 0, notificationConfiguration.getZzg(), 448, null), configuration.getContactSyncConfiguration(), configuration.getThemeConfiguration(), configuration.getStyleConfiguration(), configuration.getConnectConfiguration(), configuration.getCallBridgingConfiguration(), configuration.getCdmConfiguration(), configuration.getEsimConfiguration(), configuration.getMemoryOptimizationConfiguration(), configuration.getWorkManagerConfiguration(), configuration.getMediaBridgingConfiguration(), configuration.getMediaRateLimitConfiguration(), configuration.getMediaRoutingConfiguration(), configuration.getPhoneSwitchingConfiguration(), new DeviceUsageMetricsSyncConfiguration(false, false, false, 0L, 15, null), new CompanionUpgradeConfiguration(false, 1, null), new zzdsi(null, 1, null)));
    }

    @Override // com.google.android.libraries.wear.companion.init.api.CompanionSdkApi
    public boolean isInitialized() {
        return this.zza.isInitialized();
    }
}
