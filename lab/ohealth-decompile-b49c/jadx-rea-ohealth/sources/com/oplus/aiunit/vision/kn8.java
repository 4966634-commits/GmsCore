package com.oplus.aiunit.vision;

/* loaded from: classes8.dex */
public abstract class kn8 implements Runnable {
    public abstract void a(Exception exc);

    public abstract void b() throws Exception;

    @Override // java.lang.Runnable
    public void run() {
        try {
            b();
        } catch (Exception e) {
            a(e);
        }
    }
}
