package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/MediaBridgingConfiguration;", "", "maxCustomActionsToBridge", "", "forceBridgeWearMediaBundlePackages", "", "", "rateLimitConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/MediaRateLimitConfiguration;", "<init>", "(JLjava/util/Set;Lcom/google/android/libraries/wear/companion/init/configuration/MediaRateLimitConfiguration;)V", "getMaxCustomActionsToBridge", "()J", "getForceBridgeWearMediaBundlePackages", "()Ljava/util/Set;", "getRateLimitConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/MediaRateLimitConfiguration;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MediaBridgingConfiguration {

    /* renamed from: zza, reason: from toString */
    private final long maxCustomActionsToBridge;

    /* renamed from: zzb, reason: from toString */
    private final Set forceBridgeWearMediaBundlePackages;

    /* renamed from: zzc, reason: from toString */
    private final MediaRateLimitConfiguration rateLimitConfiguration;

    public MediaBridgingConfiguration() {
        this(0L, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaBridgingConfiguration copy$default(MediaBridgingConfiguration mediaBridgingConfiguration, long j, Set set, MediaRateLimitConfiguration mediaRateLimitConfiguration, int i, Object obj) {
        if ((i & 1) != 0) {
            j = mediaBridgingConfiguration.maxCustomActionsToBridge;
        }
        if ((i & 2) != 0) {
            set = mediaBridgingConfiguration.forceBridgeWearMediaBundlePackages;
        }
        if ((i & 4) != 0) {
            mediaRateLimitConfiguration = mediaBridgingConfiguration.rateLimitConfiguration;
        }
        return mediaBridgingConfiguration.copy(j, set, mediaRateLimitConfiguration);
    }

    /* renamed from: component1, reason: from getter */
    public final long getMaxCustomActionsToBridge() {
        return this.maxCustomActionsToBridge;
    }

    public final Set<String> component2() {
        return this.forceBridgeWearMediaBundlePackages;
    }

    /* renamed from: component3, reason: from getter */
    public final MediaRateLimitConfiguration getRateLimitConfiguration() {
        return this.rateLimitConfiguration;
    }

    public final MediaBridgingConfiguration copy(long maxCustomActionsToBridge, Set<String> forceBridgeWearMediaBundlePackages, MediaRateLimitConfiguration rateLimitConfiguration) {
        Intrinsics.checkNotNullParameter(forceBridgeWearMediaBundlePackages, "forceBridgeWearMediaBundlePackages");
        Intrinsics.checkNotNullParameter(rateLimitConfiguration, "rateLimitConfiguration");
        return new MediaBridgingConfiguration(maxCustomActionsToBridge, forceBridgeWearMediaBundlePackages, rateLimitConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaBridgingConfiguration)) {
            return false;
        }
        MediaBridgingConfiguration mediaBridgingConfiguration = (MediaBridgingConfiguration) other;
        return this.maxCustomActionsToBridge == mediaBridgingConfiguration.maxCustomActionsToBridge && Intrinsics.areEqual(this.forceBridgeWearMediaBundlePackages, mediaBridgingConfiguration.forceBridgeWearMediaBundlePackages) && Intrinsics.areEqual(this.rateLimitConfiguration, mediaBridgingConfiguration.rateLimitConfiguration);
    }

    public final Set<String> getForceBridgeWearMediaBundlePackages() {
        return this.forceBridgeWearMediaBundlePackages;
    }

    public final long getMaxCustomActionsToBridge() {
        return this.maxCustomActionsToBridge;
    }

    public final MediaRateLimitConfiguration getRateLimitConfiguration() {
        return this.rateLimitConfiguration;
    }

    public int hashCode() {
        return (((Long.hashCode(this.maxCustomActionsToBridge) * 31) + this.forceBridgeWearMediaBundlePackages.hashCode()) * 31) + this.rateLimitConfiguration.hashCode();
    }

    public String toString() {
        long j = this.maxCustomActionsToBridge;
        int length = String.valueOf(j).length();
        Set set = this.forceBridgeWearMediaBundlePackages;
        int length2 = String.valueOf(set).length();
        MediaRateLimitConfiguration mediaRateLimitConfiguration = this.rateLimitConfiguration;
        StringBuilder sb = new StringBuilder(length + 89 + length2 + 25 + String.valueOf(mediaRateLimitConfiguration).length() + 1);
        sb.append("MediaBridgingConfiguration(maxCustomActionsToBridge=");
        sb.append(j);
        sb.append(", forceBridgeWearMediaBundlePackages=");
        sb.append(set);
        sb.append(", rateLimitConfiguration=");
        sb.append(mediaRateLimitConfiguration);
        sb.append(")");
        return sb.toString();
    }

    public MediaBridgingConfiguration(long j, Set<String> forceBridgeWearMediaBundlePackages, MediaRateLimitConfiguration rateLimitConfiguration) {
        Intrinsics.checkNotNullParameter(forceBridgeWearMediaBundlePackages, "forceBridgeWearMediaBundlePackages");
        Intrinsics.checkNotNullParameter(rateLimitConfiguration, "rateLimitConfiguration");
        this.maxCustomActionsToBridge = j;
        this.forceBridgeWearMediaBundlePackages = forceBridgeWearMediaBundlePackages;
        this.rateLimitConfiguration = rateLimitConfiguration;
    }

    public /* synthetic */ MediaBridgingConfiguration(long j, Set set, MediaRateLimitConfiguration mediaRateLimitConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == (i & 1) ? 5L : j, (i & 2) != 0 ? SetsKt.emptySet() : set, (i & 4) != 0 ? new MediaRateLimitConfiguration(false, 0L, 0L, 7, null) : mediaRateLimitConfiguration);
    }
}
