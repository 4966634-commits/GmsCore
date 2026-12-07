package com.oplus.aiunit.vision;

/* loaded from: classes8.dex */
public abstract class npc implements Runnable {
    public final String i;

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.i);
        try {
            a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
