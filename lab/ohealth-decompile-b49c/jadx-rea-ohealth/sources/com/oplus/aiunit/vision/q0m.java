package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilDetail;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class q0m extends v8 {
    public static CopyOnWriteArrayList<Long> h;
    public final bq0 f = this.d.l();
    public io.reactivex.rxjava3.disposables.a g;

    public class a implements bed<DBBaseResponse<List<DBAtrialFibrilDetail>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(DBBaseResponse<List<DBAtrialFibrilDetail>> dBBaseResponse) {
            wm4.a("SyncAtrialFibrilDetail", "onNext pullDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncAtrialFibrilDetail", "onComplete enter!");
            q0m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncAtrialFibrilDetail", "onError: " + th.getMessage());
            q0m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncAtrialFibrilDetail", "onSubscribe: " + aVar);
            q0m.this.g = aVar;
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncAtrialFibrilDetail", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncAtrialFibrilDetail", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            q0m.this.T(this.i, Long.valueOf(pushSportHealthDataRspBody.getModifiedTime()));
        }
    }

    public class c extends um4<List<DBAtrialFibrilDetail>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public c(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncAtrialFibrilDetail", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<DBAtrialFibrilDetail> list) {
            wm4.b("SyncAtrialFibrilDetail", "pullDataByTime success!");
            q0m.this.W(list);
            q0m.this.V(list);
            q0m.this.c.a(this.i, this.j);
        }
    }

    public q0m() {
        h = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean B(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncAtrialFibrilDetail", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean D(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncAtrialFibrilDetail", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new crd())).longValue();
        return true;
    }

    public static /* synthetic */ boolean E(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean F(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncAtrialFibrilDetail", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && !l80.b((List) dBBaseResponse.getBody());
    }

    private long N() {
        return i(this.f.h(this.b, w(), System.currentTimeMillis()));
    }

    private List<DBAtrialFibrilDetail> P(long j) {
        List<DBAtrialFibrilDetail> listE = this.f.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncAtrialFibrilDetail", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, h);
        }
        n2m.b(m(), h, this.b);
        wm4.c("SyncAtrialFibrilDetail", "old unSync versionList: " + h.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd R(Long l) throws Throwable {
        wm4.c("SyncAtrialFibrilDetail", "pull data by version start!");
        return O().b(new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(DBBaseResponse dBBaseResponse) throws Throwable {
        V((List) dBBaseResponse.getBody());
        h.remove(Long.valueOf(((DBAtrialFibrilDetail) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), h, this.b);
    }

    private void U(List<DBAtrialFibrilDetail> list) {
        wm4.a("SyncAtrialFibrilDetail", "pushData start");
        O().a(list).D0(s2m.b()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(List<DBAtrialFibrilDetail> list) {
        wm4.c("SyncAtrialFibrilDetail", "saveDownloadData enter!");
        if (l80.b(list)) {
            wm4.d("SyncAtrialFibrilDetail", "saveDownloadData data is null or empty!");
            return;
        }
        for (DBAtrialFibrilDetail dBAtrialFibrilDetail : list) {
            dBAtrialFibrilDetail.setSsoid(this.b);
            dBAtrialFibrilDetail.setSyncStatus(1);
        }
        new kq0().d(list);
    }

    public static /* synthetic */ udd z(List list) {
        wm4.c("SyncAtrialFibrilDetail", "old unSync versionList: " + h.toString());
        return ocd.X(h);
    }

    public final mq0 O() {
        return (mq0) k3h.b(mq0.class);
    }

    public final void T(List<DBAtrialFibrilDetail> list, Long l) {
        for (DBAtrialFibrilDetail dBAtrialFibrilDetail : list) {
            dBAtrialFibrilDetail.setSsoid(this.b);
            dBAtrialFibrilDetail.setSyncStatus(1);
            dBAtrialFibrilDetail.setModifiedTimestamp(l.longValue());
            dBAtrialFibrilDetail.setUpdated(0);
        }
        this.f.b(list);
    }

    public final void W(List<DBAtrialFibrilDetail> list) {
        if (l80.b(list)) {
            return;
        }
        Iterator<DBAtrialFibrilDetail> it = list.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncAtrialFibrilDetail", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jN = N();
        final long[] jArr = {jN};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jN, 0);
        io.reactivex.rxjava3.disposables.a aVar = this.g;
        if (aVar != null && !aVar.isDisposed()) {
            this.g.dispose();
        }
        O().c(pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.h0m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return q0m.D(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.i0m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return q0m.B((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.j0m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return q0m.E(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.k0m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.l0m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Q((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.m0m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return q0m.z((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.n0m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.R((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.o0m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return q0m.F((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.p0m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.S((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        O().d(new PullSportHealthDataTimeParams(j, j2)).D0(s2m.b()).subscribe(new c(j, j2));
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "ATRIAL_FIBRIL_DETAIL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncAtrialFibrilDetail", "pushData() enter!");
        long j = 0;
        do {
            List<DBAtrialFibrilDetail> listP = P(j);
            if (l80.b(listP)) {
                wm4.c("SyncAtrialFibrilDetail", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listP, 300).iterator();
                while (it.hasNext()) {
                    U((List) it.next());
                }
                int size = listP.size();
                long dataCreatedTimestamp = listP.get(size - 1).getDataCreatedTimestamp();
                wm4.c("SyncAtrialFibrilDetail", "pushData startTimestamp:" + dataCreatedTimestamp);
                i = size;
                j = dataCreatedTimestamp;
            }
        } while (i >= 5000);
    }
}
