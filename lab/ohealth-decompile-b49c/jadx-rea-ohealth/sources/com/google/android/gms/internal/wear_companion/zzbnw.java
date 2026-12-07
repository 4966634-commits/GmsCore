package com.google.android.gms.internal.wear_companion;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbnw extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbnw(String str) {
        super("Pause was not yet called when resuming");
        Intrinsics.checkNotNullParameter("Pause was not yet called when resuming", NotificationCompat.CATEGORY_MESSAGE);
    }
}
