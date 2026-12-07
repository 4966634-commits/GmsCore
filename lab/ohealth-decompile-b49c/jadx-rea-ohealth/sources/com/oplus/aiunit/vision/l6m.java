package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBHearingHealth;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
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
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class l6m extends v8 {
    public final p09 f = AppDatabase.M(this.a).W();

    public class a implements bed<DBBaseResponse<List<DBHearingHealth>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<DBHearingHealth>> dBBaseResponse) {
            wm4.a("SyncHearingHealthData", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncHearingHealthData", "onComplete enter!");
            l6m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncHearingHealthData", "onError: " + th.getMessage());
            l6m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NotNull io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncHearingHealthData", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncHearingHealthData", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            l6m.this.S(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<List<DBHearingHealth>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public c(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncHearingHealthData", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<DBHearingHealth> list) {
            wm4.c("SyncHearingHealthData", "pullDataByTime success!");
            l6m.this.V(list);
            l6m.this.U(list);
            l6m.this.c.a(this.i, this.j);
        }
    }

    public static /* synthetic */ udd A(CopyOnWriteArrayList copyOnWriteArrayList, List list) {
        wm4.c("SyncHearingHealthData", "old unSync versionList: " + copyOnWriteArrayList);
        return ocd.X(copyOnWriteArrayList);
    }

    public static /* synthetic */ boolean B(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHearingHealthData", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean C(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncHearingHealthData", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new crd())).longValue();
        return true;
    }

    public static /* synthetic */ boolean D(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean F(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHearingHealthData", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    private long M() {
        return i(this.f.h(this.b, w(), System.currentTimeMillis()));
    }

    private List<DBHearingHealth> O(long j) {
        List<DBHearingHealth> listE = this.f.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncHearingHealthData", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd Q(Long l) throws Throwable {
        wm4.c("SyncHearingHealthData", "pull data by version start!");
        return N().d(new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(List<DBHearingHealth> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        for (DBHearingHealth dBHearingHealth : list) {
            dBHearingHealth.setSsoid(this.b);
            dBHearingHealth.setSyncStatus(1);
            dBHearingHealth.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
            dBHearingHealth.setUpdated(0);
        }
        this.f.b(list);
    }

    private void T(List<DBHearingHealth> list) {
        wm4.c("SyncHearingHealthData", "pushData start!");
        wm4.a("SyncHearingHealthData", "pushData resReq: " + list.toString());
        N().a(list).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(List<DBHearingHealth> list) {
        if (l80.b(list)) {
            wm4.d("SyncHearingHealthData", "saveDownloadData data is null or empty!");
            return;
        }
        for (DBHearingHealth dBHearingHealth : list) {
            dBHearingHealth.setSyncStatus(1);
            dBHearingHealth.setSsoid(this.b);
        }
        this.f.a(list);
        uck.b(1038).a(new ArrayList(list), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(List<DBHearingHealth> list) {
        if (l80.b(list)) {
            return;
        }
        Iterator<DBHearingHealth> it = list.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    public final p19 N() {
        return (p19) k3h.b(p19.class);
    }

    public final /* synthetic */ void P(CopyOnWriteArrayList copyOnWriteArrayList, List list) throws Throwable {
        if (l80.b(list)) {
            return;
        }
        l(list, copyOnWriteArrayList);
        this.c.e(copyOnWriteArrayList, this, this.b);
    }

    public final /* synthetic */ void R(CopyOnWriteArrayList copyOnWriteArrayList, DBBaseResponse dBBaseResponse) throws Throwable {
        U((List) dBBaseResponse.getBody());
        copyOnWriteArrayList.remove(Long.valueOf(((DBHearingHealth) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), copyOnWriteArrayList, this.b);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        final int[] iArr = {0};
        final CopyOnWriteArrayList<Long> copyOnWriteArrayListN = n();
        long jM = M();
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jM, 0);
        final long[] jArr = {jM};
        N().c(pullHealthDataVersionParamsNew).L(new vse() { // from class: com.oplus.aiunit.vision.c6m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return l6m.C(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.d6m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return l6m.B((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.e6m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return l6m.D(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.f6m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.g6m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.P(copyOnWriteArrayListN, (List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.h6m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return l6m.A(copyOnWriteArrayListN, (List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.i6m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.Q((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.j6m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return l6m.F((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.k6m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.R(copyOnWriteArrayListN, (DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        N().f(new PullSportHealthDataTimeParams(j, j2)).subscribe(new c(j, j2));
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "HEARING_HEALTH_DETAIL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncHearingHealthData", "pushData() enter!");
        long j = 0;
        do {
            List<DBHearingHealth> listO = O(j);
            if (l80.b(listO)) {
                wm4.c("SyncHearingHealthData", "have not sport detail data to upload");
                i = 0;
            } else {
                Iterator it = v(listO, 300).iterator();
                while (it.hasNext()) {
                    T((List) it.next());
                }
                int size = listO.size();
                long startTimestamp = listO.get(size - 1).getStartTimestamp();
                wm4.c("SyncHearingHealthData", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
