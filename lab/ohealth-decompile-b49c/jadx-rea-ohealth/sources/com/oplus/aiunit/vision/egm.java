package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBodyNew;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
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

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 02\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0010\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\"\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J!\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/egm;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/db/table/stress/DBStressDataStat;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/zol;", "b0", "()Lcom/oplus/aiunit/vision/zol;", "", "list", "", "i0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "k0", "", "startDate", "c0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBodyNew;", "d0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBodyNew;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "", "startTime", "endTime", "c", "(JJ)V", "oldData", "newData", "", "j0", "(Lcom/heytap/databaseengineservice/db/table/stress/DBStressDataStat;Lcom/heytap/databaseengineservice/db/table/stress/DBStressDataStat;)Z", "Lcom/oplus/aiunit/vision/fol;", "o", "Lcom/oplus/aiunit/vision/fol;", "stressStatDao", "a0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncStressDataStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStressDataStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncStressDataStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n1869#2,2:190\n1869#2,2:192\n*S KotlinDebug\n*F\n+ 1 SyncStressDataStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncStressDataStat\n*L\n157#1:190,2\n72#1:192,2\n*E\n"})
/* loaded from: classes8.dex */
public final class egm extends v2m<ResponseVersionsData<DBStressDataStat>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final fol stressStatDao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/egm$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBodyNew;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBodyNew;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBodyNew> {
        public final /* synthetic */ List<DBStressDataStat> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends DBStressDataStat> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncStressDataStat", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBodyNew result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncStressDataStat", "pushData success! modifiedTime is " + result.getModifiedTimestamp());
            egm.this.d0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egm(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        fol folVarV0 = this.d.V0();
        Intrinsics.checkNotNullExpressionValue(folVarV0, "stressStatDao(...)");
        this.stressStatDao = folVarV0;
    }

    private final long a0() {
        return RangesKt.coerceAtLeast(this.stressStatDao.c(this.b), getEarliestVersion());
    }

    private final zol b0() {
        Object objB = k3h.b(zol.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (zol) objB;
    }

    private final List<DBStressDataStat> c0(int startDate) {
        wm4.a("SyncStressDataStat", "getUploadData ssoid: " + this.b);
        List<DBStressDataStat> listF = this.stressStatDao.f(startDate, h55.i(System.currentTimeMillis()), 5000, 0, this.b);
        Intrinsics.checkNotNullExpressionValue(listF, "queryNoSyncData(...)");
        return listF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0(List<? extends DBStressDataStat> list, PushSportHealthDataRspBodyNew body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBStressDataStat dBStressDataStat : list) {
            concurrentHashMap.put(Integer.valueOf(dBStressDataStat.getDate()), dBStressDataStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBStressDataStat.getDate()));
            if (dBStressDataStat.getDate() > date) {
                date = dBStressDataStat.getDate();
            }
        }
        List<DBStressDataStat> listH = this.stressStatDao.h(CollectionsKt.distinct(copyOnWriteArrayList), this.b);
        for (DBStressDataStat dBStressDataStat2 : listH) {
            if (dBStressDataStat2.getDate() == date) {
                Intrinsics.checkNotNull(dBStressDataStat2);
                if (j0(dBStressDataStat2, (DBStressDataStat) concurrentHashMap.get(Integer.valueOf(dBStressDataStat2.getDate())))) {
                    dBStressDataStat2.setSyncStatus(1);
                    dBStressDataStat2.setUpdated(0);
                }
            }
            dBStressDataStat2.setModifiedTimestamp(body.getModifiedTimestamp());
        }
        this.stressStatDao.b(listH);
    }

    public static final ocd e0(egm egmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarE = egmVar.b0().e(egmVar.getVirtualSsoid(), egmVar.getEncryptedFriendSsoid(), it);
        Intrinsics.checkNotNullExpressionValue(ocdVarE, "queryStressStatVersion(...)");
        return ocdVarE;
    }

    public static final ocd f0(egm egmVar, long j, long j2) {
        ocd<DBBaseResponse<ResponseVersionsData<DBStressDataStat>>> ocdVarG = egmVar.b0().g(egmVar.getVirtualSsoid(), egmVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
        Intrinsics.checkNotNullExpressionValue(ocdVarG, "queryStressStatDatas(...)");
        return ocdVarG;
    }

    public static final Unit g0(egm egmVar, ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        egmVar.k0(it.getDataList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((DBStressDataStat) it2.next()).getModifiedTimestamp()));
        }
        return arrayList;
    }

    private final void i0(List<? extends DBStressDataStat> list) {
        wm4.c("SyncStressDataStat", "pushData start!");
        b0().d(list).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final void k0(List<? extends DBStressDataStat> body) {
        wm4.a("SyncStressDataStat", "saveDownloadData enter");
        if (l80.b(body)) {
            wm4.d("SyncStressDataStat", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncStressDataStat", "saveDownloadData list: " + body);
        for (DBStressDataStat dBStressDataStat : body) {
            dBStressDataStat.setSyncStatus(1);
            dBStressDataStat.setSsoid(this.b);
        }
        if (Intrinsics.areEqual(qm.a.b(), this.b)) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            if (!StringsKt.startsWith$default(ssoid, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                uck.b(1018).a(new ArrayList(body), false);
                return;
            }
        }
        this.stressStatDao.a(body);
        wm4.c("SyncStressDataStat", "saveDownloadData friend data");
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.agm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return egm.e0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.bgm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return egm.f0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.cgm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return egm.g0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.dgm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return egm.h0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final boolean j0(DBStressDataStat oldData, DBStressDataStat newData) {
        return newData != null && oldData.getMaxStress() == newData.getMaxStress() && oldData.getMinStress() == newData.getMinStress() && oldData.getAverageStress() == newData.getAverageStress() && oldData.getMaxStressTimestamp() == newData.getMaxStressTimestamp() && oldData.getRelaxStressTotalTime() == newData.getRelaxStressTotalTime() && oldData.getNormalStressTotalTime() == newData.getNormalStressTotalTime() && oldData.getMiddleStressTotalTime() == newData.getMiddleStressTotalTime() && oldData.getHighStressTotalTime() == newData.getHighStressTotalTime() && Intrinsics.areEqual(oldData.getMetadata(), newData.getMetadata());
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "STRESS_STAT";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncStressDataStat", "pushData() enter!");
        int i2 = 20200101;
        do {
            List<DBStressDataStat> listC0 = c0(i2);
            if (listC0.isEmpty()) {
                wm4.c("SyncStressDataStat", "have not stat data to upload");
                i = 0;
            } else {
                for (List<? extends DBStressDataStat> list : v(listC0, 300)) {
                    Intrinsics.checkNotNull(list);
                    i0(list);
                }
                int size = listC0.size();
                int date = listC0.get(size - 1).getDate();
                wm4.c("SyncStressDataStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
