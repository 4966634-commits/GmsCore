package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.HeartRateStatPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 82\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0011\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010'\u001a\u00020\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030$2\b\u0010&\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b'\u0010(J'\u0010*\u001a\u00020\u000e2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0$2\b\u0010&\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b/\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/c7m;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/HeartRateStatPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/q99;", "b0", "()Lcom/oplus/aiunit/vision/q99;", "", "Lcom/heytap/databaseengineservice/db/table/DBHeartRateDataStat;", "list", "", "h0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "k0", "", "startDate", "i0", "(I)Ljava/util/List;", "", "c0", "(Ljava/util/List;J)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "", "cloudPOJOList", "data", "m0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/DBHeartRateDataStat;)V", "dbHeartRateDataStatList", "l0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/HeartRateStatPOJO;)V", "oldData", "newData", "", "j0", "(Lcom/heytap/databaseengineservice/db/table/DBHeartRateDataStat;Lcom/heytap/databaseengineservice/db/table/DBHeartRateDataStat;)Z", "Lcom/oplus/aiunit/vision/o89;", "o", "Lcom/oplus/aiunit/vision/o89;", "heartRateStatDao", "a0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncHeartRateDataStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncHeartRateDataStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncHeartRateDataStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,239:1\n1869#2,2:240\n1869#2,2:242\n*S KotlinDebug\n*F\n+ 1 SyncHeartRateDataStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncHeartRateDataStat\n*L\n205#1:240,2\n72#1:242,2\n*E\n"})
/* loaded from: classes8.dex */
public final class c7m extends v2m<ResponseVersionsData<HeartRateStatPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final o89 heartRateStatDao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/c7m$b", "Lcom/oplus/aiunit/vision/um4;", "", "result", "", "e", "(J)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<Long> {
        public final /* synthetic */ List<DBHeartRateDataStat> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends DBHeartRateDataStat> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncHeartRateDataStat", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        public /* bridge */ /* synthetic */ void d(Long l) {
            e(l.longValue());
        }

        public void e(long result) {
            wm4.c("SyncHeartRateDataStat", "pushData success! modifiedTime is " + result);
            c7m.this.c0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7m(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        o89 o89VarZ = this.d.Z();
        Intrinsics.checkNotNullExpressionValue(o89VarZ, "heartRateStatDao(...)");
        this.heartRateStatDao = o89VarZ;
    }

    private final long a0() {
        return RangesKt.coerceAtLeast(this.heartRateStatDao.c(this.b), getEarliestVersion());
    }

    private final q99 b0() {
        Object objB = k3h.b(q99.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (q99) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(List<? extends DBHeartRateDataStat> list, long body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBHeartRateDataStat dBHeartRateDataStat : list) {
            concurrentHashMap.put(Integer.valueOf(dBHeartRateDataStat.getDate()), dBHeartRateDataStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBHeartRateDataStat.getDate()));
            if (dBHeartRateDataStat.getDate() > date) {
                date = dBHeartRateDataStat.getDate();
            }
        }
        List<DBHeartRateDataStat> listH = this.heartRateStatDao.h(CollectionsKt.distinct(copyOnWriteArrayList), this.b);
        for (DBHeartRateDataStat dBHeartRateDataStat2 : listH) {
            if (dBHeartRateDataStat2.getDate() == date) {
                Intrinsics.checkNotNull(dBHeartRateDataStat2);
                if (j0(dBHeartRateDataStat2, (DBHeartRateDataStat) concurrentHashMap.get(Integer.valueOf(dBHeartRateDataStat2.getDate())))) {
                    dBHeartRateDataStat2.setSyncStatus(1);
                    dBHeartRateDataStat2.setUpdated(0);
                }
            }
            dBHeartRateDataStat2.setModifiedTimestamp(body);
        }
        this.heartRateStatDao.b(listH);
    }

    public static final ocd d0(c7m c7mVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarJ = c7mVar.b0().j(c7mVar.getVirtualSsoid(), c7mVar.getEncryptedFriendSsoid(), it);
        Intrinsics.checkNotNullExpressionValue(ocdVarJ, "queryHeartRateStatVersionList(...)");
        return ocdVarJ;
    }

    public static final ocd e0(c7m c7mVar, long j, long j2) {
        ocd<DBBaseResponse<ResponseVersionsData<HeartRateStatPOJO>>> ocdVarE = c7mVar.b0().e(c7mVar.getVirtualSsoid(), c7mVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
        Intrinsics.checkNotNullExpressionValue(ocdVarE, "pullHeartRateStatDatas(...)");
        return ocdVarE;
    }

    public static final Unit f0(c7m c7mVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        PullSportHealthDataRspBody pullSportHealthDataRspBody = new PullSportHealthDataRspBody();
        pullSportHealthDataRspBody.setResultList(response.getDataList());
        List<HeartRateStatPOJO> resultList = pullSportHealthDataRspBody.getResultList();
        Intrinsics.checkNotNullExpressionValue(resultList, "getResultList(...)");
        c7mVar.k0(resultList);
        return Unit.INSTANCE;
    }

    public static final List g0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((HeartRateStatPOJO) it2.next()).getModifiedTimestamp()));
        }
        return arrayList;
    }

    private final void h0(List<? extends DBHeartRateDataStat> list) {
        wm4.c("SyncHeartRateDataStat", "pushData start!");
        wm4.a("SyncHeartRateDataStat", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<? extends DBHeartRateDataStat> it = list.iterator();
        while (it.hasNext()) {
            m0(arrayList, it.next());
        }
        b0().h(arrayList).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBHeartRateDataStat> i0(int startDate) {
        List<DBHeartRateDataStat> listF = this.heartRateStatDao.f(startDate, h55.i(System.currentTimeMillis()), 5000, 0, this.b);
        wm4.a("SyncHeartRateDataStat", "getUploadData ssoid: " + this.b);
        Intrinsics.checkNotNull(listF);
        return listF;
    }

    private final void k0(List<HeartRateStatPOJO> body) {
        wm4.a("SyncHeartRateDataStat", "saveDownloadData enter");
        if (l80.b(body)) {
            wm4.d("SyncHeartRateDataStat", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHeartRateDataStat", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        Iterator<HeartRateStatPOJO> it = body.iterator();
        while (it.hasNext()) {
            l0(arrayList, it.next());
        }
        if (Intrinsics.areEqual(qm.a.b(), this.b)) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            if (!StringsKt.startsWith$default(ssoid, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                uck.b(1009).a(new ArrayList(arrayList), false);
                return;
            }
        }
        this.heartRateStatDao.a(arrayList);
        wm4.c("SyncHeartRateDataStat", "saveDownloadData friend data");
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.y6m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7m.d0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.z6m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return c7m.e0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.a7m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7m.f0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.b7m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7m.g0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final boolean j0(DBHeartRateDataStat oldData, DBHeartRateDataStat newData) {
        return newData != null && oldData.getMaxHeartRate() == newData.getMaxHeartRate() && oldData.getMinHeartRate() == newData.getMinHeartRate() && oldData.getAverageHeartRate() == newData.getAverageHeartRate() && oldData.getRestHeartRate() == newData.getRestHeartRate() && oldData.getWalkAvgHeartRate() == newData.getWalkAvgHeartRate() && oldData.getSleepBaseHeartRate() == newData.getSleepBaseHeartRate();
    }

    public final void l0(List<DBHeartRateDataStat> dbHeartRateDataStatList, HeartRateStatPOJO data) {
        DBHeartRateDataStat dBHeartRateDataStat = new DBHeartRateDataStat();
        dBHeartRateDataStat.setSsoid(this.b);
        Intrinsics.checkNotNull(data);
        dBHeartRateDataStat.setDeviceUniqueId(data.getDeviceUniqueId());
        dBHeartRateDataStat.setDate(data.getDate());
        dBHeartRateDataStat.setMaxHeartRate(data.getMaxHeartRate());
        dBHeartRateDataStat.setMinHeartRate(data.getMinHeartRate());
        dBHeartRateDataStat.setAverageHeartRate(data.getAverageHeartRate());
        dBHeartRateDataStat.setRestHeartRate(data.getRestHeartRate());
        if (data.getSleepBaseAvgHeartRate() != null) {
            Integer sleepBaseAvgHeartRate = data.getSleepBaseAvgHeartRate();
            Intrinsics.checkNotNull(sleepBaseAvgHeartRate);
            dBHeartRateDataStat.setSleepBaseHeartRate(sleepBaseAvgHeartRate.intValue());
        }
        if (data.getWalkingAvgHeartRate() != null) {
            Integer walkingAvgHeartRate = data.getWalkingAvgHeartRate();
            Intrinsics.checkNotNull(walkingAvgHeartRate);
            dBHeartRateDataStat.setWalkAvgHeartRate(walkingAvgHeartRate.intValue());
        }
        dBHeartRateDataStat.setMetadata(data.getMetadata());
        dBHeartRateDataStat.setTimezone(data.getTimezone());
        dBHeartRateDataStat.setSyncStatus(1);
        dBHeartRateDataStat.setModifiedTimestamp(data.getModifiedTimestamp());
        dbHeartRateDataStatList.add(dBHeartRateDataStat);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "HEART_RATE_STAT";
    }

    public final void m0(List<HeartRateStatPOJO> cloudPOJOList, DBHeartRateDataStat data) {
        if (data != null) {
            HeartRateStatPOJO heartRateStatPOJO = new HeartRateStatPOJO();
            heartRateStatPOJO.setDeviceUniqueId(data.getDeviceUniqueId());
            heartRateStatPOJO.setDate(data.getDate());
            heartRateStatPOJO.setMaxHeartRate(data.getMaxHeartRate());
            heartRateStatPOJO.setMinHeartRate(data.getMinHeartRate());
            heartRateStatPOJO.setAverageHeartRate(data.getAverageHeartRate());
            heartRateStatPOJO.setRestHeartRate(data.getRestHeartRate());
            heartRateStatPOJO.setMetadata(data.getMetadata());
            heartRateStatPOJO.setTimezone(data.getTimezone());
            if (!cgl.p(Integer.valueOf(data.getSleepBaseHeartRate()))) {
                heartRateStatPOJO.setSleepBaseAvgHeartRate(Integer.valueOf(data.getSleepBaseHeartRate()));
            }
            if (!cgl.p(Integer.valueOf(data.getWalkAvgHeartRate()))) {
                heartRateStatPOJO.setWalkingAvgHeartRate(Integer.valueOf(data.getWalkAvgHeartRate()));
            }
            cloudPOJOList.add(heartRateStatPOJO);
        }
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncHeartRateDataStat", "pushData() enter!");
        int i2 = 20190101;
        do {
            List<DBHeartRateDataStat> listI0 = i0(i2);
            if (l80.b(listI0)) {
                wm4.c("SyncHeartRateDataStat", "have not stat data to upload");
                i = 0;
            } else {
                for (List<? extends DBHeartRateDataStat> list : v(listI0, 300)) {
                    Intrinsics.checkNotNull(list);
                    h0(list);
                }
                int size = listI0.size();
                int date = listI0.get(size - 1).getDate();
                wm4.c("SyncHeartRateDataStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
