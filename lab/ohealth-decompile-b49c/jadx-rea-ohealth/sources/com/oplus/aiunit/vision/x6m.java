package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBHearingHealthStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class x6m extends v8 {
    public static CopyOnWriteArrayList<Long> g;
    public final b19 f = this.d.X();

    public class a implements bed<List<DBHearingHealthStat>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(List<DBHearingHealthStat> list) {
            wm4.a("SyncHearingHealthDataStat", "pullDataTest onNext pullSportHealthStatDataRspBody: " + list);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncHearingHealthDataStat", "pullDataTest onComplete enter!");
            x6m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncHearingHealthDataStat", "pullDataTest onError: " + th.getMessage());
            x6m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.a("SyncHearingHealthDataStat", "pullDataTest onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncHearingHealthDataStat", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncHearingHealthDataStat", "pushData success! modifiedTime is " + pushSportHealthDataRspBody.getModifiedTime());
            x6m.this.R(this.i, pushSportHealthDataRspBody);
        }
    }

    public x6m() {
        g = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ udd A(CopyOnWriteArrayList copyOnWriteArrayList, List list) {
        wm4.c("SyncHearingHealthDataStat", "old unSync versionList: " + copyOnWriteArrayList);
        return ocd.X(copyOnWriteArrayList);
    }

    public static /* synthetic */ boolean E(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean F(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHearingHealthDataStat", "pullData pull data errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && !l80.b((List) dBBaseResponse.getBody());
    }

    public static /* synthetic */ boolean G(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHearingHealthDataStat", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ List H(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHearingHealthDataStat", "pullDataTest map apply enter!");
        return (List) dBBaseResponse.getBody();
    }

    public static /* synthetic */ boolean I(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncHearingHealthDataStat", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    private long L() {
        return this.f.c(this.b);
    }

    private p19 M() {
        return (p19) k3h.b(p19.class);
    }

    private List<DBHearingHealthStat> N(int i) {
        List<DBHearingHealthStat> listF = this.f.f(i, h55.i(System.currentTimeMillis()), 5000, 0, this.b);
        wm4.a("SyncHearingHealthDataStat", "getUploadData ssoid: " + this.b);
        return listF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(List list) throws Throwable {
        wm4.c("SyncHearingHealthDataStat", "pullDataTest saveDownloadData enter!");
        U(list);
        g.remove(Long.valueOf(((DBHearingHealthStat) list.get(0)).getModifiedTimestamp()));
        n2m.b(m(), g, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, g);
        }
        n2m.b(m(), g, this.b);
        wm4.c("SyncHearingHealthDataStat", "old unSync versionList: " + g.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd Q(Long l) throws Throwable {
        wm4.c("SyncHearingHealthDataStat", "pullDataTest pull data by version start!");
        return M().g(new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(List<DBHearingHealthStat> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBHearingHealthStat dBHearingHealthStat : list) {
            concurrentHashMap.put(Integer.valueOf(dBHearingHealthStat.getDate()), dBHearingHealthStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBHearingHealthStat.getDate()));
            if (dBHearingHealthStat.getDate() > date) {
                date = dBHearingHealthStat.getDate();
            }
        }
        List<DBHearingHealthStat> listG = this.f.g(this.b, copyOnWriteArrayList);
        for (DBHearingHealthStat dBHearingHealthStat2 : listG) {
            if (dBHearingHealthStat2.getDate() != date || T(dBHearingHealthStat2, (DBHearingHealthStat) concurrentHashMap.get(Integer.valueOf(dBHearingHealthStat2.getDate())))) {
                dBHearingHealthStat2.setSyncStatus(1);
                dBHearingHealthStat2.setUpdated(0);
            }
            dBHearingHealthStat2.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
        }
        this.f.b(listG);
    }

    private void S(List<DBHearingHealthStat> list) {
        wm4.c("SyncHearingHealthDataStat", "pushData start!");
        M().e(list).D0(s2m.b()).subscribe(new b(list));
    }

    private void U(List<DBHearingHealthStat> list) {
        wm4.a("SyncHearingHealthDataStat", "saveDownloadData enter");
        if (l80.b(list)) {
            wm4.d("SyncHearingHealthDataStat", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHearingHealthDataStat", "saveDownloadData list: " + list);
        for (DBHearingHealthStat dBHearingHealthStat : list) {
            dBHearingHealthStat.setSyncStatus(1);
            dBHearingHealthStat.setSsoid(this.b);
        }
        uck.b(1039).a(new ArrayList(list), false);
    }

    public static /* synthetic */ udd z(List list) {
        wm4.c("SyncHearingHealthDataStat", "pullDataTest flatMapObservable ObservableSource enter! ");
        return ocd.X(list);
    }

    public final boolean T(DBHearingHealthStat dBHearingHealthStat, DBHearingHealthStat dBHearingHealthStat2) {
        return dBHearingHealthStat2 != null && dBHearingHealthStat.getMaxValue() == dBHearingHealthStat2.getMaxValue() && dBHearingHealthStat.getMinValue() == dBHearingHealthStat2.getMinValue() && dBHearingHealthStat.getAverageValue() == dBHearingHealthStat2.getAverageValue() && dBHearingHealthStat.getExposure() == dBHearingHealthStat2.getExposure() && dBHearingHealthStat.getTotalDuration() == dBHearingHealthStat2.getTotalDuration();
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncHearingHealthDataStat", "pullDataByVersion begin!");
        final int[] iArr = {0};
        final CopyOnWriteArrayList<Long> copyOnWriteArrayListN = n();
        long jL = L();
        final long[] jArr = {jL};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jL, 0);
        M().h(pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.m6m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return x6m.I(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.p6m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return x6m.G((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.q6m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return x6m.E(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.r6m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.s6m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.P((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.t6m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return x6m.A(copyOnWriteArrayListN, (List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.u6m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.Q((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.v6m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return x6m.F((DBBaseResponse) obj);
            }
        }).R0().p(new g98() { // from class: com.oplus.aiunit.vision.w6m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return x6m.z((List) obj);
            }
        }).e0(new g98() { // from class: com.oplus.aiunit.vision.n6m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return x6m.H((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.o6m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.O((List) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "HEARING_HEALTH_STAT";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncHearingHealthDataStat", "pushData() enter!");
        int i2 = 20200101;
        do {
            List<DBHearingHealthStat> listN = N(i2);
            if (l80.b(listN)) {
                wm4.c("SyncHearingHealthDataStat", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listN, 300).iterator();
                while (it.hasNext()) {
                    S((List) it.next());
                }
                int size = listN.size();
                int date = listN.get(size - 1).getDate();
                wm4.c("SyncHearingHealthDataStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
