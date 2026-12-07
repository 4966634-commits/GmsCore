package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.model.ConnectionType;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzhqi {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[ConnectionType.values().length];
        try {
            iArr[ConnectionType.TETHERED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ConnectionType.UNTETHERED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ConnectionType.RESTRICTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        zza = iArr;
    }
}
