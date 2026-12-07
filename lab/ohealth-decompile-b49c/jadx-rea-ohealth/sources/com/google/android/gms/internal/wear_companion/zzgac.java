package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.AppType;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzgac {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;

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
        int[] iArr2 = new int[com.google.android.clockwork.api.common.settings.zzao.values().length];
        try {
            iArr2[com.google.android.clockwork.api.common.settings.zzao.TYPE_UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[com.google.android.clockwork.api.common.settings.zzao.TYPE_PHONE_PERSONAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[com.google.android.clockwork.api.common.settings.zzao.TYPE_PHONE_WORK_PROFILE.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[com.google.android.clockwork.api.common.settings.zzao.TYPE_WATCH.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        zzb = iArr2;
    }
}
