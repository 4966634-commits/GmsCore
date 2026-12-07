package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.ScreenItemsSize;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzbrv {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[ScreenItemsSize.values().length];
        try {
            iArr[ScreenItemsSize.SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ScreenItemsSize.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ScreenItemsSize.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ScreenItemsSize.LARGE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
    }
}
