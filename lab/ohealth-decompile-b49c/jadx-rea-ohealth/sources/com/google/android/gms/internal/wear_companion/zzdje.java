package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.provisioning.ProvisioningMethod;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzdje {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[ProvisioningMethod.values().length];
        try {
            iArr[ProvisioningMethod.QR_CODE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ProvisioningMethod.FI.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ProvisioningMethod.ODSA.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ProvisioningMethod.DEFAULT_SMDP_SMDS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
    }
}
