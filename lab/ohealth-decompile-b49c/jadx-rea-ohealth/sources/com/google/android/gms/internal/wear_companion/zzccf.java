package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.jse;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzccf {
    private zzccf() {
        throw null;
    }

    private final void zzb(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    public final zzccg zza(Date now, int i) {
        Intrinsics.checkNotNullParameter(now, "now");
        jse.d(true);
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        calendar.setTime(now);
        calendar.add(5, 2);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        calendar.setTime(now);
        zzb(calendar);
        Date time2 = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
        calendar.setTime(time);
        zzb(calendar);
        calendar.add(5, 1);
        calendar.add(14, -1);
        Date time3 = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time3, "getTime(...)");
        return new zzccg(time2, time3, null);
    }

    public /* synthetic */ zzccf(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
