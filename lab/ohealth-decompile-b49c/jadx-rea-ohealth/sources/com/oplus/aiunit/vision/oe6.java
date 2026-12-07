package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.DisturbSleep;
import com.heytap.databaseengine.model.DisturbSleepStat;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.sleep.disturb.bean.AppTypeReqBody;
import com.heytap.health.sleep.disturb.bean.AppTypeRspItem;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\fJ)\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e¢\u0006\u0004\b\u0018\u0010\u0014J\u001d\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u0011J\u001d\u0010$\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000eH\u0002¢\u0006\u0004\b$\u0010%R\u001e\u0010)\u001a\n &*\u0004\u0018\u00010\u001a0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/oe6;", "", "<init>", "()V", "", "groupUnitType", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "e", "(IJJ)Lcom/oplus/aiunit/vision/ocd;", "c", "", "Lcom/heytap/databaseengine/model/DisturbSleep;", "d", "(JJ)Lcom/oplus/aiunit/vision/ocd;", "disturbSleepList", "g", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/DisturbSleepStat;", "statList", "", CmcdData.STREAMING_FORMAT_HLS, "", "", "packageNames", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/Set;)V", "", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "f", "Lcom/heytap/health/sleep/disturb/bean/AppTypeRspItem;", "datum", "j", "(Ljava/util/List;)V", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "mSsoid", "b", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class oe6 {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public String mSsoid = bm.a().getSsoid();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<DisturbSleep> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.DisturbSleep>");
                arrayList.addAll((List) obj);
            }
            f2b.o("DisturbRepository", "fetchDisturbDetailData size:" + arrayList.size() + "/code:" + commonBackBean.getErrorCode());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<DisturbSleep> apply(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o("DisturbRepository", "fetchDisturbDetailData error:" + throwable.getMessage());
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T, R> implements g98 {
        public static final d<T, R> i = new d<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepMainData> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.sleepdaystat.SleepMainData>");
                arrayList.addAll((List) obj);
            }
            f2b.o("DisturbRepository", "fetchSleepMainList size:" + arrayList.size() + ", code:" + it.getErrorCode());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T, R> implements g98 {
        public static final e<T, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepMainData> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("DisturbRepository", "fetchSleepMainList error:" + it);
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T, R> implements g98 {
        public static final f<T, R> i = new f<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            jd6.c("DisturbRepository", "insertDisturbStatData, errorCode: " + commonBackBean.getErrorCode());
            return Boolean.valueOf(commonBackBean.getErrorCode() == 0);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T, R> implements g98 {
        public static final g<T, R> i = new g<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean apply(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            jd6.c("DisturbRepository", "insertDisturbStatData, error: " + throwable.getMessage());
            return Boolean.FALSE;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/oe6$h", "Lcom/oplus/aiunit/vision/yb1;", "", "Lcom/heytap/health/sleep/disturb/bean/AppTypeRspItem;", "result", "", "e", "(Ljava/util/List;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h extends yb1<List<? extends AppTypeRspItem>> {
        public h() {
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            jd6.b("DisturbRepository", "queryAppPackageList failed, message : " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<? extends AppTypeRspItem> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            jd6.a("DisturbRepository", "queryAppPackageList result " + result);
            if (result.isEmpty()) {
                return;
            }
            oe6.this.j(result);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements a04 {
        public static final i<T> i = new i<>();

        public final void a(int i2) {
            jd6.c("DisturbRepository", "saveAppTypeData size = " + i2);
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Number) obj).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T> implements a04 {
        public static final j<T> i = new j<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            jd6.b("DisturbRepository", "saveAppTypeData failed, message : " + throwable.getMessage());
        }
    }

    public static final void k(List list, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        List listD = nk8.d(hnh.l().t("disturb_app_type"), AppTypeRspItem.class);
        if (listD == null) {
            listD = new ArrayList();
        }
        HashSet hashSet = new HashSet();
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            String pkgName = ((AppTypeRspItem) it.next()).getPkgName();
            Intrinsics.checkNotNullExpressionValue(pkgName, "getPkgName(...)");
            hashSet.add(pkgName);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AppTypeRspItem appTypeRspItem = (AppTypeRspItem) it2.next();
            if (!hashSet.contains(appTypeRspItem.getPkgName())) {
                listD.add(appTypeRspItem);
            }
        }
        hnh.l().B("disturb_app_type", nk8.g(listD));
        emitter.onNext(Integer.valueOf(listD.size()));
        emitter.onComplete();
    }

    @NotNull
    public final ocd<CommonBackBean> c(int groupUnitType, long startTime, long endTime) {
        jd6.c("DisturbRepository", "fetchDisturbDetailData start, groupUnitType = " + groupUnitType + ", startTime = " + h55.t(startTime, "yyy-MMM-dd HH:mm") + ", endTime = " + h55.t(endTime, "yyy-MMM-dd HH:mm"));
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.mSsoid);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setGroupUnitType(groupUnitType);
        dataReadOption.setDataTable(1042);
        ocd<CommonBackBean> ocdVarD0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(pz8.a());
        Intrinsics.checkNotNullExpressionValue(ocdVarD0, "subscribeOn(...)");
        return ocdVarD0;
    }

    @NotNull
    public final ocd<List<DisturbSleep>> d(long startTime, long endTime) {
        jd6.c("DisturbRepository", "fetchDisturbDetailData startTime = " + h55.t(startTime, "yyy-MMM-dd HH:mm") + ", endTime = " + h55.t(endTime, "yyy-MMM-dd HH:mm"));
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.mSsoid);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setGroupUnitType(1);
        dataReadOption.setDataTable(1042);
        ocd<List<DisturbSleep>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(b.i).n0(c.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<CommonBackBean> e(int groupUnitType, long startTime, long endTime) {
        jd6.c("DisturbRepository", "fetchDisturbStatData start, groupUnitType = " + groupUnitType + ", startTime = " + op9.d(startTime, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(endTime, "yyyMMMdd HH:mm"));
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.mSsoid);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setGroupUnitType(groupUnitType);
        dataReadOption.setDataTable(1043);
        ocd<CommonBackBean> ocdVarD0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(pz8.a());
        Intrinsics.checkNotNullExpressionValue(ocdVarD0, "subscribeOn(...)");
        return ocdVarD0;
    }

    @NotNull
    public final ocd<List<SleepMainData>> f(long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.mSsoid);
        dataReadOption.setDataTable(1053);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        ocd<List<SleepMainData>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(d.i).n0(e.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<CommonBackBean> g(@NotNull List<? extends DisturbSleep> disturbSleepList) {
        Intrinsics.checkNotNullParameter(disturbSleepList, "disturbSleepList");
        ArrayList arrayList = new ArrayList(disturbSleepList);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1042);
        dataInsertOption.setDatas(arrayList);
        ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
        Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
        return ocdVarInsertSportHealthData;
    }

    @NotNull
    public final ocd<Boolean> h(@NotNull List<? extends DisturbSleepStat> statList) {
        Intrinsics.checkNotNullParameter(statList, "statList");
        ArrayList arrayList = new ArrayList(statList);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1043);
        dataInsertOption.setDatas(arrayList);
        ocd<Boolean> ocdVarN0 = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(f.i).n0(g.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    public final void i(@NotNull Set<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        StringBuilder sb = new StringBuilder();
        for (String str : packageNames) {
            if (sb.length() > 0) {
                sb.append(Consistents.CONTACT_DOS);
            }
            sb.append(str);
        }
        AppTypeReqBody appTypeReqBody = new AppTypeReqBody();
        appTypeReqBody.setPkgNames(sb.toString());
        jd6.c("DisturbRepository", "queryAppPackageList : " + appTypeReqBody);
        ((mc6) k3h.b(mc6.class)).a(appTypeReqBody).D0(pz8.a()).subscribe(new h());
    }

    public final void j(final List<? extends AppTypeRspItem> datum) {
        for (AppTypeRspItem appTypeRspItem : datum) {
            appTypeRspItem.setSecondCategoryId(jl0.b(appTypeRspItem.getSecondCategoryId()));
        }
        jd6.c("DisturbRepository", "saveAppTypeData new data size = " + datum.size());
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ne6
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                oe6.k(datum, addVar);
            }
        }).D0(pz8.a()).h0(oc0.b()).b(i.i, j.i);
    }
}
