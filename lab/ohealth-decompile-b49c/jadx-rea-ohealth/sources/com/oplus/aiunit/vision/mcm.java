package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepHeartRateStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.newsleep.SleepHeartRateStatPOJO;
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
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 42\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\r2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010 J\u001f\u0010$\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010%J%\u0010)\u001a\u00020\r2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030&2\u0006\u0010(\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020-2\u0006\u0010+\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/mcm;", "Lcom/oplus/aiunit/vision/t2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/newsleep/SleepHeartRateStatPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/mfj;", "e0", "()Lcom/oplus/aiunit/vision/mfj;", "Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepHeartRateStat;", "list", "", "k0", "(Ljava/util/List;)V", "", "startDate", "l0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", TtmlNode.TAG_BODY, "f0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "d0", "()J", "n0", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "", "pojoList", "data", "o0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepHeartRateStat;)V", "oldData", "newData", "", "m0", "(Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepHeartRateStat;Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepHeartRateStat;)Z", "Lcom/oplus/aiunit/vision/y3j;", "o", "Lcom/oplus/aiunit/vision/y3j;", "mDao", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSleepHeartRateStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSleepHeartRateStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/newsleep/SyncSleepHeartRateStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n1869#2,2:231\n*S KotlinDebug\n*F\n+ 1 SyncSleepHeartRateStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/newsleep/SyncSleepHeartRateStat\n*L\n160#1:231,2\n*E\n"})
/* loaded from: classes8.dex */
public final class mcm extends t2m<List<? extends SleepHeartRateStatPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final y3j mDao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/mcm$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBSleepHeartRateStat> j;

        public b(List<DBSleepHeartRateStat> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSleepHeartRateStat", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSleepHeartRateStat", "pushData success: " + result.getModifiedTime());
            mcm.this.f0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mcm(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        y3j y3jVarB0 = this.d.B0();
        Intrinsics.checkNotNullExpressionValue(y3jVarB0, "sleepHeartRateStatDao(...)");
        this.mDao = y3jVarB0;
    }

    private final long d0() {
        y3j y3jVar = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(y3jVar.c(ssoid), getEarliestVersion());
    }

    private final mfj e0() {
        Object objB = k3h.b(mfj.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (mfj) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(List<DBSleepHeartRateStat> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBSleepHeartRateStat dBSleepHeartRateStat : list) {
            concurrentHashMap.put(Integer.valueOf(dBSleepHeartRateStat.getDate()), dBSleepHeartRateStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBSleepHeartRateStat.getDate()));
            if (dBSleepHeartRateStat.getDate() > date) {
                date = dBSleepHeartRateStat.getDate();
            }
        }
        y3j y3jVar = this.mDao;
        List<Integer> listDistinct = CollectionsKt.distinct(copyOnWriteArrayList);
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSleepHeartRateStat> listL = y3jVar.l(listDistinct, ssoid);
        for (DBSleepHeartRateStat dBSleepHeartRateStat2 : listL) {
            if (dBSleepHeartRateStat2.getDate() != date || m0(dBSleepHeartRateStat2, (DBSleepHeartRateStat) concurrentHashMap.get(Integer.valueOf(dBSleepHeartRateStat2.getDate())))) {
                dBSleepHeartRateStat2.setSyncStatus(1);
            }
            dBSleepHeartRateStat2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBSleepHeartRateStat2.getModifiedTimestamp());
        }
        this.mDao.a(listL);
    }

    public static final ocd g0(mcm mcmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarN = mcmVar.e0().n(mcmVar.getVirtualSsoid(), mcmVar.getEncryptedFriendSsoid(), it);
        Intrinsics.checkNotNullExpressionValue(ocdVarN, "querySleepHeartRateStatVersionList(...)");
        return ocdVarN;
    }

    public static final ocd h0(mcm mcmVar, long j, long j2) {
        ocd<DBBaseResponse<List<SleepHeartRateStatPOJO>>> ocdVarI = mcmVar.e0().i(mcmVar.getVirtualSsoid(), mcmVar.getEncryptedFriendSsoid(), new PullHealthDataVersionParams(j));
        Intrinsics.checkNotNullExpressionValue(ocdVarI, "querySleepHeartRateStatData(...)");
        return ocdVarI;
    }

    public static final Unit i0(mcm mcmVar, List response) {
        Intrinsics.checkNotNullParameter(response, "response");
        mcmVar.n0(response);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((SleepHeartRateStatPOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void k0(List<DBSleepHeartRateStat> list) {
        wm4.c("SyncSleepHeartRateStat", "pushData start!");
        wm4.a("SyncSleepHeartRateStat", "pushData push data size: " + list.size());
        ArrayList arrayList = new ArrayList();
        Iterator<DBSleepHeartRateStat> it = list.iterator();
        while (it.hasNext()) {
            o0(arrayList, it.next());
        }
        e0().r(arrayList).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBSleepHeartRateStat> l0(int startDate) {
        y3j y3jVar = this.mDao;
        int i = h55.i(System.currentTimeMillis());
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSleepHeartRateStat> listF = y3jVar.f(startDate, i, 5000, 0, ssoid);
        wm4.a("SyncSleepHeartRateStat", "getUploadData ssoid: " + this.b);
        return listF;
    }

    private final void n0(List<SleepHeartRateStatPOJO> body) {
        if (body != null) {
            wm4.a("SyncSleepHeartRateStat", "saveDownloadData list: " + body);
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (SleepHeartRateStatPOJO sleepHeartRateStatPOJO : body) {
                Integer numValueOf = Integer.valueOf(sleepHeartRateStatPOJO.getDate());
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                int date = sleepHeartRateStatPOJO.getDate();
                Integer minHeartRate = sleepHeartRateStatPOJO.getMinHeartRate();
                int iIntValue = 0;
                int iIntValue2 = minHeartRate != null ? minHeartRate.intValue() : 0;
                Integer maxHeartRate = sleepHeartRateStatPOJO.getMaxHeartRate();
                int iIntValue3 = maxHeartRate != null ? maxHeartRate.intValue() : 0;
                Integer reasonableRangeLow = sleepHeartRateStatPOJO.getReasonableRangeLow();
                int iIntValue4 = reasonableRangeLow != null ? reasonableRangeLow.intValue() : 0;
                Integer reasonableRangeHigh = sleepHeartRateStatPOJO.getReasonableRangeHigh();
                int iIntValue5 = reasonableRangeHigh != null ? reasonableRangeHigh.intValue() : 0;
                int warningNumber = sleepHeartRateStatPOJO.getWarningNumber();
                Integer avgSleepHeartRate = sleepHeartRateStatPOJO.getAvgSleepHeartRate();
                if (avgSleepHeartRate != null) {
                    iIntValue = avgSleepHeartRate.intValue();
                }
                concurrentHashMap.put(numValueOf, new DBSleepHeartRateStat(ssoid, date, iIntValue2, iIntValue3, iIntValue4, iIntValue5, warningNumber, iIntValue, 1, sleepHeartRateStatPOJO.getModifiedTimestamp()));
            }
            wm4.a("SyncSleepHeartRateStat", "saveDownloadData db list: " + CollectionsKt.distinct(concurrentHashMap.values()));
            y3j y3jVar = this.mDao;
            List<Integer> listDistinct = CollectionsKt.distinct(concurrentHashMap.keySet());
            String ssoid2 = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
            for (DBSleepHeartRateStat dBSleepHeartRateStat : y3jVar.l(listDistinct, ssoid2)) {
                if (!m0(dBSleepHeartRateStat, (DBSleepHeartRateStat) concurrentHashMap.get(Integer.valueOf(dBSleepHeartRateStat.getDate()))) && dBSleepHeartRateStat.getSyncStatus() == 0) {
                    wm4.c("SyncSleepHeartRateStat", "save download data, local has same client new data, k:" + dBSleepHeartRateStat.getDate());
                    DBSleepHeartRateStat dBSleepHeartRateStat2 = (DBSleepHeartRateStat) concurrentHashMap.get(Integer.valueOf(dBSleepHeartRateStat.getDate()));
                    dBSleepHeartRateStat.setModifiedTimestamp(dBSleepHeartRateStat2 != null ? dBSleepHeartRateStat2.getModifiedTimestamp() : dBSleepHeartRateStat.getModifiedTimestamp());
                    concurrentHashMap.put(Integer.valueOf(dBSleepHeartRateStat.getDate()), dBSleepHeartRateStat);
                }
            }
            this.mDao.a(CollectionsKt.distinct(concurrentHashMap.values()));
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncSleepHeartRateStat", "pullDataByVersion begin!");
        SyncData.M(this, d0(), new Function1() { // from class: com.oplus.aiunit.vision.icm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mcm.g0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.jcm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return mcm.h0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.kcm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mcm.i0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.lcm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mcm.j0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SLEEP_HEART_RATE_STAT";
    }

    public final boolean m0(DBSleepHeartRateStat oldData, DBSleepHeartRateStat newData) {
        return newData != null && oldData.getMinHeartRate() == newData.getMinHeartRate() && oldData.getMaxHeartRate() == newData.getMaxHeartRate() && oldData.getReasonableRangeLow() == newData.getReasonableRangeLow() && oldData.getReasonableRangeHigh() == newData.getReasonableRangeHigh() && oldData.getWarningNumber() == newData.getWarningNumber() && oldData.getAvgSleepHeartRate() == newData.getAvgSleepHeartRate();
    }

    public final void o0(List<SleepHeartRateStatPOJO> pojoList, DBSleepHeartRateStat data) {
        SleepHeartRateStatPOJO sleepHeartRateStatPOJO = new SleepHeartRateStatPOJO();
        sleepHeartRateStatPOJO.setDate(data.getDate());
        if (!cgl.p(Integer.valueOf(data.getMinHeartRate()))) {
            sleepHeartRateStatPOJO.setMinHeartRate(Integer.valueOf(data.getMinHeartRate()));
        }
        sleepHeartRateStatPOJO.setMaxHeartRate(Integer.valueOf(data.getMaxHeartRate()));
        if (!cgl.p(Integer.valueOf(data.getReasonableRangeLow()))) {
            sleepHeartRateStatPOJO.setReasonableRangeLow(Integer.valueOf(data.getReasonableRangeLow()));
        }
        if (!cgl.p(Integer.valueOf(data.getReasonableRangeHigh()))) {
            sleepHeartRateStatPOJO.setReasonableRangeHigh(Integer.valueOf(data.getReasonableRangeHigh()));
        }
        sleepHeartRateStatPOJO.setWarningNumber(data.getWarningNumber());
        if (!cgl.p(Integer.valueOf(data.getAvgSleepHeartRate()))) {
            sleepHeartRateStatPOJO.setAvgSleepHeartRate(Integer.valueOf(data.getAvgSleepHeartRate()));
        }
        sleepHeartRateStatPOJO.setModifiedTimestamp(data.getModifiedTimestamp());
        pojoList.add(sleepHeartRateStatPOJO);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSleepHeartRateStat", "pushData() enter!");
        int i2 = 20230101;
        do {
            List<DBSleepHeartRateStat> listL0 = l0(i2);
            if (listL0.isEmpty()) {
                wm4.c("SyncSleepHeartRateStat", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listL0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    k0((List) it.next());
                }
                int size = listL0.size();
                int date = listL0.get(size - 1).getDate();
                wm4.c("SyncSleepHeartRateStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
