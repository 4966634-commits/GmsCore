package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class aq0 implements m3b {
    public final AtomicLong a = new AtomicLong();

    @Override // com.oplus.aiunit.vision.m3b
    public void add(long j) {
        this.a.getAndAdd(j);
    }
}
