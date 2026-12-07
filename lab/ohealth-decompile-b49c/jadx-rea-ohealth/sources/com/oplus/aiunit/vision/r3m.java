package com.oplus.aiunit.vision;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengineservice.db.table.DBECGRecord;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.DeleteECGDataPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class r3m extends v8 {
    public final yn6 f = this.d.G();
    public boolean g;

    public class a implements bed<List<DBECGRecord>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(List<DBECGRecord> list) {
            wm4.a("SyncECGRecord", "onNext pullSportTrackRspBody: " + list);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncECGRecord", "onComplete enter!");
            r3m.this.x();
            r3m.this.S();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncECGRecord", "onError: " + th.getMessage());
            r3m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncECGRecord", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<Long> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncECGRecord", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(Long l) {
            wm4.c("SyncECGRecord", "pushData success: " + l);
            r3m.this.P(this.i, l);
        }
    }

    public class c extends um4<List<DBECGRecord>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncECGRecord", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<DBECGRecord> list) {
            wm4.b("SyncECGRecord", "pullDataByTime success!");
            r3m.this.R(list);
        }
    }

    public class d extends um4<Object> {
        public final /* synthetic */ int[] i;

        public d(int[] iArr) {
            this.i = iArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncECGRecord", "delete onFailure: " + str);
            this.i[0] = 101003;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("SyncECGRecord", "delete success!");
            this.i[0] = 0;
        }
    }

    public static /* synthetic */ boolean B(DBBaseResponse dBBaseResponse) {
        if (dBBaseResponse.getBody() != null) {
            return true;
        }
        wm4.c("SyncECGRecord", "version list body is null!");
        return false;
    }

    public static /* synthetic */ List C(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncECGRecord", "map apply enter!");
        return (List) dBBaseResponse.getBody();
    }

    public static /* synthetic */ boolean D(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncECGRecord", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0;
    }

    public static /* synthetic */ udd E(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncECGRecord", "get versionList: " + dBBaseResponse.getBody());
        return ocd.X((Iterable) dBBaseResponse.getBody());
    }

    public static /* synthetic */ boolean F(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncECGRecord", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0;
    }

    private long L() {
        return this.f.c(this.b);
    }

    private List<DBECGRecord> N(long j) {
        List<DBECGRecord> listM = this.f.m(j, System.currentTimeMillis(), 200, 0, this.b, 0);
        wm4.a("SyncECGRecord", "getUploadData ssoid: " + this.b);
        return listM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(List<DBECGRecord> list, Long l) {
        for (DBECGRecord dBECGRecord : list) {
            dBECGRecord.setSsoid(this.b);
            dBECGRecord.setSyncStatus(1);
            dBECGRecord.setModifiedTimestamp(l.longValue());
        }
        this.f.b(list);
    }

    private void Q(List<DBECGRecord> list) {
        wm4.a("SyncECGRecord", "pushData start");
        for (DBECGRecord dBECGRecord : list) {
            if (dBECGRecord.getDisplay() == 2) {
                dBECGRecord.setDel(1);
            }
        }
        M().b(list).D0(s2m.b()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(List<DBECGRecord> list) {
        wm4.c("SyncECGRecord", "saveDownloadData enter!");
        if (l80.b(list)) {
            wm4.d("SyncECGRecord", "saveDownloadData data is null or empty!");
            return;
        }
        oo6 oo6Var = new oo6();
        ArrayList arrayList = new ArrayList();
        for (DBECGRecord dBECGRecord : list) {
            dBECGRecord.setSsoid(this.b);
            if (1 == dBECGRecord.getDel() || 2 == dBECGRecord.getDisplay()) {
                wm4.c("SyncECGRecord", "record from cloud and must has been deleted !!!!! ");
                List<DBECGRecord> listK = this.f.k(this.b, dBECGRecord.getStartTimestamp(), dBECGRecord.getTimestamp());
                if (l80.b(listK)) {
                    dBECGRecord.setDisplay(2);
                    dBECGRecord.setDel(1);
                    dBECGRecord.setSyncStatus(1);
                    this.f.s(dBECGRecord);
                } else {
                    wm4.c("SyncECGRecord", "record from cloud and must has been deleted !!!!!-->local have the same data need to change state to del ");
                    for (DBECGRecord dBECGRecord2 : listK) {
                        if (dBECGRecord2.getDisplay() != 2) {
                            ECGRecord eCGRecord = new ECGRecord();
                            eCGRecord.setClientDataId(dBECGRecord2.getClientDataId());
                            z12.q(this.a, 3, eCGRecord, this.b);
                        }
                        dBECGRecord2.setDisplay(2);
                        dBECGRecord2.setModifiedTimestamp(dBECGRecord.getModifiedTimestamp());
                        dBECGRecord2.setDel(1);
                        dBECGRecord2.setSyncStatus(1);
                        this.f.q(dBECGRecord2);
                    }
                }
            } else {
                arrayList.add(dBECGRecord);
            }
        }
        wm4.a("SyncECGRecord", "record from cloud and must not be deleted >>>>> ");
        oo6Var.d(arrayList);
    }

    public static /* synthetic */ udd y(List list) {
        wm4.c("SyncECGRecord", "flatMapObservable ObservableSource enter! ");
        return ocd.X(list);
    }

    public static /* synthetic */ udd z(Long l) {
        wm4.c("SyncECGRecord", "pull data by version start!");
        return ((ep6) q42.syncCloudEncrypt.o(ep6.class)).e(new PullHealthDataVersionParams(l.longValue()));
    }

    public int K(List<DBECGRecord> list) {
        wm4.c("SyncECGRecord", "deleteSportTrackData() enter!");
        ArrayList arrayList = new ArrayList();
        Iterator<DBECGRecord> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClientDataId());
        }
        int[] iArr = {101003};
        try {
            DeleteECGDataPOJO deleteECGDataPOJO = new DeleteECGDataPOJO();
            deleteECGDataPOJO.setClientDataIdList(arrayList);
            wm4.c("SyncECGRecord", "delete data POJO:" + deleteECGDataPOJO);
            M().c(deleteECGDataPOJO).subscribe(new d(iArr));
            return iArr[0];
        } catch (Exception e) {
            wm4.b("SyncECGRecord", "delete data e:" + e.getMessage());
            return 101003;
        }
    }

    public final ep6 M() {
        return (ep6) k3h.b(ep6.class);
    }

    public final /* synthetic */ void O(List list) throws Throwable {
        if (list != null) {
            int size = list.size();
            this.g = size > 0;
            wm4.c("SyncECGRecord", "saveDownloadData enter! size: " + size);
        }
        R(list);
    }

    public final void S() {
        if (this.g) {
            wm4.c("SyncECGRecord", "onComplete enter! --> have new data then notify");
            z12.r(this.a, this.b);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncECGRecord", "pullDataByVersion begin!");
        long jL = L();
        wm4.a("SyncECGRecord", "pullDataByVersion maxVersion: " + jL);
        PullHealthDataVersionParams pullHealthDataVersionParams = new PullHealthDataVersionParams(jL);
        this.g = false;
        M().a(pullHealthDataVersionParams).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.j3m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return r3m.D((DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.k3m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return r3m.B((DBBaseResponse) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.l3m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return r3m.E((DBBaseResponse) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.m3m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return r3m.z((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.n3m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return r3m.F((DBBaseResponse) obj);
            }
        }).R0().p(new g98() { // from class: com.oplus.aiunit.vision.o3m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return r3m.y((List) obj);
            }
        }).e0(new g98() { // from class: com.oplus.aiunit.vision.p3m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return r3m.C((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.q3m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.O((List) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        M().e(new PullSportHealthDataTimeParams(j, j2)).D0(s2m.b()).subscribe(new c());
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return HeytapHealthParams.ECG;
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncECGRecord", "pushData() enter!");
        long j = 0;
        do {
            List<DBECGRecord> listN = N(j);
            if (l80.b(listN)) {
                wm4.c("SyncECGRecord", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listN, 1).iterator();
                while (it.hasNext()) {
                    Q((List) it.next());
                }
                int size = listN.size();
                long startTimestamp = listN.get(size - 1).getStartTimestamp();
                wm4.c("SyncECGRecord", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 200);
    }
}
