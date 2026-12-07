package com.heytap.databaseengineservice.sync.syncdata;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.cervicalspine.DetectType;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpineAction;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.CervicalSpineActionPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.j33;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.v8;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.y13;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\n2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001e0\u001a2\u0006\u0010\u0019\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u001f\u0010\u001dJ$\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001e0\u001a2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b\"\u0010#J$\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eH\u0082@¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0003J\u001f\u0010-\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b-\u0010.J%\u00101\u001a\u00020\n2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e2\u0006\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\r078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/SyncCervicalSpineAction;", "Lcom/oplus/aiunit/vision/v8;", "<init>", "()V", "Lcom/oplus/aiunit/vision/j33;", "I", "()Lcom/oplus/aiunit/vision/j33;", "", "Lcom/heytap/databaseengineservice/db/table/cervicalspine/DBCervicalSpineAction;", "list", "", "M", "(Ljava/util/List;)V", "", "H", "()J", "Lcom/heytap/databaseengineservice/sync/responsebean/CervicalSpineActionPOJO;", TtmlNode.TAG_BODY, "P", "startTime", UserInfo.SEX_OTHER, "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "J", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "version", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "L", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "N", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "K", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushPOJOList", "R", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "r", "endTime", "c", "(JJ)V", "cervicalSpinePOJOList", "data", "Q", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/cervicalspine/DBCervicalSpineAction;)V", "Lcom/oplus/aiunit/vision/y13;", "f", "Lcom/oplus/aiunit/vision/y13;", "dao", "Ljava/util/concurrent/CopyOnWriteArrayList;", "g", "Ljava/util/concurrent/CopyOnWriteArrayList;", "sVersions", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncCervicalSpineAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncCervicalSpineAction.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncCervicalSpineAction\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,242:1\n1869#2,2:243\n1869#2,2:245\n*S KotlinDebug\n*F\n+ 1 SyncCervicalSpineAction.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncCervicalSpineAction\n*L\n172#1:243,2\n214#1:245,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncCervicalSpineAction extends v8 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final y13 dao;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<Long> sVersions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    public SyncCervicalSpineAction() {
        y13 y13VarY = this.d.y();
        Intrinsics.checkNotNullExpressionValue(y13VarY, "cervicalSpineActionDao(...)");
        this.dao = y13VarY;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("CervicalSpineAction")));
        this.sVersions = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    private final long H() {
        y13 y13Var = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return y13Var.c(ssoid);
    }

    private final j33 I() {
        Object objB = k3h.b(j33.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (j33) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(List<DBCervicalSpineAction> list, PushSportHealthDataRspBody body) {
        for (DBCervicalSpineAction dBCervicalSpineAction : list) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            dBCervicalSpineAction.setSsoid(ssoid);
            dBCervicalSpineAction.setSyncStatus(1);
            dBCervicalSpineAction.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBCervicalSpineAction.getModifiedTimestamp());
        }
        wm4.c("SyncCervicalSpineAction", "pushData success: " + (body != null ? Long.valueOf(body.getModifiedTime()) : null));
        this.dao.b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object K(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<CervicalSpineActionPOJO>>> continuation) {
        return I().h(pullSportHealthDataTimeParams, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object L(long j, Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation) {
        return I().c(new PullHealthDataVersionParamsNew(j, 0), continuation);
    }

    private final void M(List<DBCervicalSpineAction> list) {
        wm4.c("SyncCervicalSpineAction", "pushData start!");
        wm4.a("SyncCervicalSpineAction", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBCervicalSpineAction> it = list.iterator();
        while (it.hasNext()) {
            Q(arrayList, it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncCervicalSpineAction$pushData$2(this, arrayList, list, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object N(long j, Continuation<? super DBBaseResponse<List<CervicalSpineActionPOJO>>> continuation) {
        return I().g(new PullHealthDataVersionParams(j), continuation);
    }

    private final List<DBCervicalSpineAction> O(long startTime) {
        y13 y13Var = this.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBCervicalSpineAction> listE = y13Var.e(startTime, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncCervicalSpineAction", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(List<CervicalSpineActionPOJO> body) {
        if (body != null) {
            wm4.a("SyncCervicalSpineAction", "saveDownloadData list: " + body);
            y13 y13Var = this.dao;
            ArrayList arrayList = new ArrayList();
            for (CervicalSpineActionPOJO cervicalSpineActionPOJO : body) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                arrayList.add(new DBCervicalSpineAction(ssoid, cervicalSpineActionPOJO.getDataClient(), cervicalSpineActionPOJO.getClientModel(), cervicalSpineActionPOJO.getStartTimestamp(), nk8.g(cervicalSpineActionPOJO.getDetectTypeDataList()), 1, cervicalSpineActionPOJO.getModifiedTimestamp()));
            }
            y13Var.a(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object R(List<CervicalSpineActionPOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return I().d(list, continuation);
    }

    public final void Q(List<CervicalSpineActionPOJO> cervicalSpinePOJOList, DBCervicalSpineAction data) {
        CervicalSpineActionPOJO cervicalSpineActionPOJO = new CervicalSpineActionPOJO();
        cervicalSpineActionPOJO.setStartTimestamp(data.getStartTimestamp());
        cervicalSpineActionPOJO.setDataClient(data.getDataClient());
        cervicalSpineActionPOJO.setClientModel(data.getClientModel());
        cervicalSpineActionPOJO.setDetectTypeDataList(nk8.d(data.getDetectTypeList(), DetectType.class));
        cervicalSpinePOJOList.add(cervicalSpineActionPOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncCervicalSpineAction", "pullDataByVersion begin!");
        Ref.IntRef intRef = new Ref.IntRef();
        ArrayList arrayList = new ArrayList();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = H();
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncCervicalSpineAction$pullDataByVersion$1(intRef, this, arrayList, longRef, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncCervicalSpineAction$pullDataByTime$1(this, new PullSportHealthDataTimeParams(startTime, endTime), null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "CERVICAL_SPINE_ACTION";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncCervicalSpineAction", "pushData() enter!");
        long j = 1640966400000L;
        do {
            List<DBCervicalSpineAction> listO = O(j);
            if (listO.isEmpty()) {
                wm4.c("SyncCervicalSpineAction", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listO, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    M((List) it.next());
                }
                int size = listO.size();
                long startTimestamp = listO.get(size - 1).getStartTimestamp();
                wm4.c("SyncCervicalSpineAction", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
