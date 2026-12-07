package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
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

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 /2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0010\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010!\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020%2\u0006\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/oem;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/db/table/bloodoxygensaturation/DBBloodOxygenSaturationDataStat;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/duj;", "b0", "()Lcom/oplus/aiunit/vision/duj;", "", "list", "", "h0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "k0", "", "startDate", "i0", "(I)Ljava/util/List;", "", "c0", "(Ljava/util/List;J)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "oldData", "newData", "", "j0", "(Lcom/heytap/databaseengineservice/db/table/bloodoxygensaturation/DBBloodOxygenSaturationDataStat;Lcom/heytap/databaseengineservice/db/table/bloodoxygensaturation/DBBloodOxygenSaturationDataStat;)Z", "Lcom/oplus/aiunit/vision/os1;", "o", "Lcom/oplus/aiunit/vision/os1;", "bloodOxygenSaturationStatDao", "a0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSpo2DataStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSpo2DataStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSpo2DataStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n1869#2,2:189\n1869#2,2:191\n*S KotlinDebug\n*F\n+ 1 SyncSpo2DataStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSpo2DataStat\n*L\n158#1:189,2\n74#1:191,2\n*E\n"})
/* loaded from: classes8.dex */
public final class oem extends v2m<ResponseVersionsData<DBBloodOxygenSaturationDataStat>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final os1 bloodOxygenSaturationStatDao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/oem$b", "Lcom/oplus/aiunit/vision/um4;", "", "result", "", "e", "(J)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<Long> {
        public final /* synthetic */ List<DBBloodOxygenSaturationDataStat> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends DBBloodOxygenSaturationDataStat> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSpo2DataStat", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        public /* bridge */ /* synthetic */ void d(Long l) {
            e(l.longValue());
        }

        public void e(long result) {
            wm4.c("SyncSpo2DataStat", "pushData success! modifiedTime is " + result);
            oem.this.c0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oem(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        os1 os1VarO = this.d.o();
        Intrinsics.checkNotNullExpressionValue(os1VarO, "bloodOxygenSaturationStatDao(...)");
        this.bloodOxygenSaturationStatDao = os1VarO;
    }

    private final long a0() {
        return RangesKt.coerceAtLeast(this.bloodOxygenSaturationStatDao.c(this.b), getEarliestVersion());
    }

    private final duj b0() {
        Object objB = k3h.b(duj.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (duj) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(List<? extends DBBloodOxygenSaturationDataStat> list, long body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat : list) {
            concurrentHashMap.put(Integer.valueOf(dBBloodOxygenSaturationDataStat.getDate()), dBBloodOxygenSaturationDataStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBBloodOxygenSaturationDataStat.getDate()));
            if (dBBloodOxygenSaturationDataStat.getDate() > date) {
                date = dBBloodOxygenSaturationDataStat.getDate();
            }
        }
        List<DBBloodOxygenSaturationDataStat> listH = this.bloodOxygenSaturationStatDao.h(CollectionsKt.distinct(copyOnWriteArrayList), this.b);
        for (DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat2 : listH) {
            if (dBBloodOxygenSaturationDataStat2.getDate() == date) {
                Intrinsics.checkNotNull(dBBloodOxygenSaturationDataStat2);
                if (j0(dBBloodOxygenSaturationDataStat2, (DBBloodOxygenSaturationDataStat) concurrentHashMap.get(Integer.valueOf(dBBloodOxygenSaturationDataStat2.getDate())))) {
                    dBBloodOxygenSaturationDataStat2.setSyncStatus(1);
                    dBBloodOxygenSaturationDataStat2.setUpdated(0);
                }
            }
            dBBloodOxygenSaturationDataStat2.setModifiedTimestamp(body);
        }
        this.bloodOxygenSaturationStatDao.b(listH);
    }

    public static final ocd d0(oem oemVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarE = oemVar.b0().e(oemVar.getVirtualSsoid(), oemVar.getEncryptedFriendSsoid(), it);
        Intrinsics.checkNotNullExpressionValue(ocdVarE, "queryBloodOxygenStatVersion(...)");
        return ocdVarE;
    }

    public static final ocd e0(oem oemVar, long j, long j2) {
        ocd<DBBaseResponse<ResponseVersionsData<DBBloodOxygenSaturationDataStat>>> ocdVarB = oemVar.b0().b(oemVar.getVirtualSsoid(), oemVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
        Intrinsics.checkNotNullExpressionValue(ocdVarB, "queryBloodOxygenStatDatas(...)");
        return ocdVarB;
    }

    public static final Unit f0(oem oemVar, ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        oemVar.k0(it.getDataList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((DBBloodOxygenSaturationDataStat) it2.next()).getModifiedTimestamp()));
        }
        return arrayList;
    }

    private final void h0(List<? extends DBBloodOxygenSaturationDataStat> list) {
        wm4.c("SyncSpo2DataStat", "pushData start!");
        b0().c(list).D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBBloodOxygenSaturationDataStat> i0(int startDate) {
        List<DBBloodOxygenSaturationDataStat> listF = this.bloodOxygenSaturationStatDao.f(startDate, h55.i(System.currentTimeMillis()), 5000, 0, this.b);
        wm4.a("SyncSpo2DataStat", "getUploadData ssoid: " + this.b);
        Intrinsics.checkNotNull(listF);
        return listF;
    }

    private final void k0(List<? extends DBBloodOxygenSaturationDataStat> body) {
        wm4.a("SyncSpo2DataStat", "saveDownloadData enter");
        if (l80.b(body)) {
            wm4.d("SyncSpo2DataStat", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSpo2DataStat", "saveDownloadData list: " + body);
        for (DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat : body) {
            dBBloodOxygenSaturationDataStat.setSyncStatus(1);
            dBBloodOxygenSaturationDataStat.setSsoid(this.b);
        }
        if (Intrinsics.areEqual(qm.a.b(), this.b)) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            if (!StringsKt.startsWith$default(ssoid, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                uck.b(1015).a(new ArrayList(body), false);
                return;
            }
        }
        this.bloodOxygenSaturationStatDao.a(body);
        wm4.c("SyncSpo2DataStat", "saveDownloadData friend data");
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.kem
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oem.d0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.lem
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return oem.e0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.mem
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oem.f0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.nem
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oem.g0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final boolean j0(DBBloodOxygenSaturationDataStat oldData, DBBloodOxygenSaturationDataStat newData) {
        return newData != null && oldData.getMaxBloodOxygenSaturation() == newData.getMaxBloodOxygenSaturation() && oldData.getMinBloodOxygenSaturation() == newData.getMinBloodOxygenSaturation() && oldData.getAverageBloodOxygenSaturation() == newData.getAverageBloodOxygenSaturation() && oldData.getBloodOxygenSaturationDrop() == newData.getBloodOxygenSaturationDrop() && oldData.getLowBloodOxygenSaturationTotalTime() == newData.getLowBloodOxygenSaturationTotalTime() && oldData.getLowBloodOxygenSaturationDay() == newData.getLowBloodOxygenSaturationDay() && Intrinsics.areEqual(oldData.getMetadata(), newData.getMetadata());
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "BLOOD_OXYGEN_STAT";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSpo2DataStat", "pushData() enter!");
        int i2 = 20190101;
        do {
            List<DBBloodOxygenSaturationDataStat> listI0 = i0(i2);
            if (listI0.isEmpty()) {
                wm4.c("SyncSpo2DataStat", "have not stat data to upload");
                i = 0;
            } else {
                for (List<? extends DBBloodOxygenSaturationDataStat> list : v(listI0, 300)) {
                    Intrinsics.checkNotNull(list);
                    h0(list);
                }
                int size = listI0.size();
                int date = listI0.get(size - 1).getDate();
                wm4.c("SyncSpo2DataStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }
}
