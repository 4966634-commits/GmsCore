package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;", "", "callBridgingEnabled", "", "contactLookupEnabled", "<init>", "(ZZ)V", "getCallBridgingEnabled", "()Z", "getContactLookupEnabled", "component1", "component2", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CallBridgingConfiguration {

    /* renamed from: zza, reason: from toString */
    private final boolean callBridgingEnabled;

    /* renamed from: zzb, reason: from toString */
    private final boolean contactLookupEnabled;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public CallBridgingConfiguration() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public static /* synthetic */ CallBridgingConfiguration copy$default(CallBridgingConfiguration callBridgingConfiguration, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = callBridgingConfiguration.callBridgingEnabled;
        }
        if ((i & 2) != 0) {
            z2 = callBridgingConfiguration.contactLookupEnabled;
        }
        return callBridgingConfiguration.copy(z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getCallBridgingEnabled() {
        return this.callBridgingEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getContactLookupEnabled() {
        return this.contactLookupEnabled;
    }

    public final CallBridgingConfiguration copy(boolean callBridgingEnabled, boolean contactLookupEnabled) {
        return new CallBridgingConfiguration(callBridgingEnabled, contactLookupEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallBridgingConfiguration)) {
            return false;
        }
        CallBridgingConfiguration callBridgingConfiguration = (CallBridgingConfiguration) other;
        return this.callBridgingEnabled == callBridgingConfiguration.callBridgingEnabled && this.contactLookupEnabled == callBridgingConfiguration.contactLookupEnabled;
    }

    public final boolean getCallBridgingEnabled() {
        return this.callBridgingEnabled;
    }

    public final boolean getContactLookupEnabled() {
        return this.contactLookupEnabled;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.callBridgingEnabled) * 31) + Boolean.hashCode(this.contactLookupEnabled);
    }

    public String toString() {
        boolean z = this.callBridgingEnabled;
        int length = String.valueOf(z).length();
        boolean z2 = this.contactLookupEnabled;
        StringBuilder sb = new StringBuilder(length + 69 + String.valueOf(z2).length() + 1);
        sb.append("CallBridgingConfiguration(callBridgingEnabled=");
        sb.append(z);
        sb.append(", contactLookupEnabled=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    @JvmOverloads
    public CallBridgingConfiguration(boolean z) {
        this(z, false, 2, null);
    }

    @JvmOverloads
    public CallBridgingConfiguration(boolean z, boolean z2) {
        this.callBridgingEnabled = z;
        this.contactLookupEnabled = z2;
    }

    public /* synthetic */ CallBridgingConfiguration(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == ((z ? 1 : 0) | (i & 1)), z2 | (!((i & 2) == 0)));
    }
}
