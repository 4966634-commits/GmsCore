package com.google.android.libraries.wear.companion.init.configuration;

import android.annotation.TargetApi;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/ConnectConfiguration;", "", "fastReconnectEnabled", "", "enableBondLossDetection", "removeConnectionConfigurationIfBondRemovedByUser", "skipConnectIfNotBonded", "<init>", "(ZZZZ)V", "getFastReconnectEnabled", "()Z", "getEnableBondLossDetection", "getRemoveConnectionConfigurationIfBondRemovedByUser$annotations", "()V", "getRemoveConnectionConfigurationIfBondRemovedByUser", "getSkipConnectIfNotBonded", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ConnectConfiguration {

    /* renamed from: zza, reason: from toString */
    @TargetApi(31)
    private final boolean fastReconnectEnabled;

    /* renamed from: zzb, reason: from toString */
    private final boolean enableBondLossDetection;

    /* renamed from: zzc, reason: from toString */
    private final boolean removeConnectionConfigurationIfBondRemovedByUser;

    /* renamed from: zzd, reason: from toString */
    private final boolean skipConnectIfNotBonded;

    @JvmOverloads
    public ConnectConfiguration() {
        this(false, false, false, false, 15, null);
    }

    public static /* synthetic */ ConnectConfiguration copy$default(ConnectConfiguration connectConfiguration, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = connectConfiguration.fastReconnectEnabled;
        }
        if ((i & 2) != 0) {
            z2 = connectConfiguration.enableBondLossDetection;
        }
        if ((i & 4) != 0) {
            z3 = connectConfiguration.removeConnectionConfigurationIfBondRemovedByUser;
        }
        if ((i & 8) != 0) {
            z4 = connectConfiguration.skipConnectIfNotBonded;
        }
        return connectConfiguration.copy(z, z2, z3, z4);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This behavior is always disabled in GMSCore 2025W15+. This flag is a no-op and will be removed in Companion SDK v6.1.")
    public static /* synthetic */ void getRemoveConnectionConfigurationIfBondRemovedByUser$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getFastReconnectEnabled() {
        return this.fastReconnectEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEnableBondLossDetection() {
        return this.enableBondLossDetection;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getRemoveConnectionConfigurationIfBondRemovedByUser() {
        return this.removeConnectionConfigurationIfBondRemovedByUser;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getSkipConnectIfNotBonded() {
        return this.skipConnectIfNotBonded;
    }

    public final ConnectConfiguration copy(boolean fastReconnectEnabled, boolean enableBondLossDetection, boolean removeConnectionConfigurationIfBondRemovedByUser, boolean skipConnectIfNotBonded) {
        return new ConnectConfiguration(fastReconnectEnabled, enableBondLossDetection, removeConnectionConfigurationIfBondRemovedByUser, skipConnectIfNotBonded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectConfiguration)) {
            return false;
        }
        ConnectConfiguration connectConfiguration = (ConnectConfiguration) other;
        return this.fastReconnectEnabled == connectConfiguration.fastReconnectEnabled && this.enableBondLossDetection == connectConfiguration.enableBondLossDetection && this.removeConnectionConfigurationIfBondRemovedByUser == connectConfiguration.removeConnectionConfigurationIfBondRemovedByUser && this.skipConnectIfNotBonded == connectConfiguration.skipConnectIfNotBonded;
    }

    public final boolean getEnableBondLossDetection() {
        return this.enableBondLossDetection;
    }

    public final boolean getFastReconnectEnabled() {
        return this.fastReconnectEnabled;
    }

    public final boolean getRemoveConnectionConfigurationIfBondRemovedByUser() {
        return this.removeConnectionConfigurationIfBondRemovedByUser;
    }

    public final boolean getSkipConnectIfNotBonded() {
        return this.skipConnectIfNotBonded;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.fastReconnectEnabled) * 31) + Boolean.hashCode(this.enableBondLossDetection)) * 31) + Boolean.hashCode(this.removeConnectionConfigurationIfBondRemovedByUser)) * 31) + Boolean.hashCode(this.skipConnectIfNotBonded);
    }

    public String toString() {
        boolean z = this.fastReconnectEnabled;
        int length = String.valueOf(z).length();
        boolean z2 = this.enableBondLossDetection;
        int length2 = String.valueOf(z2).length();
        boolean z3 = this.removeConnectionConfigurationIfBondRemovedByUser;
        int length3 = String.valueOf(z3).length();
        boolean z4 = this.skipConnectIfNotBonded;
        StringBuilder sb = new StringBuilder(length + 68 + length2 + 51 + length3 + 25 + String.valueOf(z4).length() + 1);
        sb.append("ConnectConfiguration(fastReconnectEnabled=");
        sb.append(z);
        sb.append(", enableBondLossDetection=");
        sb.append(z2);
        sb.append(", removeConnectionConfigurationIfBondRemovedByUser=");
        sb.append(z3);
        sb.append(", skipConnectIfNotBonded=");
        sb.append(z4);
        sb.append(")");
        return sb.toString();
    }

    @JvmOverloads
    public ConnectConfiguration(boolean z) {
        this(z, false, false, false, 14, null);
    }

    @JvmOverloads
    public ConnectConfiguration(boolean z, boolean z2) {
        this(z, z2, false, false, 12, null);
    }

    @JvmOverloads
    public ConnectConfiguration(boolean z, boolean z2, boolean z3) {
        this(z, z2, z3, false, 8, null);
    }

    @JvmOverloads
    public ConnectConfiguration(boolean z, boolean z2, boolean z3, boolean z4) {
        this.fastReconnectEnabled = z;
        this.enableBondLossDetection = z2;
        this.removeConnectionConfigurationIfBondRemovedByUser = z3;
        this.skipConnectIfNotBonded = z4;
    }

    public /* synthetic */ ConnectConfiguration(boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == ((z ? 1 : 0) | (i & 1)), z2 & ((i & 2) == 0), z3 | (!((i & 4) == 0)), z4 & ((i & 8) == 0));
    }
}
