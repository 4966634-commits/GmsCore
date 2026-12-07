package com.heytap.health.sleep.day.viewmodel;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g0j;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.h98;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.kui;
import com.oplus.aiunit.vision.l98;
import com.oplus.aiunit.vision.nt1;
import com.oplus.aiunit.vision.nui;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.wv8;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes11.dex */
public class SleepDayViewModel extends BaseViewModel {
    public OLiveData<kui> n;
    public final String j = "SleepDayViewModel";
    public g0j k = new g0j();
    public OLiveData<List<SleepDayBean>> l = new OLiveData<>();
    public final OLiveData<Long> o = new OLiveData<>();
    public final OLiveData<List<SleepDataStat>> p = new OLiveData<>();
    public OLiveData<List<SleepDayBean>> m = new OLiveData<>();

    public OLiveData<List<SleepDataStat>> A() {
        return this.p;
    }

    public OLiveData<List<SleepDayBean>> B() {
        return this.l;
    }

    @SuppressLint({"CheckResult"})
    public OLiveData<kui> C(long j, long j2) {
        if (this.n == null) {
            this.n = new OLiveData<>();
        }
        f2b.o("SleepDayViewModel", "getSleepAssembleData");
        n(ocd.X0(this.k.d0(j, j2, 0, false), this.k.c1(j, j2), this.k.a0(j, j2, 0), new h98() { // from class: com.oplus.aiunit.vision.k2j
            @Override // com.oplus.aiunit.vision.h98
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.a.I((List) obj, (List) obj2, (List) obj3);
            }
        }).D0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.l2j
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.K((kui) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.m2j
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.L((Throwable) obj);
            }
        }));
        return this.n;
    }

    @SuppressLint({"CheckResult"})
    public void D(long j, long j2) {
        f2b.o("SleepDayViewModel", "getSleepDataStatList: ,startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j2)));
        ocd<List<SleepDataStat>> ocdVarF0 = this.k.f0(4, j, j2, -1, 0);
        OLiveData<List<SleepDataStat>> oLiveData = this.p;
        Objects.requireNonNull(oLiveData);
        n(ocdVarF0.d(new nt1(oLiveData)));
    }

    @SuppressLint({"CheckResult"})
    public OLiveData<List<SleepDayBean>> E(long j, long j2, boolean z) {
        if (this.m == null) {
            this.m = new OLiveData<>();
        }
        n(this.k.d0(j, j2, 0, z).d(new a04() { // from class: com.oplus.aiunit.vision.j2j
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.M((List) obj);
            }
        }));
        return this.m;
    }

    @SuppressLint({"CheckResult"})
    public void F(long j, long j2, boolean z, boolean z2) {
        onCleared();
        long epochMilli = LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).plusDays(1L).toLocalDate(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long epochMilli2 = LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault()).toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long jB = wv8.a.b(j);
        f2b.o("SleepDayViewModel", "getSleepDayList: ,startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j2)) + ",start: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli)) + ",end: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli2)) + ",isFromFamily: " + z2);
        n(ocd.b1(this.k.h0(z2), this.k.d0(j, j2, 0, z), this.k.c1(j, j2), this.k.e0(4, epochMilli, epochMilli2), this.k.o0(epochMilli, epochMilli2), this.k.l0(jB, epochMilli2), this.k.d1(jB, epochMilli2), new l98() { // from class: com.oplus.aiunit.vision.n2j
            @Override // com.oplus.aiunit.vision.l98
            public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return this.a.N((UserInfo) obj, (List) obj2, (List) obj3, (List) obj4, (List) obj5, (List) obj6, (List) obj7);
            }
        }).D0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.o2j
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.O((List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.p2j
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.P((Throwable) obj);
            }
        }));
    }

    public final /* synthetic */ void G(CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean.getObj() != null) {
            v2b.e("SleepDayViewModel", "fetchLastDataTime result:" + commonBackBean.getObj().toString());
            List list = (List) commonBackBean.getObj();
            if (!list.isEmpty()) {
                long jA = h55.a(((SleepDataStat) list.get(0)).getDate());
                f2b.o("SleepDayViewModel", "fetchHeartRateDayLastData result:" + jA);
                this.o.postValue(Long.valueOf(jA));
                return;
            }
        }
        this.o.postValue(Long.MIN_VALUE);
    }

    public final /* synthetic */ void H(Throwable th) throws Throwable {
        f2b.g("SleepDayViewModel", "fetchLastDataTime error:" + th.getMessage());
        this.o.postValue(Long.MIN_VALUE);
    }

    public final /* synthetic */ kui I(List list, List list2, List list3) throws Throwable {
        f2b.o("SleepDayViewModel", "getSleepAssembleData result:" + list.size() + "/" + list2.size() + "/" + list3.size());
        return new nui().c(list, list2, list3);
    }

    public final /* synthetic */ void K(kui kuiVar) throws Throwable {
        this.n.postValue(kuiVar);
    }

    public final /* synthetic */ void L(Throwable th) throws Throwable {
        f2b.o("SleepDayViewModel", "getSleepAssembleData Exception:" + th.getMessage());
        this.n.postValue(new kui());
    }

    public final /* synthetic */ void M(List list) throws Throwable {
        OLiveData<List<SleepDayBean>> oLiveData = this.m;
        if (oLiveData != null) {
            oLiveData.postValue(list);
        }
    }

    public final /* synthetic */ List N(UserInfo userInfo, List list, List list2, List list3, List list4, List list5, List list6) throws Throwable {
        int years;
        if (TextUtils.isEmpty(userInfo.getBirthday())) {
            years = -1;
        } else {
            f2b.c("SleepDayViewModel", "fetchUserInfo result:" + userInfo.getBirthday());
            years = LocalDateTime.ofInstant(Instant.ofEpochMilli(i55.h(userInfo.getBirthday(), "yyyy-MM-dd")), ZoneId.systemDefault()).toLocalDate().until((ChronoLocalDate) LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate()).getYears();
        }
        return this.k.k0().h(years, list, list2, list3, list4, list5, new ArrayList(), list6);
    }

    public final /* synthetic */ void O(List list) throws Throwable {
        this.l.postValue(list);
    }

    public final /* synthetic */ void P(Throwable th) throws Throwable {
        f2b.o("SleepDayViewModel", "getSleepDayList Exception:" + th.getMessage());
        this.l.postValue(this.k.k0().g(System.currentTimeMillis()));
    }

    public void y() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME);
        dataReadOption.setEndTime(wv8.a.n(System.currentTimeMillis()));
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1011);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(1);
        n(SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).b(new a04() { // from class: com.oplus.aiunit.vision.h2j
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.G((CommonBackBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.i2j
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.H((Throwable) obj);
            }
        }));
    }

    public OLiveData<Long> z() {
        return this.o;
    }
}
