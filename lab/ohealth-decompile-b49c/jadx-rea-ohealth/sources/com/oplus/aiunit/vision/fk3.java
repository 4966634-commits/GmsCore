package com.oplus.aiunit.vision;

import java.util.Comparator;

/* loaded from: classes4.dex */
public abstract class fk3 {
    public static final fk3 a = new a();
    public static final fk3 b = new b(-1);
    public static final fk3 c = new b(1);

    public class a extends fk3 {
        public a() {
            super(null);
        }

        @Override // com.oplus.aiunit.vision.fk3
        public fk3 d(int i, int i2) {
            return l(Integer.compare(i, i2));
        }

        @Override // com.oplus.aiunit.vision.fk3
        public fk3 e(long j, long j2) {
            return l(Long.compare(j, j2));
        }

        @Override // com.oplus.aiunit.vision.fk3
        public fk3 f(Comparable<?> comparable, Comparable<?> comparable2) {
            return l(comparable.compareTo(comparable2));
        }

        @Override // com.oplus.aiunit.vision.fk3
        public <T> fk3 g(T t, T t2, Comparator<T> comparator) {
            return l(comparator.compare(t, t2));
        }

        @Override // com.oplus.aiunit.vision.fk3
        public fk3 h(boolean z, boolean z2) {
            return l(Boolean.compare(z, z2));
        }

        @Override // com.oplus.aiunit.vision.fk3
        public fk3 i(boolean z, boolean z2) {
            return l(Boolean.compare(z2, z));
        }

        @Override // com.oplus.aiunit.vision.fk3
        public int j() {
            return 0;
        }

        public fk3 l(int i) {
            return i < 0 ? fk3.b : i > 0 ? fk3.c : fk3.a;
        }
    }

    public static final class b extends fk3 {
        public final int d;

        public b(int i) {
            super(null);
            this.d = i;
        }

        @Override // com.oplus.aiunit.vision.fk3
        public fk3 d(int i, int i2) {
            return this;
        }

        @Override // com.oplus.aiunit.vision.fk3
        public fk3 e(long j, long j2) {
            return this;
        }

        @Override // com.oplus.aiunit.vision.fk3
        public fk3 f(Comparable<?> comparable, Comparable<?> comparable2) {
            return this;
        }

        @Override // com.oplus.aiunit.vision.fk3
        public <T> fk3 g(T t, T t2, Comparator<T> comparator) {
            return this;
        }

        @Override // com.oplus.aiunit.vision.fk3
        public fk3 h(boolean z, boolean z2) {
            return this;
        }

        @Override // com.oplus.aiunit.vision.fk3
        public fk3 i(boolean z, boolean z2) {
            return this;
        }

        @Override // com.oplus.aiunit.vision.fk3
        public int j() {
            return this.d;
        }
    }

    public /* synthetic */ fk3(a aVar) {
        this();
    }

    public static fk3 k() {
        return a;
    }

    public abstract fk3 d(int i, int i2);

    public abstract fk3 e(long j, long j2);

    public abstract fk3 f(Comparable<?> comparable, Comparable<?> comparable2);

    public abstract <T> fk3 g(T t, T t2, Comparator<T> comparator);

    public abstract fk3 h(boolean z, boolean z2);

    public abstract fk3 i(boolean z, boolean z2);

    public abstract int j();

    public fk3() {
    }
}
