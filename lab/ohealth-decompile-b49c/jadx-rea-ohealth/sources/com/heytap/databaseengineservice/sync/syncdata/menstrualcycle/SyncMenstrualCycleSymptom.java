package com.heytap.databaseengineservice.sync.syncdata.menstrualcycle;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycleSymptom;
import com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.menstrualcycle.MenstrualCycleSymptomPOJO;
import com.oplus.aiunit.vision.cxb;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.fxb;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.v8;
import com.oplus.aiunit.vision.vxb;
import com.oplus.aiunit.vision.wm4;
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

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 D2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\n2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001e0\u001a2\u0006\u0010\u0019\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u001f\u0010\u001dJ&\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001e0\u001a2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b\"\u0010#J$\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eH\u0082@¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0003J\u001f\u0010-\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b-\u0010.J%\u00101\u001a\u00020\n2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e2\u0006\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u00102J!\u00106\u001a\u0002052\u0006\u00103\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\r0<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncMenstrualCycleSymptom;", "Lcom/oplus/aiunit/vision/v8;", "<init>", "()V", "Lcom/oplus/aiunit/vision/cxb;", "J", "()Lcom/oplus/aiunit/vision/cxb;", "", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycleSymptom;", "list", "", "N", "(Ljava/util/List;)V", "", "I", "()J", "Lcom/heytap/databaseengineservice/sync/responsebean/menstrualcycle/MenstrualCycleSymptomPOJO;", TtmlNode.TAG_BODY, "R", "startTime", "P", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "K", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "version", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "M", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", UserInfo.SEX_OTHER, "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "L", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushPOJOList", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "r", "endTime", "c", "(JJ)V", "dataPOJOList", "data", "S", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycleSymptom;)V", "oldData", "newData", "", "Q", "(Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycleSymptom;Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycleSymptom;)Z", "Lcom/oplus/aiunit/vision/fxb;", "f", "Lcom/oplus/aiunit/vision/fxb;", "dao", "Ljava/util/concurrent/CopyOnWriteArrayList;", "g", "Ljava/util/concurrent/CopyOnWriteArrayList;", "sVersions", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncMenstrualCycleSymptom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncMenstrualCycleSymptom.kt\ncom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncMenstrualCycleSymptom\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,291:1\n774#2:292\n865#2,2:293\n1869#2,2:295\n1869#2,2:297\n*S KotlinDebug\n*F\n+ 1 SyncMenstrualCycleSymptom.kt\ncom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncMenstrualCycleSymptom\n*L\n191#1:292\n191#1:293,2\n200#1:295,2\n250#1:297,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncMenstrualCycleSymptom extends v8 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final fxb dao;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<Long> sVersions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    public SyncMenstrualCycleSymptom() {
        fxb fxbVarG0 = this.d.g0();
        Intrinsics.checkNotNullExpressionValue(fxbVarG0, "menstrualCycleSymptomDao(...)");
        this.dao = fxbVarG0;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("MenstrualCycle")));
        this.sVersions = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    private final long I() {
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        if (MenstrualCycleDeleteHelper.k(ssoid)) {
            return 0L;
        }
        fxb fxbVar = this.dao;
        String ssoid2 = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
        return fxbVar.c(ssoid2);
    }

    private final cxb J() {
        Object objB = k3h.b(cxb.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (cxb) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(List<DBMenstrualCycleSymptom> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (DBMenstrualCycleSymptom dBMenstrualCycleSymptom : list) {
            concurrentHashMap.put(dBMenstrualCycleSymptom.getDataClient() + "_" + dBMenstrualCycleSymptom.getDataCreatedTimestamp() + "_" + dBMenstrualCycleSymptom.getType(), dBMenstrualCycleSymptom);
            copyOnWriteArrayList.add(Long.valueOf(dBMenstrualCycleSymptom.getDataCreatedTimestamp()));
        }
        fxb fxbVar = this.dao;
        List<Long> listDistinct = CollectionsKt.distinct(copyOnWriteArrayList);
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBMenstrualCycleSymptom> listI = fxbVar.i(listDistinct, ssoid);
        for (DBMenstrualCycleSymptom dBMenstrualCycleSymptom2 : listI) {
            if (Q(dBMenstrualCycleSymptom2, (DBMenstrualCycleSymptom) concurrentHashMap.get(dBMenstrualCycleSymptom2.getDataClient() + "_" + dBMenstrualCycleSymptom2.getStartTimestamp() + "_" + dBMenstrualCycleSymptom2.getType()))) {
                dBMenstrualCycleSymptom2.setSyncStatus(1);
            }
            dBMenstrualCycleSymptom2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBMenstrualCycleSymptom2.getModifiedTimestamp());
        }
        this.dao.b(listI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object L(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<MenstrualCycleSymptomPOJO>>> continuation) {
        return J().e(pullSportHealthDataTimeParams, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object M(long j, Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation) {
        return J().c(new PullHealthDataVersionParamsNew(j, 0), continuation);
    }

    private final void N(List<DBMenstrualCycleSymptom> list) {
        wm4.c("SyncMenstrualCycleSymptom", "pushData start!");
        wm4.a("SyncMenstrualCycleSymptom", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBMenstrualCycleSymptom> it = list.iterator();
        while (it.hasNext()) {
            S(arrayList, it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncMenstrualCycleSymptom$pushData$2(this, arrayList, list, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object O(long j, Continuation<? super DBBaseResponse<List<MenstrualCycleSymptomPOJO>>> continuation) {
        return J().g(new PullHealthDataVersionParams(j), continuation);
    }

    private final List<DBMenstrualCycleSymptom> P(long startTime) {
        fxb fxbVar = this.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBMenstrualCycleSymptom> listE = fxbVar.e(startTime, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncMenstrualCycleSymptom", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(List<MenstrualCycleSymptomPOJO> body) {
        if (body != null) {
            ArrayList<MenstrualCycleSymptomPOJO> arrayList = new ArrayList();
            for (Object obj : body) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                if (MenstrualCycleDeleteHelper.r(ssoid, ((MenstrualCycleSymptomPOJO) obj).getUpdateTimestamp())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                wm4.d("SyncMenstrualCycleSymptom", "saveDownloadData filtered by delete watermark, origin size:" + body.size());
                return;
            }
            wm4.a("SyncMenstrualCycleSymptom", "saveDownloadData list: " + arrayList);
            vxb vxbVar = new vxb();
            ArrayList arrayList2 = new ArrayList();
            for (MenstrualCycleSymptomPOJO menstrualCycleSymptomPOJO : arrayList) {
                String ssoid2 = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
                String dataClient = menstrualCycleSymptomPOJO.getDataClient();
                if (dataClient == null) {
                    dataClient = "";
                }
                arrayList2.add(new DBMenstrualCycleSymptom(ssoid2, dataClient, menstrualCycleSymptomPOJO.getClientModel(), menstrualCycleSymptomPOJO.getDataCreatedTimestamp(), menstrualCycleSymptomPOJO.getType(), Integer.valueOf(menstrualCycleSymptomPOJO.getValue()), menstrualCycleSymptomPOJO.getUpdateTimestamp(), 1, menstrualCycleSymptomPOJO.getModifiedTimestamp(), menstrualCycleSymptomPOJO.getDisplay()));
            }
            vxbVar.c(arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object T(List<MenstrualCycleSymptomPOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return J().b(list, continuation);
    }

    public final boolean Q(DBMenstrualCycleSymptom oldData, DBMenstrualCycleSymptom newData) {
        return newData != null && Intrinsics.areEqual(oldData.getValue(), newData.getValue()) && oldData.getUpdateTimestamp() == newData.getUpdateTimestamp();
    }

    public final void S(List<MenstrualCycleSymptomPOJO> dataPOJOList, DBMenstrualCycleSymptom data) {
        MenstrualCycleSymptomPOJO menstrualCycleSymptomPOJO = new MenstrualCycleSymptomPOJO();
        menstrualCycleSymptomPOJO.setDataClient(data.getDataClient());
        menstrualCycleSymptomPOJO.setClientModel(data.getClientModel());
        menstrualCycleSymptomPOJO.setDataCreatedTimestamp(data.getDataCreatedTimestamp());
        menstrualCycleSymptomPOJO.setType(data.getType());
        Integer value = data.getValue();
        menstrualCycleSymptomPOJO.setValue(value != null ? value.intValue() : 0);
        menstrualCycleSymptomPOJO.setUpdateTimestamp(data.getUpdateTimestamp());
        menstrualCycleSymptomPOJO.setDisplay(data.getDisplay());
        dataPOJOList.add(menstrualCycleSymptomPOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncMenstrualCycleSymptom", "pullDataByVersion begin!");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = I();
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncMenstrualCycleSymptom$pullDataByVersion$1(intRef, this, new ArrayList(), longRef, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncMenstrualCycleSymptom$pullDataByTime$1(this, new PullSportHealthDataTimeParams(startTime, endTime), null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "MENSTRUAL_CYCLE_SYMPTOM";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncMenstrualCycleSymptom", "pushData() enter!");
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        MenstrualCycleDeleteHelper.c(ssoid);
        long j = 1640966400000L;
        do {
            List<DBMenstrualCycleSymptom> listP = P(j);
            if (listP.isEmpty()) {
                wm4.c("SyncMenstrualCycleSymptom", "pushData has no data");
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
                wm4.c("SyncMenstrualCycleSymptom", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
