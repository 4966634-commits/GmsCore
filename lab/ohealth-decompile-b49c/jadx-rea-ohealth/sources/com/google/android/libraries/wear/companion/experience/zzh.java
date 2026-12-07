package com.google.android.libraries.wear.companion.experience;

import com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration;

/* loaded from: classes4.dex */
public final /* synthetic */ class zzh {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[ThemeConfiguration.values().length];
        try {
            iArr[ThemeConfiguration.LIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeConfiguration.DARK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ThemeConfiguration.SYSTEM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        zza = iArr;
    }
}
