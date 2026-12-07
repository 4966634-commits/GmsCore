package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzgae {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[com.google.android.clockwork.api.common.settings.zzak.values().length];
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzak.BLOCKING_STATUS_UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzak.BLOCKING_STATUS_BLOCKED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzak.BLOCKING_STATUS_UNBLOCKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        zza = iArr;
    }
}
