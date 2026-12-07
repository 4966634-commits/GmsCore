package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bm\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006-"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/ContactSyncConfiguration;", "", "contactSyncEnabled", "", "enablePeriodicFullSync", "requirePeriodicFullSyncPhoneOnCharging", "requirePeriodicFullSyncWatchOnCharging", "periodicFullSyncIntervalDays", "", "skipSyncWhenWatchModeConditionIsNotMet", "incrementalSyncRetryIntervalMinutes", "enableVoipActionsSync", "enableTetheredTwoWaySync", "enableFullSyncV2", "<init>", "(ZZZZJZJZZZ)V", "getContactSyncEnabled", "()Z", "getEnablePeriodicFullSync", "getRequirePeriodicFullSyncPhoneOnCharging", "getRequirePeriodicFullSyncWatchOnCharging", "getPeriodicFullSyncIntervalDays", "()J", "getSkipSyncWhenWatchModeConditionIsNotMet", "getIncrementalSyncRetryIntervalMinutes", "getEnableVoipActionsSync", "getEnableTetheredTwoWaySync", "getEnableFullSyncV2", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ContactSyncConfiguration {

    /* renamed from: zza, reason: from toString */
    private final boolean contactSyncEnabled;

    /* renamed from: zzb, reason: from toString */
    private final boolean enablePeriodicFullSync;

    /* renamed from: zzc, reason: from toString */
    private final boolean requirePeriodicFullSyncPhoneOnCharging;

    /* renamed from: zzd, reason: from toString */
    private final boolean requirePeriodicFullSyncWatchOnCharging;

    /* renamed from: zze, reason: from toString */
    private final long periodicFullSyncIntervalDays;

    /* renamed from: zzf, reason: from toString */
    private final boolean skipSyncWhenWatchModeConditionIsNotMet;

    /* renamed from: zzg, reason: from toString */
    private final long incrementalSyncRetryIntervalMinutes;

    /* renamed from: zzh, reason: from toString */
    private final boolean enableVoipActionsSync;

    /* renamed from: zzi, reason: from toString */
    private final boolean enableTetheredTwoWaySync;

    /* renamed from: zzj, reason: from toString */
    private final boolean enableFullSyncV2;

    @JvmOverloads
    public ContactSyncConfiguration() {
        this(false, false, false, false, 0L, false, 0L, false, false, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public static /* synthetic */ ContactSyncConfiguration copy$default(ContactSyncConfiguration contactSyncConfiguration, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, long j2, boolean z6, boolean z7, boolean z8, int i, Object obj) {
        if ((i & 1) != 0) {
            z = contactSyncConfiguration.contactSyncEnabled;
        }
        if ((i & 2) != 0) {
            z2 = contactSyncConfiguration.enablePeriodicFullSync;
        }
        if ((i & 4) != 0) {
            z3 = contactSyncConfiguration.requirePeriodicFullSyncPhoneOnCharging;
        }
        if ((i & 8) != 0) {
            z4 = contactSyncConfiguration.requirePeriodicFullSyncWatchOnCharging;
        }
        if ((i & 16) != 0) {
            j = contactSyncConfiguration.periodicFullSyncIntervalDays;
        }
        if ((i & 32) != 0) {
            z5 = contactSyncConfiguration.skipSyncWhenWatchModeConditionIsNotMet;
        }
        if ((i & 64) != 0) {
            j2 = contactSyncConfiguration.incrementalSyncRetryIntervalMinutes;
        }
        if ((i & 128) != 0) {
            z6 = contactSyncConfiguration.enableVoipActionsSync;
        }
        if ((i & 256) != 0) {
            z7 = contactSyncConfiguration.enableTetheredTwoWaySync;
        }
        if ((i & 512) != 0) {
            z8 = contactSyncConfiguration.enableFullSyncV2;
        }
        boolean z9 = z8;
        boolean z10 = z6;
        boolean z11 = z5;
        long j3 = j;
        boolean z12 = z3;
        boolean z13 = z4;
        return contactSyncConfiguration.copy(z, z2, z12, z13, j3, z11, j2, z10, z7, z9);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getContactSyncEnabled() {
        return this.contactSyncEnabled;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getEnableFullSyncV2() {
        return this.enableFullSyncV2;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEnablePeriodicFullSync() {
        return this.enablePeriodicFullSync;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getRequirePeriodicFullSyncPhoneOnCharging() {
        return this.requirePeriodicFullSyncPhoneOnCharging;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getRequirePeriodicFullSyncWatchOnCharging() {
        return this.requirePeriodicFullSyncWatchOnCharging;
    }

    /* renamed from: component5, reason: from getter */
    public final long getPeriodicFullSyncIntervalDays() {
        return this.periodicFullSyncIntervalDays;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getSkipSyncWhenWatchModeConditionIsNotMet() {
        return this.skipSyncWhenWatchModeConditionIsNotMet;
    }

    /* renamed from: component7, reason: from getter */
    public final long getIncrementalSyncRetryIntervalMinutes() {
        return this.incrementalSyncRetryIntervalMinutes;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getEnableVoipActionsSync() {
        return this.enableVoipActionsSync;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getEnableTetheredTwoWaySync() {
        return this.enableTetheredTwoWaySync;
    }

    public final ContactSyncConfiguration copy(boolean contactSyncEnabled, boolean enablePeriodicFullSync, boolean requirePeriodicFullSyncPhoneOnCharging, boolean requirePeriodicFullSyncWatchOnCharging, long periodicFullSyncIntervalDays, boolean skipSyncWhenWatchModeConditionIsNotMet, long incrementalSyncRetryIntervalMinutes, boolean enableVoipActionsSync, boolean enableTetheredTwoWaySync, boolean enableFullSyncV2) {
        return new ContactSyncConfiguration(contactSyncEnabled, enablePeriodicFullSync, requirePeriodicFullSyncPhoneOnCharging, requirePeriodicFullSyncWatchOnCharging, periodicFullSyncIntervalDays, skipSyncWhenWatchModeConditionIsNotMet, incrementalSyncRetryIntervalMinutes, enableVoipActionsSync, enableTetheredTwoWaySync, enableFullSyncV2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactSyncConfiguration)) {
            return false;
        }
        ContactSyncConfiguration contactSyncConfiguration = (ContactSyncConfiguration) other;
        return this.contactSyncEnabled == contactSyncConfiguration.contactSyncEnabled && this.enablePeriodicFullSync == contactSyncConfiguration.enablePeriodicFullSync && this.requirePeriodicFullSyncPhoneOnCharging == contactSyncConfiguration.requirePeriodicFullSyncPhoneOnCharging && this.requirePeriodicFullSyncWatchOnCharging == contactSyncConfiguration.requirePeriodicFullSyncWatchOnCharging && this.periodicFullSyncIntervalDays == contactSyncConfiguration.periodicFullSyncIntervalDays && this.skipSyncWhenWatchModeConditionIsNotMet == contactSyncConfiguration.skipSyncWhenWatchModeConditionIsNotMet && this.incrementalSyncRetryIntervalMinutes == contactSyncConfiguration.incrementalSyncRetryIntervalMinutes && this.enableVoipActionsSync == contactSyncConfiguration.enableVoipActionsSync && this.enableTetheredTwoWaySync == contactSyncConfiguration.enableTetheredTwoWaySync && this.enableFullSyncV2 == contactSyncConfiguration.enableFullSyncV2;
    }

    public final boolean getContactSyncEnabled() {
        return this.contactSyncEnabled;
    }

    public final boolean getEnableFullSyncV2() {
        return this.enableFullSyncV2;
    }

    public final boolean getEnablePeriodicFullSync() {
        return this.enablePeriodicFullSync;
    }

    public final boolean getEnableTetheredTwoWaySync() {
        return this.enableTetheredTwoWaySync;
    }

    public final boolean getEnableVoipActionsSync() {
        return this.enableVoipActionsSync;
    }

    public final long getIncrementalSyncRetryIntervalMinutes() {
        return this.incrementalSyncRetryIntervalMinutes;
    }

    public final long getPeriodicFullSyncIntervalDays() {
        return this.periodicFullSyncIntervalDays;
    }

    public final boolean getRequirePeriodicFullSyncPhoneOnCharging() {
        return this.requirePeriodicFullSyncPhoneOnCharging;
    }

    public final boolean getRequirePeriodicFullSyncWatchOnCharging() {
        return this.requirePeriodicFullSyncWatchOnCharging;
    }

    public final boolean getSkipSyncWhenWatchModeConditionIsNotMet() {
        return this.skipSyncWhenWatchModeConditionIsNotMet;
    }

    public int hashCode() {
        return (((((((((((((((((Boolean.hashCode(this.contactSyncEnabled) * 31) + Boolean.hashCode(this.enablePeriodicFullSync)) * 31) + Boolean.hashCode(this.requirePeriodicFullSyncPhoneOnCharging)) * 31) + Boolean.hashCode(this.requirePeriodicFullSyncWatchOnCharging)) * 31) + Long.hashCode(this.periodicFullSyncIntervalDays)) * 31) + Boolean.hashCode(this.skipSyncWhenWatchModeConditionIsNotMet)) * 31) + Long.hashCode(this.incrementalSyncRetryIntervalMinutes)) * 31) + Boolean.hashCode(this.enableVoipActionsSync)) * 31) + Boolean.hashCode(this.enableTetheredTwoWaySync)) * 31) + Boolean.hashCode(this.enableFullSyncV2);
    }

    public String toString() {
        boolean z = this.contactSyncEnabled;
        int length = String.valueOf(z).length();
        boolean z2 = this.enablePeriodicFullSync;
        int length2 = String.valueOf(z2).length();
        boolean z3 = this.requirePeriodicFullSyncPhoneOnCharging;
        int length3 = String.valueOf(z3).length();
        boolean z4 = this.requirePeriodicFullSyncWatchOnCharging;
        int length4 = String.valueOf(z4).length();
        long j = this.periodicFullSyncIntervalDays;
        int length5 = String.valueOf(j).length();
        boolean z5 = this.skipSyncWhenWatchModeConditionIsNotMet;
        int length6 = String.valueOf(z5).length();
        long j2 = this.incrementalSyncRetryIntervalMinutes;
        int length7 = String.valueOf(j2).length();
        boolean z6 = this.enableVoipActionsSync;
        int length8 = String.valueOf(z6).length();
        boolean z7 = this.enableTetheredTwoWaySync;
        int length9 = String.valueOf(z7).length();
        boolean z8 = this.enableFullSyncV2;
        StringBuilder sb = new StringBuilder(length + 69 + length2 + 41 + length3 + 41 + length4 + 31 + length5 + 41 + length6 + 38 + length7 + 24 + length8 + 27 + length9 + 19 + String.valueOf(z8).length() + 1);
        sb.append("ContactSyncConfiguration(contactSyncEnabled=");
        sb.append(z);
        sb.append(", enablePeriodicFullSync=");
        sb.append(z2);
        sb.append(", requirePeriodicFullSyncPhoneOnCharging=");
        sb.append(z3);
        sb.append(", requirePeriodicFullSyncWatchOnCharging=");
        sb.append(z4);
        sb.append(", periodicFullSyncIntervalDays=");
        sb.append(j);
        sb.append(", skipSyncWhenWatchModeConditionIsNotMet=");
        sb.append(z5);
        sb.append(", incrementalSyncRetryIntervalMinutes=");
        sb.append(j2);
        sb.append(", enableVoipActionsSync=");
        sb.append(z6);
        sb.append(", enableTetheredTwoWaySync=");
        sb.append(z7);
        sb.append(", enableFullSyncV2=");
        sb.append(z8);
        sb.append(")");
        return sb.toString();
    }

    @JvmOverloads
    public ContactSyncConfiguration(boolean z) {
        this(z, false, false, false, 0L, false, 0L, false, false, false, AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, null);
    }

    @JvmOverloads
    public ContactSyncConfiguration(boolean z, boolean z2) {
        this(z, z2, false, false, 0L, false, 0L, false, false, false, 1020, null);
    }

    @JvmOverloads
    public ContactSyncConfiguration(boolean z, boolean z2, boolean z3) {
        this(z, z2, z3, false, 0L, false, 0L, false, false, false, 1016, null);
    }

    @JvmOverloads
    public ContactSyncConfiguration(boolean z, boolean z2, boolean z3, boolean z4) {
        this(z, z2, z3, z4, 0L, false, 0L, false, false, false, 1008, null);
    }

    @JvmOverloads
    public ContactSyncConfiguration(boolean z, boolean z2, boolean z3, boolean z4, long j) {
        this(z, z2, z3, z4, j, false, 0L, false, false, false, 992, null);
    }

    @JvmOverloads
    public ContactSyncConfiguration(boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5) {
        this(z, z2, z3, z4, j, z5, 0L, false, false, false, 960, null);
    }

    @JvmOverloads
    public ContactSyncConfiguration(boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, long j2) {
        this(z, z2, z3, z4, j, z5, j2, false, false, false, 896, null);
    }

    @JvmOverloads
    public ContactSyncConfiguration(boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, long j2, boolean z6) {
        this(z, z2, z3, z4, j, z5, j2, z6, false, false, 768, null);
    }

    @JvmOverloads
    public ContactSyncConfiguration(boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, long j2, boolean z6, boolean z7) {
        this(z, z2, z3, z4, j, z5, j2, z6, z7, false, 512, null);
    }

    @JvmOverloads
    public ContactSyncConfiguration(boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, long j2, boolean z6, boolean z7, boolean z8) {
        this.contactSyncEnabled = z;
        this.enablePeriodicFullSync = z2;
        this.requirePeriodicFullSyncPhoneOnCharging = z3;
        this.requirePeriodicFullSyncWatchOnCharging = z4;
        this.periodicFullSyncIntervalDays = j;
        this.skipSyncWhenWatchModeConditionIsNotMet = z5;
        this.incrementalSyncRetryIntervalMinutes = j2;
        this.enableVoipActionsSync = z6;
        this.enableTetheredTwoWaySync = z7;
        this.enableFullSyncV2 = z8;
    }

    public /* synthetic */ ContactSyncConfiguration(boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, long j2, boolean z6, boolean z7, boolean z8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == ((z ? 1 : 0) | (i & 1)), ((i & 2) == 0) & z2, ((i & 4) == 0) & z3, (!((i & 8) == 0)) | z4, (i & 16) != 0 ? 7L : j, ((i & 32) == 0) & z5, (i & 64) != 0 ? 30L : j2, (!((i & 128) == 0)) | z6, ((i & 256) == 0) & z7, ((i & 512) == 0) & z8);
    }
}
