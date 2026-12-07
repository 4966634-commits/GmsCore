package com.google.common.util.concurrent;

import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.z48;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public abstract class e<V> extends z48<V> implements dwa<V> {

    public static abstract class a<V> extends e<V> {
        public final dwa<V> i;

        public a(dwa<V> dwaVar) {
            this.i = (dwa) jse.s(dwaVar);
        }

        @Override // com.oplus.aiunit.vision.j58
        /* renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final dwa<V> delegate() {
            return this.i;
        }
    }

    @Override // com.oplus.aiunit.vision.dwa
    public void addListener(Runnable runnable, Executor executor) {
        a().addListener(runnable, executor);
    }

    /* renamed from: c */
    public abstract dwa<? extends V> a();
}
