package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/PhoneSwitchingConfiguration;", "", "autoTriggerOnPhoneRestore", "", "<init>", "(Z)V", "getAutoTriggerOnPhoneRestore", "()Z", "component1", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PhoneSwitchingConfiguration {

    /* renamed from: zza, reason: from toString */
    private final boolean autoTriggerOnPhoneRestore;

    public PhoneSwitchingConfiguration() {
        this(false, 1, null);
    }

    public static /* synthetic */ PhoneSwitchingConfiguration copy$default(PhoneSwitchingConfiguration phoneSwitchingConfiguration, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = phoneSwitchingConfiguration.autoTriggerOnPhoneRestore;
        }
        return phoneSwitchingConfiguration.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAutoTriggerOnPhoneRestore() {
        return this.autoTriggerOnPhoneRestore;
    }

    public final PhoneSwitchingConfiguration copy(boolean autoTriggerOnPhoneRestore) {
        return new PhoneSwitchingConfiguration(autoTriggerOnPhoneRestore);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PhoneSwitchingConfiguration) && this.autoTriggerOnPhoneRestore == ((PhoneSwitchingConfiguration) other).autoTriggerOnPhoneRestore;
    }

    public final boolean getAutoTriggerOnPhoneRestore() {
        return this.autoTriggerOnPhoneRestore;
    }

    public int hashCode() {
        return Boolean.hashCode(this.autoTriggerOnPhoneRestore);
    }

    public String toString() {
        boolean z = this.autoTriggerOnPhoneRestore;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 55);
        sb.append("PhoneSwitchingConfiguration(autoTriggerOnPhoneRestore=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public PhoneSwitchingConfiguration(boolean z) {
        this.autoTriggerOnPhoneRestore = z;
    }

    public /* synthetic */ PhoneSwitchingConfiguration(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)));
    }
}
