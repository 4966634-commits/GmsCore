package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public interface in0<T> {
    public static final in0<?> a = new in0() { // from class: com.oplus.aiunit.vision.hn0
        @Override // com.oplus.aiunit.vision.in0
        public final Object get(int i) {
            return in0.a(i);
        }
    };

    static /* synthetic */ Object a(int i) {
        return new Object[i];
    }

    static <T> in0<T[]> b() {
        return (in0<T[]>) a;
    }

    T get(int i);
}
