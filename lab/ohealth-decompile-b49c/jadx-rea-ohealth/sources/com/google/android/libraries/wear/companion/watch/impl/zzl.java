package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.gms.internal.wear_companion.zzll;

/* loaded from: classes4.dex */
public final /* synthetic */ class zzl {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[zzll.values().length];
        try {
            iArr[zzll.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzll.FAILURE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzll.FAILURE_LOCKSCREEN_TOO_MANY_ATTEMPTS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        zza = iArr;
    }
}
