package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result;

/* loaded from: classes4.dex */
public enum CompanionAppEligibility {
    DISABLED(0),
    ENABLED(1),
    UNKNOWN(-1);

    private int mValue;

    CompanionAppEligibility(int i) {
        this.mValue = i;
    }

    public static CompanionAppEligibility get(int i) {
        for (CompanionAppEligibility companionAppEligibility : values()) {
            if (companionAppEligibility.getValue() == i) {
                return companionAppEligibility;
            }
        }
        return UNKNOWN;
    }

    public int getValue() {
        return this.mValue;
    }
}
