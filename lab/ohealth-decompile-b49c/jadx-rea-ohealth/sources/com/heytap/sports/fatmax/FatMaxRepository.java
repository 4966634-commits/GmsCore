package com.heytap.sports.fatmax;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.metric.MetricData;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.text.GsonUtil;
import com.oplus.aiunit.vision.FatMaxTrendPageData;
import com.oplus.aiunit.vision.FatMaxTrendPoint;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.yg7;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\tJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0019\u0010\u0018J&\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b \u0010\u001fJ\u0018\u0010!\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b!\u0010\u001fJ\u0018\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&J+\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00062\u0006\u0010\"\u001a\u00020\u00122\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/heytap/sports/fatmax/FatMaxRepository;", "", "<init>", "()V", "", "endTime", "", "Lcom/heytap/databaseengine/model/MetadataUnit;", "k", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "page", "Ljava/time/LocalDate;", "anchor", "Lcom/oplus/aiunit/vision/ii7;", "o", "(Lcom/heytap/sports/fatmax/FatMaxTrendPage;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startTime", "", DataCollection.COUNT, "sortOrder", "f", "(JJIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "date", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "n", "year", "q", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/time/LocalDate;)J", "daily", "Lcom/oplus/aiunit/vision/ji7;", "r", "(ILjava/util/List;)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxRepository.kt\ncom/heytap/sports/fatmax/FatMaxRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,304:1\n1563#2:305\n1634#2,3:306\n295#2,2:309\n295#2,2:311\n1563#2:313\n1634#2,3:314\n774#2:317\n865#2,2:318\n774#2:320\n865#2,2:321\n1563#2:323\n1634#2,3:324\n774#2:327\n865#2,2:328\n774#2:330\n865#2,2:331\n1491#2:333\n1516#2,3:334\n1519#2,3:344\n1617#2,9:347\n1869#2:356\n1563#2:357\n1634#2,3:358\n1870#2:362\n1626#2:363\n808#2,11:364\n774#2:375\n865#2,2:376\n1563#2:378\n1634#2,3:379\n1563#2:382\n1634#2,3:383\n382#3,7:337\n1#4:361\n*S KotlinDebug\n*F\n+ 1 FatMaxRepository.kt\ncom/heytap/sports/fatmax/FatMaxRepository\n*L\n88#1:305\n88#1:306,3\n89#1:309,2\n90#1:311,2\n113#1:313\n113#1:314,3\n114#1:317\n114#1:318,2\n115#1:320\n115#1:321,2\n145#1:323\n145#1:324,3\n146#1:327\n146#1:328,2\n147#1:330\n147#1:331,2\n185#1:333\n185#1:334,3\n185#1:344,3\n186#1:347,9\n186#1:356\n190#1:357\n190#1:358,3\n186#1:362\n186#1:363\n220#1:364,11\n221#1:375\n221#1:376,2\n222#1:378\n222#1:379,3\n266#1:382\n266#1:383,3\n185#1:337,7\n186#1:361\n*E\n"})
/* loaded from: classes7.dex */
public final class FatMaxRepository {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FatMaxTrendPage.values().length];
            try {
                iArr[FatMaxTrendPage.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FatMaxTrendPage.WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FatMaxTrendPage.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FatMaxTrendPage.YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Object g(FatMaxRepository fatMaxRepository, long j, long j2, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return fatMaxRepository.f(j, j2, i, i2, continuation);
    }

    public static /* synthetic */ Object l(FatMaxRepository fatMaxRepository, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return fatMaxRepository.k(j, continuation);
    }

    public final long e(LocalDate date) {
        LocalDate localDateNow = LocalDate.now();
        if (date.isAfter(localDateNow)) {
            date = localDateNow;
        }
        Intrinsics.checkNotNull(date);
        return z45.f(date);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(long j, long j2, int i, int i2, @NotNull Continuation<? super List<MetadataUnit>> continuation) {
        FatMaxRepository$queryDailyLatestFatMax$1 fatMaxRepository$queryDailyLatestFatMax$1;
        List listEmptyList;
        if (continuation instanceof FatMaxRepository$queryDailyLatestFatMax$1) {
            fatMaxRepository$queryDailyLatestFatMax$1 = (FatMaxRepository$queryDailyLatestFatMax$1) continuation;
            int i3 = fatMaxRepository$queryDailyLatestFatMax$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fatMaxRepository$queryDailyLatestFatMax$1.label = i3 - Integer.MIN_VALUE;
            } else {
                fatMaxRepository$queryDailyLatestFatMax$1 = new FatMaxRepository$queryDailyLatestFatMax$1(this, continuation);
            }
        }
        Object objC = fatMaxRepository$queryDailyLatestFatMax$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = fatMaxRepository$queryDailyLatestFatMax$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(bm.a().getSsoid());
            dataReadOptionV2.setDataTable(1087);
            dataReadOptionV2.setStartTime(j);
            dataReadOptionV2.setEndTime(j2);
            dataReadOptionV2.setCount(i);
            dataReadOptionV2.setSortOrder(i2);
            dataReadOptionV2.setReadConfig(MapsKt.mapOf(TuplesKt.to(Boxing.boxInt(1), Boxing.boxInt(117))));
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            fatMaxRepository$queryDailyLatestFatMax$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            fatMaxRepository$queryDailyLatestFatMax$1.J$0 = j;
            fatMaxRepository$queryDailyLatestFatMax$1.J$1 = j2;
            fatMaxRepository$queryDailyLatestFatMax$1.I$0 = i;
            fatMaxRepository$queryDailyLatestFatMax$1.I$1 = i2;
            fatMaxRepository$queryDailyLatestFatMax$1.label = 1;
            objC = qeh.c(sportHealthData, fatMaxRepository$queryDailyLatestFatMax$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = fatMaxRepository$queryDailyLatestFatMax$1.I$0;
            j2 = fatMaxRepository$queryDailyLatestFatMax$1.J$1;
            j = fatMaxRepository$queryDailyLatestFatMax$1.J$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (commonBackBean.getErrorCode() == 0) {
            Object obj = commonBackBean.getObj();
            listEmptyList = null;
            List list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof MetricData) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    if (((MetricData) obj3).getType() == 1) {
                        arrayList2.add(obj3);
                    }
                }
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(yg7.d((MetricData) it.next()));
                }
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        f2b.o("FatMaxRepository", ml0.n() ? "queryDailyLatestFatMax:" + commonBackBean.getErrorCode() + " [" + j + "-" + j2 + "] count=" + i + " " + GsonUtil.e(listEmptyList) : "queryDailyLatestFatMax:" + commonBackBean.getErrorCode() + " size=" + listEmptyList.size());
        return listEmptyList;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(LocalDate localDate, Continuation<? super FatMaxTrendPageData> continuation) {
        FatMaxRepository$queryDayTrendPageData$1 fatMaxRepository$queryDayTrendPageData$1;
        LocalDate localDate2;
        Object next;
        Object next2;
        if (continuation instanceof FatMaxRepository$queryDayTrendPageData$1) {
            fatMaxRepository$queryDayTrendPageData$1 = (FatMaxRepository$queryDayTrendPageData$1) continuation;
            int i = fatMaxRepository$queryDayTrendPageData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fatMaxRepository$queryDayTrendPageData$1.label = i - Integer.MIN_VALUE;
            } else {
                fatMaxRepository$queryDayTrendPageData$1 = new FatMaxRepository$queryDayTrendPageData$1(this, continuation);
            }
        }
        FatMaxRepository$queryDayTrendPageData$1 fatMaxRepository$queryDayTrendPageData$12 = fatMaxRepository$queryDayTrendPageData$1;
        Object objG = fatMaxRepository$queryDayTrendPageData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fatMaxRepository$queryDayTrendPageData$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            LocalDate localDateNow = LocalDate.now();
            if (localDate.isAfter(localDateNow)) {
                f2b.o("FatMaxRepository", "queryDayTrendPageData skip future date=" + localDate);
                return new FatMaxTrendPageData(null, null, null, 7, null);
            }
            LocalDate localDateMinusDays = localDate.minusDays(1L);
            Intrinsics.checkNotNull(localDateMinusDays);
            long jN = z45.n(localDateMinusDays);
            long jE = e(localDate);
            fatMaxRepository$queryDayTrendPageData$12.L$0 = localDate;
            fatMaxRepository$queryDayTrendPageData$12.L$1 = SpillingKt.nullOutSpilledVariable(localDateNow);
            fatMaxRepository$queryDayTrendPageData$12.L$2 = localDateMinusDays;
            fatMaxRepository$queryDayTrendPageData$12.label = 1;
            objG = g(this, jN, jE, 0, 0, fatMaxRepository$queryDayTrendPageData$12, 12, null);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            localDate2 = localDateMinusDays;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            localDate2 = (LocalDate) fatMaxRepository$queryDayTrendPageData$12.L$2;
            localDate = (LocalDate) fatMaxRepository$queryDayTrendPageData$12.L$0;
            ResultKt.throwOnFailure(objG);
        }
        Iterable iterable = (Iterable) objG;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(yg7.e((MetadataUnit) it.next()));
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (Intrinsics.areEqual(((FatMaxTrendPoint) next).getDate(), localDate)) {
                break;
            }
        }
        FatMaxTrendPoint fatMaxTrendPoint = (FatMaxTrendPoint) next;
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            if (Intrinsics.areEqual(((FatMaxTrendPoint) next2).getDate(), localDate2)) {
                break;
            }
        }
        FatMaxTrendPoint fatMaxTrendPoint2 = (FatMaxTrendPoint) next2;
        FatMaxTrendPageData fatMaxTrendPageData = new FatMaxTrendPageData(CollectionsKt.listOfNotNull(fatMaxTrendPoint), fatMaxTrendPoint != null ? Boxing.boxInt(fatMaxTrendPoint.getHr()) : null, fatMaxTrendPoint2 != null ? Boxing.boxInt(fatMaxTrendPoint2.getHr()) : null);
        f2b.o("FatMaxRepository", "queryDayTrendPageData date=" + localDate + " current=" + fatMaxTrendPoint + " compare=" + fatMaxTrendPoint2);
        return fatMaxTrendPageData;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(long j, long j2, @NotNull Continuation<? super Set<LocalDate>> continuation) {
        FatMaxRepository$queryDaysWithFatMax$1 fatMaxRepository$queryDaysWithFatMax$1;
        if (continuation instanceof FatMaxRepository$queryDaysWithFatMax$1) {
            fatMaxRepository$queryDaysWithFatMax$1 = (FatMaxRepository$queryDaysWithFatMax$1) continuation;
            int i = fatMaxRepository$queryDaysWithFatMax$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fatMaxRepository$queryDaysWithFatMax$1.label = i - Integer.MIN_VALUE;
            } else {
                fatMaxRepository$queryDaysWithFatMax$1 = new FatMaxRepository$queryDaysWithFatMax$1(this, continuation);
            }
        }
        FatMaxRepository$queryDaysWithFatMax$1 fatMaxRepository$queryDaysWithFatMax$12 = fatMaxRepository$queryDaysWithFatMax$1;
        Object objF = fatMaxRepository$queryDaysWithFatMax$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fatMaxRepository$queryDaysWithFatMax$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            fatMaxRepository$queryDaysWithFatMax$12.J$0 = j;
            fatMaxRepository$queryDaysWithFatMax$12.J$1 = j2;
            fatMaxRepository$queryDaysWithFatMax$12.label = 1;
            objF = f(j, j2, 0, 0, fatMaxRepository$queryDaysWithFatMax$12);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        Iterable iterable = (Iterable) objF;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(z45.t(((MetadataUnit) it.next()).getStartTimestamp()));
        }
        return CollectionsKt.toSet(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@NotNull Continuation<? super Long> continuation) {
        FatMaxRepository$queryEarliestFatMaxTime$1 fatMaxRepository$queryEarliestFatMaxTime$1;
        if (continuation instanceof FatMaxRepository$queryEarliestFatMaxTime$1) {
            fatMaxRepository$queryEarliestFatMaxTime$1 = (FatMaxRepository$queryEarliestFatMaxTime$1) continuation;
            int i = fatMaxRepository$queryEarliestFatMaxTime$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fatMaxRepository$queryEarliestFatMaxTime$1.label = i - Integer.MIN_VALUE;
            } else {
                fatMaxRepository$queryEarliestFatMaxTime$1 = new FatMaxRepository$queryEarliestFatMaxTime$1(this, continuation);
            }
        }
        FatMaxRepository$queryEarliestFatMaxTime$1 fatMaxRepository$queryEarliestFatMaxTime$12 = fatMaxRepository$queryEarliestFatMaxTime$1;
        Object objF = fatMaxRepository$queryEarliestFatMaxTime$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fatMaxRepository$queryEarliestFatMaxTime$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            long jCurrentTimeMillis = System.currentTimeMillis();
            fatMaxRepository$queryEarliestFatMaxTime$12.label = 1;
            objF = f(0L, jCurrentTimeMillis, 1, 0, fatMaxRepository$queryEarliestFatMaxTime$12);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        MetadataUnit metadataUnit = (MetadataUnit) CollectionsKt.firstOrNull((List) objF);
        if (metadataUnit != null) {
            return Boxing.boxLong(metadataUnit.getStartTimestamp());
        }
        return null;
    }

    @Nullable
    public final Object k(long j, @NotNull Continuation<? super List<MetadataUnit>> continuation) {
        return f(0L, j, 2, 1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(@NotNull Continuation<? super LocalDate> continuation) {
        FatMaxRepository$queryLatestFatMaxDate$1 fatMaxRepository$queryLatestFatMaxDate$1;
        if (continuation instanceof FatMaxRepository$queryLatestFatMaxDate$1) {
            fatMaxRepository$queryLatestFatMaxDate$1 = (FatMaxRepository$queryLatestFatMaxDate$1) continuation;
            int i = fatMaxRepository$queryLatestFatMaxDate$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fatMaxRepository$queryLatestFatMaxDate$1.label = i - Integer.MIN_VALUE;
            } else {
                fatMaxRepository$queryLatestFatMaxDate$1 = new FatMaxRepository$queryLatestFatMaxDate$1(this, continuation);
            }
        }
        FatMaxRepository$queryLatestFatMaxDate$1 fatMaxRepository$queryLatestFatMaxDate$12 = fatMaxRepository$queryLatestFatMaxDate$1;
        Object objF = fatMaxRepository$queryLatestFatMaxDate$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fatMaxRepository$queryLatestFatMaxDate$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            long jCurrentTimeMillis = System.currentTimeMillis();
            fatMaxRepository$queryLatestFatMaxDate$12.label = 1;
            objF = f(0L, jCurrentTimeMillis, 1, 1, fatMaxRepository$queryLatestFatMaxDate$12);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        MetadataUnit metadataUnit = (MetadataUnit) CollectionsKt.firstOrNull((List) objF);
        if (metadataUnit != null) {
            return z45.t(metadataUnit.getStartTimestamp());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(LocalDate localDate, Continuation<? super FatMaxTrendPageData> continuation) {
        FatMaxRepository$queryMonthTrendPageData$1 fatMaxRepository$queryMonthTrendPageData$1;
        YearMonth yearMonth;
        LocalDate localDate2;
        LocalDate localDate3;
        LocalDate localDate4;
        if (continuation instanceof FatMaxRepository$queryMonthTrendPageData$1) {
            fatMaxRepository$queryMonthTrendPageData$1 = (FatMaxRepository$queryMonthTrendPageData$1) continuation;
            int i = fatMaxRepository$queryMonthTrendPageData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fatMaxRepository$queryMonthTrendPageData$1.label = i - Integer.MIN_VALUE;
            } else {
                fatMaxRepository$queryMonthTrendPageData$1 = new FatMaxRepository$queryMonthTrendPageData$1(this, continuation);
            }
        }
        FatMaxRepository$queryMonthTrendPageData$1 fatMaxRepository$queryMonthTrendPageData$12 = fatMaxRepository$queryMonthTrendPageData$1;
        Object objG = fatMaxRepository$queryMonthTrendPageData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fatMaxRepository$queryMonthTrendPageData$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            LocalDate localDateNow = LocalDate.now();
            YearMonth yearMonthFrom = YearMonth.from(localDate);
            YearMonth yearMonthFrom2 = YearMonth.from(localDateNow);
            if (yearMonthFrom.isAfter(yearMonthFrom2)) {
                f2b.o("FatMaxRepository", "queryMonthTrendPageData skip future month=" + yearMonthFrom);
                return new FatMaxTrendPageData(null, null, null, 7, null);
            }
            LocalDate localDateAtDay = yearMonthFrom.atDay(1);
            LocalDate localDateAtEndOfMonth = yearMonthFrom.atEndOfMonth();
            YearMonth yearMonthMinusMonths = yearMonthFrom.minusMonths(1L);
            LocalDate localDateAtDay2 = yearMonthMinusMonths.atDay(1);
            Intrinsics.checkNotNull(localDateAtEndOfMonth);
            Intrinsics.checkNotNull(localDateNow);
            LocalDate localDate5 = (LocalDate) ComparisonsKt.minOf(localDateAtEndOfMonth, localDateNow);
            Intrinsics.checkNotNull(localDateAtDay2);
            long jN = z45.n(localDateAtDay2);
            long jE = e(localDateAtEndOfMonth);
            fatMaxRepository$queryMonthTrendPageData$12.L$0 = SpillingKt.nullOutSpilledVariable(localDate);
            fatMaxRepository$queryMonthTrendPageData$12.L$1 = SpillingKt.nullOutSpilledVariable(localDateNow);
            fatMaxRepository$queryMonthTrendPageData$12.L$2 = yearMonthFrom;
            fatMaxRepository$queryMonthTrendPageData$12.L$3 = SpillingKt.nullOutSpilledVariable(yearMonthFrom2);
            fatMaxRepository$queryMonthTrendPageData$12.L$4 = localDateAtDay;
            fatMaxRepository$queryMonthTrendPageData$12.L$5 = SpillingKt.nullOutSpilledVariable(localDateAtEndOfMonth);
            fatMaxRepository$queryMonthTrendPageData$12.L$6 = SpillingKt.nullOutSpilledVariable(yearMonthMinusMonths);
            fatMaxRepository$queryMonthTrendPageData$12.L$7 = localDateAtDay2;
            fatMaxRepository$queryMonthTrendPageData$12.L$8 = localDate5;
            fatMaxRepository$queryMonthTrendPageData$12.label = 1;
            objG = g(this, jN, jE, 0, 0, fatMaxRepository$queryMonthTrendPageData$12, 12, null);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            yearMonth = yearMonthFrom;
            localDate2 = localDateAtDay;
            localDate3 = localDateAtDay2;
            localDate4 = localDate5;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            localDate4 = (LocalDate) fatMaxRepository$queryMonthTrendPageData$12.L$8;
            localDate3 = (LocalDate) fatMaxRepository$queryMonthTrendPageData$12.L$7;
            localDate2 = (LocalDate) fatMaxRepository$queryMonthTrendPageData$12.L$4;
            yearMonth = (YearMonth) fatMaxRepository$queryMonthTrendPageData$12.L$2;
            ResultKt.throwOnFailure(objG);
        }
        Iterable iterable = (Iterable) objG;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(yg7.e((MetadataUnit) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Intrinsics.checkNotNull(localDate4);
            LocalDate date = ((FatMaxTrendPoint) obj).getDate();
            if (date.compareTo(localDate2) >= 0 && date.compareTo(localDate4) <= 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            Intrinsics.checkNotNull(localDate2);
            if (RangesKt.rangeUntil(localDate3, localDate2).contains(((FatMaxTrendPoint) obj2).getDate())) {
                arrayList3.add(obj2);
            }
        }
        FatMaxTrendPageData fatMaxTrendPageData = new FatMaxTrendPageData(arrayList2, yg7.c(arrayList2), yg7.c(arrayList3));
        f2b.o("FatMaxRepository", "queryMonthTrendPageData month=" + yearMonth + " size=" + arrayList2.size() + " currentAvg=" + fatMaxTrendPageData.getEvaluateCurrentHr() + " compareAvg=" + fatMaxTrendPageData.getEvaluateCompareHr());
        return fatMaxTrendPageData;
    }

    @Nullable
    public final Object o(@NotNull FatMaxTrendPage fatMaxTrendPage, @NotNull LocalDate localDate, @NotNull Continuation<? super FatMaxTrendPageData> continuation) {
        int i = b.$EnumSwitchMapping$0[fatMaxTrendPage.ordinal()];
        if (i == 1) {
            return h(localDate, continuation);
        }
        if (i == 2) {
            return p(localDate, continuation);
        }
        if (i == 3) {
            return n(localDate, continuation);
        }
        if (i == 4) {
            return q(localDate.getYear(), continuation);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(LocalDate localDate, Continuation<? super FatMaxTrendPageData> continuation) {
        FatMaxRepository$queryWeekTrendPageData$1 fatMaxRepository$queryWeekTrendPageData$1;
        LocalDate localDate2;
        LocalDate localDate3;
        LocalDate localDate4;
        if (continuation instanceof FatMaxRepository$queryWeekTrendPageData$1) {
            fatMaxRepository$queryWeekTrendPageData$1 = (FatMaxRepository$queryWeekTrendPageData$1) continuation;
            int i = fatMaxRepository$queryWeekTrendPageData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fatMaxRepository$queryWeekTrendPageData$1.label = i - Integer.MIN_VALUE;
            } else {
                fatMaxRepository$queryWeekTrendPageData$1 = new FatMaxRepository$queryWeekTrendPageData$1(this, continuation);
            }
        }
        FatMaxRepository$queryWeekTrendPageData$1 fatMaxRepository$queryWeekTrendPageData$12 = fatMaxRepository$queryWeekTrendPageData$1;
        Object objG = fatMaxRepository$queryWeekTrendPageData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fatMaxRepository$queryWeekTrendPageData$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            LocalDate localDateNow = LocalDate.now();
            LocalDate localDateK = z45.k(localDate);
            Intrinsics.checkNotNull(localDateNow);
            if (localDateK.isAfter(z45.k(localDateNow))) {
                f2b.o("FatMaxRepository", "queryWeekTrendPageData skip future week=" + localDateK);
                return new FatMaxTrendPageData(null, null, null, 7, null);
            }
            LocalDate localDatePlusDays = localDateK.plusDays(6L);
            LocalDate localDateMinusWeeks = localDateK.minusWeeks(1L);
            Intrinsics.checkNotNull(localDatePlusDays);
            LocalDate localDate5 = (LocalDate) ComparisonsKt.minOf(localDatePlusDays, localDateNow);
            Intrinsics.checkNotNull(localDateMinusWeeks);
            long jN = z45.n(localDateMinusWeeks);
            long jE = e(localDatePlusDays);
            fatMaxRepository$queryWeekTrendPageData$12.L$0 = SpillingKt.nullOutSpilledVariable(localDate);
            fatMaxRepository$queryWeekTrendPageData$12.L$1 = SpillingKt.nullOutSpilledVariable(localDateNow);
            fatMaxRepository$queryWeekTrendPageData$12.L$2 = localDateK;
            fatMaxRepository$queryWeekTrendPageData$12.L$3 = SpillingKt.nullOutSpilledVariable(localDatePlusDays);
            fatMaxRepository$queryWeekTrendPageData$12.L$4 = localDateMinusWeeks;
            fatMaxRepository$queryWeekTrendPageData$12.L$5 = localDate5;
            fatMaxRepository$queryWeekTrendPageData$12.label = 1;
            objG = g(this, jN, jE, 0, 0, fatMaxRepository$queryWeekTrendPageData$12, 12, null);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            localDate2 = localDateK;
            localDate3 = localDateMinusWeeks;
            localDate4 = localDate5;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            localDate4 = (LocalDate) fatMaxRepository$queryWeekTrendPageData$12.L$5;
            localDate3 = (LocalDate) fatMaxRepository$queryWeekTrendPageData$12.L$4;
            localDate2 = (LocalDate) fatMaxRepository$queryWeekTrendPageData$12.L$2;
            ResultKt.throwOnFailure(objG);
        }
        Iterable iterable = (Iterable) objG;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(yg7.e((MetadataUnit) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Intrinsics.checkNotNull(localDate4);
            LocalDate date = ((FatMaxTrendPoint) obj).getDate();
            if (date.compareTo(localDate2) >= 0 && date.compareTo(localDate4) <= 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            Intrinsics.checkNotNull(localDate2);
            if (RangesKt.rangeUntil(localDate3, localDate2).contains(((FatMaxTrendPoint) obj2).getDate())) {
                arrayList3.add(obj2);
            }
        }
        FatMaxTrendPageData fatMaxTrendPageData = new FatMaxTrendPageData(arrayList2, yg7.c(arrayList2), yg7.c(arrayList3));
        f2b.o("FatMaxRepository", "queryWeekTrendPageData week=" + localDate2 + " size=" + arrayList2.size() + " currentAvg=" + fatMaxTrendPageData.getEvaluateCurrentHr() + " compareAvg=" + fatMaxTrendPageData.getEvaluateCompareHr());
        return fatMaxTrendPageData;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(int i, Continuation<? super FatMaxTrendPageData> continuation) {
        FatMaxRepository$queryYearTrendPageData$1 fatMaxRepository$queryYearTrendPageData$1;
        FatMaxRepository fatMaxRepository;
        if (continuation instanceof FatMaxRepository$queryYearTrendPageData$1) {
            fatMaxRepository$queryYearTrendPageData$1 = (FatMaxRepository$queryYearTrendPageData$1) continuation;
            int i2 = fatMaxRepository$queryYearTrendPageData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fatMaxRepository$queryYearTrendPageData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                fatMaxRepository$queryYearTrendPageData$1 = new FatMaxRepository$queryYearTrendPageData$1(this, continuation);
            }
        }
        FatMaxRepository$queryYearTrendPageData$1 fatMaxRepository$queryYearTrendPageData$12 = fatMaxRepository$queryYearTrendPageData$1;
        Object objG = fatMaxRepository$queryYearTrendPageData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fatMaxRepository$queryYearTrendPageData$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objG);
            LocalDate localDateOf = LocalDate.of(i, 1, 1);
            LocalDate localDateOf2 = LocalDate.of(i, 12, 31);
            Intrinsics.checkNotNull(localDateOf);
            long jN = z45.n(localDateOf);
            Intrinsics.checkNotNull(localDateOf2);
            long jE = e(localDateOf2);
            fatMaxRepository$queryYearTrendPageData$12.L$0 = SpillingKt.nullOutSpilledVariable(localDateOf);
            fatMaxRepository$queryYearTrendPageData$12.L$1 = SpillingKt.nullOutSpilledVariable(localDateOf2);
            fatMaxRepository$queryYearTrendPageData$12.I$0 = i;
            fatMaxRepository$queryYearTrendPageData$12.label = 1;
            fatMaxRepository = this;
            objG = g(fatMaxRepository, jN, jE, 0, 0, fatMaxRepository$queryYearTrendPageData$12, 12, null);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = fatMaxRepository$queryYearTrendPageData$12.I$0;
            ResultKt.throwOnFailure(objG);
            fatMaxRepository = this;
        }
        List<FatMaxTrendPoint> listR = fatMaxRepository.r(i, (List) objG);
        FatMaxTrendPageData fatMaxTrendPageData = new FatMaxTrendPageData(listR, null, null, 6, null);
        f2b.o("FatMaxRepository", "queryYearTrendPageData year=" + i + " chartSize=" + listR.size());
        return fatMaxTrendPageData;
    }

    public final List<FatMaxTrendPoint> r(int year, List<MetadataUnit> daily) {
        FatMaxTrendPoint fatMaxTrendPoint;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : daily) {
            YearMonth yearMonthFrom = YearMonth.from(z45.t(((MetadataUnit) obj).getStartTimestamp()));
            Object arrayList = linkedHashMap.get(yearMonthFrom);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(yearMonthFrom, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        IntRange intRange = new IntRange(1, 12);
        ArrayList arrayList2 = new ArrayList();
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            YearMonth yearMonthOf = YearMonth.of(year, ((IntIterator) it).nextInt());
            List listEmptyList = (List) linkedHashMap.get(yearMonthOf);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty()) {
                fatMaxTrendPoint = null;
            } else {
                List list = listEmptyList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Double.valueOf(((MetadataUnit) it2.next()).getValue()));
                }
                double dAverageOfDouble = CollectionsKt.averageOfDouble(arrayList3);
                LocalDate localDateAtDay = yearMonthOf.atDay(1);
                Intrinsics.checkNotNullExpressionValue(localDateAtDay, "atDay(...)");
                long jN = z45.n(localDateAtDay);
                int iRoundToInt = MathKt.roundToInt(dAverageOfDouble);
                LocalDate localDateAtDay2 = yearMonthOf.atDay(1);
                Intrinsics.checkNotNullExpressionValue(localDateAtDay2, "atDay(...)");
                fatMaxTrendPoint = new FatMaxTrendPoint(jN, iRoundToInt, localDateAtDay2);
            }
            if (fatMaxTrendPoint != null) {
                arrayList2.add(fatMaxTrendPoint);
            }
        }
        return arrayList2;
    }
}
