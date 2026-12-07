package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result;

/* loaded from: classes4.dex */
public enum Result {
    SUCCESS(1),
    GENERAL_ERROR(100),
    INVALID_OPERATION(101),
    INVALID_PARAMETER(102),
    UNKNOWN(-1);

    private int mValue;

    Result(int i) {
        this.mValue = i;
    }

    public static Result get(int i) {
        for (Result result : values()) {
            if (result.getValue() == i) {
                return result;
            }
        }
        return UNKNOWN;
    }

    public int getValue() {
        return this.mValue;
    }
}
