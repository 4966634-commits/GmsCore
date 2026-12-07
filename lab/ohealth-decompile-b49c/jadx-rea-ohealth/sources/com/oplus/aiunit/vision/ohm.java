package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import com.heytap.databaseengineservice.db.table.sunshine.DBVitamin;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.sunshine.VitaminPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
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

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ;2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r`\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010\"\u001a\u00020\u00122\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00122\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b&\u0010\u0014J\u000f\u0010'\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0012H\u0016¢\u0006\u0004\b+\u0010*J\u001f\u0010.\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001cH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/oplus/aiunit/vision/ohm;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/VitaminPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/sunshine/DBVitamin;", "dbDataDetails", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "c0", "(Ljava/util/List;)Ljava/util/HashMap;", "list", "", "j0", "(Ljava/util/List;)V", "pojoList", "data", "m0", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/VitaminPOJO$DataListBean;", "a0", "(Ljava/util/List;)Ljava/util/List;", "", "startTimestamp", "k0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", TtmlNode.TAG_BODY, "e0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "b0", "()J", "l0", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/xoo;", "d0", "()Lcom/oplus/aiunit/vision/xoo;", "Lcom/oplus/aiunit/vision/cno;", "o", "Lcom/oplus/aiunit/vision/cno;", "dao", "Lcom/oplus/aiunit/vision/uvl;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/uvl;", "statDao", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncVitamin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncVitamin.kt\ncom/heytap/databaseengineservice/sync/syncdata/sunshine/SyncVitamin\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,269:1\n739#2,9:270\n1869#2:283\n1869#2,2:284\n1870#2:286\n1869#2:287\n1869#2,2:288\n1870#2:290\n37#3:279\n36#3,3:280\n*S KotlinDebug\n*F\n+ 1 SyncVitamin.kt\ncom/heytap/databaseengineservice/sync/syncdata/sunshine/SyncVitamin\n*L\n105#1:270,9\n231#1:283\n239#1:284,2\n231#1:286\n78#1:287\n79#1:288,2\n78#1:290\n106#1:279\n106#1:280,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ohm extends v2m<ResponseVersionsData<VitaminPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final cno dao;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final uvl statDao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/ohm$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<List<DBVitamin>> j;

        public b(List<List<DBVitamin>> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncVitamin", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncVitamin", "pushData success: " + result.getModifiedTime());
            ohm.this.e0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ohm(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        cno cnoVarJ1 = this.d.j1();
        Intrinsics.checkNotNullExpressionValue(cnoVarJ1, "vitaminDao(...)");
        this.dao = cnoVarJ1;
        uvl uvlVarX0 = this.d.X0();
        Intrinsics.checkNotNullExpressionValue(uvlVarX0, "sunshineStatDao(...)");
        this.statDao = uvlVarX0;
    }

    private final List<VitaminPOJO.DataListBean> a0(List<DBVitamin> list) {
        ArrayList arrayList = new ArrayList();
        for (DBVitamin dBVitamin : list) {
            VitaminPOJO.DataListBean dataListBean = new VitaminPOJO.DataListBean();
            dataListBean.setVitaminNameCode(0);
            dataListBean.setDosage(dBVitamin.getDosage());
            dataListBean.setSource(0);
            dataListBean.setStartTimestamp(dBVitamin.getDataCreatedTimestamp());
            if (dBVitamin.getDataCreatedTimestamp() > 1679281385000L && dBVitamin.getDosage() > 0) {
                arrayList.add(dataListBean);
            }
        }
        wm4.c("SyncVitamin", "buildDataList:" + arrayList);
        return arrayList;
    }

    private final long b0() {
        cno cnoVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(cnoVar.c(ssoid), getEarliestVersion());
    }

    private final HashMap<String, List<DBVitamin>> c0(List<DBVitamin> dbDataDetails) {
        HashMap<String, List<DBVitamin>> map = new HashMap<>();
        for (DBVitamin dBVitamin : dbDataDetails) {
            List<DBVitamin> list = map.get(dBVitamin.getDataClient() + "_" + h55.i(dBVitamin.getDataCreatedTimestamp()));
            if (list == null || list.isEmpty()) {
                map.put(dBVitamin.getDataClient() + "_" + h55.i(dBVitamin.getDataCreatedTimestamp()), CollectionsKt.mutableListOf(dBVitamin));
            } else {
                List<DBVitamin> list2 = map.get(dBVitamin.getDataClient() + "_" + h55.i(dBVitamin.getDataCreatedTimestamp()));
                if (list2 != null) {
                    list2.add(dBVitamin);
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0(List<? extends List<DBVitamin>> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBVitamin>> it = list.iterator();
        while (it.hasNext()) {
            for (DBVitamin dBVitamin : it.next()) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                dBVitamin.setSsoid(ssoid);
                dBVitamin.setSyncStatus(1);
                dBVitamin.setModifiedTimestamp(body.getModifiedTime());
                arrayList.add(dBVitamin);
            }
        }
        this.dao.b(arrayList);
    }

    public static final ocd f0(ohm ohmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ohmVar.d0().a(ohmVar.getVirtualSsoid(), ohmVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd g0(ohm ohmVar, long j, long j2) {
        return ohmVar.d0().c(ohmVar.getVirtualSsoid(), ohmVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
    }

    public static final Unit h0(ohm ohmVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ohmVar.l0(response.getDataList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            List<VitaminPOJO.DataListBean> details = ((VitaminPOJO) it2.next()).getDetails();
            if (details != null) {
                Iterator<T> it3 = details.iterator();
                while (it3.hasNext()) {
                    linkedHashSet.add(Long.valueOf(((VitaminPOJO.DataListBean) it3.next()).getModifiedTimestamp()));
                }
            }
        }
        return CollectionsKt.toList(linkedHashSet);
    }

    private final void j0(List<List<DBVitamin>> list) {
        wm4.c("SyncVitamin", "pushData start!");
        wm4.a("SyncVitamin", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<List<DBVitamin>> it = list.iterator();
        while (it.hasNext()) {
            m0(arrayList, it.next());
        }
        d0().b(arrayList).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBVitamin> k0(long startTimestamp) {
        cno cnoVar = this.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBVitamin> listE = cnoVar.e(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncVitamin", "getUploadData ssoid: " + this.b);
        return listE;
    }

    private final void l0(List<VitaminPOJO> body) {
        if (body != null) {
            wm4.a("SyncVitamin", "saveDownloadData list: " + body);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (VitaminPOJO vitaminPOJO : body) {
                List<VitaminPOJO.DataListBean> details = vitaminPOJO.getDetails();
                if (details == null || details.isEmpty()) {
                    wm4.d("SyncVitamin", "saveResult data list is empty");
                } else {
                    String dataClient = vitaminPOJO.getDataClient();
                    String clientModel = vitaminPOJO.getClientModel();
                    String str = this.b;
                    List<VitaminPOJO.DataListBean> details2 = vitaminPOJO.getDetails();
                    if (details2 != null) {
                        for (VitaminPOJO.DataListBean dataListBean : details2) {
                            DBVitamin dBVitamin = new DBVitamin();
                            Intrinsics.checkNotNull(str);
                            dBVitamin.setSsoid(str);
                            String str2 = "";
                            dBVitamin.setDataClient(dataClient == null ? "" : dataClient);
                            dBVitamin.setClientModel(clientModel);
                            dBVitamin.setDataCreatedTimestamp(dataListBean.getStartTimestamp());
                            dBVitamin.setDosage(dataListBean.getDosage());
                            dBVitamin.setModifiedTimestamp(dataListBean.getModifiedTimestamp());
                            dBVitamin.setSyncStatus(1);
                            dBVitamin.setDisplay(1);
                            arrayList.add(dBVitamin);
                            DBSunshineStat dBSunshineStat = new DBSunshineStat();
                            dBSunshineStat.setSsoid(str);
                            if (dataClient != null) {
                                str2 = dataClient;
                            }
                            dBSunshineStat.setDataClient(str2);
                            dBSunshineStat.setClientModel(clientModel);
                            dBSunshineStat.setDate(h55.i(dataListBean.getStartTimestamp()));
                            dBSunshineStat.setVitaminDIngestion(dataListBean.getDosage());
                            dBSunshineStat.setVitaminDIngestionTime(dataListBean.getStartTimestamp());
                            dBSunshineStat.setSyncStatus(1);
                            arrayList2.add(dBSunshineStat);
                        }
                    }
                }
            }
            this.dao.a(arrayList).isEmpty();
            this.statDao.a(arrayList2).isEmpty();
        }
    }

    private final void m0(List<VitaminPOJO> pojoList, List<DBVitamin> data) {
        VitaminPOJO vitaminPOJO = new VitaminPOJO();
        vitaminPOJO.setDataClient(data.get(0).getDataClient());
        vitaminPOJO.setClientModel(data.get(0).getClientModel());
        vitaminPOJO.setDetails(a0(data));
        List<VitaminPOJO.DataListBean> details = vitaminPOJO.getDetails();
        if (details == null || details.isEmpty()) {
            return;
        }
        pojoList.add(vitaminPOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncVitamin", "pullDataByVersion begin!");
        SyncData.M(this, b0(), new Function1() { // from class: com.oplus.aiunit.vision.khm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ohm.f0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.lhm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ohm.g0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.mhm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ohm.h0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.nhm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ohm.i0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final xoo d0() {
        Object objB = k3h.b(xoo.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (xoo) objB;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "VITAMIN";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        List listEmptyList;
        wm4.c("SyncVitamin", "pushData() enter!");
        long startTimestamp = 0;
        do {
            List<DBVitamin> listK0 = k0(startTimestamp);
            size = 0;
            if (listK0.isEmpty()) {
                wm4.c("SyncVitamin", "have not detail data to upload");
            } else {
                HashMap<String, List<DBVitamin>> mapC0 = c0(listK0);
                wm4.c("SyncVitamin", "pushData() realCalculateData size:" + mapC0.size());
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBVitamin>> entry : mapC0.entrySet()) {
                    String key = entry.getKey();
                    List<DBVitamin> value = entry.getValue();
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
                    wm4.c("SyncVitamin", "pushData realCalculateData size need push days is:" + size2 + ", current date is:" + ((String[]) listEmptyList.toArray(new String[0]))[1]);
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
                startTimestamp = listK0.get(size - 1).getStartTimestamp();
                wm4.c("SyncVitamin", "pushData startTimestamp:" + startTimestamp);
            }
        } while (size >= 5000);
    }
}
