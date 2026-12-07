package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public class pc {
    public static volatile pc b;
    public final Executor a;

    public pc(Executor executor) {
        this.a = executor;
    }

    public static pc b() {
        if (b == null) {
            synchronized (pc.class) {
                try {
                    if (b == null) {
                        b = new pc();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public Executor a() {
        return this.a;
    }

    public pc() {
        this(Executors.newSingleThreadExecutor());
    }
}
