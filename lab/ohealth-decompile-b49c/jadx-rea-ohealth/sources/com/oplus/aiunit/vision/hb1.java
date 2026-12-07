package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hre;
import java.util.Queue;

/* loaded from: classes9.dex */
public abstract class hb1<T extends hre> {
    public final Queue<T> a = e9o.g(20);

    public abstract T a();

    public T b() {
        T tPoll = this.a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t) {
        if (this.a.size() < 20) {
            this.a.offer(t);
        }
    }
}
