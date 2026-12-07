package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public class txa {
    public static final com.bumptech.glide.load.engine.i<?, ?, ?> c = new com.bumptech.glide.load.engine.i<>(Object.class, Object.class, Object.class, Collections.singletonList(new com.bumptech.glide.load.engine.e(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new x0o(), null)), null);
    public final ArrayMap<bkc, com.bumptech.glide.load.engine.i<?, ?, ?>> a = new ArrayMap<>();
    public final AtomicReference<bkc> b = new AtomicReference<>();

    @Nullable
    public <Data, TResource, Transcode> com.bumptech.glide.load.engine.i<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        com.bumptech.glide.load.engine.i<Data, TResource, Transcode> iVar;
        bkc bkcVarB = b(cls, cls2, cls3);
        synchronized (this.a) {
            iVar = (com.bumptech.glide.load.engine.i) this.a.get(bkcVarB);
        }
        this.b.set(bkcVarB);
        return iVar;
    }

    public final bkc b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        bkc andSet = this.b.getAndSet(null);
        if (andSet == null) {
            andSet = new bkc();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public boolean c(@Nullable com.bumptech.glide.load.engine.i<?, ?, ?> iVar) {
        return c.equals(iVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable com.bumptech.glide.load.engine.i<?, ?, ?> iVar) {
        synchronized (this.a) {
            ArrayMap<bkc, com.bumptech.glide.load.engine.i<?, ?, ?>> arrayMap = this.a;
            bkc bkcVar = new bkc(cls, cls2, cls3);
            if (iVar == null) {
                iVar = c;
            }
            arrayMap.put(bkcVar, iVar);
        }
    }
}
