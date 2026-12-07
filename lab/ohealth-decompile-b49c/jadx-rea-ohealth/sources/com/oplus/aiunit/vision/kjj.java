package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToLongFunction;

/* loaded from: classes11.dex */
public class kjj {
    public final List<TimeStampedData> a;
    public final List<TimeStampedData> b;
    public final List<TimeStampedData> c;
    public float d;
    public float e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;

    public kjj(OsaResultBean osaResultBean, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.c = arrayList3;
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
        if (osaResultBean == null || osaResultBean.getSnoreResultBean() == null) {
            return;
        }
        List<SnoreDbBuff> snoreDbBuff = osaResultBean.getSnoreResultBean().getSnoreDbBuff();
        int snoreDbBuffLen = osaResultBean.getSnoreResultBean().getSnoreDbBuffLen();
        f2b.o("SnoreDbDayBean", " snoreDbBuffList = " + snoreDbBuff.size());
        f2b.o("SnoreDbDayBean", " snoreDbBuffLen = " + snoreDbBuffLen);
        float snoreMaxDb = 0.0f;
        int i = 0;
        for (int i2 = 0; i2 < snoreDbBuff.size(); i2++) {
            SnoreDbBuff snoreDbBuff2 = snoreDbBuff.get(i2);
            if (snoreDbBuff2.getSnoreMaxDb() > 0.0f && snoreDbBuff2.getUtcTimestamp() >= j && snoreDbBuff2.getUtcTimestamp() < j2) {
                TimeStampedData timeStampedData = new TimeStampedData();
                timeStampedData.setTimestamp(snoreDbBuff2.getUtcTimestamp());
                timeStampedData.setY(snoreDbBuff2.getSnoreMaxDb());
                this.a.add(timeStampedData);
                snoreMaxDb += snoreDbBuff2.getSnoreMaxDb();
                if (snoreDbBuff2.getSnoreMaxDb() > this.d) {
                    this.d = snoreDbBuff2.getSnoreMaxDb();
                }
                if (this.e == 0.0f || snoreDbBuff2.getSnoreMaxDb() < this.e) {
                    this.e = snoreDbBuff2.getSnoreMaxDb();
                }
                if (snoreDbBuff2.getSnoreMaxDb() > 60.0f) {
                    i++;
                }
            }
        }
        this.f = (int) (snoreMaxDb / this.a.size());
        List<TypicalFragmentBean> typicalFragmentBeanList = osaResultBean.getTypicalFragmentBeanList();
        Collections.sort(typicalFragmentBeanList, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.jjj
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((TypicalFragmentBean) obj).getSnoreBeginUnix();
            }
        }));
        for (int i3 = 0; i3 < typicalFragmentBeanList.size(); i3++) {
            TypicalFragmentBean typicalFragmentBean = typicalFragmentBeanList.get(i3);
            int mode = typicalFragmentBean.getMode();
            TimeStampedData timeStampedData2 = new TimeStampedData();
            timeStampedData2.setY(c());
            if (mode == 0 || mode == 1) {
                timeStampedData2.setTimestamp((typicalFragmentBean.getSpo2BeginTime() * 1000) + osaResultBean.getFirstSpo2Time());
                this.c.add(timeStampedData2);
            }
            if (mode != 0) {
                timeStampedData2.setTimestamp(typicalFragmentBean.getSnoreBeginUnix());
                this.b.add(timeStampedData2);
            }
        }
        this.g = (osaResultBean.getSnoreResultBean().getSnoreSumTimeMs() / 1000) / 60;
        this.h = osaResultBean.getSnoreResultBean().getSnoreSumNum();
        this.i = (int) osaResultBean.getSnoreResultBean().getSnoreMaxDb();
        int i4 = this.g;
        if (i4 <= 0) {
            this.j = 0;
        } else {
            this.j = i / i4;
        }
    }

    public long a() {
        if (bwa.a(this.a)) {
            return 0L;
        }
        return this.a.get(0).getTimestamp();
    }

    public long b() {
        if (bwa.a(this.a)) {
            return 0L;
        }
        return this.a.get(r2.size() - 1).getTimestamp();
    }

    public int c() {
        float f = this.d;
        if (f > 10.0f) {
            return (((int) (f / 10.0f)) + 1) * 10;
        }
        return 10;
    }

    public int d() {
        float f = this.e;
        if (f < 10.0f) {
            return 0;
        }
        return ((int) (f / 10.0f)) * 10;
    }

    public List<TimeStampedData> e() {
        f2b.o("SnoreDbDayBean", " snoreDbDataList:" + this.a.size());
        return this.a;
    }

    public int f() {
        return this.i;
    }

    public List<TimeStampedData> g() {
        return this.b;
    }

    public int h() {
        return this.h;
    }

    public int i() {
        return this.g;
    }

    public List<TimeStampedData> j() {
        return this.c;
    }
}
