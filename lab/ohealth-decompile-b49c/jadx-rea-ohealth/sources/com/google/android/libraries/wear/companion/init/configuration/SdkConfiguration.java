package com.google.android.libraries.wear.companion.init.configuration;

import android.app.Application;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.MimeTypes;
import androidx.profileinstaller.ProfileVerifier;
import androidx.work.Configuration;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B»\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\b\b\u0002\u0010 \u001a\u00020!\u0012\b\b\u0002\u0010\"\u001a\u00020#\u0012\b\b\u0002\u0010$\u001a\u00020%¢\u0006\u0004\b&\u0010'J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0007HÆ\u0003J\t\u0010S\u001a\u00020\tHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010U\u001a\u00020\rHÆ\u0003J\t\u0010V\u001a\u00020\u000fHÆ\u0003J\t\u0010W\u001a\u00020\u0011HÆ\u0003J\t\u0010X\u001a\u00020\u0013HÆ\u0003J\t\u0010Y\u001a\u00020\u0015HÆ\u0003J\t\u0010Z\u001a\u00020\u0017HÆ\u0003J\t\u0010[\u001a\u00020\u0019HÆ\u0003J\t\u0010\\\u001a\u00020\u001bHÆ\u0003J\t\u0010]\u001a\u00020\u001dHÆ\u0003J\t\u0010^\u001a\u00020\u001fHÆ\u0003J\t\u0010_\u001a\u00020!HÆ\u0003J\t\u0010`\u001a\u00020#HÆ\u0003J\t\u0010a\u001a\u00020%HÆ\u0003J¿\u0001\u0010b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%HÆ\u0001J\u0013\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010fHÖ\u0003J\t\u0010g\u001a\u00020hHÖ\u0001J\t\u0010i\u001a\u00020jHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001c\u0010\f\u001a\u00020\r8\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b4\u00101\u001a\u0004\b5\u00106R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u001c\u0010\u001c\u001a\u00020\u001d8\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bE\u00101\u001a\u0004\bF\u0010GR\u0014\u0010\u001e\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0014\u0010 \u001a\u00020!X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0014\u0010\"\u001a\u00020#X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0014\u0010$\u001a\u00020%X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010O¨\u0006k"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/SdkConfiguration;", "Lcom/google/android/libraries/wear/companion/init/configuration/ISdkConfiguration;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "proxyConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/ProxyConfiguration;", "notificationConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/NotificationConfiguration;", "contactSyncConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/ContactSyncConfiguration;", "themeConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/ThemeConfiguration;", "styleConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/StyleConfiguration;", "connectConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/ConnectConfiguration;", "callBridgingConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;", "cdmConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/CdmConfiguration;", "esimConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/EsimConfiguration;", "memoryOptimizationConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/MemoryOptimizationConfiguration;", "workManagerConfiguration", "Landroidx/work/Configuration;", "mediaBridgingConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/MediaBridgingConfiguration;", "mediaRateLimitConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/MediaRateLimitConfiguration;", "mediaRoutingConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/MediaRoutingConfiguration;", "phoneSwitchingConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/PhoneSwitchingConfiguration;", "deviceUsageMetricsSyncConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/DeviceUsageMetricsSyncConfiguration;", "companionUpgradeConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/CompanionUpgradeConfiguration;", "<init>", "(Landroid/app/Application;Lcom/google/android/libraries/wear/companion/init/configuration/ProxyConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/NotificationConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/ContactSyncConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/ThemeConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/StyleConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/ConnectConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/CdmConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/EsimConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/MemoryOptimizationConfiguration;Landroidx/work/Configuration;Lcom/google/android/libraries/wear/companion/init/configuration/MediaBridgingConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/MediaRateLimitConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/MediaRoutingConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/PhoneSwitchingConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/DeviceUsageMetricsSyncConfiguration;Lcom/google/android/libraries/wear/companion/init/configuration/CompanionUpgradeConfiguration;)V", "getApplication", "()Landroid/app/Application;", "getProxyConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/ProxyConfiguration;", "getNotificationConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/NotificationConfiguration;", "getContactSyncConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/ContactSyncConfiguration;", "getThemeConfiguration$annotations", "()V", "getThemeConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/ThemeConfiguration;", "getStyleConfiguration$annotations", "getStyleConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/StyleConfiguration;", "getConnectConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/ConnectConfiguration;", "getCallBridgingConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;", "getCdmConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/CdmConfiguration;", "getEsimConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/EsimConfiguration;", "getMemoryOptimizationConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/MemoryOptimizationConfiguration;", "getWorkManagerConfiguration", "()Landroidx/work/Configuration;", "getMediaBridgingConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/MediaBridgingConfiguration;", "getMediaRateLimitConfiguration$annotations", "getMediaRateLimitConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/MediaRateLimitConfiguration;", "getMediaRoutingConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/MediaRoutingConfiguration;", "getPhoneSwitchingConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/PhoneSwitchingConfiguration;", "getDeviceUsageMetricsSyncConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/DeviceUsageMetricsSyncConfiguration;", "getCompanionUpgradeConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/CompanionUpgradeConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SdkConfiguration implements ISdkConfiguration {

    /* renamed from: zza, reason: from toString */
    private final Application application;

    /* renamed from: zzb, reason: from toString */
    private final ProxyConfiguration proxyConfiguration;

    /* renamed from: zzc, reason: from toString */
    private final NotificationConfiguration notificationConfiguration;

    /* renamed from: zzd, reason: from toString */
    private final ContactSyncConfiguration contactSyncConfiguration;

    /* renamed from: zze, reason: from toString */
    private final ThemeConfiguration themeConfiguration;

    /* renamed from: zzf, reason: from toString */
    private final StyleConfiguration styleConfiguration;

    /* renamed from: zzg, reason: from toString */
    private final ConnectConfiguration connectConfiguration;

    /* renamed from: zzh, reason: from toString */
    private final CallBridgingConfiguration callBridgingConfiguration;

    /* renamed from: zzi, reason: from toString */
    private final CdmConfiguration cdmConfiguration;

    /* renamed from: zzj, reason: from toString */
    private final EsimConfiguration esimConfiguration;

    /* renamed from: zzk, reason: from toString */
    private final MemoryOptimizationConfiguration memoryOptimizationConfiguration;

    /* renamed from: zzl, reason: from toString */
    private final Configuration workManagerConfiguration;

    /* renamed from: zzm, reason: from toString */
    private final MediaBridgingConfiguration mediaBridgingConfiguration;

    /* renamed from: zzn, reason: from toString */
    private final MediaRateLimitConfiguration mediaRateLimitConfiguration;

    /* renamed from: zzo, reason: from toString */
    private final MediaRoutingConfiguration mediaRoutingConfiguration;

    /* renamed from: zzp, reason: from toString */
    private final PhoneSwitchingConfiguration phoneSwitchingConfiguration;

    /* renamed from: zzq, reason: from toString */
    private final DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration;

    /* renamed from: zzr, reason: from toString */
    private final CompanionUpgradeConfiguration companionUpgradeConfiguration;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration) {
        this(application, proxyConfiguration, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262140, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
    }

    public static /* synthetic */ SdkConfiguration copy$default(SdkConfiguration sdkConfiguration, Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration, Configuration configuration, MediaBridgingConfiguration mediaBridgingConfiguration, MediaRateLimitConfiguration mediaRateLimitConfiguration, MediaRoutingConfiguration mediaRoutingConfiguration, PhoneSwitchingConfiguration phoneSwitchingConfiguration, DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration, CompanionUpgradeConfiguration companionUpgradeConfiguration, int i, Object obj) {
        CompanionUpgradeConfiguration companionUpgradeConfiguration2;
        DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration2;
        Application application2 = (i & 1) != 0 ? sdkConfiguration.application : application;
        ProxyConfiguration proxyConfiguration2 = (i & 2) != 0 ? sdkConfiguration.proxyConfiguration : proxyConfiguration;
        NotificationConfiguration notificationConfiguration2 = (i & 4) != 0 ? sdkConfiguration.notificationConfiguration : notificationConfiguration;
        ContactSyncConfiguration contactSyncConfiguration2 = (i & 8) != 0 ? sdkConfiguration.contactSyncConfiguration : contactSyncConfiguration;
        ThemeConfiguration themeConfiguration2 = (i & 16) != 0 ? sdkConfiguration.themeConfiguration : themeConfiguration;
        StyleConfiguration styleConfiguration2 = (i & 32) != 0 ? sdkConfiguration.styleConfiguration : styleConfiguration;
        ConnectConfiguration connectConfiguration2 = (i & 64) != 0 ? sdkConfiguration.connectConfiguration : connectConfiguration;
        CallBridgingConfiguration callBridgingConfiguration2 = (i & 128) != 0 ? sdkConfiguration.callBridgingConfiguration : callBridgingConfiguration;
        CdmConfiguration cdmConfiguration2 = (i & 256) != 0 ? sdkConfiguration.cdmConfiguration : cdmConfiguration;
        EsimConfiguration esimConfiguration2 = (i & 512) != 0 ? sdkConfiguration.esimConfiguration : esimConfiguration;
        MemoryOptimizationConfiguration memoryOptimizationConfiguration2 = (i & 1024) != 0 ? sdkConfiguration.memoryOptimizationConfiguration : memoryOptimizationConfiguration;
        Configuration configuration2 = (i & 2048) != 0 ? sdkConfiguration.workManagerConfiguration : configuration;
        MediaBridgingConfiguration mediaBridgingConfiguration2 = (i & 4096) != 0 ? sdkConfiguration.mediaBridgingConfiguration : mediaBridgingConfiguration;
        MediaRateLimitConfiguration mediaRateLimitConfiguration2 = (i & 8192) != 0 ? sdkConfiguration.mediaRateLimitConfiguration : mediaRateLimitConfiguration;
        Application application3 = application2;
        MediaRoutingConfiguration mediaRoutingConfiguration2 = (i & 16384) != 0 ? sdkConfiguration.mediaRoutingConfiguration : mediaRoutingConfiguration;
        PhoneSwitchingConfiguration phoneSwitchingConfiguration2 = (i & 32768) != 0 ? sdkConfiguration.phoneSwitchingConfiguration : phoneSwitchingConfiguration;
        DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration3 = (i & 65536) != 0 ? sdkConfiguration.deviceUsageMetricsSyncConfiguration : deviceUsageMetricsSyncConfiguration;
        if ((i & 131072) != 0) {
            deviceUsageMetricsSyncConfiguration2 = deviceUsageMetricsSyncConfiguration3;
            companionUpgradeConfiguration2 = sdkConfiguration.companionUpgradeConfiguration;
        } else {
            companionUpgradeConfiguration2 = companionUpgradeConfiguration;
            deviceUsageMetricsSyncConfiguration2 = deviceUsageMetricsSyncConfiguration3;
        }
        return sdkConfiguration.copy(application3, proxyConfiguration2, notificationConfiguration2, contactSyncConfiguration2, themeConfiguration2, styleConfiguration2, connectConfiguration2, callBridgingConfiguration2, cdmConfiguration2, esimConfiguration2, memoryOptimizationConfiguration2, configuration2, mediaBridgingConfiguration2, mediaRateLimitConfiguration2, mediaRoutingConfiguration2, phoneSwitchingConfiguration2, deviceUsageMetricsSyncConfiguration2, companionUpgradeConfiguration2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This property should be deprecated and will be removed in future release. This MediaRateLimitConfiguration will only be used if MediaBridgingConfiguration.rateLimitConfiguration.isRateLimitingEnabled is false.", replaceWith = @ReplaceWith(expression = "MediaBridgingConfiguration.rateLimitConfiguration", imports = {}))
    public static /* synthetic */ void getMediaRateLimitConfiguration$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This property should be deprecated and will be removed in future release. Please use ExperienceApi to set and reset theme. ThemeConfiguration and dynamic color values set here will override what is set through ExperienceApi. ", replaceWith = @ReplaceWith(expression = "ExperienceApi", imports = {}))
    public static /* synthetic */ void getStyleConfiguration$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This property should be deprecated and will be removed in future release. This ThemeConfiguration will override what is set through ExperienceApi", replaceWith = @ReplaceWith(expression = "styleConfiguration", imports = {}))
    public static /* synthetic */ void getThemeConfiguration$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Application getApplication() {
        return this.application;
    }

    /* renamed from: component10, reason: from getter */
    public final EsimConfiguration getEsimConfiguration() {
        return this.esimConfiguration;
    }

    /* renamed from: component11, reason: from getter */
    public final MemoryOptimizationConfiguration getMemoryOptimizationConfiguration() {
        return this.memoryOptimizationConfiguration;
    }

    /* renamed from: component12, reason: from getter */
    public final Configuration getWorkManagerConfiguration() {
        return this.workManagerConfiguration;
    }

    /* renamed from: component13, reason: from getter */
    public final MediaBridgingConfiguration getMediaBridgingConfiguration() {
        return this.mediaBridgingConfiguration;
    }

    /* renamed from: component14, reason: from getter */
    public final MediaRateLimitConfiguration getMediaRateLimitConfiguration() {
        return this.mediaRateLimitConfiguration;
    }

    /* renamed from: component15, reason: from getter */
    public final MediaRoutingConfiguration getMediaRoutingConfiguration() {
        return this.mediaRoutingConfiguration;
    }

    /* renamed from: component16, reason: from getter */
    public final PhoneSwitchingConfiguration getPhoneSwitchingConfiguration() {
        return this.phoneSwitchingConfiguration;
    }

    /* renamed from: component17, reason: from getter */
    public final DeviceUsageMetricsSyncConfiguration getDeviceUsageMetricsSyncConfiguration() {
        return this.deviceUsageMetricsSyncConfiguration;
    }

    /* renamed from: component18, reason: from getter */
    public final CompanionUpgradeConfiguration getCompanionUpgradeConfiguration() {
        return this.companionUpgradeConfiguration;
    }

    /* renamed from: component2, reason: from getter */
    public final ProxyConfiguration getProxyConfiguration() {
        return this.proxyConfiguration;
    }

    /* renamed from: component3, reason: from getter */
    public final NotificationConfiguration getNotificationConfiguration() {
        return this.notificationConfiguration;
    }

    /* renamed from: component4, reason: from getter */
    public final ContactSyncConfiguration getContactSyncConfiguration() {
        return this.contactSyncConfiguration;
    }

    /* renamed from: component5, reason: from getter */
    public final ThemeConfiguration getThemeConfiguration() {
        return this.themeConfiguration;
    }

    /* renamed from: component6, reason: from getter */
    public final StyleConfiguration getStyleConfiguration() {
        return this.styleConfiguration;
    }

    /* renamed from: component7, reason: from getter */
    public final ConnectConfiguration getConnectConfiguration() {
        return this.connectConfiguration;
    }

    /* renamed from: component8, reason: from getter */
    public final CallBridgingConfiguration getCallBridgingConfiguration() {
        return this.callBridgingConfiguration;
    }

    /* renamed from: component9, reason: from getter */
    public final CdmConfiguration getCdmConfiguration() {
        return this.cdmConfiguration;
    }

    public final SdkConfiguration copy(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration, Configuration workManagerConfiguration, MediaBridgingConfiguration mediaBridgingConfiguration, MediaRateLimitConfiguration mediaRateLimitConfiguration, MediaRoutingConfiguration mediaRoutingConfiguration, PhoneSwitchingConfiguration phoneSwitchingConfiguration, DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration, CompanionUpgradeConfiguration companionUpgradeConfiguration) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        Intrinsics.checkNotNullParameter(workManagerConfiguration, "workManagerConfiguration");
        Intrinsics.checkNotNullParameter(mediaBridgingConfiguration, "mediaBridgingConfiguration");
        Intrinsics.checkNotNullParameter(mediaRateLimitConfiguration, "mediaRateLimitConfiguration");
        Intrinsics.checkNotNullParameter(mediaRoutingConfiguration, "mediaRoutingConfiguration");
        Intrinsics.checkNotNullParameter(phoneSwitchingConfiguration, "phoneSwitchingConfiguration");
        Intrinsics.checkNotNullParameter(deviceUsageMetricsSyncConfiguration, "deviceUsageMetricsSyncConfiguration");
        Intrinsics.checkNotNullParameter(companionUpgradeConfiguration, "companionUpgradeConfiguration");
        return new SdkConfiguration(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, cdmConfiguration, esimConfiguration, memoryOptimizationConfiguration, workManagerConfiguration, mediaBridgingConfiguration, mediaRateLimitConfiguration, mediaRoutingConfiguration, phoneSwitchingConfiguration, deviceUsageMetricsSyncConfiguration, companionUpgradeConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SdkConfiguration)) {
            return false;
        }
        SdkConfiguration sdkConfiguration = (SdkConfiguration) other;
        return Intrinsics.areEqual(this.application, sdkConfiguration.application) && Intrinsics.areEqual(this.proxyConfiguration, sdkConfiguration.proxyConfiguration) && Intrinsics.areEqual(this.notificationConfiguration, sdkConfiguration.notificationConfiguration) && Intrinsics.areEqual(this.contactSyncConfiguration, sdkConfiguration.contactSyncConfiguration) && this.themeConfiguration == sdkConfiguration.themeConfiguration && Intrinsics.areEqual(this.styleConfiguration, sdkConfiguration.styleConfiguration) && Intrinsics.areEqual(this.connectConfiguration, sdkConfiguration.connectConfiguration) && Intrinsics.areEqual(this.callBridgingConfiguration, sdkConfiguration.callBridgingConfiguration) && Intrinsics.areEqual(this.cdmConfiguration, sdkConfiguration.cdmConfiguration) && Intrinsics.areEqual(this.esimConfiguration, sdkConfiguration.esimConfiguration) && Intrinsics.areEqual(this.memoryOptimizationConfiguration, sdkConfiguration.memoryOptimizationConfiguration) && Intrinsics.areEqual(this.workManagerConfiguration, sdkConfiguration.workManagerConfiguration) && Intrinsics.areEqual(this.mediaBridgingConfiguration, sdkConfiguration.mediaBridgingConfiguration) && Intrinsics.areEqual(this.mediaRateLimitConfiguration, sdkConfiguration.mediaRateLimitConfiguration) && Intrinsics.areEqual(this.mediaRoutingConfiguration, sdkConfiguration.mediaRoutingConfiguration) && Intrinsics.areEqual(this.phoneSwitchingConfiguration, sdkConfiguration.phoneSwitchingConfiguration) && Intrinsics.areEqual(this.deviceUsageMetricsSyncConfiguration, sdkConfiguration.deviceUsageMetricsSyncConfiguration) && Intrinsics.areEqual(this.companionUpgradeConfiguration, sdkConfiguration.companionUpgradeConfiguration);
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public Application getApplication() {
        return this.application;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public CallBridgingConfiguration getCallBridgingConfiguration() {
        return this.callBridgingConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public CdmConfiguration getCdmConfiguration() {
        return this.cdmConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public CompanionUpgradeConfiguration getCompanionUpgradeConfiguration() {
        return this.companionUpgradeConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public ConnectConfiguration getConnectConfiguration() {
        return this.connectConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public ContactSyncConfiguration getContactSyncConfiguration() {
        return this.contactSyncConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public DeviceUsageMetricsSyncConfiguration getDeviceUsageMetricsSyncConfiguration() {
        return this.deviceUsageMetricsSyncConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public EsimConfiguration getEsimConfiguration() {
        return this.esimConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public MediaBridgingConfiguration getMediaBridgingConfiguration() {
        return this.mediaBridgingConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public MediaRateLimitConfiguration getMediaRateLimitConfiguration() {
        return this.mediaRateLimitConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public MediaRoutingConfiguration getMediaRoutingConfiguration() {
        return this.mediaRoutingConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public MemoryOptimizationConfiguration getMemoryOptimizationConfiguration() {
        return this.memoryOptimizationConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public NotificationConfiguration getNotificationConfiguration() {
        return this.notificationConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public PhoneSwitchingConfiguration getPhoneSwitchingConfiguration() {
        return this.phoneSwitchingConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public ProxyConfiguration getProxyConfiguration() {
        return this.proxyConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public StyleConfiguration getStyleConfiguration() {
        return this.styleConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public ThemeConfiguration getThemeConfiguration() {
        return this.themeConfiguration;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public Configuration getWorkManagerConfiguration() {
        return this.workManagerConfiguration;
    }

    public int hashCode() {
        int iHashCode = (((((this.application.hashCode() * 31) + this.proxyConfiguration.hashCode()) * 31) + this.notificationConfiguration.hashCode()) * 31) + this.contactSyncConfiguration.hashCode();
        ThemeConfiguration themeConfiguration = this.themeConfiguration;
        return (((((((((((((((((((((((((((iHashCode * 31) + (themeConfiguration == null ? 0 : themeConfiguration.hashCode())) * 31) + this.styleConfiguration.hashCode()) * 31) + this.connectConfiguration.hashCode()) * 31) + this.callBridgingConfiguration.hashCode()) * 31) + this.cdmConfiguration.hashCode()) * 31) + this.esimConfiguration.hashCode()) * 31) + this.memoryOptimizationConfiguration.hashCode()) * 31) + this.workManagerConfiguration.hashCode()) * 31) + this.mediaBridgingConfiguration.hashCode()) * 31) + this.mediaRateLimitConfiguration.hashCode()) * 31) + this.mediaRoutingConfiguration.hashCode()) * 31) + this.phoneSwitchingConfiguration.hashCode()) * 31) + this.deviceUsageMetricsSyncConfiguration.hashCode()) * 31) + this.companionUpgradeConfiguration.hashCode();
    }

    public String toString() {
        Application application = this.application;
        int length = String.valueOf(application).length();
        ProxyConfiguration proxyConfiguration = this.proxyConfiguration;
        int length2 = String.valueOf(proxyConfiguration).length();
        NotificationConfiguration notificationConfiguration = this.notificationConfiguration;
        int length3 = String.valueOf(notificationConfiguration).length();
        ContactSyncConfiguration contactSyncConfiguration = this.contactSyncConfiguration;
        int length4 = String.valueOf(contactSyncConfiguration).length();
        ThemeConfiguration themeConfiguration = this.themeConfiguration;
        int length5 = String.valueOf(themeConfiguration).length();
        StyleConfiguration styleConfiguration = this.styleConfiguration;
        int length6 = String.valueOf(styleConfiguration).length();
        ConnectConfiguration connectConfiguration = this.connectConfiguration;
        int length7 = String.valueOf(connectConfiguration).length();
        CallBridgingConfiguration callBridgingConfiguration = this.callBridgingConfiguration;
        int length8 = String.valueOf(callBridgingConfiguration).length();
        CdmConfiguration cdmConfiguration = this.cdmConfiguration;
        int length9 = String.valueOf(cdmConfiguration).length();
        EsimConfiguration esimConfiguration = this.esimConfiguration;
        int length10 = String.valueOf(esimConfiguration).length();
        MemoryOptimizationConfiguration memoryOptimizationConfiguration = this.memoryOptimizationConfiguration;
        int length11 = String.valueOf(memoryOptimizationConfiguration).length();
        Configuration configuration = this.workManagerConfiguration;
        int length12 = String.valueOf(configuration).length();
        MediaBridgingConfiguration mediaBridgingConfiguration = this.mediaBridgingConfiguration;
        int length13 = String.valueOf(mediaBridgingConfiguration).length();
        MediaRateLimitConfiguration mediaRateLimitConfiguration = this.mediaRateLimitConfiguration;
        int length14 = String.valueOf(mediaRateLimitConfiguration).length();
        MediaRoutingConfiguration mediaRoutingConfiguration = this.mediaRoutingConfiguration;
        int length15 = String.valueOf(mediaRoutingConfiguration).length();
        PhoneSwitchingConfiguration phoneSwitchingConfiguration = this.phoneSwitchingConfiguration;
        int length16 = String.valueOf(phoneSwitchingConfiguration).length();
        DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration = this.deviceUsageMetricsSyncConfiguration;
        int length17 = String.valueOf(deviceUsageMetricsSyncConfiguration).length();
        CompanionUpgradeConfiguration companionUpgradeConfiguration = this.companionUpgradeConfiguration;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 28 + length3 + 27 + length4 + 21 + length5 + 21 + length6 + 23 + length7 + 28 + length8 + 19 + length9 + 20 + length10 + 34 + length11 + 27 + length12 + 29 + length13 + 30 + length14 + 28 + length15 + 30 + length16 + 38 + length17 + 32 + String.valueOf(companionUpgradeConfiguration).length() + 1);
        sb.append("SdkConfiguration(application=");
        sb.append(application);
        sb.append(", proxyConfiguration=");
        sb.append(proxyConfiguration);
        sb.append(", notificationConfiguration=");
        sb.append(notificationConfiguration);
        sb.append(", contactSyncConfiguration=");
        sb.append(contactSyncConfiguration);
        sb.append(", themeConfiguration=");
        sb.append(themeConfiguration);
        sb.append(", styleConfiguration=");
        sb.append(styleConfiguration);
        sb.append(", connectConfiguration=");
        sb.append(connectConfiguration);
        sb.append(", callBridgingConfiguration=");
        sb.append(callBridgingConfiguration);
        sb.append(", cdmConfiguration=");
        sb.append(cdmConfiguration);
        sb.append(", esimConfiguration=");
        sb.append(esimConfiguration);
        sb.append(", memoryOptimizationConfiguration=");
        sb.append(memoryOptimizationConfiguration);
        sb.append(", workManagerConfiguration=");
        sb.append(configuration);
        sb.append(", mediaBridgingConfiguration=");
        sb.append(mediaBridgingConfiguration);
        sb.append(", mediaRateLimitConfiguration=");
        sb.append(mediaRateLimitConfiguration);
        sb.append(", mediaRoutingConfiguration=");
        sb.append(mediaRoutingConfiguration);
        sb.append(", phoneSwitchingConfiguration=");
        sb.append(phoneSwitchingConfiguration);
        sb.append(", deviceUsageMetricsSyncConfiguration=");
        sb.append(deviceUsageMetricsSyncConfiguration);
        sb.append(", companionUpgradeConfiguration=");
        sb.append(companionUpgradeConfiguration);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262136, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262128, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, null, null, null, null, null, null, null, null, null, null, null, null, null, 262112, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, null, null, null, null, null, null, null, null, null, null, null, null, 262080, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, null, null, null, null, null, null, null, null, null, null, null, 262016, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, null, null, null, null, null, null, null, null, null, null, 261888, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, cdmConfiguration, null, null, null, null, null, null, null, null, null, 261632, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, cdmConfiguration, esimConfiguration, null, null, null, null, null, null, null, null, 261120, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, cdmConfiguration, esimConfiguration, memoryOptimizationConfiguration, null, null, null, null, null, null, null, 260096, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration, Configuration workManagerConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, cdmConfiguration, esimConfiguration, memoryOptimizationConfiguration, workManagerConfiguration, null, null, null, null, null, null, 258048, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        Intrinsics.checkNotNullParameter(workManagerConfiguration, "workManagerConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration, Configuration workManagerConfiguration, MediaBridgingConfiguration mediaBridgingConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, cdmConfiguration, esimConfiguration, memoryOptimizationConfiguration, workManagerConfiguration, mediaBridgingConfiguration, null, null, null, null, null, 253952, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        Intrinsics.checkNotNullParameter(workManagerConfiguration, "workManagerConfiguration");
        Intrinsics.checkNotNullParameter(mediaBridgingConfiguration, "mediaBridgingConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration, Configuration workManagerConfiguration, MediaBridgingConfiguration mediaBridgingConfiguration, MediaRateLimitConfiguration mediaRateLimitConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, cdmConfiguration, esimConfiguration, memoryOptimizationConfiguration, workManagerConfiguration, mediaBridgingConfiguration, mediaRateLimitConfiguration, null, null, null, null, 245760, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        Intrinsics.checkNotNullParameter(workManagerConfiguration, "workManagerConfiguration");
        Intrinsics.checkNotNullParameter(mediaBridgingConfiguration, "mediaBridgingConfiguration");
        Intrinsics.checkNotNullParameter(mediaRateLimitConfiguration, "mediaRateLimitConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration, Configuration workManagerConfiguration, MediaBridgingConfiguration mediaBridgingConfiguration, MediaRateLimitConfiguration mediaRateLimitConfiguration, MediaRoutingConfiguration mediaRoutingConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, cdmConfiguration, esimConfiguration, memoryOptimizationConfiguration, workManagerConfiguration, mediaBridgingConfiguration, mediaRateLimitConfiguration, mediaRoutingConfiguration, null, null, null, 229376, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        Intrinsics.checkNotNullParameter(workManagerConfiguration, "workManagerConfiguration");
        Intrinsics.checkNotNullParameter(mediaBridgingConfiguration, "mediaBridgingConfiguration");
        Intrinsics.checkNotNullParameter(mediaRateLimitConfiguration, "mediaRateLimitConfiguration");
        Intrinsics.checkNotNullParameter(mediaRoutingConfiguration, "mediaRoutingConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration, Configuration workManagerConfiguration, MediaBridgingConfiguration mediaBridgingConfiguration, MediaRateLimitConfiguration mediaRateLimitConfiguration, MediaRoutingConfiguration mediaRoutingConfiguration, PhoneSwitchingConfiguration phoneSwitchingConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, cdmConfiguration, esimConfiguration, memoryOptimizationConfiguration, workManagerConfiguration, mediaBridgingConfiguration, mediaRateLimitConfiguration, mediaRoutingConfiguration, phoneSwitchingConfiguration, null, null, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        Intrinsics.checkNotNullParameter(workManagerConfiguration, "workManagerConfiguration");
        Intrinsics.checkNotNullParameter(mediaBridgingConfiguration, "mediaBridgingConfiguration");
        Intrinsics.checkNotNullParameter(mediaRateLimitConfiguration, "mediaRateLimitConfiguration");
        Intrinsics.checkNotNullParameter(mediaRoutingConfiguration, "mediaRoutingConfiguration");
        Intrinsics.checkNotNullParameter(phoneSwitchingConfiguration, "phoneSwitchingConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration, Configuration workManagerConfiguration, MediaBridgingConfiguration mediaBridgingConfiguration, MediaRateLimitConfiguration mediaRateLimitConfiguration, MediaRoutingConfiguration mediaRoutingConfiguration, PhoneSwitchingConfiguration phoneSwitchingConfiguration, DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration) {
        this(application, proxyConfiguration, notificationConfiguration, contactSyncConfiguration, themeConfiguration, styleConfiguration, connectConfiguration, callBridgingConfiguration, cdmConfiguration, esimConfiguration, memoryOptimizationConfiguration, workManagerConfiguration, mediaBridgingConfiguration, mediaRateLimitConfiguration, mediaRoutingConfiguration, phoneSwitchingConfiguration, deviceUsageMetricsSyncConfiguration, null, 131072, null);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        Intrinsics.checkNotNullParameter(workManagerConfiguration, "workManagerConfiguration");
        Intrinsics.checkNotNullParameter(mediaBridgingConfiguration, "mediaBridgingConfiguration");
        Intrinsics.checkNotNullParameter(mediaRateLimitConfiguration, "mediaRateLimitConfiguration");
        Intrinsics.checkNotNullParameter(mediaRoutingConfiguration, "mediaRoutingConfiguration");
        Intrinsics.checkNotNullParameter(phoneSwitchingConfiguration, "phoneSwitchingConfiguration");
        Intrinsics.checkNotNullParameter(deviceUsageMetricsSyncConfiguration, "deviceUsageMetricsSyncConfiguration");
    }

    @JvmOverloads
    public SdkConfiguration(Application application, ProxyConfiguration proxyConfiguration, NotificationConfiguration notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration, Configuration workManagerConfiguration, MediaBridgingConfiguration mediaBridgingConfiguration, MediaRateLimitConfiguration mediaRateLimitConfiguration, MediaRoutingConfiguration mediaRoutingConfiguration, PhoneSwitchingConfiguration phoneSwitchingConfiguration, DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration, CompanionUpgradeConfiguration companionUpgradeConfiguration) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(proxyConfiguration, "proxyConfiguration");
        Intrinsics.checkNotNullParameter(notificationConfiguration, "notificationConfiguration");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        Intrinsics.checkNotNullParameter(workManagerConfiguration, "workManagerConfiguration");
        Intrinsics.checkNotNullParameter(mediaBridgingConfiguration, "mediaBridgingConfiguration");
        Intrinsics.checkNotNullParameter(mediaRateLimitConfiguration, "mediaRateLimitConfiguration");
        Intrinsics.checkNotNullParameter(mediaRoutingConfiguration, "mediaRoutingConfiguration");
        Intrinsics.checkNotNullParameter(phoneSwitchingConfiguration, "phoneSwitchingConfiguration");
        Intrinsics.checkNotNullParameter(deviceUsageMetricsSyncConfiguration, "deviceUsageMetricsSyncConfiguration");
        Intrinsics.checkNotNullParameter(companionUpgradeConfiguration, "companionUpgradeConfiguration");
        this.application = application;
        this.proxyConfiguration = proxyConfiguration;
        this.notificationConfiguration = notificationConfiguration;
        this.contactSyncConfiguration = contactSyncConfiguration;
        this.themeConfiguration = themeConfiguration;
        this.styleConfiguration = styleConfiguration;
        this.connectConfiguration = connectConfiguration;
        this.callBridgingConfiguration = callBridgingConfiguration;
        this.cdmConfiguration = cdmConfiguration;
        this.esimConfiguration = esimConfiguration;
        this.memoryOptimizationConfiguration = memoryOptimizationConfiguration;
        this.workManagerConfiguration = workManagerConfiguration;
        this.mediaBridgingConfiguration = mediaBridgingConfiguration;
        this.mediaRateLimitConfiguration = mediaRateLimitConfiguration;
        this.mediaRoutingConfiguration = mediaRoutingConfiguration;
        this.phoneSwitchingConfiguration = phoneSwitchingConfiguration;
        this.deviceUsageMetricsSyncConfiguration = deviceUsageMetricsSyncConfiguration;
        this.companionUpgradeConfiguration = companionUpgradeConfiguration;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ SdkConfiguration(android.app.Application r24, com.google.android.libraries.wear.companion.init.configuration.ProxyConfiguration r25, com.google.android.libraries.wear.companion.init.configuration.NotificationConfiguration r26, com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration r27, com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration r28, com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration r29, com.google.android.libraries.wear.companion.init.configuration.ConnectConfiguration r30, com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration r31, com.google.android.libraries.wear.companion.init.configuration.CdmConfiguration r32, com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration r33, com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration r34, androidx.work.Configuration r35, com.google.android.libraries.wear.companion.init.configuration.MediaBridgingConfiguration r36, com.google.android.libraries.wear.companion.init.configuration.MediaRateLimitConfiguration r37, com.google.android.libraries.wear.companion.init.configuration.MediaRoutingConfiguration r38, com.google.android.libraries.wear.companion.init.configuration.PhoneSwitchingConfiguration r39, com.google.android.libraries.wear.companion.init.configuration.DeviceUsageMetricsSyncConfiguration r40, com.google.android.libraries.wear.companion.init.configuration.CompanionUpgradeConfiguration r41, int r42, kotlin.jvm.internal.DefaultConstructorMarker r43) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.wear.companion.init.configuration.SdkConfiguration.<init>(android.app.Application, com.google.android.libraries.wear.companion.init.configuration.ProxyConfiguration, com.google.android.libraries.wear.companion.init.configuration.NotificationConfiguration, com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration, com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration, com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration, com.google.android.libraries.wear.companion.init.configuration.ConnectConfiguration, com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration, com.google.android.libraries.wear.companion.init.configuration.CdmConfiguration, com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration, com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration, androidx.work.Configuration, com.google.android.libraries.wear.companion.init.configuration.MediaBridgingConfiguration, com.google.android.libraries.wear.companion.init.configuration.MediaRateLimitConfiguration, com.google.android.libraries.wear.companion.init.configuration.MediaRoutingConfiguration, com.google.android.libraries.wear.companion.init.configuration.PhoneSwitchingConfiguration, com.google.android.libraries.wear.companion.init.configuration.DeviceUsageMetricsSyncConfiguration, com.google.android.libraries.wear.companion.init.configuration.CompanionUpgradeConfiguration, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
