package com.oplus.aiunit.vision;

import java.util.IdentityHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class fr0 {
    public static final IdentityHashMap<c<?>, Object> b;
    public static final fr0 c;
    public final IdentityHashMap<c<?>, Object> a;

    public static final class b {
        public fr0 a;
        public IdentityHashMap<c<?>, Object> b;

        public fr0 a() {
            if (this.b != null) {
                for (Map.Entry entry : this.a.a.entrySet()) {
                    if (!this.b.containsKey(entry.getKey())) {
                        this.b.put((c) entry.getKey(), entry.getValue());
                    }
                }
                this.a = new fr0(this.b);
                this.b = null;
            }
            return this.a;
        }

        public final IdentityHashMap<c<?>, Object> b(int i) {
            if (this.b == null) {
                this.b = new IdentityHashMap<>(i);
            }
            return this.b;
        }

        public <T> b c(c<T> cVar) {
            if (this.a.a.containsKey(cVar)) {
                IdentityHashMap identityHashMap = new IdentityHashMap(this.a.a);
                identityHashMap.remove(cVar);
                this.a = new fr0(identityHashMap);
            }
            IdentityHashMap<c<?>, Object> identityHashMap2 = this.b;
            if (identityHashMap2 != null) {
                identityHashMap2.remove(cVar);
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <T> b d(c<T> cVar, T t) {
            b(1).put(cVar, t);
            return this;
        }

        public b(fr0 fr0Var) {
            this.a = fr0Var;
        }
    }

    public static final class c<T> {
        public final String a;

        public c(String str) {
            this.a = str;
        }

        public static <T> c<T> a(String str) {
            return new c<>(str);
        }

        public String toString() {
            return this.a;
        }
    }

    static {
        IdentityHashMap<c<?>, Object> identityHashMap = new IdentityHashMap<>();
        b = identityHashMap;
        c = new fr0(identityHashMap);
    }

    public static b c() {
        return new b();
    }

    public <T> T b(c<T> cVar) {
        return (T) this.a.get(cVar);
    }

    public b d() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fr0.class != obj.getClass()) {
            return false;
        }
        fr0 fr0Var = (fr0) obj;
        if (this.a.size() != fr0Var.a.size()) {
            return false;
        }
        for (Map.Entry<c<?>, Object> entry : this.a.entrySet()) {
            if (!fr0Var.a.containsKey(entry.getKey()) || !jcd.a(entry.getValue(), fr0Var.a.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iB = 0;
        for (Map.Entry<c<?>, Object> entry : this.a.entrySet()) {
            iB += jcd.b(entry.getKey(), entry.getValue());
        }
        return iB;
    }

    public String toString() {
        return this.a.toString();
    }

    public fr0(IdentityHashMap<c<?>, Object> identityHashMap) {
        this.a = identityHashMap;
    }
}
