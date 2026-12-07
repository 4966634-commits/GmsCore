package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBHealthOriginData;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class x5m extends v8 {
    public static CopyOnWriteArrayList<Long> g;
    public final my8 f = this.d.U();

    public class a implements bed<List<DBHealthOriginData>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(List<DBHealthOriginData> list) {
            wm4.a("SyncHealthOriginData", "onNext pullSportHealthDetailDataRspBody: " + list);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncHealthOriginData", "onComplete enter!");
            x5m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncHealthOriginData", "onError: " + th.getMessage());
            x5m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncHealthOriginData", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<Long> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncHealthOriginData", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(Long l) {
            wm4.c("SyncHealthOriginData", "pushData success: " + l);
            x5m.this.R(this.i, l);
        }
    }

    public x5m() {
        g = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ List A(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHealthOriginData", "map apply enter!");
        return (List) dBBaseResponse.getBody();
    }

    public static /* synthetic */ boolean B(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHealthOriginData", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean C(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ udd D(List list) {
        wm4.c("SyncHealthOriginData", "old unSync versionList: " + g.toString());
        return ocd.X(g);
    }

    public static /* synthetic */ udd G(List list) {
        wm4.c("SyncHealthOriginData", "flatMapObservable ObservableSource enter! ");
        return ocd.X(list);
    }

    public static /* synthetic */ boolean I(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncHealthOriginData", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    private long L() {
        return h(this.f.h(this.b, u(), System.currentTimeMillis()));
    }

    private List<DBHealthOriginData> N(long j) {
        List<DBHealthOriginData> listE = this.f.e(j, System.currentTimeMillis(), 200, 0, this.b);
        wm4.a("SyncHealthOriginData", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, g);
        }
        n2m.b(m(), g, this.b);
        wm4.c("SyncHealthOriginData", "old unSync versionList: " + g.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd Q(Long l) throws Throwable {
        wm4.c("SyncHealthOriginData", "pull data by version start!");
        return M().i(new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(List<DBHealthOriginData> list, Long l) {
        for (DBHealthOriginData dBHealthOriginData : list) {
            dBHealthOriginData.setSsoid(this.b);
            dBHealthOriginData.setSyncStatus(1);
            dBHealthOriginData.setModifiedTimestamp(l.longValue());
        }
        this.f.b(list);
    }

    private void S(List<DBHealthOriginData> list) {
        wm4.c("SyncHealthOriginData", "pushData start!");
        wm4.a("SyncHealthOriginData", "pushData resReq: " + list);
        M().j(list).D0(s2m.b()).subscribe(new b(list));
    }

    private void T(List<DBHealthOriginData> list) {
        if (l80.b(list)) {
            wm4.d("SyncHealthOriginData", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHealthOriginData", "saveDownloadData list: " + list);
        yy8 yy8Var = new yy8();
        for (DBHealthOriginData dBHealthOriginData : list) {
            dBHealthOriginData.setSyncStatus(1);
            dBHealthOriginData.setSsoid(this.b);
        }
        yy8Var.d(list);
    }

    public static /* synthetic */ boolean z(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHealthOriginData", "pullData pull data errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && !l80.b((List) dBBaseResponse.getBody());
    }

    public final duj M() {
        return (duj) k3h.b(duj.class);
    }

    public final /* synthetic */ void O(List list) throws Throwable {
        wm4.c("SyncHealthOriginData", "saveDownloadData enter!");
        T(list);
        g.remove(Long.valueOf(((DBHealthOriginData) list.get(0)).getModifiedTimestamp()));
        n2m.b(m(), g, this.b);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncHealthOriginData", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jL = L();
        final long[] jArr = {jL};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jL, 0);
        M().d(pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.m5m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return x5m.I(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.p5m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return x5m.B((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.q5m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return x5m.C(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.r5m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.s5m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.P((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.t5m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return x5m.D((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.u5m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.Q((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.v5m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return x5m.z((DBBaseResponse) obj);
            }
        }).R0().p(new g98() { // from class: com.oplus.aiunit.vision.w5m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return x5m.G((List) obj);
            }
        }).e0(new g98() { // from class: com.oplus.aiunit.vision.n5m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return x5m.A((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.o5m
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
        return "ORIGIN_DETAIL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncHealthOriginData", "pushData() enter!");
        long j = 0;
        do {
            List<DBHealthOriginData> listN = N(j);
            if (l80.b(listN)) {
                wm4.c("SyncHealthOriginData", "have not detail data to upload");
                i = 0;
            } else {
                Iterator it = v(listN, 300).iterator();
                while (it.hasNext()) {
                    S((List) it.next());
                }
                int size = listN.size();
                long startTimestamp = listN.get(size - 1).getStartTimestamp();
                wm4.c("SyncHealthOriginData", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 200);
    }
}
