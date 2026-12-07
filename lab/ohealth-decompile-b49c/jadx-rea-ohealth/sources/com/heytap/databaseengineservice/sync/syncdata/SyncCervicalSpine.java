package com.heytap.databaseengineservice.sync.syncdata;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpine;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.CervicalSpinePOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.j33;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.o23;
import com.oplus.aiunit.vision.v8;
import com.oplus.aiunit.vision.wm4;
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

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\tJ'\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\"\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001f2\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010%J \u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u0006\u0010&\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b)\u0010*J&\u0010+\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001f0'2\u0006\u0010&\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b+\u0010*J$\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001f0'2\u0006\u0010-\u001a\u00020,H\u0082@¢\u0006\u0004\b.\u0010/J$\u00101\u001a\b\u0012\u0004\u0012\u00020\r0'2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u001fH\u0082@¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0015078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/SyncCervicalSpine;", "Lcom/oplus/aiunit/vision/v8;", "<init>", "()V", "", "Lcom/heytap/databaseengineservice/db/table/cervicalspine/DBCervicalSpine;", "list", "", "N", "(Ljava/util/List;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/CervicalSpinePOJO;", TtmlNode.TAG_BODY, "Q", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "K", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "r", "", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/j33;", "J", "()Lcom/oplus/aiunit/vision/j33;", "I", "()J", "", "cervicalSpinePOJOList", "data", "R", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/cervicalspine/DBCervicalSpine;)V", "P", "(J)Ljava/util/List;", "version", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "M", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", UserInfo.SEX_OTHER, "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "L", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushPOJOList", "S", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/o23;", "f", "Lcom/oplus/aiunit/vision/o23;", "cervicalSpineDao", "Ljava/util/concurrent/CopyOnWriteArrayList;", "g", "Ljava/util/concurrent/CopyOnWriteArrayList;", "sVersions", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncCervicalSpine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncCervicalSpine.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncCervicalSpine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,259:1\n1869#2,2:260\n1869#2,2:262\n*S KotlinDebug\n*F\n+ 1 SyncCervicalSpine.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncCervicalSpine\n*L\n181#1:260,2\n231#1:262,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncCervicalSpine extends v8 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final o23 cervicalSpineDao;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<Long> sVersions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    public SyncCervicalSpine() {
        o23 o23VarZ = this.d.z();
        Intrinsics.checkNotNullExpressionValue(o23VarZ, "cervicalSpineDao(...)");
        this.cervicalSpineDao = o23VarZ;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("CervicalSpine")));
        this.sVersions = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(List<DBCervicalSpine> list, PushSportHealthDataRspBody body) {
        for (DBCervicalSpine dBCervicalSpine : list) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            dBCervicalSpine.setSsoid(ssoid);
            dBCervicalSpine.setSyncStatus(1);
            dBCervicalSpine.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBCervicalSpine.getModifiedTimestamp());
        }
        wm4.c("SyncCervicalSpine", "pushData success: " + (body != null ? Long.valueOf(body.getModifiedTime()) : null));
        this.cervicalSpineDao.b(list);
    }

    private final void N(List<DBCervicalSpine> list) {
        wm4.c("SyncCervicalSpine", "pushData start!");
        wm4.a("SyncCervicalSpine", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBCervicalSpine> it = list.iterator();
        while (it.hasNext()) {
            R(arrayList, it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncCervicalSpine$pushData$2(this, arrayList, list, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(List<CervicalSpinePOJO> body) {
        if (body != null) {
            wm4.a("SyncCervicalSpine", "saveDownloadData list: " + body);
            o23 o23Var = this.cervicalSpineDao;
            ArrayList arrayList = new ArrayList();
            for (CervicalSpinePOJO cervicalSpinePOJO : body) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                arrayList.add(new DBCervicalSpine(ssoid, cervicalSpinePOJO.getStartTimestamp(), cervicalSpinePOJO.getEndTimestamp(), cervicalSpinePOJO.getDataClient(), cervicalSpinePOJO.getClientModel(), cervicalSpinePOJO.getLowHeadSeconds(), cervicalSpinePOJO.getWearSeconds(), cervicalSpinePOJO.getGoodSeconds(), cervicalSpinePOJO.getMildSeconds(), cervicalSpinePOJO.getHeavySeconds(), cervicalSpinePOJO.getLowHeadPercent(), 1, cervicalSpinePOJO.getModifiedTimestamp()));
            }
            o23Var.a(arrayList);
        }
    }

    public final long I() {
        o23 o23Var = this.cervicalSpineDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return o23Var.c(ssoid);
    }

    public final j33 J() {
        Object objB = k3h.b(j33.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (j33) objB;
    }

    public final Object L(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<CervicalSpinePOJO>>> continuation) {
        return J().a(pullSportHealthDataTimeParams, continuation);
    }

    public final Object M(long j, Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation) {
        return J().e(new PullHealthDataVersionParamsNew(j, 0), continuation);
    }

    public final Object O(long j, Continuation<? super DBBaseResponse<List<CervicalSpinePOJO>>> continuation) {
        return J().b(new PullHealthDataVersionParams(j), continuation);
    }

    public final List<DBCervicalSpine> P(long startTime) {
        o23 o23Var = this.cervicalSpineDao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBCervicalSpine> listE = o23Var.e(startTime, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncCervicalSpine", "getUploadData ssoid: " + this.b);
        return listE;
    }

    public final void R(List<CervicalSpinePOJO> cervicalSpinePOJOList, DBCervicalSpine data) {
        CervicalSpinePOJO cervicalSpinePOJO = new CervicalSpinePOJO();
        cervicalSpinePOJO.setStartTimestamp(data.getStartTimestamp());
        cervicalSpinePOJO.setEndTimestamp(data.getEndTimestamp());
        cervicalSpinePOJO.setDataClient(data.getDataClient());
        cervicalSpinePOJO.setClientModel(data.getClientModel());
        cervicalSpinePOJO.setLowHeadSeconds(data.getLowHeadSeconds());
        cervicalSpinePOJO.setWearSeconds(data.getWearSeconds());
        cervicalSpinePOJO.setGoodSeconds(data.getGoodSeconds());
        cervicalSpinePOJO.setMildSeconds(data.getMildSeconds());
        cervicalSpinePOJO.setHeavySeconds(data.getHeavySeconds());
        cervicalSpinePOJO.setLowHeadPercent(data.getLowHeadPercent());
        cervicalSpinePOJOList.add(cervicalSpinePOJO);
    }

    public final Object S(List<CervicalSpinePOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return J().f(list, continuation);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncCervicalSpine", "pullDataByVersion begin!");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = I();
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncCervicalSpine$pullDataByVersion$1(intRef, this, new ArrayList(), longRef, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncCervicalSpine$pullDataByTime$1(this, new PullSportHealthDataTimeParams(startTime, endTime), null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "CERVICAL_SPINE";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncCervicalSpine", "pushData() enter!");
        long j = 1640966400000L;
        do {
            List<DBCervicalSpine> listP = P(j);
            if (listP.isEmpty()) {
                wm4.c("SyncCervicalSpine", "pushData has no data");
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
                wm4.c("SyncCervicalSpine", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
