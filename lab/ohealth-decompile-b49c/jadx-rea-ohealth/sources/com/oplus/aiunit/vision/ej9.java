package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\u0017B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u0005¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/ej9;", "", "", "mSsoId", "<init>", "(Ljava/lang/String;)V", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStatus;", "b", "(JJ)Lcom/oplus/aiunit/vision/ocd;", "", "groupUnitType", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "c", "(JJILcom/heytap/health/hrv/hrv/util/HrvDataType;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "()Ljava/lang/String;", "e", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ej9 {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String mSsoId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PhysicalMentalStatus> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus>");
                arrayList.addAll((List) obj);
            }
            f2b.o("HrvDataRepository", "queryHrvLineData size:" + arrayList.size() + ", :" + commonBackBean.getErrorCode());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PhysicalMentalStatus> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("HrvDataRepository", "queryHrvLineData error:" + it);
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHrvDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvDataRepository.kt\ncom/heytap/health/hrv/hrv/model/HrvDataRepository$queryHrvStatList$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1869#2,2:122\n1869#2,2:124\n*S KotlinDebug\n*F\n+ 1 HrvDataRepository.kt\ncom/heytap/health/hrv/hrv/model/HrvDataRepository$queryHrvStatList$2\n*L\n71#1:122,2\n78#1:124,2\n*E\n"})
    public static final class d<T, R> implements g98 {
        public final /* synthetic */ HrvDataType i;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[HrvDataType.values().length];
                try {
                    iArr[HrvDataType.SLEEP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HrvDataType.ALL_DAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public d(HrvDataType hrvDataType) {
            this.i = hrvDataType;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PhysicalMentalStat> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat>");
                List<PhysicalMentalStat> list = (List) obj;
                int i = a.$EnumSwitchMapping$0[this.i.ordinal()];
                if (i == 1) {
                    for (PhysicalMentalStat physicalMentalStat : list) {
                        if (physicalMentalStat.getAvgSleepHrv() > 0) {
                            arrayList.add(physicalMentalStat);
                        }
                    }
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    for (PhysicalMentalStat physicalMentalStat2 : list) {
                        if (physicalMentalStat2.getAvgHrv() > 0) {
                            arrayList.add(physicalMentalStat2);
                        }
                    }
                }
            }
            f2b.o("HrvDataRepository", "queryHrvStatList size:" + arrayList.size() + ", :" + it.getErrorCode());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T, R> implements g98 {
        public static final e<T, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PhysicalMentalStat> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("HrvDataRepository", "queryHrvStatList error:" + it);
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T, R> implements g98 {
        public static final f<T, R> i = new f<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepDayStat> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.sleepdaystat.SleepDayStat>");
                arrayList.addAll((List) obj);
            }
            f2b.o("HrvDataRepository", "querySleepDayStatList size:" + arrayList.size() + ", :" + it.getErrorCode());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T, R> implements g98 {
        public static final g<T, R> i = new g<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepDayStat> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("HrvDataRepository", "querySleepDayStatList error:" + it);
            return new ArrayList();
        }
    }

    public ej9(@NotNull String mSsoId) {
        Intrinsics.checkNotNullParameter(mSsoId, "mSsoId");
        this.mSsoId = mSsoId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getMSsoId() {
        return this.mSsoId;
    }

    @NotNull
    public final ocd<List<PhysicalMentalStatus>> b(long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.mSsoId);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(0);
        dataReadOption.setDataTable(1073);
        ocd<List<PhysicalMentalStatus>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(b.i).n0(c.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<PhysicalMentalStat>> c(long startTime, long endTime, int groupUnitType, @NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.mSsoId);
        dataReadOption.setDataTable(1074);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(0);
        dataReadOption.setGroupUnitType(groupUnitType);
        ocd<List<PhysicalMentalStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new d(hrvDataType)).n0(e.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<SleepDayStat>> d(long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.mSsoId);
        dataReadOption.setDataTable(1052);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(0);
        ocd<List<SleepDayStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(f.i).n0(g.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    public final void e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mSsoId = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ej9(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(str, "getSsoid(...)");
        }
        this(str);
    }
}
