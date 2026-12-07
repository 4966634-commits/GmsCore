package com.heytap.health.daily.viewmodel;

import android.annotation.SuppressLint;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.viewmodel.ConsumptionHistoryViewModel;
import com.oplus.aiunit.vision.ConsumptionDayBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.b14;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.j14;
import com.oplus.aiunit.vision.kx9;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.pen;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes10.dex */
public class ConsumptionHistoryViewModel extends ViewModel {
    public final j14 n = new j14();
    public final MutableLiveData<List<TimeStampedData>> i = new MutableLiveData<>();
    public final MutableLiveData<List<SportDataStat>> j = new MutableLiveData<>();
    public final MutableLiveData<pen> k = new MutableLiveData<>();
    public final MutableLiveData<List<SportDataStat>> l = new MutableLiveData<>();
    public final OLiveData<ConsumptionDayBean> m = new OLiveData<>();

    public class a implements kx9 {
        public final /* synthetic */ int a;
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;

        public a(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        @Override // com.oplus.aiunit.vision.kx9
        @SuppressLint({"CheckResult"})
        public void a(final List<ConsumptionCompareData> list) {
            final int i = this.a;
            final long j = this.b;
            final long j2 = this.c;
            ocd ocdVarH0 = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.m14
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.d(list, i, j, j2, addVar);
                }
            }).D0(mqh.f()).h0(oc0.b());
            final MutableLiveData mutableLiveData = ConsumptionHistoryViewModel.this.k;
            Objects.requireNonNull(mutableLiveData);
            ocdVarH0.b(new a04() { // from class: com.oplus.aiunit.vision.n14
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    mutableLiveData.setValue((pen) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.o14
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    f2b.o("ConsumptionHistoryViewModel", "throwable1 : " + ((Throwable) obj).getMessage());
                }
            });
        }

        public final /* synthetic */ void d(List list, int i, long j, long j2, add addVar) throws Throwable {
            int i2;
            boolean z;
            int i3;
            long j3;
            long epochMilli;
            ArrayList arrayList = new ArrayList();
            if (list.size() > 0) {
                arrayList.addAll(list);
                z = false;
                long timestamp = ((ConsumptionCompareData) arrayList.get(0)).getTimestamp();
                if (i == 1) {
                    epochMilli = timestamp < j ? LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with((TemporalAdjuster) DayOfWeek.MONDAY).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() : j;
                    f2b.o("ConsumptionHistoryViewModel", "week fill data startTime:" + i55.a(epochMilli, "yyyy-MM-dd HH:mm:ss"));
                } else if (i == 2) {
                    epochMilli = timestamp < j ? LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() : j;
                    f2b.o("ConsumptionHistoryViewModel", "month fill data startTime:" + i55.a(epochMilli, "yyyy-MM-dd HH:mm:ss"));
                } else {
                    epochMilli = timestamp < j ? LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).with(TemporalAdjusters.firstDayOfYear()).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() : j;
                    f2b.o("ConsumptionHistoryViewModel", "year fill data startTime:" + i55.a(epochMilli, "yyyy-MM-dd HH:mm:ss"));
                }
                i2 = 2;
                i3 = 1;
                j3 = epochMilli;
            } else {
                ConsumptionCompareData consumptionCompareData = new ConsumptionCompareData();
                consumptionCompareData.setY(0.0f);
                consumptionCompareData.setTimestamp(j2);
                arrayList.add(consumptionCompareData);
                i2 = 2;
                z = true;
                i3 = 1;
                j3 = j;
            }
            if (i == 3) {
                i3 = i2;
            }
            addVar.onNext(new pen(ConsumptionHistoryViewModel.this.w(j3, j2, arrayList, i3), z, j3));
            addVar.onComplete();
        }
    }

    public static /* synthetic */ ConsumptionDayBean n(List list, List list2) {
        f2b.o("ConsumptionHistoryViewModel", "fetchDayData size:" + list.size() + "/" + list2.size());
        return new ConsumptionDayBean(list, list2);
    }

    @SuppressLint({"CheckResult"})
    public void p(long j, long j2) {
        ocd ocdVarW0 = ocd.W0(this.n.r(j, j2, -1, 0), this.n.t(j, j2, -2), new mk1() { // from class: com.oplus.aiunit.vision.k14
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return ConsumptionHistoryViewModel.n((List) obj, (List) obj2);
            }
        });
        final OLiveData<ConsumptionDayBean> oLiveData = this.m;
        Objects.requireNonNull(oLiveData);
        ocdVarW0.d(new a04() { // from class: com.oplus.aiunit.vision.l14
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                oLiveData.postValue((ConsumptionDayBean) obj);
            }
        });
    }

    public OLiveData<ConsumptionDayBean> r() {
        return this.m;
    }

    public MutableLiveData<List<TimeStampedData>> s(long j, long j2) {
        this.n.s(this.i, j, j2, -1, 0);
        return this.i;
    }

    public MutableLiveData<List<SportDataStat>> t(long j, long j2, int i) {
        ocd<List<SportDataStat>> ocdVarT = this.n.t(j, j2, i);
        MutableLiveData<List<SportDataStat>> mutableLiveData = this.j;
        Objects.requireNonNull(mutableLiveData);
        ocdVarT.E(new b14(mutableLiveData)).c();
        return this.j;
    }

    public MutableLiveData<pen> u(int i, long j, long j2, long j3, int i2) {
        this.n.u(i, j, j2, new a(i2, j3, j2));
        return this.k;
    }

    public MutableLiveData<List<SportDataStat>> v(int i, long j, long j2) {
        this.n.v(i, this.l, j, j2);
        return this.l;
    }

    public List<ConsumptionCompareData> w(long j, long j2, List<ConsumptionCompareData> list, int i) {
        f2b.o("ConsumptionHistoryViewModel", "startTime" + i55.a(j, "yyyy-MM-dd HH:mm:ss"));
        if (list == null || list.isEmpty()) {
            return list;
        }
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault());
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        int totalMonths = i == 2 ? (int) (Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), localDateTimeOfInstant.toLocalDate().withDayOfMonth(1)).toTotalMonths() + 1) : ((int) Math.ceil((localDateTimeOfInstant.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) / 86400000)) + 1;
        ArrayList arrayList = new ArrayList(totalMonths);
        for (int i2 = 0; i2 < totalMonths; i2++) {
            ConsumptionCompareData consumptionCompareData = new ConsumptionCompareData();
            consumptionCompareData.setY(0.0f);
            consumptionCompareData.setTimestamp(i == 2 ? localDateTimeAtStartOfDay.plusMonths(i2).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() : localDateTimeAtStartOfDay.plusDays(i2).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            arrayList.add(consumptionCompareData);
        }
        for (ConsumptionCompareData consumptionCompareData2 : list) {
            arrayList.set((int) (i == 2 ? Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(consumptionCompareData2.getTimestamp()), ZoneId.systemDefault()).toLocalDate().withDayOfMonth(1)).toTotalMonths() : Math.ceil((r2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) / 86400000)), consumptionCompareData2);
        }
        return arrayList;
    }
}
