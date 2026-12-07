package com.heytap.databaseengineservice.sync.syncdata.menstrualcycle;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycle;
import com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.menstrualcycle.MenstrualCyclePOJO;
import com.oplus.aiunit.vision.cxb;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gvb;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.v8;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.xwb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 E2\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b0\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u001c\u0010\u001aJ&\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b0\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b\u001f\u0010 J$\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u00172\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u001bH\u0082@¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0003J\u001f\u0010+\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J%\u00102\u001a\u00020\u00072\f\u00100\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\u0006\u00101\u001a\u00020\u0005H\u0002¢\u0006\u0004\b2\u00103J!\u00107\u001a\u0002062\u0006\u00104\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006G"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncMenstrualCycle;", "Lcom/oplus/aiunit/vision/v8;", "<init>", "()V", "", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycle;", "list", "", "N", "(Ljava/util/List;)V", "", "I", "()J", "Lcom/heytap/databaseengineservice/sync/responsebean/menstrualcycle/MenstrualCyclePOJO;", TtmlNode.TAG_BODY, "R", "startTimestamp", "P", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "K", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "version", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "M", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", UserInfo.SEX_OTHER, "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "L", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushPOJOList", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/cxb;", "J", "()Lcom/oplus/aiunit/vision/cxb;", "dataPOJOList", "data", "S", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycle;)V", "oldData", "newData", "", "Q", "(Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycle;Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycle;)Z", "Lcom/oplus/aiunit/vision/gvb;", "f", "Lcom/oplus/aiunit/vision/gvb;", "dao", "Ljava/util/concurrent/CopyOnWriteArrayList;", "g", "Ljava/util/concurrent/CopyOnWriteArrayList;", "sVersions", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncMenstrualCycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncMenstrualCycle.kt\ncom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncMenstrualCycle\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,287:1\n774#2:288\n865#2,2:289\n1869#2,2:291\n1869#2,2:293\n*S KotlinDebug\n*F\n+ 1 SyncMenstrualCycle.kt\ncom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncMenstrualCycle\n*L\n190#1:288\n190#1:289,2\n199#1:291,2\n246#1:293,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncMenstrualCycle extends v8 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final gvb dao;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<Long> sVersions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    public SyncMenstrualCycle() {
        gvb gvbVarF0 = this.d.f0();
        Intrinsics.checkNotNullExpressionValue(gvbVarF0, "menstrualCycleDao(...)");
        this.dao = gvbVarF0;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("MenstrualCycle")));
        this.sVersions = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    private final long I() {
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        if (MenstrualCycleDeleteHelper.k(ssoid)) {
            return 0L;
        }
        gvb gvbVar = this.dao;
        String ssoid2 = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
        return gvbVar.c(ssoid2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(List<DBMenstrualCycle> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (DBMenstrualCycle dBMenstrualCycle : list) {
            concurrentHashMap.put(dBMenstrualCycle.getDataClient() + "_" + dBMenstrualCycle.getStartTimestamp(), dBMenstrualCycle);
            copyOnWriteArrayList.add(Long.valueOf(dBMenstrualCycle.getStartTimestamp()));
        }
        gvb gvbVar = this.dao;
        List<Long> listDistinct = CollectionsKt.distinct(copyOnWriteArrayList);
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBMenstrualCycle> listI = gvbVar.i(listDistinct, ssoid);
        for (DBMenstrualCycle dBMenstrualCycle2 : listI) {
            if (Q(dBMenstrualCycle2, (DBMenstrualCycle) concurrentHashMap.get(dBMenstrualCycle2.getDataClient() + "_" + dBMenstrualCycle2.getStartTimestamp()))) {
                dBMenstrualCycle2.setSyncStatus(1);
            }
            dBMenstrualCycle2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBMenstrualCycle2.getModifiedTimestamp());
        }
        this.dao.b(listI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object L(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<MenstrualCyclePOJO>>> continuation) {
        return J().d(pullSportHealthDataTimeParams, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object M(long j, Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation) {
        return J().a(new PullHealthDataVersionParamsNew(j, 0), continuation);
    }

    private final void N(List<DBMenstrualCycle> list) {
        wm4.c("SyncMenstrualCycle", "pushData start!");
        wm4.a("SyncMenstrualCycle", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBMenstrualCycle> it = list.iterator();
        while (it.hasNext()) {
            S(arrayList, it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncMenstrualCycle$pushData$2(this, arrayList, list, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object O(long j, Continuation<? super DBBaseResponse<List<MenstrualCyclePOJO>>> continuation) {
        return J().f(new PullHealthDataVersionParams(j), continuation);
    }

    private final List<DBMenstrualCycle> P(long startTimestamp) {
        gvb gvbVar = this.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBMenstrualCycle> listE = gvbVar.e(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncMenstrualCycle", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(List<MenstrualCyclePOJO> body) {
        if (body != null) {
            ArrayList<MenstrualCyclePOJO> arrayList = new ArrayList();
            for (Object obj : body) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                if (MenstrualCycleDeleteHelper.r(ssoid, ((MenstrualCyclePOJO) obj).getUpdateTimestamp())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                wm4.d("SyncMenstrualCycle", "saveDownloadData filtered by delete watermark, origin size:" + body.size());
                return;
            }
            wm4.a("SyncMenstrualCycle", "saveDownloadData list: " + arrayList);
            xwb xwbVar = new xwb();
            ArrayList arrayList2 = new ArrayList();
            for (MenstrualCyclePOJO menstrualCyclePOJO : arrayList) {
                String ssoid2 = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
                long startTimestamp = menstrualCyclePOJO.getStartTimestamp();
                long endTimestamp = menstrualCyclePOJO.getEndTimestamp();
                int closeType = menstrualCyclePOJO.getCloseType();
                String dataClient = menstrualCyclePOJO.getDataClient();
                if (dataClient == null) {
                    dataClient = "";
                }
                arrayList2.add(new DBMenstrualCycle(ssoid2, startTimestamp, endTimestamp, closeType, dataClient, menstrualCyclePOJO.getClientModel(), menstrualCyclePOJO.getUpdateTimestamp(), 1, menstrualCyclePOJO.getModifiedTimestamp(), menstrualCyclePOJO.getDisplay()));
            }
            xwbVar.c(arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object T(List<MenstrualCyclePOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return J().h(list, continuation);
    }

    public final cxb J() {
        Object objB = k3h.b(cxb.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (cxb) objB;
    }

    public final boolean Q(DBMenstrualCycle oldData, DBMenstrualCycle newData) {
        return newData != null && oldData.getStopType() == newData.getStopType() && oldData.getUpdateTimestamp() == newData.getUpdateTimestamp();
    }

    public final void S(List<MenstrualCyclePOJO> dataPOJOList, DBMenstrualCycle data) {
        MenstrualCyclePOJO menstrualCyclePOJO = new MenstrualCyclePOJO();
        menstrualCyclePOJO.setDataClient(data.getDataClient());
        menstrualCyclePOJO.setClientModel(data.getClientModel());
        menstrualCyclePOJO.setStartTimestamp(data.getStartTimestamp());
        menstrualCyclePOJO.setEndTimestamp(data.getEndTimestamp());
        menstrualCyclePOJO.setCloseType(data.getStopType());
        menstrualCyclePOJO.setUpdateTimestamp(data.getUpdateTimestamp());
        menstrualCyclePOJO.setDisplay(data.getDisplay());
        dataPOJOList.add(menstrualCyclePOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncMenstrualCycle", "pullDataByVersion begin!");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = I();
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncMenstrualCycle$pullDataByVersion$1(intRef, this, new ArrayList(), longRef, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncMenstrualCycle$pullDataByTime$1(this, new PullSportHealthDataTimeParams(startTime, endTime), null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "MENSTRUAL_CYCLE";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncMenstrualCycle", "pushData() enter!");
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        MenstrualCycleDeleteHelper.c(ssoid);
        long j = 1640966400000L;
        do {
            List<DBMenstrualCycle> listP = P(j);
            if (listP.isEmpty()) {
                wm4.c("SyncMenstrualCycle", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listP, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    N((List) it.next());
                }
                int size = listP.size();
                long startTimestamp = listP.get(size - 1).getStartTimestamp();
                wm4.c("SyncMenstrualCycle", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
