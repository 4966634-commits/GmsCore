package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/MemoryOptimizationConfiguration;", "", "optimizeWatchFacePreviews", "", "optimizeTilePreviews", "optimizeNotificationAppIcons", "<init>", "(ZZZ)V", "getOptimizeWatchFacePreviews", "()Z", "getOptimizeTilePreviews", "getOptimizeNotificationAppIcons", "component1", "component2", "component3", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MemoryOptimizationConfiguration {

    /* renamed from: zza, reason: from toString */
    private final boolean optimizeWatchFacePreviews;

    /* renamed from: zzb, reason: from toString */
    private final boolean optimizeTilePreviews;

    /* renamed from: zzc, reason: from toString */
    private final boolean optimizeNotificationAppIcons;

    public MemoryOptimizationConfiguration() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ MemoryOptimizationConfiguration copy$default(MemoryOptimizationConfiguration memoryOptimizationConfiguration, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = memoryOptimizationConfiguration.optimizeWatchFacePreviews;
        }
        if ((i & 2) != 0) {
            z2 = memoryOptimizationConfiguration.optimizeTilePreviews;
        }
        if ((i & 4) != 0) {
            z3 = memoryOptimizationConfiguration.optimizeNotificationAppIcons;
        }
        return memoryOptimizationConfiguration.copy(z, z2, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getOptimizeWatchFacePreviews() {
        return this.optimizeWatchFacePreviews;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getOptimizeTilePreviews() {
        return this.optimizeTilePreviews;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getOptimizeNotificationAppIcons() {
        return this.optimizeNotificationAppIcons;
    }

    public final MemoryOptimizationConfiguration copy(boolean optimizeWatchFacePreviews, boolean optimizeTilePreviews, boolean optimizeNotificationAppIcons) {
        return new MemoryOptimizationConfiguration(optimizeWatchFacePreviews, optimizeTilePreviews, optimizeNotificationAppIcons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryOptimizationConfiguration)) {
            return false;
        }
        MemoryOptimizationConfiguration memoryOptimizationConfiguration = (MemoryOptimizationConfiguration) other;
        return this.optimizeWatchFacePreviews == memoryOptimizationConfiguration.optimizeWatchFacePreviews && this.optimizeTilePreviews == memoryOptimizationConfiguration.optimizeTilePreviews && this.optimizeNotificationAppIcons == memoryOptimizationConfiguration.optimizeNotificationAppIcons;
    }

    public final boolean getOptimizeNotificationAppIcons() {
        return this.optimizeNotificationAppIcons;
    }

    public final boolean getOptimizeTilePreviews() {
        return this.optimizeTilePreviews;
    }

    public final boolean getOptimizeWatchFacePreviews() {
        return this.optimizeWatchFacePreviews;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.optimizeWatchFacePreviews) * 31) + Boolean.hashCode(this.optimizeTilePreviews)) * 31) + Boolean.hashCode(this.optimizeNotificationAppIcons);
    }

    public String toString() {
        boolean z = this.optimizeWatchFacePreviews;
        int length = String.valueOf(z).length();
        boolean z2 = this.optimizeTilePreviews;
        int length2 = String.valueOf(z2).length();
        boolean z3 = this.optimizeNotificationAppIcons;
        StringBuilder sb = new StringBuilder(length + 81 + length2 + 31 + String.valueOf(z3).length() + 1);
        sb.append("MemoryOptimizationConfiguration(optimizeWatchFacePreviews=");
        sb.append(z);
        sb.append(", optimizeTilePreviews=");
        sb.append(z2);
        sb.append(", optimizeNotificationAppIcons=");
        sb.append(z3);
        sb.append(")");
        return sb.toString();
    }

    public MemoryOptimizationConfiguration(boolean z, boolean z2, boolean z3) {
        this.optimizeWatchFacePreviews = z;
        this.optimizeTilePreviews = z2;
        this.optimizeNotificationAppIcons = z3;
    }

    public /* synthetic */ MemoryOptimizationConfiguration(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)), z2 & ((i & 2) == 0), z3 & ((i & 4) == 0));
    }
}
