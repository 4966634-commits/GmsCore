package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class ef8 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements b<T> {
        public volatile T a;
        public final /* synthetic */ b b;

        public a(b bVar) {
            this.b = bVar;
        }

        @Override // com.oplus.aiunit.vision.ef8.b
        public T get() {
            if (this.a == null) {
                synchronized (this) {
                    try {
                        if (this.a == null) {
                            this.a = (T) pse.d(this.b.get());
                        }
                    } finally {
                    }
                }
            }
            return this.a;
        }
    }

    public interface b<T> {
        T get();
    }

    public static <T> b<T> a(b<T> bVar) {
        return new a(bVar);
    }
}
