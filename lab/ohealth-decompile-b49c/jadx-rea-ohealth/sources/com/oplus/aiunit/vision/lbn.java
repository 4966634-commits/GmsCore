package com.oplus.aiunit.vision;

import java.lang.Thread;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public final class lbn {
    public String a = null;
    public Boolean b = null;
    public Integer c = null;
    public Thread.UncaughtExceptionHandler d = null;
    public ThreadFactory e = null;

    public class a implements ThreadFactory {
        public final /* synthetic */ ThreadFactory i;
        public final /* synthetic */ String j;
        public final /* synthetic */ AtomicLong k;
        public final /* synthetic */ Boolean l;
        public final /* synthetic */ Integer m;
        public final /* synthetic */ Thread.UncaughtExceptionHandler n;

        public a(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool, Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.i = threadFactory;
            this.j = str;
            this.k = atomicLong;
            this.l = bool;
            this.m = num;
            this.n = uncaughtExceptionHandler;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.i.newThread(runnable);
            Objects.requireNonNull(threadNewThread);
            String str = this.j;
            if (str != null) {
                AtomicLong atomicLong = this.k;
                Objects.requireNonNull(atomicLong);
                threadNewThread.setName(lbn.d(str, Long.valueOf(atomicLong.getAndIncrement())));
            }
            Boolean bool = this.l;
            if (bool != null) {
                threadNewThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.m;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.n;
            if (uncaughtExceptionHandler != null) {
                threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return threadNewThread;
        }
    }

    public static ThreadFactory c(lbn lbnVar) {
        String str = lbnVar.a;
        Boolean bool = lbnVar.b;
        Integer num = lbnVar.c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = lbnVar.d;
        ThreadFactory threadFactoryDefaultThreadFactory = lbnVar.e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        return new a(threadFactoryDefaultThreadFactory, str, str != null ? new AtomicLong(0L) : null, bool, num, uncaughtExceptionHandler);
    }

    public static String d(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    public ThreadFactory b() {
        return c(this);
    }

    public lbn e(boolean z) {
        this.b = Boolean.valueOf(z);
        return this;
    }

    public lbn f(String str) {
        d(str, 0);
        this.a = str;
        return this;
    }
}
