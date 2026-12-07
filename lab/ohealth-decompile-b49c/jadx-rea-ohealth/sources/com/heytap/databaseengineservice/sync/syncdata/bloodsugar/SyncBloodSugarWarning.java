package com.heytap.databaseengineservice.sync.syncdata.bloodsugar;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarWarning;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.bloodsugar.BloodSugarWarningPOJO;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.jw1;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.t2m;
import com.oplus.aiunit.vision.tw1;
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

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 (2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001e0\u001a2\u0006\u0010\u0019\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001f\u0010\u001dJ$\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0082@¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010'J\u001f\u0010*\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J%\u00101\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u0006\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/bloodsugar/SyncBloodSugarWarning;", "Lcom/oplus/aiunit/vision/t2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;", "Lcom/heytap/databaseengineservice/sync/responsebean/bloodsugar/BloodSugarWarningPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarWarning;", "list", "", "k0", "(Ljava/util/List;)V", "", "g0", "()J", TtmlNode.TAG_BODY, "n0", "startTime", "m0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "i0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "version", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "j0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "l0", "pushPOJOList", "p0", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/tw1;", "h0", "()Lcom/oplus/aiunit/vision/tw1;", "dataPOJOList", "data", "o0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarWarning;)V", "Lcom/oplus/aiunit/vision/jw1;", "o", "Lcom/oplus/aiunit/vision/jw1;", "dao", "Ljava/util/concurrent/CopyOnWriteArrayList;", TtmlNode.TAG_P, "Ljava/util/concurrent/CopyOnWriteArrayList;", "sVersions", "Lkotlinx/coroutines/CoroutineScope;", "q", "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncBloodSugarWarning.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncBloodSugarWarning.kt\ncom/heytap/databaseengineservice/sync/syncdata/bloodsugar/SyncBloodSugarWarning\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n1869#2,2:235\n1869#2,2:237\n*S KotlinDebug\n*F\n+ 1 SyncBloodSugarWarning.kt\ncom/heytap/databaseengineservice/sync/syncdata/bloodsugar/SyncBloodSugarWarning\n*L\n167#1:235,2\n210#1:237,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncBloodSugarWarning extends t2m<PullSportHealthDataRspBody<BloodSugarWarningPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final jw1 dao;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<Long> sVersions;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncBloodSugarWarning(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        jw1 jw1VarT = this.d.t();
        Intrinsics.checkNotNullExpressionValue(jw1VarT, "bloodSugarWarningDao(...)");
        this.dao = jw1VarT;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("SyncBloodSugarWarning")));
        this.sVersions = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    private final long g0() {
        jw1 jw1Var = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(jw1Var.c(ssoid), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(List<DBBloodSugarWarning> list, PushSportHealthDataRspBody body) {
        for (DBBloodSugarWarning dBBloodSugarWarning : list) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            dBBloodSugarWarning.setSsoid(ssoid);
            dBBloodSugarWarning.setSyncStatus(1);
            dBBloodSugarWarning.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBBloodSugarWarning.getModifiedTimestamp());
        }
        wm4.c("SyncBloodSugarWarning", "pushData success: " + (body != null ? Long.valueOf(body.getModifiedTime()) : null));
        this.dao.b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j0(long j, Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation) {
        return h0().d(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParamsNew(j, 0), continuation);
    }

    private final void k0(List<DBBloodSugarWarning> list) {
        wm4.c("SyncBloodSugarWarning", "pushData start!");
        wm4.a("SyncBloodSugarWarning", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBBloodSugarWarning> it = list.iterator();
        while (it.hasNext()) {
            o0(arrayList, it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncBloodSugarWarning$pushData$2(this, arrayList, list, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object l0(long j, Continuation<? super DBBaseResponse<List<BloodSugarWarningPOJO>>> continuation) {
        return h0().c(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(j), continuation);
    }

    private final List<DBBloodSugarWarning> m0(long startTime) {
        jw1 jw1Var = this.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBBloodSugarWarning> listE = jw1Var.e(startTime, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncBloodSugarWarning", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(List<BloodSugarWarningPOJO> body) {
        if (body != null) {
            wm4.a("SyncBloodSugarWarning", "saveDownloadData list: " + body);
            ArrayList arrayList = new ArrayList();
            for (BloodSugarWarningPOJO bloodSugarWarningPOJO : body) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                arrayList.add(new DBBloodSugarWarning(ssoid, bloodSugarWarningPOJO.getDataClient(), bloodSugarWarningPOJO.getClientModel(), bloodSugarWarningPOJO.getWarningType(), bloodSugarWarningPOJO.getTimestamp(), Double.valueOf(bloodSugarWarningPOJO.getValue()), 1, bloodSugarWarningPOJO.getModifiedTimestamp()));
            }
            this.dao.a(arrayList);
            uck.b(1060).a(new ArrayList(arrayList), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object p0(List<BloodSugarWarningPOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return h0().b(list, continuation);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncBloodSugarWarning", "pullDataByVersion begin!");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = g0();
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncBloodSugarWarning$pullDataByVersion$1(intRef, this, new ArrayList(), longRef, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final tw1 h0() {
        Object objB = k3h.b(tw1.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (tw1) objB;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "BLOOD_SUGAR_WARNING";
    }

    public final void o0(List<BloodSugarWarningPOJO> dataPOJOList, DBBloodSugarWarning data) {
        BloodSugarWarningPOJO bloodSugarWarningPOJO = new BloodSugarWarningPOJO();
        bloodSugarWarningPOJO.setDataClient(data.getDataClient());
        String clientModel = data.getClientModel();
        if (clientModel == null) {
            clientModel = "";
        }
        bloodSugarWarningPOJO.setClientModel(clientModel);
        bloodSugarWarningPOJO.setWarningType(data.getWarningType());
        bloodSugarWarningPOJO.setTimestamp(data.getTimestamp());
        Double value = data.getValue();
        bloodSugarWarningPOJO.setValue(value != null ? value.doubleValue() : AudioStats.AUDIO_AMPLITUDE_NONE);
        dataPOJOList.add(bloodSugarWarningPOJO);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncBloodSugarWarning", "pushData() enter!");
        long j = 0;
        do {
            List<DBBloodSugarWarning> listM0 = m0(j);
            if (listM0.isEmpty()) {
                wm4.c("SyncBloodSugarWarning", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listM0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    k0((List) it.next());
                }
                int size = listM0.size();
                long startTimestamp = listM0.get(size - 1).getStartTimestamp();
                wm4.c("SyncBloodSugarWarning", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
