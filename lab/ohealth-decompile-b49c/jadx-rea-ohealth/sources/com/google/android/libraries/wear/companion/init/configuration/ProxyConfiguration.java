package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/ProxyConfiguration;", "", "serviceUuid", "Ljava/util/UUID;", "enableBleProxy", "", "<init>", "(Ljava/util/UUID;Z)V", "getServiceUuid", "()Ljava/util/UUID;", "getEnableBleProxy", "()Z", "component1", "component2", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProxyConfiguration {

    /* renamed from: zza, reason: from toString */
    private final UUID serviceUuid;

    /* renamed from: zzb, reason: from toString */
    private final boolean enableBleProxy;

    public ProxyConfiguration(UUID serviceUuid, boolean z) {
        Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
        this.serviceUuid = serviceUuid;
        this.enableBleProxy = z;
    }

    public static /* synthetic */ ProxyConfiguration copy$default(ProxyConfiguration proxyConfiguration, UUID uuid, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = proxyConfiguration.serviceUuid;
        }
        if ((i & 2) != 0) {
            z = proxyConfiguration.enableBleProxy;
        }
        return proxyConfiguration.copy(uuid, z);
    }

    /* renamed from: component1, reason: from getter */
    public final UUID getServiceUuid() {
        return this.serviceUuid;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEnableBleProxy() {
        return this.enableBleProxy;
    }

    public final ProxyConfiguration copy(UUID serviceUuid, boolean enableBleProxy) {
        Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
        return new ProxyConfiguration(serviceUuid, enableBleProxy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProxyConfiguration)) {
            return false;
        }
        ProxyConfiguration proxyConfiguration = (ProxyConfiguration) other;
        return Intrinsics.areEqual(this.serviceUuid, proxyConfiguration.serviceUuid) && this.enableBleProxy == proxyConfiguration.enableBleProxy;
    }

    public final boolean getEnableBleProxy() {
        return this.enableBleProxy;
    }

    public final UUID getServiceUuid() {
        return this.serviceUuid;
    }

    public int hashCode() {
        return (this.serviceUuid.hashCode() * 31) + Boolean.hashCode(this.enableBleProxy);
    }

    public String toString() {
        UUID uuid = this.serviceUuid;
        int length = String.valueOf(uuid).length();
        boolean z = this.enableBleProxy;
        StringBuilder sb = new StringBuilder(length + 48 + String.valueOf(z).length() + 1);
        sb.append("ProxyConfiguration(serviceUuid=");
        sb.append(uuid);
        sb.append(", enableBleProxy=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ ProxyConfiguration(UUID uuid, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, z & ((i & 2) == 0));
    }
}
