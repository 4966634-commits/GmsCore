package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzdtb {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[com.google.android.clockwork.api.common.settings.zzbr.values().length];
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzbr.SCREEN_LOCK_CONFIGURED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzbr.SCREEN_LOCK_REMOVED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzbr.CANCELLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[com.google.android.clockwork.api.common.settings.zzbr.UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
    }
}
