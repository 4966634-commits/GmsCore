package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.JsonWriter$OutputType;

/* loaded from: classes9.dex */
public /* synthetic */ class bja {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[JsonWriter$OutputType.values().length];
        a = iArr;
        try {
            iArr[JsonWriter$OutputType.minimal.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[JsonWriter$OutputType.javascript.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
