package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.databaseengineservice.db.table.DBTumbleRecord;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullTumbleRecordReq;
import com.heytap.databaseengineservice.sync.responsebean.PullTumbleRecordRsp;
import com.heytap.databaseengineservice.sync.responsebean.PushTumbleRecordReq;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class ehm extends v8 {
    public final lwn f = this.d.d1();
    public io.reactivex.rxjava3.disposables.a g;

    public class a implements bed<DBBaseResponse<PullTumbleRecordRsp>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(DBBaseResponse<PullTumbleRecordRsp> dBBaseResponse) {
            wm4.a("SyncTumbleRecord", "onNext pullDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncTumbleRecord", "onComplete enter!");
            ehm.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncTumbleRecord", "onError: " + th.getMessage());
            ehm.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncTumbleRecord", "onSubscribe: " + aVar);
            ehm.this.g = aVar;
        }
    }

    public class b extends um4<Long> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncTumbleRecord", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(Long l) {
            wm4.c("SyncTumbleRecord", "pushData success: " + l);
            ehm.this.M(this.i, l.longValue());
        }
    }

    public static /* synthetic */ boolean A(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncTumbleRecord", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    private List<DBTumbleRecord> K(long j) {
        List<DBTumbleRecord> listE = this.f.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncTumbleRecord", "getUploadData ssoid: " + this.b);
        return listE;
    }

    private void N(List<DBTumbleRecord> list) {
        wm4.a("SyncTumbleRecord", "pushData start");
        I().a(new PushTumbleRecordReq(J(list))).D0(s2m.b()).subscribe(new b(list));
    }

    private void O(List<PullTumbleRecordRsp.TumbleRecordListBean> list) {
        wm4.c("SyncTumbleRecord", "saveDownloadData enter!");
        if (l80.b(list)) {
            wm4.d("SyncTumbleRecord", "saveDownloadData data is null or empty!");
            return;
        }
        CopyOnWriteArrayList<DBTumbleRecord> copyOnWriteArrayListG = G(list);
        if (l80.b(copyOnWriteArrayListG)) {
            return;
        }
        new swn().d(copyOnWriteArrayListG);
    }

    public static /* synthetic */ boolean y(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((PullTumbleRecordRsp) dBBaseResponse.getBody()).getTumbleRecordList())) {
            wm4.c("SyncTumbleRecord", "body data list is null!");
            return false;
        }
        iArr[0] = ((PullTumbleRecordRsp) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((PullTumbleRecordRsp.TumbleRecordListBean) Collections.max(((PullTumbleRecordRsp) dBBaseResponse.getBody()).getTumbleRecordList(), new Comparator() { // from class: com.oplus.aiunit.vision.dhm
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((PullTumbleRecordRsp.TumbleRecordListBean) obj).getTimestamp(), ((PullTumbleRecordRsp.TumbleRecordListBean) obj2).getTimestamp());
            }
        })).getTimestamp();
        return true;
    }

    public static /* synthetic */ boolean z(int[] iArr, PullTumbleRecordReq pullTumbleRecordReq, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullTumbleRecordReq.setTimestamp(jArr[0]);
        return false;
    }

    @NonNull
    public final CopyOnWriteArrayList<DBTumbleRecord> G(List<PullTumbleRecordRsp.TumbleRecordListBean> list) {
        CopyOnWriteArrayList<DBTumbleRecord> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (PullTumbleRecordRsp.TumbleRecordListBean tumbleRecordListBean : list) {
            DBTumbleRecord dBTumbleRecord = new DBTumbleRecord();
            dBTumbleRecord.setSsoid(this.b);
            dBTumbleRecord.setDeviceUniqueId(tumbleRecordListBean.getDeviceUniqueId());
            dBTumbleRecord.setDataCreatedTimestamp(tumbleRecordListBean.getTimestamp());
            dBTumbleRecord.setState(tumbleRecordListBean.getState());
            dBTumbleRecord.setSyncStatus(1);
            copyOnWriteArrayList.add(dBTumbleRecord);
        }
        return copyOnWriteArrayList;
    }

    public final long H() {
        return this.f.c(this.b);
    }

    public final uwn I() {
        return (uwn) k3h.b(uwn.class);
    }

    @NonNull
    public final CopyOnWriteArrayList<PullTumbleRecordRsp.TumbleRecordListBean> J(List<DBTumbleRecord> list) {
        CopyOnWriteArrayList<PullTumbleRecordRsp.TumbleRecordListBean> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (DBTumbleRecord dBTumbleRecord : list) {
            PullTumbleRecordRsp.TumbleRecordListBean tumbleRecordListBean = new PullTumbleRecordRsp.TumbleRecordListBean();
            tumbleRecordListBean.setDeviceUniqueId(dBTumbleRecord.getDeviceUniqueId());
            tumbleRecordListBean.setTimestamp(dBTumbleRecord.getDataCreatedTimestamp());
            tumbleRecordListBean.setState(dBTumbleRecord.getState());
            copyOnWriteArrayList.add(tumbleRecordListBean);
        }
        return copyOnWriteArrayList;
    }

    public final /* synthetic */ void L(DBBaseResponse dBBaseResponse) throws Throwable {
        O(((PullTumbleRecordRsp) dBBaseResponse.getBody()).getTumbleRecordList());
    }

    public final void M(List<DBTumbleRecord> list, long j) {
        for (DBTumbleRecord dBTumbleRecord : list) {
            dBTumbleRecord.setSsoid(this.b);
            dBTumbleRecord.setSyncStatus(1);
            dBTumbleRecord.setModifiedTimestamp(j);
            dBTumbleRecord.setUpdated(0);
        }
        this.f.b(list);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncTumbleRecord", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jH = H();
        final long[] jArr = {jH};
        final PullTumbleRecordReq pullTumbleRecordReq = new PullTumbleRecordReq();
        pullTumbleRecordReq.setTimestamp(jH);
        io.reactivex.rxjava3.disposables.a aVar = this.g;
        if (aVar != null && !aVar.isDisposed()) {
            this.g.dispose();
        }
        I().b(pullTumbleRecordReq).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.zgm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ehm.y(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.ahm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ehm.A((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.bhm
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return ehm.z(iArr, pullTumbleRecordReq, jArr);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.chm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.L((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "TUMBLE_RECORD";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncTumbleRecord", "pushData() enter!");
        long j = 0;
        do {
            List<DBTumbleRecord> listK = K(j);
            if (l80.b(listK)) {
                wm4.c("SyncTumbleRecord", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listK, 300).iterator();
                while (it.hasNext()) {
                    N((List) it.next());
                }
                int size = listK.size();
                long dataCreatedTimestamp = listK.get(size - 1).getDataCreatedTimestamp();
                wm4.c("SyncTumbleRecord", "pushData startTimestamp:" + dataCreatedTimestamp);
                i = size;
                j = dataCreatedTimestamp;
            }
        } while (i >= 5000);
    }
}
