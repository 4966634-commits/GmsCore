package com.oplus.aiunit.vision;

import com.heytap.health.daily.bean.ConsumptionCompareData;
import java.util.List;

/* loaded from: classes10.dex */
public class pen {
    public List<ConsumptionCompareData> a;
    public boolean b;
    public long c;

    public pen(List<ConsumptionCompareData> list, boolean z, long j) {
        this.a = list;
        this.b = z;
        this.c = j;
    }

    public long a() {
        return this.c;
    }

    public List<ConsumptionCompareData> b() {
        return this.a;
    }

    public boolean c() {
        return this.b;
    }
}
