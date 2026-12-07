package com.oplus.aiunit.vision;

import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.DeleteSportHealthDataPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullSportDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullSportDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushOneTimeSportDataParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNew;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class e9m extends t2m<PullSportHealthDataRspBody<DBOneTimeSport>> {
    public static CopyOnWriteArrayList<Long> s;
    public final dhd o;
    public final x1i p;
    public final ku7 q;
    public boolean r;

    public class a implements bed<DBBaseResponse<PullSportHealthDataRspBody<DBOneTimeSport>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(DBBaseResponse<PullSportHealthDataRspBody<DBOneTimeSport>> dBBaseResponse) {
            wm4.a("SyncOneTimeSport", "onNext pullSportTrackRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncOneTimeSport", "onComplete enter!");
            z12.e(e9m.this.a, 2);
            e9m.this.x();
            if (e9m.this.r) {
                z12.t(e9m.this.a);
                e9m.this.r = false;
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncOneTimeSport", "onError: " + th.getMessage());
            e9m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncOneTimeSport", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncOneTimeSport", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncOneTimeSport", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            e9m.this.v0(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<Object> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncOneTimeSport", "delete onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("SyncOneTimeSport", "delete success!");
        }
    }

    public class d extends um4<PullSportHealthDataRspBody<DBOneTimeSport>> {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncOneTimeSport", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PullSportHealthDataRspBody<DBOneTimeSport> pullSportHealthDataRspBody) {
            wm4.b("SyncOneTimeSport", "pullDataByTime success!");
            e9m.this.x0(pullSportHealthDataRspBody);
        }
    }

    public e9m(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.r = false;
        this.o = this.d.S0();
        this.p = new x1i();
        this.q = new ku7();
        s = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean Y(int[] iArr, PullSportDataVersionParamsNew pullSportDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullSportDataVersionParamsNew.setModifiedTime(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean Z(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncOneTimeSport", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((PullSportHealthDataRspBody) dBBaseResponse.getBody()).getResultList() == null || ((PullSportHealthDataRspBody) dBBaseResponse.getBody()).getResultList().isEmpty()) ? false : true;
    }

    public static /* synthetic */ boolean b0(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNew) dBBaseResponse.getBody()).getModifiedTime())) {
            wm4.c("SyncOneTimeSport", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNew) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNew) dBBaseResponse.getBody()).getModifiedTime(), new wzl())).longValue();
        return true;
    }

    public static /* synthetic */ boolean c0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncOneTimeSport", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ udd d0(List list) {
        wm4.c("SyncOneTimeSport", "old unSync versionList: " + s.toString());
        return ocd.X(s);
    }

    private long p0() {
        return Math.max(this.o.c(this.b), getEarliestVersion());
    }

    private List<DBOneTimeSport> r0(long j) {
        List<DBOneTimeSport> listE = this.o.e(j, System.currentTimeMillis(), 20, 0, this.b);
        wm4.a("SyncOneTimeSport", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, s);
        }
        n2m.b(m(), s, this.b);
        wm4.c("SyncOneTimeSport", "old unSync versionList: " + s.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd t0(Long l) throws Throwable {
        wm4.c("SyncOneTimeSport", "pull data by version start!");
        return q0().d(new PullSportDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(DBBaseResponse dBBaseResponse) throws Throwable {
        x0((PullSportHealthDataRspBody) dBBaseResponse.getBody());
        s.remove(Long.valueOf(((DBOneTimeSport) ((PullSportHealthDataRspBody) dBBaseResponse.getBody()).getResultList().get(0)).getModifiedTime()));
        n2m.b(m(), s, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(List<DBOneTimeSport> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        HashMap map = new HashMap();
        long jA = w7a.INSTANCE.a().a(this.b, 1004);
        for (DBOneTimeSport dBOneTimeSport : list) {
            long oneTimeSportId = dBOneTimeSport.getOneTimeSportId();
            if (oneTimeSportId > 0 && dBOneTimeSport.getTimestamp() < jA) {
                map.put(Long.valueOf(oneTimeSportId), dBOneTimeSport);
            }
        }
        List<DBOneTimeSport> listN = this.o.n(new ArrayList(map.keySet()));
        for (DBOneTimeSport dBOneTimeSport2 : listN) {
            if (cgl.i(dBOneTimeSport2.getMetaData(), ((DBOneTimeSport) map.get(Long.valueOf(dBOneTimeSport2.getOneTimeSportId()))).getMetaData()) || cgl.i(dBOneTimeSport2.getData(), ((DBOneTimeSport) map.get(Long.valueOf(dBOneTimeSport2.getOneTimeSportId()))).getData())) {
                wm4.c("SyncOneTimeSport", "data updated by UI before push response. start:" + dBOneTimeSport2.getStartTimestamp());
            } else {
                dBOneTimeSport2.setSyncStatus(1);
                dBOneTimeSport2.setUpdated(0);
            }
            dBOneTimeSport2.setModifiedTime(pushSportHealthDataRspBody.getModifiedTime());
        }
        this.o.b(listN);
    }

    private void w0(List<DBOneTimeSport> list) {
        wm4.a("SyncOneTimeSport", "pushData start");
        q0().g(new PushOneTimeSportDataParams(list)).D0(mqh.d()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(PullSportHealthDataRspBody<DBOneTimeSport> pullSportHealthDataRspBody) {
        wm4.c("SyncOneTimeSport", "saveDownloadData enter!");
        if (pullSportHealthDataRspBody == null || l80.b(pullSportHealthDataRspBody.getResultList())) {
            wm4.d("SyncOneTimeSport", "saveDownloadData data is null or empty!");
            return;
        }
        List<DBOneTimeSport> resultList = pullSportHealthDataRspBody.getResultList();
        for (DBOneTimeSport dBOneTimeSport : resultList) {
            dBOneTimeSport.setSsoid(this.b);
            if (1 == dBOneTimeSport.getDel()) {
                List<DBOneTimeSport> listY = this.o.y(dBOneTimeSport.getClientDataId());
                this.d.a1().i(this.b, dBOneTimeSport.getDeviceUniqueId(), dBOneTimeSport.getStartTimestamp(), dBOneTimeSport.getTimestamp(), dBOneTimeSport.getSportMode());
                if (l80.b(listY)) {
                    dBOneTimeSport.setDisplay(2);
                    dBOneTimeSport.setSyncStatus(1);
                    y0(this.p, this.q, dBOneTimeSport);
                } else {
                    DBOneTimeSport dBOneTimeSport2 = listY.get(0);
                    dBOneTimeSport2.setDisplay(2);
                    dBOneTimeSport2.setModifiedTime(dBOneTimeSport.getModifiedTime());
                    dBOneTimeSport2.setDel(1);
                    this.o.r(dBOneTimeSport2);
                    cgl.G(Collections.singletonList(dBOneTimeSport2));
                    cgl.E(Collections.singletonList(dBOneTimeSport2));
                }
            } else {
                y0(this.p, this.q, dBOneTimeSport);
            }
        }
        uck.b(1004).a(new ArrayList(resultList), false);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncOneTimeSport", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jP0 = p0();
        final long[] jArr = {jP0};
        final PullSportDataVersionParamsNew pullSportDataVersionParamsNew = new PullSportDataVersionParamsNew(jP0, 0);
        q0().c(pullSportDataVersionParamsNew).L(new vse() { // from class: com.oplus.aiunit.vision.v8m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return e9m.b0(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.w8m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return e9m.c0((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.x8m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return e9m.Y(iArr, pullSportDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.y8m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNew) ((DBBaseResponse) obj).getBody()).getModifiedTime());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.z8m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.s0((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.a9m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return e9m.d0((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.b9m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.t0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.c9m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return e9m.Z((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.d9m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.u0((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        q0().d(new PullSportHealthDataTimeParams(j, j2)).D0(mqh.d()).subscribe(new d());
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "ONE_TIME_SPORT";
    }

    public void o0(List<DBOneTimeSport> list) {
        wm4.c("SyncOneTimeSport", "deleteSportTrackData() enter!");
        ArrayList arrayList = new ArrayList();
        Iterator<DBOneTimeSport> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClientDataId());
        }
        if (l80.b(arrayList)) {
            wm4.d("SyncOneTimeSport", "deleteSportTrackData() idList is empty!");
        } else {
            q0().a(new DeleteSportHealthDataPOJO(arrayList)).D0(mqh.d()).subscribe(new c());
        }
    }

    public final ajd q0() {
        return (ajd) k3h.b(ajd.class);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncOneTimeSport", "pushData() enter!");
        long j = 0;
        do {
            List<DBOneTimeSport> listR0 = r0(j);
            if (l80.b(listR0)) {
                wm4.c("SyncOneTimeSport", "have not stat data to upload");
                i = 0;
            } else {
                Iterator<DBOneTimeSport> it = listR0.iterator();
                while (it.hasNext()) {
                    w0(Collections.singletonList(it.next()));
                }
                int size = listR0.size();
                long startTimestamp = listR0.get(size - 1).getStartTimestamp() + 1;
                wm4.c("SyncOneTimeSport", "pushData startTimestamp+1:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 20);
    }

    public final void y0(x1i x1iVar, ku7 ku7Var, DBOneTimeSport dBOneTimeSport) {
        wm4.a("SyncOneTimeSport", "setSyncDoneAndMerge data: " + dBOneTimeSport);
        dBOneTimeSport.setSyncStatus(1);
        int sportMode = dBOneTimeSport.getSportMode();
        List listSingletonList = Collections.singletonList(dBOneTimeSport);
        if (!bfk.e(sportMode)) {
            x1iVar.d(listSingletonList);
        } else {
            ku7Var.d(listSingletonList);
            this.r = true;
        }
    }
}
