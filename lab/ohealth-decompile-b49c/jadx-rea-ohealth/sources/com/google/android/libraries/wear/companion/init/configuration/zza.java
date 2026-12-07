package com.google.android.libraries.wear.companion.init.configuration;

/* loaded from: classes4.dex */
public final /* synthetic */ class zza {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[ThemeConfiguration.values().length];
        try {
            iArr[ThemeConfiguration.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeConfiguration.LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ThemeConfiguration.SYSTEM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        zza = iArr;
    }
}
