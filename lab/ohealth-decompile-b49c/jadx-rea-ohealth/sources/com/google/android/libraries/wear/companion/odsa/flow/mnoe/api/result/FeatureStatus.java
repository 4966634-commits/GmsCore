package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result;

/* loaded from: classes4.dex */
public enum FeatureStatus {
    SUPPORTED(1),
    NOT_SUPPORTED(0),
    UNKNOWN(-1);

    private int mValue;

    FeatureStatus(int i) {
        this.mValue = i;
    }

    public static FeatureStatus get(int i) {
        for (FeatureStatus featureStatus : values()) {
            if (featureStatus.getValue() == i) {
                return featureStatus;
            }
        }
        return UNKNOWN;
    }

    public int getValue() {
        return this.mValue;
    }
}
