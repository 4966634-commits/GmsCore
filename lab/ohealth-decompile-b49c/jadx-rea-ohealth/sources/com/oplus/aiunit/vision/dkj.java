package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.model.snore.SnoreDbFileInfo;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbFileInfo;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.DeleteUserFileReq;
import com.heytap.sporthealth.blib.Consistents;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class dkj extends e8k<DBSnoreDbFileInfo, SnoreDbFileInfo> {
    public final aqd d = this.c.i0();
    public final ljj e = this.c.H0();
    public final zjj f = (zjj) q42.syncCloudEncrypt.T(zjj.class);

    public class a extends um4<Object> {
        public final /* synthetic */ List i;
        public final /* synthetic */ boolean[] j;

        public a(List list, boolean[] zArr) {
            this.i = list;
            this.j = zArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SnoreDbFileInfoStore", "dbSnoreDbFileInfoList onFailure: " + str);
            if ((TextUtils.isEmpty(str) || !"99999".equals(str.split(":")[0])) && !(th instanceof UnknownHostException)) {
                return;
            }
            wm4.b("SnoreDbFileInfoStore", "dbSnoreDbFileInfoList have not cloud interface or network invalid delete");
            this.j[0] = dkj.this.e.j(this.i) > 0;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.a("SnoreDbFileInfoStore", "deleteUserFile success! dbSnoreDbFileInfoList: " + this.i);
            this.j[0] = dkj.this.e.j(this.i) > 0;
            int date = ((DBSnoreDbFileInfo) this.i.get(0)).getDate();
            String ssoid = ((DBSnoreDbFileInfo) this.i.get(0)).getSsoid();
            dkj.this.t(date, ssoid, dkj.this.d.d(ssoid, date));
        }
    }

    public static /* synthetic */ boolean n(int[] iArr, int[] iArr2, DBBaseResponse dBBaseResponse) {
        iArr[0] = dBBaseResponse.getErrorCode();
        iArr2[0] = iArr2[0] + 1;
        return true;
    }

    public static /* synthetic */ udd p(int[] iArr, int[] iArr2, DeleteUserFileReq deleteUserFileReq, Object obj) {
        if (iArr[0] == 0 || iArr2[0] > 5) {
            return ocd.g0();
        }
        wm4.a("SnoreDbFileInfoStore", "deleteUserFiles repeat para: " + deleteUserFileReq + ", repeat times: " + iArr2[0]);
        return ocd.N0((int) Math.pow(2.0d, iArr2[0] - 1), TimeUnit.SECONDS);
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        String ssoid = dataDeleteOption.getSsoid();
        long startTime = dataDeleteOption.getStartTime();
        long endTime = dataDeleteOption.getEndTime();
        String clientDataId = dataDeleteOption.getClientDataId();
        return u(Collections.singletonList(!TextUtils.isEmpty(clientDataId) ? this.e.b(clientDataId) : this.e.k(ssoid, startTime, endTime))) ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<SnoreDbFileInfo> list) {
        List<TypicalFragmentBean> listD;
        if (l80.b(list)) {
            wm4.d("SnoreDbFileInfoStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SnoreDbFileInfoStore", "saveSportHealthData size is " + list.size());
        ConcurrentHashMap<Integer, List<DBSnoreDbFileInfo>> concurrentHashMapV = v(nk8.d(nk8.g(list), DBSnoreDbFileInfo.class));
        boolean z = false;
        for (Map.Entry<Integer, List<DBSnoreDbFileInfo>> entry : concurrentHashMapV.entrySet()) {
            wm4.c("SnoreDbFileInfoStore", "SnoreDbFileInfo realCalculateData size also need cal days is:" + concurrentHashMapV.size() + ", current date is:" + entry.getKey());
            DBSnoreDbFileInfo dBSnoreDbFileInfo = entry.getValue().get(0);
            int i = h55.i(h55.p(dBSnoreDbFileInfo.getSnoreDbEndTimestamp()));
            if (i <= 0) {
                wm4.d("SnoreDbFileInfoStore", "date should big than 0, date is " + i);
            } else {
                String ssoid = dBSnoreDbFileInfo.getSsoid();
                DBOsaResult dBOsaResultD = this.d.d(ssoid, i);
                if (dBOsaResultD != null) {
                    wm4.a("SnoreDbFileInfoStore", "current day dbOsaResult " + dBOsaResultD);
                    listD = nk8.d(cgl.N(dBOsaResultD.getTypicalFragmentBeanList()), TypicalFragmentBean.class);
                } else {
                    listD = null;
                }
                if (listD == null) {
                    wm4.d("SnoreDbFileInfoStore", "typical fragment is null or empty!! stop saving data");
                } else {
                    int i2 = h55.i(System.currentTimeMillis());
                    List<DBSnoreDbFileInfo> listF = this.e.f(ssoid, i);
                    if (l80.b(listF) || i == i2) {
                        if (l80.b(listF)) {
                            listF = new ArrayList<>();
                        }
                        List<DBSnoreDbFileInfo> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                        List<DBSnoreDbFileInfo> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                        List<DBSnoreDbFileInfo> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
                        w(copyOnWriteArrayList, listD, listF);
                        u(copyOnWriteArrayList);
                        x(copyOnWriteArrayList2, copyOnWriteArrayList3, entry, listF);
                        if (!l80.b(copyOnWriteArrayList3)) {
                            copyOnWriteArrayList2.addAll(copyOnWriteArrayList3);
                        }
                        z = this.e.a(copyOnWriteArrayList2).size() > 0;
                        y(listF, dBOsaResultD);
                        this.e.l(ssoid, 0);
                    } else {
                        wm4.d("SnoreDbFileInfoStore", "local has history data! don't save data, date is: " + i);
                    }
                }
            }
        }
        return z ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SnoreDbFileInfo> g(List<DBSnoreDbFileInfo> list, DataReadOption dataReadOption) {
        return i25.a.I(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSnoreDbFileInfo> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        wm4.c("SnoreDbFileInfoStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SnoreDbFileInfoStore", sb.toString());
        return this.e.e(ssoid, h55.i(startTime), h55.i(endTime));
    }

    public final void t(int i, String str, DBOsaResult dBOsaResult) {
        List<String> listC = this.e.c(str, i);
        if (l80.b(listC)) {
            return;
        }
        dBOsaResult.setSnoreFileDataIdList(listC.toString());
        dBOsaResult.setUpdated(1);
        this.d.m(dBOsaResult);
    }

    public final boolean u(List<DBSnoreDbFileInfo> list) {
        if (l80.b(list)) {
            wm4.d("SnoreDbFileInfoStore", "delete snore db file info, deleteUserFile data is null!");
            return false;
        }
        if (nl0.f()) {
            boolean z = this.e.j(list) > 0;
            wm4.c("SnoreDbFileInfoStore", " not cloud delete snore db file info:" + z);
            return z;
        }
        boolean[] zArr = {false};
        final int[] iArr = {0};
        final int[] iArr2 = {0};
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Iterator<DBSnoreDbFileInfo> it = list.iterator();
        while (it.hasNext()) {
            copyOnWriteArrayList.add(it.next().getClientFileId());
        }
        final DeleteUserFileReq deleteUserFileReq = new DeleteUserFileReq(copyOnWriteArrayList);
        this.f.b(deleteUserFileReq).L(new vse() { // from class: com.oplus.aiunit.vision.akj
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return dkj.n(iArr2, iArr, (DBBaseResponse) obj);
            }
        }).s0(new g98() { // from class: com.oplus.aiunit.vision.bkj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ((ocd) obj).N(new g98() { // from class: com.oplus.aiunit.vision.ckj
                    @Override // com.oplus.aiunit.vision.g98
                    public final Object apply(Object obj2) {
                        return dkj.p(iArr, iArr, deleteUserFileReq, obj2);
                    }
                });
            }
        }).subscribe(new a(list, zArr));
        return zArr[0];
    }

    public final ConcurrentHashMap<Integer, List<DBSnoreDbFileInfo>> v(List<DBSnoreDbFileInfo> list) {
        if (l80.b(list)) {
            return new ConcurrentHashMap<>();
        }
        ConcurrentHashMap<Integer, List<DBSnoreDbFileInfo>> concurrentHashMap = new ConcurrentHashMap<>();
        for (int i = 0; i < list.size(); i++) {
            DBSnoreDbFileInfo dBSnoreDbFileInfo = list.get(i);
            if (l80.a(dBSnoreDbFileInfo.getTimezone())) {
                dBSnoreDbFileInfo.setTimezone(h55.s(null));
            }
            if (cgl.t(dBSnoreDbFileInfo.getClientFileId())) {
                dBSnoreDbFileInfo.setClientFileId(cgl.o());
            }
            int i2 = h55.i(h55.p(dBSnoreDbFileInfo.getSnoreDbEndTimestamp()));
            List<DBSnoreDbFileInfo> list2 = concurrentHashMap.get(Integer.valueOf(i2));
            if (list2 == null) {
                concurrentHashMap.put(Integer.valueOf(i2), new CopyOnWriteArrayList(Collections.singletonList(dBSnoreDbFileInfo)));
            } else {
                list2.add(dBSnoreDbFileInfo);
            }
        }
        return concurrentHashMap;
    }

    public final void w(List<DBSnoreDbFileInfo> list, List<TypicalFragmentBean> list2, List<DBSnoreDbFileInfo> list3) {
        for (DBSnoreDbFileInfo dBSnoreDbFileInfo : list3) {
            Iterator<TypicalFragmentBean> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    list.add(dBSnoreDbFileInfo);
                    break;
                } else {
                    TypicalFragmentBean next = it.next();
                    if (dBSnoreDbFileInfo.getSnoreDbStartTimestamp() != next.getSnoreBeginUnix() || dBSnoreDbFileInfo.getSnoreDbEndTimestamp() != next.getSnoreEndUnix()) {
                    }
                }
            }
        }
        if (l80.b(list)) {
            return;
        }
        list3.removeAll(list);
    }

    public final void x(List<DBSnoreDbFileInfo> list, List<DBSnoreDbFileInfo> list2, Map.Entry<Integer, List<DBSnoreDbFileInfo>> entry, List<DBSnoreDbFileInfo> list3) {
        for (DBSnoreDbFileInfo dBSnoreDbFileInfo : entry.getValue()) {
            Iterator<DBSnoreDbFileInfo> it = list3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    list.add(dBSnoreDbFileInfo);
                    break;
                }
                DBSnoreDbFileInfo next = it.next();
                if (dBSnoreDbFileInfo.getSnoreDbStartTimestamp() == next.getSnoreDbStartTimestamp() && dBSnoreDbFileInfo.getSnoreDbEndTimestamp() == next.getSnoreDbEndTimestamp() && dBSnoreDbFileInfo.getFilePath().equals(next.getFilePath())) {
                    if (!dBSnoreDbFileInfo.getFileName().equals(next.getFileName())) {
                        next.setFileName(dBSnoreDbFileInfo.getFileName());
                        list2.add(next);
                    }
                }
            }
        }
        list3.addAll(list);
    }

    public final void y(List<DBSnoreDbFileInfo> list, DBOsaResult dBOsaResult) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Iterator<DBSnoreDbFileInfo> it = list.iterator();
        while (it.hasNext()) {
            copyOnWriteArrayList.add(it.next().getClientFileId());
        }
        if (l80.b(copyOnWriteArrayList)) {
            return;
        }
        wm4.c("SnoreDbFileInfoStore", "update osa result file ids:" + copyOnWriteArrayList);
        dBOsaResult.setSnoreFileDataIdList(copyOnWriteArrayList.toString());
        dBOsaResult.setUpdated(1);
        this.d.o(dBOsaResult);
    }
}
