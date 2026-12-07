package com.heytap.databaseengineservice.sync.syncdata.wristtemperature;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.wristtemperature.WristTemperatureStatPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import com.heytap.databaseengineservice.sync.syncdata.wristtemperature.SyncWristTemperatureStat;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.typ;
import com.oplus.aiunit.vision.uck;
import com.oplus.aiunit.vision.v2m;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.wyp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 >2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010#J\u001f\u0010(\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010)J%\u0010,\u001a\u00020\u000e2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u0002002\u0006\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010=\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/wristtemperature/SyncWristTemperatureStat;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/wristtemperature/WristTemperatureStatPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/typ;", "c0", "()Lcom/oplus/aiunit/vision/typ;", "", "Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;", "list", "", "i0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "l0", "", "startDate", "j0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "d0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "pushPOJOList", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "n0", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "", "startTime", "endTime", "c", "(JJ)V", "dataPOJOList", "data", "m0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;)V", "oldData", "newData", "", "k0", "(Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;)Z", "Lcom/oplus/aiunit/vision/wyp;", "o", "Lcom/oplus/aiunit/vision/wyp;", "dao", "Lkotlinx/coroutines/CoroutineScope;", TtmlNode.TAG_P, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "b0", "()J", "localMaxVersion", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncWristTemperatureStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncWristTemperatureStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/wristtemperature/SyncWristTemperatureStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,253:1\n1869#2,2:254\n1869#2,2:256\n1869#2,2:258\n*S KotlinDebug\n*F\n+ 1 SyncWristTemperatureStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/wristtemperature/SyncWristTemperatureStat\n*L\n149#1:254,2\n217#1:256,2\n81#1:258,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncWristTemperatureStat extends v2m<ResponseVersionsData<WristTemperatureStatPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final wyp dao;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncWristTemperatureStat(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        wyp wypVarN1 = this.d.n1();
        Intrinsics.checkNotNullExpressionValue(wypVarN1, "wristTemperatureStatDao(...)");
        this.dao = wypVarN1;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("WristTemperature")));
    }

    private final long b0() {
        wyp wypVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(wypVar.c(ssoid), getEarliestVersion());
    }

    private final typ c0() {
        Object objB = k3h.b(typ.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (typ) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(List<DBWristTemperatureStat> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBWristTemperatureStat dBWristTemperatureStat : list) {
            concurrentHashMap.put(Integer.valueOf(dBWristTemperatureStat.getDate()), dBWristTemperatureStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBWristTemperatureStat.getDate()));
            if (dBWristTemperatureStat.getDate() > date) {
                date = dBWristTemperatureStat.getDate();
            }
        }
        wyp wypVar = this.dao;
        List<Integer> listDistinct = CollectionsKt.distinct(copyOnWriteArrayList);
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBWristTemperatureStat> listH = wypVar.h(listDistinct, ssoid);
        for (DBWristTemperatureStat dBWristTemperatureStat2 : listH) {
            if (dBWristTemperatureStat2.getDate() != date || k0(dBWristTemperatureStat2, (DBWristTemperatureStat) concurrentHashMap.get(Integer.valueOf(dBWristTemperatureStat2.getDate())))) {
                dBWristTemperatureStat2.setSyncStatus(1);
            }
            dBWristTemperatureStat2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBWristTemperatureStat2.getModifiedTimestamp());
        }
        this.dao.b(listH);
    }

    public static final ocd e0(SyncWristTemperatureStat syncWristTemperatureStat, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return syncWristTemperatureStat.c0().g(syncWristTemperatureStat.getVirtualSsoid(), syncWristTemperatureStat.getEncryptedFriendSsoid(), it);
    }

    public static final ocd f0(SyncWristTemperatureStat syncWristTemperatureStat, long j, long j2) {
        return syncWristTemperatureStat.c0().d(syncWristTemperatureStat.getVirtualSsoid(), syncWristTemperatureStat.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
    }

    public static final Unit g0(SyncWristTemperatureStat syncWristTemperatureStat, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        PullSportHealthDataRspBody pullSportHealthDataRspBody = new PullSportHealthDataRspBody();
        pullSportHealthDataRspBody.setResultList(response.getDataList());
        syncWristTemperatureStat.l0(pullSportHealthDataRspBody.getResultList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((WristTemperatureStatPOJO) it2.next()).getModifiedTimestamp()));
        }
        return arrayList;
    }

    private final void i0(List<DBWristTemperatureStat> list) {
        wm4.c("SyncWristTemperatureStat", "pushData start!");
        wm4.a("SyncWristTemperatureStat", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBWristTemperatureStat> it = list.iterator();
        while (it.hasNext()) {
            m0(arrayList, it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncWristTemperatureStat$pushData$2(this, arrayList, list, null), 3, null);
    }

    private final List<DBWristTemperatureStat> j0(int startDate) {
        wyp wypVar = this.dao;
        int i = h55.i(System.currentTimeMillis());
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBWristTemperatureStat> listF = wypVar.f(startDate, i, 5000, 0, ssoid);
        wm4.a("SyncWristTemperatureStat", "getUploadData ssoid: " + this.b);
        return listF;
    }

    private final void l0(List<WristTemperatureStatPOJO> body) {
        if (body != null) {
            wm4.a("SyncWristTemperatureStat", "saveDownloadData list: " + body);
            ArrayList arrayList = new ArrayList();
            for (WristTemperatureStatPOJO wristTemperatureStatPOJO : body) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                String dataClient = wristTemperatureStatPOJO.getDataClient();
                String clientModel = wristTemperatureStatPOJO.getClientModel();
                int date = wristTemperatureStatPOJO.getDate();
                String strS = h55.s(null);
                Intrinsics.checkNotNullExpressionValue(strS, "getTimeZone(...)");
                arrayList.add(new DBWristTemperatureStat(ssoid, dataClient, clientModel, date, strS, wristTemperatureStatPOJO.getDateBaseLineWristTemperature(), wristTemperatureStatPOJO.getConfidence(), wristTemperatureStatPOJO.getWristTemperature(), wristTemperatureStatPOJO.getTemperatureDownRange(), wristTemperatureStatPOJO.getTemperatureUpRange(), wristTemperatureStatPOJO.getSymptoms(), wristTemperatureStatPOJO.getActions(), wristTemperatureStatPOJO.getUpdateTimestamp(), 1, wristTemperatureStatPOJO.getModifiedTimestamp()));
            }
            if (Intrinsics.areEqual(qm.a.b(), this.b)) {
                String ssoid2 = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
                if (!StringsKt.startsWith$default(ssoid2, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                    uck.b(1064).a(new ArrayList(arrayList), false);
                    return;
                }
            }
            this.dao.a(arrayList);
            wm4.c("SyncWristTemperatureStat", "saveDownloadData friend data");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object n0(List<WristTemperatureStatPOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return c0().a(list, continuation);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncWristTemperatureStat", "pullDataByVersion begin!");
        SyncData.M(this, b0(), new Function1() { // from class: com.oplus.aiunit.vision.uhm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncWristTemperatureStat.e0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.vhm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SyncWristTemperatureStat.f0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.whm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncWristTemperatureStat.g0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.xhm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncWristTemperatureStat.h0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncWristTemperatureStat$pullDataByTime$1(null), 3, null);
    }

    public final boolean k0(DBWristTemperatureStat oldData, DBWristTemperatureStat newData) {
        return newData != null && oldData.getDayBaseLineWristTemperature() == newData.getDayBaseLineWristTemperature() && oldData.getConfidence() == newData.getConfidence() && oldData.getWristTemperature() == newData.getWristTemperature() && oldData.getMin() == newData.getMin() && oldData.getMax() == newData.getMax() && oldData.getSymptoms() == newData.getSymptoms() && oldData.getActions() == newData.getActions() && oldData.getUpdateTimestamp() == newData.getUpdateTimestamp();
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "WRIST_TEMPERATURE_STAT";
    }

    public final void m0(List<WristTemperatureStatPOJO> dataPOJOList, DBWristTemperatureStat data) {
        WristTemperatureStatPOJO wristTemperatureStatPOJO = new WristTemperatureStatPOJO();
        wristTemperatureStatPOJO.setDataClient(data.getDataClient());
        wristTemperatureStatPOJO.setClientModel(data.getClientModel());
        wristTemperatureStatPOJO.setDateBaseLineWristTemperature(data.getDayBaseLineWristTemperature());
        wristTemperatureStatPOJO.setConfidence(data.getConfidence());
        wristTemperatureStatPOJO.setDate(data.getDate());
        wristTemperatureStatPOJO.setWristTemperature(data.getWristTemperature());
        wristTemperatureStatPOJO.setSymptoms(data.getSymptoms());
        wristTemperatureStatPOJO.setActions(data.getActions());
        wristTemperatureStatPOJO.setTemperatureUpRange(data.getMax());
        wristTemperatureStatPOJO.setTemperatureDownRange(data.getMin());
        wristTemperatureStatPOJO.setUpdateTimestamp(data.getUpdateTimestamp());
        dataPOJOList.add(wristTemperatureStatPOJO);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncWristTemperatureStat", "pushData() enter!");
        int i2 = 20230101;
        do {
            List<DBWristTemperatureStat> listJ0 = j0(i2);
            if (listJ0.isEmpty()) {
                wm4.c("SyncWristTemperatureStat", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listJ0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    i0((List) it.next());
                }
                int size = listJ0.size();
                int date = listJ0.get(size - 1).getDate();
                wm4.c("SyncWristTemperatureStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
