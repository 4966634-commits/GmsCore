package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.sunshine.SunshineDetailPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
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

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 82\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\bH\u0002¢\u0006\u0004\b\f\u0010\rJE\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00020\u000fj\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0002`\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u001f\u0010\u0017\u001a\u00020\u000b2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ+\u0010\u0019\u001a\u00020\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010 \u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b2\u0006\u0010\u0016\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010%J\u001f\u0010)\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u001bH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J#\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b/\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/jgm;", "Lcom/oplus/aiunit/vision/t2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineDetailPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineDetail;", "list", "", "p0", "(Ljava/util/List;)V", "dbDataDetails", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "i0", "(Ljava/util/List;)Ljava/util/HashMap;", "result", "s0", TtmlNode.TAG_BODY, "r0", "pojoList", "t0", "(Ljava/util/List;Ljava/util/List;)V", "", "startTimestamp", "q0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "k0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/tvl;", "j0", "()Lcom/oplus/aiunit/vision/tvl;", "Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineDetailPOJO$DataListBean;", "g0", "(Ljava/util/List;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/wul;", "o", "Lcom/oplus/aiunit/vision/wul;", "mDao", "h0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSunshine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSunshine.kt\ncom/heytap/databaseengineservice/sync/syncdata/sunshine/SyncSunshine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,308:1\n739#2,9:309\n1869#2:322\n1869#2,2:323\n1870#2:325\n1869#2:326\n1869#2,2:327\n1870#2:329\n37#3:318\n36#3,3:319\n*S KotlinDebug\n*F\n+ 1 SyncSunshine.kt\ncom/heytap/databaseengineservice/sync/syncdata/sunshine/SyncSunshine\n*L\n96#1:309,9\n201#1:322\n209#1:323,2\n201#1:325\n68#1:326\n69#1:327,2\n68#1:329\n97#1:318\n97#1:319,3\n*E\n"})
/* loaded from: classes8.dex */
public final class jgm extends t2m<List<SunshineDetailPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final wul mDao;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/jgm$b", "Lcom/oplus/aiunit/vision/um4;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineDetailPOJO;", "result", "", "e", "(Ljava/util/List;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<List<SunshineDetailPOJO>> {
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
            wm4.b("SyncSunshine", "pullDataByTime onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<SunshineDetailPOJO> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSunshine", "pullDataByTime success!");
            jgm.this.s0(result);
            jgm.this.r0(result);
            jgm.this.c.a(this.j, this.k);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/jgm$c", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<List<DBSunshineDetail>> j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends List<DBSunshineDetail>> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSunshine", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSunshine", "pushData success: " + result.getModifiedTime());
            jgm.this.k0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgm(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        wul wulVarW0 = this.d.W0();
        Intrinsics.checkNotNullExpressionValue(wulVarW0, "sunshineDetailDao(...)");
        this.mDao = wulVarW0;
    }

    private final long h0() {
        wul wulVar = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(i(wulVar.j(ssoid, w(), System.currentTimeMillis())), getEarliestVersion());
    }

    private final HashMap<String, List<DBSunshineDetail>> i0(List<DBSunshineDetail> dbDataDetails) {
        HashMap<String, List<DBSunshineDetail>> map = new HashMap<>();
        for (DBSunshineDetail dBSunshineDetail : dbDataDetails) {
            List<DBSunshineDetail> list = map.get(dBSunshineDetail.getDataClient() + "_" + h55.i(dBSunshineDetail.getDataCreatedTimestamp()));
            if (list == null || list.isEmpty()) {
                map.put(dBSunshineDetail.getDataClient() + "_" + h55.i(dBSunshineDetail.getDataCreatedTimestamp()), CollectionsKt.mutableListOf(dBSunshineDetail));
            } else {
                List<DBSunshineDetail> list2 = map.get(dBSunshineDetail.getDataClient() + "_" + h55.i(dBSunshineDetail.getDataCreatedTimestamp()));
                if (list2 != null) {
                    list2.add(dBSunshineDetail);
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0(List<? extends List<DBSunshineDetail>> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBSunshineDetail>> it = list.iterator();
        while (it.hasNext()) {
            for (DBSunshineDetail dBSunshineDetail : it.next()) {
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                dBSunshineDetail.setSsoid(ssoid);
                dBSunshineDetail.setSyncStatus(1);
                dBSunshineDetail.setModifiedTimestamp(body.getModifiedTime());
                arrayList.add(dBSunshineDetail);
            }
        }
        this.mDao.b(arrayList);
    }

    public static final ocd l0(jgm jgmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return jgmVar.j0().a(jgmVar.getVirtualSsoid(), jgmVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd m0(jgm jgmVar, long j, long j2) {
        return jgmVar.j0().e(jgmVar.getVirtualSsoid(), jgmVar.getEncryptedFriendSsoid(), new PullHealthDataVersionParams(j));
    }

    public static final Unit n0(jgm jgmVar, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        jgmVar.r0(it);
        return Unit.INSTANCE;
    }

    public static final List o0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            List<SunshineDetailPOJO.DataListBean> details = ((SunshineDetailPOJO) it2.next()).getDetails();
            if (details != null) {
                Iterator<T> it3 = details.iterator();
                while (it3.hasNext()) {
                    linkedHashSet.add(Long.valueOf(((SunshineDetailPOJO.DataListBean) it3.next()).getModifiedTimestamp()));
                }
            }
        }
        return CollectionsKt.toList(linkedHashSet);
    }

    private final void p0(List<? extends List<DBSunshineDetail>> list) {
        wm4.c("SyncSunshine", "pushData start!");
        wm4.a("SyncSunshine", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBSunshineDetail>> it = list.iterator();
        while (it.hasNext()) {
            t0(arrayList, it.next());
        }
        j0().b(arrayList).D0(s2m.INSTANCE.a()).subscribe(new c(list));
    }

    private final List<DBSunshineDetail> q0(long startTimestamp) {
        wul wulVar = this.mDao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSunshineDetail> listG = wulVar.g(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncSunshine", "getUploadData ssoid: " + this.b);
        return listG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(List<SunshineDetailPOJO> body) {
        List<SunshineDetailPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncSunshine", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSunshine", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        for (SunshineDetailPOJO sunshineDetailPOJO : body) {
            List<SunshineDetailPOJO.DataListBean> details = sunshineDetailPOJO.getDetails();
            if (details == null || details.isEmpty()) {
                wm4.d("SyncSunshine", "saveResult data list is empty");
            } else {
                String dataClient = sunshineDetailPOJO.getDataClient();
                String clientModel = sunshineDetailPOJO.getClientModel();
                String str = this.b;
                List<SunshineDetailPOJO.DataListBean> details2 = sunshineDetailPOJO.getDetails();
                if (details2 != null) {
                    for (SunshineDetailPOJO.DataListBean dataListBean : details2) {
                        DBSunshineDetail dBSunshineDetail = new DBSunshineDetail();
                        Intrinsics.checkNotNull(str);
                        dBSunshineDetail.setSsoid(str);
                        dBSunshineDetail.setDataCreatedTimestamp(dataListBean.getStartTimestamp());
                        dBSunshineDetail.setDataClient(dataClient == null ? "" : dataClient);
                        dBSunshineDetail.setClientModel(clientModel);
                        Integer sunBathing = dataListBean.getSunBathing();
                        dBSunshineDetail.setSunBathing(sunBathing != null ? sunBathing.intValue() : 0);
                        Integer lightIntensity = dataListBean.getLightIntensity();
                        dBSunshineDetail.setLightIntensity(lightIntensity != null ? lightIntensity.intValue() : 0);
                        dBSunshineDetail.setVitaminDIngestion(0);
                        dBSunshineDetail.setDisplay(dataListBean.getDisplay());
                        dBSunshineDetail.setSyncStatus(1);
                        dBSunshineDetail.setModifiedTimestamp(dataListBean.getModifiedTimestamp());
                        arrayList.add(dBSunshineDetail);
                    }
                }
            }
        }
        if (Intrinsics.areEqual(qm.a.b(), this.b)) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            if (!StringsKt.startsWith$default(ssoid, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                this.mDao.a(arrayList);
                return;
            }
        }
        this.mDao.a(arrayList);
        wm4.c("SyncSunshine", "saveDownloadData friend data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(List<SunshineDetailPOJO> result) {
        Iterator<SunshineDetailPOJO> it = result.iterator();
        while (it.hasNext()) {
            List<SunshineDetailPOJO.DataListBean> details = it.next().getDetails();
            if (details != null) {
                Iterator<SunshineDetailPOJO.DataListBean> it2 = details.iterator();
                while (it2.hasNext()) {
                    it2.next().setModifiedTimestamp(0L);
                }
            }
        }
    }

    private final void t0(List<SunshineDetailPOJO> pojoList, List<DBSunshineDetail> list) {
        if (list.isEmpty()) {
            wm4.d("SyncSunshine", "setPOJO list is empty");
            return;
        }
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        for (DBSunshineDetail dBSunshineDetail : list) {
            dataCreatedTimestamp = RangesKt.coerceAtMost(dBSunshineDetail.getDataCreatedTimestamp(), dataCreatedTimestamp);
            dataCreatedTimestamp2 = RangesKt.coerceAtLeast(dBSunshineDetail.getDataCreatedTimestamp(), dataCreatedTimestamp2);
        }
        SunshineDetailPOJO sunshineDetailPOJO = new SunshineDetailPOJO();
        sunshineDetailPOJO.setDataClient(list.get(0).getDeviceUniqueId());
        sunshineDetailPOJO.setClientModel(list.get(0).getClientModel());
        sunshineDetailPOJO.setDetails(g0(list));
        List<SunshineDetailPOJO.DataListBean> details = sunshineDetailPOJO.getDetails();
        if (details == null || details.isEmpty()) {
            return;
        }
        pojoList.add(sunshineDetailPOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, h0(), new Function1() { // from class: com.oplus.aiunit.vision.fgm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jgm.l0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ggm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return jgm.m0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.hgm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jgm.n0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.igm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jgm.o0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        if (W(startTime)) {
            wm4.c("SyncSunshine", "pullDataByTime family start time is less!");
        } else {
            j0().c(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullSportHealthDataTimeParams(startTime, endTime)).subscribe(new b(startTime, endTime));
        }
    }

    public final List<SunshineDetailPOJO.DataListBean> g0(List<DBSunshineDetail> list) {
        ArrayList arrayList = new ArrayList();
        for (DBSunshineDetail dBSunshineDetail : list) {
            SunshineDetailPOJO.DataListBean dataListBean = new SunshineDetailPOJO.DataListBean();
            dataListBean.setStartTimestamp(dBSunshineDetail.getDataCreatedTimestamp());
            if (dBSunshineDetail.getSunBathing() > 0) {
                dataListBean.setSunBathing(Integer.valueOf(dBSunshineDetail.getSunBathing()));
            }
            if (dBSunshineDetail.getLightIntensity() > 0) {
                dataListBean.setLightIntensity(Integer.valueOf(dBSunshineDetail.getLightIntensity()));
            }
            boolean z = dBSunshineDetail.getDataCreatedTimestamp() > 1679281385000L || dBSunshineDetail.getSunBathing() > 0 || dBSunshineDetail.getLightIntensity() > 0 || dBSunshineDetail.getVitaminDIngestion() > 0;
            dataListBean.setDisplay(dBSunshineDetail.getDisplay());
            if (z) {
                arrayList.add(dataListBean);
            }
        }
        wm4.c("SyncSunshine", "buildDataList:" + arrayList);
        return arrayList;
    }

    public final tvl j0() {
        Object objB = k3h.b(tvl.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (tvl) objB;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SUNSHINE_DETAIL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        List listEmptyList;
        wm4.c("SyncSunshine", "pushData() enter!");
        long startTimestamp = 0;
        do {
            List<DBSunshineDetail> listQ0 = q0(startTimestamp);
            size = 0;
            if (listQ0.isEmpty()) {
                wm4.c("SyncSunshine", "have not detail data to upload");
            } else {
                HashMap<String, List<DBSunshineDetail>> mapI0 = i0(listQ0);
                wm4.c("SyncSunshine", "pushData() realCalculateData size:" + mapI0.size());
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBSunshineDetail>> entry : mapI0.entrySet()) {
                    String key = entry.getKey();
                    List<DBSunshineDetail> value = entry.getValue();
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
                    wm4.c("SyncSunshine", "pushData realCalculateData size need push days is:" + size2 + ", current date is:" + ((String[]) listEmptyList.toArray(new String[0]))[1]);
                    List listV = v(value, 300);
                    Intrinsics.checkNotNull(listV);
                    arrayList.addAll(listV);
                }
                int size3 = arrayList.size();
                while (size < size3) {
                    int i = size + 10;
                    p0(arrayList.subList(size, RangesKt.coerceAtMost(i, size3)));
                    size = i;
                }
                size = listQ0.size();
                startTimestamp = listQ0.get(size - 1).getStartTimestamp();
                wm4.c("SyncSunshine", "pushData startTimestamp:" + startTimestamp);
            }
        } while (size >= 5000);
    }
}
