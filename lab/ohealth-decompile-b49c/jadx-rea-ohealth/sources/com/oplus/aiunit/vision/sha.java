package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class sha {
    public final Map<nka, com.bumptech.glide.load.engine.g<?>> a = new HashMap();
    public final Map<nka, com.bumptech.glide.load.engine.g<?>> b = new HashMap();

    public com.bumptech.glide.load.engine.g<?> a(nka nkaVar, boolean z) {
        return b(z).get(nkaVar);
    }

    public final Map<nka, com.bumptech.glide.load.engine.g<?>> b(boolean z) {
        return z ? this.b : this.a;
    }

    public void c(nka nkaVar, com.bumptech.glide.load.engine.g<?> gVar) {
        b(gVar.p()).put(nkaVar, gVar);
    }

    public void d(nka nkaVar, com.bumptech.glide.load.engine.g<?> gVar) {
        Map<nka, com.bumptech.glide.load.engine.g<?>> mapB = b(gVar.p());
        if (gVar.equals(mapB.get(nkaVar))) {
            mapB.remove(nkaVar);
        }
    }
}
