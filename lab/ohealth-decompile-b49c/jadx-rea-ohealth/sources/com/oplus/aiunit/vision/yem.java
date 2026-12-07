package com.oplus.aiunit.vision;

import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBSpo2Warning;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.Spo2WarningPOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class yem extends t2m<PullSportHealthDataRspBody<Spo2WarningPOJO>> {
    public static CopyOnWriteArrayList<Long> p;
    public final mxj o;

    public class a implements bed<DBBaseResponse<List<Spo2WarningPOJO>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<Spo2WarningPOJO>> dBBaseResponse) {
            wm4.a("SyncSpo2Warning", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncSpo2Warning", "onComplete enter!");
            yem.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncSpo2Warning", "onError: " + th.getMessage());
            yem.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NotNull io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncSpo2Warning", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncSpo2Warning", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncSpo2Warning", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            yem.this.p0(this.i, pushSportHealthDataRspBody);
        }
    }

    public yem(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = this.d.O0();
        p = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean Y(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncSpo2Warning", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean Z(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean b0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncSpo2Warning", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    public static /* synthetic */ udd e0(List list) {
        wm4.c("SyncSpo2Warning", "old unSync versionList: " + p.toString());
        return ocd.X(p);
    }

    public static /* synthetic */ boolean f0(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncSpo2Warning", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    private long j0() {
        return Math.max(this.o.c(this.b), getEarliestVersion());
    }

    private duj k0() {
        return (duj) k3h.b(duj.class);
    }

    private List<DBSpo2Warning> l0(long j) {
        List<DBSpo2Warning> listE = this.o.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncSpo2Warning", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, p);
        }
        n2m.b(m(), p, this.b);
        wm4.c("SyncSpo2Warning", "old unSync versionList: " + p.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd n0(Long l) throws Throwable {
        wm4.c("SyncSpo2Warning", "pull data by version start!");
        return k0().g(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(DBBaseResponse dBBaseResponse) throws Throwable {
        r0((List) dBBaseResponse.getBody());
        p.remove(Long.valueOf(((Spo2WarningPOJO) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), p, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(List<DBSpo2Warning> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        for (DBSpo2Warning dBSpo2Warning : list) {
            dBSpo2Warning.setSsoid(this.b);
            dBSpo2Warning.setSyncStatus(1);
            dBSpo2Warning.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
            dBSpo2Warning.setUpdated(0);
        }
        this.o.b(list);
    }

    private void q0(List<DBSpo2Warning> list) {
        wm4.c("SyncSpo2Warning", "pushData start!");
        wm4.a("SyncSpo2Warning", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        for (DBSpo2Warning dBSpo2Warning : list) {
            if (cgl.L(dBSpo2Warning.getLowestValue()) || cgl.L(dBSpo2Warning.getHighestValue())) {
                wm4.c("SyncSpo2Warning", "pushData data value is not right!" + dBSpo2Warning.getLowestValue() + Consistents.SPLIT_DOS + dBSpo2Warning.getHighestValue());
            } else {
                t0(arrayList, dBSpo2Warning);
            }
        }
        k0().f(arrayList).D0(s2m.b()).subscribe(new b(list));
    }

    private void r0(List<Spo2WarningPOJO> list) {
        if (l80.b(list)) {
            wm4.d("SyncSpo2Warning", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSpo2Warning", "saveDownloadData list: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<Spo2WarningPOJO> it = list.iterator();
        while (it.hasNext()) {
            s0(arrayList, it.next());
        }
        this.o.a(arrayList);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncSpo2Warning", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jJ0 = j0();
        final long[] jArr = {jJ0};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jJ0, 0);
        k0().l(getVirtualSsoid(), getEncryptedFriendSsoid(), pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.pem
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return yem.f0(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.qem
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return yem.Y((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.rem
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return yem.Z(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.sem
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.tem
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.m0((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.uem
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return yem.e0((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.vem
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.n0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.wem
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return yem.b0((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.xem
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.o0((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "SPO2_WARNING";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSpo2Warning", "pushData() enter!");
        long j = 0;
        do {
            List<DBSpo2Warning> listL0 = l0(j);
            if (l80.b(listL0)) {
                wm4.c("SyncSpo2Warning", "have not detail data to upload");
                i = 0;
            } else {
                Iterator it = v(listL0, 300).iterator();
                while (it.hasNext()) {
                    q0((List) it.next());
                }
                int size = listL0.size();
                long startTimestamp = listL0.get(size - 1).getStartTimestamp();
                wm4.c("SyncSpo2Warning", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }

    public final void s0(List<DBSpo2Warning> list, Spo2WarningPOJO spo2WarningPOJO) {
        DBSpo2Warning dBSpo2Warning = new DBSpo2Warning();
        dBSpo2Warning.setSsoid(this.b);
        dBSpo2Warning.setDeviceUniqueId(spo2WarningPOJO.getDeviceUniqueId());
        dBSpo2Warning.setLowestValue(Integer.valueOf(spo2WarningPOJO.getSpo2ValueLowest()));
        dBSpo2Warning.setHighestValue(Integer.valueOf(spo2WarningPOJO.getSpo2ValueHighest()));
        dBSpo2Warning.setStartTimestamp(spo2WarningPOJO.getStartTimestamp());
        dBSpo2Warning.setEndTimestamp(spo2WarningPOJO.getEndTimestamp());
        dBSpo2Warning.setSyncStatus(1);
        dBSpo2Warning.setModifiedTimestamp(spo2WarningPOJO.getModifiedTimestamp());
        list.add(dBSpo2Warning);
    }

    public final void t0(List<Spo2WarningPOJO> list, DBSpo2Warning dBSpo2Warning) {
        Spo2WarningPOJO spo2WarningPOJO = new Spo2WarningPOJO();
        spo2WarningPOJO.setDeviceUniqueId(dBSpo2Warning.getDeviceUniqueId());
        spo2WarningPOJO.setStartTimestamp(dBSpo2Warning.getStartTimestamp());
        spo2WarningPOJO.setEndTimestamp(dBSpo2Warning.getTimestamp());
        spo2WarningPOJO.setSpo2ValueLowest(dBSpo2Warning.getLowestValue().intValue());
        spo2WarningPOJO.setSpo2ValueHighest(dBSpo2Warning.getHighestValue().intValue());
        list.add(spo2WarningPOJO);
    }
}
