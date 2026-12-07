package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBHeartRateWarning;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class w7m extends t2m<PullSportHealthDataRspBody<DBHeartRateWarning>> {
    public static CopyOnWriteArrayList<Long> p;
    public final ma9 o;

    public class a implements bed<DBBaseResponse<List<DBHeartRateWarning>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<DBHeartRateWarning>> dBBaseResponse) {
            wm4.a("SyncHeartRateWarning", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncHeartRateWarning", "onComplete enter!");
            w7m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncHeartRateWarning", "onError: " + th.getMessage());
            w7m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NotNull io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncHeartRateWarning", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<Long> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncHeartRateWarning", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(Long l) {
            wm4.c("SyncHeartRateWarning", "pushData success: " + l);
            w7m.this.r0(this.i, l);
        }
    }

    public w7m(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = this.d.b0();
        p = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean Z(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncHeartRateWarning", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    public static /* synthetic */ udd b0(List list) {
        wm4.c("SyncHeartRateWarning", "old unSync versionList: " + p.toString());
        return ocd.X(p);
    }

    public static /* synthetic */ boolean c0(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean f0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHeartRateWarning", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    public static /* synthetic */ boolean g0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHeartRateWarning", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    private long k0() {
        return Math.max(this.o.c(this.b), getEarliestVersion());
    }

    private q99 l0() {
        return (q99) k3h.b(q99.class);
    }

    private List<DBHeartRateWarning> m0(long j) {
        List<DBHeartRateWarning> listE = this.o.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncHeartRateWarning", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, p);
        }
        n2m.b(m(), p, this.b);
        wm4.c("SyncHeartRateWarning", "old unSync versionList: " + p.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd o0(Long l) throws Throwable {
        wm4.c("SyncHeartRateWarning", "pull data by version start!");
        return l0().i(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(DBBaseResponse dBBaseResponse) throws Throwable {
        t0((List) dBBaseResponse.getBody());
        p.remove(Long.valueOf(((DBHeartRateWarning) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), p, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(List<DBHeartRateWarning> list, Long l) {
        for (DBHeartRateWarning dBHeartRateWarning : list) {
            dBHeartRateWarning.setSsoid(this.b);
            dBHeartRateWarning.setSyncStatus(1);
            dBHeartRateWarning.setModifiedTimestamp(l.longValue());
            dBHeartRateWarning.setUpdated(0);
        }
        this.o.b(list);
    }

    private void s0(List<DBHeartRateWarning> list) {
        wm4.c("SyncHeartRateWarning", "pushData start!");
        wm4.a("SyncHeartRateWarning", "pushData resReq: " + list.toString());
        l0().c(list).D0(s2m.b()).subscribe(new b(list));
    }

    private void t0(List<DBHeartRateWarning> list) {
        if (l80.b(list)) {
            wm4.d("SyncHeartRateWarning", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHeartRateWarning", "saveDownloadData list: " + list);
        for (DBHeartRateWarning dBHeartRateWarning : list) {
            dBHeartRateWarning.setSyncStatus(1);
            dBHeartRateWarning.setSsoid(this.b);
        }
        if (Objects.equals(qm.a.b(), this.b) && !this.b.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            q0(list);
        } else {
            this.o.a(list);
            wm4.c("SyncHeartRateWarning", "saveDownloadData friend data");
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncHeartRateWarning", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jK0 = k0();
        final long[] jArr = {jK0};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jK0, 0);
        l0().f(getVirtualSsoid(), getEncryptedFriendSsoid(), pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.n7m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return w7m.Z(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.o7m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return w7m.g0((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.p7m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return w7m.c0(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.q7m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.r7m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.n0((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.s7m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return w7m.b0((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.t7m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.o0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.u7m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return w7m.f0((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.v7m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.p0((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
    }

    public final List<Long> j0(List<DBHeartRateWarning> list) {
        long jMin = Long.MAX_VALUE;
        long jMax = 0;
        for (DBHeartRateWarning dBHeartRateWarning : list) {
            jMin = Math.min(jMin, dBHeartRateWarning.getStartTimestamp());
            jMax = Math.max(jMax, dBHeartRateWarning.getStartTimestamp());
        }
        if (jMin > jMax) {
            return null;
        }
        return this.o.h(this.b, jMin, jMax);
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "HEART_RATE_WARNING";
    }

    public final void q0(List<DBHeartRateWarning> list) {
        List<Long> listJ0 = j0(list);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ab9 ab9Var = new ab9();
        for (DBHeartRateWarning dBHeartRateWarning : list) {
            if (listJ0 == null || !listJ0.contains(Long.valueOf(dBHeartRateWarning.getStartTimestamp()))) {
                arrayList.add(dBHeartRateWarning);
            } else {
                arrayList2.add(dBHeartRateWarning);
            }
        }
        ab9Var.d(arrayList2);
        this.o.a(arrayList);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncHeartRateWarning", "pushData() enter!");
        long j = 0;
        do {
            List<DBHeartRateWarning> listM0 = m0(j);
            if (l80.b(listM0)) {
                wm4.c("SyncHeartRateWarning", "have not detail data to upload");
                i = 0;
            } else {
                Iterator it = v(listM0, 300).iterator();
                while (it.hasNext()) {
                    s0((List) it.next());
                }
                int size = listM0.size();
                long startTimestamp = listM0.get(size - 1).getStartTimestamp();
                wm4.c("SyncHeartRateWarning", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
