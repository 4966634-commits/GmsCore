package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public final class sc0 {
    public static final AtomicBoolean a = new AtomicBoolean();

    public static void a(Application application) {
        b(application);
    }

    public static void b(Context context) {
        c(context, "org/threeten/bp/TZDB.dat");
    }

    public static void c(Context context, String str) {
        if (a.getAndSet(true)) {
            return;
        }
        z1q.c(new ep0(context, str));
    }
}
