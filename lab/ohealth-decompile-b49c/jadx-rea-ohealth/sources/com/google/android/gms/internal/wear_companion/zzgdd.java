package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.AppType;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzgdd {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.PHONE_PERSONAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppType.PHONE_WORK_PROFILE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AppType.WATCH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        zza = iArr;
    }
}
