package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.SleepStatPOJO;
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

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 72\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00018B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0011\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\"\u0010#J%\u0010'\u001a\u00020\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0$2\u0006\u0010&\u001a\u00020\u0003H\u0002¢\u0006\u0004\b'\u0010(J!\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/hcm;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/SleepStatPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "syncOption", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/mfj;", "b0", "()Lcom/oplus/aiunit/vision/mfj;", "", "Lcom/heytap/databaseengineservice/db/table/DBSleepDataStat;", "list", "", "h0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "k0", "", "startDate", "i0", "(I)Ljava/util/List;", "", "c0", "(Ljava/util/List;J)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "", "dbSleepDataStatList", "data", "l0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/SleepStatPOJO;)V", "oldData", "newData", "", "j0", "(Lcom/heytap/databaseengineservice/db/table/DBSleepDataStat;Lcom/heytap/databaseengineservice/db/table/DBSleepDataStat;)Z", "o", "Lcom/heytap/databaseengine/option/DataSyncOption;", "Lcom/oplus/aiunit/vision/gej;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/gej;", "sleepStatDao", "a0", "()J", "localMaxVersion", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSleepDataStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSleepDataStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSleepDataStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,225:1\n1869#2,2:226\n1869#2,2:228\n*S KotlinDebug\n*F\n+ 1 SyncSleepDataStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSleepDataStat\n*L\n180#1:226,2\n73#1:228,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hcm extends v2m<ResponseVersionsData<SleepStatPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final DataSyncOption syncOption;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final gej sleepStatDao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/hcm$b", "Lcom/oplus/aiunit/vision/um4;", "", "result", "", "e", "(J)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<Long> {
        public final /* synthetic */ List<DBSleepDataStat> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends DBSleepDataStat> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSleepDataStat", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        public /* bridge */ /* synthetic */ void d(Long l) {
            e(l.longValue());
        }

        public void e(long result) {
            wm4.c("SyncSleepDataStat", "pushData success! modifiedTime is " + result);
            hcm.this.c0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcm(@NotNull DataSyncOption syncOption) {
        super(syncOption);
        Intrinsics.checkNotNullParameter(syncOption, "syncOption");
        this.syncOption = syncOption;
        gej gejVarF0 = this.d.F0();
        Intrinsics.checkNotNullExpressionValue(gejVarF0, "sleepStatDao(...)");
        this.sleepStatDao = gejVarF0;
    }

    private final long a0() {
        return RangesKt.coerceAtLeast(this.sleepStatDao.c(this.b), getEarliestVersion());
    }

    private final mfj b0() {
        Object objB = k3h.b(mfj.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (mfj) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(List<? extends DBSleepDataStat> list, long body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBSleepDataStat dBSleepDataStat : list) {
            concurrentHashMap.put(Integer.valueOf(dBSleepDataStat.getDate()), dBSleepDataStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBSleepDataStat.getDate()));
            if (dBSleepDataStat.getDate() > date) {
                date = dBSleepDataStat.getDate();
            }
        }
        List<DBSleepDataStat> listH = this.sleepStatDao.h(CollectionsKt.distinct(copyOnWriteArrayList), this.b);
        for (DBSleepDataStat dBSleepDataStat2 : listH) {
            if (dBSleepDataStat2.getDate() == date) {
                Intrinsics.checkNotNull(dBSleepDataStat2);
                if (j0(dBSleepDataStat2, (DBSleepDataStat) concurrentHashMap.get(Integer.valueOf(dBSleepDataStat2.getDate())))) {
                    dBSleepDataStat2.setSyncStatus(1);
                    dBSleepDataStat2.setUpdated(0);
                }
            }
            dBSleepDataStat2.setModifiedTimestamp(body);
        }
        this.sleepStatDao.b(listH);
        if (this.syncOption.getSyncDataType() == 6) {
            z12.c(this.a, this.syncOption.getSyncAction(), 6);
        }
    }

    public static final ocd d0(hcm hcmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarS = hcmVar.b0().s(hcmVar.getVirtualSsoid(), hcmVar.getEncryptedFriendSsoid(), it);
        Intrinsics.checkNotNullExpressionValue(ocdVarS, "querySleepStatVersionList(...)");
        return ocdVarS;
    }

    public static final ocd e0(hcm hcmVar, long j, long j2) {
        ocd<DBBaseResponse<ResponseVersionsData<SleepStatPOJO>>> ocdVarP = hcmVar.b0().p(hcmVar.getVirtualSsoid(), hcmVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
        Intrinsics.checkNotNullExpressionValue(ocdVarP, "pullSleepStatDatas(...)");
        return ocdVarP;
    }

    public static final Unit f0(hcm hcmVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        PullSportHealthDataRspBody pullSportHealthDataRspBody = new PullSportHealthDataRspBody();
        pullSportHealthDataRspBody.setResultList(response.getDataList());
        List<SleepStatPOJO> resultList = pullSportHealthDataRspBody.getResultList();
        Intrinsics.checkNotNullExpressionValue(resultList, "getResultList(...)");
        hcmVar.k0(resultList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((SleepStatPOJO) it2.next()).getModifiedTimestamp()));
        }
        return arrayList;
    }

    private final void h0(List<? extends DBSleepDataStat> list) {
        wm4.c("SyncSleepDataStat", "pushData start!");
        b0().g(list).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBSleepDataStat> i0(int startDate) {
        List<DBSleepDataStat> listF = this.sleepStatDao.f(startDate, h55.i(System.currentTimeMillis()), 5000, 0, this.b);
        wm4.a("SyncSleepDataStat", "getUploadData ssoid: " + this.b);
        Intrinsics.checkNotNull(listF);
        return listF;
    }

    private final void k0(List<SleepStatPOJO> body) {
        wm4.a("SyncSleepDataStat", "saveDownloadData enter");
        if (l80.b(body)) {
            wm4.d("SyncSleepDataStat", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSleepDataStat", "list: " + body);
        ArrayList arrayList = new ArrayList();
        Iterator<SleepStatPOJO> it = body.iterator();
        while (it.hasNext()) {
            l0(arrayList, it.next());
        }
        if (Intrinsics.areEqual(qm.a.b(), this.b)) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            if (!StringsKt.startsWith$default(ssoid, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                uck.b(1011).a(new ArrayList(arrayList), false);
                return;
            }
        }
        this.sleepStatDao.a(arrayList);
        wm4.c("SyncSleepDataStat", "saveDownloadData friend data");
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.dcm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hcm.d0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ecm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return hcm.e0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.fcm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hcm.f0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.gcm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hcm.g0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final boolean j0(DBSleepDataStat oldData, DBSleepDataStat newData) {
        return newData != null && oldData.getFallAsleep() == newData.getFallAsleep() && oldData.getSleepOut() == newData.getSleepOut() && oldData.getTotalSleepTime() == newData.getTotalSleepTime() && oldData.getTotalDeepSleepTime() == newData.getTotalDeepSleepTime() && oldData.getTotalLightlySleepTime() == newData.getTotalLightlySleepTime() && oldData.getTotalRemTime() == newData.getTotalRemTime() && oldData.getTotalWakeUpTime() == newData.getTotalWakeUpTime() && Intrinsics.areEqual(oldData.getSleepScore(), newData.getSleepScore()) && Intrinsics.areEqual(oldData.getCheckedSleepScore(), newData.getCheckedSleepScore()) && Intrinsics.areEqual(oldData.getMetadata(), newData.getMetadata());
    }

    public final void l0(List<DBSleepDataStat> dbSleepDataStatList, SleepStatPOJO data) {
        DBSleepDataStat dBSleepDataStat = new DBSleepDataStat();
        dBSleepDataStat.setSsoid(this.b);
        dBSleepDataStat.setDeviceUniqueId(data.getDeviceUniqueId());
        dBSleepDataStat.setDate(data.getDate());
        dBSleepDataStat.setTimezone(data.getTimezone());
        dBSleepDataStat.setFallAsleep(data.getFallAsleep());
        dBSleepDataStat.setSleepOut(data.getSleepOut());
        dBSleepDataStat.setTotalSleepTime(data.getTotalSleepTime());
        dBSleepDataStat.setTotalDeepSleepTime(data.getTotalDeepSleepTime());
        dBSleepDataStat.setTotalLightlySleepTime(data.getTotalLightlySleepTime());
        dBSleepDataStat.setTotalRemTime(data.getTotalRemTime());
        dBSleepDataStat.setTotalWakeUpTime(data.getTotalWakeUpTime());
        dBSleepDataStat.setSleepScore(data.getSleepScore());
        dBSleepDataStat.setCheckedSleepScore(data.getCheckedSleepScore());
        dBSleepDataStat.setMetadata(data.getMetadata());
        dBSleepDataStat.setSyncStatus(1);
        dBSleepDataStat.setModifiedTimestamp(data.getModifiedTimestamp());
        dBSleepDataStat.setDisplay(data.getDisplay());
        dbSleepDataStatList.add(dBSleepDataStat);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SLEEP_STAT";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSleepDataStat", "pushData() enter!");
        int i2 = 20190101;
        do {
            List<DBSleepDataStat> listI0 = i0(i2);
            if (listI0.isEmpty()) {
                wm4.c("SyncSleepDataStat", "have not stat data to upload");
                i = 0;
            } else {
                for (List<? extends DBSleepDataStat> list : v(listI0, 300)) {
                    Intrinsics.checkNotNull(list);
                    h0(list);
                }
                int size = listI0.size();
                int date = listI0.get(size - 1).getDate();
                wm4.c("SyncSleepDataStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
