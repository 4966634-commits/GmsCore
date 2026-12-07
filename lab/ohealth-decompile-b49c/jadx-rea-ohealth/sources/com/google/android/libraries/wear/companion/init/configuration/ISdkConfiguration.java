package com.google.android.libraries.wear.companion.init.configuration;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import androidx.work.Configuration;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

@PublicApi
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00138&X§\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u00198&X§\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u0012\u0010\u001d\u001a\u00020\u001eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0012\u0010!\u001a\u00020\"X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0012\u0010%\u001a\u00020&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0012\u0010)\u001a\u00020*X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0012\u0010-\u001a\u00020.X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0012\u00101\u001a\u000202X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0012\u00105\u001a\u000206X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u001a\u00109\u001a\u00020:8&X§\u0004¢\u0006\f\u0012\u0004\b;\u0010\u0015\u001a\u0004\b<\u0010=R\u0012\u0010>\u001a\u00020?X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0012\u0010B\u001a\u00020CX¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0012\u0010F\u001a\u00020GX¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0012\u0010J\u001a\u00020KX¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010Mø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006NÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/ISdkConfiguration;", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "proxyConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/ProxyConfiguration;", "getProxyConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/ProxyConfiguration;", "notificationConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/NotificationConfiguration;", "getNotificationConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/NotificationConfiguration;", "contactSyncConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/ContactSyncConfiguration;", "getContactSyncConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/ContactSyncConfiguration;", "themeConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/ThemeConfiguration;", "getThemeConfiguration$annotations", "()V", "getThemeConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/ThemeConfiguration;", "styleConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/StyleConfiguration;", "getStyleConfiguration$annotations", "getStyleConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/StyleConfiguration;", "connectConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/ConnectConfiguration;", "getConnectConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/ConnectConfiguration;", "callBridgingConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;", "getCallBridgingConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;", "cdmConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/CdmConfiguration;", "getCdmConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/CdmConfiguration;", "esimConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/EsimConfiguration;", "getEsimConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/EsimConfiguration;", "memoryOptimizationConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/MemoryOptimizationConfiguration;", "getMemoryOptimizationConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/MemoryOptimizationConfiguration;", "workManagerConfiguration", "Landroidx/work/Configuration;", "getWorkManagerConfiguration", "()Landroidx/work/Configuration;", "mediaBridgingConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/MediaBridgingConfiguration;", "getMediaBridgingConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/MediaBridgingConfiguration;", "mediaRateLimitConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/MediaRateLimitConfiguration;", "getMediaRateLimitConfiguration$annotations", "getMediaRateLimitConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/MediaRateLimitConfiguration;", "mediaRoutingConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/MediaRoutingConfiguration;", "getMediaRoutingConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/MediaRoutingConfiguration;", "phoneSwitchingConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/PhoneSwitchingConfiguration;", "getPhoneSwitchingConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/PhoneSwitchingConfiguration;", "deviceUsageMetricsSyncConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/DeviceUsageMetricsSyncConfiguration;", "getDeviceUsageMetricsSyncConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/DeviceUsageMetricsSyncConfiguration;", "companionUpgradeConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/CompanionUpgradeConfiguration;", "getCompanionUpgradeConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/CompanionUpgradeConfiguration;", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ISdkConfiguration {
    @Deprecated(level = DeprecationLevel.WARNING, message = "This property should be deprecated and will be removed in future release. This MediaRateLimitConfiguration will only be used if MediaBridgingConfiguration.rateLimitConfiguration.isRateLimitingEnabled is false.", replaceWith = @ReplaceWith(expression = "MediaBridgingConfiguration.rateLimitConfiguration", imports = {}))
    static /* synthetic */ void getMediaRateLimitConfiguration$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This property should be deprecated and will be removed in future release. Please use ExperienceApi to set and reset theme. ThemeConfiguration and dynamic color values set here will override what is set through ExperienceApi. ", replaceWith = @ReplaceWith(expression = "ExperienceApi", imports = {}))
    static /* synthetic */ void getStyleConfiguration$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This property should be deprecated and will be removed in future release. This ThemeConfiguration will override what is set through ExperienceApi", replaceWith = @ReplaceWith(expression = "styleConfiguration", imports = {}))
    static /* synthetic */ void getThemeConfiguration$annotations() {
    }

    Application getApplication();

    CallBridgingConfiguration getCallBridgingConfiguration();

    CdmConfiguration getCdmConfiguration();

    CompanionUpgradeConfiguration getCompanionUpgradeConfiguration();

    ConnectConfiguration getConnectConfiguration();

    ContactSyncConfiguration getContactSyncConfiguration();

    DeviceUsageMetricsSyncConfiguration getDeviceUsageMetricsSyncConfiguration();

    EsimConfiguration getEsimConfiguration();

    MediaBridgingConfiguration getMediaBridgingConfiguration();

    MediaRateLimitConfiguration getMediaRateLimitConfiguration();

    MediaRoutingConfiguration getMediaRoutingConfiguration();

    MemoryOptimizationConfiguration getMemoryOptimizationConfiguration();

    NotificationConfiguration getNotificationConfiguration();

    PhoneSwitchingConfiguration getPhoneSwitchingConfiguration();

    ProxyConfiguration getProxyConfiguration();

    StyleConfiguration getStyleConfiguration();

    ThemeConfiguration getThemeConfiguration();

    Configuration getWorkManagerConfiguration();
}
