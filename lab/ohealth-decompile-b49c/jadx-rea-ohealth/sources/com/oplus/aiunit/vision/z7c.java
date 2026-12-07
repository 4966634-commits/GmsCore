package com.oplus.aiunit.vision;

import com.heytap.weather.vo.MethodVO;

/* loaded from: classes7.dex */
public class z7c {
    public static final z7c d = new z7c();
    public MethodVO a = null;
    public final long b = 604800000;
    public long c = System.currentTimeMillis();

    public static z7c c() {
        return d;
    }

    public long a() {
        return 604800000L;
    }

    public long b() {
        return this.c;
    }

    public MethodVO d() {
        return this.a;
    }

    public Boolean e() {
        return System.currentTimeMillis() - this.c > 604800000 ? Boolean.TRUE : Boolean.FALSE;
    }

    public Boolean f() {
        return this.a == null ? Boolean.TRUE : Boolean.FALSE;
    }

    public void g(long j) {
        this.c = j;
    }

    public void h(MethodVO methodVO) {
        this.a = methodVO;
    }
}
