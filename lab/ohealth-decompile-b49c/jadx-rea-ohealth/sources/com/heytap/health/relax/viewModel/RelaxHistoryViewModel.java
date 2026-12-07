package com.heytap.health.relax.viewModel;

import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.relax.Relax;
import com.heytap.databaseengine.model.relax.RelaxStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.relax.bean.RelaxBean;
import com.heytap.health.relax.bean.RelaxDayBean;
import com.heytap.health.relax.util.ChartType;
import com.heytap.health.relax.viewModel.RelaxHistoryViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.rtg;
import com.oplus.aiunit.vision.ssg;
import com.oplus.aiunit.vision.xtg;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public class RelaxHistoryViewModel extends BaseViewModel {
    public final xtg j = new xtg();
    public final OLiveData<List<RelaxDayBean>> k = new OLiveData<>();
    public final OLiveData<List<RelaxStat>> l = new OLiveData<>();
    public final OLiveData<List<Relax>> m = new OLiveData<>();

    public class a implements g98<Object[], List<RelaxDayBean>> {
        public final /* synthetic */ long i;

        public a(long j) {
            this.i = j;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<RelaxDayBean> apply(Object[] objArr) throws Exception {
            return ssg.a(objArr, this.i);
        }
    }

    public static /* synthetic */ void p(OLiveData oLiveData, CommonBackBean commonBackBean) {
        Collection arrayList = (List) commonBackBean.getObj();
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        oLiveData.postValue(arrayList);
    }

    public static /* synthetic */ void u(long j, long j2, ChartType chartType, OLiveData oLiveData, Throwable th) {
        rtg.b("RelaxHistoryViewModel", "fetchStatData failed, " + th.toString());
        oLiveData.postValue(ssg.d(Collections.EMPTY_LIST, j, j2, chartType));
    }

    public static /* synthetic */ RelaxBean w(long j, long j2, ChartType chartType, CommonBackBean commonBackBean) {
        List arrayList = (List) commonBackBean.getObj();
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        return ssg.d(arrayList, j, j2, chartType);
    }

    public static /* synthetic */ void x(OLiveData oLiveData, RelaxBean relaxBean) {
        rtg.a("RelaxHistoryViewModel", "fetchStatData, " + relaxBean.toString());
        oLiveData.postValue(relaxBean);
    }

    public static /* synthetic */ void y(OLiveData oLiveData, Throwable th) {
        rtg.b("RelaxHistoryViewModel", "fetchStatData failed, " + th.toString());
        oLiveData.postValue(new ArrayList());
    }

    public void A(long j, long j2) {
        n(this.j.c(8, -2, j, j2).b(new a04() { // from class: com.oplus.aiunit.vision.ntg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.I((CommonBackBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.otg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.K((Throwable) obj);
            }
        }));
    }

    public void B(long j, long j2) {
        n(this.j.a(j, j2).b(new a04() { // from class: com.oplus.aiunit.vision.ptg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.L((CommonBackBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.qtg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                rtg.b("RelaxHistoryViewModel", "fetchDetailData failed, " + ((Throwable) obj).toString());
            }
        }));
    }

    public void C(final OLiveData<List<RelaxStat>> oLiveData, int i, long j, long j2) {
        n(this.j.c(i, 0, j, j2).b(new a04() { // from class: com.oplus.aiunit.vision.htg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                RelaxHistoryViewModel.p(oLiveData, (CommonBackBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.itg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                RelaxHistoryViewModel.y(oLiveData, (Throwable) obj);
            }
        }));
    }

    public void D(final OLiveData<RelaxBean> oLiveData, int i, long j, final long j2, final long j3, final ChartType chartType) {
        n(this.j.c(i, 0, j, j2).e0(new g98() { // from class: com.oplus.aiunit.vision.jtg
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return RelaxHistoryViewModel.w(j3, j2, chartType, (CommonBackBean) obj);
            }
        }).b(new a04() { // from class: com.oplus.aiunit.vision.ktg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                RelaxHistoryViewModel.x(oLiveData, (RelaxBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.ltg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                RelaxHistoryViewModel.u(j3, j2, chartType, oLiveData, (Throwable) obj);
            }
        }));
    }

    public OLiveData<List<RelaxDayBean>> E() {
        return this.k;
    }

    public OLiveData<List<RelaxStat>> F() {
        return this.l;
    }

    public OLiveData<List<Relax>> G() {
        return this.m;
    }

    public final /* synthetic */ void H(List list) throws Throwable {
        rtg.a("RelaxHistoryViewModel", "fetchDayData, size = " + list.size());
        this.k.postValue(list);
    }

    public final /* synthetic */ void I(CommonBackBean commonBackBean) throws Throwable {
        List<RelaxStat> arrayList = (List) commonBackBean.getObj();
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.l.postValue(arrayList);
    }

    public final /* synthetic */ void K(Throwable th) throws Throwable {
        rtg.b("RelaxHistoryViewModel", "fetchDayStatData failed, " + th.toString());
        this.l.postValue(new ArrayList());
    }

    public final /* synthetic */ void L(CommonBackBean commonBackBean) throws Throwable {
        List<Relax> arrayList = (List) commonBackBean.getObj();
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.m.postValue(arrayList);
    }

    public void z(long j, long j2) {
        int iAbs = ((int) (Math.abs(LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault()).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().atStartOfDay().toLocalDate().toEpochDay()) + 1)) * 4;
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < iAbs; i++) {
            long j3 = (i * 21600000) + j;
            linkedList.add(this.j.b(j3, 21600000 + j3));
        }
        n(ocd.c1(linkedList, new a(j)).D0(mqh.d()).d(new a04() { // from class: com.oplus.aiunit.vision.mtg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.H((List) obj);
            }
        }));
    }
}
