package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.lockscreen.LockScreenType;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzdtt {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;

    static {
        int[] iArr = new int[LockScreenType.values().length];
        try {
            iArr[LockScreenType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LockScreenType.PIN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LockScreenType.GESTURE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        zza = iArr;
        int[] iArr2 = new int[com.google.android.clockwork.api.common.settings.zzaa.values().length];
        try {
            iArr2[com.google.android.clockwork.api.common.settings.zzaa.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[com.google.android.clockwork.api.common.settings.zzaa.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[com.google.android.clockwork.api.common.settings.zzaa.PIN.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[com.google.android.clockwork.api.common.settings.zzaa.GESTURE.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        zzb = iArr2;
    }
}
