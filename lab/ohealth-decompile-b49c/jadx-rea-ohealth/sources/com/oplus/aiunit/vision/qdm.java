package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreFeature;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.SnoreFeaturePOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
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

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 '2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\r2\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0015\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0013`\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\r2\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ-\u0010\u001a\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00022\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#J-\u0010%\u001a\u00020\r2\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00020\u00022\u0006\u0010\u0017\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010*J\u001f\u0010-\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u001cH\u0016¢\u0006\u0004\b-\u0010.J'\u00101\u001a\u00020\r2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\b\u00100\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/qdm;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/SnoreFeaturePOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/erd;", "c0", "()Lcom/oplus/aiunit/vision/erd;", "Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreFeature;", "list", "", "i0", "(Ljava/util/List;)V", "dbDataDetails", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "b0", "(Ljava/util/List;)Ljava/util/HashMap;", TtmlNode.TAG_BODY, "k0", "pojoList", "m0", "(Ljava/util/List;Ljava/util/List;)V", "", "minStartTime", "Lcom/heytap/databaseengineservice/sync/responsebean/SnoreFeaturePOJO$FeatureListBean;", "Z", "(Ljava/util/List;J)Ljava/util/List;", "startTime", "j0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "d0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "endTime", "c", "(JJ)V", "dbDataList", "data", "l0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/SnoreFeaturePOJO;)V", "Lcom/oplus/aiunit/vision/plj;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/plj;", "mDao", "a0", "()J", "localMaxVersion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSnoreFeature.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSnoreFeature.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSnoreFeature\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,290:1\n739#2,9:291\n37#3:300\n36#3,3:301\n*S KotlinDebug\n*F\n+ 1 SyncSnoreFeature.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSnoreFeature\n*L\n94#1:291,9\n95#1:300\n95#1:301,3\n*E\n"})
/* loaded from: classes8.dex */
public final class qdm extends w2m<List<? extends SnoreFeaturePOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final plj mDao;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/qdm$b", "Lcom/oplus/aiunit/vision/um4;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/SnoreFeaturePOJO;", "result", "", "e", "(Ljava/util/List;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSyncSnoreFeature.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSnoreFeature.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSnoreFeature$pullDataByTime$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1869#2,2:291\n*S KotlinDebug\n*F\n+ 1 SyncSnoreFeature.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSnoreFeature$pullDataByTime$1\n*L\n164#1:291,2\n*E\n"})
    public static final class b extends um4<List<? extends SnoreFeaturePOJO>> {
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
            wm4.b("SyncSnoreFeature", "pullDataByTime onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<SnoreFeaturePOJO> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSnoreFeature", "pullDataByTime success!");
            qdm qdmVar = qdm.this;
            long j = this.j;
            long j2 = this.k;
            for (SnoreFeaturePOJO snoreFeaturePOJO : result) {
                if (snoreFeaturePOJO != null) {
                    snoreFeaturePOJO.setModifiedTimestamp(0L);
                }
            }
            qdmVar.k0(result);
            qdmVar.c.a(j, j2);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/qdm$c", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<List<DBSnoreFeature>> j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends List<? extends DBSnoreFeature>> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSnoreFeature", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSnoreFeature", "pushData success: " + result.getModifiedTime());
            qdm.this.d0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qdm(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        plj pljVarJ0 = this.d.J0();
        Intrinsics.checkNotNullExpressionValue(pljVarJ0, "snoreFeatureDao(...)");
        this.mDao = pljVarJ0;
    }

    private final List<SnoreFeaturePOJO.FeatureListBean> Z(List<? extends DBSnoreFeature> list, long minStartTime) {
        ArrayList arrayList = new ArrayList();
        for (DBSnoreFeature dBSnoreFeature : list) {
            SnoreFeaturePOJO.FeatureListBean featureListBean = new SnoreFeaturePOJO.FeatureListBean();
            Intrinsics.checkNotNull(dBSnoreFeature);
            featureListBean.setStartTimeOffset((int) (dBSnoreFeature.getSnoreStartTimestamp() - minStartTime));
            featureListBean.setEndTimeOffset((int) (dBSnoreFeature.getSnoreEndTimestamp() - minStartTime));
            featureListBean.setSnoreFeatureList(nk8.c(dBSnoreFeature.getFeatures()));
            if (!l80.b(featureListBean.getSnoreFeatureList())) {
                arrayList.add(featureListBean);
            }
        }
        wm4.c("SyncSnoreFeature", "buildDataList:" + arrayList);
        return arrayList;
    }

    private final long a0() {
        return i(this.mDao.h(this.b, w(), System.currentTimeMillis()));
    }

    private final HashMap<String, List<DBSnoreFeature>> b0(List<? extends DBSnoreFeature> dbDataDetails) {
        HashMap<String, List<DBSnoreFeature>> map = new HashMap<>();
        if (!l80.b(dbDataDetails)) {
            for (DBSnoreFeature dBSnoreFeature : dbDataDetails) {
                List<DBSnoreFeature> list = map.get(dBSnoreFeature.getDeviceUniqueId() + "_" + h55.i(dBSnoreFeature.getSnoreStartTimestamp()) + "_" + dBSnoreFeature.getRecordStartTimestamp());
                if (list != null) {
                    list.add(dBSnoreFeature);
                } else {
                    map.put(dBSnoreFeature.getDeviceUniqueId() + "_" + h55.i(dBSnoreFeature.getSnoreStartTimestamp()) + "_" + dBSnoreFeature.getRecordStartTimestamp(), new ArrayList(CollectionsKt.listOf(dBSnoreFeature)));
                }
            }
        }
        return map;
    }

    private final erd c0() {
        Object objB = k3h.b(erd.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (erd) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(List<? extends List<? extends DBSnoreFeature>> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<? extends DBSnoreFeature>> it = list.iterator();
        while (it.hasNext()) {
            for (DBSnoreFeature dBSnoreFeature : it.next()) {
                Intrinsics.checkNotNull(dBSnoreFeature);
                dBSnoreFeature.setSsoid(this.b);
                dBSnoreFeature.setSyncStatus(1);
                dBSnoreFeature.setModifiedTimestamp(body.getModifiedTime());
                dBSnoreFeature.setUpdated(0);
                arrayList.add(dBSnoreFeature);
            }
        }
        this.mDao.b(arrayList);
    }

    public static final ocd e0(qdm qdmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarN = qdmVar.c0().n(it);
        Intrinsics.checkNotNullExpressionValue(ocdVarN, "querySnoreFeatureDetailVersionList(...)");
        return ocdVarN;
    }

    public static final ocd f0(qdm qdmVar, long j, long j2) {
        ocd<DBBaseResponse<List<SnoreFeaturePOJO>>> ocdVarK = qdmVar.c0().k(new PullHealthDataVersionParams(j));
        Intrinsics.checkNotNullExpressionValue(ocdVarK, "querySnoreFeatureDetailData(...)");
        return ocdVarK;
    }

    public static final Unit g0(qdm qdmVar, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        qdmVar.k0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((SnoreFeaturePOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void i0(List<? extends List<? extends DBSnoreFeature>> list) {
        wm4.c("SyncSnoreFeature", "pushData start!");
        wm4.a("SyncSnoreFeature", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<? extends DBSnoreFeature>> it = list.iterator();
        while (it.hasNext()) {
            m0(arrayList, it.next());
        }
        ocd<DBBaseResponse<PushSportHealthDataRspBody>> ocdVarO = c0().o(arrayList);
        Objects.requireNonNull(ocdVarO);
        ocdVarO.D0(s2m.INSTANCE.a()).subscribe(new c(list));
    }

    private final List<DBSnoreFeature> j0(long startTime) {
        List<DBSnoreFeature> listE = this.mDao.e(startTime, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncSnoreFeature", "getUploadData ssoid: " + this.b);
        Intrinsics.checkNotNull(listE);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0(List<SnoreFeaturePOJO> body) {
        if (l80.b(body)) {
            wm4.d("SyncSnoreFeature", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSnoreFeature", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(body);
        Iterator<SnoreFeaturePOJO> it = body.iterator();
        while (it.hasNext()) {
            l0(arrayList, it.next());
        }
        new zlj().d(arrayList);
    }

    private final void m0(List<SnoreFeaturePOJO> pojoList, List<? extends DBSnoreFeature> list) {
        if (l80.b(list)) {
            wm4.d("SyncSnoreFeature", "setPOJO list is empty");
            return;
        }
        DBSnoreFeature dBSnoreFeature = list.get(0);
        Intrinsics.checkNotNull(dBSnoreFeature);
        long snoreStartTimestamp = dBSnoreFeature.getSnoreStartTimestamp();
        DBSnoreFeature dBSnoreFeature2 = list.get(0);
        Intrinsics.checkNotNull(dBSnoreFeature2);
        long snoreEndTimestamp = dBSnoreFeature2.getSnoreEndTimestamp();
        for (DBSnoreFeature dBSnoreFeature3 : list) {
            Intrinsics.checkNotNull(dBSnoreFeature3);
            snoreStartTimestamp = RangesKt.coerceAtMost(dBSnoreFeature3.getSnoreStartTimestamp(), snoreStartTimestamp);
            snoreEndTimestamp = RangesKt.coerceAtLeast(dBSnoreFeature3.getSnoreEndTimestamp(), snoreEndTimestamp);
        }
        SnoreFeaturePOJO snoreFeaturePOJO = new SnoreFeaturePOJO();
        DBSnoreFeature dBSnoreFeature4 = list.get(0);
        Intrinsics.checkNotNull(dBSnoreFeature4);
        snoreFeaturePOJO.setClientId(dBSnoreFeature4.getDeviceUniqueId());
        snoreFeaturePOJO.setStartTimestamp(snoreStartTimestamp);
        snoreFeaturePOJO.setEndTimestamp(snoreEndTimestamp);
        DBSnoreFeature dBSnoreFeature5 = list.get(0);
        Intrinsics.checkNotNull(dBSnoreFeature5);
        Long recordStartTimestamp = dBSnoreFeature5.getRecordStartTimestamp();
        Intrinsics.checkNotNullExpressionValue(recordStartTimestamp, "getRecordStartTimestamp(...)");
        snoreFeaturePOJO.setRecordStartTimestamp(recordStartTimestamp.longValue());
        DBSnoreFeature dBSnoreFeature6 = list.get(0);
        Intrinsics.checkNotNull(dBSnoreFeature6);
        Long recordEndTimestamp = dBSnoreFeature6.getRecordEndTimestamp();
        Intrinsics.checkNotNullExpressionValue(recordEndTimestamp, "getRecordEndTimestamp(...)");
        snoreFeaturePOJO.setRecordEndTimestamp(recordEndTimestamp.longValue());
        snoreFeaturePOJO.setFeatureDataList(Z(list, snoreStartTimestamp));
        pojoList.add(snoreFeaturePOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.mdm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qdm.e0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ndm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return qdm.f0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.odm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qdm.g0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.pdm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qdm.h0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        ocd<DBBaseResponse<List<SnoreFeaturePOJO>>> ocdVarJ = c0().j(new PullSportHealthDataTimeParams(startTime, endTime));
        Objects.requireNonNull(ocdVarJ);
        ocdVarJ.subscribe(new b(startTime, endTime));
    }

    public final void l0(List<DBSnoreFeature> dbDataList, SnoreFeaturePOJO data) {
        Intrinsics.checkNotNull(data);
        if (l80.b(data.getFeatureDataList())) {
            wm4.d("SyncSnoreFeature", "saveResult data list is empty");
            return;
        }
        String deviceId = data.getDeviceId();
        String deviceId2 = data.getDeviceId();
        long startTimestamp = data.getStartTimestamp();
        long modifiedTimestamp = data.getModifiedTimestamp();
        long recordStartTimestamp = data.getRecordStartTimestamp();
        long recordEndTimestamp = data.getRecordEndTimestamp();
        List<SnoreFeaturePOJO.FeatureListBean> featureDataList = data.getFeatureDataList();
        Intrinsics.checkNotNull(featureDataList);
        for (SnoreFeaturePOJO.FeatureListBean featureListBean : featureDataList) {
            DBSnoreFeature dBSnoreFeature = new DBSnoreFeature();
            dBSnoreFeature.setSsoid(this.b);
            dBSnoreFeature.setDeviceUniqueId(deviceId);
            dBSnoreFeature.setClientId(deviceId2);
            Intrinsics.checkNotNull(featureListBean);
            dBSnoreFeature.setSnoreStartTimestamp(featureListBean.getStartTimeOffset() + startTimestamp);
            dBSnoreFeature.setSnoreEndTimestamp(featureListBean.getEndTimeOffset() + startTimestamp);
            dBSnoreFeature.setRecordStartTimestamp(Long.valueOf(recordStartTimestamp));
            dBSnoreFeature.setRecordEndTimestamp(Long.valueOf(recordEndTimestamp));
            dBSnoreFeature.setFeatures(nk8.g(featureListBean.getSnoreFeatureList()));
            dBSnoreFeature.setDisplay(1);
            dBSnoreFeature.setSyncStatus(1);
            dBSnoreFeature.setModifiedTimestamp(modifiedTimestamp);
            dbDataList.add(dBSnoreFeature);
        }
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SNORE_FEATURE";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        List listEmptyList;
        wm4.c("SyncSnoreFeature", "pushData() enter!");
        long snoreStartTimestamp = 0;
        do {
            List<DBSnoreFeature> listJ0 = j0(snoreStartTimestamp);
            size = 0;
            if (listJ0.isEmpty()) {
                wm4.c("SyncSnoreFeature", "have not detail data to upload");
            } else {
                HashMap<String, List<DBSnoreFeature>> mapB0 = b0(listJ0);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBSnoreFeature>> entry : mapB0.entrySet()) {
                    String key = entry.getKey();
                    List<DBSnoreFeature> value = entry.getValue();
                    int size2 = mapB0.size();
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
                    wm4.c("SyncSnoreFeature", "pushData realCalculateData size need push days is:" + size2 + ", current date is:" + ((String[]) listEmptyList.toArray(new String[0]))[1]);
                    List listV = v(value, 300);
                    Intrinsics.checkNotNull(listV);
                    arrayList.addAll(listV);
                }
                int size3 = arrayList.size();
                while (size < size3) {
                    int i = size + 50;
                    i0(arrayList.subList(size, RangesKt.coerceAtMost(i, size3)));
                    size = i;
                }
                size = listJ0.size();
                snoreStartTimestamp = listJ0.get(size - 1).getSnoreStartTimestamp();
                wm4.c("SyncSnoreFeature", "pushData startTimestamp:" + snoreStartTimestamp);
            }
        } while (size >= 5000);
    }
}
