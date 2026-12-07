package com.heytap.sports.home;

import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.exerciseload.ExerciseLoad;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.sports.fatmax.FatMaxRepository;
import com.heytap.sports.record.list.helper.DataHelper;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.z45;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\fJ\u0019\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0018\u0010\bJ\u0019\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0019\u0010\bJ-\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\b\b\u0002\u0010!\u001a\u00020 H\u0086@¢\u0006\u0004\b\"\u0010#J2\u0010$\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00100\u00050\u00052\b\b\u0002\u0010!\u001a\u00020 H\u0086@¢\u0006\u0004\b$\u0010#J0\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010%\u001a\u00020\tH\u0086@¢\u0006\u0004\b'\u0010\u0012J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0086@¢\u0006\u0004\b(\u0010)J=\u0010.\u001a\u00020-2\u0018\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00100\u001c2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020+0\u001aH\u0002¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/heytap/sports/home/SportsHomeRepository;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ocd;", "", "sportMode", "g", "(I)Lcom/oplus/aiunit/vision/ocd;", "", "startTime", "endTime", "Lkotlin/Pair;", CmcdData.STREAMING_FORMAT_HLS, "(JJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "dataReadType", "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "f", "c", "d", "", "dataTypeMap", "", "Lcom/heytap/databaseengine/model/MetadataUnit;", "b", "(Ljava/util/Map;)Lcom/oplus/aiunit/vision/ocd;", "Ljava/util/Date;", "date", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "dayCount", "Lcom/heytap/databaseengine/model/exerciseload/ExerciseLoad;", "k", CmcdData.OBJECT_TYPE_MANIFEST, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "", "sourceList", "", TtmlNode.TAG_P, "(Ljava/util/List;Ljava/util/Map;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsHomeRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,447:1\n1869#2,2:448\n1869#2,2:450\n1869#2,2:452\n1056#2:454\n1878#2,3:455\n808#2,11:458\n*S KotlinDebug\n*F\n+ 1 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository\n*L\n137#1:448,2\n317#1:450,2\n363#1:452,2\n394#1:454\n394#1:455,3\n429#1:458,11\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsHomeRepository {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsHomeRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository$findHistoryRecords$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,447:1\n1869#2,2:448\n*S KotlinDebug\n*F\n+ 1 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository$findHistoryRecords$1\n*L\n61#1:448,2\n*E\n"})
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<TrackMetadataStat> apply(CommonBackBean commonBackBean) {
            ArrayList arrayList = new ArrayList();
            if (commonBackBean != null && commonBackBean.getObj() != null && commonBackBean.getErrorCode() == 0) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                for (T t : (List) obj) {
                    if (t instanceof TrackMetadataStat) {
                        arrayList.add(t);
                    }
                }
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsHomeRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository$findRunHighOrderDataByMap$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,447:1\n1869#2,2:448\n*S KotlinDebug\n*F\n+ 1 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository$findRunHighOrderDataByMap$1\n*L\n280#1:448,2\n*E\n"})
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<MetadataUnit> apply(CommonBackBean commonBackBean) {
            ArrayList arrayList = new ArrayList();
            if (commonBackBean != null && commonBackBean.getObj() != null && commonBackBean.getErrorCode() == 0) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<*>");
                for (T t : TypeIntrinsics.asMutableList(obj)) {
                    if (t instanceof MetadataUnit) {
                        arrayList.add(t);
                    }
                }
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T, R> implements g98 {
        public static final d<T, R> i = new d<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<TrackMetadataStat> apply(CommonBackBean commonBackBean) {
            ArrayList arrayList = new ArrayList();
            if (commonBackBean != null && commonBackBean.getErrorCode() == 0) {
                Object obj = commonBackBean.getObj();
                List list = obj instanceof List ? (List) obj : null;
                Object objFirst = list != null ? CollectionsKt.first(list) : null;
                TrackMetadataStat trackMetadataStat = objFirst instanceof TrackMetadataStat ? (TrackMetadataStat) objFirst : null;
                if (trackMetadataStat != null) {
                    arrayList.add(trackMetadataStat);
                }
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsHomeRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository$findWalkRecords$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,447:1\n1869#2,2:448\n*S KotlinDebug\n*F\n+ 1 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository$findWalkRecords$1\n*L\n255#1:448,2\n*E\n"})
    public static final class e<T, R> implements g98 {
        public static final e<T, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<TrackMetadataStat> apply(CommonBackBean commonBackBean) {
            ArrayList arrayList = new ArrayList();
            if (commonBackBean != null && commonBackBean.getObj() != null && commonBackBean.getErrorCode() == 0) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                for (T t : (List) obj) {
                    if (t instanceof TrackMetadataStat) {
                        arrayList.add(t);
                    }
                }
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T, R> implements g98 {
        public final /* synthetic */ String i;

        public f(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TrackMetadataStat apply(CommonBackBean commonBackBean) {
            if (commonBackBean == null || commonBackBean.getObj() == null) {
                return rfa.a().a(this.i);
            }
            if (commonBackBean.getErrorCode() != 0) {
                return rfa.a().a(this.i);
            }
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            Object objFirst = CollectionsKt.first((List<? extends Object>) obj);
            TrackMetadataStat trackMetadataStat = objFirst instanceof TrackMetadataStat ? (TrackMetadataStat) objFirst : null;
            return trackMetadataStat == null ? rfa.a().a(this.i) : trackMetadataStat;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T, R> implements g98 {
        public static final g<T, R> i = new g<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long apply(CommonBackBean commonBackBean) {
            long totalDistance;
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj;
                if (list.isEmpty()) {
                    f2b.g("SportsHomeRepository", "TABLE_SPORT_TRACK_STAT data == null");
                } else {
                    TrackMetadataStat trackMetadataStat = (TrackMetadataStat) CollectionsKt.firstOrNull(list);
                    totalDistance = trackMetadataStat != null ? trackMetadataStat.getTotalDistance() : 0L;
                }
            }
            return Long.valueOf(totalDistance);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsHomeRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository$queryCommonSportRecord$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,447:1\n1869#2,2:448\n*S KotlinDebug\n*F\n+ 1 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository$queryCommonSportRecord$1\n*L\n90#1:448,2\n*E\n"})
    public static final class h<T, R> implements g98 {
        public static final h<T, R> i = new h<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<TrackMetadataStat> apply(CommonBackBean commonBackBean) {
            ArrayList arrayList = new ArrayList();
            if (commonBackBean != null && commonBackBean.getObj() != null && commonBackBean.getErrorCode() == 0) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                for (T t : (List) obj) {
                    if (t instanceof TrackMetadataStat) {
                        arrayList.add(t);
                    }
                }
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SportsHomeRepository.kt\ncom/heytap/sports/home/SportsHomeRepository\n*L\n1#1,328:1\n394#2:329\n*E\n"})
    public static final class i<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Double.valueOf(-((Number) ((Pair) t).getSecond()).doubleValue()), Double.valueOf(-((Number) ((Pair) t2).getSecond()).doubleValue()));
        }
    }

    public static /* synthetic */ Object j(SportsHomeRepository sportsHomeRepository, Date date, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            date = new Date();
        }
        return sportsHomeRepository.i(date, continuation);
    }

    public static /* synthetic */ Object l(SportsHomeRepository sportsHomeRepository, long j, long j2, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return sportsHomeRepository.k(j, j2, i2, continuation);
    }

    public static /* synthetic */ Object o(SportsHomeRepository sportsHomeRepository, Date date, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            date = new Date();
        }
        return sportsHomeRepository.n(date, continuation);
    }

    @NotNull
    public final ocd<List<TrackMetadataStat>> a() {
        f2b.o("SportsHomeRepository", "findHistoryStatistic");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1041);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setSortOrder(1);
        dataReadOption.setCount(2);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(b.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    @NotNull
    public final ocd<List<MetadataUnit>> b(@NotNull Map<Integer, Integer> dataTypeMap) {
        Intrinsics.checkNotNullParameter(dataTypeMap, "dataTypeMap");
        f2b.o("SportsHomeRepository", "findRunHighOrderDataByMap");
        DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
        dataReadOptionV2.setSsoid(bm.a().getSsoid());
        dataReadOptionV2.setDataTable(1065);
        dataReadOptionV2.setReadSportMode(100);
        dataReadOptionV2.setGroupUnitType(1);
        dataReadOptionV2.setStartTime(0L);
        dataReadOptionV2.setEndTime(System.currentTimeMillis());
        dataReadOptionV2.setSortOrder(1);
        dataReadOptionV2.setCount(2);
        dataReadOptionV2.setReadConfig(dataTypeMap);
        dataReadOptionV2.setReadValidCountData(true);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2).e0(c.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    @NotNull
    public final ocd<List<TrackMetadataStat>> c() {
        f2b.o("SportsHomeRepository", "findHistoryStatistic");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1041);
        dataReadOption.setReadSportMode(100);
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setSortOrder(1);
        dataReadOption.setCount(1);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(d.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    @NotNull
    public final ocd<List<TrackMetadataStat>> d() {
        f2b.o("SportsHomeRepository", "findHistoryStatistic");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1041);
        dataReadOption.setReadSportMode(101);
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setSortOrder(1);
        dataReadOption.setCount(2);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(e.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    @NotNull
    public final ocd<TrackMetadataStat> e(@NotNull String dataReadType) {
        Intrinsics.checkNotNullParameter(dataReadType, "dataReadType");
        f2b.o("SportsHomeRepository", "get best record");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setReadSportMode(100);
        dataReadOption.setDataTable(1041);
        dataReadOption.setDataReadType(dataReadType);
        dataReadOption.setGroupUnitType(8);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new f(dataReadType));
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    @NotNull
    public final ocd<Long> f(int sportMode) {
        f2b.c("SportsHomeRepository", "getTotalMileage");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setReadSportMode(sportMode);
        dataReadOption.setDataTable(1041);
        dataReadOption.setGroupUnitType(8);
        dataReadOption.setSortOrder(1);
        dataReadOption.setCount(1);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(g.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    @NotNull
    public final ocd<List<TrackMetadataStat>> g(int sportMode) {
        f2b.o("SportsHomeRepository", "findCommonSportRecord");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1041);
        dataReadOption.setReadSportMode(sportMode);
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setSortOrder(1);
        dataReadOption.setCount(2);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(h.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(long j, long j2, int i2, @NotNull Continuation<? super Pair<Integer, Integer>> continuation) {
        SportsHomeRepository$queryCommonSportTotalStatByTimeRange$1 sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1;
        int i3;
        if (continuation instanceof SportsHomeRepository$queryCommonSportTotalStatByTimeRange$1) {
            sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1 = (SportsHomeRepository$queryCommonSportTotalStatByTimeRange$1) continuation;
            int i4 = sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1.label = i4 - Integer.MIN_VALUE;
            } else {
                sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1 = new SportsHomeRepository$queryCommonSportTotalStatByTimeRange$1(this, continuation);
            }
        }
        Object objWithContext = sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            SportsHomeRepository$queryCommonSportTotalStatByTimeRange$dataList$1 sportsHomeRepository$queryCommonSportTotalStatByTimeRange$dataList$1 = new SportsHomeRepository$queryCommonSportTotalStatByTimeRange$dataList$1(i2, j, j2, null);
            sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1.J$0 = j;
            sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1.J$1 = j2;
            sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1.I$0 = i2;
            sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, sportsHomeRepository$queryCommonSportTotalStatByTimeRange$dataList$1, sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            i3 = i2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = sportsHomeRepository$queryCommonSportTotalStatByTimeRange$1.I$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        int value = 0;
        int value2 = 0;
        int value3 = 0;
        int value4 = 0;
        for (MetadataUnit metadataUnit : (List) objWithContext) {
            switch (metadataUnit.getType()) {
                case 600027:
                    value = (int) metadataUnit.getValue();
                    break;
                case 600028:
                    value4 = (int) metadataUnit.getValue();
                    break;
                case 600030:
                    value2 = (int) metadataUnit.getValue();
                    break;
                case 600032:
                    value3 = (int) metadataUnit.getValue();
                    break;
            }
        }
        return (i3 == 36 || i3 == 104) ? TuplesKt.to(Boxing.boxInt(value), Boxing.boxInt(value2)) : i3 != 908 ? TuplesKt.to(Boxing.boxInt(value2), Boxing.boxInt(value4)) : TuplesKt.to(Boxing.boxInt(value3), Boxing.boxInt(value2));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(@NotNull Date date, @NotNull Continuation<? super List<Integer>> continuation) {
        SportsHomeRepository$queryCurrentMonthCalendar$1 sportsHomeRepository$queryCurrentMonthCalendar$1;
        Calendar calendar;
        if (continuation instanceof SportsHomeRepository$queryCurrentMonthCalendar$1) {
            sportsHomeRepository$queryCurrentMonthCalendar$1 = (SportsHomeRepository$queryCurrentMonthCalendar$1) continuation;
            int i2 = sportsHomeRepository$queryCurrentMonthCalendar$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportsHomeRepository$queryCurrentMonthCalendar$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sportsHomeRepository$queryCurrentMonthCalendar$1 = new SportsHomeRepository$queryCurrentMonthCalendar$1(this, continuation);
            }
        }
        Object obj = sportsHomeRepository$queryCurrentMonthCalendar$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportsHomeRepository$queryCurrentMonthCalendar$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(date);
            calendar2.set(11, 0);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(5, 1);
            long timeInMillis = calendar2.getTimeInMillis();
            calendar2.add(2, 1);
            calendar2.add(14, -1);
            long timeInMillis2 = calendar2.getTimeInMillis();
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(bm.a().getSsoid());
            dataReadOptionV2.setDataTable(1065);
            dataReadOptionV2.setReadSportMode(-2);
            dataReadOptionV2.setGroupUnitType(4);
            dataReadOptionV2.setStartTime(timeInMillis);
            dataReadOptionV2.setEndTime(timeInMillis2);
            dataReadOptionV2.setSortOrder(1);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(Boxing.boxInt(600032), Boxing.boxInt(1));
            dataReadOptionV2.setReadConfig(linkedHashMap);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            sportsHomeRepository$queryCurrentMonthCalendar$1.L$0 = SpillingKt.nullOutSpilledVariable(date);
            sportsHomeRepository$queryCurrentMonthCalendar$1.L$1 = calendar2;
            sportsHomeRepository$queryCurrentMonthCalendar$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            sportsHomeRepository$queryCurrentMonthCalendar$1.J$0 = timeInMillis;
            sportsHomeRepository$queryCurrentMonthCalendar$1.J$1 = timeInMillis2;
            sportsHomeRepository$queryCurrentMonthCalendar$1.label = 1;
            Object objC = qeh.c(sportHealthData, sportsHomeRepository$queryCurrentMonthCalendar$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            calendar = calendar2;
            obj = objC;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            calendar = (Calendar) sportsHomeRepository$queryCurrentMonthCalendar$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getObj() == null || commonBackBean.getErrorCode() != 0) {
            return CollectionsKt.emptyList();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Object obj2 = commonBackBean.getObj();
        List list = obj2 instanceof List ? (List) obj2 : null;
        if (list != null) {
            for (Object obj3 : list) {
                if (obj3 instanceof MetadataUnit) {
                    calendar.setTimeInMillis(((MetadataUnit) obj3).getStartTimestamp());
                    linkedHashSet.add(Boxing.boxInt(calendar.get(5)));
                }
            }
        }
        return CollectionsKt.toList(linkedHashSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(long j, long j2, int i2, @NotNull Continuation<? super List<ExerciseLoad>> continuation) {
        SportsHomeRepository$queryExerciseLoads$1 sportsHomeRepository$queryExerciseLoads$1;
        if (continuation instanceof SportsHomeRepository$queryExerciseLoads$1) {
            sportsHomeRepository$queryExerciseLoads$1 = (SportsHomeRepository$queryExerciseLoads$1) continuation;
            int i3 = sportsHomeRepository$queryExerciseLoads$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sportsHomeRepository$queryExerciseLoads$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sportsHomeRepository$queryExerciseLoads$1 = new SportsHomeRepository$queryExerciseLoads$1(this, continuation);
            }
        }
        Object objC = sportsHomeRepository$queryExerciseLoads$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = sportsHomeRepository$queryExerciseLoads$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(bm.a().getSsoid());
            dataReadOptionV2.setDataTable(1078);
            dataReadOptionV2.setStartTime(j);
            dataReadOptionV2.setEndTime(j2);
            dataReadOptionV2.setCount(i2);
            dataReadOptionV2.setGroupUnitType(4);
            dataReadOptionV2.setSortOrder(0);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            sportsHomeRepository$queryExerciseLoads$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            sportsHomeRepository$queryExerciseLoads$1.J$0 = j;
            sportsHomeRepository$queryExerciseLoads$1.J$1 = j2;
            sportsHomeRepository$queryExerciseLoads$1.I$0 = i2;
            sportsHomeRepository$queryExerciseLoads$1.label = 1;
            objC = qeh.c(sportHealthData, sportsHomeRepository$queryExerciseLoads$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = sportsHomeRepository$queryExerciseLoads$1.J$1;
            j = sportsHomeRepository$queryExerciseLoads$1.J$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        String str = z45.u(j) + " - " + z45.u(j2);
        f2b.o("SportsHomeRepository", "queryExerciseLoads errCode:" + commonBackBean.getErrorCode() + " " + str + " " + (list != null ? Boxing.boxInt(list.size()) : null));
        if (commonBackBean.getErrorCode() == 0 && list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof ExerciseLoad) {
                    arrayList.add(obj2);
                }
            }
            f2b.c("SportsHomeRepository", "queryExerciseLoads list[" + str + "]:\n" + arrayList);
            return arrayList;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(@NotNull Continuation<? super List<MetadataUnit>> continuation) {
        SportsHomeRepository$queryLastest2DaysFatMax$1 sportsHomeRepository$queryLastest2DaysFatMax$1;
        if (continuation instanceof SportsHomeRepository$queryLastest2DaysFatMax$1) {
            sportsHomeRepository$queryLastest2DaysFatMax$1 = (SportsHomeRepository$queryLastest2DaysFatMax$1) continuation;
            int i2 = sportsHomeRepository$queryLastest2DaysFatMax$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportsHomeRepository$queryLastest2DaysFatMax$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sportsHomeRepository$queryLastest2DaysFatMax$1 = new SportsHomeRepository$queryLastest2DaysFatMax$1(this, continuation);
            }
        }
        SportsHomeRepository$queryLastest2DaysFatMax$1 sportsHomeRepository$queryLastest2DaysFatMax$12 = sportsHomeRepository$queryLastest2DaysFatMax$1;
        Object objL = sportsHomeRepository$queryLastest2DaysFatMax$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportsHomeRepository$queryLastest2DaysFatMax$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objL);
            FatMaxRepository fatMaxRepository = new FatMaxRepository();
            sportsHomeRepository$queryLastest2DaysFatMax$12.label = 1;
            objL = FatMaxRepository.l(fatMaxRepository, 0L, sportsHomeRepository$queryLastest2DaysFatMax$12, 1, null);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objL);
        }
        return CollectionsKt.toMutableList((Collection) objL);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(@NotNull Date date, @NotNull Continuation<? super List<? extends List<Pair<Integer, Integer>>>> continuation) {
        SportsHomeRepository$queryMonthAllStatistics$1 sportsHomeRepository$queryMonthAllStatistics$1;
        char c2;
        char c3;
        int i2;
        int i3;
        LinkedHashMap linkedHashMap;
        if (continuation instanceof SportsHomeRepository$queryMonthAllStatistics$1) {
            sportsHomeRepository$queryMonthAllStatistics$1 = (SportsHomeRepository$queryMonthAllStatistics$1) continuation;
            int i4 = sportsHomeRepository$queryMonthAllStatistics$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sportsHomeRepository$queryMonthAllStatistics$1.label = i4 - Integer.MIN_VALUE;
            } else {
                sportsHomeRepository$queryMonthAllStatistics$1 = new SportsHomeRepository$queryMonthAllStatistics$1(this, continuation);
            }
        }
        Object objC = sportsHomeRepository$queryMonthAllStatistics$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = sportsHomeRepository$queryMonthAllStatistics$1.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objC);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(5, 1);
            long timeInMillis = calendar.getTimeInMillis();
            calendar.add(2, 1);
            calendar.add(14, -1);
            long timeInMillis2 = calendar.getTimeInMillis();
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            c2 = 2;
            dataReadOptionV2.setSsoid(bm.a().getSsoid());
            dataReadOptionV2.setDataTable(1065);
            dataReadOptionV2.setReadSportMode(-2);
            dataReadOptionV2.setGroupUnitType(8);
            dataReadOptionV2.setDataReadType("sport_mode_ratio");
            dataReadOptionV2.setStartTime(timeInMillis);
            dataReadOptionV2.setEndTime(timeInMillis2);
            dataReadOptionV2.setSortOrder(1);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            c3 = 0;
            i2 = 600032;
            linkedHashMap2.put(Boxing.boxInt(600030), Boxing.boxInt(1));
            linkedHashMap2.put(Boxing.boxInt(600028), Boxing.boxInt(1));
            linkedHashMap2.put(Boxing.boxInt(600032), Boxing.boxInt(1));
            dataReadOptionV2.setReadConfig(linkedHashMap2);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            sportsHomeRepository$queryMonthAllStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(date);
            sportsHomeRepository$queryMonthAllStatistics$1.L$1 = SpillingKt.nullOutSpilledVariable(calendar);
            sportsHomeRepository$queryMonthAllStatistics$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            sportsHomeRepository$queryMonthAllStatistics$1.J$0 = timeInMillis;
            sportsHomeRepository$queryMonthAllStatistics$1.J$1 = timeInMillis2;
            sportsHomeRepository$queryMonthAllStatistics$1.label = 1;
            objC = qeh.c(sportHealthData, sportsHomeRepository$queryMonthAllStatistics$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
            c2 = 2;
            c3 = 0;
            i2 = 600032;
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        Object obj = ((CommonBackBean) objC).getObj();
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            for (Object obj2 : list) {
                if (obj2 instanceof MetadataUnit) {
                    MetadataUnit metadataUnit = (MetadataUnit) obj2;
                    int iA = DataHelper.a.a(metadataUnit.getSportMode());
                    int type = metadataUnit.getType();
                    if (type == 600028) {
                        i3 = i2;
                        linkedHashMap = linkedHashMap4;
                    } else if (type != 600030) {
                        i3 = i2;
                        linkedHashMap = type != i3 ? null : linkedHashMap5;
                    } else {
                        i3 = i2;
                        linkedHashMap = linkedHashMap3;
                    }
                    if (linkedHashMap != null) {
                        Integer numBoxInt = Boxing.boxInt(iA);
                        double value = metadataUnit.getValue();
                        Double d2 = linkedHashMap.get(Boxing.boxInt(iA));
                        linkedHashMap.put(numBoxInt, Boxing.boxDouble(value + (d2 != null ? d2.doubleValue() : AudioStats.AUDIO_AMPLITUDE_NONE)));
                    }
                } else {
                    i3 = i2;
                }
                i2 = i3;
            }
        }
        ArrayList arrayList = new ArrayList();
        p(arrayList, linkedHashMap3);
        ArrayList arrayList2 = new ArrayList();
        p(arrayList2, linkedHashMap4);
        ArrayList arrayList3 = new ArrayList();
        p(arrayList3, linkedHashMap5);
        List[] listArr = new List[3];
        listArr[c3] = arrayList;
        listArr[1] = arrayList2;
        listArr[c2] = arrayList3;
        return CollectionsKt.mutableListOf(listArr);
    }

    public final void p(List<Pair<Integer, Integer>> result, Map<Integer, Double> sourceList) {
        double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        int i2 = 0;
        for (Object obj : CollectionsKt.sortedWith(MapsKt.toList(sourceList), new i())) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            if (i2 < 3) {
                result.add(TuplesKt.to(pair.getFirst(), Integer.valueOf((int) ((Number) pair.getSecond()).doubleValue())));
            } else {
                dDoubleValue += ((Number) pair.getSecond()).doubleValue();
            }
            i2 = i3;
        }
        result.add(TuplesKt.to(-2, Integer.valueOf((int) dDoubleValue)));
    }
}
