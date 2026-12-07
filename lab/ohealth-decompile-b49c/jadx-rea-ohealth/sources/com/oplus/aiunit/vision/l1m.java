package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.DeleteBloodPressurePOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class l1m extends v8 {
    public static CopyOnWriteArrayList<Long> h;
    public final st1 f = this.d.p();
    public io.reactivex.rxjava3.disposables.a g;

    public class a implements bed<DBBaseResponse<List<DBBloodPressure>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(DBBaseResponse<List<DBBloodPressure>> dBBaseResponse) {
            wm4.a("SyncBloodPressure", "onNext pullDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncBloodPressure", "onComplete enter!");
            l1m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncBloodPressure", "onError: " + th.getMessage());
            l1m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncBloodPressure", "onSubscribe: " + aVar);
            l1m.this.g = aVar;
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncBloodPressure", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncBloodPressure", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            l1m.this.T(this.i, Long.valueOf(pushSportHealthDataRspBody.getModifiedTime()));
        }
    }

    public class c extends um4<List<DBBloodPressure>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncBloodPressure", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<DBBloodPressure> list) {
            wm4.b("SyncBloodPressure", "pullDataByTime success!");
            l1m.this.V(list);
        }
    }

    public class d extends um4<Object> {
        public final /* synthetic */ List i;
        public final /* synthetic */ List j;
        public final /* synthetic */ boolean[] k;

        public d(List list, List list2, boolean[] zArr) {
            this.i = list;
            this.j = list2;
            this.k = zArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncBloodPressure", "delete onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("SyncBloodPressure", "delete success! data size is " + this.i.size());
            for (DBBloodPressure dBBloodPressure : this.j) {
                dBBloodPressure.setDeleted(1);
                dBBloodPressure.setDisplay(2);
                dBBloodPressure.setModifiedTimestamp(System.currentTimeMillis());
            }
            this.k[0] = !l1m.this.f.a(this.j).isEmpty();
            uck.b(1036).a(new CopyOnWriteArrayList(this.j), false);
            new v1m().x();
        }
    }

    public l1m() {
        h = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean B(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncBloodPressure", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ udd C(List list) {
        wm4.c("SyncBloodPressure", "old unSync versionList: " + h.toString());
        return ocd.X(h);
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
            wm4.c("SyncBloodPressure", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new crd())).longValue();
        return true;
    }

    private long N() {
        return this.f.c(this.b);
    }

    private List<DBBloodPressure> P(long j) {
        List<DBBloodPressure> listE = this.f.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncBloodPressure", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, h);
        }
        n2m.b(m(), h, this.b);
        wm4.c("SyncBloodPressure", "old unSync versionList: " + h.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd R(Long l) throws Throwable {
        wm4.c("SyncBloodPressure", "pull data by version start!");
        return O().b(new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(DBBaseResponse dBBaseResponse) throws Throwable {
        V((List) dBBaseResponse.getBody());
        h.remove(Long.valueOf(((DBBloodPressure) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), h, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(List<DBBloodPressure> list, Long l) {
        for (DBBloodPressure dBBloodPressure : list) {
            dBBloodPressure.setSsoid(this.b);
            dBBloodPressure.setSyncStatus(1);
            dBBloodPressure.setModifiedTimestamp(l.longValue());
            dBBloodPressure.setUpdated(0);
        }
        this.f.b(list);
    }

    private void U(List<DBBloodPressure> list) {
        wm4.a("SyncBloodPressure", "pushData start");
        O().a(list).D0(s2m.b()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(List<DBBloodPressure> list) {
        wm4.c("SyncBloodPressure", "saveDownloadData enter!");
        if (l80.b(list)) {
            wm4.d("SyncBloodPressure", "saveDownloadData data is null or empty!");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (DBBloodPressure dBBloodPressure : list) {
            dBBloodPressure.setSsoid(this.b);
            dBBloodPressure.setSyncStatus(1);
            if (1 == dBBloodPressure.getDeleted() || 2 == dBBloodPressure.getDisplay()) {
                wm4.c("SyncBloodPressure", "data from cloud and must has been deleted !!!!! ");
                List<DBBloodPressure> listK = this.f.k(this.b, dBBloodPressure.getDeviceUniqueId(), dBBloodPressure.getMeasureTimestamp());
                if (l80.b(listK)) {
                    dBBloodPressure.setDisplay(2);
                    dBBloodPressure.setDeleted(1);
                    this.f.l(dBBloodPressure);
                } else {
                    wm4.c("SyncBloodPressure", "data from cloud and must has been deleted !!!!!-->local have the same data need to change state to del ");
                    for (DBBloodPressure dBBloodPressure2 : listK) {
                        dBBloodPressure2.setDisplay(2);
                        dBBloodPressure2.setModifiedTimestamp(dBBloodPressure.getModifiedTimestamp());
                        dBBloodPressure2.setDeleted(1);
                        this.f.n(dBBloodPressure2);
                    }
                }
            } else {
                arrayList.add(dBBloodPressure);
            }
        }
        new hu1().d(arrayList);
        uck.b(1036).a(new ArrayList(list), false);
    }

    public static /* synthetic */ boolean z(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncBloodPressure", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && !l80.b((List) dBBaseResponse.getBody());
    }

    public boolean M(List<DeleteBloodPressurePOJO> list, List<DBBloodPressure> list2) {
        wm4.c("SyncBloodPressure", "deleteBloodPressure() enter!");
        boolean[] zArr = {false};
        O().g(list).subscribe(new d(list, list2, zArr));
        return zArr[0];
    }

    public final zu1 O() {
        return (zu1) k3h.b(zu1.class);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncBloodPressure", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jN = N();
        final long[] jArr = {jN};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jN, 0);
        io.reactivex.rxjava3.disposables.a aVar = this.g;
        if (aVar != null && !aVar.isDisposed()) {
            this.g.dispose();
        }
        O().c(pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.c1m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return l1m.F(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.d1m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return l1m.B((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.e1m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return l1m.E(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.f1m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.g1m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Q((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.h1m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return l1m.C((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.i1m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.R((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.j1m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return l1m.z((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.k1m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.S((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        O().d(new PullSportHealthDataTimeParams(j, j2)).D0(s2m.b()).subscribe(new c());
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "BLOOD_PRESSURE_DETAIL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncBloodPressure", "pushData() enter!");
        long j = 0;
        do {
            List<DBBloodPressure> listP = P(j);
            if (l80.b(listP)) {
                wm4.c("SyncBloodPressure", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listP, 5).iterator();
                while (it.hasNext()) {
                    U((List) it.next());
                }
                int size = listP.size();
                long measureTimestamp = listP.get(size - 1).getMeasureTimestamp();
                wm4.c("SyncBloodPressure", "pushData startTimestamp:" + measureTimestamp);
                i = size;
                j = measureTimestamp;
            }
        } while (i >= 5000);
    }
}
