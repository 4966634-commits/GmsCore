package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBHeartRate;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class m7m extends t2m<PullSportHealthDataRspBody<DBHeartRate>> {
    public final y39 o;

    public class a implements bed<DBBaseResponse<List<DBHeartRate>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<DBHeartRate>> dBBaseResponse) {
            wm4.a("SyncHeartRateStateData", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncHeartRateStateData", "onComplete enter!");
            m7m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncHeartRateStateData", "onError: " + th.getMessage());
            m7m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NotNull io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class b extends um4<Long> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncHeartRateStateData", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(Long l) {
            wm4.c("SyncHeartRateStateData", "pushData success: " + l);
            m7m.this.s0(this.i, l);
        }
    }

    public class c extends um4<List<DBHeartRate>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public c(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncHeartRateStateData", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<DBHeartRate> list) {
            wm4.c("SyncHeartRateStateData", "pullDataByTime success!");
            m7m.this.v0(list);
            m7m.this.u0(list);
            m7m.this.c.a(this.i, this.j);
        }
    }

    public m7m(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = this.d.Y();
    }

    public static /* synthetic */ boolean Z(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHeartRateStateData", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    public static /* synthetic */ udd c0(CopyOnWriteArrayList copyOnWriteArrayList, List list) {
        wm4.c("SyncHeartRateStateData", "old unSync versionList: " + copyOnWriteArrayList);
        return ocd.X(copyOnWriteArrayList);
    }

    public static /* synthetic */ boolean d0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncHeartRateStateData", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean f0(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncHeartRateStateData", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new crd())).longValue();
        return true;
    }

    public static /* synthetic */ boolean g0(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    private long m0() {
        return Math.max(i(this.o.h(this.b, w(), System.currentTimeMillis())), getEarliestVersion());
    }

    private List<DBHeartRate> o0(long j) {
        List<DBHeartRate> listE = this.o.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncHeartRateStateData", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(CopyOnWriteArrayList copyOnWriteArrayList, List list) throws Throwable {
        if (l80.b(list)) {
            return;
        }
        l(list, copyOnWriteArrayList);
        this.c.e(copyOnWriteArrayList, this, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd q0(Long l) throws Throwable {
        wm4.c("SyncHeartRateStateData", "pull data by version start!");
        return n0().g(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(CopyOnWriteArrayList copyOnWriteArrayList, DBBaseResponse dBBaseResponse) throws Throwable {
        u0((List) dBBaseResponse.getBody());
        copyOnWriteArrayList.remove(Long.valueOf(((DBHeartRate) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), copyOnWriteArrayList, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0(List<DBHeartRate> list, Long l) {
        for (DBHeartRate dBHeartRate : list) {
            dBHeartRate.setSsoid(this.b);
            dBHeartRate.setSyncStatus(1);
            dBHeartRate.setModifiedTimestamp(l.longValue());
            dBHeartRate.setUpdated(0);
        }
        this.o.b(list);
    }

    private void t0(List<DBHeartRate> list) {
        n0().d(list).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(List<DBHeartRate> list) {
        if (l80.b(list)) {
            wm4.d("SyncHeartRateStateData", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHeartRateStateData", "saveDownloadData list: " + list);
        for (DBHeartRate dBHeartRate : list) {
            dBHeartRate.setSyncStatus(1);
            dBHeartRate.setSsoid(this.b);
        }
        if (Objects.equals(qm.a.b(), this.b) && !this.b.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            new t79().d(list);
            uck.b(1008).a(new ArrayList(list), false);
            return;
        }
        this.o.a(list);
        wm4.c("SyncHeartRateStateData", "saveDownloadData friend data");
        if (h55.r(list.get(0).getDataCreatedTimestamp()) == h55.r(System.currentTimeMillis())) {
            z12.f(this.a, 9, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(List<DBHeartRate> list) {
        if (l80.b(list)) {
            return;
        }
        Iterator<DBHeartRate> it = list.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncHeartRateStateData", "pullDataByVersion begin!");
        final int[] iArr = {0};
        final CopyOnWriteArrayList<Long> copyOnWriteArrayListN = n();
        long jM0 = m0();
        final long[] jArr = {jM0};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jM0, 0);
        n0().a(getVirtualSsoid(), getEncryptedFriendSsoid(), pullHealthDataVersionParamsNew).L(new vse() { // from class: com.oplus.aiunit.vision.d7m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return m7m.f0(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.e7m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return m7m.d0((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.f7m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return m7m.g0(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.g7m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.h7m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.p0(copyOnWriteArrayListN, (List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.i7m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return m7m.c0(copyOnWriteArrayListN, (List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.j7m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.q0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.k7m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return m7m.Z((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.l7m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.r0(copyOnWriteArrayListN, (DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        if (W(j)) {
            wm4.c("SyncHeartRateStateData", "pullDataByTime family start time is less!");
        } else {
            n0().b(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullSportHealthDataTimeParams(j, j2)).f(new c(j, j2));
        }
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "HEART_RATE_DETAIL";
    }

    public final q99 n0() {
        return (q99) k3h.b(q99.class);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncHeartRateStateData", "pushData() enter!");
        long j = 0;
        do {
            List<DBHeartRate> listO0 = o0(j);
            if (l80.b(listO0)) {
                wm4.c("SyncHeartRateStateData", "have not detail data to upload");
                i = 0;
            } else {
                Iterator it = v(listO0, 300).iterator();
                while (it.hasNext()) {
                    t0((List) it.next());
                }
                int size = listO0.size();
                long dataCreatedTimestamp = listO0.get(size - 1).getDataCreatedTimestamp();
                wm4.c("SyncHeartRateStateData", "pushData startTimestamp:" + dataCreatedTimestamp);
                i = size;
                j = dataCreatedTimestamp;
            }
        } while (i >= 5000);
    }
}
