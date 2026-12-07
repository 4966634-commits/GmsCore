package com.google.android.gms.internal.wear_companion;

import android.app.Application;
import androidx.work.Configuration;
import com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.CdmConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.CompanionUpgradeConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ConnectConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.DeviceUsageMetricsSyncConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.MediaBridgingConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.MediaRateLimitConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.MediaRoutingConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.NotificationConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.PhoneSwitchingConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ProxyConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdsk implements ISdkConfiguration {
    private final Application zza;
    private final ProxyConfiguration zzb;
    private final zzdsj zzc;
    private final ContactSyncConfiguration zzd;
    private final ThemeConfiguration zze;
    private final StyleConfiguration zzf;
    private final ConnectConfiguration zzg;
    private final CallBridgingConfiguration zzh;
    private final CdmConfiguration zzi;
    private final EsimConfiguration zzj;
    private final MemoryOptimizationConfiguration zzk;
    private final Configuration zzl;
    private final MediaBridgingConfiguration zzm;
    private final MediaRateLimitConfiguration zzn;
    private final MediaRoutingConfiguration zzo;
    private final PhoneSwitchingConfiguration zzp;
    private final DeviceUsageMetricsSyncConfiguration zzq;
    private final CompanionUpgradeConfiguration zzr;
    private final zzdsi zzs;

    @JvmOverloads
    public zzdsk(Application application, ProxyConfiguration proxyConfiguration, zzdsj notificationConfiguration, ContactSyncConfiguration contactSyncConfiguration, ThemeConfiguration themeConfiguration, StyleConfiguration styleConfiguration, ConnectConfiguration connectConfiguration, CallBridgingConfiguration callBridgingConfiguration, CdmConfiguration cdmConfiguration, EsimConfiguration esimConfiguration, MemoryOptimizationConfiguration memoryOptimizationConfiguration, Configuration workManagerConfiguration, MediaBridgingConfiguration mediaBridgingConfiguration, MediaRateLimitConfiguration mediaRateLimitConfiguration, MediaRoutingConfiguration mediaRoutingConfiguration, PhoneSwitchingConfiguration phoneSwitchingConfiguration, DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration, CompanionUpgradeConfiguration companionUpgradeConfiguration, zzdsi featureFlagConfiguration) {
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
        Intrinsics.checkNotNullParameter(featureFlagConfiguration, "featureFlagConfiguration");
        this.zza = application;
        this.zzb = proxyConfiguration;
        this.zzc = notificationConfiguration;
        this.zzd = contactSyncConfiguration;
        this.zze = themeConfiguration;
        this.zzf = styleConfiguration;
        this.zzg = connectConfiguration;
        this.zzh = callBridgingConfiguration;
        this.zzi = cdmConfiguration;
        this.zzj = esimConfiguration;
        this.zzk = memoryOptimizationConfiguration;
        this.zzl = workManagerConfiguration;
        this.zzm = mediaBridgingConfiguration;
        this.zzn = mediaRateLimitConfiguration;
        this.zzo = mediaRoutingConfiguration;
        this.zzp = phoneSwitchingConfiguration;
        this.zzq = deviceUsageMetricsSyncConfiguration;
        this.zzr = companionUpgradeConfiguration;
        this.zzs = featureFlagConfiguration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdsk)) {
            return false;
        }
        zzdsk zzdskVar = (zzdsk) obj;
        return Intrinsics.areEqual(this.zza, zzdskVar.zza) && Intrinsics.areEqual(this.zzb, zzdskVar.zzb) && Intrinsics.areEqual(this.zzc, zzdskVar.zzc) && Intrinsics.areEqual(this.zzd, zzdskVar.zzd) && this.zze == zzdskVar.zze && Intrinsics.areEqual(this.zzf, zzdskVar.zzf) && Intrinsics.areEqual(this.zzg, zzdskVar.zzg) && Intrinsics.areEqual(this.zzh, zzdskVar.zzh) && Intrinsics.areEqual(this.zzi, zzdskVar.zzi) && Intrinsics.areEqual(this.zzj, zzdskVar.zzj) && Intrinsics.areEqual(this.zzk, zzdskVar.zzk) && Intrinsics.areEqual(this.zzl, zzdskVar.zzl) && Intrinsics.areEqual(this.zzm, zzdskVar.zzm) && Intrinsics.areEqual(this.zzn, zzdskVar.zzn) && Intrinsics.areEqual(this.zzo, zzdskVar.zzo) && Intrinsics.areEqual(this.zzp, zzdskVar.zzp) && Intrinsics.areEqual(this.zzq, zzdskVar.zzq) && Intrinsics.areEqual(this.zzr, zzdskVar.zzr) && Intrinsics.areEqual(this.zzs, zzdskVar.zzs);
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final Application getApplication() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final CallBridgingConfiguration getCallBridgingConfiguration() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final CdmConfiguration getCdmConfiguration() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final CompanionUpgradeConfiguration getCompanionUpgradeConfiguration() {
        return this.zzr;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final ConnectConfiguration getConnectConfiguration() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final ContactSyncConfiguration getContactSyncConfiguration() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final DeviceUsageMetricsSyncConfiguration getDeviceUsageMetricsSyncConfiguration() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final EsimConfiguration getEsimConfiguration() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final MediaBridgingConfiguration getMediaBridgingConfiguration() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final MediaRateLimitConfiguration getMediaRateLimitConfiguration() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final MediaRoutingConfiguration getMediaRoutingConfiguration() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final MemoryOptimizationConfiguration getMemoryOptimizationConfiguration() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final /* synthetic */ NotificationConfiguration getNotificationConfiguration() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final PhoneSwitchingConfiguration getPhoneSwitchingConfiguration() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final ProxyConfiguration getProxyConfiguration() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final StyleConfiguration getStyleConfiguration() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final ThemeConfiguration getThemeConfiguration() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration
    public final Configuration getWorkManagerConfiguration() {
        return this.zzl;
    }

    public final int hashCode() {
        int iHashCode = (((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode();
        ThemeConfiguration themeConfiguration = this.zze;
        return (((((((((((((((((((((((((((((iHashCode * 31) + (themeConfiguration == null ? 0 : themeConfiguration.hashCode())) * 31) + this.zzf.hashCode()) * 31) + this.zzg.hashCode()) * 31) + this.zzh.hashCode()) * 31) + this.zzi.hashCode()) * 31) + this.zzj.hashCode()) * 31) + this.zzk.hashCode()) * 31) + this.zzl.hashCode()) * 31) + this.zzm.hashCode()) * 31) + this.zzn.hashCode()) * 31) + this.zzo.hashCode()) * 31) + this.zzp.hashCode()) * 31) + this.zzq.hashCode()) * 31) + this.zzr.hashCode()) * 31) + this.zzs.hashCode();
    }

    public final String toString() {
        Application application = this.zza;
        int length = String.valueOf(application).length();
        ProxyConfiguration proxyConfiguration = this.zzb;
        int length2 = String.valueOf(proxyConfiguration).length();
        zzdsj zzdsjVar = this.zzc;
        int length3 = zzdsjVar.toString().length();
        ContactSyncConfiguration contactSyncConfiguration = this.zzd;
        int length4 = String.valueOf(contactSyncConfiguration).length();
        ThemeConfiguration themeConfiguration = this.zze;
        int length5 = String.valueOf(themeConfiguration).length();
        StyleConfiguration styleConfiguration = this.zzf;
        int length6 = String.valueOf(styleConfiguration).length();
        ConnectConfiguration connectConfiguration = this.zzg;
        int length7 = String.valueOf(connectConfiguration).length();
        CallBridgingConfiguration callBridgingConfiguration = this.zzh;
        int length8 = String.valueOf(callBridgingConfiguration).length();
        CdmConfiguration cdmConfiguration = this.zzi;
        int length9 = String.valueOf(cdmConfiguration).length();
        EsimConfiguration esimConfiguration = this.zzj;
        int length10 = String.valueOf(esimConfiguration).length();
        MemoryOptimizationConfiguration memoryOptimizationConfiguration = this.zzk;
        int length11 = String.valueOf(memoryOptimizationConfiguration).length();
        Configuration configuration = this.zzl;
        int length12 = String.valueOf(configuration).length();
        MediaBridgingConfiguration mediaBridgingConfiguration = this.zzm;
        int length13 = String.valueOf(mediaBridgingConfiguration).length();
        MediaRateLimitConfiguration mediaRateLimitConfiguration = this.zzn;
        int length14 = String.valueOf(mediaRateLimitConfiguration).length();
        MediaRoutingConfiguration mediaRoutingConfiguration = this.zzo;
        int length15 = String.valueOf(mediaRoutingConfiguration).length();
        PhoneSwitchingConfiguration phoneSwitchingConfiguration = this.zzp;
        int length16 = String.valueOf(phoneSwitchingConfiguration).length();
        DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration = this.zzq;
        int length17 = deviceUsageMetricsSyncConfiguration.toString().length();
        CompanionUpgradeConfiguration companionUpgradeConfiguration = this.zzr;
        int length18 = companionUpgradeConfiguration.toString().length();
        zzdsi zzdsiVar = this.zzs;
        StringBuilder sb = new StringBuilder(length + 60 + length2 + 28 + length3 + 27 + length4 + 21 + length5 + 21 + length6 + 23 + length7 + 28 + length8 + 19 + length9 + 20 + length10 + 34 + length11 + 27 + length12 + 29 + length13 + 30 + length14 + 28 + length15 + 30 + length16 + 38 + length17 + 32 + length18 + 27 + zzdsiVar.toString().length() + 1);
        sb.append("SdkConfigurationRestricted(application=");
        sb.append(application);
        sb.append(", proxyConfiguration=");
        sb.append(proxyConfiguration);
        sb.append(", notificationConfiguration=");
        sb.append(zzdsjVar);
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
        sb.append(", featureFlagConfiguration=");
        sb.append(zzdsiVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzdsj zza() {
        return this.zzc;
    }

    public final zzdsi zzb() {
        return this.zzs;
    }
}
