package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzcux {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[ConnectionParams.DataItemFilter.FilterType.values().length];
        try {
            iArr[ConnectionParams.DataItemFilter.FilterType.FILTER_LITERAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ConnectionParams.DataItemFilter.FilterType.FILTER_PREFIX.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
    }
}
