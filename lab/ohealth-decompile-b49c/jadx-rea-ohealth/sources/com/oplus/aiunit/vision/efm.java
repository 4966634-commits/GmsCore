package com.oplus.aiunit.vision;

import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBDeviceInfo;
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.DeviceStepsPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PushSportStatDataParams;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.StepsStatPOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ?2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001@B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001d\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0015\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0014¢\u0006\u0004\b(\u0010#J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010#J\u000f\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010#J\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J%\u00102\u001a\u00020\u000e2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030/2\u0006\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b2\u00103J!\u00107\u001a\u0002062\u0006\u00104\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/oplus/aiunit/vision/efm;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/StepsStatPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "syncOption", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/ovk;", "d0", "()Lcom/oplus/aiunit/vision/ovk;", "", "Lcom/heytap/databaseengineservice/db/table/DBSportDataStat;", "list", "", "k0", "(Ljava/util/List;)V", "", "c0", "()J", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;", TtmlNode.TAG_BODY, "m0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;)V", "", "startDate", "e0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "f0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "startTime", "endTime", "c", "(JJ)V", "r", "p0", "o0", "Lcom/heytap/databaseengineservice/sync/responsebean/DeviceStepsPOJO;", "deviceStepsPOJO", "r0", "(Lcom/heytap/databaseengineservice/sync/responsebean/DeviceStepsPOJO;)V", "", "pojoList", "data", "n0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/DBSportDataStat;)V", "oldData", "newData", "", "l0", "(Lcom/heytap/databaseengineservice/db/table/DBSportDataStat;Lcom/heytap/databaseengineservice/db/table/DBSportDataStat;)Z", "o", "Lcom/heytap/databaseengine/option/DataSyncOption;", "Lcom/oplus/aiunit/vision/y6k;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/y6k;", "sportDataStatDao", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSportDataStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSportDataStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSportDataStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,473:1\n1869#2,2:474\n1869#2:476\n774#2:477\n865#2,2:478\n1869#2,2:480\n1870#2:482\n2746#2,3:483\n1869#2,2:488\n1869#2,2:490\n216#3,2:486\n*S KotlinDebug\n*F\n+ 1 SyncSportDataStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSportDataStat\n*L\n144#1:474,2\n151#1:476\n159#1:477\n159#1:478,2\n166#1:480,2\n151#1:482\n194#1:483,3\n409#1:488,2\n84#1:490,2\n386#1:486,2\n*E\n"})
/* loaded from: classes8.dex */
public final class efm extends v2m<ResponseVersionsData<StepsStatPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final DataSyncOption syncOption;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final y6k sportDataStatDao;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(DBBaseResponse<PullSportHealthDataRspBody<StepsStatPOJO>> pullSportStatDataRspBodyBaseResponse) {
            Intrinsics.checkNotNullParameter(pullSportStatDataRspBodyBaseResponse, "pullSportStatDataRspBodyBaseResponse");
            PullSportHealthDataRspBody<StepsStatPOJO> body = pullSportStatDataRspBodyBaseResponse.getBody();
            efm efmVar = efm.this;
            Intrinsics.checkNotNull(body);
            efmVar.m0(body);
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/efm$c", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;", "Lcom/heytap/databaseengineservice/sync/responsebean/StepsStatPOJO;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends um4<PullSportHealthDataRspBody<StepsStatPOJO>> {
        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSportDataStat", "pullDataByTime onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PullSportHealthDataRspBody<StepsStatPOJO> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSportDataStat", "pullDataByTime success!");
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/efm$d", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBSportDataStat> j;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends DBSportDataStat> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSportDataStat", "pushData onFailure: " + errMsg);
            wm4.c("SyncSportDataStat", "pushData onFailure: " + this.j);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSportDataStat", "pushData success! modifiedTime is " + result.getModifiedTime());
            efm.this.f0(this.j, result);
        }
    }

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/oplus/aiunit/vision/efm$e", "Lcom/oplus/aiunit/vision/bed;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "t", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "Lio/reactivex/rxjava3/disposables/a;", "d", "onSubscribe", "(Lio/reactivex/rxjava3/disposables/a;)V", "onComplete", "()V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements bed<DBBaseResponse<String>> {
        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(DBBaseResponse<String> t) {
            Intrinsics.checkNotNullParameter(t, "t");
            if (t.getErrorCode() == 0) {
                wm4.c("SyncSportDataStat", "uploadSteps success!");
                return;
            }
            wm4.b("SyncSportDataStat", "uploadSteps onFailure! code:" + t.getErrorCode());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            wm4.b("SyncSportDataStat", "uploadSteps onFailure: " + e.getMessage());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a d) {
            Intrinsics.checkNotNullParameter(d, "d");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public efm(@NotNull DataSyncOption syncOption) {
        super(syncOption);
        Intrinsics.checkNotNullParameter(syncOption, "syncOption");
        this.syncOption = syncOption;
        y6k y6kVarQ0 = this.d.Q0();
        Intrinsics.checkNotNullExpressionValue(y6kVarQ0, "sportDataStatDao(...)");
        this.sportDataStatDao = y6kVarQ0;
    }

    private final long c0() {
        return RangesKt.coerceAtLeast(this.sportDataStatDao.c(this.b), getEarliestVersion());
    }

    private final ovk d0() {
        Object objB = k3h.b(ovk.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (ovk) objB;
    }

    private final List<DBSportDataStat> e0(int startDate) {
        wm4.a("SyncSportDataStat", "getUploadData ssoid: " + this.b);
        List<DBSportDataStat> listF = this.sportDataStatDao.f(startDate, h55.i(System.currentTimeMillis()), 5000, 0, this.b);
        Intrinsics.checkNotNullExpressionValue(listF, "queryNoSyncData(...)");
        return listF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0(List<? extends DBSportDataStat> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBSportDataStat dBSportDataStat : list) {
            concurrentHashMap.put(dBSportDataStat.getDate() + "_" + dBSportDataStat.getSportMode(), dBSportDataStat);
            copyOnWriteArrayList.add(Integer.valueOf(dBSportDataStat.getDate()));
            if (dBSportDataStat.getDate() > date) {
                date = dBSportDataStat.getDate();
            }
            if (dBSportDataStat.getDate() == h55.i(System.currentTimeMillis()) && dBSportDataStat.getSportMode() == -2) {
                o2m o2mVarI = o2m.i();
                o2mVarI.F(this.b, dBSportDataStat.getTotalSteps());
                o2mVarI.E(this.b, Long.valueOf(dBSportDataStat.getTotalCalories()));
                o2mVarI.C(this.b, dBSportDataStat.getCurrentDayStepsGoal());
                o2mVarI.B(this.b, dBSportDataStat.getCurrentDayCaloriesGoal());
            }
        }
        List<DBSportDataStat> listH = this.sportDataStatDao.h(CollectionsKt.distinct(copyOnWriteArrayList), this.b);
        for (DBSportDataStat dBSportDataStat2 : listH) {
            DBSportDataStat dBSportDataStat3 = (DBSportDataStat) concurrentHashMap.get(dBSportDataStat2.getDate() + "_" + dBSportDataStat2.getSportMode());
            if (dBSportDataStat3 != null) {
                if (dBSportDataStat2.getDate() == date) {
                    Intrinsics.checkNotNull(dBSportDataStat2);
                    if (l0(dBSportDataStat2, dBSportDataStat3)) {
                        dBSportDataStat2.setSyncStatus(1);
                        dBSportDataStat2.setUpdated(0);
                    }
                    dBSportDataStat2.setModifiedTime(body.getModifiedTime());
                }
            }
        }
        this.sportDataStatDao.b(listH);
        z12.v(this.a);
        if (this.syncOption.getSyncDataType() == 1) {
            z12.c(this.a, this.syncOption.getSyncAction(), 1);
        }
    }

    public static final ocd g0(efm efmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarA = efmVar.d0().a(efmVar.getVirtualSsoid(), efmVar.getEncryptedFriendSsoid(), it);
        Intrinsics.checkNotNullExpressionValue(ocdVarA, "querySportStatVersionList(...)");
        return ocdVarA;
    }

    public static final ocd h0(efm efmVar, long j, long j2) {
        ocd<DBBaseResponse<ResponseVersionsData<StepsStatPOJO>>> ocdVarI = efmVar.d0().i(efmVar.getVirtualSsoid(), efmVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
        Intrinsics.checkNotNullExpressionValue(ocdVarI, "pullSportStatDatas(...)");
        return ocdVarI;
    }

    public static final Unit i0(efm efmVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        PullSportHealthDataRspBody<StepsStatPOJO> pullSportHealthDataRspBody = new PullSportHealthDataRspBody<>();
        pullSportHealthDataRspBody.setResultList(response.getDataList());
        efmVar.m0(pullSportHealthDataRspBody);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.getDataList().iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((StepsStatPOJO) it2.next()).getModifiedTime()));
        }
        return arrayList;
    }

    private final void k0(List<? extends DBSportDataStat> list) {
        wm4.c("SyncSportDataStat", "pushData start!");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends DBSportDataStat> it = list.iterator();
        while (it.hasNext()) {
            n0(arrayList, it.next());
        }
        d0().g(new PushSportStatDataParams(arrayList)).D0(s2m.INSTANCE.a()).subscribe(new d(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(PullSportHealthDataRspBody<StepsStatPOJO> body) {
        wm4.a("SyncSportDataStat", "saveDownloadData enter");
        if (l80.b(body.getResultList())) {
            wm4.d("SyncSportDataStat", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSportDataStat", "saveDownloadData list: " + body.getResultList());
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (StepsStatPOJO stepsStatPOJO : body.getResultList()) {
            DBSportDataStat dBSportDataStat = new DBSportDataStat();
            dBSportDataStat.setSsoid(this.b);
            dBSportDataStat.setStartTimestamp(stepsStatPOJO.getStartTimestamp());
            dBSportDataStat.setEndTimestamp(stepsStatPOJO.getEndTimestamp());
            dBSportDataStat.setDate(stepsStatPOJO.getDate());
            dBSportDataStat.setSportMode(stepsStatPOJO.getSportMode());
            dBSportDataStat.setTotalSteps(stepsStatPOJO.getTotalSteps());
            dBSportDataStat.setTotalDistance(stepsStatPOJO.getTotalDistance());
            dBSportDataStat.setTotalCalories(stepsStatPOJO.getTotalCalories());
            dBSportDataStat.setTotalAltitudeOffset(stepsStatPOJO.getTotalAltitudeOffset());
            dBSportDataStat.setTotalDuration(stepsStatPOJO.getTotalDuration());
            dBSportDataStat.setTotalWorkoutMinutes(stepsStatPOJO.getTotalWorkoutMinutes());
            dBSportDataStat.setTotalFragmentedWorkoutCount(stepsStatPOJO.getTotalFragmentedWorkoutCount());
            dBSportDataStat.setTotalMoveAboutTimes(stepsStatPOJO.getTotalMoveAboutTimes());
            dBSportDataStat.setDisplay(stepsStatPOJO.getDisplay());
            dBSportDataStat.setSyncStatus(1);
            dBSportDataStat.setModifiedTime(stepsStatPOJO.getModifiedTime());
            dBSportDataStat.setCurrentDayStepsGoal(stepsStatPOJO.getCurrentDayStepsGoal());
            dBSportDataStat.setStepsGoalComplete(stepsStatPOJO.getStepsGoalComplete());
            dBSportDataStat.setCurrentDayCaloriesGoal(stepsStatPOJO.getCurrentDayCaloriesGoal());
            dBSportDataStat.setCaloriesGoalComplete(stepsStatPOJO.getCaloriesGoalComplete());
            dBSportDataStat.setCurrentDayWorkoutGoal(stepsStatPOJO.getExerciseGoal());
            dBSportDataStat.setWorkoutGoalComplete(stepsStatPOJO.getExerciseGoalComplete());
            dBSportDataStat.setCurrentDayMoveAboutTimesGoal(stepsStatPOJO.getActivitiesGoal());
            dBSportDataStat.setMoveAboutTimesGoalComplete(stepsStatPOJO.getActivitiesGoalComplete());
            dBSportDataStat.setDayGoalComplete(stepsStatPOJO.getDayGoalComplete());
            dBSportDataStat.setSedentaryTotalDuration(stepsStatPOJO.getSedentaryTime());
            dBSportDataStat.setSedentaryCounts(stepsStatPOJO.getSedentaryCounts());
            dBSportDataStat.setTotalStaticCal(stepsStatPOJO.getTotalStaticCal());
            dBSportDataStat.setMjkTotalCaloriesGoal(stepsStatPOJO.getMjkTotalCaloriesGoal());
            dBSportDataStat.setMjkIntakeCaloriesGoal(stepsStatPOJO.getMjkIntakeCaloriesGoal());
            dBSportDataStat.setStaticCalSource(stepsStatPOJO.getStaticCalSource());
            dBSportDataStat.setExtension(stepsStatPOJO.getExtension());
            dBSportDataStat.setUpdated(stepsStatPOJO.getUpdated());
            dBSportDataStat.setUpdateTimestamp(stepsStatPOJO.getUpdateTimestamp());
            if (dBSportDataStat.getCurrentDayMoveAboutTimesGoal() == 0) {
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal(Integer.parseInt(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT));
            }
            if (dBSportDataStat.getCurrentDayWorkoutGoal() == 0) {
                dBSportDataStat.setCurrentDayWorkoutGoal(Integer.parseInt(UserGoalInfo.WORKOUT_GOAL_DEFAULT));
            }
            arrayList.add(dBSportDataStat);
            if (((List) map.get(Integer.valueOf(stepsStatPOJO.getDate()))) == null) {
                if (dBSportDataStat.getSportMode() == -2 || dBSportDataStat.getSportMode() == -3) {
                    map.put(Integer.valueOf(stepsStatPOJO.getDate()), CollectionsKt.mutableListOf(dBSportDataStat));
                }
            } else if (dBSportDataStat.getSportMode() == -2 || dBSportDataStat.getSportMode() == -3) {
                List list = (List) map.get(Integer.valueOf(stepsStatPOJO.getDate()));
                if (list != null) {
                    list.add(dBSportDataStat);
                }
            }
        }
        if (Intrinsics.areEqual(qm.a.b(), this.b)) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            if (!StringsKt.startsWith$default(ssoid, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                vw9 vw9VarB = uck.b(1002);
                Intrinsics.checkNotNull(vw9VarB, "null cannot be cast to non-null type com.heytap.databaseengineservice.store.stat.SportDataStatProcess");
                ((b8k) vw9VarB).i(arrayList, false, true);
                for (Map.Entry entry : map.entrySet()) {
                    if (((List) entry.getValue()).size() == 1 && ((DBSportDataStat) ((List) entry.getValue()).get(0)).getSportMode() == -3) {
                        ((DBSportDataStat) ((List) entry.getValue()).get(0)).setSportMode(-2);
                        vw9 vw9VarB2 = uck.b(1002);
                        Intrinsics.checkNotNull(vw9VarB2, "null cannot be cast to non-null type com.heytap.databaseengineservice.store.stat.SportDataStatProcess");
                        ((b8k) vw9VarB2).j((DBSportDataStat) ((List) entry.getValue()).get(0), false, true);
                    }
                }
                return;
            }
        }
        this.sportDataStatDao.a(arrayList);
        wm4.c("SyncSportDataStat", "saveDownloadData friend data");
    }

    public static final Unit q0(efm efmVar) {
        efmVar.o0();
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, c0(), new Function1() { // from class: com.oplus.aiunit.vision.zem
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return efm.g0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.afm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return efm.h0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.bfm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return efm.i0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.cfm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return efm.j0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        d0().c(new PullSportHealthDataTimeParams(startTime, endTime)).D0(s2m.INSTANCE.a()).E(new b()).subscribe(new c());
    }

    public final boolean l0(DBSportDataStat oldData, DBSportDataStat newData) {
        return newData != null && oldData.getTotalSteps() == newData.getTotalSteps() && oldData.getTotalDistance() == newData.getTotalDistance() && oldData.getTotalCalories() == newData.getTotalCalories() && oldData.getTotalAltitudeOffset() == newData.getTotalAltitudeOffset() && oldData.getTotalDuration() == newData.getTotalDuration() && oldData.getTotalWorkoutMinutes() == newData.getTotalWorkoutMinutes() && Intrinsics.areEqual(oldData.getTotalFragmentedWorkoutCount(), newData.getTotalFragmentedWorkoutCount()) && oldData.getTotalMoveAboutTimes() == newData.getTotalMoveAboutTimes() && oldData.getCurrentDayStepsGoal() == newData.getCurrentDayStepsGoal() && oldData.getStepsGoalComplete() == newData.getStepsGoalComplete() && oldData.getCurrentDayCaloriesGoal() == newData.getCurrentDayCaloriesGoal() && oldData.getCaloriesGoalComplete() == newData.getCaloriesGoalComplete() && oldData.getCurrentDayWorkoutGoal() == newData.getCurrentDayWorkoutGoal() && oldData.getWorkoutGoalComplete() == newData.getWorkoutGoalComplete() && oldData.getCurrentDayMoveAboutTimesGoal() == newData.getCurrentDayMoveAboutTimesGoal() && oldData.getMoveAboutTimesGoalComplete() == newData.getMoveAboutTimesGoalComplete() && oldData.getTotalAmountOfExercise() == newData.getTotalAmountOfExercise() && oldData.getDayGoalComplete() == newData.getDayGoalComplete() && oldData.getSedentaryTotalDuration() == newData.getSedentaryTotalDuration() && oldData.getSedentaryCounts() == newData.getSedentaryCounts() && oldData.getTotalStaticCal() == newData.getTotalStaticCal();
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SPORT_STAT";
    }

    public final void n0(List<StepsStatPOJO> pojoList, DBSportDataStat data) {
        StepsStatPOJO stepsStatPOJO = new StepsStatPOJO();
        stepsStatPOJO.setStartTimestamp(data.getStartTimestamp());
        stepsStatPOJO.setEndTimestamp(data.getTimestamp());
        stepsStatPOJO.setDate(data.getDate());
        stepsStatPOJO.setSportMode(data.getSportMode());
        stepsStatPOJO.setTotalSteps(data.getTotalSteps());
        stepsStatPOJO.setTotalDistance(data.getTotalDistance());
        stepsStatPOJO.setTotalCalories(data.getTotalCalories());
        stepsStatPOJO.setTotalAltitudeOffset(data.getTotalAltitudeOffset());
        stepsStatPOJO.setTotalDuration(data.getTotalDuration());
        stepsStatPOJO.setTotalWorkoutMinutes(data.getTotalWorkoutMinutes());
        if (data.getTotalFragmentedWorkoutCount() != null && data.getTotalFragmentedWorkoutCount().longValue() > 0) {
            stepsStatPOJO.setTotalFragmentedWorkoutCount(data.getTotalFragmentedWorkoutCount());
        }
        stepsStatPOJO.setTotalMoveAboutTimes(data.getTotalMoveAboutTimes());
        stepsStatPOJO.setDisplay(data.getDisplay());
        stepsStatPOJO.setModifiedTime(data.getModifiedTime());
        stepsStatPOJO.setCurrentDayStepsGoal(data.getCurrentDayStepsGoal());
        stepsStatPOJO.setStepsGoalComplete(data.getStepsGoalComplete());
        stepsStatPOJO.setCurrentDayCaloriesGoal(data.getCurrentDayCaloriesGoal());
        stepsStatPOJO.setCaloriesGoalComplete(data.getCaloriesGoalComplete());
        stepsStatPOJO.setExerciseGoal(data.getCurrentDayWorkoutGoal());
        stepsStatPOJO.setExerciseGoalComplete(data.getWorkoutGoalComplete());
        stepsStatPOJO.setActivitiesGoal(data.getCurrentDayMoveAboutTimesGoal());
        stepsStatPOJO.setActivitiesGoalComplete(data.getMoveAboutTimesGoalComplete());
        stepsStatPOJO.setDayGoalComplete(data.getDayGoalComplete());
        stepsStatPOJO.setSedentaryTime(data.getSedentaryTotalDuration());
        stepsStatPOJO.setSedentaryCounts(data.getSedentaryCounts());
        stepsStatPOJO.setTotalStaticCal(data.getTotalStaticCal());
        stepsStatPOJO.setMjkTotalCaloriesGoal(data.getMjkTotalCaloriesGoal());
        stepsStatPOJO.setMjkIntakeCaloriesGoal(data.getMjkIntakeCaloriesGoal());
        stepsStatPOJO.setStaticCalSource(data.getStaticCalSource());
        stepsStatPOJO.setExtension(data.getExtension());
        stepsStatPOJO.setUpdated(data.getUpdated());
        stepsStatPOJO.setUpdateTimestamp(data.getUpdateTimestamp());
        pojoList.add(stepsStatPOJO);
    }

    public final void o0() {
        DeviceStepsPOJO deviceStepsPOJO = new DeviceStepsPOJO();
        deviceStepsPOJO.setDate(h55.i(System.currentTimeMillis()));
        String str = Build.MANUFACTURER;
        deviceStepsPOJO.setManufacturer(str);
        q42 q42Var = q42.a;
        deviceStepsPOJO.setMobileUniqueId(q42Var.c().c0());
        deviceStepsPOJO.setDeviceType(0);
        deviceStepsPOJO.setDisplayName(str);
        deviceStepsPOJO.setStep(q42Var.c().z());
        r0(deviceStepsPOJO);
    }

    public final void p0() {
        ArrayList arrayList;
        String deviceName;
        int i = h55.i(System.currentTimeMillis());
        long jR = h55.r(System.currentTimeMillis());
        long jL = h55.l(System.currentTimeMillis());
        List<DBSportDataDetail> listN = this.sportDataStatDao.n(this.b, jR, jL);
        List<DBSportDataStat> listM = this.sportDataStatDao.m(this.b, i, jR, jL);
        if (listN == null) {
            new Function0() { // from class: com.oplus.aiunit.vision.dfm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return efm.q0(this.i);
                }
            };
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<DBSportDataDetail> list = listN;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String deviceUniqueId = ((DBSportDataDetail) it.next()).getDeviceUniqueId();
            Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
            arrayList2.add(deviceUniqueId);
        }
        List<DBDeviceInfo> listC = this.d.D().c(arrayList2);
        int i2 = 2;
        Object obj = null;
        boolean z = false;
        if (listM != null) {
            int i3 = 1;
            boolean z2 = true;
            for (DBSportDataStat dBSportDataStat : listM) {
                DeviceStepsPOJO deviceStepsPOJO = new DeviceStepsPOJO();
                deviceStepsPOJO.setDate(h55.i(System.currentTimeMillis()));
                String deviceUniqueId2 = dBSportDataStat.getDeviceUniqueId();
                Intrinsics.checkNotNullExpressionValue(deviceUniqueId2, "getDeviceUniqueId(...)");
                if (StringsKt.contains$default(deviceUniqueId2, ":", z, i2, obj)) {
                    String str = "";
                    deviceStepsPOJO.setManufacturer("");
                    deviceStepsPOJO.setMobileUniqueId(dBSportDataStat.getDeviceUniqueId());
                    deviceStepsPOJO.setDeviceType(i3);
                    if (listC != null) {
                        arrayList = new ArrayList();
                        for (Object obj2 : listC) {
                            if (Intrinsics.areEqual(((DBDeviceInfo) obj2).getDeviceUniqueId(), dBSportDataStat.getDeviceUniqueId())) {
                                arrayList.add(obj2);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        for (DBSportDataDetail dBSportDataDetail : list) {
                            if (Intrinsics.areEqual(dBSportDataDetail.getDeviceUniqueId(), dBSportDataStat.getDeviceUniqueId())) {
                                String deviceType = dBSportDataDetail.getDeviceType();
                                Intrinsics.checkNotNullExpressionValue(deviceType, "getDeviceType(...)");
                                str = deviceType;
                            }
                        }
                        deviceName = str;
                    } else {
                        deviceName = ((DBDeviceInfo) arrayList.get(0)).getDeviceName();
                    }
                    deviceStepsPOJO.setDisplayName(deviceName);
                } else if (Intrinsics.areEqual(dBSportDataStat.getDeviceUniqueId(), q42.a.c().c0())) {
                    String str2 = Build.MANUFACTURER;
                    deviceStepsPOJO.setDisplayName(str2);
                    deviceStepsPOJO.setManufacturer(str2);
                    deviceStepsPOJO.setMobileUniqueId(dBSportDataStat.getDeviceUniqueId());
                    deviceStepsPOJO.setDeviceType(0);
                    z2 = false;
                }
                deviceStepsPOJO.setStep(dBSportDataStat.getTotalSteps());
                r0(deviceStepsPOJO);
                i2 = 2;
                obj = null;
                z = false;
                i3 = 1;
            }
            if (z2) {
                o0();
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (!StringsKt.contains$default((CharSequence) it2.next(), (CharSequence) ":", false, 2, (Object) null)) {
                    return;
                }
            }
        }
        o0();
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSportDataStat", "pushData() enter!");
        p0();
        int i2 = 20190101;
        do {
            List<DBSportDataStat> listE0 = e0(i2);
            if (listE0.isEmpty()) {
                wm4.c("SyncSportDataStat", "have not stat data to upload");
                wm4.c("SyncSportDataStat", "pushData() sendSyncTotalSportDataBroadcast!");
                z12.v(this.a);
                i = 0;
            } else {
                for (List<? extends DBSportDataStat> list : v(listE0, 300)) {
                    Intrinsics.checkNotNull(list);
                    k0(list);
                }
                int size = listE0.size();
                int date = listE0.get(size - 1).getDate();
                wm4.c("SyncSportDataStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 5000);
    }

    public final void r0(DeviceStepsPOJO deviceStepsPOJO) {
        wm4.a("SyncSportDataStat", "pojo:" + deviceStepsPOJO);
        String mobileUniqueId = deviceStepsPOJO.getMobileUniqueId();
        if (mobileUniqueId == null || mobileUniqueId.length() == 0) {
            return;
        }
        d0().h(deviceStepsPOJO).D0(s2m.INSTANCE.a()).subscribe(new e());
    }
}
