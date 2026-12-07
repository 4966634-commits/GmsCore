package com.google.android.libraries.wear.companion.featurestates;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/google/android/libraries/wear/companion/featurestates/FeatureState;", "", "feature", "Lcom/google/android/libraries/wear/companion/featurestates/Feature;", "status", "Lcom/google/android/libraries/wear/companion/featurestates/Status;", "<init>", "(Lcom/google/android/libraries/wear/companion/featurestates/Feature;Lcom/google/android/libraries/wear/companion/featurestates/Status;)V", "getFeature", "()Lcom/google/android/libraries/wear/companion/featurestates/Feature;", "getStatus", "()Lcom/google/android/libraries/wear/companion/featurestates/Status;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.featurestates_featurestates"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FeatureState {

    /* renamed from: zza, reason: from toString */
    private final Feature feature;

    /* renamed from: zzb, reason: from toString */
    private final Status status;

    public FeatureState(Feature feature, Status status) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(status, "status");
        this.feature = feature;
        this.status = status;
    }

    public static /* synthetic */ FeatureState copy$default(FeatureState featureState, Feature feature, Status status, int i, Object obj) {
        if ((i & 1) != 0) {
            feature = featureState.feature;
        }
        if ((i & 2) != 0) {
            status = featureState.status;
        }
        return featureState.copy(feature, status);
    }

    /* renamed from: component1, reason: from getter */
    public final Feature getFeature() {
        return this.feature;
    }

    /* renamed from: component2, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    public final FeatureState copy(Feature feature, Status status) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(status, "status");
        return new FeatureState(feature, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureState)) {
            return false;
        }
        FeatureState featureState = (FeatureState) other;
        return this.feature == featureState.feature && this.status == featureState.status;
    }

    public final Feature getFeature() {
        return this.feature;
    }

    public final Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.feature.hashCode() * 31) + this.status.hashCode();
    }

    public String toString() {
        Feature feature = this.feature;
        int length = String.valueOf(feature).length();
        Status status = this.status;
        StringBuilder sb = new StringBuilder(length + 30 + String.valueOf(status).length() + 1);
        sb.append("FeatureState(feature=");
        sb.append(feature);
        sb.append(", status=");
        sb.append(status);
        sb.append(")");
        return sb.toString();
    }
}
