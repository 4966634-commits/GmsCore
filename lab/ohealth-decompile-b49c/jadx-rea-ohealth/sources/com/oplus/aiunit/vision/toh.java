package com.oplus.aiunit.vision;

import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class toh {
    public int a;
    public ConcurrentLinkedQueue<r0b> b;
    public com.heytap.log.a c;
    public AtomicBoolean d = new AtomicBoolean(false);
    public AtomicInteger e = new AtomicInteger(0);
    public long f = 500;
    public long g = 0;

    public toh(com.heytap.log.a aVar) {
        this.a = 50000;
        this.b = null;
        this.c = null;
        if (aVar == null) {
            Log.e("SafeConLinkedQueue", "SafeConLinkedQueue init failure");
            return;
        }
        this.c = aVar;
        int iJ = aVar.l().j();
        aVar.h("SafeConLinkedQueue", "SafeConLinkedQueue init maxSize : " + iJ);
        if (iJ > this.a) {
            this.a = iJ;
        }
        if (this.b == null) {
            this.b = new ConcurrentLinkedQueue<>();
        }
    }

    public boolean a() {
        if (this.g + this.f <= System.currentTimeMillis()) {
            this.g = 0L;
            ConcurrentLinkedQueue<r0b> concurrentLinkedQueue = this.b;
            return concurrentLinkedQueue == null || this.c == null || concurrentLinkedQueue.size() < this.a;
        }
        com.heytap.log.a aVar = this.c;
        if (aVar != null) {
            aVar.h("SafeConLinkedQueue", "canWriteLog 限制业务日志输入 ... ... ");
        }
        return false;
    }

    public void b() {
        ConcurrentLinkedQueue<r0b> concurrentLinkedQueue = this.b;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
            this.e.set(0);
        }
    }

    public void c(r0b r0bVar) {
        if (this.b == null) {
            this.b = new ConcurrentLinkedQueue<>();
        }
        if (r0bVar == null || this.b == null) {
            return;
        }
        if (this.e.get() <= this.a) {
            this.d.set(false);
            this.b.offer(r0bVar);
            this.e.getAndIncrement();
            return;
        }
        if (!this.d.get()) {
            this.d.set(true);
            this.e.set(this.b.size());
        }
        com.heytap.log.a aVar = this.c;
        if (aVar != null) {
            aVar.j("SafeConLinkedQueue", "超出一级缓存容量..... size : " + this.a);
        }
        if (this.g == 0) {
            this.g = System.currentTimeMillis();
        }
    }

    public r0b d() {
        ConcurrentLinkedQueue<r0b> concurrentLinkedQueue = this.b;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        r0b r0bVarPoll = this.b.poll();
        this.e.getAndDecrement();
        return r0bVarPoll;
    }

    public int e() {
        if (this.b != null) {
            return this.e.get();
        }
        return 0;
    }

    public void f() {
        ConcurrentLinkedQueue<r0b> concurrentLinkedQueue = this.b;
        if (concurrentLinkedQueue != null) {
            this.e.set(concurrentLinkedQueue.size());
        }
    }
}
