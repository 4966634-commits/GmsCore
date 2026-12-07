package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressureStat;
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
public class v1m extends v8 {
    public static CopyOnWriteArrayList<Long> h;
    public final ju1 f = this.d.q();
    public io.reactivex.rxjava3.disposables.a g;

    public class a implements bed<DBBaseResponse<List<DBBloodPressureStat>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(DBBaseResponse<List<DBBloodPressureStat>> dBBaseResponse) {
            wm4.a("SyncBloodPressureStat", "onNext pullDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncBloodPressureStat", "onComplete enter!");
            v1m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncBloodPressureStat", "onError: " + th.getMessage());
            v1m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncBloodPressureStat", "onSubscribe: " + aVar);
            v1m.this.g = aVar;
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncBloodPressureStat", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncBloodPressureStat", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            v1m.this.Q(this.i, pushSportHealthDataRspBody);
        }
    }

    public v1m() {
        h = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean A(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncBloodPressureStat", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ udd B(List list) {
        wm4.c("SyncBloodPressureStat", "old unSync versionList: " + h.toString());
        return ocd.X(h);
    }

    public static /* synthetic */ boolean C(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncBloodPressureStat", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && !l80.b((List) dBBaseResponse.getBody());
    }

    public static /* synthetic */ boolean E(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean F(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncBloodPressureStat", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    private long K() {
        return this.f.c(this.b);
    }

    private zu1 L() {
        return (zu1) k3h.b(zu1.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, h);
        }
        n2m.b(m(), h, this.b);
        wm4.c("SyncBloodPressureStat", "old unSync versionList: " + h.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd O(Long l) throws Throwable {
        wm4.c("SyncBloodPressureStat", "pull data by version start!");
        return L().h(new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(DBBaseResponse dBBaseResponse) throws Throwable {
        T((List) dBBaseResponse.getBody());
        h.remove(Long.valueOf(((DBBloodPressureStat) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), h, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Q(List<DBBloodPressureStat> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBBloodPressureStat dBBloodPressureStat : list) {
            concurrentHashMap.put(dBBloodPressureStat.getDate() + "_" + dBBloodPressureStat.getBpType(), dBBloodPressureStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBBloodPressureStat.getDate()));
            if (dBBloodPressureStat.getDate() > date) {
                date = dBBloodPressureStat.getDate();
            }
        }
        List<DBBloodPressureStat> listH = this.f.h(copyOnWriteArrayList, this.b);
        for (DBBloodPressureStat dBBloodPressureStat2 : listH) {
            if (dBBloodPressureStat2.getDate() == date) {
                if (S(dBBloodPressureStat2, (DBBloodPressureStat) concurrentHashMap.get(dBBloodPressureStat2.getDate() + "_" + dBBloodPressureStat2.getBpType()))) {
                    dBBloodPressureStat2.setSyncStatus(1);
                    dBBloodPressureStat2.setUpdated(0);
                }
            }
            dBBloodPressureStat2.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
        }
        this.f.b(listH);
    }

    private void R(List<DBBloodPressureStat> list) {
        wm4.c("SyncBloodPressureStat", "pushData start!");
        L().e(list).D0(s2m.b()).subscribe(new b(list));
    }

    private void T(List<DBBloodPressureStat> list) {
        if (l80.b(list)) {
            wm4.d("SyncBloodPressureStat", "saveDownloadData data is null or empty!");
            return;
        }
        for (DBBloodPressureStat dBBloodPressureStat : list) {
            dBBloodPressureStat.setSyncStatus(1);
            dBBloodPressureStat.setSsoid(this.b);
        }
        uck.b(1037).a(new ArrayList(list), false);
    }

    public final List<DBBloodPressureStat> M(int i) {
        return this.f.f(i, h55.i(System.currentTimeMillis()), 5000, 0, this.b);
    }

    public final boolean S(DBBloodPressureStat dBBloodPressureStat, DBBloodPressureStat dBBloodPressureStat2) {
        return dBBloodPressureStat2 != null && dBBloodPressureStat.getMaxSystolic() == dBBloodPressureStat2.getMaxSystolic() && dBBloodPressureStat.getMinSystolic() == dBBloodPressureStat2.getMinSystolic() && dBBloodPressureStat.getAvgSystolic() == dBBloodPressureStat2.getAvgSystolic() && dBBloodPressureStat.getMaxDiastolic() == dBBloodPressureStat2.getMaxDiastolic() && dBBloodPressureStat.getMinDiastolic() == dBBloodPressureStat2.getMinDiastolic() && dBBloodPressureStat.getAvgDiastolic() == dBBloodPressureStat2.getAvgDiastolic() && dBBloodPressureStat.getNormalTimes() == dBBloodPressureStat2.getNormalTimes() && dBBloodPressureStat.getHighNormalTimes() == dBBloodPressureStat2.getHighNormalTimes() && dBBloodPressureStat.getMildHypertensionTimes() == dBBloodPressureStat2.getMildHypertensionTimes() && dBBloodPressureStat.getModerateHypertensionTimes() == dBBloodPressureStat2.getModerateHypertensionTimes() && dBBloodPressureStat.getSevereHypertensionTimes() == dBBloodPressureStat2.getSevereHypertensionTimes() && dBBloodPressureStat.getHighTimes() == dBBloodPressureStat2.getHighTimes() && dBBloodPressureStat.getLowTimes() == dBBloodPressureStat2.getLowTimes();
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncBloodPressureStat", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jK = K();
        final long[] jArr = {jK};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jK, 0);
        io.reactivex.rxjava3.disposables.a aVar = this.g;
        if (aVar != null && !aVar.isDisposed()) {
            this.g.dispose();
        }
        L().f(pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.m1m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return v1m.F(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.n1m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return v1m.A((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.o1m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return v1m.E(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.p1m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.q1m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.N((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.r1m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return v1m.B((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.s1m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.O((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.t1m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return v1m.C((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.u1m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.P((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        wm4.c("SyncBloodPressureStat", "pullDataByTime");
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "BLOOD_PRESSURE_STAT";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncBloodPressureStat", "pushData() enter!");
        int i2 = 20210101;
        do {
            List<DBBloodPressureStat> listM = M(i2);
            wm4.a("SyncBloodPressureStat", "pushData: ".concat(listM.toString()));
            if (l80.b(listM)) {
                wm4.c("SyncBloodPressureStat", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listM, 300).iterator();
                while (it.hasNext()) {
                    R((List) it.next());
                }
                int size = listM.size();
                int date = listM.get(size - 1).getDate();
                wm4.c("SyncBloodPressureStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
