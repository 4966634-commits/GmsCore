package com.oplus.aiunit.vision;

import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes12.dex */
public abstract class uim<T> {
    public static String e;
    public String b;
    public boolean c;
    public ThreadLocal<String> a = new ThreadLocal<>();
    public final ReentrantLock d = new ReentrantLock(true);

    public uim() {
        e = getClass().getName();
        this.c = true;
    }
}
