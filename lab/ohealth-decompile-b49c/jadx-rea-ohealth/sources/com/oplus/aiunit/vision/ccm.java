package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.store.merge.SleepMerge;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class ccm extends t2m<PullSportHealthDataRspBody<DBSleep>> {
    public final twi o;

    public class a implements bed<DBBaseResponse<List<DBSleep>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<DBSleep>> dBBaseResponse) {
            wm4.a("SyncSleepData", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncSleepData", "onComplete enter!");
            ccm.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncSleepData", "onError: " + th.getMessage());
            ccm.this.s();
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
            wm4.b("SyncSleepData", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(Long l) {
            wm4.c("SyncSleepData", "pushData success: " + l);
            ccm.this.s0(this.i, l);
        }
    }

    public class c extends um4<List<DBSleep>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public c(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncSleepData", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<DBSleep> list) {
            wm4.c("SyncSleepData", "pullDataByTime success!");
            ccm.this.v0(list);
            ccm.this.u0(list);
            ccm.this.c.a(this.i, this.j);
        }
    }

    public ccm(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = this.d.x0();
    }

    public static /* synthetic */ boolean Y(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean c0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncSleepData", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean d0(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncSleepData", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new crd())).longValue();
        return true;
    }

    public static /* synthetic */ udd e0(CopyOnWriteArrayList copyOnWriteArrayList, List list) {
        wm4.c("SyncSleepData", "old unSync versionList: " + copyOnWriteArrayList);
        return ocd.X(copyOnWriteArrayList);
    }

    public static /* synthetic */ boolean g0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncSleepData", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    private long m0() {
        return Math.max(i(this.o.h(this.b, w(), System.currentTimeMillis())), U());
    }

    private mfj n0() {
        return (mfj) k3h.b(mfj.class);
    }

    private List<DBSleep> o0(long j) {
        List<DBSleep> listE = this.o.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncSleepData", "getUploadData ssoid: " + this.b);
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
        wm4.c("SyncSleepData", "pull data by version start!");
        return n0().l(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(CopyOnWriteArrayList copyOnWriteArrayList, DBBaseResponse dBBaseResponse) throws Throwable {
        u0((List) dBBaseResponse.getBody());
        copyOnWriteArrayList.remove(Long.valueOf(((DBSleep) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), copyOnWriteArrayList, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0(List<DBSleep> list, Long l) {
        for (DBSleep dBSleep : list) {
            dBSleep.setSsoid(this.b);
            dBSleep.setSyncStatus(1);
            dBSleep.setModifiedTimestamp(l.longValue());
            dBSleep.setUpdated(0);
        }
        this.o.b(list);
    }

    private void t0(List<DBSleep> list) {
        wm4.c("SyncSleepData", "pushData start!");
        wm4.a("SyncSleepData", "pushData resReq: " + list.toString());
        n0().t(list).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(List<DBSleep> list) {
        if (l80.b(list)) {
            wm4.d("SyncSleepData", "saveDownloadData data is null or empty!");
            return;
        }
        for (DBSleep dBSleep : list) {
            dBSleep.setSyncStatus(1);
            dBSleep.setSsoid(this.b);
        }
        if (Objects.equals(qm.a.b(), this.b) && !this.b.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            new SleepMerge().d(list);
            if (list.get(0).getStartTimestamp() >= h55.q(System.currentTimeMillis())) {
                n80.b(1).a(list.get(0).getDeviceUniqueId(), h55.q(System.currentTimeMillis()), h55.p(System.currentTimeMillis()), false);
                return;
            }
            return;
        }
        this.o.a(list);
        wm4.c("SyncSleepData", "saveDownloadData friend data");
        if (h55.q(list.get(0).getStartTimestamp()) == h55.q(System.currentTimeMillis())) {
            z12.f(this.a, 3, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(List<DBSleep> list) {
        if (l80.b(list)) {
            return;
        }
        Iterator<DBSleep> it = list.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncSleepData", "pullDataByVersion begin!");
        final int[] iArr = {0};
        final CopyOnWriteArrayList<Long> copyOnWriteArrayListN = n();
        long jM0 = m0();
        final long[] jArr = {jM0};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jM0, 0);
        n0().f(getVirtualSsoid(), getEncryptedFriendSsoid(), pullHealthDataVersionParamsNew).L(new vse() { // from class: com.oplus.aiunit.vision.tbm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ccm.d0(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.ubm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ccm.c0((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.vbm
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return ccm.Y(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.wbm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.xbm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.p0(copyOnWriteArrayListN, (List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.ybm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ccm.e0(copyOnWriteArrayListN, (List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.zbm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.q0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.acm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ccm.g0((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.bcm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.r0(copyOnWriteArrayListN, (DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        if (X(j)) {
            wm4.c("SyncSleepData", "pullDataByTime family start time is less!");
        } else {
            n0().m(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullSportHealthDataTimeParams(j, j2)).subscribe(new c(j, j2));
        }
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "SLEEP_DETAIL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSleepData", "pushData() enter!");
        long j = 0;
        do {
            List<DBSleep> listO0 = o0(j);
            if (l80.b(listO0)) {
                wm4.c("SyncSleepData", "have not sport detail data to upload");
                i = 0;
            } else {
                Iterator it = v(listO0, 300).iterator();
                while (it.hasNext()) {
                    t0((List) it.next());
                }
                int size = listO0.size();
                long startTimestamp = listO0.get(size - 1).getStartTimestamp();
                wm4.c("SyncSleepData", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
