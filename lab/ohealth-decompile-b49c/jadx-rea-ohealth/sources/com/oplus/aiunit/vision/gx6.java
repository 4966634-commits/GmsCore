package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class gx6 {
    public final List<a<?>> a = new ArrayList();

    public static final class a<T> {
        public final Class<T> a;
        public final mw6<T> b;

        public a(@NonNull Class<T> cls, @NonNull mw6<T> mw6Var) {
            this.a = cls;
            this.b = mw6Var;
        }

        public boolean a(@NonNull Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(@NonNull Class<T> cls, @NonNull mw6<T> mw6Var) {
        this.a.add(new a<>(cls, mw6Var));
    }

    @Nullable
    public synchronized <T> mw6<T> b(@NonNull Class<T> cls) {
        for (a<?> aVar : this.a) {
            if (aVar.a(cls)) {
                return (mw6<T>) aVar.b;
            }
        }
        return null;
    }
}
