package com.oplus.aiunit.vision;

import androidx.annotation.Size;
import com.oplus.aiunit.vision.hw8;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes8.dex */
public class iw8 {

    public static class a extends hw8.a {
        public final String j;
        public final String k;
        public final boolean l;

        public a(String str, String str2, ExecutorService executorService, boolean z) {
            super(executorService);
            this.j = str2;
            this.k = lmm.c(str, str2);
            this.l = z;
        }

        @Override // com.oplus.aiunit.vision.hw8.a, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            super.execute(new nz8(this.k, runnable));
        }

        @Override // com.oplus.aiunit.vision.hw8.a, java.util.concurrent.ExecutorService
        public void shutdown() {
            if (this.l) {
                super.shutdown();
            } else {
                f2b.o(this.j, "call shutdown(), ignore!!");
            }
        }

        @Override // com.oplus.aiunit.vision.hw8.a, java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            if (this.l) {
                return super.shutdownNow();
            }
            f2b.o(this.j, " call shutdown(), ignore!!");
            return null;
        }
    }

    public static ExecutorService a(@Size(max = 12) String str) {
        return new a("EC", str, hw8.a(), false);
    }

    public static ExecutorService b(@Size(max = 12) String str) {
        return new a("EF", str, hw8.b(), false);
    }

    public static Executor c(@Size(max = 12) String str, int i) {
        return new a("EF", str, hw8.d(i), true);
    }

    public static ExecutorService d(@Size(max = 12) String str) {
        return new a("ES", str, hw8.e(), true);
    }

    public static ExecutorService e(@Size(max = 12) String str) {
        return new a("ES", str, hw8.f(), true);
    }

    public static ScheduledExecutorService f() {
        return Executors.newSingleThreadScheduledExecutor(new l09("SS"));
    }
}
