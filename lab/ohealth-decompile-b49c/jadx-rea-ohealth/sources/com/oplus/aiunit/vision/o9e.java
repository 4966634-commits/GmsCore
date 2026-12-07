package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.k9e;

/* loaded from: classes9.dex */
public abstract class o9e<D, T extends k9e<D>> extends n9e {
    public T s;

    public abstract boolean m(k9e<?> k9eVar);

    /* JADX WARN: Multi-variable type inference failed */
    public boolean n(k9e<?> k9eVar) {
        if (!m(k9eVar)) {
            return false;
        }
        this.s = k9eVar;
        return true;
    }
}
