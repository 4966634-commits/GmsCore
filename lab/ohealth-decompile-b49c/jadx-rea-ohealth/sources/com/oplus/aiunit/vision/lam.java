package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.physicalmental.PhysicalMentalStatPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 52\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000b2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J%\u0010*\u001a\u00020\u000b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030'2\u0006\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b/\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/oplus/aiunit/vision/lam;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/physicalmental/PhysicalMentalStatPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;", "list", "", "h0", "(Ljava/util/List;)V", "", "startDate", "i0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", TtmlNode.TAG_BODY, "c0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "a0", "()J", "k0", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/nme;", "b0", "()Lcom/oplus/aiunit/vision/nme;", "", "pojoList", "data", "l0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;)V", "oldData", "newData", "", "j0", "(Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;)Z", "Lcom/oplus/aiunit/vision/yle;", "o", "Lcom/oplus/aiunit/vision/yle;", "dao", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncPhysicalMentalStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncPhysicalMentalStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/physicalment/SyncPhysicalMentalStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,284:1\n1869#2,2:285\n1869#2,2:287\n1869#2,2:289\n*S KotlinDebug\n*F\n+ 1 SyncPhysicalMentalStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/physicalment/SyncPhysicalMentalStat\n*L\n184#1:285,2\n239#1:287,2\n78#1:289,2\n*E\n"})
/* loaded from: classes8.dex */
public final class lam extends v2m<ResponseVersionsData<PhysicalMentalStatPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final yle dao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/lam$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBPhysicalMentalStat> j;

        public b(List<DBPhysicalMentalStat> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncPhysicalMentalStat", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncPhysicalMentalStat", "pushData success: " + result.getModifiedTime());
            lam.this.c0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lam(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        yle yleVarN0 = this.d.n0();
        Intrinsics.checkNotNullExpressionValue(yleVarN0, "physicalMentalStatDao(...)");
        this.dao = yleVarN0;
    }

    private final long a0() {
        yle yleVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(yleVar.c(ssoid), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(List<DBPhysicalMentalStat> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBPhysicalMentalStat dBPhysicalMentalStat : list) {
            concurrentHashMap.put(dBPhysicalMentalStat.getDataClient() + "_" + dBPhysicalMentalStat.getDate(), dBPhysicalMentalStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBPhysicalMentalStat.getDate()));
            if (dBPhysicalMentalStat.getDate() > date) {
                date = dBPhysicalMentalStat.getDate();
            }
        }
        yle yleVar = this.dao;
        List<Integer> listDistinct = CollectionsKt.distinct(copyOnWriteArrayList);
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBPhysicalMentalStat> listH = yleVar.h(listDistinct, ssoid);
        for (DBPhysicalMentalStat dBPhysicalMentalStat2 : listH) {
            if (dBPhysicalMentalStat2.getDate() == date) {
                if (j0(dBPhysicalMentalStat2, (DBPhysicalMentalStat) concurrentHashMap.get(dBPhysicalMentalStat2.getDataClient() + "_" + dBPhysicalMentalStat2.getDate()))) {
                    dBPhysicalMentalStat2.setSyncStatus(1);
                }
            }
            dBPhysicalMentalStat2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBPhysicalMentalStat2.getModifiedTimestamp());
        }
        this.dao.b(listH);
    }

    public static final ocd d0(lam lamVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return lamVar.b0().a(lamVar.getVirtualSsoid(), lamVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd e0(lam lamVar, long j, long j2) {
        return lamVar.b0().c(lamVar.getVirtualSsoid(), lamVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
    }

    public static final Unit f0(lam lamVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        lamVar.k0(response.getDataList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((PhysicalMentalStatPOJO) it2.next()).getModifiedTimestamp()));
        }
        return arrayList;
    }

    private final void h0(List<DBPhysicalMentalStat> list) {
        wm4.c("SyncPhysicalMentalStat", "pushData start!");
        wm4.a("SyncPhysicalMentalStat", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBPhysicalMentalStat> it = list.iterator();
        while (it.hasNext()) {
            l0(arrayList, it.next());
        }
        b0().b(arrayList).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBPhysicalMentalStat> i0(int startDate) {
        yle yleVar = this.dao;
        int i = h55.i(System.currentTimeMillis());
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBPhysicalMentalStat> listF = yleVar.f(startDate, i, 5000, 0, ssoid);
        wm4.a("SyncPhysicalMentalStat", "getUploadData ssoid: " + this.b);
        return listF;
    }

    private final void k0(List<PhysicalMentalStatPOJO> body) {
        if (body != null) {
            wm4.a("SyncPhysicalMentalStat", "saveDownloadData list: " + body);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = body.iterator();
            while (true) {
                int iIntValue = 0;
                if (!it.hasNext()) {
                    break;
                }
                PhysicalMentalStatPOJO physicalMentalStatPOJO = (PhysicalMentalStatPOJO) it.next();
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                int date = physicalMentalStatPOJO.getDate();
                String dataClient = physicalMentalStatPOJO.getDataClient();
                String clientModel = physicalMentalStatPOJO.getClientModel();
                int avgHrv = physicalMentalStatPOJO.getAvgHrv();
                int minHrv = physicalMentalStatPOJO.getMinHrv();
                int maxHrv = physicalMentalStatPOJO.getMaxHrv();
                int avgStress = physicalMentalStatPOJO.getAvgStress();
                int minStress = physicalMentalStatPOJO.getMinStress();
                long minStressTimestamp = physicalMentalStatPOJO.getMinStressTimestamp();
                int maxStress = physicalMentalStatPOJO.getMaxStress();
                long maxStressTimestamp = physicalMentalStatPOJO.getMaxStressTimestamp();
                Integer stressState = physicalMentalStatPOJO.getStressState();
                int iIntValue2 = stressState != null ? stressState.intValue() : 0;
                int baseLineLow = physicalMentalStatPOJO.getBaseLineLow();
                int baseLineMiddle = physicalMentalStatPOJO.getBaseLineMiddle();
                int baseLineHigh = physicalMentalStatPOJO.getBaseLineHigh();
                int baseHrv = physicalMentalStatPOJO.getBaseHrv();
                int avgSleepHrv = physicalMentalStatPOJO.getAvgSleepHrv();
                int minSleepHrv = physicalMentalStatPOJO.getMinSleepHrv();
                int maxSleepHrv = physicalMentalStatPOJO.getMaxSleepHrv();
                int hrvReasonableRangeLow = physicalMentalStatPOJO.getHrvReasonableRangeLow();
                int hrvReasonableRangeHigh = physicalMentalStatPOJO.getHrvReasonableRangeHigh();
                Integer avgRestingHeartRate = physicalMentalStatPOJO.getAvgRestingHeartRate();
                if (avgRestingHeartRate != null) {
                    iIntValue = avgRestingHeartRate.intValue();
                }
                arrayList.add(new DBPhysicalMentalStat(ssoid, date, dataClient, clientModel, avgHrv, minHrv, maxHrv, avgStress, minStress, minStressTimestamp, maxStress, maxStressTimestamp, iIntValue2, baseLineLow, baseLineMiddle, baseLineHigh, baseHrv, avgSleepHrv, minSleepHrv, maxSleepHrv, hrvReasonableRangeLow, hrvReasonableRangeHigh, iIntValue, physicalMentalStatPOJO.getStressReminder(), physicalMentalStatPOJO.getDisplay(), 1, physicalMentalStatPOJO.getModifiedTimestamp()));
            }
            if (Intrinsics.areEqual(qm.a.b(), this.b)) {
                String ssoid2 = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
                if (!StringsKt.startsWith$default(ssoid2, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                    vw9 vw9VarB = uck.b(1074);
                    Intrinsics.checkNotNull(vw9VarB, "null cannot be cast to non-null type com.heytap.databaseengineservice.store.stat.PhysicalMentalStatProcess");
                    ((mme) vw9VarB).a(new ArrayList(arrayList), false);
                    return;
                }
            }
            this.dao.a(arrayList);
            wm4.c("SyncPhysicalMentalStat", "saveDownloadData friend data");
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncPhysicalMentalStat", "pullDataByVersion begin!");
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.ham
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lam.d0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.iam
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return lam.e0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.jam
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lam.f0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.kam
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lam.g0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    public final nme b0() {
        Object objB = k3h.b(nme.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (nme) objB;
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final boolean j0(DBPhysicalMentalStat oldData, DBPhysicalMentalStat newData) {
        return newData != null && oldData.getAvgHrv() == newData.getAvgHrv() && oldData.getMinHrv() == newData.getMinHrv() && oldData.getMaxHrv() == newData.getMaxHrv() && oldData.getAvgStress() == newData.getAvgStress() && oldData.getMinStress() == newData.getMinStress() && oldData.getMinStressTimestamp() == newData.getMinStressTimestamp() && oldData.getMaxStress() == newData.getMaxStress() && oldData.getMaxStressTimestamp() == newData.getMaxStressTimestamp() && oldData.getStressState() == newData.getStressState() && oldData.getBaseLineLow() == newData.getBaseLineLow() && oldData.getBaseLineMiddle() == newData.getBaseLineMiddle() && oldData.getBaseLineHigh() == newData.getBaseLineHigh() && oldData.getBaseHrv() == newData.getBaseHrv() && oldData.getAvgSleepHrv() == newData.getAvgSleepHrv() && oldData.getMinSleepHrv() == newData.getMinSleepHrv() && oldData.getMaxSleepHrv() == newData.getMaxSleepHrv() && oldData.getHrvReasonableRangeLow() == newData.getHrvReasonableRangeLow() && oldData.getHrvReasonableRangeHigh() == newData.getHrvReasonableRangeHigh() && oldData.getAvgRestingHeartRate() == newData.getAvgRestingHeartRate() && oldData.getStressReminder() == newData.getStressReminder();
    }

    public final void l0(List<PhysicalMentalStatPOJO> pojoList, DBPhysicalMentalStat data) {
        PhysicalMentalStatPOJO physicalMentalStatPOJO = new PhysicalMentalStatPOJO();
        physicalMentalStatPOJO.setDataClient(data.getDataClient());
        String clientModel = data.getClientModel();
        if (clientModel == null) {
            clientModel = "";
        }
        physicalMentalStatPOJO.setClientModel(clientModel);
        physicalMentalStatPOJO.setDate(data.getDate());
        physicalMentalStatPOJO.setAvgHrv(data.getAvgHrv());
        physicalMentalStatPOJO.setMinHrv(data.getMinHrv());
        physicalMentalStatPOJO.setMaxHrv(data.getMaxHrv());
        physicalMentalStatPOJO.setAvgStress(data.getAvgStress());
        physicalMentalStatPOJO.setMinStress(data.getMinStress());
        physicalMentalStatPOJO.setMinStressTimestamp(data.getMinStressTimestamp());
        physicalMentalStatPOJO.setMaxStress(data.getMaxStress());
        physicalMentalStatPOJO.setMaxStressTimestamp(data.getMaxStressTimestamp());
        int stressState = data.getStressState();
        if (1 <= stressState && stressState < 5) {
            physicalMentalStatPOJO.setStressState(Integer.valueOf(data.getStressState()));
        }
        physicalMentalStatPOJO.setBaseLineLow(data.getBaseLineLow());
        physicalMentalStatPOJO.setBaseLineMiddle(data.getBaseLineMiddle());
        physicalMentalStatPOJO.setBaseLineHigh(data.getBaseLineHigh());
        physicalMentalStatPOJO.setBaseHrv(data.getBaseHrv());
        physicalMentalStatPOJO.setAvgSleepHrv(data.getBaseHrv());
        physicalMentalStatPOJO.setMinSleepHrv(data.getMinSleepHrv());
        physicalMentalStatPOJO.setMaxSleepHrv(data.getMaxSleepHrv());
        physicalMentalStatPOJO.setHrvReasonableRangeLow(data.getHrvReasonableRangeLow());
        physicalMentalStatPOJO.setHrvReasonableRangeHigh(data.getHrvReasonableRangeHigh());
        if (!cgl.p(Integer.valueOf(data.getAvgRestingHeartRate()))) {
            physicalMentalStatPOJO.setAvgRestingHeartRate(Integer.valueOf(data.getAvgRestingHeartRate()));
        }
        physicalMentalStatPOJO.setStressReminder(data.getStressReminder());
        physicalMentalStatPOJO.setDisplay(data.getDisplay());
        physicalMentalStatPOJO.setModifiedTimestamp(data.getModifiedTimestamp());
        pojoList.add(physicalMentalStatPOJO);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "PHYSICAL_MENTAL_STAT";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncPhysicalMentalStat", "pushData() enter!");
        int i2 = 20230101;
        do {
            List<DBPhysicalMentalStat> listI0 = i0(i2);
            if (listI0.isEmpty()) {
                wm4.c("SyncPhysicalMentalStat", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listI0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    h0((List) it.next());
                }
                int size = listI0.size();
                int date = listI0.get(size - 1).getDate();
                wm4.c("SyncPhysicalMentalStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
