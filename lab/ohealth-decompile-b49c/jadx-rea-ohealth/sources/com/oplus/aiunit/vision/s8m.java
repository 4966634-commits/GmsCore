package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.metric.DBMetricData;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.metric.MetricDataPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 +2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u001bJ\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/s8m;", "Lcom/oplus/aiunit/vision/t2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/metric/MetricDataPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/metric/DBMetricData;", "list", "", "k0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "m0", "", "startTimestamp", "l0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "f0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "startTime", "endTime", "c", "(JJ)V", "r", "Lcom/oplus/aiunit/vision/m8c;", "e0", "()Lcom/oplus/aiunit/vision/m8c;", "Lcom/oplus/aiunit/vision/d8c;", "o", "Lcom/oplus/aiunit/vision/d8c;", "mDao", "d0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncMetricData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncMetricData.kt\ncom/heytap/databaseengineservice/sync/syncdata/metric/SyncMetricData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n1869#2,2:186\n1869#2,2:188\n*S KotlinDebug\n*F\n+ 1 SyncMetricData.kt\ncom/heytap/databaseengineservice/sync/syncdata/metric/SyncMetricData\n*L\n146#1:186,2\n67#1:188,2\n*E\n"})
/* loaded from: classes8.dex */
public final class s8m extends t2m<List<MetricDataPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final d8c mDao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/s8m$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBMetricData> j;

        public b(List<DBMetricData> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncMetricData", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncMetricData", "pushData success: " + result.getModifiedTime());
            s8m.this.f0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8m(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        d8c d8cVarH0 = this.d.h0();
        Intrinsics.checkNotNullExpressionValue(d8cVarH0, "metricDataDao(...)");
        this.mDao = d8cVarH0;
    }

    private final long d0() {
        d8c d8cVar = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(i(d8cVar.c(ssoid)), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(List<DBMetricData> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        for (DBMetricData dBMetricData : list) {
            dBMetricData.setSyncStatus(1);
            dBMetricData.setModifiedTimestamp(body.getModifiedTime());
            arrayList.add(dBMetricData);
        }
        this.mDao.b(arrayList);
    }

    public static final ocd g0(s8m s8mVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return s8mVar.e0().a(s8mVar.getVirtualSsoid(), s8mVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd h0(s8m s8mVar, long j, long j2) {
        return s8mVar.e0().e(s8mVar.getVirtualSsoid(), s8mVar.getEncryptedFriendSsoid(), new PullHealthDataVersionParamsNew(j, 0));
    }

    public static final Unit i0(s8m s8mVar, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        s8mVar.m0(it);
        return Unit.INSTANCE;
    }

    public static final List j0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(Long.valueOf(((MetricDataPOJO) it2.next()).getModifiedTimestamp()));
        }
        return CollectionsKt.toList(linkedHashSet);
    }

    private final void k0(List<DBMetricData> list) {
        wm4.c("SyncMetricData", "pushData start, size:" + list.size());
        wm4.a("SyncMetricData", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        for (DBMetricData dBMetricData : list) {
            MetricDataPOJO metricDataPOJO = new MetricDataPOJO();
            metricDataPOJO.setType(dBMetricData.getType());
            metricDataPOJO.setValue(dBMetricData.getValue());
            metricDataPOJO.setStartTimestamp(dBMetricData.getTimestamp());
            metricDataPOJO.setDataClient(dBMetricData.getDataClient());
            arrayList.add(metricDataPOJO);
        }
        e0().b(arrayList).D0(s2m.INSTANCE.a()).f(new b(list));
    }

    private final List<DBMetricData> l0(long startTimestamp) {
        d8c d8cVar = this.mDao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBMetricData> listD = d8cVar.d(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid, CollectionsKt.listOf(1));
        wm4.a("SyncMetricData", "queryUploadData ssoid: " + this.b + ", size:" + listD.size());
        return listD;
    }

    private final void m0(List<MetricDataPOJO> body) {
        List<MetricDataPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncMetricData", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncMetricData", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        String str = this.b;
        for (MetricDataPOJO metricDataPOJO : body) {
            Intrinsics.checkNotNull(str);
            String dataClient = metricDataPOJO.getDataClient();
            if (dataClient == null) {
                dataClient = "";
            }
            arrayList.add(new DBMetricData(str, dataClient, metricDataPOJO.getStartTimestamp(), metricDataPOJO.getType(), (int) metricDataPOJO.getValue(), 1, metricDataPOJO.getModifiedTimestamp()));
        }
        this.mDao.a(arrayList);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncMetricData", "pullDataByVersion begin!");
        SyncData.M(this, d0(), new Function1() { // from class: com.oplus.aiunit.vision.o8m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s8m.g0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.p8m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return s8m.h0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.q8m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s8m.i0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.r8m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s8m.j0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final m8c e0() {
        Object objB = k3h.b(m8c.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (m8c) objB;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "METRIC_DATA";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncMetricData", "pushData() enter!");
        long j = 1746028800000L;
        do {
            List<DBMetricData> listL0 = l0(j);
            if (listL0.isEmpty()) {
                wm4.c("SyncMetricData", "have not detail data to upload");
                i = 0;
            } else {
                if (c7b.INSTANCE.a().length() == 0) {
                    wm4.c("SyncMetricData", "pushData, getSymmetricKey is empty stop push");
                    return;
                }
                wm4.c("SyncMetricData", "pushData() uploadDataList size:" + listL0.size());
                for (List<DBMetricData> list : v(listL0, 300)) {
                    Intrinsics.checkNotNull(list);
                    k0(list);
                }
                int size = listL0.size();
                long timestamp = listL0.get(size - 1).getTimestamp();
                wm4.c("SyncMetricData", "pushData startTimestamp:" + timestamp);
                i = size;
                j = timestamp;
            }
        } while (i >= 5000);
    }
}
