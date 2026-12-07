package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/MediaRoutingConfiguration;", "", "isRemoteMediaRoutingEnabled", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MediaRoutingConfiguration {

    /* renamed from: zza, reason: from toString */
    private final boolean isRemoteMediaRoutingEnabled;

    public MediaRoutingConfiguration() {
        this(false, 1, null);
    }

    public static /* synthetic */ MediaRoutingConfiguration copy$default(MediaRoutingConfiguration mediaRoutingConfiguration, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = mediaRoutingConfiguration.isRemoteMediaRoutingEnabled;
        }
        return mediaRoutingConfiguration.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsRemoteMediaRoutingEnabled() {
        return this.isRemoteMediaRoutingEnabled;
    }

    public final MediaRoutingConfiguration copy(boolean isRemoteMediaRoutingEnabled) {
        return new MediaRoutingConfiguration(isRemoteMediaRoutingEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MediaRoutingConfiguration) && this.isRemoteMediaRoutingEnabled == ((MediaRoutingConfiguration) other).isRemoteMediaRoutingEnabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isRemoteMediaRoutingEnabled);
    }

    public final boolean isRemoteMediaRoutingEnabled() {
        return this.isRemoteMediaRoutingEnabled;
    }

    public String toString() {
        boolean z = this.isRemoteMediaRoutingEnabled;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 55);
        sb.append("MediaRoutingConfiguration(isRemoteMediaRoutingEnabled=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public MediaRoutingConfiguration(boolean z) {
        this.isRemoteMediaRoutingEnabled = z;
    }

    public /* synthetic */ MediaRoutingConfiguration(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)));
    }
}
