package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes12.dex */
public final /* synthetic */ class zp0 {
    public static /* synthetic */ boolean a(AtomicReferenceArray atomicReferenceArray, int i, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i, obj, obj2)) {
            if (atomicReferenceArray.get(i) != obj) {
                return false;
            }
        }
        return true;
    }
}
