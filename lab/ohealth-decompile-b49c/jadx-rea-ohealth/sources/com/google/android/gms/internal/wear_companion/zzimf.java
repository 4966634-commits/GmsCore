package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.wificonnection.Security;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzimf {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;
    public static final /* synthetic */ int[] zzc;

    static {
        int[] iArr = new int[zzbbc.values().length];
        try {
            iArr[zzbbc.SECURITY_WEP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzbbc.SECURITY_PSK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzbbc.SECURITY_EAP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zzbbc.SECURITY_NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[zzbbc.SECURITY_OWE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[zzbbc.SECURITY_SAE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[zzbbc.SECURITY_UNKNOWN.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        zza = iArr;
        int[] iArr2 = new int[Security.values().length];
        try {
            iArr2[Security.WEP.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[Security.PSK.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[Security.EAP.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[Security.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[Security.OWE.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[Security.SAE.ordinal()] = 6;
        } catch (NoSuchFieldError unused13) {
        }
        zzb = iArr2;
        int[] iArr3 = new int[zzbax.values().length];
        try {
            iArr3[zzbax.SECURITY_WEP.ordinal()] = 1;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr3[zzbax.SECURITY_PSK.ordinal()] = 2;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr3[zzbax.SECURITY_EAP.ordinal()] = 3;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr3[zzbax.SECURITY_NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr3[zzbax.SECURITY_OWE.ordinal()] = 5;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr3[zzbax.SECURITY_SAE.ordinal()] = 6;
        } catch (NoSuchFieldError unused19) {
        }
        zzc = iArr3;
    }
}
