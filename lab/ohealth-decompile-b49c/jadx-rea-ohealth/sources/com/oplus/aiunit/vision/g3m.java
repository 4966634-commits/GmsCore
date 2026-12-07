package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBDisturbSleep;
import com.heytap.databaseengineservice.db.table.DBDisturbSleepStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.AppUsageDetail;
import com.heytap.databaseengineservice.sync.responsebean.AppUsageStat;
import com.heytap.databaseengineservice.sync.responsebean.DisturbSleepStatReq;
import com.heytap.databaseengineservice.sync.responsebean.DisturbSleepStatRsp;
import com.heytap.databaseengineservice.sync.responsebean.PackageDetail;
import com.heytap.databaseengineservice.sync.responsebean.PackageStat;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.UsageAppDetail;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

/* loaded from: classes8.dex */
public class g3m extends t2m<PullSportHealthDataRspBody<DisturbSleepStatRsp>> {
    public final pe6 o;
    public final ye6 p;

    public class a extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public a(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncDisturbSleep", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncDisturbSleep", "pushData success: " + pushSportHealthDataRspBody);
            g3m.this.o0(this.i);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncDisturbSleep", "pushStat pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncDisturbSleep", "pushStat pushData success: " + pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<List<AppUsageDetail>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncDisturbSleep", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<AppUsageDetail> list) {
            wm4.c("SyncDisturbSleep", "pullDataByTime success!");
            g3m.this.t0(list);
            g3m.this.p0();
        }
    }

    public class d extends um4<DisturbSleepStatRsp> {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncDisturbSleep", "pullStatData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(DisturbSleepStatRsp disturbSleepStatRsp) {
            wm4.c("SyncDisturbSleep", "pullStatData success!");
            g3m.this.v0(disturbSleepStatRsp);
        }
    }

    public g3m(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = this.d.E();
        this.p = this.d.F();
    }

    public static /* synthetic */ void Y(int[] iArr, AppUsageStat appUsageStat) {
        iArr[0] = Math.max(appUsageStat.getDate(), iArr[0]);
    }

    public static /* synthetic */ boolean Z(int[] iArr, int[] iArr2, DisturbSleepStatReq disturbSleepStatReq) {
        if (iArr[0] <= 0 || iArr2[0] <= disturbSleepStatReq.getDate()) {
            return true;
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd");
        int i = iArr2[0];
        String str = LocalDate.of(i / 10000, (i % 10000) / 100, i % 100).minusDays(1L).format(dateTimeFormatterOfPattern);
        wm4.b("SyncDisturbSleep", "newDate:" + str);
        disturbSleepStatReq.setDate(cgl.y(str));
        return false;
    }

    public static /* synthetic */ boolean a0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncDisturbSleep", "get data List errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean b0(int[] iArr, final int[] iArr2, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((DisturbSleepStatRsp) dBBaseResponse.getBody()).getDataList())) {
            wm4.c("SyncDisturbSleep", "app usage stat list is null!");
            return false;
        }
        iArr[0] = ((DisturbSleepStatRsp) dBBaseResponse.getBody()).getHasMore();
        ((DisturbSleepStatRsp) dBBaseResponse.getBody()).getDataList().stream().max(Comparator.comparing(new Function() { // from class: com.oplus.aiunit.vision.e3m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((AppUsageStat) obj).getDate());
            }
        })).ifPresent(new Consumer() { // from class: com.oplus.aiunit.vision.f3m
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                g3m.Y(iArr2, (AppUsageStat) obj);
            }
        });
        wm4.c("SyncDisturbSleep", "rsp max date:" + iArr2[0] + ", hasMore:" + iArr[0]);
        return true;
    }

    private List<DBDisturbSleep> m0(long j) {
        List<DBDisturbSleep> listE = this.o.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncDisturbSleep", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(List<AppUsageDetail> list) {
        wm4.c("SyncDisturbSleep", "saveDownloadData enter!");
        if (l80.b(list)) {
            wm4.d("SyncDisturbSleep", "saveDownloadData data is null or empty!");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AppUsageDetail> it = list.iterator();
        while (it.hasNext()) {
            s0(it.next(), arrayList);
        }
        new jf6().p(arrayList);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        wm4.c("SyncDisturbSleep", "pull data by time start!");
        int i = h55.i(Math.max(j, h55.q(getEarliestVersion())));
        int i2 = h55.i(j2);
        if (i < 20210827 && i2 < 20210827) {
            wm4.c("SyncDisturbSleep", "pull data by time start!");
            return;
        }
        int iMax = Math.max(i, 20210827);
        int iMax2 = Math.max(i2, 20210827);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("startDate", Integer.valueOf(iMax));
        jsonObject.addProperty("endDate", Integer.valueOf(iMax2));
        l0().c(getVirtualSsoid(), getEncryptedFriendSsoid(), jsonObject).D0(s2m.b()).subscribe(new c());
    }

    public final void f0(List<PackageDetail> list, Map.Entry<String, List<DBDisturbSleep>> entry, long j) {
        PackageDetail packageDetail = new PackageDetail();
        packageDetail.setPackageName(entry.getKey());
        packageDetail.setAppName(entry.getValue().get(0).getAppName());
        ArrayList arrayList = new ArrayList();
        for (DBDisturbSleep dBDisturbSleep : entry.getValue()) {
            UsageAppDetail usageAppDetail = new UsageAppDetail();
            usageAppDetail.setStartTimestamp(dBDisturbSleep.getStartTimestamp());
            usageAppDetail.setUseTime(dBDisturbSleep.getUseTime());
            arrayList.add(usageAppDetail);
            if (dBDisturbSleep.getStartTimestamp() < j) {
                j = dBDisturbSleep.getStartTimestamp();
            }
        }
        packageDetail.setUsages(arrayList);
        list.add(packageDetail);
    }

    public final void g0(List<AppUsageDetail> list, Map.Entry<Integer, List<DBDisturbSleep>> entry) {
        HashMap<String, List<DBDisturbSleep>> mapJ0 = j0(entry.getValue());
        AppUsageDetail appUsageDetail = new AppUsageDetail();
        appUsageDetail.setDeviceUniqueId(q42.dataProcess.c0());
        appUsageDetail.setDate(entry.getKey().intValue());
        long startTimestamp = entry.getValue().get(0).getStartTimestamp();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, List<DBDisturbSleep>>> it = mapJ0.entrySet().iterator();
        while (it.hasNext()) {
            f0(arrayList, it.next(), startTimestamp);
        }
        appUsageDetail.setStartTimestamp(startTimestamp);
        appUsageDetail.setDetails(arrayList);
        list.add(appUsageDetail);
    }

    public final void h0(List<AppUsageStat> list) {
        List<DBDisturbSleepStat> listH = this.p.h(this.b);
        HashMap map = new HashMap();
        if (l80.b(listH)) {
            return;
        }
        for (DBDisturbSleepStat dBDisturbSleepStat : listH) {
            if (dBDisturbSleepStat.getDate() < 20210827) {
                wm4.d("SyncDisturbSleep", "buildUploadStatData data's date is lower than 20210827, date:" + dBDisturbSleepStat.getDate());
            } else {
                PackageStat packageStat = new PackageStat();
                packageStat.setPackageName(dBDisturbSleepStat.getPackageName());
                packageStat.setAppName(dBDisturbSleepStat.getAppName());
                packageStat.setUseTotalTime((int) dBDisturbSleepStat.getTotalDuration());
                List list2 = (List) map.get(Integer.valueOf(dBDisturbSleepStat.getDate()));
                if (list2 != null) {
                    list2.add(packageStat);
                } else {
                    map.put(Integer.valueOf(dBDisturbSleepStat.getDate()), new ArrayList(Collections.singletonList(packageStat)));
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            AppUsageStat appUsageStat = new AppUsageStat();
            appUsageStat.setDeviceUniqueId(q42.dataProcess.c0());
            appUsageStat.setDate(((Integer) entry.getKey()).intValue());
            appUsageStat.setStats((List) entry.getValue());
            list.add(appUsageStat);
        }
    }

    public final HashMap<Integer, List<DBDisturbSleep>> i0(List<DBDisturbSleep> list) {
        if (l80.b(list)) {
            return new HashMap<>();
        }
        HashMap<Integer, List<DBDisturbSleep>> map = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            DBDisturbSleep dBDisturbSleep = list.get(i);
            int i2 = h55.i(h55.p(dBDisturbSleep.getStartTimestamp()));
            if (i2 < 20210827) {
                wm4.d("SyncDisturbSleep", "data's date is lower than 20210827, data time:" + dBDisturbSleep.getStartTimestamp());
            } else {
                List<DBDisturbSleep> list2 = map.get(Integer.valueOf(i2));
                if (list2 == null) {
                    map.put(Integer.valueOf(i2), new ArrayList(Collections.singletonList(dBDisturbSleep)));
                } else if (n0(list2, dBDisturbSleep)) {
                    list2.add(dBDisturbSleep);
                }
            }
        }
        return map;
    }

    public final HashMap<String, List<DBDisturbSleep>> j0(List<DBDisturbSleep> list) {
        if (l80.b(list)) {
            return new HashMap<>();
        }
        HashMap<String, List<DBDisturbSleep>> map = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            DBDisturbSleep dBDisturbSleep = list.get(i);
            String packageName = dBDisturbSleep.getPackageName();
            if (TextUtils.isEmpty(packageName)) {
                wm4.d("SyncDisturbSleep", "packageName is null or empty!");
            } else {
                List<DBDisturbSleep> list2 = map.get(packageName);
                if (list2 == null) {
                    map.put(packageName, new ArrayList(Collections.singletonList(dBDisturbSleep)));
                } else if (n0(list2, dBDisturbSleep)) {
                    list2.add(dBDisturbSleep);
                }
            }
        }
        return map;
    }

    public final int k0() {
        return Math.max(this.p.j(this.b), h55.i(getEarliestVersion()));
    }

    public final kf6 l0() {
        return (kf6) k3h.b(kf6.class);
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "DISTURB_SLEEP_STAT";
    }

    public final boolean n0(List<DBDisturbSleep> list, DBDisturbSleep dBDisturbSleep) {
        boolean z;
        Iterator<DBDisturbSleep> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (it.next().getStartTimestamp() == dBDisturbSleep.getStartTimestamp()) {
                z = true;
                break;
            }
        }
        return !z;
    }

    public final void o0(List<List<DBDisturbSleep>> list) {
        ArrayList arrayList = new ArrayList();
        for (List<DBDisturbSleep> list2 : list) {
            for (DBDisturbSleep dBDisturbSleep : list2) {
                dBDisturbSleep.setSsoid(this.b);
                dBDisturbSleep.setSyncStatus(1);
            }
            arrayList.addAll(list2);
        }
        this.o.b(arrayList);
    }

    public void p0() {
        wm4.c("SyncDisturbSleep", "pull stat data start!");
        final int[] iArr = {0};
        int iMax = Math.max(k0(), 20210827);
        final int[] iArr2 = {iMax};
        final DisturbSleepStatReq disturbSleepStatReq = new DisturbSleepStatReq(iMax, 0, null);
        l0().b(getVirtualSsoid(), getEncryptedFriendSsoid(), disturbSleepStatReq).L(new vse() { // from class: com.oplus.aiunit.vision.b3m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return g3m.b0(iArr, iArr2, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.c3m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return g3m.a0((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.d3m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return g3m.Z(iArr, iArr2, disturbSleepStatReq);
            }
        }).D0(s2m.b()).subscribe(new d());
    }

    public final void q0(List<AppUsageDetail> list, List<List<DBDisturbSleep>> list2) {
        wm4.c("SyncDisturbSleep", "pushData start");
        l0().a(list).D0(s2m.b()).subscribe(new a(list2));
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        wm4.c("SyncDisturbSleep", "pushData() enter!");
        if (!Objects.equals(qm.a.b(), this.b)) {
            wm4.c("SyncDisturbSleep", "not login user, can not push data");
            return;
        }
        long startTimestamp = 0;
        do {
            List<DBDisturbSleep> listM0 = m0(startTimestamp);
            size = 0;
            if (l80.b(listM0)) {
                wm4.c("SyncDisturbSleep", "have not data to upload");
            } else {
                HashMap<Integer, List<DBDisturbSleep>> mapI0 = i0(listM0);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry<Integer, List<DBDisturbSleep>> entry : mapI0.entrySet()) {
                    wm4.c("SyncDisturbSleep", "pushData realCalculateData size need push days is:" + mapI0.size() + ", current date is:" + entry.getKey());
                    arrayList2.add(entry.getValue());
                    g0(arrayList, entry);
                }
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    int i2 = i + 30;
                    int iMin = Math.min(i2, size2);
                    q0(arrayList.subList(i, iMin), arrayList2.subList(i, iMin));
                    i = i2;
                }
                h0(arrayList3);
                int size3 = arrayList3.size();
                while (size < size3) {
                    int i3 = size + 30;
                    r0(arrayList3.subList(size, Math.min(i3, size3)));
                    size = i3;
                }
                size = listM0.size();
                startTimestamp = listM0.get(size - 1).getStartTimestamp();
                wm4.c("SyncDisturbSleep", "pushData startTimestamp:" + startTimestamp);
            }
        } while (size >= 5000);
    }

    public final void r0(List<AppUsageStat> list) {
        wm4.c("SyncDisturbSleep", "pushStat start");
        l0().e(list).D0(s2m.b()).subscribe(new b());
    }

    public final void s0(AppUsageDetail appUsageDetail, List<DBDisturbSleep> list) {
        List<PackageDetail> details = appUsageDetail.getDetails();
        if (l80.b(details)) {
            wm4.d("SyncDisturbSleep", "package list is null or empty");
            return;
        }
        for (PackageDetail packageDetail : details) {
            List<UsageAppDetail> usages = packageDetail.getUsages();
            if (l80.b(usages)) {
                wm4.d("SyncDisturbSleep", "usage app list is null or empty");
            } else {
                for (UsageAppDetail usageAppDetail : usages) {
                    DBDisturbSleep dBDisturbSleep = new DBDisturbSleep();
                    dBDisturbSleep.setSsoid(this.b);
                    dBDisturbSleep.setPackageName(packageDetail.getPackageName());
                    dBDisturbSleep.setAppName(packageDetail.getAppName());
                    dBDisturbSleep.setStartTimestamp(usageAppDetail.getStartTimestamp());
                    dBDisturbSleep.setUseTime(usageAppDetail.getUseTime());
                    dBDisturbSleep.setSyncStatus(1);
                    list.add(dBDisturbSleep);
                }
            }
        }
    }

    public final void u0(AppUsageStat appUsageStat, List<DBDisturbSleepStat> list) {
        List<PackageStat> stats = appUsageStat.getStats();
        if (l80.b(stats)) {
            wm4.d("SyncDisturbSleep", "saveStatData package list is null or empty");
            return;
        }
        int date = appUsageStat.getDate();
        for (PackageStat packageStat : stats) {
            DBDisturbSleepStat dBDisturbSleepStat = new DBDisturbSleepStat();
            dBDisturbSleepStat.setSsoid(this.b);
            dBDisturbSleepStat.setPackageName(packageStat.getPackageName());
            dBDisturbSleepStat.setAppName(packageStat.getAppName());
            dBDisturbSleepStat.setTotalDuration(packageStat.getUseTotalTime());
            dBDisturbSleepStat.setDate(date);
            dBDisturbSleepStat.setSyncStatus(1);
            list.add(dBDisturbSleepStat);
        }
    }

    public final void v0(DisturbSleepStatRsp disturbSleepStatRsp) {
        wm4.c("SyncDisturbSleep", "saveStatDownload enter!");
        if (l80.b(disturbSleepStatRsp.getDataList())) {
            wm4.d("SyncDisturbSleep", "saveStatDownload data is null or empty!");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AppUsageStat> it = disturbSleepStatRsp.getDataList().iterator();
        while (it.hasNext()) {
            u0(it.next(), arrayList);
        }
        this.p.a(arrayList);
    }
}
