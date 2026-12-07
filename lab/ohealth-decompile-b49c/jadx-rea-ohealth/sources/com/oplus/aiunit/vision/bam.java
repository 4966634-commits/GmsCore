package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.physicalmental.PhysicalMentalPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 =2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\bH\u0002¢\u0006\u0004\b\f\u0010\rJE\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00020\u000fj\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0002`\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u001f\u0010\u0017\u001a\u00020\u000b2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ+\u0010\u0019\u001a\u00020\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010 \u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b2\u0006\u0010\u0016\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010)J\u001f\u0010-\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001bH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J%\u00104\u001a\u00020\u000b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u00103\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010<\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/bam;", "Lcom/oplus/aiunit/vision/t2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/physicalmental/PhysicalMentalPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStatus;", "list", "", "p0", "(Ljava/util/List;)V", "dbDataDetails", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "i0", "(Ljava/util/List;)Ljava/util/HashMap;", "result", "t0", TtmlNode.TAG_BODY, "r0", "pojoList", "u0", "(Ljava/util/List;Ljava/util/List;)V", "", "minStartTime", "Lcom/heytap/databaseengineservice/sync/responsebean/physicalmental/PhysicalMentalPOJO$DataListBean;", "g0", "(Ljava/util/List;J)Ljava/util/List;", "startTimestamp", "q0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "k0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/nle;", "j0", "()Lcom/oplus/aiunit/vision/nle;", "dbDataList", "data", "s0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/physicalmental/PhysicalMentalPOJO;)V", "Lcom/oplus/aiunit/vision/wke;", "o", "Lcom/oplus/aiunit/vision/wke;", "mDao", "h0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncPhysicalMental.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncPhysicalMental.kt\ncom/heytap/databaseengineservice/sync/syncdata/physicalment/SyncPhysicalMental\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,312:1\n739#2,9:313\n37#3:322\n36#3,3:323\n*S KotlinDebug\n*F\n+ 1 SyncPhysicalMental.kt\ncom/heytap/databaseengineservice/sync/syncdata/physicalment/SyncPhysicalMental\n*L\n97#1:313,9\n98#1:322\n98#1:323,3\n*E\n"})
/* loaded from: classes8.dex */
public final class bam extends t2m<List<PhysicalMentalPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final wke mDao;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/bam$b", "Lcom/oplus/aiunit/vision/um4;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/physicalmental/PhysicalMentalPOJO;", "result", "", "e", "(Ljava/util/List;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<List<? extends PhysicalMentalPOJO>> {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public b(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncPhysicalMental", "pullDataByTime onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<PhysicalMentalPOJO> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncPhysicalMental", "pullDataByTime success!");
            bam.this.t0(result);
            bam.this.r0(result);
            bam.this.c.a(this.j, this.k);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/bam$c", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<List<DBPhysicalMentalStatus>> j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends List<DBPhysicalMentalStatus>> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncPhysicalMental", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncPhysicalMental", "pushData success: " + result.getModifiedTime());
            bam.this.k0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bam(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        wke wkeVarM0 = this.d.m0();
        Intrinsics.checkNotNullExpressionValue(wkeVarM0, "physicalMentalDao(...)");
        this.mDao = wkeVarM0;
    }

    private final List<PhysicalMentalPOJO.DataListBean> g0(List<DBPhysicalMentalStatus> list, long minStartTime) {
        ArrayList arrayList = new ArrayList();
        for (DBPhysicalMentalStatus dBPhysicalMentalStatus : list) {
            PhysicalMentalPOJO.DataListBean dataListBean = new PhysicalMentalPOJO.DataListBean();
            dataListBean.setStartTimeOffset((int) (dBPhysicalMentalStatus.getStartTimestamp() - minStartTime));
            dataListBean.setType(dBPhysicalMentalStatus.getType());
            dataListBean.setHrv(dBPhysicalMentalStatus.getValue());
            if (!cgl.M(Integer.valueOf(dBPhysicalMentalStatus.getStress()))) {
                dataListBean.setStress(Integer.valueOf(dBPhysicalMentalStatus.getStress()));
            }
            int stressState = dBPhysicalMentalStatus.getStressState();
            if (1 <= stressState && stressState < 5) {
                dataListBean.setStressState(Integer.valueOf(dBPhysicalMentalStatus.getStressState()));
            }
            dataListBean.setDisplay(dBPhysicalMentalStatus.getDisplay());
            arrayList.add(dataListBean);
        }
        wm4.c("SyncPhysicalMental", "buildDataList:" + arrayList);
        return arrayList;
    }

    private final long h0() {
        wke wkeVar = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(i(wkeVar.h(ssoid, w(), System.currentTimeMillis())), getEarliestVersion());
    }

    private final HashMap<String, List<DBPhysicalMentalStatus>> i0(List<DBPhysicalMentalStatus> dbDataDetails) {
        HashMap<String, List<DBPhysicalMentalStatus>> map = new HashMap<>();
        for (DBPhysicalMentalStatus dBPhysicalMentalStatus : dbDataDetails) {
            List<DBPhysicalMentalStatus> list = map.get(dBPhysicalMentalStatus.getDataClient() + "_" + h55.i(dBPhysicalMentalStatus.getStartTimestamp()));
            if (list == null || list.isEmpty()) {
                map.put(dBPhysicalMentalStatus.getDataClient() + "_" + h55.i(dBPhysicalMentalStatus.getStartTimestamp()), CollectionsKt.mutableListOf(dBPhysicalMentalStatus));
            } else {
                List<DBPhysicalMentalStatus> list2 = map.get(dBPhysicalMentalStatus.getDataClient() + "_" + h55.i(dBPhysicalMentalStatus.getStartTimestamp()));
                if (list2 != null) {
                    list2.add(dBPhysicalMentalStatus);
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0(List<? extends List<DBPhysicalMentalStatus>> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBPhysicalMentalStatus>> it = list.iterator();
        while (it.hasNext()) {
            for (DBPhysicalMentalStatus dBPhysicalMentalStatus : it.next()) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                dBPhysicalMentalStatus.setSsoid(ssoid);
                dBPhysicalMentalStatus.setSyncStatus(1);
                dBPhysicalMentalStatus.setModifiedTimestamp(body.getModifiedTime());
                arrayList.add(dBPhysicalMentalStatus);
            }
        }
        this.mDao.b(arrayList);
    }

    public static final ocd l0(bam bamVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return bamVar.j0().a(bamVar.getVirtualSsoid(), bamVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd m0(bam bamVar, long j, long j2) {
        return bamVar.j0().e(bamVar.getVirtualSsoid(), bamVar.getEncryptedFriendSsoid(), new PullHealthDataVersionParams(j));
    }

    public static final Unit n0(bam bamVar, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        bamVar.r0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((PhysicalMentalPOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void p0(List<? extends List<DBPhysicalMentalStatus>> list) {
        wm4.c("SyncPhysicalMental", "pushData start!");
        wm4.a("SyncPhysicalMental", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBPhysicalMentalStatus>> it = list.iterator();
        while (it.hasNext()) {
            u0(arrayList, it.next());
        }
        j0().b(arrayList).D0(s2m.INSTANCE.a()).subscribe(new c(list));
    }

    private final List<DBPhysicalMentalStatus> q0(long startTimestamp) {
        wke wkeVar = this.mDao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBPhysicalMentalStatus> listE = wkeVar.e(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncPhysicalMental", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(List<PhysicalMentalPOJO> body) {
        List<PhysicalMentalPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncPhysicalMental", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncPhysicalMental", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        Iterator<PhysicalMentalPOJO> it = body.iterator();
        while (it.hasNext()) {
            s0(arrayList, it.next());
        }
        if (Intrinsics.areEqual(qm.a.b(), this.b)) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            if (!StringsKt.startsWith$default(ssoid, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                new mle().d(arrayList);
                vw9 vw9VarB = uck.b(1073);
                Intrinsics.checkNotNull(vw9VarB, "null cannot be cast to non-null type com.heytap.databaseengineservice.store.stat.StatPhysicalMental");
                ((n5l) vw9VarB).a(arrayList, false);
                return;
            }
        }
        this.mDao.a(arrayList);
        wm4.c("SyncPhysicalMental", "saveDownloadData friend data");
        if (arrayList.isEmpty() || h55.r(arrayList.get(0).getStartTimestamp()) != h55.r(System.currentTimeMillis())) {
            return;
        }
        z12.f(this.a, 23, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t0(List<PhysicalMentalPOJO> result) {
        Iterator<PhysicalMentalPOJO> it = result.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    private final void u0(List<PhysicalMentalPOJO> pojoList, List<DBPhysicalMentalStatus> list) {
        if (list.isEmpty()) {
            wm4.d("SyncPhysicalMental", "setPOJO list is empty");
            return;
        }
        long startTimestamp = list.get(0).getStartTimestamp();
        long startTimestamp2 = list.get(0).getStartTimestamp();
        for (DBPhysicalMentalStatus dBPhysicalMentalStatus : list) {
            startTimestamp = RangesKt.coerceAtMost(dBPhysicalMentalStatus.getStartTimestamp(), startTimestamp);
            startTimestamp2 = RangesKt.coerceAtLeast(dBPhysicalMentalStatus.getStartTimestamp(), startTimestamp2);
        }
        PhysicalMentalPOJO physicalMentalPOJO = new PhysicalMentalPOJO();
        physicalMentalPOJO.setDataClient(list.get(0).getDeviceUniqueId());
        physicalMentalPOJO.setClientModel(list.get(0).getClientModel());
        physicalMentalPOJO.setStartTimestamp(startTimestamp);
        physicalMentalPOJO.setEndTimestamp(startTimestamp2);
        physicalMentalPOJO.setDataList(g0(list, startTimestamp));
        pojoList.add(physicalMentalPOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, h0(), new Function1() { // from class: com.oplus.aiunit.vision.x9m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bam.l0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.y9m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return bam.m0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.z9m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bam.n0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.aam
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bam.o0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        if (W(startTime)) {
            wm4.c("SyncPhysicalMental", "pullDataByTime family start time is less!");
        } else {
            j0().c(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullSportHealthDataTimeParams(startTime, endTime)).subscribe(new b(startTime, endTime));
        }
    }

    public final nle j0() {
        Object objB = k3h.b(nle.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (nle) objB;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "PHYSICAL_MENTAL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        List listEmptyList;
        wm4.c("SyncPhysicalMental", "pushData() enter!");
        long startTimestamp = 0;
        do {
            List<DBPhysicalMentalStatus> listQ0 = q0(startTimestamp);
            size = 0;
            if (listQ0.isEmpty()) {
                wm4.c("SyncPhysicalMental", "have not detail data to upload");
            } else {
                HashMap<String, List<DBPhysicalMentalStatus>> mapI0 = i0(listQ0);
                wm4.c("SyncPhysicalMental", "pushData() realCalculateData size:" + mapI0.size());
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBPhysicalMentalStatus>> entry : mapI0.entrySet()) {
                    String key = entry.getKey();
                    List<DBPhysicalMentalStatus> value = entry.getValue();
                    int size2 = mapI0.size();
                    List<String> listSplit = new Regex("_").split(key, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                        while (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() != 0) {
                                listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    wm4.c("SyncPhysicalMental", "pushData realCalculateData size need push days is:" + size2 + ", current date is:" + ((String[]) listEmptyList.toArray(new String[0]))[1]);
                    List listV = v(value, 300);
                    Intrinsics.checkNotNull(listV);
                    arrayList.addAll(listV);
                }
                int size3 = arrayList.size();
                while (size < size3) {
                    int i = size + 50;
                    p0(arrayList.subList(size, RangesKt.coerceAtMost(i, size3)));
                    size = i;
                }
                size = listQ0.size();
                startTimestamp = listQ0.get(size - 1).getStartTimestamp();
                wm4.c("SyncPhysicalMental", "pushData startTimestamp:" + startTimestamp);
            }
        } while (size >= 5000);
    }

    public final void s0(List<DBPhysicalMentalStatus> dbDataList, PhysicalMentalPOJO data) {
        List<PhysicalMentalPOJO.DataListBean> dataList = data.getDataList();
        if (dataList == null || dataList.isEmpty()) {
            wm4.d("SyncPhysicalMental", "saveResult data list is empty");
            return;
        }
        String dataClient = data.getDataClient();
        String clientModel = data.getClientModel();
        long startTimestamp = data.getStartTimestamp();
        long modifiedTimestamp = data.getModifiedTimestamp();
        List<PhysicalMentalPOJO.DataListBean> dataList2 = data.getDataList();
        Intrinsics.checkNotNull(dataList2);
        for (PhysicalMentalPOJO.DataListBean dataListBean : dataList2) {
            DBPhysicalMentalStatus dBPhysicalMentalStatus = new DBPhysicalMentalStatus(null, 0L, null, null, 0, 0, 0, 0, 0, 0, 0L, 2047, null);
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            dBPhysicalMentalStatus.setSsoid(ssoid);
            dBPhysicalMentalStatus.setDataClient(dataClient == null ? "" : dataClient);
            dBPhysicalMentalStatus.setClientModel(clientModel);
            dBPhysicalMentalStatus.setDataCreatedTimestamp(dataListBean.getStartTimeOffset() + startTimestamp);
            dBPhysicalMentalStatus.setType(dataListBean.getType());
            dBPhysicalMentalStatus.setValue(dataListBean.getHrv());
            Integer stress = dataListBean.getStress();
            int iIntValue = 0;
            dBPhysicalMentalStatus.setStress(stress != null ? stress.intValue() : 0);
            Integer stressState = dataListBean.getStressState();
            if (stressState != null) {
                iIntValue = stressState.intValue();
            }
            dBPhysicalMentalStatus.setStressState(iIntValue);
            dBPhysicalMentalStatus.setDisplay(1);
            dBPhysicalMentalStatus.setSyncStatus(1);
            dBPhysicalMentalStatus.setModifiedTimestamp(modifiedTimestamp);
            dbDataList.add(dBPhysicalMentalStatus);
        }
    }
}
