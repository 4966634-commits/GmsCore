package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportDataParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 -2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b2\u0006\u0010\r\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\n2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b%\u0010\u000fR\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/jfm;", "Lcom/oplus/aiunit/vision/t2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;", "Lcom/heytap/databaseengineservice/db/table/DBSportDataDetail;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "list", "", "o0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "q0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;)V", "", "startTimestamp", "p0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "j0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/ovk;", "i0", "()Lcom/oplus/aiunit/vision/ovk;", "result", "r0", "Lcom/oplus/aiunit/vision/u5k;", "o", "Lcom/oplus/aiunit/vision/u5k;", "sportDataDetailDao", "h0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSportDetailData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSportDetailData.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSportDetailData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n1869#2,2:279\n*S KotlinDebug\n*F\n+ 1 SyncSportDetailData.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSportDetailData\n*L\n79#1:279,2\n*E\n"})
/* loaded from: classes8.dex */
public final class jfm extends t2m<PullSportHealthDataRspBody<DBSportDataDetail>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final u5k sportDataDetailDao;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/jfm$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;", "Lcom/heytap/databaseengineservice/db/table/DBSportDataDetail;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PullSportHealthDataRspBody<DBSportDataDetail>> {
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
            wm4.b("SyncSportDetailData", "pullDataByTime onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PullSportHealthDataRspBody<DBSportDataDetail> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSportDetailData", "pullDataByTime success!");
            jfm.this.r0(result);
            jfm.this.q0(result);
            z12.e(jfm.this.a, 8);
            jfm.this.c.a(this.j, this.k);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/jfm$c", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBSportDataDetail> j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends DBSportDataDetail> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSportDetailData", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSportDetailData", "pushData success: " + result.getModifiedTime());
            jfm.this.j0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfm(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        u5k u5kVarP0 = this.d.P0();
        Intrinsics.checkNotNullExpressionValue(u5kVarP0, "sportDataDetailDao(...)");
        this.sportDataDetailDao = u5kVarP0;
    }

