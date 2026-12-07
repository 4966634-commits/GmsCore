package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class awg {
    public final Map a = new HashMap();

    public static class a {
        public final Class a;
        public final w2f b;

        public <RemoteT extends zvg> a(@NonNull Class<RemoteT> cls, @NonNull w2f<Object> w2fVar) {
            this.a = cls;
            this.b = w2fVar;
        }

        public final w2f a() {
            return this.b;
        }

        public final Class b() {
            return this.a;
        }
    }

    public awg(@NonNull Set<a> set) {
        for (a aVar : set) {
            this.a.put(aVar.b(), aVar.a());
        }
    }
}
