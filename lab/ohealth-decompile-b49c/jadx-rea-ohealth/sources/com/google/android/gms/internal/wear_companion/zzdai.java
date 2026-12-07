package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzdai {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[SuccessOrFailure.values().length];
        try {
            iArr[SuccessOrFailure.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SuccessOrFailure.FAILURE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
    }
}
