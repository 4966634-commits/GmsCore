package com.oplus.aiunit.vision;

import com.heytap.health.base.oplus.RegionUtils;

/* loaded from: classes10.dex */
public class b27 {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RegionUtils.AccountRegion.values().length];
            a = iArr;
            try {
                iArr[RegionUtils.AccountRegion.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RegionUtils.AccountRegion.EU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RegionUtils.AccountRegion.US.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static <T> T a(Class<T> cls) {
        f2b.o("ExchangeKeyRetrofitHelper", "getCommApi class = " + cls + " process=" + c0f.a());
        return (T) b().g().c(cls);
    }

    public static td1 b() {
        RegionUtils.AccountRegion accountRegionB = nl0.b(v9k.a());
        int i = a.a[accountRegionB.ordinal()];
        td1 j8iVar = i != 1 ? i != 2 ? i != 3 ? new j8i() : new r4o() : new pz6() : new r5a();
        f2b.c("ExchangeKeyRetrofitHelper", "retrofitProducer | baseRetrofitProducer=" + j8iVar + " region=" + accountRegionB);
        return j8iVar;
    }
}
