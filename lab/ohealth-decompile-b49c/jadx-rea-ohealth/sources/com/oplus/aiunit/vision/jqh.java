package com.oplus.aiunit.vision;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes12.dex */
public final class jqh {
    public static final boolean a = b(true, "rx3.purge-enabled", true, true, new a());

    public static final class a implements g98<String, String> {
        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(String str) {
            return System.getProperty(str);
        }
    }

    public static ScheduledExecutorService a(ThreadFactory threadFactory) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(a);
        return scheduledThreadPoolExecutor;
    }

    public static boolean b(boolean z, String str, boolean z2, boolean z3, g98<String, String> g98Var) {
        if (!z) {
            return z3;
        }
        try {
            String strApply = g98Var.apply(str);
            return strApply == null ? z2 : "true".equals(strApply);
        } catch (Throwable th) {
            u17.b(th);
            return z2;
        }
    }
}
