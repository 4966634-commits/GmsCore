package com.google.android.gms.internal.wear_companion;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import com.google.android.libraries.wear.companion.apiprovider.CompanionApiProvider;
import com.google.android.libraries.wear.companion.init.api.CompanionSdkApi;
import com.google.android.libraries.wear.companion.init.configuration.CompanionUpgradeConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.DeviceUsageMetricsSyncConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.NotificationConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ProxyConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.SdkConfiguration;
import com.google.android.libraries.wear.companion.init.requirements.SdkRequirement;
import com.google.android.libraries.wear.companion.init.requirements.SdkRequirements;
import com.google.android.libraries.wear.companion.process.SdkProcess;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdsn implements CompanionSdkApi {

    @GuardedBy("initLock")
    private static com.google.android.libraries.wear.companion.init.internal.zzji zzc;
    public static final zzdsn zza = new zzdsn();
    private static final Object zzb = new Object();
    private static final SdkRequirements zzd = SdkRequirements.INSTANCE;

    private zzdsn() {
    }

    private final void zzb(Application application) {
        StringBuilder sb = new StringBuilder();
        for (SdkRequirement sdkRequirement : SdkRequirements.getRequirements()) {
            if (!sdkRequirement.passes(application)) {
                sb.append("\n  - ");
                sb.append(sdkRequirement.getDescription());
            }
        }
        String string = sb.toString();
        if (string.length() > 0) {
            String[] strArr = zzdso.zza;
            IllegalStateException illegalStateException = new IllegalStateException("Companion SDK requirements not met");
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Companion SDK Requirements not met! SDK behavior is undefined.".concat(string), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.e(strArr[0], sb2.toString(), illegalStateException);
                }
            }
            if (Intrinsics.areEqual(Build.TYPE, "user")) {
                return;
            }
            Toast.makeText(application, "SDK Requirements not met:".concat(string), 1).show();
        }
    }

    @Override // com.google.android.libraries.wear.companion.init.api.CompanionSdkApi
    public final void disableBackgroundComponentsInitialization(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.google.android.libraries.wear.companion.init.internal.zzg.zza.zza(context, false);
    }

    @Override // com.google.android.libraries.wear.companion.init.api.CompanionSdkApi
    public final CompanionApiProvider getApiProvider() {
        CompanionApiProvider companionApiProviderZzd;
        synchronized (zzb) {
            try {
                if (!zza.isInitialized()) {
                    throw new IllegalStateException("Requesting properties of uninitialized SDK");
                }
                com.google.android.libraries.wear.companion.init.internal.zzji zzjiVar = zzc;
                if (zzjiVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("initializer");
                    zzjiVar = null;
                }
                companionApiProviderZzd = zzjiVar.zzd();
            } catch (Throwable th) {
                throw th;
            }
        }
        return companionApiProviderZzd;
    }

    @Override // com.google.android.libraries.wear.companion.init.api.CompanionSdkApi
    public final SdkProcess getProcess() {
        SdkProcess sdkProcessZza;
        synchronized (zzb) {
            try {
                if (!zza.isInitialized()) {
                    throw new IllegalStateException("Requesting properties of uninitialized SDK");
                }
                com.google.android.libraries.wear.companion.init.internal.zzji zzjiVar = zzc;
                if (zzjiVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("initializer");
                    zzjiVar = null;
                }
                sdkProcessZza = zzjiVar.zza();
            } catch (Throwable th) {
                throw th;
            }
        }
        return sdkProcessZza;
    }

    @Override // com.google.android.libraries.wear.companion.init.api.CompanionSdkApi
    @MainThread
    public final void initialize(SdkConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(configuration, "<this>");
        Application application = configuration.getApplication();
        ProxyConfiguration proxyConfiguration = configuration.getProxyConfiguration();
        NotificationConfiguration notificationConfiguration = configuration.getNotificationConfiguration();
        Intrinsics.checkNotNullParameter(notificationConfiguration, "<this>");
        zza(new zzdsk(application, proxyConfiguration, new zzdsj(notificationConfiguration.getZza(), notificationConfiguration.getZzb(), notificationConfiguration.getAutoflushPackages(), notificationConfiguration.getZzd(), notificationConfiguration.getZze(), notificationConfiguration.getZzf(), null, 0L, 0, notificationConfiguration.getZzg(), 448, null), configuration.getContactSyncConfiguration(), configuration.getThemeConfiguration(), configuration.getStyleConfiguration(), configuration.getConnectConfiguration(), configuration.getCallBridgingConfiguration(), configuration.getCdmConfiguration(), configuration.getEsimConfiguration(), configuration.getMemoryOptimizationConfiguration(), configuration.getWorkManagerConfiguration(), configuration.getMediaBridgingConfiguration(), configuration.getMediaRateLimitConfiguration(), configuration.getMediaRoutingConfiguration(), configuration.getPhoneSwitchingConfiguration(), new DeviceUsageMetricsSyncConfiguration(false, false, false, 0L, 15, null), new CompanionUpgradeConfiguration(false, 1, null), new zzdsi(null, 1, null)));
    }

    @Override // com.google.android.libraries.wear.companion.init.api.CompanionSdkApi
    public final boolean isInitialized() {
        boolean z;
        synchronized (zzb) {
            com.google.android.libraries.wear.companion.init.internal.zzji zzjiVar = zzc;
            z = false;
            if (zzjiVar != null) {
                if (zzjiVar.zzb()) {
                    z = true;
                }
            }
        }
        return z;
    }

    @MainThread
    public final void zza(zzdsk configurationRestricted) {
        Intrinsics.checkNotNullParameter(configurationRestricted, "configurationRestricted");
        Application application = configurationRestricted.getApplication();
        synchronized (zzb) {
            zzbnk zzbnkVarZza = zzbnj.zza("CompanionSdk-preinit");
            try {
                if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    throw new IllegalStateException("Must be called on the main thread");
                }
                zza.zzb(application);
                Unit unit = Unit.INSTANCE;
                zzbnkVarZza.zza();
                zzbnkVarZza = zzbnj.zza("CompanionSdk-initialize");
                try {
                    String[] strArr = zzdso.zza;
                    if (Log.isLoggable(strArr[0], 4)) {
                        int length = (4063 - strArr[1].length()) - strArr[0].length();
                        StringBuilder sb = new StringBuilder(configurationRestricted.toString().length() + 18);
                        sb.append("Initializing with ");
                        sb.append(configurationRestricted);
                        for (String str : StringsKt.chunked(sb.toString(), length)) {
                            String str2 = strArr[1];
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                            sb2.append(str2);
                            sb2.append(" ");
                            sb2.append(str);
                            Log.i(strArr[0], sb2.toString());
                        }
                    }
                    com.google.android.libraries.wear.companion.init.internal.zzg.zza.zza(application, true);
                    com.google.android.libraries.wear.companion.init.internal.zzji zzjiVarZza = com.google.android.libraries.wear.companion.init.internal.zzjj.zza.zza();
                    zzc = zzjiVarZza;
                    com.google.android.libraries.wear.companion.init.internal.zzji zzjiVar = null;
                    if (zzjiVarZza == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("initializer");
                        zzjiVarZza = null;
                    }
                    if (zzjiVarZza.zzb()) {
                        throw new IllegalStateException("SDK already initialized");
                    }
                    com.google.android.libraries.wear.companion.init.internal.zzji zzjiVar2 = zzc;
                    if (zzjiVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("initializer");
                    } else {
                        zzjiVar = zzjiVar2;
                    }
                    zzjiVar.zzc(configurationRestricted);
                } catch (Throwable th) {
                    throw th;
                }
            } finally {
                zzbnkVarZza.zza();
            }
        }
    }
}
