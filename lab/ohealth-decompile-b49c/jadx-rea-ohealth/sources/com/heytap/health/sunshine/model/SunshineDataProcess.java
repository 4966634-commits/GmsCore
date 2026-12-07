package com.heytap.health.sunshine.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/sunshine/model/SunshineDataProcess;", "", "<init>", "()V", "", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "dataList", "", "type", "", "d", "(JJLjava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sunshineGoal", "b", "(JJLjava/util/List;I)Ljava/util/List;", "chartStat", "dataStat", "", "f", "(Lcom/heytap/databaseengine/model/sunshine/SunshineStat;Lcom/heytap/databaseengine/model/sunshine/SunshineStat;)V", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineDataProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineDataProcess.kt\ncom/heytap/health/sunshine/model/SunshineDataProcess\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,176:1\n1#2:177\n1869#3,2:178\n*S KotlinDebug\n*F\n+ 1 SunshineDataProcess.kt\ncom/heytap/health/sunshine/model/SunshineDataProcess\n*L\n156#1:178,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SunshineDataProcess {
    public final List<SunshineStat> b(long startTime, long endTime, List<SunshineStat> dataList, int sunshineGoal) {
        ArrayList arrayList = new ArrayList();
        LocalDate localDateT = z45.t(startTime);
        long jAbs = (long) (Math.abs(z45.t(endTime).toEpochDay() - localDateT.toEpochDay()) + 1);
        for (long j = 0; j < jAbs; j++) {
            SunshineStat sunshineStat = new SunshineStat(null, null, null, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 8191, null);
            LocalDate localDatePlusDays = localDateT.plusDays(j);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            sunshineStat.setDate(h55.i(z45.x(localDatePlusDays)));
            sunshineStat.setTargetDuration(sunshineGoal);
            arrayList.add(sunshineStat);
        }
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            map.put(Integer.valueOf(((SunshineStat) arrayList.get(i)).getDate()), Integer.valueOf(i));
        }
        for (SunshineStat sunshineStat2 : dataList) {
            Integer num = (Integer) map.get(Integer.valueOf(sunshineStat2.getDate()));
            if (num != null) {
                int iIntValue = num.intValue();
                if (((SunshineStat) arrayList.get(iIntValue)).getDataClient().length() == 0) {
                    arrayList.set(iIntValue, sunshineStat2);
                } else {
                    f((SunshineStat) arrayList.get(iIntValue), sunshineStat2);
                }
            }
        }
        return arrayList;
    }

    public final List<SunshineStat> c(long startTime, long endTime, List<SunshineStat> dataList, int sunshineGoal) {
        ArrayList arrayList = new ArrayList();
        LocalDate localDateO = z45.o(z45.t(startTime));
        long totalMonths = Period.between(localDateO, z45.o(z45.t(endTime))).toTotalMonths() + 1;
        for (long j = 0; j < totalMonths; j++) {
            SunshineStat sunshineStat = new SunshineStat(null, null, null, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 8191, null);
            LocalDate localDatePlusMonths = localDateO.plusMonths(j);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            sunshineStat.setDate(h55.i(z45.x(localDatePlusMonths)));
            sunshineStat.setTargetDuration(sunshineGoal);
            arrayList.add(sunshineStat);
        }
        for (SunshineStat sunshineStat2 : dataList) {
            sunshineStat2.setDate(h55.i(z45.x(z45.o(z45.t(h55.a(sunshineStat2.getDate()))))));
        }
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            map.put(Integer.valueOf(((SunshineStat) arrayList.get(i)).getDate()), Integer.valueOf(i));
        }
        for (SunshineStat sunshineStat3 : dataList) {
            Integer num = (Integer) map.get(Integer.valueOf(sunshineStat3.getDate()));
            if (num != null) {
                int iIntValue = num.intValue();
                if (((SunshineStat) arrayList.get(iIntValue)).getDataClient().length() == 0) {
                    arrayList.set(iIntValue, sunshineStat3);
                } else {
                    f((SunshineStat) arrayList.get(iIntValue), sunshineStat3);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(long j, long j2, @NotNull List<SunshineStat> list, int i, @NotNull Continuation<? super List<SunshineStat>> continuation) {
        SunshineDataProcess$insertStatEmptyData$1 sunshineDataProcess$insertStatEmptyData$1;
        if (continuation instanceof SunshineDataProcess$insertStatEmptyData$1) {
            sunshineDataProcess$insertStatEmptyData$1 = (SunshineDataProcess$insertStatEmptyData$1) continuation;
            int i2 = sunshineDataProcess$insertStatEmptyData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sunshineDataProcess$insertStatEmptyData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sunshineDataProcess$insertStatEmptyData$1 = new SunshineDataProcess$insertStatEmptyData$1(this, continuation);
            }
        }
        Object objE = sunshineDataProcess$insertStatEmptyData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sunshineDataProcess$insertStatEmptyData$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            sunshineDataProcess$insertStatEmptyData$1.L$0 = list;
            sunshineDataProcess$insertStatEmptyData$1.J$0 = j;
            sunshineDataProcess$insertStatEmptyData$1.J$1 = j2;
            sunshineDataProcess$insertStatEmptyData$1.I$0 = i;
            sunshineDataProcess$insertStatEmptyData$1.label = 1;
            objE = e(sunshineDataProcess$insertStatEmptyData$1);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = sunshineDataProcess$insertStatEmptyData$1.I$0;
            j2 = sunshineDataProcess$insertStatEmptyData$1.J$1;
            j = sunshineDataProcess$insertStatEmptyData$1.J$0;
            list = (List) sunshineDataProcess$insertStatEmptyData$1.L$0;
            ResultKt.throwOnFailure(objE);
        }
        int iIntValue = ((Number) objE).intValue();
        return i == 4 ? b(j, j2, list, iIntValue) : c(j, j2, list, iIntValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Continuation<? super Integer> continuation) {
        SunshineDataProcess$loadGoalMinutes$1 sunshineDataProcess$loadGoalMinutes$1;
        CommonBackBean commonBackBean;
        UserPreference userPreference;
        String value;
        Integer intOrNull;
        if (continuation instanceof SunshineDataProcess$loadGoalMinutes$1) {
            sunshineDataProcess$loadGoalMinutes$1 = (SunshineDataProcess$loadGoalMinutes$1) continuation;
            int i = sunshineDataProcess$loadGoalMinutes$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sunshineDataProcess$loadGoalMinutes$1.label = i - Integer.MIN_VALUE;
            } else {
                sunshineDataProcess$loadGoalMinutes$1 = new SunshineDataProcess$loadGoalMinutes$1(this, continuation);
            }
        }
        Object objC = sunshineDataProcess$loadGoalMinutes$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sunshineDataProcess$loadGoalMinutes$1.label;
        int iIntValue = 20;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objC);
                String ssoid = bm.a().getSsoid();
                if (ssoid == null || ssoid.length() == 0) {
                    return Boxing.boxInt(20);
                }
                ocd<CommonBackBean> userPreferenceNew = SportHealthDataAPI.getInstance().getUserPreferenceNew(ssoid, "NAP_SUNSHINEDURATION", "", true);
                Intrinsics.checkNotNullExpressionValue(userPreferenceNew, "getUserPreferenceNew(...)");
                sunshineDataProcess$loadGoalMinutes$1.L$0 = SpillingKt.nullOutSpilledVariable(ssoid);
                sunshineDataProcess$loadGoalMinutes$1.label = 1;
                objC = qeh.c(userPreferenceNew, sunshineDataProcess$loadGoalMinutes$1);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objC);
            }
            Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
            commonBackBean = (CommonBackBean) objC;
        } catch (Exception e) {
            f2b.g("SunshineDataProcess", "loadGoalMinutes error: " + e.getMessage());
        }
        if (commonBackBean.getErrorCode() != 0) {
            f2b.g("SunshineDataProcess", "loadGoalMinutes failed errorCode=" + commonBackBean.getErrorCode());
            return Boxing.boxInt(20);
        }
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    userPreference = null;
                    break;
                }
                Object next = it.next();
                userPreference = next instanceof UserPreference ? (UserPreference) next : null;
                if (userPreference != null) {
                    break;
                }
            }
            if (userPreference != null && (value = userPreference.getValue()) != null && (intOrNull = StringsKt.toIntOrNull(value)) != null) {
                Integer num = intOrNull.intValue() > 0 ? intOrNull : null;
                if (num != null) {
                    iIntValue = num.intValue();
                }
            }
        }
        return Boxing.boxInt(iIntValue);
    }

    public final void f(SunshineStat chartStat, SunshineStat dataStat) {
        chartStat.setTotalDuration(RangesKt.coerceAtLeast(dataStat.getTotalDuration(), chartStat.getTotalDuration()));
        if (StringsKt.contains$default((CharSequence) dataStat.getDataClient(), (CharSequence) ":", false, 2, (Object) null)) {
            chartStat.setDataClient(dataStat.getDataClient());
            if (dataStat.getTargetDuration() > 0) {
                chartStat.setTargetDuration(dataStat.getTargetDuration());
            }
        }
        chartStat.setVitaminD(chartStat.getVitaminD() + dataStat.getVitaminD());
        if (chartStat.getVitaminDIngestionTime() < dataStat.getVitaminDIngestionTime()) {
            chartStat.setVitaminDIngestion(dataStat.getVitaminDIngestion());
            chartStat.setVitaminDIngestionTime(dataStat.getVitaminDIngestionTime());
        }
        chartStat.setGoalComplete(RangesKt.coerceAtLeast(dataStat.getGoalComplete(), chartStat.getGoalComplete()));
    }
}
