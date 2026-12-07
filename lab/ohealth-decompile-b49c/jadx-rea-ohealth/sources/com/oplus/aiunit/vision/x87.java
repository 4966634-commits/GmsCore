package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class x87 {
    public final List<w87> a;
    public final int b;

    public x87(List<w87> list, int i) {
        this.a = new ArrayList(list);
        this.b = i;
    }

    public List<w87> a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public boolean c(List<w87> list) {
        return this.a.equals(list);
    }

    public boolean equals(Object obj) {
        if (obj instanceof x87) {
            return this.a.equals(((x87) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "{ " + this.a + " }";
    }
}
