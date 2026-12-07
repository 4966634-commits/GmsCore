package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilWarn;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class a1m extends v8 {
    public static CopyOnWriteArrayList<Long> h;
    public final pq0 f = this.d.m();
    public io.reactivex.rxjava3.disposables.a g;

    public class a implements bed<DBBaseResponse<List<DBAtrialFibrilWarn>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(DBBaseResponse<List<DBAtrialFibrilWarn>> dBBaseResponse) {
            wm4.a("SyncAtrialFibrilWarn", "onNext pullDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncAtrialFibrilWarn", "onComplete enter!");
            a1m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncAtrialFibrilWarn", "onError: " + th.getMessage());
            a1m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncAtrialFibrilWarn", "onSubscribe: " + aVar);
            a1m.this.g = aVar;
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncAtrialFibrilWarn", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncAtrialFibrilWarn", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            a1m.this.Q(this.i, Long.valueOf(pushSportHealthDataRspBody.getModifiedTime()));
        }
    }

    public a1m() {
        h = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean A(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncAtrialFibrilWarn", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && !l80.b((List) dBBaseResponse.getBody());
    }

    public static /* synthetic */ boolean B(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncAtrialFibrilWarn", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean C(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ udd E(List list) {
        wm4.c("SyncAtrialFibrilWarn", "old unSync versionList: " + h.toString());
        return ocd.X(h);
    }

    private long K() {
        return this.f.c(this.b);
    }

    private List<DBAtrialFibrilWarn> M(long j) {
        List<DBAtrialFibrilWarn> listE = this.f.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncAtrialFibrilWarn", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, h);
        }
        n2m.b(m(), h, this.b);
        wm4.c("SyncAtrialFibrilWarn", "old unSync versionList: " + h.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd O(Long l) throws Throwable {
        wm4.c("SyncAtrialFibrilWarn", "pull data by version start!");
        return L().b(new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(DBBaseResponse dBBaseResponse) throws Throwable {
        S((List) dBBaseResponse.getBody());
        h.remove(Long.valueOf(((DBAtrialFibrilWarn) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), h, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(List<DBAtrialFibrilWarn> list, Long l) {
        for (DBAtrialFibrilWarn dBAtrialFibrilWarn : list) {
            dBAtrialFibrilWarn.setSsoid(this.b);
            dBAtrialFibrilWarn.setSyncStatus(1);
            dBAtrialFibrilWarn.setModifiedTimestamp(l.longValue());
            dBAtrialFibrilWarn.setUpdated(0);
        }
        this.f.b(list);
    }

    private void R(List<DBAtrialFibrilWarn> list) {
        wm4.a("SyncAtrialFibrilWarn", "pushData start");
        L().a(list).D0(s2m.b()).subscribe(new b(list));
    }

    private void S(List<DBAtrialFibrilWarn> list) {
        wm4.c("SyncAtrialFibrilWarn", "saveDownloadData enter!");
        if (l80.b(list)) {
            wm4.d("SyncAtrialFibrilWarn", "saveDownloadData data is null or empty!");
            return;
        }
        for (DBAtrialFibrilWarn dBAtrialFibrilWarn : list) {
            dBAtrialFibrilWarn.setSsoid(this.b);
            dBAtrialFibrilWarn.setSyncStatus(1);
        }
        new yq0().d(list);
    }

    public static /* synthetic */ boolean z(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncAtrialFibrilWarn", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new crd())).longValue();
        return true;
    }

    public final br0 L() {
        return (br0) k3h.b(br0.class);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncAtrialFibrilWarn", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jK = K();
        final long[] jArr = {jK};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jK, 0);
        io.reactivex.rxjava3.disposables.a aVar = this.g;
        if (aVar != null && !aVar.isDisposed()) {
            this.g.dispose();
        }
        L().c(pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.r0m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return a1m.z(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.s0m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return a1m.B((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.t0m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return a1m.C(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.u0m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.v0m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.N((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.w0m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return a1m.E((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.x0m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.O((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.y0m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return a1m.A((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.z0m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.P((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "ATRIAL_FIBRIL_WARN";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncAtrialFibrilWarn", "pushData() enter!");
        long j = 0;
        do {
            List<DBAtrialFibrilWarn> listM = M(j);
            if (l80.b(listM)) {
                wm4.c("SyncAtrialFibrilWarn", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listM, 300).iterator();
                while (it.hasNext()) {
                    R((List) it.next());
                }
                int size = listM.size();
                long dataCreatedTimestamp = listM.get(size - 1).getDataCreatedTimestamp();
                wm4.c("SyncAtrialFibrilWarn", "pushData startTimestamp:" + dataCreatedTimestamp);
                i = size;
                j = dataCreatedTimestamp;
            }
        } while (i >= 5000);
    }
}
