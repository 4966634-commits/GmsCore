package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzhax {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;

    static {
        int[] iArr = new int[zzahz.values().length];
        try {
            iArr[zzahz.CLEAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzahz.STATUS_UNSPECIFIED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzahz.PIN_OR_PATTERN_NEEDED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zzahz.ACCOUNT_TRANSFER_NEEDED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
        int[] iArr2 = new int[zzaii.values().length];
        try {
            iArr2[zzaii.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[zzaii.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[zzaii.FAILED_ACCOUNT_NOT_MATCH.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        zzb = iArr2;
    }
}
