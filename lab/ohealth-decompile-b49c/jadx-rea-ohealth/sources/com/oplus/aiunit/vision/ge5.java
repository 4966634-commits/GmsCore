package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class ge5<T> extends gre<T> {
    public final a<T> d;

    public interface a<T> {
        T get();
    }

    public ge5(a<T> aVar) {
        this(aVar, 16, Integer.MAX_VALUE);
    }

    @Override // com.oplus.aiunit.vision.gre
    public T d() {
        return this.d.get();
    }

    public ge5(a<T> aVar, int i, int i2) {
        super(i, i2);
        this.d = aVar;
    }
}
