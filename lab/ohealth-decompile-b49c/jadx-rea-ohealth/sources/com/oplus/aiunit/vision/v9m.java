package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBOvulation;
import com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.menstrualcycle.OvulationPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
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
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 =2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0013\u001a*\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b0\u0010j\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b`\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\f2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ+\u0010\u001c\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J-\u0010&\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\b\u0010\u0018\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0011H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010+J\u001f\u0010/\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u0015H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J!\u00107\u001a\u0002062\u0006\u00104\u001a\u00020\n2\b\u00105\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/v9m;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/menstrualcycle/OvulationPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBOvulation;", "list", "", "j0", "(Ljava/util/List;)V", "dbDataList", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "c0", "(Ljava/util/List;)Ljava/util/HashMap;", "", "b0", "()J", TtmlNode.TAG_BODY, "m0", "dataPOJOList", "data", "n0", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/menstrualcycle/OvulationPOJO$DataListBean;", "a0", "(Ljava/util/List;)Ljava/util/List;", "", "startDate", "k0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "e0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/m0e;", "d0", "()Lcom/oplus/aiunit/vision/m0e;", "oldData", "newData", "", "l0", "(Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBOvulation;Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBOvulation;)Z", "Lcom/oplus/aiunit/vision/a0e;", "o", "Lcom/oplus/aiunit/vision/a0e;", "dao", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncOvulation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncOvulation.kt\ncom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncOvulation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,327:1\n739#2,9:328\n1869#2:341\n1869#2,2:342\n1870#2:344\n1869#2:345\n1869#2,2:346\n1870#2:348\n1869#2:349\n1869#2,2:350\n1870#2:352\n37#3:337\n36#3,3:338\n*S KotlinDebug\n*F\n+ 1 SyncOvulation.kt\ncom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncOvulation\n*L\n107#1:328,9\n187#1:341\n195#1:342,2\n187#1:344\n295#1:345\n296#1:346,2\n295#1:348\n78#1:349\n79#1:350,2\n78#1:352\n108#1:337\n108#1:338,3\n*E\n"})
/* loaded from: classes8.dex */
public final class v9m extends v2m<ResponseVersionsData<OvulationPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final a0e dao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/v9m$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<List<DBOvulation>> j;

        public b(List<List<DBOvulation>> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncOvulation", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncOvulation", "pushData success: " + result.getModifiedTime());
            v9m.this.e0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9m(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        a0e a0eVarJ0 = this.d.j0();
        Intrinsics.checkNotNullExpressionValue(a0eVarJ0, "ovulationDao(...)");
        this.dao = a0eVarJ0;
    }

    private final List<OvulationPOJO.DataListBean> a0(List<DBOvulation> list) {
        ArrayList arrayList = new ArrayList();
        for (DBOvulation dBOvulation : list) {
            OvulationPOJO.DataListBean dataListBean = new OvulationPOJO.DataListBean();
            dataListBean.setOvulationDateTimestamp(h55.a(dBOvulation.getOvulaDate()));
            dataListBean.setPredictionSource(dBOvulation.getOvulationPreType());
            dataListBean.setPredictedTimestamp(dBOvulation.getOvulaDateAlgorTime());
            dataListBean.setPeriodStartTimestamp(h55.a(dBOvulation.getOvulaBeginDate()));
            dataListBean.setPeriodEndTimestamp(h55.a(dBOvulation.getOvulaEndDate()));
            dataListBean.setStartTimestamp(dataListBean.getOvulationDateTimestamp());
            if (dBOvulation.getOvulaDateAlgorTime() > 1679281385000L && dBOvulation.getOvulaBeginDate() > 0) {
                arrayList.add(dataListBean);
            }
        }
        wm4.c("SyncOvulation", "buildDataList:" + arrayList);
        return arrayList;
    }

    private final long b0() {
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        if (MenstrualCycleDeleteHelper.k(ssoid)) {
            return 0L;
        }
        a0e a0eVar = this.dao;
        String ssoid2 = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
        return a0eVar.c(ssoid2);
    }

    private final HashMap<String, List<DBOvulation>> c0(List<DBOvulation> dbDataList) {
        HashMap<String, List<DBOvulation>> map = new HashMap<>();
        for (DBOvulation dBOvulation : dbDataList) {
            List<DBOvulation> list = map.get(dBOvulation.getDataClient() + "_" + dBOvulation.getOvulaDate());
            if (list == null || list.isEmpty()) {
                map.put(dBOvulation.getDataClient() + "_" + dBOvulation.getOvulaDate(), CollectionsKt.mutableListOf(dBOvulation));
            } else {
                List<DBOvulation> list2 = map.get(dBOvulation.getDataClient() + "_" + dBOvulation.getOvulaDate());
                if (list2 != null) {
                    list2.add(dBOvulation);
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0(List<List<DBOvulation>> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int ovulaDate = list.get(0).get(0).getOvulaDate();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            for (DBOvulation dBOvulation : (List) it.next()) {
                concurrentHashMap.put(dBOvulation.getDataClient() + "_" + dBOvulation.getOvulationPreType() + "_" + dBOvulation.getOvulaDate(), dBOvulation);
                copyOnWriteArrayList.add(Integer.valueOf(dBOvulation.getOvulaDate()));
                if (dBOvulation.getOvulaDate() > ovulaDate) {
                    ovulaDate = dBOvulation.getOvulaDate();
                }
            }
        }
        a0e a0eVar = this.dao;
        List<Integer> listListOf = CollectionsKt.listOf(Integer.valueOf(ovulaDate));
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBOvulation> listL = a0eVar.l(listListOf, ssoid);
        for (DBOvulation dBOvulation2 : listL) {
            String str = dBOvulation2.getDataClient() + "_" + dBOvulation2.getOvulationPreType() + "_" + dBOvulation2.getOvulaDate();
            if (dBOvulation2.getOvulaDate() == ovulaDate || l0(dBOvulation2, (DBOvulation) concurrentHashMap.get(str))) {
                dBOvulation2.setSyncStatus(1);
            }
            dBOvulation2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBOvulation2.getModifiedTimestamp());
        }
        this.dao.b(listL);
    }

    public static final ocd f0(v9m v9mVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return v9mVar.d0().a(v9mVar.getVirtualSsoid(), v9mVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd g0(v9m v9mVar, long j, long j2) {
        return v9mVar.d0().c(v9mVar.getVirtualSsoid(), v9mVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
    }

    public static final Unit h0(v9m v9mVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        v9mVar.m0(response.getDataList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            List<OvulationPOJO.DataListBean> details = ((OvulationPOJO) it2.next()).getDetails();
            if (details != null) {
                Iterator<T> it3 = details.iterator();
                while (it3.hasNext()) {
                    linkedHashSet.add(Long.valueOf(((OvulationPOJO.DataListBean) it3.next()).getModifiedTimestamp()));
                }
            }
        }
        return CollectionsKt.toList(linkedHashSet);
    }

    private final void j0(List<List<DBOvulation>> list) {
        wm4.c("SyncOvulation", "pushData start!");
        wm4.a("SyncOvulation", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<List<DBOvulation>> it = list.iterator();
        while (it.hasNext()) {
            n0(arrayList, it.next());
        }
        d0().b(arrayList).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBOvulation> k0(int startDate) {
        a0e a0eVar = this.dao;
        int i = h55.i(System.currentTimeMillis());
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBOvulation> listF = a0eVar.f(startDate, i, 5000, 0, ssoid);
        wm4.a("SyncOvulation", "getUploadData ssoid: " + this.b + ", size: " + listF.size());
        return listF;
    }

    private final void m0(List<OvulationPOJO> body) {
        if (body != null) {
            wm4.a("SyncOvulation", "saveDownloadData list: " + body);
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            ArrayList arrayList = new ArrayList();
            for (OvulationPOJO ovulationPOJO : body) {
                List<OvulationPOJO.DataListBean> details = ovulationPOJO.getDetails();
                if (details == null || details.isEmpty()) {
                    wm4.d("SyncOvulation", "saveResult data list is empty");
                } else {
                    String dataClient = ovulationPOJO.getDataClient();
                    String clientModel = ovulationPOJO.getClientModel();
                    String str = this.b;
                    List<OvulationPOJO.DataListBean> details2 = ovulationPOJO.getDetails();
                    if (details2 != null) {
                        for (OvulationPOJO.DataListBean dataListBean : details2) {
                            Intrinsics.checkNotNull(str);
                            if (MenstrualCycleDeleteHelper.s(str, dataListBean.getPredictedTimestamp())) {
                                int i = h55.i(dataListBean.getOvulationDateTimestamp());
                                String str2 = dataClient + "_" + dataListBean.getPredictionSource() + "_" + i;
                                DBOvulation dBOvulation = new DBOvulation();
                                dBOvulation.setSsoid(str);
                                dBOvulation.setDataClient(dataClient == null ? "" : dataClient);
                                dBOvulation.setClientModel(clientModel);
                                dBOvulation.setOvulaDate(i);
                                dBOvulation.setOvulationPreType(dataListBean.getPredictionSource());
                                dBOvulation.setOvulaDateAlgorTime(dataListBean.getPredictedTimestamp());
                                dBOvulation.setOvulaBeginDate(h55.i(dataListBean.getPeriodStartTimestamp()));
                                dBOvulation.setOvulaEndDate(h55.i(dataListBean.getPeriodEndTimestamp()));
                                dBOvulation.setDisplay(1);
                                dBOvulation.setSyncStatus(1);
                                dBOvulation.setModifiedTimestamp(dataListBean.getModifiedTimestamp());
                                concurrentHashMap.put(str2, dBOvulation);
                                arrayList.add(Integer.valueOf(i));
                            }
                        }
                    }
                }
            }
            if (concurrentHashMap.isEmpty()) {
                wm4.d("SyncOvulation", "saveDownloadData filtered by delete watermark");
                return;
            }
            a0e a0eVar = this.dao;
            List<Integer> listDistinct = CollectionsKt.distinct(arrayList);
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            for (DBOvulation dBOvulation2 : a0eVar.l(listDistinct, ssoid)) {
                String str3 = dBOvulation2.getDataClient() + "_" + dBOvulation2.getOvulationPreType() + "_" + dBOvulation2.getOvulaDate();
                if (!l0(dBOvulation2, (DBOvulation) concurrentHashMap.get(str3)) && dBOvulation2.getSyncStatus() == 0) {
                    wm4.c("SyncOvulation", "save download data, local has same client new data, k:" + str3);
                    DBOvulation dBOvulation3 = (DBOvulation) concurrentHashMap.get(str3);
                    dBOvulation2.setModifiedTimestamp(dBOvulation3 != null ? dBOvulation3.getModifiedTimestamp() : dBOvulation2.getModifiedTimestamp());
                    concurrentHashMap.put(str3, dBOvulation2);
                }
            }
            this.dao.a(CollectionsKt.distinct(concurrentHashMap.values()));
        }
    }

    private final void n0(List<OvulationPOJO> dataPOJOList, List<DBOvulation> data) {
        OvulationPOJO ovulationPOJO = new OvulationPOJO();
        ovulationPOJO.setDataClient(data.get(0).getDataClient());
        ovulationPOJO.setClientModel(data.get(0).getClientModel());
        ovulationPOJO.setDetails(a0(data));
        List<OvulationPOJO.DataListBean> details = ovulationPOJO.getDetails();
        if (details == null || details.isEmpty()) {
            return;
        }
        dataPOJOList.add(ovulationPOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncOvulation", "pullDataByVersion begin!");
        SyncData.M(this, b0(), new Function1() { // from class: com.oplus.aiunit.vision.r9m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v9m.f0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.s9m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return v9m.g0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.t9m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v9m.h0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.u9m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v9m.i0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final m0e d0() {
        Object objB = k3h.b(m0e.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (m0e) objB;
    }

    public final boolean l0(DBOvulation oldData, DBOvulation newData) {
        return newData != null && oldData.getOvulaDate() == newData.getOvulaDate() && oldData.getOvulationPreType() == newData.getOvulationPreType() && oldData.getOvulaBeginDate() == newData.getOvulaBeginDate() && oldData.getOvulaEndDate() == newData.getOvulaEndDate();
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "OVULATION";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        List listEmptyList;
        wm4.c("SyncOvulation", "pushData() enter!");
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        MenstrualCycleDeleteHelper.c(ssoid);
        int ovulaDate = 20230101;
        do {
            try {
                List<DBOvulation> listK0 = k0(ovulaDate);
                size = 0;
                if (listK0.isEmpty()) {
                    wm4.c("SyncOvulation", "pushData has no data");
                } else {
                    HashMap<String, List<DBOvulation>> mapC0 = c0(listK0);
                    wm4.c("SyncOvulation", "pushData() realCalculateData size:" + mapC0.size());
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, List<DBOvulation>> entry : mapC0.entrySet()) {
                        String key = entry.getKey();
                        List<DBOvulation> value = entry.getValue();
                        int size2 = mapC0.size();
                        List<String> listSplit = new Regex("_").split(key, 0);
                        if (listSplit.isEmpty()) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                            while (listIterator.hasPrevious()) {
                                if (listIterator.previous().length() != 0) {
                                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                    break;
                                }
                            }
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        wm4.c("SyncOvulation", "pushData realCalculateData size need push days is:" + size2 + ", current date is:" + ((String[]) listEmptyList.toArray(new String[0]))[1]);
                        List listV = v(value, 300);
                        Intrinsics.checkNotNull(listV);
                        arrayList.addAll(listV);
                    }
                    int size3 = arrayList.size();
                    while (size < size3) {
                        int i = size + 10;
                        j0(arrayList.subList(size, RangesKt.coerceAtMost(i, size3)));
                        size = i;
                    }
                    size = listK0.size();
                    ovulaDate = listK0.get(size - 1).getOvulaDate();
                    wm4.c("SyncOvulation", "pushData startDate:" + ovulaDate);
                }
            } catch (Exception e) {
                wm4.b("SyncOvulation", "pushData error: " + e.getMessage());
                return;
            }
        } while (size >= 5000);
    }
}
