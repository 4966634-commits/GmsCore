package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public interface hjb<T> extends sji<T> {
    int consumerIndex();

    void drop();

    T peek();

    @Override // com.oplus.aiunit.vision.sji
    T poll();

    int producerIndex();
}
