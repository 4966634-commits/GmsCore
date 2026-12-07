package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0014J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00120\u001a0\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u0019R\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/syp;", "", "<init>", "()V", "", "groupUnitType", "", "startTime", "endTime", "", "ssoid", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/oplus/aiunit/vision/jwp;", "e", "(IJJLjava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "", "ifFill", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "f", "(IJJZLjava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "g", "c", "()Lcom/oplus/aiunit/vision/ocd;", "b", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "", "Ljava/time/LocalDate;", "d", "Lcom/oplus/aiunit/vision/iwp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/iwp;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/iwp;", "setMWristDataRegroup", "(Lcom/oplus/aiunit/vision/iwp;)V", "mWristDataRegroup", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class syp {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static String c = "WristTemperatureRepository";

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public iwp mWristDataRegroup = new iwp();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/syp$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.syp$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return syp.c;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat>");
                List list = (List) obj;
                long jF = list.isEmpty() ? Long.MIN_VALUE : wv8.a.f(((WristTemperatureStat) list.get(0)).getDate());
                return Long.valueOf(jF);
            }
            f2b.g(syp.INSTANCE.a(), "fetchLastDataTime commonBackBean.obj == null");
            return Long.valueOf(jF);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Long.MIN_VALUE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T, R> implements g98 {
        public static final d<T, R> i = new d<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WristTemperatureStat apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            WristTemperatureStat wristTemperatureStat = new WristTemperatureStat(null, null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, 0L, 0, 16351, null);
            if (commonBackBean.getObj() != null) {
                f2b.o(syp.INSTANCE.a(), "fetch wrist LastData end： errorCode " + commonBackBean.getErrorCode());
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat>");
                List list = (List) obj;
                List list2 = list;
                if (!list2.isEmpty()) {
                    int size = list2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (((WristTemperatureStat) list.get(i2)).getConfidence() != 0) {
                            return (WristTemperatureStat) list.get(i2);
                        }
                    }
                }
            }
            return wristTemperatureStat;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T, R> implements g98 {
        public static final e<T, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WristTemperatureStat apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new WristTemperatureStat(null, null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, 0L, 0, 16351, null);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T, R> implements g98 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public f(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<LocalDate, WristTemperatureStat> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            Companion companion = syp.INSTANCE;
            f2b.o(companion.a(), "fetch wrist history stat data end： errorCode " + commonBackBean.getErrorCode());
            if (commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat>");
                arrayList.addAll((List) obj);
                v2b.e(companion.a(), "wrist history stat data list is : " + arrayList);
            }
            return syp.this.getMWristDataRegroup().d(this.j, this.k, arrayList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T, R> implements g98 {
        public static final g<T, R> i = new g<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<LocalDate, WristTemperatureStat> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new LinkedHashMap();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T, R> implements g98 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public h(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<jwp> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.wristtemperature.WristTemperature>");
                arrayList.addAll((List) obj);
            }
            return syp.this.getMWristDataRegroup().c(this.j, this.k, arrayList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T, R> implements g98 {
        public static final i<T, R> i = new i<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<jwp> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T, R> implements g98 {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ syp j;
        public final /* synthetic */ long k;
        public final /* synthetic */ long l;

        public j(boolean z, syp sypVar, long j, long j2) {
            this.i = z;
            this.j = sypVar;
            this.k = j;
            this.l = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<WristTemperatureStat> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            Companion companion = syp.INSTANCE;
            f2b.o(companion.a(), "fetch wrist history stat data end： errorCode " + commonBackBean.getErrorCode());
            if (commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat>");
                arrayList.addAll((List) obj);
                v2b.e(companion.a(), "wrist history stat data list is : " + arrayList);
            }
            return this.i ? this.j.getMWristDataRegroup().e(this.k, this.l, arrayList) : arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k<T, R> implements g98 {
        public static final k<T, R> i = new k<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<WristTemperatureStat> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class l<T, R> implements g98 {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ syp j;
        public final /* synthetic */ long k;
        public final /* synthetic */ long l;

        public l(boolean z, syp sypVar, long j, long j2) {
            this.i = z;
            this.j = sypVar;
            this.k = j;
            this.l = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<WristTemperatureStat> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            Companion companion = syp.INSTANCE;
            f2b.o(companion.a(), "fetch wrist history stat data end： errorCode " + commonBackBean.getErrorCode());
            if (commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat>");
                arrayList.addAll((List) obj);
                v2b.e(companion.a(), "wrist history stat data list is : " + arrayList);
            }
            return this.i ? this.j.getMWristDataRegroup().f(this.k, this.l, arrayList) : arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class m<T, R> implements g98 {
        public static final m<T, R> i = new m<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<WristTemperatureStat> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new ArrayList();
        }
    }

    @NotNull
    public final ocd<Long> b(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME);
        dataReadOption.setEndTime(wv8.a.n(System.currentTimeMillis()));
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1064);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(0);
        ocd<Long> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(b.i).n0(c.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<WristTemperatureStat> c() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME);
        dataReadOption.setEndTime(wv8.a.n(System.currentTimeMillis()));
        dataReadOption.setDataTable(1064);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(1);
        ocd<WristTemperatureStat> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(d.i).n0(e.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<Map<LocalDate, WristTemperatureStat>> d(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        LocalDateTime localDateTimeAtStartOfDay = LocalDate.of(2023, 1, 1).with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay();
        wv8 wv8Var = wv8.a;
        long jO = wv8Var.o(localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        long jN = wv8Var.n(wv8Var.k(System.currentTimeMillis()));
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(jO);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setDataTable(1064);
        dataReadOption.setSortOrder(0);
        ocd<Map<LocalDate, WristTemperatureStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new f(jO, jN)).n0(g.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<jwp>> e(int groupUnitType, long startTime, long endTime, @NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setGroupUnitType(groupUnitType);
        dataReadOption.setDataTable(1063);
        dataReadOption.setSortOrder(0);
        if (h55.i(System.currentTimeMillis()) <= h55.i(endTime)) {
            dataReadOption.setIsParse(2);
        }
        ocd<List<jwp>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new h(startTime, endTime)).n0(i.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<WristTemperatureStat>> f(int groupUnitType, long startTime, long endTime, boolean ifFill, @NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setGroupUnitType(groupUnitType);
        dataReadOption.setDataTable(1064);
        dataReadOption.setSortOrder(0);
        ocd<List<WristTemperatureStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new j(ifFill, this, startTime, endTime)).n0(k.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<WristTemperatureStat>> g(int groupUnitType, long startTime, long endTime, boolean ifFill, @NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setGroupUnitType(groupUnitType);
        dataReadOption.setDataTable(1064);
        dataReadOption.setSortOrder(0);
        ocd<List<WristTemperatureStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new l(ifFill, this, startTime, endTime)).n0(m.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final iwp getMWristDataRegroup() {
        return this.mWristDataRegroup;
    }
}
