package com.oplus.aiunit.vision;

import com.heytap.health.base.oplus.RegionUtils;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Interceptor;

/* loaded from: classes10.dex */
public class prd extends td1 {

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

    @Override // com.oplus.aiunit.vision.td1
    public String b() {
        RegionUtils.AccountRegion accountRegionB = nl0.b(v9k.a());
        int i = a.a[accountRegionB.ordinal()];
        String str = i != 1 ? i != 2 ? i != 3 ? "https://ifota-term.coloros.com/post/" : "https://ifota-term-us.allawnos.com/post/" : "https://ifota-term-eu.coloros.com/post/" : "https://ifota-term-in.coloros.com/post/";
        f2b.c("OppoOtaConstant", "getApiHost | region=" + accountRegionB + " host=" + str);
        return str;
    }

    @Override // com.oplus.aiunit.vision.td1
    public List<Interceptor> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new brc());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.td1
    public boolean k() {
        return false;
    }
}
