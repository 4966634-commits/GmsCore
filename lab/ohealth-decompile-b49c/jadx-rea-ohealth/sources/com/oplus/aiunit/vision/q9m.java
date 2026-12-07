package com.oplus.aiunit.vision;

import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.DeleteSportHealthDataPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullSportDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullSportDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushOneTimeSportStatDataParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNew;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class q9m extends t2m<PullSportHealthDataRspBody<DBOneTimeSportStat>> {
    public static CopyOnWriteArrayList<Long> p;
    public final gid o;

    public class a implements bed<PullSportHealthDataRspBody<DBOneTimeSportStat>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(PullSportHealthDataRspBody<DBOneTimeSportStat> pullSportHealthDataRspBody) {
            wm4.a("SyncOneTimeSportStat", "onNext pullSportTrackRspBody: " + pullSportHealthDataRspBody);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncOneTimeSportStat", "onComplete enter!");
            q9m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncOneTimeSportStat", "onError: " + th.getMessage());
            q9m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncOneTimeSportStat", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncOneTimeSportStat", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncOneTimeSportStat", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            q9m.this.t0(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<Object> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncOneTimeSportStat", "delete onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("SyncOneTimeSportStat", "deleteSportTrackStatData() success!");
        }
    }

    public class d extends um4<PullSportHealthDataRspBody<DBOneTimeSportStat>> {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncOneTimeSportStat", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PullSportHealthDataRspBody<DBOneTimeSportStat> pullSportHealthDataRspBody) {
            wm4.b("SyncOneTimeSportStat", "pullDataByTime success!");
            q9m.this.w0(pullSportHealthDataRspBody);
        }
    }

    public q9m(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = this.d.b1();
        p = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean Z(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNew) dBBaseResponse.getBody()).getModifiedTime())) {
            wm4.c("SyncOneTimeSportStat", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNew) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNew) dBBaseResponse.getBody()).getModifiedTime(), new wzl())).longValue();
        return true;
    }

    public static /* synthetic */ boolean b0(int[] iArr, PullSportDataVersionParamsNew pullSportDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullSportDataVersionParamsNew.setModifiedTime(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean d0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncOneTimeSportStat", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || l80.b(((PullSportHealthDataRspBody) dBBaseResponse.getBody()).getResultList())) ? false : true;
    }

    public static /* synthetic */ boolean f0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncOneTimeSportStat", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ PullSportHealthDataRspBody g0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncOneTimeSportStat", "map apply enter!");
        return (PullSportHealthDataRspBody) dBBaseResponse.getBody();
    }

    public static /* synthetic */ udd h0(List list) {
        wm4.c("SyncOneTimeSportStat", "old unSync versionList: " + p.toString());
        return ocd.X(p);
    }

    public static /* synthetic */ udd i0(List list) {
        wm4.c("SyncOneTimeSportStat", "flatMapObservable ObservableSource enter! ");
        return ocd.X(list);
    }

    private long n0() {
        return Math.max(this.o.c(this.b), getEarliestVersion());
    }

    private ajd o0() {
        return (ajd) k3h.b(ajd.class);
    }

    private List<DBOneTimeSportStat> p0(int i) {
        return this.o.f(i, h55.i(System.currentTimeMillis()), 5000, 0, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, p);
        }
        n2m.b(m(), p, this.b);
        wm4.c("SyncOneTimeSportStat", "old unSync versionList: " + p.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd s0(Long l) throws Throwable {
        wm4.c("SyncOneTimeSportStat", "pull data by version start!");
        return o0().b(new PullSportDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(List<DBOneTimeSportStat> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBOneTimeSportStat dBOneTimeSportStat : list) {
            concurrentHashMap.put(dBOneTimeSportStat.getDate() + "_" + dBOneTimeSportStat.getSportMode(), dBOneTimeSportStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBOneTimeSportStat.getDate()));
            if (dBOneTimeSportStat.getDate() > date) {
                date = dBOneTimeSportStat.getDate();
            }
        }
        List<DBOneTimeSportStat> listH = this.o.h(copyOnWriteArrayList, this.b);
        for (DBOneTimeSportStat dBOneTimeSportStat2 : listH) {
            DBOneTimeSportStat dBOneTimeSportStat3 = (DBOneTimeSportStat) concurrentHashMap.get(dBOneTimeSportStat2.getDate() + "_" + dBOneTimeSportStat2.getSportMode());
            if (dBOneTimeSportStat3 != null) {
                if (dBOneTimeSportStat2.getDate() != date || v0(dBOneTimeSportStat2, dBOneTimeSportStat3)) {
                    dBOneTimeSportStat2.setSyncStatus(1);
                    dBOneTimeSportStat2.setUpdated(0);
                }
                dBOneTimeSportStat2.setModifiedTime(pushSportHealthDataRspBody.getModifiedTime());
            }
        }
        this.o.b(listH);
    }

    private void u0(List<DBOneTimeSportStat> list) {
        wm4.c("SyncOneTimeSportStat", "pushData start!");
        for (DBOneTimeSportStat dBOneTimeSportStat : list) {
            dBOneTimeSportStat.setFastestPace((short) Math.max(0, (int) dBOneTimeSportStat.getFastestPace()));
            if (dBOneTimeSportStat.getTotalDuration() < 0) {
                wm4.c("SyncOneTimeSportStat", "data duration is negative!!");
                dBOneTimeSportStat.setTotalDuration(0L);
            }
            dBOneTimeSportStat.setTotalSteps(Math.max(0L, dBOneTimeSportStat.getTotalSteps()));
        }
        o0().f(new PushOneTimeSportStatDataParams(list)).D0(s2m.b()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(PullSportHealthDataRspBody<DBOneTimeSportStat> pullSportHealthDataRspBody) {
        if (pullSportHealthDataRspBody == null || l80.b(pullSportHealthDataRspBody.getResultList())) {
            wm4.d("SyncOneTimeSportStat", "saveDownloadData data is null or empty!");
            return;
        }
        List<DBOneTimeSportStat> resultList = pullSportHealthDataRspBody.getResultList();
        for (DBOneTimeSportStat dBOneTimeSportStat : resultList) {
            dBOneTimeSportStat.setSyncStatus(1);
            dBOneTimeSportStat.setSsoid(this.b);
        }
        uck.b(1005).a(new ArrayList(resultList), false);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncOneTimeSportStat", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jN0 = n0();
        final long[] jArr = {jN0};
        final PullSportDataVersionParamsNew pullSportDataVersionParamsNew = new PullSportDataVersionParamsNew(jN0, 0);
        o0().e(pullSportDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.f9m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return q9m.Z(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.i9m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return q9m.f0((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.j9m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return q9m.b0(iArr, pullSportDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.k9m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNew) ((DBBaseResponse) obj).getBody()).getModifiedTime());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.l9m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.r0((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.m9m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return q9m.h0((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.n9m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.s0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.o9m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return q9m.d0((DBBaseResponse) obj);
            }
        }).R0().p(new g98() { // from class: com.oplus.aiunit.vision.p9m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return q9m.i0((List) obj);
            }
        }).e0(new g98() { // from class: com.oplus.aiunit.vision.g9m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return q9m.g0((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.h9m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.q0((PullSportHealthDataRspBody) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        o0().b(new PullSportHealthDataTimeParams(j, j2)).D0(s2m.b()).subscribe(new d());
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "ONE_TIME_SPORT_STAT";
    }

    public void m0(List<DBOneTimeSportStat> list) {
        wm4.c("SyncOneTimeSportStat", "deleteSportTrackStatData() enter!");
        ArrayList arrayList = new ArrayList();
        Iterator<DBOneTimeSportStat> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClientDataId());
        }
        if (l80.b(arrayList)) {
            wm4.d("SyncOneTimeSportStat", "deleteSportTrackStatData() idList is empty!");
        } else {
            o0().a(new DeleteSportHealthDataPOJO(arrayList)).D0(s2m.b()).subscribe(new c());
        }
    }

    public final /* synthetic */ void q0(PullSportHealthDataRspBody pullSportHealthDataRspBody) throws Throwable {
        wm4.c("SyncOneTimeSportStat", "saveDownloadData enter!");
        w0(pullSportHealthDataRspBody);
        p.remove(Long.valueOf(((DBOneTimeSportStat) pullSportHealthDataRspBody.getResultList().get(0)).getModifiedTime()));
        n2m.b(m(), p, this.b);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncOneTimeSportStat", "pushData() enter!");
        int i2 = 20190101;
        do {
            List<DBOneTimeSportStat> listP0 = p0(i2);
            wm4.a("SyncOneTimeSportStat", "pushData: ".concat(listP0.toString()));
            if (l80.b(listP0)) {
                wm4.c("SyncOneTimeSportStat", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listP0, 300).iterator();
                while (it.hasNext()) {
                    u0((List) it.next());
                }
                int size = listP0.size();
                int date = listP0.get(size - 1).getDate();
                wm4.c("SyncOneTimeSportStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }

    public final boolean v0(DBOneTimeSportStat dBOneTimeSportStat, DBOneTimeSportStat dBOneTimeSportStat2) {
        return dBOneTimeSportStat2 != null && dBOneTimeSportStat.getSportMode() == dBOneTimeSportStat2.getSportMode() && dBOneTimeSportStat.getTotalSteps() == dBOneTimeSportStat2.getTotalSteps() && dBOneTimeSportStat.getTotalDistance() == dBOneTimeSportStat2.getTotalDistance() && dBOneTimeSportStat.getTotalCalories() == dBOneTimeSportStat2.getTotalCalories() && dBOneTimeSportStat.getTotalDuration() == dBOneTimeSportStat2.getTotalDuration() && dBOneTimeSportStat.getMaxDuration() == dBOneTimeSportStat2.getMaxDuration() && dBOneTimeSportStat.getTotalAltitudeOffset() == dBOneTimeSportStat2.getTotalAltitudeOffset() && dBOneTimeSportStat.getTotalCounts() == dBOneTimeSportStat2.getTotalCounts() && dBOneTimeSportStat.getTotalAbnormalCounts() == dBOneTimeSportStat2.getTotalAbnormalCounts() && dBOneTimeSportStat.getFastestPace() == dBOneTimeSportStat2.getFastestPace() && dBOneTimeSportStat.getLongestDistance() == dBOneTimeSportStat2.getLongestDistance() && dBOneTimeSportStat.getOxMax() == dBOneTimeSportStat2.getOxMax() && dBOneTimeSportStat.getBritishFastestPace() == dBOneTimeSportStat2.getBritishFastestPace();
    }
}
