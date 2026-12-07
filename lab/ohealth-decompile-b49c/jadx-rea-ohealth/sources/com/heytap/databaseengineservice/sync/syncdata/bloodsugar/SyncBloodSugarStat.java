package com.heytap.databaseengineservice.sync.syncdata.bloodsugar;

import androidx.camera.video.AudioStats;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.bloodsugar.BloodSugarStatPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import com.heytap.databaseengineservice.sync.syncdata.bloodsugar.SyncBloodSugarStat;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gw1;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pv1;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.uck;
import com.oplus.aiunit.vision.v2m;
import com.oplus.aiunit.vision.wm4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 =2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000b2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\rJ$\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010#J\u001f\u0010'\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0016H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J%\u0010.\u001a\u00020\u000b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u0002022\u0006\u00100\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b3\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/bloodsugar/SyncBloodSugarStat;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/bloodsugar/BloodSugarStatPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;", "list", "", "i0", "(Ljava/util/List;)V", "", "startDate", "j0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", TtmlNode.TAG_BODY, "d0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "b0", "()J", "l0", "", "pushPOJOList", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "n0", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/gw1;", "c0", "()Lcom/oplus/aiunit/vision/gw1;", "pojoList", "data", "m0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;)V", "oldData", "newData", "", "k0", "(Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;)Z", "Lcom/oplus/aiunit/vision/pv1;", "o", "Lcom/oplus/aiunit/vision/pv1;", "dao", "Lkotlinx/coroutines/CoroutineScope;", TtmlNode.TAG_P, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncBloodSugarStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncBloodSugarStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/bloodsugar/SyncBloodSugarStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,259:1\n1869#2,2:260\n1869#2,2:262\n1869#2,2:264\n*S KotlinDebug\n*F\n+ 1 SyncBloodSugarStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/bloodsugar/SyncBloodSugarStat\n*L\n172#1:260,2\n218#1:262,2\n81#1:264,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncBloodSugarStat extends v2m<ResponseVersionsData<BloodSugarStatPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final pv1 dao;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncBloodSugarStat(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        pv1 pv1VarS = this.d.s();
        Intrinsics.checkNotNullExpressionValue(pv1VarS, "bloodSugarStatDao(...)");
        this.dao = pv1VarS;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("SyncBloodSugarStat")));
    }

    private final long b0() {
        pv1 pv1Var = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(pv1Var.c(ssoid), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(List<DBBloodSugarStat> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBBloodSugarStat dBBloodSugarStat : list) {
            concurrentHashMap.put(Integer.valueOf(dBBloodSugarStat.getDate()), dBBloodSugarStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBBloodSugarStat.getDate()));
            if (dBBloodSugarStat.getDate() > date) {
                date = dBBloodSugarStat.getDate();
            }
        }
        pv1 pv1Var = this.dao;
        List<Integer> listDistinct = CollectionsKt.distinct(copyOnWriteArrayList);
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBBloodSugarStat> listL = pv1Var.l(listDistinct, ssoid);
        for (DBBloodSugarStat dBBloodSugarStat2 : listL) {
            if (dBBloodSugarStat2.getDate() != date || k0(dBBloodSugarStat2, (DBBloodSugarStat) concurrentHashMap.get(Integer.valueOf(dBBloodSugarStat2.getDate())))) {
                dBBloodSugarStat2.setSyncStatus(1);
            }
            dBBloodSugarStat2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBBloodSugarStat2.getModifiedTimestamp());
        }
        this.dao.b(listL);
    }

    public static final ocd e0(SyncBloodSugarStat syncBloodSugarStat, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return syncBloodSugarStat.c0().a(syncBloodSugarStat.getVirtualSsoid(), syncBloodSugarStat.getEncryptedFriendSsoid(), it);
    }

    public static final ocd f0(SyncBloodSugarStat syncBloodSugarStat, long j, long j2) {
        return syncBloodSugarStat.c0().c(syncBloodSugarStat.getVirtualSsoid(), syncBloodSugarStat.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
    }

    public static final Unit g0(SyncBloodSugarStat syncBloodSugarStat, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        PullSportHealthDataRspBody pullSportHealthDataRspBody = new PullSportHealthDataRspBody();
        pullSportHealthDataRspBody.setResultList(response.getDataList());
        syncBloodSugarStat.l0(pullSportHealthDataRspBody.getResultList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((BloodSugarStatPOJO) it2.next()).getModifiedTimestamp()));
        }
        return arrayList;
    }

    private final void i0(List<DBBloodSugarStat> list) {
        wm4.c("SyncBloodSugarStat", "pushData start!");
        wm4.a("SyncBloodSugarStat", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBBloodSugarStat> it = list.iterator();
        while (it.hasNext()) {
            m0(arrayList, it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncBloodSugarStat$pushData$2(this, arrayList, list, null), 3, null);
    }

    private final List<DBBloodSugarStat> j0(int startDate) {
        pv1 pv1Var = this.dao;
        int i = h55.i(System.currentTimeMillis());
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBBloodSugarStat> listF = pv1Var.f(startDate, i, 5000, 0, ssoid);
        wm4.a("SyncBloodSugarStat", "getUploadData ssoid: " + this.b);
        return listF;
    }

    private final void l0(List<BloodSugarStatPOJO> body) {
        if (body != null) {
            wm4.a("SyncBloodSugarStat", "saveDownloadData list: " + body);
            ArrayList arrayList = new ArrayList();
            for (BloodSugarStatPOJO bloodSugarStatPOJO : body) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                arrayList.add(new DBBloodSugarStat(ssoid, bloodSugarStatPOJO.getDataClient(), bloodSugarStatPOJO.getClientModel(), bloodSugarStatPOJO.getDate(), bloodSugarStatPOJO.getTimezone(), Double.valueOf(bloodSugarStatPOJO.getAverage()), Double.valueOf(bloodSugarStatPOJO.getMin()), Double.valueOf(bloodSugarStatPOJO.getMax()), bloodSugarStatPOJO.getWarningCounts(), bloodSugarStatPOJO.getHighCounts(), bloodSugarStatPOJO.getNormalCounts(), bloodSugarStatPOJO.getLowCounts(), bloodSugarStatPOJO.getNormalPercent(), bloodSugarStatPOJO.getLowThreshold(), bloodSugarStatPOJO.getHighThreshold(), bloodSugarStatPOJO.getGoalAchieved(), bloodSugarStatPOJO.getDeviceActiveTime(), 1, bloodSugarStatPOJO.getModifiedTimestamp()));
            }
            if (Intrinsics.areEqual(qm.a.b(), this.b)) {
                String ssoid2 = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
                if (!StringsKt.startsWith$default(ssoid2, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                    uck.b(1059).a(new ArrayList(arrayList), false);
                    return;
                }
            }
            this.dao.a(arrayList);
            wm4.c("SyncBloodSugarStat", "saveDownloadData friend data");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object n0(List<BloodSugarStatPOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return c0().b(list, continuation);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncBloodSugarStat", "pullDataByVersion begin!");
        SyncData.M(this, b0(), new Function1() { // from class: com.oplus.aiunit.vision.w1m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncBloodSugarStat.e0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.x1m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SyncBloodSugarStat.f0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.y1m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncBloodSugarStat.g0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.z1m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncBloodSugarStat.h0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final gw1 c0() {
        Object objB = k3h.b(gw1.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (gw1) objB;
    }

    public final boolean k0(DBBloodSugarStat oldData, DBBloodSugarStat newData) {
        return newData != null && Intrinsics.areEqual(oldData.getAverage(), newData.getAverage()) && Intrinsics.areEqual(oldData.getMin(), newData.getMin()) && Intrinsics.areEqual(oldData.getMax(), newData.getMax()) && oldData.getWarningCounts() == newData.getWarningCounts() && oldData.getHighCounts() == newData.getHighCounts() && oldData.getNormalCounts() == newData.getNormalCounts() && oldData.getLowCounts() == newData.getLowCounts() && oldData.getNormalPercent() == newData.getNormalPercent() && oldData.getLowThreshold() == newData.getLowThreshold() && oldData.getHighThreshold() == newData.getHighThreshold() && oldData.getGoalAchieved() == newData.getGoalAchieved() && oldData.getDeviceActiveTime() == newData.getDeviceActiveTime();
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "BLOOD_SUGAR_STAT";
    }

    public final void m0(List<BloodSugarStatPOJO> pojoList, DBBloodSugarStat data) {
        BloodSugarStatPOJO bloodSugarStatPOJO = new BloodSugarStatPOJO();
        String dataClient = data.getDataClient();
        if (dataClient == null) {
            dataClient = "";
        }
        bloodSugarStatPOJO.setDataClient(dataClient);
        String clientModel = data.getClientModel();
        bloodSugarStatPOJO.setClientModel(clientModel != null ? clientModel : "");
        bloodSugarStatPOJO.setDate(data.getDate());
        bloodSugarStatPOJO.setTimezone(data.getTimezone());
        Double average = data.getAverage();
        double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        bloodSugarStatPOJO.setAverage(average != null ? average.doubleValue() : 0.0d);
        Double min = data.getMin();
        bloodSugarStatPOJO.setMin(min != null ? min.doubleValue() : 0.0d);
        Double max = data.getMax();
        if (max != null) {
            dDoubleValue = max.doubleValue();
        }
        bloodSugarStatPOJO.setMax(dDoubleValue);
        bloodSugarStatPOJO.setWarningCounts(data.getWarningCounts());
        bloodSugarStatPOJO.setHighCounts(data.getHighCounts());
        bloodSugarStatPOJO.setNormalCounts(data.getNormalCounts());
        bloodSugarStatPOJO.setLowCounts(data.getLowCounts());
        bloodSugarStatPOJO.setNormalPercent(data.getNormalPercent());
        bloodSugarStatPOJO.setLowThreshold(data.getLowThreshold());
        bloodSugarStatPOJO.setHighThreshold(data.getHighThreshold());
        bloodSugarStatPOJO.setGoalAchieved(data.getGoalAchieved());
        bloodSugarStatPOJO.setDeviceActiveTime(data.getDeviceActiveTime());
        pojoList.add(bloodSugarStatPOJO);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncBloodSugarStat", "pushData() enter!");
        int i2 = 20230101;
        do {
            List<DBBloodSugarStat> listJ0 = j0(i2);
            if (listJ0.isEmpty()) {
                wm4.c("SyncBloodSugarStat", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listJ0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    i0((List) it.next());
                }
                int size = listJ0.size();
                int date = listJ0.get(size - 1).getDate();
                wm4.c("SyncBloodSugarStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
