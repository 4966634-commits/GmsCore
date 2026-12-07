package com.heytap.databaseengineservice.sync.syncdata.wristtemperature;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperature;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.wristtemperature.WristTemperaturePOJO;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.l80;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.swp;
import com.oplus.aiunit.vision.t2m;
import com.oplus.aiunit.vision.typ;
import com.oplus.aiunit.vision.uck;
import com.oplus.aiunit.vision.wm4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 82\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001OB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r`\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00122\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0014J+\u0010\u001b\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001d\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010!\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010#J-\u0010%\u001a\u00020\u00122\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b2\b\u0010\u0018\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J \u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(2\u0006\u0010'\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b*\u0010+J&\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r0(2\u0006\u0010'\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b,\u0010+J&\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r0(2\u0006\u0010.\u001a\u00020-H\u0082@¢\u0006\u0004\b/\u00100J$\u00102\u001a\b\u0012\u0004\u0012\u00020$0(2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00030\rH\u0082@¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\fH\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0012H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0012H\u0016¢\u0006\u0004\b8\u00107J\u001f\u0010:\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00152\u0006\u00109\u001a\u00020\u0015H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J%\u0010A\u001a\u00020\u00122\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010@\u001a\u00020\u0003H\u0002¢\u0006\u0004\bA\u0010BR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00150G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/wristtemperature/SyncWristTemperature;", "Lcom/oplus/aiunit/vision/t2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;", "Lcom/heytap/databaseengineservice/sync/responsebean/wristtemperature/WristTemperaturePOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperature;", "dbDataDetails", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "k0", "(Ljava/util/List;)Ljava/util/HashMap;", "list", "", "p0", "(Ljava/util/List;)V", "", "j0", "()J", TtmlNode.TAG_BODY, "s0", "pojoList", "u0", "(Ljava/util/List;Ljava/util/List;)V", "minStartTime", "Lcom/heytap/databaseengineservice/sync/responsebean/wristtemperature/WristTemperaturePOJO$DataListBean;", "i0", "(Ljava/util/List;J)Ljava/util/List;", "startTime", "r0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "m0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "version", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "o0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q0", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "n0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushPOJOList", "v0", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/typ;", "l0", "()Lcom/oplus/aiunit/vision/typ;", "dbDataList", "data", "t0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/wristtemperature/WristTemperaturePOJO;)V", "Lcom/oplus/aiunit/vision/swp;", "o", "Lcom/oplus/aiunit/vision/swp;", "dao", "Ljava/util/concurrent/CopyOnWriteArrayList;", TtmlNode.TAG_P, "Ljava/util/concurrent/CopyOnWriteArrayList;", "sVersions", "Lkotlinx/coroutines/CoroutineScope;", "q", "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncWristTemperature.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncWristTemperature.kt\ncom/heytap/databaseengineservice/sync/syncdata/wristtemperature/SyncWristTemperature\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,365:1\n1869#2,2:366\n1869#2,2:368\n*S KotlinDebug\n*F\n+ 1 SyncWristTemperature.kt\ncom/heytap/databaseengineservice/sync/syncdata/wristtemperature/SyncWristTemperature\n*L\n170#1:366,2\n259#1:368,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncWristTemperature extends t2m<PullSportHealthDataRspBody<WristTemperaturePOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final swp dao;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<Long> sVersions;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncWristTemperature(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        swp swpVarM1 = this.d.m1();
        Intrinsics.checkNotNullExpressionValue(swpVarM1, "wristTemperatureDao(...)");
        this.dao = swpVarM1;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("WristTemperature")));
        this.sVersions = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    private final List<WristTemperaturePOJO.DataListBean> i0(List<DBWristTemperature> list, long minStartTime) {
        ArrayList arrayList = new ArrayList();
        for (DBWristTemperature dBWristTemperature : list) {
            WristTemperaturePOJO.DataListBean dataListBean = new WristTemperaturePOJO.DataListBean();
            dataListBean.setStartTimeOffset((int) (dBWristTemperature.getStartTimestamp() - minStartTime));
            dataListBean.setEndTimeOffset((int) (dBWristTemperature.getEndTimestamp() - minStartTime));
            dataListBean.setConfidence(dBWristTemperature.getConfidence());
            dataListBean.setBaseLineWristTemperature(dBWristTemperature.getBaseLine());
            dataListBean.setStatus(dBWristTemperature.getStatus());
            dataListBean.setWristTemperature(dBWristTemperature.getValue());
            arrayList.add(dataListBean);
        }
        wm4.c("SyncWristTemperature", "buildDataList:" + arrayList);
        return arrayList;
    }

    private final long j0() {
        swp swpVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(i(swpVar.j(ssoid, w(), System.currentTimeMillis())), U());
    }

    private final HashMap<String, List<DBWristTemperature>> k0(List<DBWristTemperature> dbDataDetails) {
        HashMap<String, List<DBWristTemperature>> map = new HashMap<>();
        if (!dbDataDetails.isEmpty()) {
            for (DBWristTemperature dBWristTemperature : dbDataDetails) {
                List<DBWristTemperature> list = map.get(dBWristTemperature.getDataClient() + "_" + h55.i(dBWristTemperature.getStartTimestamp()));
                List<DBWristTemperature> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dBWristTemperature);
                    map.put(dBWristTemperature.getDataClient() + "_" + h55.i(dBWristTemperature.getStartTimestamp()), arrayList);
                } else {
                    list.add(dBWristTemperature);
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(List<? extends List<DBWristTemperature>> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBWristTemperature>> it = list.iterator();
        while (it.hasNext()) {
            for (DBWristTemperature dBWristTemperature : it.next()) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                dBWristTemperature.setSsoid(ssoid);
                dBWristTemperature.setSyncStatus(1);
                dBWristTemperature.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBWristTemperature.getModifiedTimestamp());
                arrayList.add(dBWristTemperature);
            }
        }
        wm4.c("SyncWristTemperature", "pushData success: " + (body != null ? Long.valueOf(body.getModifiedTime()) : null));
        this.dao.b(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object n0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<WristTemperaturePOJO>>> continuation) {
        return l0().b(getVirtualSsoid(), getEncryptedFriendSsoid(), pullSportHealthDataTimeParams, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object o0(long j, Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation) {
        return l0().c(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParamsNew(j, 0), continuation);
    }

    private final void p0(List<? extends List<DBWristTemperature>> list) {
        wm4.c("SyncWristTemperature", "pushData start!");
        wm4.a("SyncWristTemperature", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBWristTemperature>> it = list.iterator();
        while (it.hasNext()) {
            u0(arrayList, it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncWristTemperature$pushData$2(this, arrayList, list, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q0(long j, Continuation<? super DBBaseResponse<List<WristTemperaturePOJO>>> continuation) {
        return l0().e(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(j), continuation);
    }

    private final List<DBWristTemperature> r0(long startTime) {
        swp swpVar = this.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBWristTemperature> listE = swpVar.e(startTime, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncWristTemperature", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(List<WristTemperaturePOJO> body) {
        if (body != null) {
            wm4.a("SyncWristTemperature", "saveDownloadData list: " + body);
            ArrayList arrayList = new ArrayList();
            Iterator<WristTemperaturePOJO> it = body.iterator();
            while (it.hasNext()) {
                t0(arrayList, it.next());
            }
            this.dao.a(arrayList);
            uck.b(1063).a(new ArrayList(arrayList), false);
        }
    }

    private final void u0(List<WristTemperaturePOJO> pojoList, List<DBWristTemperature> list) {
        if (l80.b(list)) {
            wm4.d("SyncWristTemperature", "setPOJO list is empty");
            return;
        }
        long startTimestamp = list.get(0).getStartTimestamp();
        long endTimestamp = list.get(0).getEndTimestamp();
        for (DBWristTemperature dBWristTemperature : list) {
            startTimestamp = RangesKt.coerceAtMost(dBWristTemperature.getStartTimestamp(), startTimestamp);
            endTimestamp = RangesKt.coerceAtLeast(dBWristTemperature.getEndTimestamp(), endTimestamp);
        }
        WristTemperaturePOJO wristTemperaturePOJO = new WristTemperaturePOJO();
        wristTemperaturePOJO.setDataClient(list.get(0).getDataClient());
        wristTemperaturePOJO.setClientModel(list.get(0).getClientModel());
        wristTemperaturePOJO.setStartTimestamp(startTimestamp);
        wristTemperaturePOJO.setEndTimestamp(endTimestamp);
        wristTemperaturePOJO.setWristTemperatures(i0(list, startTimestamp));
        List<WristTemperaturePOJO.DataListBean> wristTemperatures = wristTemperaturePOJO.getWristTemperatures();
        if (wristTemperatures == null || wristTemperatures.isEmpty()) {
            wm4.d("SyncWristTemperature", "setPOJO data bean list is empty");
        } else {
            pojoList.add(wristTemperaturePOJO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object v0(List<WristTemperaturePOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return l0().f(list, continuation);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncWristTemperature", "pullDataByVersion begin!");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = j0();
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncWristTemperature$pullDataByVersion$1(intRef, this, new ArrayList(), longRef, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        if (X(startTime)) {
            wm4.c("SyncWristTemperature", "pullDataByTime family start time is less!");
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncWristTemperature$pullDataByTime$1(this, new PullSportHealthDataTimeParams(startTime, endTime), startTime, endTime, null), 3, null);
        }
    }

    public final typ l0() {
        Object objB = k3h.b(typ.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (typ) objB;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "WRIST_TEMPERATURE";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        wm4.c("SyncWristTemperature", "pushData() enter!");
        long startTimestamp = 1640966400000L;
        do {
            List<DBWristTemperature> listR0 = r0(startTimestamp);
            size = 0;
            if (listR0.isEmpty()) {
                wm4.c("SyncWristTemperature", "pushData has no data");
            } else {
                HashMap<String, List<DBWristTemperature>> mapK0 = k0(listR0);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBWristTemperature>> entry : mapK0.entrySet()) {
                    String key = entry.getKey();
                    List<DBWristTemperature> value = entry.getValue();
                    wm4.c("SyncWristTemperature", "pushData realCalculateData size need push days is:" + mapK0.size() + ", current date is:" + StringsKt.split$default((CharSequence) key, new String[]{"_"}, false, 0, 6, (Object) null).get(1));
                    List listV = v(value, 300);
                    Intrinsics.checkNotNull(listV);
                    arrayList.addAll(listV);
                }
                int size2 = arrayList.size();
                while (size < size2) {
                    int i = size + 50;
                    p0(arrayList.subList(size, RangesKt.coerceAtMost(i, size2)));
                    size = i;
                }
                size = listR0.size();
                startTimestamp = listR0.get(size - 1).getStartTimestamp();
                wm4.c("SyncWristTemperature", "pushData startTimestamp:" + startTimestamp);
            }
        } while (size >= 5000);
    }

    public final void t0(List<DBWristTemperature> dbDataList, WristTemperaturePOJO data) {
        List<WristTemperaturePOJO.DataListBean> wristTemperatures = data.getWristTemperatures();
        if (wristTemperatures == null || wristTemperatures.isEmpty()) {
            wm4.d("SyncWristTemperature", "saveResult data list is empty");
            return;
        }
        String str = this.b;
        String dataClient = data.getDataClient();
        String clientModel = data.getClientModel();
        long startTimestamp = data.getStartTimestamp();
        long modifiedTimestamp = data.getModifiedTimestamp();
        List<WristTemperaturePOJO.DataListBean> wristTemperatures2 = data.getWristTemperatures();
        if (wristTemperatures2 != null) {
            for (WristTemperaturePOJO.DataListBean dataListBean : wristTemperatures2) {
                DBWristTemperature dBWristTemperature = new DBWristTemperature();
                Intrinsics.checkNotNull(str);
                dBWristTemperature.setSsoid(str);
                dBWristTemperature.setStartTimestamp(dataListBean.getStartTimeOffset() + startTimestamp);
                dBWristTemperature.setEndTimestamp(dataListBean.getEndTimeOffset() + startTimestamp);
                dBWristTemperature.setDataClient(dataClient == null ? "" : dataClient);
                dBWristTemperature.setClientModel(clientModel);
                dBWristTemperature.setValue(dataListBean.getWristTemperature());
                dBWristTemperature.setConfidence(dataListBean.getConfidence());
                dBWristTemperature.setBaseLine(dataListBean.getBaseLineWristTemperature());
                dBWristTemperature.setStatus(dataListBean.getStatus());
                dBWristTemperature.setSyncStatus(1);
                dBWristTemperature.setModifiedTimestamp(modifiedTimestamp);
                dbDataList.add(dBWristTemperature);
            }
        }
    }
}
