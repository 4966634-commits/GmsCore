package com.google.android.libraries.wear.companion.wifi;

import com.google.android.gms.internal.wear_companion.zzbax;

/* loaded from: classes4.dex */
public final /* synthetic */ class zze {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[zzbax.values().length];
        try {
            iArr[zzbax.SECURITY_WEP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzbax.SECURITY_PSK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzbax.SECURITY_NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zzbax.SECURITY_OWE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[zzbax.SECURITY_SAE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        zza = iArr;
    }
}
