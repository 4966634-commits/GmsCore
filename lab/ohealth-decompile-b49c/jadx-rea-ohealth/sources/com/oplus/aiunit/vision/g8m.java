package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.snore.DBHrvData;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.HrvCloudData;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class g8m extends v8 {
    public final oi9 f = AppDatabase.M(this.a).c0();

    public class a implements bed<DBBaseResponse<List<HrvCloudData>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<HrvCloudData>> dBBaseResponse) {
            wm4.a("SyncHrvData", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncHrvData", "onComplete enter!");
            g8m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncHrvData", "onError: " + th.getMessage());
            g8m.this.s();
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
            wm4.b("SyncHrvData", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncHrvData", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            g8m.this.S(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<List<HrvCloudData>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public c(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncHrvData", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<HrvCloudData> list) {
            wm4.c("SyncHrvData", "pullDataByTime success!");
            g8m.this.V(list);
            g8m.this.U(list);
            g8m.this.c.a(this.i, this.j);
        }
    }

    public static /* synthetic */ boolean B(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHrvData", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    public static /* synthetic */ udd C(CopyOnWriteArrayList copyOnWriteArrayList, List list) {
        wm4.c("SyncHrvData", "old unSync versionList: " + copyOnWriteArrayList);
        return ocd.X(copyOnWriteArrayList);
    }

    public static /* synthetic */ boolean D(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHrvData", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean G(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    private long M() {
        return i(this.f.h(this.b, w(), System.currentTimeMillis()));
    }

    private List<DBHrvData> O(long j) {
        List<DBHrvData> listE = this.f.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncHrvData", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(CopyOnWriteArrayList copyOnWriteArrayList, List list) throws Throwable {
        if (l80.b(list)) {
            return;
        }
        l(list, copyOnWriteArrayList);
        this.c.e(copyOnWriteArrayList, this, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd Q(Long l) throws Throwable {
        wm4.c("SyncHrvData", "pull data by version start!");
        return N().d(new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(CopyOnWriteArrayList copyOnWriteArrayList, DBBaseResponse dBBaseResponse) throws Throwable {
        U((List) dBBaseResponse.getBody());
        copyOnWriteArrayList.remove(Long.valueOf(((HrvCloudData) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), copyOnWriteArrayList, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(List<DBHrvData> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        for (DBHrvData dBHrvData : list) {
            dBHrvData.setSsoid(this.b);
            dBHrvData.setSyncStatus(1);
            dBHrvData.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
            dBHrvData.setUpdated(0);
        }
        this.f.b(list);
    }

    private void T(List<DBHrvData> list) {
        wm4.c("SyncHrvData", "pushData start!");
        wm4.a("SyncHrvData", "pushData resReq: " + list.toString());
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (DBHrvData dBHrvData : list) {
            HrvCloudData hrvCloudData = new HrvCloudData();
            hrvCloudData.setClientDataId(dBHrvData.getClientDataId());
            hrvCloudData.setDeviceUniqueId(dBHrvData.getDeviceUniqueId());
            hrvCloudData.setStartTimestamp(dBHrvData.getStartTimestamp());
            hrvCloudData.setEndTimestamp(dBHrvData.getTimestamp());
            hrvCloudData.setHeartRateVarValue(dBHrvData.getHrvValue());
            hrvCloudData.setMetadata(dBHrvData.getMetadata());
            hrvCloudData.setDataCreatedTimestamp(dBHrvData.getStartTimestamp());
            hrvCloudData.setDisplay(dBHrvData.getDisplay());
            hrvCloudData.setUpdated(dBHrvData.getUpdated());
            copyOnWriteArrayList.add(hrvCloudData);
        }
        N().a(copyOnWriteArrayList).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(List<HrvCloudData> list) {
        if (l80.b(list)) {
            wm4.d("SyncHrvData", "saveDownloadData data is null or empty!");
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (HrvCloudData hrvCloudData : list) {
            DBHrvData dBHrvData = new DBHrvData();
            dBHrvData.setClientDataId(hrvCloudData.getClientDataId());
            dBHrvData.setHrvValue(hrvCloudData.getHeartRateVarValue());
            dBHrvData.setDeviceUniqueId(hrvCloudData.getDeviceUniqueId());
            dBHrvData.setDisplay(hrvCloudData.getDisplay());
            dBHrvData.setEndTimestamp(hrvCloudData.getEndTimestamp());
            dBHrvData.setMetadata(hrvCloudData.getMetadata());
            dBHrvData.setStartTimestamp(hrvCloudData.getStartTimestamp());
            dBHrvData.setModifiedTimestamp(hrvCloudData.getModifiedTimestamp());
            dBHrvData.setUpdated(hrvCloudData.getUpdated());
            dBHrvData.setSyncStatus(1);
            dBHrvData.setSsoid(this.b);
            copyOnWriteArrayList.add(dBHrvData);
        }
        new uj9().d(copyOnWriteArrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(List<HrvCloudData> list) {
        if (l80.b(list)) {
            return;
        }
        Iterator<HrvCloudData> it = list.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    public static /* synthetic */ boolean z(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null) {
            wm4.c("SyncHrvData", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new crd())).longValue();
        return true;
    }

    public final erd N() {
        return (erd) k3h.b(erd.class);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        final int[] iArr = {0};
        final CopyOnWriteArrayList<Long> copyOnWriteArrayListN = n();
        long jM = M();
        final long[] jArr = {jM};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jM, 0);
        N().c(pullHealthDataVersionParamsNew).L(new vse() { // from class: com.oplus.aiunit.vision.x7m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return g8m.z(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.y7m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return g8m.D((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.z7m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return g8m.G(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.a8m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.b8m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.P(copyOnWriteArrayListN, (List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.c8m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g8m.C(copyOnWriteArrayListN, (List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.d8m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.Q((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.e8m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return g8m.B((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.f8m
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
        return "HRV_DATA";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncHrvData", "pushData() enter!");
        long j = 0;
        do {
            List<DBHrvData> listO = O(j);
            if (l80.b(listO)) {
                wm4.c("SyncHrvData", "have not sport detail data to upload");
                i = 0;
            } else {
                Iterator it = v(listO, 300).iterator();
                while (it.hasNext()) {
                    T((List) it.next());
                }
                int size = listO.size();
                long startTimestamp = listO.get(size - 1).getStartTimestamp();
                wm4.c("SyncHrvData", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
