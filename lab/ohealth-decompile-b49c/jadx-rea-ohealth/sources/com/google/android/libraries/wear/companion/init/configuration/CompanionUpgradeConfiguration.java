package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/CompanionUpgradeConfiguration;", "", "openPlayStoreOnUpgradeRequest", "", "<init>", "(Z)V", "getOpenPlayStoreOnUpgradeRequest", "()Z", "component1", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CompanionUpgradeConfiguration {

    /* renamed from: zza, reason: from toString */
    private final boolean openPlayStoreOnUpgradeRequest;

    @JvmOverloads
    public CompanionUpgradeConfiguration() {
        this(false, 1, null);
    }

    public static /* synthetic */ CompanionUpgradeConfiguration copy$default(CompanionUpgradeConfiguration companionUpgradeConfiguration, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = companionUpgradeConfiguration.openPlayStoreOnUpgradeRequest;
        }
        return companionUpgradeConfiguration.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getOpenPlayStoreOnUpgradeRequest() {
        return this.openPlayStoreOnUpgradeRequest;
    }

    public final CompanionUpgradeConfiguration copy(boolean openPlayStoreOnUpgradeRequest) {
        return new CompanionUpgradeConfiguration(openPlayStoreOnUpgradeRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CompanionUpgradeConfiguration) && this.openPlayStoreOnUpgradeRequest == ((CompanionUpgradeConfiguration) other).openPlayStoreOnUpgradeRequest;
    }

    public final boolean getOpenPlayStoreOnUpgradeRequest() {
        return this.openPlayStoreOnUpgradeRequest;
    }

    public int hashCode() {
        return Boolean.hashCode(this.openPlayStoreOnUpgradeRequest);
    }

    public String toString() {
        boolean z = this.openPlayStoreOnUpgradeRequest;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 61);
        sb.append("CompanionUpgradeConfiguration(openPlayStoreOnUpgradeRequest=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    @JvmOverloads
    public CompanionUpgradeConfiguration(boolean z) {
        this.openPlayStoreOnUpgradeRequest = z;
    }

    public /* synthetic */ CompanionUpgradeConfiguration(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == ((z ? 1 : 0) | (i & 1)));
    }
}
