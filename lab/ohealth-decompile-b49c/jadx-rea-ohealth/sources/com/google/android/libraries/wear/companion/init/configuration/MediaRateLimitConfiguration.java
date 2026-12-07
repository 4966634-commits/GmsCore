package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/MediaRateLimitConfiguration;", "", "isRateLimitingEnabled", "", "tokenBucketCapacity", "", "refillRateMillis", "<init>", "(ZJJ)V", "()Z", "getTokenBucketCapacity", "()J", "getRefillRateMillis", "component1", "component2", "component3", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MediaRateLimitConfiguration {

    /* renamed from: zza, reason: from toString */
    private final boolean isRateLimitingEnabled;

    /* renamed from: zzb, reason: from toString */
    private final long tokenBucketCapacity;

    /* renamed from: zzc, reason: from toString */
    private final long refillRateMillis;

    public MediaRateLimitConfiguration() {
        this(false, 0L, 0L, 7, null);
    }

    public static /* synthetic */ MediaRateLimitConfiguration copy$default(MediaRateLimitConfiguration mediaRateLimitConfiguration, boolean z, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = mediaRateLimitConfiguration.isRateLimitingEnabled;
        }
        if ((i & 2) != 0) {
            j = mediaRateLimitConfiguration.tokenBucketCapacity;
        }
        if ((i & 4) != 0) {
            j2 = mediaRateLimitConfiguration.refillRateMillis;
        }
        return mediaRateLimitConfiguration.copy(z, j, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsRateLimitingEnabled() {
        return this.isRateLimitingEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTokenBucketCapacity() {
        return this.tokenBucketCapacity;
    }

    /* renamed from: component3, reason: from getter */
    public final long getRefillRateMillis() {
        return this.refillRateMillis;
    }

    public final MediaRateLimitConfiguration copy(boolean isRateLimitingEnabled, long tokenBucketCapacity, long refillRateMillis) {
        return new MediaRateLimitConfiguration(isRateLimitingEnabled, tokenBucketCapacity, refillRateMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaRateLimitConfiguration)) {
            return false;
        }
        MediaRateLimitConfiguration mediaRateLimitConfiguration = (MediaRateLimitConfiguration) other;
        return this.isRateLimitingEnabled == mediaRateLimitConfiguration.isRateLimitingEnabled && this.tokenBucketCapacity == mediaRateLimitConfiguration.tokenBucketCapacity && this.refillRateMillis == mediaRateLimitConfiguration.refillRateMillis;
    }

    public final long getRefillRateMillis() {
        return this.refillRateMillis;
    }

    public final long getTokenBucketCapacity() {
        return this.tokenBucketCapacity;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isRateLimitingEnabled) * 31) + Long.hashCode(this.tokenBucketCapacity)) * 31) + Long.hashCode(this.refillRateMillis);
    }

    public final boolean isRateLimitingEnabled() {
        return this.isRateLimitingEnabled;
    }

    public String toString() {
        boolean z = this.isRateLimitingEnabled;
        int length = String.valueOf(z).length();
        long j = this.tokenBucketCapacity;
        int length2 = String.valueOf(j).length();
        long j2 = this.refillRateMillis;
        StringBuilder sb = new StringBuilder(length + 72 + length2 + 19 + String.valueOf(j2).length() + 1);
        sb.append("MediaRateLimitConfiguration(isRateLimitingEnabled=");
        sb.append(z);
        sb.append(", tokenBucketCapacity=");
        sb.append(j);
        sb.append(", refillRateMillis=");
        sb.append(j2);
        sb.append(")");
        return sb.toString();
    }

    public MediaRateLimitConfiguration(boolean z, long j, long j2) {
        this.isRateLimitingEnabled = z;
        this.tokenBucketCapacity = j;
        this.refillRateMillis = j2;
    }

    public /* synthetic */ MediaRateLimitConfiguration(boolean z, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)), (i & 2) != 0 ? 120L : j, (i & 4) != 0 ? 30000L : j2);
    }
}
