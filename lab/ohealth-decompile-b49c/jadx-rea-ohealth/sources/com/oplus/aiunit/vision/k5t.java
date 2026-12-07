package com.oplus.aiunit.vision;

import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class k5t extends g6t {
    public final Callable f;

    public /* synthetic */ k5t(Callable callable, byte[] bArr) {
        super(false, 1, 5, null, null, -1L, null);
        this.f = callable;
    }

    @Override // com.oplus.aiunit.vision.g6t
    public final String a() {
        try {
            return (String) this.f.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
