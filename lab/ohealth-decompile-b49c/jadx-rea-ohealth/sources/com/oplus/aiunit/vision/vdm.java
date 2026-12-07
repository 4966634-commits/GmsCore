package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaModel;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.snore.SnoreOsaModelPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\r0\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\n2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u001f\u0010\u001e\u001a\u00020\n2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!J+\u0010#\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00020\u00022\u0006\u0010\u001d\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010(J\u001f\u0010,\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J%\u00103\u001a\u00020\n2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u00102\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/oplus/aiunit/vision/vdm;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/snore/SnoreOsaModelPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreOsaModel;", "list", "", "j0", "(Ljava/util/List;)V", "", "pojoList", "o0", "(Ljava/util/List;Ljava/util/List;)V", "", "minStartTime", "Lcom/heytap/databaseengineservice/sync/responsebean/snore/SnoreOsaModelPOJO$OsaModelListBean;", "a0", "(Ljava/util/List;J)Ljava/util/List;", "dbDataDetails", "Ljava/util/HashMap;", "", "c0", "(Ljava/util/List;)Ljava/util/HashMap;", "result", "n0", TtmlNode.TAG_BODY, "l0", "startTimestamp", "k0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "e0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/yoj;", "d0", "()Lcom/oplus/aiunit/vision/yoj;", "dbDataList", "data", "m0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/snore/SnoreOsaModelPOJO;)V", "Lcom/oplus/aiunit/vision/ooj;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/ooj;", "mDao", "b0", "()J", "localMaxVersion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSnoreOsaModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSnoreOsaModel.kt\ncom/heytap/databaseengineservice/sync/syncdata/snore/SyncSnoreOsaModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,294:1\n739#2,9:295\n37#3:304\n36#3,3:305\n*S KotlinDebug\n*F\n+ 1 SyncSnoreOsaModel.kt\ncom/heytap/databaseengineservice/sync/syncdata/snore/SyncSnoreOsaModel\n*L\n92#1:295,9\n93#1:304\n93#1:305,3\n*E\n"})
/* loaded from: classes8.dex */
public final class vdm extends w2m<List<? extends SnoreOsaModelPOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final ooj mDao;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/vdm$b", "Lcom/oplus/aiunit/vision/um4;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/snore/SnoreOsaModelPOJO;", "result", "", "e", "(Ljava/util/List;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<List<? extends SnoreOsaModelPOJO>> {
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
            wm4.b("SyncSnoreOsaModel", "pullDataByTime onFailure:" + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<SnoreOsaModelPOJO> result) {
            wm4.c("SyncSnoreOsaModel", "pullDataByTime success!");
            vdm.this.n0(result);
            vdm.this.l0(result);
            vdm.this.c.a(this.j, this.k);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/vdm$c", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<List<DBSnoreOsaModel>> j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends List<DBSnoreOsaModel>> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSnoreOsaModel", "pushData onFailure:" + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSnoreOsaModel", "pushData success:" + result.getModifiedTime());
            vdm.this.e0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vdm(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        ooj oojVarK0 = this.d.K0();
        Intrinsics.checkNotNullExpressionValue(oojVarK0, "snoreOsaModelDao(...)");
        this.mDao = oojVarK0;
    }

    private final List<SnoreOsaModelPOJO.OsaModelListBean> a0(List<DBSnoreOsaModel> list, long minStartTime) {
        ArrayList arrayList = new ArrayList();
        for (DBSnoreOsaModel dBSnoreOsaModel : list) {
            SnoreOsaModelPOJO.OsaModelListBean osaModelListBean = new SnoreOsaModelPOJO.OsaModelListBean();
            osaModelListBean.setStartTimeOffset((int) (dBSnoreOsaModel.getDataCreatedTimestamp() - minStartTime));
            osaModelListBean.setTotalSignalLen(dBSnoreOsaModel.getTotalSignalLen());
            osaModelListBean.setCurFrameSnoreNum(dBSnoreOsaModel.getCurFrameSnoreNum());
            osaModelListBean.setLastFrameSnoreNum(dBSnoreOsaModel.getLastFrameSnoreNum());
            osaModelListBean.setFeatures(nk8.c(dBSnoreOsaModel.getFeatures()));
            List<Double> features = osaModelListBean.getFeatures();
            if (features != null && !features.isEmpty()) {
                arrayList.add(osaModelListBean);
            }
        }
        wm4.c("SyncSnoreOsaModel", "buildDataList:" + arrayList);
        return arrayList;
    }

    private final long b0() {
        ooj oojVar = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return i(oojVar.h(ssoid, w(), System.currentTimeMillis()));
    }

    private final HashMap<String, List<DBSnoreOsaModel>> c0(List<DBSnoreOsaModel> dbDataDetails) {
        HashMap<String, List<DBSnoreOsaModel>> map = new HashMap<>();
        if (!dbDataDetails.isEmpty()) {
            for (DBSnoreOsaModel dBSnoreOsaModel : dbDataDetails) {
                List<DBSnoreOsaModel> list = map.get(dBSnoreOsaModel.getDataClient() + "_" + h55.i(dBSnoreOsaModel.getDataCreatedTimestamp()) + "_" + dBSnoreOsaModel.getRecordStartTimestamp());
                if (list != null) {
                    list.add(dBSnoreOsaModel);
                } else {
                    map.put(dBSnoreOsaModel.getDataClient() + "_" + h55.i(dBSnoreOsaModel.getDataCreatedTimestamp()) + "_" + dBSnoreOsaModel.getRecordStartTimestamp(), new ArrayList(CollectionsKt.listOf(dBSnoreOsaModel)));
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0(List<? extends List<DBSnoreOsaModel>> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBSnoreOsaModel>> it = list.iterator();
        while (it.hasNext()) {
            for (DBSnoreOsaModel dBSnoreOsaModel : it.next()) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                dBSnoreOsaModel.setSsoid(ssoid);
                dBSnoreOsaModel.setSyncStatus(1);
                dBSnoreOsaModel.setModifiedTimestamp(body.getModifiedTime());
                dBSnoreOsaModel.setUpdated(0);
                arrayList.add(dBSnoreOsaModel);
            }
        }
        this.mDao.b(arrayList);
    }

    public static final ocd f0(vdm vdmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return vdmVar.d0().a(it);
    }

    public static final ocd g0(vdm vdmVar, long j, long j2) {
        return vdmVar.d0().c(new PullHealthDataVersionParams(j));
    }

    public static final Unit h0(vdm vdmVar, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        vdmVar.l0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((SnoreOsaModelPOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void j0(List<? extends List<DBSnoreOsaModel>> list) {
        wm4.c("SyncSnoreOsaModel", "pushData start!");
        wm4.a("SyncSnoreOsaModel", "pushData resReq:" + list);
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBSnoreOsaModel>> it = list.iterator();
        while (it.hasNext()) {
            o0(arrayList, it.next());
        }
        ocd<DBBaseResponse<PushSportHealthDataRspBody>> ocdVarH = d0().h(arrayList);
        Objects.requireNonNull(ocdVarH);
        ocdVarH.D0(s2m.INSTANCE.a()).subscribe(new c(list));
    }

    private final List<DBSnoreOsaModel> k0(long startTimestamp) {
        ooj oojVar = this.mDao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSnoreOsaModel> listE = oojVar.e(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncSnoreOsaModel", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(List<SnoreOsaModelPOJO> body) {
        List<SnoreOsaModelPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncSnoreOsaModel", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSnoreOsaModel", "saveDownloadData list:" + body);
        ArrayList arrayList = new ArrayList();
        Iterator<SnoreOsaModelPOJO> it = body.iterator();
        while (it.hasNext()) {
            m0(arrayList, it.next());
        }
        this.mDao.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(List<SnoreOsaModelPOJO> result) {
        List<SnoreOsaModelPOJO> list = result;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<SnoreOsaModelPOJO> it = result.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    private final void o0(List<SnoreOsaModelPOJO> pojoList, List<DBSnoreOsaModel> list) {
        if (list.isEmpty()) {
            wm4.d("SyncSnoreOsaModel", "setPOJO list is empty");
            return;
        }
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        for (DBSnoreOsaModel dBSnoreOsaModel : list) {
            dataCreatedTimestamp = RangesKt.coerceAtMost(dBSnoreOsaModel.getDataCreatedTimestamp(), dataCreatedTimestamp);
            dataCreatedTimestamp2 = RangesKt.coerceAtLeast(dBSnoreOsaModel.getDataCreatedTimestamp(), dataCreatedTimestamp2);
        }
        SnoreOsaModelPOJO snoreOsaModelPOJO = new SnoreOsaModelPOJO();
        snoreOsaModelPOJO.setDataClient(list.get(0).getDataClient());
        snoreOsaModelPOJO.setStartTimestamp(dataCreatedTimestamp);
        snoreOsaModelPOJO.setEndTimestamp(dataCreatedTimestamp2);
        snoreOsaModelPOJO.setRecordStartTimestamp(list.get(0).getRecordStartTimestamp());
        snoreOsaModelPOJO.setRecordEndTimestamp(list.get(0).getRecordEndTimestamp());
        snoreOsaModelPOJO.setModelDataList(a0(list, dataCreatedTimestamp));
        if (l80.b(snoreOsaModelPOJO.getModelDataList())) {
            return;
        }
        pojoList.add(snoreOsaModelPOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, b0(), new Function1() { // from class: com.oplus.aiunit.vision.rdm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vdm.f0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.sdm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return vdm.g0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.tdm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vdm.h0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.udm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vdm.i0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        ocd<DBBaseResponse<List<SnoreOsaModelPOJO>>> ocdVarD = d0().d(new PullSportHealthDataTimeParams(startTime, endTime));
        Objects.requireNonNull(ocdVarD);
        ocdVarD.subscribe(new b(startTime, endTime));
    }

    public final yoj d0() {
        Object objB = k3h.b(yoj.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (yoj) objB;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SNORE_OSA_MODEL";
    }

    public final void m0(List<DBSnoreOsaModel> dbDataList, SnoreOsaModelPOJO data) {
        List<SnoreOsaModelPOJO.OsaModelListBean> modelDataList = data.getModelDataList();
        if (modelDataList == null || modelDataList.isEmpty()) {
            wm4.d("SyncSnoreOsaModel", "saveResult data list is empty");
            return;
        }
        String dataClient = data.getDataClient();
        long startTimestamp = data.getStartTimestamp();
        long recordStartTimestamp = data.getRecordStartTimestamp();
        long recordEndTimestamp = data.getRecordEndTimestamp();
        long modifiedTimestamp = data.getModifiedTimestamp();
        List<SnoreOsaModelPOJO.OsaModelListBean> modelDataList2 = data.getModelDataList();
        Intrinsics.checkNotNull(modelDataList2);
        for (SnoreOsaModelPOJO.OsaModelListBean osaModelListBean : modelDataList2) {
            DBSnoreOsaModel dBSnoreOsaModel = new DBSnoreOsaModel();
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            dBSnoreOsaModel.setSsoid(ssoid);
            dBSnoreOsaModel.setDataClient(dataClient == null ? "" : dataClient);
            dBSnoreOsaModel.setDataCreatedTimestamp(osaModelListBean.getStartTimeOffset() + startTimestamp);
            dBSnoreOsaModel.setRecordStartTimestamp(recordStartTimestamp);
            dBSnoreOsaModel.setRecordEndTimestamp(recordEndTimestamp);
            dBSnoreOsaModel.setTotalSignalLen(osaModelListBean.getTotalSignalLen());
            dBSnoreOsaModel.setCurFrameSnoreNum(osaModelListBean.getCurFrameSnoreNum());
            dBSnoreOsaModel.setLastFrameSnoreNum(osaModelListBean.getLastFrameSnoreNum());
            dBSnoreOsaModel.setFeatures(nk8.g(osaModelListBean.getFeatures()));
            dBSnoreOsaModel.setSyncStatus(1);
            dBSnoreOsaModel.setModifiedTimestamp(modifiedTimestamp);
            dBSnoreOsaModel.setDisplay(1);
            dBSnoreOsaModel.setUpdated(0);
            dbDataList.add(dBSnoreOsaModel);
        }
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        List listEmptyList;
        wm4.c("SyncSnoreOsaModel", "pushData() enter!");
        long dataCreatedTimestamp = 1640966400000L;
        do {
            List<DBSnoreOsaModel> listK0 = k0(dataCreatedTimestamp);
            size = 0;
            if (listK0.isEmpty()) {
                wm4.c("SyncSnoreOsaModel", "have not detail data to upload");
            } else {
                HashMap<String, List<DBSnoreOsaModel>> mapC0 = c0(listK0);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBSnoreOsaModel>> entry : mapC0.entrySet()) {
                    String key = entry.getKey();
                    List<DBSnoreOsaModel> value = entry.getValue();
                    int size2 = mapC0.size();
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
                    wm4.c("SyncSnoreOsaModel", "pushData realCalculateData size need push days is:" + size2 + ", current date is:" + ((String[]) listEmptyList.toArray(new String[0]))[1]);
                    List listV = v(value, 300);
                    Intrinsics.checkNotNull(listV);
                    arrayList.addAll(listV);
                }
                int size3 = arrayList.size();
                while (size < size3) {
                    int i = size + 50;
                    j0(arrayList.subList(size, RangesKt.coerceAtMost(i, size3)));
                    size = i;
                }
                size = listK0.size();
                dataCreatedTimestamp = listK0.get(size - 1).getDataCreatedTimestamp();
                wm4.c("SyncSnoreOsaModel", "pushData startTimestamp:" + dataCreatedTimestamp);
            }
        } while (size >= 5000);
    }
}
