package com.heytap.databaseengineservice.sync.syncdata.snore;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.snore.SnoreOsaSumPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import com.heytap.databaseengineservice.sync.syncdata.snore.SyncSnoreOsaSum;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.w2m;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.yoj;
import com.oplus.aiunit.vision.zoj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 :2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001;B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ$\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0082@¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010&J\u001f\u0010*\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010+J%\u0010.\u001a\u00020\r2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u0006\u0010-\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00105R\u0014\u00109\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/snore/SyncSnoreOsaSum;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/snore/SnoreOsaSumPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/yoj;", "c0", "()Lcom/oplus/aiunit/vision/yoj;", "Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreOsaSummarize;", "list", "", "j0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "l0", "", "startTimestamp", "k0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "d0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "e0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pushPOJOList", "n0", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "snoreOsaSumPOJOList", "data", "m0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreOsaSummarize;)V", "Lcom/oplus/aiunit/vision/zoj;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/zoj;", "dao", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "b0", "()J", "localMaxVersion", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSnoreOsaSum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSnoreOsaSum.kt\ncom/heytap/databaseengineservice/sync/syncdata/snore/SyncSnoreOsaSum\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,233:1\n1869#2,2:234\n1869#2,2:236\n*S KotlinDebug\n*F\n+ 1 SyncSnoreOsaSum.kt\ncom/heytap/databaseengineservice/sync/syncdata/snore/SyncSnoreOsaSum\n*L\n147#1:234,2\n215#1:236,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncSnoreOsaSum extends w2m<List<? extends SnoreOsaSumPOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final zoj dao;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncSnoreOsaSum(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        zoj zojVarL0 = this.d.L0();
        Intrinsics.checkNotNullExpressionValue(zojVarL0, "snoreOsaSummarizeDao(...)");
        this.dao = zojVarL0;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("SnoreOsaSum")));
    }

    private final long b0() {
        zoj zojVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return i(zojVar.h(ssoid, w(), System.currentTimeMillis()));
    }

    private final yoj c0() {
        Object objB = k3h.b(yoj.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (yoj) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(List<DBSnoreOsaSummarize> list, PushSportHealthDataRspBody body) {
        for (DBSnoreOsaSummarize dBSnoreOsaSummarize : list) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            dBSnoreOsaSummarize.setSsoid(ssoid);
            dBSnoreOsaSummarize.setSyncStatus(1);
            dBSnoreOsaSummarize.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBSnoreOsaSummarize.getModifiedTimestamp());
        }
        wm4.c("SyncSnoreOsaSum", "pushData success: " + (body != null ? Long.valueOf(body.getModifiedTime()) : null));
        this.dao.b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<SnoreOsaSumPOJO>>> continuation) {
        return c0().b(pullSportHealthDataTimeParams, continuation);
    }

    public static final ocd f0(SyncSnoreOsaSum syncSnoreOsaSum, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return syncSnoreOsaSum.c0().g(it);
    }

    public static final ocd g0(SyncSnoreOsaSum syncSnoreOsaSum, long j, long j2) {
        return syncSnoreOsaSum.c0().f(new PullHealthDataVersionParams(j));
    }

    public static final Unit h0(SyncSnoreOsaSum syncSnoreOsaSum, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        syncSnoreOsaSum.l0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((SnoreOsaSumPOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void j0(List<DBSnoreOsaSummarize> list) {
        wm4.c("SyncSnoreOsaSum", "pushData start!");
        wm4.a("SyncSnoreOsaSum", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBSnoreOsaSummarize> it = list.iterator();
        while (it.hasNext()) {
            m0(arrayList, it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncSnoreOsaSum$pushData$2(this, arrayList, list, null), 3, null);
    }

    private final List<DBSnoreOsaSummarize> k0(long startTimestamp) {
        zoj zojVar = this.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSnoreOsaSummarize> listE = zojVar.e(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncSnoreOsaSum", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(List<SnoreOsaSumPOJO> body) {
        if (body != null) {
            wm4.a("SyncSnoreOsaSum", "saveDownloadData list: " + body);
            ArrayList arrayList = new ArrayList();
            for (SnoreOsaSumPOJO snoreOsaSumPOJO : body) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                String dataClient = snoreOsaSumPOJO.getDataClient();
                if (dataClient == null) {
                    dataClient = "";
                }
                arrayList.add(new DBSnoreOsaSummarize(ssoid, dataClient, snoreOsaSumPOJO.getDataCreatedTimestamp(), snoreOsaSumPOJO.getRecordStartTimestamp(), snoreOsaSumPOJO.getRecordEndTimestamp(), snoreOsaSumPOJO.getResultCode(), (float) snoreOsaSumPOJO.getAi(), (float) snoreOsaSumPOJO.getRei(), snoreOsaSumPOJO.getSnoreNum(), snoreOsaSumPOJO.getValidSignalLen(), (float) snoreOsaSumPOJO.getSnoreFreq(), snoreOsaSumPOJO.getTotalSignalLen(), (float) snoreOsaSumPOJO.getMeanRespRate(), nk8.g(snoreOsaSumPOJO.getSnoreFeats()), snoreOsaSumPOJO.getSilencedRatio(), snoreOsaSumPOJO.getSilencedTime(), snoreOsaSumPOJO.getAudioStates(), 1, snoreOsaSumPOJO.getModifiedTimestamp(), 1, 0));
            }
            this.dao.a(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object n0(List<SnoreOsaSumPOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return c0().e(list, continuation);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncSnoreOsaSum", "pullDataByVersion begin!");
        SyncData.M(this, b0(), new Function1() { // from class: com.oplus.aiunit.vision.wdm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncSnoreOsaSum.f0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.xdm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SyncSnoreOsaSum.g0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ydm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncSnoreOsaSum.h0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.zdm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncSnoreOsaSum.i0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncSnoreOsaSum$pullDataByTime$1(this, new PullSportHealthDataTimeParams(startTime, endTime), startTime, endTime, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SNORE_OSA_SUM";
    }

    public final void m0(List<SnoreOsaSumPOJO> snoreOsaSumPOJOList, DBSnoreOsaSummarize data) {
        SnoreOsaSumPOJO snoreOsaSumPOJO = new SnoreOsaSumPOJO();
        snoreOsaSumPOJO.setDataClient(data.getDataClient());
        snoreOsaSumPOJO.setDataCreatedTimestamp(data.getDataCreatedTimestamp());
        snoreOsaSumPOJO.setRecordStartTimestamp(data.getRecordStartTimestamp());
        snoreOsaSumPOJO.setRecordEndTimestamp(data.getRecordEndTimestamp());
        snoreOsaSumPOJO.setResultCode(data.getResultCode());
        snoreOsaSumPOJO.setAi(data.getAi());
        snoreOsaSumPOJO.setRei(data.getRei());
        snoreOsaSumPOJO.setSnoreNum(data.getSnoreNum());
        snoreOsaSumPOJO.setValidSignalLen(data.getValidSignalLen());
        snoreOsaSumPOJO.setSnoreFreq(data.getSnoreFreq());
        snoreOsaSumPOJO.setTotalSignalLen(data.getTotalSignalLen());
        snoreOsaSumPOJO.setMeanRespRate(data.getMeanRespRate());
        snoreOsaSumPOJO.setSnoreFeats(nk8.d(data.getSnoreFeats(), Double.class));
        snoreOsaSumPOJO.setSilencedRatio(data.getSilencedRatio());
        snoreOsaSumPOJO.setSilencedTime(data.getSilencedTime());
        snoreOsaSumPOJO.setAudioStates(data.getAudioStates());
        snoreOsaSumPOJOList.add(snoreOsaSumPOJO);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSnoreOsaSum", "pushData() enter!");
        long j = 1640966400000L;
        do {
            List<DBSnoreOsaSummarize> listK0 = k0(j);
            if (listK0.isEmpty()) {
                wm4.c("SyncSnoreOsaSum", "have not detail data to upload");
                i = 0;
            } else {
                List listV = v(listK0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    j0((List) it.next());
                }
                int size = listK0.size();
                long dataCreatedTimestamp = listK0.get(size - 1).getDataCreatedTimestamp();
                wm4.c("SyncSnoreOsaSum", "pushData startTimestamp:" + dataCreatedTimestamp);
                i = size;
                j = dataCreatedTimestamp;
            }
        } while (i >= 5000);
    }
}
