package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.queue.SpscArrayQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class d6f {
    public static <T> sji<T> a(int i) {
        return i < 0 ? new c4l(-i) : new SpscArrayQueue(i);
    }

    public static boolean b(py1 py1Var) {
        try {
            return py1Var.getAsBoolean();
        } catch (Throwable th) {
            u17.b(th);
            return true;
        }
    }

    public static <T> void c(itl<? super T> itlVar, Queue<T> queue, AtomicLong atomicLong, py1 py1Var) {
        long j;
        long j2;
        if (queue.isEmpty()) {
            itlVar.onComplete();
            return;
        }
        if (d(atomicLong.get(), itlVar, queue, atomicLong, py1Var)) {
            return;
        }
        do {
            j = atomicLong.get();
            if ((j & Long.MIN_VALUE) != 0) {
                return;
            } else {
                j2 = j | Long.MIN_VALUE;
            }
        } while (!atomicLong.compareAndSet(j, j2));
        if (j != 0) {
            d(j2, itlVar, queue, atomicLong, py1Var);
        }
    }

    public static <T> boolean d(long j, itl<? super T> itlVar, Queue<T> queue, AtomicLong atomicLong, py1 py1Var) {
        long j2 = j & Long.MIN_VALUE;
        while (true) {
            if (j2 != j) {
                if (b(py1Var)) {
                    return true;
                }
                T tPoll = queue.poll();
                if (tPoll == null) {
                    itlVar.onComplete();
                    return true;
                }
                itlVar.onNext(tPoll);
                j2++;
            } else {
                if (b(py1Var)) {
                    return true;
                }
                if (queue.isEmpty()) {
                    itlVar.onComplete();
                    return true;
                }
                j = atomicLong.get();
                if (j == j2) {
                    long jAddAndGet = atomicLong.addAndGet(-(j2 & Long.MAX_VALUE));
                    if ((Long.MAX_VALUE & jAddAndGet) == 0) {
                        return false;
                    }
                    j2 = jAddAndGet & Long.MIN_VALUE;
                    j = jAddAndGet;
                } else {
                    continue;
                }
            }
        }
    }

    public static <T> boolean e(long j, itl<? super T> itlVar, Queue<T> queue, AtomicLong atomicLong, py1 py1Var) {
        long j2;
        do {
            j2 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j2, b01.c(Long.MAX_VALUE & j2, j) | (j2 & Long.MIN_VALUE)));
        if (j2 != Long.MIN_VALUE) {
            return false;
        }
        d(j | Long.MIN_VALUE, itlVar, queue, atomicLong, py1Var);
        return true;
    }

    public static void f(ktl ktlVar, int i) {
        ktlVar.request(i < 0 ? Long.MAX_VALUE : i);
    }
}
