package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.Priority;

/* loaded from: classes9.dex */
public final class j48 {
    @SuppressLint({"DiscouragedApi"})
    @WorkerThread
    public static void a(bun<?> bunVar, Priority priority) {
        if (!(bunVar instanceof iun)) {
            x2b.f("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", bunVar);
        } else {
            run.c().e().l(((iun) bunVar).d().f(priority), 1);
        }
    }
}
