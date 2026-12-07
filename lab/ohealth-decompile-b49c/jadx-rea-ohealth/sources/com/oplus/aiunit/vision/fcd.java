package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes12.dex */
public final class fcd {
    public static final ok1<Object, Object> a = new a();

    public static final class a implements ok1<Object, Object> {
        @Override // com.oplus.aiunit.vision.ok1
        public boolean a(Object obj, Object obj2) {
            return Objects.equals(obj, obj2);
        }
    }

    public static <T> ok1<T, T> a() {
        return (ok1<T, T>) a;
    }

    public static int b(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }
}
