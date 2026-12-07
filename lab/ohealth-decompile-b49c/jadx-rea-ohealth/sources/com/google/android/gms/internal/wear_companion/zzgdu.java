package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzgdu {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[zzcc.values().length];
        try {
            iArr[zzcc.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzcc.FIXED_DENIED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzcc.FIXED_GRANTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zzcc.MUTABLE_DENIED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[zzcc.MUTABLE_GRANTED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        zza = iArr;
    }
}
