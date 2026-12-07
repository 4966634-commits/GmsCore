package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/DeviceUsageMetricsSyncConfiguration;", "", "deviceUsageMetricsSyncEnabled", "", "requirePeriodicSyncPhoneOnCharging", "requirePeriodicSyncWatchOnCharging", "periodicSyncIntervalDays", "", "<init>", "(ZZZJ)V", "getDeviceUsageMetricsSyncEnabled", "()Z", "getRequirePeriodicSyncPhoneOnCharging", "getRequirePeriodicSyncWatchOnCharging", "getPeriodicSyncIntervalDays", "()J", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DeviceUsageMetricsSyncConfiguration {

    /* renamed from: zza, reason: from toString */
    private final boolean deviceUsageMetricsSyncEnabled;

    /* renamed from: zzb, reason: from toString */
    private final boolean requirePeriodicSyncPhoneOnCharging;

    /* renamed from: zzc, reason: from toString */
    private final boolean requirePeriodicSyncWatchOnCharging;

    /* renamed from: zzd, reason: from toString */
    private final long periodicSyncIntervalDays;

    @JvmOverloads
    public DeviceUsageMetricsSyncConfiguration() {
        this(false, false, false, 0L, 15, null);
    }

    public static /* synthetic */ DeviceUsageMetricsSyncConfiguration copy$default(DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration, boolean z, boolean z2, boolean z3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = deviceUsageMetricsSyncConfiguration.deviceUsageMetricsSyncEnabled;
        }
        if ((i & 2) != 0) {
            z2 = deviceUsageMetricsSyncConfiguration.requirePeriodicSyncPhoneOnCharging;
        }
        if ((i & 4) != 0) {
            z3 = deviceUsageMetricsSyncConfiguration.requirePeriodicSyncWatchOnCharging;
        }
        if ((i & 8) != 0) {
            j = deviceUsageMetricsSyncConfiguration.periodicSyncIntervalDays;
        }
        boolean z4 = z3;
        return deviceUsageMetricsSyncConfiguration.copy(z, z2, z4, j);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getDeviceUsageMetricsSyncEnabled() {
        return this.deviceUsageMetricsSyncEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getRequirePeriodicSyncPhoneOnCharging() {
        return this.requirePeriodicSyncPhoneOnCharging;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getRequirePeriodicSyncWatchOnCharging() {
        return this.requirePeriodicSyncWatchOnCharging;
    }

    /* renamed from: component4, reason: from getter */
    public final long getPeriodicSyncIntervalDays() {
        return this.periodicSyncIntervalDays;
    }

    public final DeviceUsageMetricsSyncConfiguration copy(boolean deviceUsageMetricsSyncEnabled, boolean requirePeriodicSyncPhoneOnCharging, boolean requirePeriodicSyncWatchOnCharging, long periodicSyncIntervalDays) {
        return new DeviceUsageMetricsSyncConfiguration(deviceUsageMetricsSyncEnabled, requirePeriodicSyncPhoneOnCharging, requirePeriodicSyncWatchOnCharging, periodicSyncIntervalDays);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceUsageMetricsSyncConfiguration)) {
            return false;
        }
        DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration = (DeviceUsageMetricsSyncConfiguration) other;
        return this.deviceUsageMetricsSyncEnabled == deviceUsageMetricsSyncConfiguration.deviceUsageMetricsSyncEnabled && this.requirePeriodicSyncPhoneOnCharging == deviceUsageMetricsSyncConfiguration.requirePeriodicSyncPhoneOnCharging && this.requirePeriodicSyncWatchOnCharging == deviceUsageMetricsSyncConfiguration.requirePeriodicSyncWatchOnCharging && this.periodicSyncIntervalDays == deviceUsageMetricsSyncConfiguration.periodicSyncIntervalDays;
    }

    public final boolean getDeviceUsageMetricsSyncEnabled() {
        return this.deviceUsageMetricsSyncEnabled;
    }

    public final long getPeriodicSyncIntervalDays() {
        return this.periodicSyncIntervalDays;
    }

    public final boolean getRequirePeriodicSyncPhoneOnCharging() {
        return this.requirePeriodicSyncPhoneOnCharging;
    }

    public final boolean getRequirePeriodicSyncWatchOnCharging() {
        return this.requirePeriodicSyncWatchOnCharging;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.deviceUsageMetricsSyncEnabled) * 31) + Boolean.hashCode(this.requirePeriodicSyncPhoneOnCharging)) * 31) + Boolean.hashCode(this.requirePeriodicSyncWatchOnCharging)) * 31) + Long.hashCode(this.periodicSyncIntervalDays);
    }

    public String toString() {
        boolean z = this.deviceUsageMetricsSyncEnabled;
        int length = String.valueOf(z).length();
        boolean z2 = this.requirePeriodicSyncPhoneOnCharging;
        int length2 = String.valueOf(z2).length();
        boolean z3 = this.requirePeriodicSyncWatchOnCharging;
        int length3 = String.valueOf(z3).length();
        long j = this.periodicSyncIntervalDays;
        StringBuilder sb = new StringBuilder(length + 103 + length2 + 37 + length3 + 27 + String.valueOf(j).length() + 1);
        sb.append("DeviceUsageMetricsSyncConfiguration(deviceUsageMetricsSyncEnabled=");
        sb.append(z);
        sb.append(", requirePeriodicSyncPhoneOnCharging=");
        sb.append(z2);
        sb.append(", requirePeriodicSyncWatchOnCharging=");
        sb.append(z3);
        sb.append(", periodicSyncIntervalDays=");
        sb.append(j);
        sb.append(")");
        return sb.toString();
    }

    @JvmOverloads
    public DeviceUsageMetricsSyncConfiguration(boolean z) {
        this(z, false, false, 0L, 14, null);
    }

    @JvmOverloads
    public DeviceUsageMetricsSyncConfiguration(boolean z, boolean z2) {
        this(z, z2, false, 0L, 12, null);
    }

    @JvmOverloads
    public DeviceUsageMetricsSyncConfiguration(boolean z, boolean z2, boolean z3) {
        this(z, z2, z3, 0L, 8, null);
    }

    @JvmOverloads
    public DeviceUsageMetricsSyncConfiguration(boolean z, boolean z2, boolean z3, long j) {
        this.deviceUsageMetricsSyncEnabled = z;
        this.requirePeriodicSyncPhoneOnCharging = z2;
        this.requirePeriodicSyncWatchOnCharging = z3;
        this.periodicSyncIntervalDays = j;
    }

    public /* synthetic */ DeviceUsageMetricsSyncConfiguration(boolean z, boolean z2, boolean z3, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)), z2 & ((i & 2) == 0), z3 | (!((i & 4) == 0)), (i & 8) != 0 ? 1L : j);
    }
}
