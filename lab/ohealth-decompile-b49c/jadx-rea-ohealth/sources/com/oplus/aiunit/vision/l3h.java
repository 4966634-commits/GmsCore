package com.oplus.aiunit.vision;

import com.heytap.health.base.oplus.RegionUtils;

/* loaded from: classes10.dex */
public class l3h {
    public static volatile td1 a;
    public static volatile td1 b;
    public static volatile td1 c;
    public static volatile td1 d;
    public static volatile td1 e;
    public static volatile td1 f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RegionUtils.AccountRegion.values().length];
            a = iArr;
            try {
                iArr[RegionUtils.AccountRegion.VN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RegionUtils.AccountRegion.SG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RegionUtils.AccountRegion.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RegionUtils.AccountRegion.EU.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RegionUtils.AccountRegion.US.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static td1 a() {
        if (f == null) {
            synchronized (l3h.class) {
                try {
                    if (f == null) {
                        f = new dz();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public static td1 b() {
        if (b == null) {
            synchronized (l3h.class) {
                try {
                    if (b == null) {
                        b = new qz6();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static td1 c() {
        if (c == null) {
            synchronized (l3h.class) {
                try {
                    if (c == null) {
                        c = new jo.c();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static td1 d() {
        return new ptc();
    }

    public static td1 e() {
        return new ntc();
    }

    public static td1 f() {
        return new prd();
    }

    public static td1 g() {
        if (e == null) {
            synchronized (l3h.class) {
                try {
                    if (e == null) {
                        e = new jo.d();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public static td1 h() {
        RegionUtils.AccountRegion accountRegionB = nl0.b(v9k.a());
        int i = a.a[accountRegionB.ordinal()];
        td1 td1VarJ = (i == 1 || i == 2) ? j() : i != 3 ? i != 4 ? i != 5 ? g() : l() : b() : c();
        f2b.c("RetrofitProducerFactory", "retrofitProducer | baseRetrofitProducer=" + td1VarJ + " region=" + accountRegionB);
        return td1VarJ;
    }

    public static td1 i() {
        return j();
    }

    public static td1 j() {
        if (a == null) {
            synchronized (l3h.class) {
                try {
                    if (a == null) {
                        a = new jo.f();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public static td1 k() {
        return new ngl();
    }

    public static td1 l() {
        if (d == null) {
            synchronized (l3h.class) {
                try {
                    if (d == null) {
                        d = new jo.g();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public static td1 m() {
        return new sl.e();
    }
}
