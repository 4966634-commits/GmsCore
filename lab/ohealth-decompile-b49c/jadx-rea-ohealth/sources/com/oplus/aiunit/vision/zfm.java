package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.stress.DBStress;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBodyNew;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class zfm extends t2m<PullSportHealthDataRspBody<DBStress>> {
    public final lil o;

    public class a implements bed<DBBaseResponse<List<DBStress>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<DBStress>> dBBaseResponse) {
            wm4.a("SyncStressData", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncStressData", "onComplete enter!");
            zfm.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncStressData", "onError: " + th.getMessage());
            zfm.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NotNull io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class b extends um4<PushSportHealthDataRspBodyNew> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncStressData", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBodyNew pushSportHealthDataRspBodyNew) {
            wm4.c("SyncStressData", "pushData success: " + pushSportHealthDataRspBodyNew.getModifiedTimestamp());
            zfm.this.s0(this.i, pushSportHealthDataRspBodyNew);
        }
    }

    public class c extends um4<List<DBStress>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public c(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncStressData", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<DBStress> list) {
            wm4.c("SyncStressData", "pullDataByTime success!");
            zfm.this.v0(list);
            zfm.this.u0(list);
            zfm.this.c.a(this.i, this.j);
        }
    }

    public zfm(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = AppDatabase.M(this.a).U0();
    }

    public static /* synthetic */ udd Y(CopyOnWriteArrayList copyOnWriteArrayList, List list) {
        wm4.c("SyncStressData", "old unSync versionList: " + copyOnWriteArrayList);
        return ocd.X(copyOnWriteArrayList);
    }

    public static /* synthetic */ boolean Z(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncStressData", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean b0(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean c0(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncStressData", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new crd())).longValue();
        return true;
    }

    public static /* synthetic */ boolean f0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncStressData", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    private long m0() {
        return Math.max(i(this.o.h(this.b, w(), System.currentTimeMillis())), getEarliestVersion());
    }

    private List<DBStress> o0(long j) {
        List<DBStress> listE = this.o.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncStressData", "getUploadData ssoid: " + this.b);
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
        wm4.c("SyncStressData", "pull data by version start!");
        return n0().c(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(CopyOnWriteArrayList copyOnWriteArrayList, DBBaseResponse dBBaseResponse) throws Throwable {
        u0((List) dBBaseResponse.getBody());
        copyOnWriteArrayList.remove(Long.valueOf(((DBStress) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), copyOnWriteArrayList, this.b);
    }

    private void t0(List<DBStress> list) {
        wm4.c("SyncStressData", "pushData start!");
        wm4.a("SyncStressData", "pushData resReq: " + list.toString());
        n0().f(list).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(List<DBStress> list) {
        if (l80.b(list)) {
            wm4.d("SyncStressData", "saveDownloadData data is null or empty!");
            return;
        }
        for (DBStress dBStress : list) {
            dBStress.setSyncStatus(1);
            dBStress.setSsoid(this.b);
        }
        if (Objects.equals(qm.a.b(), this.b) && !this.b.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            new tnl().d(list);
            uck.b(1017).a(new ArrayList(list), false);
            return;
        }
        this.o.a(list);
        wm4.c("SyncStressData", "saveDownloadData friend data");
        if (h55.r(list.get(0).getDataCreatedTimestamp()) == h55.r(System.currentTimeMillis())) {
            z12.f(this.a, 11, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(List<DBStress> list) {
        if (l80.b(list)) {
            return;
        }
        Iterator<DBStress> it = list.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        final int[] iArr = {0};
        final CopyOnWriteArrayList<Long> copyOnWriteArrayListN = n();
        long jM0 = m0();
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jM0, 0);
        final long[] jArr = {jM0};
        n0().b(getVirtualSsoid(), getEncryptedFriendSsoid(), pullHealthDataVersionParamsNew).L(new vse() { // from class: com.oplus.aiunit.vision.qfm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return zfm.c0(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.rfm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return zfm.Z((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.sfm
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return zfm.b0(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.tfm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.ufm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.p0(copyOnWriteArrayListN, (List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.vfm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return zfm.Y(copyOnWriteArrayListN, (List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.wfm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.q0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.xfm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return zfm.f0((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.yfm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.r0(copyOnWriteArrayListN, (DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        if (W(j)) {
            wm4.c("SyncStressData", "pullDataByTime family start time is less!");
        } else {
            n0().a(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullSportHealthDataTimeParams(j, j2)).f(new c(j, j2));
        }
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "STRESS_DETAIL";
    }

    public final zol n0() {
        return (zol) k3h.b(zol.class);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncStressData", "pushData() enter!");
        long j = 0;
        do {
            List<DBStress> listO0 = o0(j);
            if (l80.b(listO0)) {
                wm4.c("SyncStressData", "have not sport detail data to upload");
                i = 0;
            } else {
                Iterator it = v(listO0, 300).iterator();
                while (it.hasNext()) {
                    t0((List) it.next());
                }
                int size = listO0.size();
                long startTimestamp = listO0.get(size - 1).getStartTimestamp();
                wm4.c("SyncStressData", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }

    public final void s0(List<DBStress> list, PushSportHealthDataRspBodyNew pushSportHealthDataRspBodyNew) {
        for (DBStress dBStress : list) {
            dBStress.setSsoid(this.b);
            dBStress.setSyncStatus(1);
            dBStress.setModifiedTimestamp(pushSportHealthDataRspBodyNew.getModifiedTimestamp());
            dBStress.setUpdated(0);
        }
        this.o.b(list);
    }
}
