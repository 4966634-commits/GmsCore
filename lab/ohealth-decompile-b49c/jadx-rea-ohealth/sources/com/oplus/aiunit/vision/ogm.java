package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.sunshine.SunshineStatPOJO;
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

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 <2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001=B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r`\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\u00020\u00122\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\r2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00122\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b'\u0010\u0014J\u000f\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0012H\u0016¢\u0006\u0004\b,\u0010+J\u001f\u0010/\u001a\u00020\u00122\u0006\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020$H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J!\u00106\u001a\u0002052\u0006\u0010\u0016\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/ogm;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineStatPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineStat;", "dbDataList", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "c0", "(Ljava/util/List;)Ljava/util/HashMap;", "list", "", "j0", "(Ljava/util/List;)V", "pojoList", "data", "n0", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineStatPOJO$DataListBean;", "a0", "(Ljava/util/List;)Ljava/util/List;", "", "startDate", "k0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", TtmlNode.TAG_BODY, "e0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "b0", "()J", "m0", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/jwl;", "d0", "()Lcom/oplus/aiunit/vision/jwl;", "mapValue", "", "l0", "(Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineStat;Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineStat;)Z", "Lcom/oplus/aiunit/vision/uvl;", "o", "Lcom/oplus/aiunit/vision/uvl;", "dao", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSunshineStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSunshineStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/sunshine/SyncSunshineStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,288:1\n739#2,9:289\n1869#2:302\n1869#2,2:303\n1870#2:305\n1869#2:306\n1869#2,2:307\n1870#2:309\n1869#2:310\n1869#2,2:311\n1870#2:313\n37#3:298\n36#3,3:299\n*S KotlinDebug\n*F\n+ 1 SyncSunshineStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/sunshine/SyncSunshineStat\n*L\n105#1:289,9\n214#1:302\n215#1:303,2\n214#1:305\n256#1:306\n264#1:307,2\n256#1:309\n78#1:310\n79#1:311,2\n78#1:313\n106#1:298\n106#1:299,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ogm extends v2m<ResponseVersionsData<SunshineStatPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final uvl dao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/ogm$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<List<DBSunshineStat>> j;

        public b(List<List<DBSunshineStat>> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSunshineStat", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSunshineStat", "pushData success: " + result.getModifiedTime());
            ogm.this.e0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ogm(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        uvl uvlVarX0 = this.d.X0();
        Intrinsics.checkNotNullExpressionValue(uvlVarX0, "sunshineStatDao(...)");
        this.dao = uvlVarX0;
    }

    private final List<SunshineStatPOJO.DataListBean> a0(List<DBSunshineStat> list) {
        ArrayList arrayList = new ArrayList();
        for (DBSunshineStat dBSunshineStat : list) {
            SunshineStatPOJO.DataListBean dataListBean = new SunshineStatPOJO.DataListBean();
            dataListBean.setTotalDuration(dBSunshineStat.getTotalDuration());
            dataListBean.setTargetDuration(dBSunshineStat.getTargetDuration());
            dataListBean.setVitaminD(dBSunshineStat.getVitaminD());
            dataListBean.setAvgVD(dBSunshineStat.getAvgVD());
            dataListBean.setGoalComplete(dBSunshineStat.getGoalComplete());
            dataListBean.setDate(dBSunshineStat.getDate());
            if (dBSunshineStat.getDate() >= 20190101 && (dBSunshineStat.getVitaminD() > 0 || dBSunshineStat.getTargetDuration() > 0 || dBSunshineStat.getGoalComplete() > 0)) {
                arrayList.add(dataListBean);
            }
        }
        wm4.c("SyncSunshineStat", "buildDataList:" + arrayList);
        return arrayList;
    }

    private final long b0() {
        uvl uvlVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(uvlVar.c(ssoid), getEarliestVersion());
    }

    private final HashMap<String, List<DBSunshineStat>> c0(List<DBSunshineStat> dbDataList) {
        HashMap<String, List<DBSunshineStat>> map = new HashMap<>();
        for (DBSunshineStat dBSunshineStat : dbDataList) {
            List<DBSunshineStat> list = map.get(dBSunshineStat.getDataClient() + "_" + dBSunshineStat.getDate());
            if (list == null || list.isEmpty()) {
                map.put(dBSunshineStat.getDataClient() + "_" + dBSunshineStat.getDate(), CollectionsKt.mutableListOf(dBSunshineStat));
            } else {
                List<DBSunshineStat> list2 = map.get(dBSunshineStat.getDataClient() + "_" + dBSunshineStat.getDate());
                if (list2 != null) {
                    list2.add(dBSunshineStat);
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0(List<List<DBSunshineStat>> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).get(0).getDate();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            for (DBSunshineStat dBSunshineStat : (List) it.next()) {
                concurrentHashMap.put(dBSunshineStat.getDataClient() + "_" + dBSunshineStat.getDate(), dBSunshineStat);
                copyOnWriteArrayList.add(Integer.valueOf(dBSunshineStat.getDate()));
                if (dBSunshineStat.getDate() > date) {
                    date = dBSunshineStat.getDate();
                }
            }
        }
        uvl uvlVar = this.dao;
        List<Integer> listDistinct = CollectionsKt.distinct(copyOnWriteArrayList);
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSunshineStat> listL = uvlVar.l(listDistinct, ssoid);
        for (DBSunshineStat dBSunshineStat2 : listL) {
            if (dBSunshineStat2.getDate() == date) {
                if (l0(dBSunshineStat2, (DBSunshineStat) concurrentHashMap.get(dBSunshineStat2.getDataClient() + "_" + dBSunshineStat2.getDate()))) {
                    dBSunshineStat2.setSyncStatus(1);
                }
            }
            dBSunshineStat2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBSunshineStat2.getModifiedTimestamp());
        }
        this.dao.b(listL);
    }

    public static final ocd f0(ogm ogmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ogmVar.d0().a(ogmVar.getVirtualSsoid(), ogmVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd g0(ogm ogmVar, long j, long j2) {
        return ogmVar.d0().c(ogmVar.getVirtualSsoid(), ogmVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
    }

    public static final Unit h0(ogm ogmVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ogmVar.m0(response.getDataList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            List<SunshineStatPOJO.DataListBean> details = ((SunshineStatPOJO) it2.next()).getDetails();
            if (details != null) {
                Iterator<T> it3 = details.iterator();
                while (it3.hasNext()) {
                    linkedHashSet.add(Long.valueOf(((SunshineStatPOJO.DataListBean) it3.next()).getModifiedTimestamp()));
                }
            }
        }
        return CollectionsKt.toList(linkedHashSet);
    }

    private final void j0(List<List<DBSunshineStat>> list) {
        wm4.c("SyncSunshineStat", "pushData start!");
        wm4.a("SyncSunshineStat", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<List<DBSunshineStat>> it = list.iterator();
        while (it.hasNext()) {
            n0(arrayList, it.next());
        }
        d0().b(arrayList).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBSunshineStat> k0(int startDate) {
        uvl uvlVar = this.dao;
        int i = h55.i(System.currentTimeMillis());
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSunshineStat> listF = uvlVar.f(startDate, i, 5000, 0, ssoid);
        wm4.a("SyncSunshineStat", "getUploadData ssoid: " + this.b);
        return listF;
    }

    private final void m0(List<SunshineStatPOJO> body) {
        if (body != null) {
            wm4.a("SyncSunshineStat", "saveDownloadData list: " + body);
            ArrayList arrayList = new ArrayList();
            for (SunshineStatPOJO sunshineStatPOJO : body) {
                List<SunshineStatPOJO.DataListBean> details = sunshineStatPOJO.getDetails();
                if (details == null || details.isEmpty()) {
                    wm4.d("SyncSunshineStat", "saveResult data list is empty");
                } else {
                    String dataClient = sunshineStatPOJO.getDataClient();
                    String clientModel = sunshineStatPOJO.getClientModel();
                    String str = this.b;
                    List<SunshineStatPOJO.DataListBean> details2 = sunshineStatPOJO.getDetails();
                    if (details2 != null) {
                        for (SunshineStatPOJO.DataListBean dataListBean : details2) {
                            DBSunshineStat dBSunshineStat = new DBSunshineStat();
                            Intrinsics.checkNotNull(str);
                            dBSunshineStat.setSsoid(str);
                            dBSunshineStat.setDataClient(dataClient == null ? "" : dataClient);
                            dBSunshineStat.setClientModel(clientModel);
                            dBSunshineStat.setDate(dataListBean.getDate());
                            dBSunshineStat.setTotalDuration(dataListBean.getTotalDuration());
                            dBSunshineStat.setTargetDuration(dataListBean.getTargetDuration());
                            dBSunshineStat.setVitaminD(dataListBean.getVitaminD());
                            dBSunshineStat.setAvgVD(dataListBean.getAvgVD());
                            dBSunshineStat.setGoalComplete(dataListBean.getGoalComplete());
                            dBSunshineStat.setSyncStatus(1);
                            dBSunshineStat.setModifiedTimestamp(dataListBean.getModifiedTimestamp());
                            arrayList.add(dBSunshineStat);
                        }
                    }
                }
            }
            uck.b(1081).a(new ArrayList(arrayList), false);
        }
    }

    private final void n0(List<SunshineStatPOJO> pojoList, List<DBSunshineStat> data) {
        SunshineStatPOJO sunshineStatPOJO = new SunshineStatPOJO();
        sunshineStatPOJO.setDataClient(data.get(0).getDataClient());
        sunshineStatPOJO.setClientModel(data.get(0).getClientModel());
        sunshineStatPOJO.setDetails(a0(data));
        List<SunshineStatPOJO.DataListBean> details = sunshineStatPOJO.getDetails();
        if (details == null || details.isEmpty()) {
            return;
        }
        pojoList.add(sunshineStatPOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncSunshineStat", "pullDataByVersion begin!");
        SyncData.M(this, b0(), new Function1() { // from class: com.oplus.aiunit.vision.kgm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ogm.f0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.lgm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ogm.g0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.mgm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ogm.h0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ngm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ogm.i0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final jwl d0() {
        Object objB = k3h.b(jwl.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (jwl) objB;
    }

    public final boolean l0(DBSunshineStat data, DBSunshineStat mapValue) {
        return mapValue != null && data.getTotalDuration() == mapValue.getTotalDuration() && data.getTargetDuration() == mapValue.getTargetDuration() && data.getVitaminDIngestionTime() == mapValue.getVitaminDIngestionTime() && data.getAvgVD() == mapValue.getAvgVD() && data.getGoalComplete() == mapValue.getGoalComplete();
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SUNSHINE_STAT";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        List listEmptyList;
        wm4.c("SyncSunshineStat", "pushData() enter!");
        int date = 20230101;
        do {
            List<DBSunshineStat> listK0 = k0(date);
            size = 0;
            if (listK0.isEmpty()) {
                wm4.c("SyncSunshineStat", "pushData has no data");
            } else {
                HashMap<String, List<DBSunshineStat>> mapC0 = c0(listK0);
                wm4.c("SyncSunshineStat", "pushData() realCalculateData size:" + mapC0.size());
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBSunshineStat>> entry : mapC0.entrySet()) {
                    String key = entry.getKey();
                    List<DBSunshineStat> value = entry.getValue();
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
                    wm4.c("SyncSunshineStat", "pushData realCalculateData size need push days is:" + size2 + ", current date is:" + ((String[]) listEmptyList.toArray(new String[0]))[1]);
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
                date = listK0.get(size - 1).getDate();
                wm4.c("SyncSunshineStat", "pushData startDate:" + date);
            }
        } while (size >= 5000);
    }
}
