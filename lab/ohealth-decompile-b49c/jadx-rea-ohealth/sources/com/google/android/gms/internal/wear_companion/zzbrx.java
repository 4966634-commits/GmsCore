package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzbrx {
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
        zza = iArr;
    }
}
