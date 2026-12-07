package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class p0h {
    public final List<a<?>> a = new ArrayList();

    public static final class a<T> {
        public final Class<T> a;
        public final o0h<T> b;

        public a(@NonNull Class<T> cls, @NonNull o0h<T> o0hVar) {
            this.a = cls;
            this.b = o0hVar;
        }

        public boolean a(@NonNull Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(@NonNull Class<Z> cls, @NonNull o0h<Z> o0hVar) {
        this.a.add(new a<>(cls, o0hVar));
    }

    @Nullable
    public synchronized <Z> o0h<Z> b(@NonNull Class<Z> cls) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            a<?> aVar = this.a.get(i);
            if (aVar.a(cls)) {
                return (o0h<Z>) aVar.b;
            }
        }
        return null;
    }
}
