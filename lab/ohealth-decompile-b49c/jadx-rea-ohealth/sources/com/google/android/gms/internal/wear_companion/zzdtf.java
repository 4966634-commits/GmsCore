package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzdtf {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[com.google.android.clockwork.api.common.settings.zzbi.values().length];
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzbi.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzbi.WRONG_CREDENTIAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzbi.CANCELLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzbi.UNLOCKED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
    }
}
