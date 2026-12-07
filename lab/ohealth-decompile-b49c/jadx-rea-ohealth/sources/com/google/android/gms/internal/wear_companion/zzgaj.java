package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzgaj {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[NotificationFilteringModel.Filter.values().length];
        try {
            iArr[NotificationFilteringModel.Filter.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NotificationFilteringModel.Filter.RECENTLY_NOTIFIED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NotificationFilteringModel.Filter.FREQUENTLY_NOTIFIED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[NotificationFilteringModel.Filter.RECENTLY_INSTALLED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
    }
}
