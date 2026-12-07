package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeki {
    public static final /* synthetic */ zzekf zza(StatusBarNotification statusBarNotification) {
        String packageName = statusBarNotification.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return new zzekf(packageName, statusBarNotification.getId(), statusBarNotification.getTag());
    }
}