    private final long h0() {
        return RangesKt.coerceAtLeast(i(this.sportDataDetailDao.h(this.b, w(), System.currentTimeMillis())), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0(List<? extends DBSportDataDetail> list, PushSportHealthDataRspBody body) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jA = w7a.INSTANCE.a().a(this.b, 1001);
        for (DBSportDataDetail dBSportDataDetail : list) {
            if (dBSportDataDetail != null) {
                if (dBSportDataDetail.getStartTimestamp() >= jA) {
                    wm4.c("SyncSportDetailData", "data time big than insert, stop, time:" + dBSportDataDetail.getStartTimestamp());
                } else {
                    String deviceUniqueId = dBSportDataDetail.getDeviceUniqueId();
                    Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
                    long startTimestamp = dBSportDataDetail.getStartTimestamp();
                    arrayList.add(deviceUniqueId);
                    arrayList2.add(Long.valueOf(startTimestamp));
                    map.put(this.b + "_" + deviceUniqueId + "_" + startTimestamp, dBSportDataDetail);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        List<DBSportDataDetail> listP = this.sportDataDetailDao.p(this.b, arrayList, arrayList2);
        for (DBSportDataDetail dBSportDataDetail2 : listP) {
            DBSportDataDetail dBSportDataDetail3 = (DBSportDataDetail) map.get(dBSportDataDetail2.getSsoid() + "_" + dBSportDataDetail2.getDeviceUniqueId() + "_" + dBSportDataDetail2.getStartTimestamp());
            if (dBSportDataDetail3 == null || dBSportDataDetail2.getDisplay() != dBSportDataDetail3.getDisplay()) {
                wm4.c("SyncSportDetailData", "data updated before push response. start:" + dBSportDataDetail2.getStartTimestamp());
            } else {
                dBSportDataDetail2.setSyncStatus(1);
                dBSportDataDetail2.setUpdated(0);
                dBSportDataDetail2.setModifiedTime(body.getModifiedTime());
                arrayList3.add(dBSportDataDetail2);
            }
        }
        if (l80.b(arrayList3)) {
            return;
        }
        this.sportDataDetailDao.b(listP);
    }

    public static final ocd k0(jfm jfmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarE = jfmVar.i0().e(jfmVar.getVirtualSsoid(), jfmVar.getEncryptedFriendSsoid(), it);
        Intrinsics.checkNotNullExpressionValue(ocdVarE, "querySportDetailVersionList(...)");
        return ocdVarE;
    }

    public static final ocd l0(jfm jfmVar, long j, long j2) {
        ocd<DBBaseResponse<PullSportHealthDataRspBody<DBSportDataDetail>>> ocdVarB = jfmVar.i0().b(jfmVar.getVirtualSsoid(), jfmVar.getEncryptedFriendSsoid(), new PullSportDataVersionParams(j));
        Intrinsics.checkNotNullExpressionValue(ocdVarB, "pullSportDetailData(...)");
        return ocdVarB;
    }

    public static final Unit m0(jfm jfmVar, PullSportHealthDataRspBody response) {
        Intrinsics.checkNotNullParameter(response, "response");
        PullSportHealthDataRspBody<DBSportDataDetail> pullSportHealthDataRspBody = new PullSportHealthDataRspBody<>();
        pullSportHealthDataRspBody.setResultList(response.getResultList());
        jfmVar.q0(pullSportHealthDataRspBody);
        return Unit.INSTANCE;
    }

    public static final List n0(PullSportHealthDataRspBody it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        List resultList = it.getResultList();
        Intrinsics.checkNotNullExpressionValue(resultList, "getResultList(...)");
        Iterator it2 = resultList.iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((DBSportDataDetail) it2.next()).getModifiedTime()));
        }
        return arrayList;
    }

    private final void o0(List<? extends DBSportDataDetail> list) {
        wm4.c("SyncSportDetailData", "pushData start!");
        for (DBSportDataDetail dBSportDataDetail : list) {
            if (dBSportDataDetail != null) {
                if (TextUtils.isEmpty(dBSportDataDetail.getDeviceType())) {
                    wm4.c("SyncSportDetailData", "data device type is null or empty, client:" + dBSportDataDetail.getDeviceUniqueId());
                    dBSportDataDetail.setDeviceType("Phone");
                }
                if (dBSportDataDetail.getSportMode() > 10000 || dBSportDataDetail.getSportMode() < 0) {
                    wm4.c("SyncSportDetailData", "data sport mode is not right, client:" + dBSportDataDetail.getDeviceUniqueId());
                    dBSportDataDetail.setSportMode(6);
                }
                if (dBSportDataDetail.getWorkout() > 1) {
                    wm4.c("SyncSportDetailData", "data work out is big than 1, client:" + dBSportDataDetail.getDeviceUniqueId());
                    dBSportDataDetail.setWorkout(1);
                }
                if (dBSportDataDetail.getWorkout() < 0) {
                    wm4.c("SyncSportDetailData", "data work out is less than 0, client:" + dBSportDataDetail.getDeviceUniqueId());
                    dBSportDataDetail.setWorkout(0);
                }
                if (dBSportDataDetail.getSedentaryState() > 1) {
                    wm4.c("SyncSportDetailData", "data sedentary state is big than 1, client:" + dBSportDataDetail.getDeviceUniqueId());
                    dBSportDataDetail.setSedentaryState(1);
                }
                if (dBSportDataDetail.getSedentaryState() < 0) {
                    wm4.c("SyncSportDetailData", "data sedentary state is less than 0, client:" + dBSportDataDetail.getDeviceUniqueId());
                    dBSportDataDetail.setSedentaryState(0);
                }
            }
        }
        PushSportDataParams pushSportDataParams = new PushSportDataParams(list);
        wm4.a("SyncSportDetailData", "pushData resReq: " + pushSportDataParams);
        i0().d(pushSportDataParams).subscribe(new c(list));
    }

    private final List<DBSportDataDetail> p0(long startTimestamp) {
        List<DBSportDataDetail> listE = this.sportDataDetailDao.e(startTimestamp, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncSportDetailData", "getUploadData ssoid: " + this.b);
        Intrinsics.checkNotNull(listE);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0(PullSportHealthDataRspBody<DBSportDataDetail> body) {
        if (body == null || l80.b(body.getResultList())) {
            wm4.d("SyncSportDetailData", "saveDownloadData data is null or empty!");
            return;
        }
        List<DBSportDataDetail> resultList = body.getResultList();
        Intrinsics.checkNotNull(resultList);
        for (DBSportDataDetail dBSportDataDetail : resultList) {
            dBSportDataDetail.setSyncStatus(1);
            dBSportDataDetail.setSsoid(this.b);
        }
        if (Intrinsics.areEqual(qm.a.b(), this.b)) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            if (!StringsKt.startsWith$default(ssoid, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                wm4.c("SyncSportDetailData", "sync all first sync is " + o2m.i().q(this.b));
                new mqe().d(resultList);
                wm4.a("SyncSportDetailData", "saveDownloadData list: " + resultList);
                uck.b(1001).a(new ArrayList(resultList), false);
                return;
            }
        }
        this.sportDataDetailDao.a(resultList);
        wm4.c("SyncSportDetailData", "saveDownloadData friend data");
        if (h55.r(resultList.get(0).getStartTimestamp()) == h55.r(System.currentTimeMillis())) {
            z12.f(this.a, 1, this.b);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, h0(), new Function1() { // from class: com.oplus.aiunit.vision.ffm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jfm.k0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.gfm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return jfm.l0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.hfm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jfm.m0(this.i, (PullSportHealthDataRspBody) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ifm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jfm.n0((PullSportHealthDataRspBody) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        if (W(startTime)) {
            wm4.c("SyncSportDetailData", "pullDataByTime family start time is less!");
        } else {
            i0().f(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullSportHealthDataTimeParams(startTime, endTime)).f(new b(startTime, endTime));
        }
    }

    public final ovk i0() {
        Object objB = k3h.b(ovk.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (ovk) objB;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SPORT_DETAIL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSportDetailData", "pushData() enter!");
        long j = 0;
        do {
            List<DBSportDataDetail> listP0 = p0(j);
            if (listP0.isEmpty()) {
                wm4.c("SyncSportDetailData", "have not sport detail data to upload");
                i = 0;
            } else {
                for (List<? extends DBSportDataDetail> list : v(listP0, 300)) {
                    Intrinsics.checkNotNull(list);
                    o0(list);
                }
                int size = listP0.size();
                long startTimestamp = listP0.get(size - 1).getStartTimestamp();
                wm4.c("SyncSportDetailData", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }

    public final void r0(PullSportHealthDataRspBody<DBSportDataDetail> result) {
        List<DBSportDataDetail> resultList;
        if (result == null || (resultList = result.getResultList()) == null || resultList.isEmpty()) {
            return;
        }
        Iterator<DBSportDataDetail> it = result.getResultList().iterator();
        while (it.hasNext()) {
            it.next().setModifiedTime(0L);
        }
    }
}
