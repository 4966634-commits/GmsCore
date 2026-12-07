package com.heytap.databaseengineservice.sync.syncdata.bloodsugar;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.bloodsugar.BloodSugarPOJO;
import com.oplus.aiunit.vision.av1;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.ov1;
import com.oplus.aiunit.vision.t2m;
import com.oplus.aiunit.vision.uck;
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
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ,2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001DB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000b2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0018\u0010\rJ \u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001e0\u001a2\u0006\u0010\u0019\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001f\u0010\u001dJ&\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001e0\u001a2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b\"\u0010#J$\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0082@¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010+J\u001f\u0010/\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J%\u00106\u001a\u00020\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u0006\u00105\u001a\u00020\tH\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/bloodsugar/SyncBloodSugar;", "Lcom/oplus/aiunit/vision/t2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;", "Lcom/heytap/databaseengineservice/sync/responsebean/bloodsugar/BloodSugarPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugar;", "list", "", "n0", "(Ljava/util/List;)V", "", "startTimestamp", "p0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", TtmlNode.TAG_BODY, "k0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "i0", "()J", "q0", "version", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "m0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "o0", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "l0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushPOJOList", "s0", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/ov1;", "j0", "()Lcom/oplus/aiunit/vision/ov1;", "dataPOJOList", "data", "r0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugar;)V", "Lcom/oplus/aiunit/vision/av1;", "o", "Lcom/oplus/aiunit/vision/av1;", "dao", "Ljava/util/concurrent/CopyOnWriteArrayList;", TtmlNode.TAG_P, "Ljava/util/concurrent/CopyOnWriteArrayList;", "sVersions", "Lkotlinx/coroutines/CoroutineScope;", "q", "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncBloodSugar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncBloodSugar.kt\ncom/heytap/databaseengineservice/sync/syncdata/bloodsugar/SyncBloodSugar\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,272:1\n1869#2,2:273\n1869#2,2:275\n1869#2,2:277\n*S KotlinDebug\n*F\n+ 1 SyncBloodSugar.kt\ncom/heytap/databaseengineservice/sync/syncdata/bloodsugar/SyncBloodSugar\n*L\n150#1:273,2\n190#1:275,2\n231#1:277,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncBloodSugar extends t2m<PullSportHealthDataRspBody<BloodSugarPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final av1 dao;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<Long> sVersions;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncBloodSugar(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        av1 av1VarR = this.d.r();
        Intrinsics.checkNotNullExpressionValue(av1VarR, "bloodSugarDao(...)");
        this.dao = av1VarR;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("SyncBloodSugar")));
        this.sVersions = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    private final long i0() {
        av1 av1Var = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(i(av1Var.j(ssoid, w(), System.currentTimeMillis())), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0(List<DBBloodSugar> list, PushSportHealthDataRspBody body) {
        for (DBBloodSugar dBBloodSugar : list) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            dBBloodSugar.setSsoid(ssoid);
            dBBloodSugar.setSyncStatus(1);
            dBBloodSugar.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBBloodSugar.getModifiedTimestamp());
        }
        wm4.c("SyncBloodSugar", "pushData success: " + (body != null ? Long.valueOf(body.getModifiedTime()) : null));
        this.dao.b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object l0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<BloodSugarPOJO>>> continuation) {
        return j0().e(getVirtualSsoid(), getEncryptedFriendSsoid(), pullSportHealthDataTimeParams, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object m0(long j, Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation) {
        return j0().d(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParamsNew(j, 0), continuation);
    }

    private final void n0(List<DBBloodSugar> list) {
        wm4.c("SyncBloodSugar", "pushData start!");
        wm4.a("SyncBloodSugar", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            r0(arrayList, (DBBloodSugar) it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncBloodSugar$pushData$2(this, arrayList, list, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object o0(long j, Continuation<? super DBBaseResponse<List<BloodSugarPOJO>>> continuation) {
        return j0().c(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(j), continuation);
    }

    private final List<DBBloodSugar> p0(long startTimestamp) {
        av1 av1Var = this.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBBloodSugar> listE = av1Var.e(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncBloodSugar", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0(List<BloodSugarPOJO> body) {
        if (body != null) {
            wm4.a("SyncBloodSugar", "saveDownloadData list: " + body);
            ArrayList arrayList = new ArrayList();
            for (BloodSugarPOJO bloodSugarPOJO : body) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                arrayList.add(new DBBloodSugar(ssoid, bloodSugarPOJO.getDataClient(), bloodSugarPOJO.getClientModel(), bloodSugarPOJO.getType(), Double.valueOf(bloodSugarPOJO.getValue()), bloodSugarPOJO.getTrend(), bloodSugarPOJO.getDataCreatedTimestamp(), bloodSugarPOJO.getDisplay(), 1, bloodSugarPOJO.getModifiedTimestamp()));
            }
            this.dao.a(arrayList);
            uck.b(1058).a(new ArrayList(arrayList), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object s0(List<BloodSugarPOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return j0().b(list, continuation);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncBloodSugar", "pullDataByVersion begin!");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = i0();
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncBloodSugar$pullDataByVersion$1(intRef, this, new ArrayList(), longRef, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        if (W(startTime)) {
            wm4.c("SyncBloodSugar", "pullDataByTime family start time is less!");
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncBloodSugar$pullDataByTime$1(this, new PullSportHealthDataTimeParams(startTime, endTime), startTime, endTime, null), 3, null);
        }
    }

    public final ov1 j0() {
        Object objB = k3h.b(ov1.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (ov1) objB;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "BLOOD_SUGAR";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncBloodSugar", "pushData() enter!");
        long j = 0;
        do {
            List<DBBloodSugar> listP0 = p0(j);
            if (listP0.isEmpty()) {
                wm4.c("SyncBloodSugar", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listP0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    n0((List) it.next());
                }
                int size = listP0.size();
                long startTimestamp = listP0.get(size - 1).getStartTimestamp();
                wm4.c("SyncBloodSugar", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }

    public final void r0(List<BloodSugarPOJO> dataPOJOList, DBBloodSugar data) {
        BloodSugarPOJO bloodSugarPOJO = new BloodSugarPOJO();
        bloodSugarPOJO.setDataClient(data.getDataClient());
        String clientModel = data.getClientModel();
        if (clientModel == null) {
            clientModel = "";
        }
        bloodSugarPOJO.setClientModel(clientModel);
        bloodSugarPOJO.setType(data.getType());
        Double value = data.getValue();
        bloodSugarPOJO.setValue(value != null ? value.doubleValue() : AudioStats.AUDIO_AMPLITUDE_NONE);
        bloodSugarPOJO.setTrend(data.getTrend());
        bloodSugarPOJO.setDataCreatedTimestamp(data.getDataCreatedTimestamp());
        bloodSugarPOJO.setDisplay(data.getDisplay());
        dataPOJOList.add(bloodSugarPOJO);
    }
}
