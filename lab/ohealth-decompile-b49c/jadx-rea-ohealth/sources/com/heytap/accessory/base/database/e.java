package com.heytap.accessory.base.database;

import java.util.List;

/* loaded from: classes3.dex */
public class e {
    public static volatile e b;
    public b a;

    public e(b bVar) {
        this.a = bVar;
    }

    public static e a(b bVar) {
        if (b == null) {
            synchronized (e.class) {
                try {
                    if (b == null) {
                        b = new e(bVar);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public List<d> a(long j) {
        return this.a.a(j);
    }

    public List<Long> a(List<d> list) {
        return this.a.a(list);
    }

    public int a(String str) {
        return this.a.a(str);
    }
}
