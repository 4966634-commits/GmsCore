package com.heytap.health.heartrate.viewmodel;

import android.annotation.SuppressLint;
import android.os.Trace;
import android.text.TextUtils;
import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.HeartRateWarning;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.hrnewdaycard.HeartRateReadNewDayCard;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.heartrate.viewmodel.HeartRateCardViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.a29;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.h98;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.i98;
import com.oplus.aiunit.vision.j39;
import com.oplus.aiunit.vision.m39;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nt1;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.q49;
import com.oplus.aiunit.vision.r49;
import com.oplus.aiunit.vision.rzn;
import com.oplus.aiunit.vision.sm8;
import com.oplus.aiunit.vision.u79;
import com.oplus.aiunit.vision.y29;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class HeartRateCardViewModel extends BaseViewModel {
    public final OLiveData<List<r49>> l = new OLiveData<>();
    public final OLiveData<y29> m = new OLiveData<>();
    public final OLiveData<u79> n = new OLiveData<>();
    public final OLiveData<List<q49>> o = new OLiveData<>();
    public final j39 j = new j39();
    public final m39 k = new m39();

    public static class Factory extends ViewModelProvider.NewInstanceFactory {
        @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new HeartRateCardViewModel();
        }
    }

    public static /* synthetic */ List w(List list, List list2) {
        if (list.size() > 0) {
            q49 q49Var = (q49) list.get(0);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                HeartRateWarning heartRateWarning = (HeartRateWarning) it.next();
                q49Var.c().add(heartRateWarning);
                if (heartRateWarning.getWarningType() == 1) {
                    q49Var.e().add(heartRateWarning);
                } else if (heartRateWarning.getWarningType() == 2) {
                    q49Var.d().add(heartRateWarning);
                }
            }
        }
        return list;
    }

    @SuppressLint({"CheckResult"})
    public OLiveData<List<r49>> A(final long j, final long j2, int i, final boolean z) {
        sm8.c("HeartRateCardViewModel", "fetchHeartRateDayLineData startTime:" + i55.a(j, "yyyy-MM-dd HH:mm:ss") + " endTime:" + i55.a(j2, "yyyy-MM-dd HH:mm:ss"));
        n(ocd.Y0(this.j.m(j, j2, i), this.j.l(j, j2, 4, true), this.j.o(j, j2), this.j.p(j, j2, 4), new i98() { // from class: com.oplus.aiunit.vision.o39
            @Override // com.oplus.aiunit.vision.i98
            public final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
                return this.a.M(j, j2, z, (List) obj, (List) obj2, (List) obj3, (List) obj4);
            }
        }).d(new a04() { // from class: com.oplus.aiunit.vision.p39
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.N((List) obj);
            }
        }));
        return this.l;
    }

    public OLiveData<List<r49>> B(long j, long j2, boolean z) {
        return A(j, j2, -1, z);
    }

    @SuppressLint({"CheckResult"})
    public void C(long j, final long j2, int i, final long j3, final HealthFrgType healthFrgType) {
        sm8.c("HeartRateCardViewModel", "fetchHeartRateHistoryData startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j)) + j + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j2)) + j2);
        n(ocd.X0(this.j.k(j, j2, i), this.j.o(j, j2), this.j.p(j, j2, i), new h98() { // from class: com.oplus.aiunit.vision.q39
            @Override // com.oplus.aiunit.vision.h98
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.a.O(healthFrgType, (List) obj, (List) obj2, (List) obj3);
            }
        }).d(new a04() { // from class: com.oplus.aiunit.vision.r39
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.P(j2, j3, healthFrgType, (List) obj);
            }
        }));
    }

    @SuppressLint({"CheckResult"})
    public OLiveData<List<q49>> D(long j, long j2) {
        sm8.c("HeartRateCardViewModel", "fetchHeartRateHistoryStatData startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j)) + j + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j2)) + j2);
        ocd ocdVarW0 = ocd.W0(this.j.k(j, j2, 8), this.j.o(j, j2), new mk1() { // from class: com.oplus.aiunit.vision.n39
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return HeartRateCardViewModel.w((List) obj, (List) obj2);
            }
        });
        OLiveData<List<q49>> oLiveData = this.o;
        Objects.requireNonNull(oLiveData);
        n(ocdVarW0.d(new nt1(oLiveData)));
        return this.o;
    }

    public OLiveData<y29> E() {
        return this.m;
    }

    public OLiveData<u79> F() {
        return this.n;
    }

    public u79 G(long j, long j2, u79 u79Var, HealthFrgType healthFrgType) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), zoneIdSystemDefault);
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdSystemDefault).toLocalDate().atStartOfDay();
        int totalMonths = healthFrgType == HealthFrgType.YEAR ? (int) (Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), localDateTimeOfInstant.toLocalDate().withDayOfMonth(1)).toTotalMonths() + 1) : ((int) Math.ceil((localDateTimeOfInstant.atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(zoneIdSystemDefault).toInstant().toEpochMilli()) / 86400000)) + 1;
        ArrayList arrayList = new ArrayList(totalMonths);
        for (int i = 0; i < totalMonths; i++) {
            TimeStampedCandleEntry timeStampedCandleEntry = new TimeStampedCandleEntry();
            timeStampedCandleEntry.setLow(0.0f);
            timeStampedCandleEntry.setHigh(0.0f);
            timeStampedCandleEntry.setTimestamp(healthFrgType == HealthFrgType.YEAR ? localDateTimeAtStartOfDay.plusMonths(i).atZone(zoneIdSystemDefault).toInstant().toEpochMilli() : localDateTimeAtStartOfDay.plusDays(i).atZone(zoneIdSystemDefault).toInstant().toEpochMilli());
            arrayList.add(timeStampedCandleEntry);
        }
        for (TimeStampedCandleEntry timeStampedCandleEntry2 : u79Var.f()) {
            arrayList.set((int) (healthFrgType == HealthFrgType.YEAR ? Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStampedCandleEntry2.getTimestamp()), zoneIdSystemDefault).toLocalDate().withDayOfMonth(1)).toTotalMonths() : Math.ceil((r13.atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(zoneIdSystemDefault).toInstant().toEpochMilli()) / 86400000)), timeStampedCandleEntry2);
        }
        u79Var.n(arrayList);
        ArrayList arrayList2 = new ArrayList(totalMonths);
        for (int i2 = 0; i2 < totalMonths; i2++) {
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setY(0.0f);
            timeStampedData.setTimestamp(healthFrgType == HealthFrgType.YEAR ? localDateTimeAtStartOfDay.plusMonths(i2).atZone(zoneIdSystemDefault).toInstant().toEpochMilli() : localDateTimeAtStartOfDay.plusDays(i2).atZone(zoneIdSystemDefault).toInstant().toEpochMilli());
            arrayList2.add(timeStampedData);
        }
        for (TimeStampedData timeStampedData2 : u79Var.d()) {
            arrayList2.set((int) (healthFrgType == HealthFrgType.YEAR ? Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStampedData2.getTimestamp()), zoneIdSystemDefault).toLocalDate().withDayOfMonth(1)).toTotalMonths() : Math.ceil((r13.atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(zoneIdSystemDefault).toInstant().toEpochMilli()) / 86400000)), timeStampedData2);
        }
        u79Var.k(arrayList2);
        ArrayList arrayList3 = new ArrayList(totalMonths);
        for (int i3 = 0; i3 < totalMonths; i3++) {
            TimeStampedData timeStampedData3 = new TimeStampedData();
            timeStampedData3.setY(0.0f);
            timeStampedData3.setTimestamp(healthFrgType == HealthFrgType.YEAR ? localDateTimeAtStartOfDay.plusMonths(i3).atZone(zoneIdSystemDefault).toInstant().toEpochMilli() : localDateTimeAtStartOfDay.plusDays(i3).atZone(zoneIdSystemDefault).toInstant().toEpochMilli());
            arrayList3.add(timeStampedData3);
        }
        for (TimeStampedData timeStampedData4 : u79Var.g()) {
            arrayList3.set((int) (healthFrgType == HealthFrgType.YEAR ? Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStampedData4.getTimestamp()), zoneIdSystemDefault).toLocalDate().withDayOfMonth(1)).toTotalMonths() : Math.ceil((r13.atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(zoneIdSystemDefault).toInstant().toEpochMilli()) / 86400000)), timeStampedData4);
        }
        u79Var.o(arrayList3);
        ArrayList arrayList4 = new ArrayList(totalMonths);
        for (int i4 = 0; i4 < totalMonths; i4++) {
            TimeStampedData timeStampedData5 = new TimeStampedData();
            timeStampedData5.setY(0.0f);
            timeStampedData5.setTimestamp(healthFrgType == HealthFrgType.YEAR ? localDateTimeAtStartOfDay.plusMonths(i4).atZone(zoneIdSystemDefault).toInstant().toEpochMilli() : localDateTimeAtStartOfDay.plusDays(i4).atZone(zoneIdSystemDefault).toInstant().toEpochMilli());
            arrayList4.add(timeStampedData5);
        }
        for (TimeStampedData timeStampedData6 : u79Var.e()) {
            arrayList4.set((int) (healthFrgType == HealthFrgType.YEAR ? Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStampedData6.getTimestamp()), zoneIdSystemDefault).toLocalDate().withDayOfMonth(1)).toTotalMonths() : Math.ceil((r10.atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(zoneIdSystemDefault).toInstant().toEpochMilli()) / 86400000)), timeStampedData6);
        }
        u79Var.m(arrayList4);
        return u79Var;
    }

    @NotNull
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public final List<q49> O(List<q49> list, List<HeartRateWarning> list2, List<SleepIndex> list3, HealthFrgType healthFrgType) {
        long jO;
        long epochMilli;
        for (q49 q49Var : list) {
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            if (healthFrgType == HealthFrgType.YEAR) {
                jO = LocalDateTime.ofInstant(Instant.ofEpochMilli(q49Var.o()), zoneIdSystemDefault).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
                epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(q49Var.o()), zoneIdSystemDefault).toLocalDate().with(TemporalAdjusters.lastDayOfMonth()).plusDays(1L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            } else {
                jO = q49Var.o();
                epochMilli = 86400000 + jO;
            }
            for (HeartRateWarning heartRateWarning : list2) {
                if (heartRateWarning.getEndTimestamp() >= jO && heartRateWarning.getEndTimestamp() < epochMilli) {
                    if (heartRateWarning.getWarningType() == 2) {
                        if (heartRateWarning.getMaxHeartRate() > q49Var.j()) {
                            q49Var.s(heartRateWarning.getMaxHeartRate());
                        }
                        if (heartRateWarning.getMinHeartRate() < q49Var.k() || q49Var.k() == 0) {
                            q49Var.t(heartRateWarning.getMinHeartRate());
                        }
                    } else if (heartRateWarning.getWarningType() == 1) {
                        if (heartRateWarning.getMaxHeartRate() > q49Var.f()) {
                            q49Var.q(heartRateWarning.getMaxHeartRate());
                        }
                        if (heartRateWarning.getMinHeartRate() < q49Var.g() || q49Var.g() == 0) {
                            q49Var.r(heartRateWarning.getMinHeartRate());
                        }
                    }
                }
            }
            if (q49Var.a() <= 0) {
                Iterator<SleepIndex> it = list3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        SleepIndex next = it.next();
                        if (next.getDataTimestamp() >= jO && next.getDataTimestamp() < epochMilli) {
                            q49Var.p(rzn.b(next.getAvgSleepHeartRate()));
                            break;
                        }
                    }
                }
            }
        }
        return list;
    }

    public final /* synthetic */ void I(List list, HealthFrgType healthFrgType, long j, long j2, add addVar) throws Throwable {
        long epochMilli;
        long j3;
        sm8.c("HeartRateCardViewModel", "fetchHeartRateHistoryData result size : " + list.size() + "/healthFrgType:" + healthFrgType);
        u79 u79Var = new u79();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        boolean z = true;
        if (list.size() <= 0) {
            sm8.b("HeartRateCardViewModel", "fetchHeartRateDayLineData data is null");
            j3 = j;
        } else {
            sm8.c("HeartRateCardViewModel", "fetchHeartRateDayLineData data succeed");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                q49 q49Var = (q49) it.next();
                TimeStampedData timeStampedData = new TimeStampedData();
                timeStampedData.setTimestamp(q49Var.o());
                timeStampedData.setY(q49Var.n());
                timeStampedData.setHeartRateType(1);
                arrayList.add(timeStampedData);
                TimeStampedCandleEntry timeStampedCandleEntry = new TimeStampedCandleEntry();
                timeStampedCandleEntry.setTimestamp(q49Var.o());
                timeStampedCandleEntry.setHigh(q49Var.h());
                timeStampedCandleEntry.setLow(q49Var.i());
                timeStampedCandleEntry.setMiddleHigh(q49Var.j());
                timeStampedCandleEntry.setMiddleLow(q49Var.k());
                timeStampedCandleEntry.setMiddleHighV2(q49Var.f());
                timeStampedCandleEntry.setMiddleLowV2(q49Var.g());
                arrayList2.add(timeStampedCandleEntry);
                TimeStampedData timeStampedData2 = new TimeStampedData();
                timeStampedData2.setTimestamp(q49Var.o());
                timeStampedData2.setY(q49Var.b());
                timeStampedData2.setHeartRateType(4);
                arrayList3.add(timeStampedData2);
                TimeStampedData timeStampedData3 = new TimeStampedData();
                timeStampedData3.setTimestamp(q49Var.o());
                timeStampedData3.setY(q49Var.a());
                timeStampedData3.setHeartRateType(5);
                arrayList4.add(timeStampedData3);
            }
            u79Var.k(arrayList);
            u79Var.n(arrayList2);
            u79Var.o(arrayList3);
            u79Var.m(arrayList4);
            z = false;
            long jO = ((q49) list.get(0)).o();
            u79Var.j(LocalDateTime.ofInstant(Instant.ofEpochMilli(jO), zoneIdSystemDefault).toLocalDate().atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli());
            if (healthFrgType == HealthFrgType.WEEK) {
                epochMilli = jO < j ? LocalDateTime.ofInstant(Instant.ofEpochMilli(jO), zoneIdSystemDefault).toLocalDate().with((TemporalAdjuster) DayOfWeek.MONDAY).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() : j;
                sm8.c("HeartRateCardViewModel", "week fill data startTime:" + i55.a(epochMilli, "yyyy-MM-dd HH:mm:ss"));
            } else if (healthFrgType == HealthFrgType.MONTH) {
                epochMilli = jO < j ? LocalDateTime.ofInstant(Instant.ofEpochMilli(jO), zoneIdSystemDefault).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() : j;
                sm8.c("HeartRateCardViewModel", "month fill data startTime:" + i55.a(epochMilli, "yyyy-MM-dd HH:mm:ss"));
            } else {
                epochMilli = jO < j ? LocalDateTime.ofInstant(Instant.ofEpochMilli(jO), zoneIdSystemDefault).toLocalDate().with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() : j;
                sm8.c("HeartRateCardViewModel", "year fill data startTime:" + i55.a(epochMilli, "yyyy-MM-dd HH:mm:ss"));
            }
            j3 = epochMilli;
        }
        u79Var.l(z);
        u79Var.i(j3);
        addVar.onNext(G(j3, j2, u79Var, healthFrgType));
        addVar.onComplete();
    }

    public final /* synthetic */ void K(long j, Throwable th) throws Throwable {
        sm8.c("HeartRateCardViewModel", "throwable : " + th.getMessage());
        this.n.postValue(new u79().a(j));
    }

    public final /* synthetic */ y29 L(List list, List list2) throws Throwable {
        return this.k.c(list, list2);
    }

    public final /* synthetic */ void N(List list) throws Throwable {
        sm8.a("HeartRateCardViewModel", "fetchHeartRateDayLineData | accept");
        this.l.postValue(list);
    }

    public final HeartRateReadNewDayCard Q(List<HeartRateReadNewDayCard> list) {
        HeartRateReadNewDayCard heartRateReadNewDayCard = new HeartRateReadNewDayCard();
        for (HeartRateReadNewDayCard heartRateReadNewDayCard2 : list) {
            heartRateReadNewDayCard.getCurveHalfAnHour().addAll(heartRateReadNewDayCard2.getCurveHalfAnHour());
            heartRateReadNewDayCard.getRestHR().addAll(heartRateReadNewDayCard2.getRestHR());
            heartRateReadNewDayCard.getHistogramHalfAnHour().addAll(heartRateReadNewDayCard2.getHistogramHalfAnHour());
            heartRateReadNewDayCard.getWalkAvgAndSleepBaseHR().addAll(heartRateReadNewDayCard2.getWalkAvgAndSleepBaseHR());
        }
        return heartRateReadNewDayCard;
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x05c7 A[LOOP:6: B:108:0x034f->B:214:0x05c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05c2 A[SYNTHETIC] */
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<r49> M(long j, long j2, List<HeartRateReadNewDayCard> list, boolean z, List<q49> list2, List<HeartRateWarning> list3, List<SleepIndex> list4) {
        int i;
        int i2;
        List<TimeStampedData> list5;
        ZoneId zoneId;
        long j3;
        int i3;
        List<HeartRateDataStat> list6;
        JSONObject jSONObject;
        String str;
        q49 q49Var;
        Iterator<HeartRateWarning> it;
        long j4;
        List<HeartRate> list7;
        HeartRate heartRate;
        int i4;
        boolean z2;
        int i5;
        int i6;
        HeartRateCardViewModel heartRateCardViewModel = this;
        String str2 = HeartRateDataStat.LOW_HR_WARN_TIME_END;
        String str3 = HeartRateDataStat.LOW_HR_WARN_TIME_START;
        String str4 = HeartRateDataStat.LOW_HR_WARN_MIN;
        String str5 = HeartRateDataStat.LOW_HR_WARN_MAX;
        Trace.beginSection("parseHeartRateDayData");
        sm8.c("HeartRateCardViewModel", "parseHeartRateDayData:" + i55.a(j, "yyyy-MM-dd HH:mm:ss") + " endTime:" + i55.a(j2, "yyyy-MM-dd HH:mm:ss") + " tName is " + ThreadUtils.getName());
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdSystemDefault).toLocalDate().atStartOfDay();
        long jAbs = Math.abs(LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), zoneIdSystemDefault).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeAtStartOfDay.toLocalDate().toEpochDay()) + 1;
        sm8.c("HeartRateCardViewModel", "daysNum:" + jAbs + "/heartRateDataStatusBeanList:" + list2.size() + "/dayCardList:" + list.size());
        HeartRateReadNewDayCard heartRateReadNewDayCardQ = heartRateCardViewModel.Q(list);
        List<TimeStampedData> listC = a29.c(heartRateReadNewDayCardQ.getCurveHalfAnHour(), z ? 240000L : 1L);
        ArrayList arrayList = new ArrayList();
        ZoneId zoneId2 = zoneIdSystemDefault;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            long j5 = i7;
            if (j5 >= jAbs) {
                ArrayList arrayList2 = arrayList;
                sm8.a("HeartRateCardViewModel", "parseHeartRateDayData over");
                Trace.endSection();
                return arrayList2;
            }
            ArrayList arrayList3 = arrayList;
            r49 r49Var = new r49();
            ZoneId zoneId3 = zoneId2;
            String str6 = str2;
            String str7 = str3;
            long epochMilli = localDateTimeAtStartOfDay.plusDays(j5).withHour(0).withMinute(0).withSecond(0).withNano(0).atZone(zoneId3).toInstant().toEpochMilli();
            int i12 = i7 + 1;
            String str8 = str4;
            String str9 = str5;
            long epochMilli2 = localDateTimeAtStartOfDay.plusDays(i12).withHour(0).withMinute(0).withSecond(0).withNano(0).atZone(zoneId3).toInstant().toEpochMilli() - 1000;
            r49Var.p(epochMilli, epochMilli2);
            int i13 = i8;
            LocalDateTime localDateTime = localDateTimeAtStartOfDay;
            while (true) {
                if (i13 >= list2.size()) {
                    break;
                }
                i = i13;
                q49 q49Var2 = list2.get(i13);
                long jO = q49Var2.o();
                if (jO >= epochMilli && jO <= epochMilli2) {
                    r49Var.v(q49Var2);
                }
                if (jO <= epochMilli2) {
                    i13 = i + 1;
                } else if (i > 0) {
                    i13 = i - 1;
                }
            }
            i = i13;
            int i14 = 0;
            while (true) {
                i2 = i12;
                if (i14 >= list3.size()) {
                    break;
                }
                HeartRateWarning heartRateWarning = list3.get(i14);
                long startTimestamp = heartRateWarning.getStartTimestamp();
                if (startTimestamp < epochMilli || startTimestamp > epochMilli2) {
                    i6 = i14;
                } else {
                    q49 q49VarE = r49Var.e();
                    if (q49VarE == null) {
                        q49VarE = new q49();
                    }
                    q49 q49Var3 = q49VarE;
                    i6 = i14;
                    if (heartRateWarning.getWarningType() == 1) {
                        q49Var3.e().add(heartRateWarning);
                    } else if (heartRateWarning.getWarningType() == 2) {
                        q49Var3.d().add(heartRateWarning);
                    }
                    q49Var3.c().add(heartRateWarning);
                    r49Var.v(q49Var3);
                }
                i14 = i6 + 1;
                i12 = i2;
            }
            q49 q49VarE2 = r49Var.e();
            if (q49VarE2 == null) {
                q49VarE2 = new q49();
            }
            if (q49VarE2.a() <= 0) {
                int i15 = 0;
                while (i15 < list4.size()) {
                    SleepIndex sleepIndex = list4.get(i15);
                    long dataTimestamp = sleepIndex.getDataTimestamp();
                    if (dataTimestamp < epochMilli || dataTimestamp > epochMilli2) {
                        i5 = i15;
                    } else {
                        i5 = i15;
                        q49VarE2.p(rzn.b(sleepIndex.getAvgSleepHeartRate()));
                    }
                    i15 = i5 + 1;
                }
            }
            r49Var.v(q49VarE2);
            ArrayList arrayList4 = new ArrayList();
            if (bwa.a(listC)) {
                list5 = listC;
            } else {
                r49Var.w(listC.get(listC.size() - 1));
                int i16 = i9;
                float f = 0.0f;
                while (true) {
                    if (i16 >= listC.size()) {
                        i4 = i16;
                        list5 = listC;
                        break;
                    }
                    TimeStampedData timeStampedData = listC.get(i16);
                    if (timeStampedData.getTimestamp() < epochMilli || timeStampedData.getTimestamp() > epochMilli2) {
                        i4 = i16;
                        list5 = listC;
                    } else {
                        arrayList4.add(timeStampedData);
                        if (timeStampedData.getY() > f) {
                            i4 = i16;
                            float y = timeStampedData.getY();
                            r49Var.y(y);
                            z2 = true;
                            r49Var.x(arrayList4.size() - 1);
                            f = y;
                        } else {
                            i4 = i16;
                            z2 = true;
                        }
                        list5 = listC;
                        if (timeStampedData.getHeartRateType() != 7) {
                            r49Var.u(z2);
                        }
                    }
                    if (timeStampedData.getTimestamp() <= epochMilli2) {
                        i16 = i4 + 1;
                        listC = list5;
                    } else if (i4 > 0) {
                        i9 = i4 - 1;
                    }
                }
                i9 = i4;
            }
            if (arrayList4.size() <= 0) {
                r49Var.o(epochMilli, epochMilli2);
            } else {
                r49Var.H(arrayList4);
            }
            ArrayList arrayList5 = new ArrayList();
            List<HeartRate> restHR = heartRateReadNewDayCardQ.getRestHR();
            if (bwa.a(restHR)) {
                zoneId = zoneId3;
            } else {
                int i17 = i10;
                while (true) {
                    if (i17 >= restHR.size()) {
                        zoneId = zoneId3;
                        break;
                    }
                    HeartRate heartRate2 = restHR.get(i17);
                    if (heartRate2.getDataCreatedTimestamp() < epochMilli || heartRate2.getDataCreatedTimestamp() > epochMilli2) {
                        list7 = restHR;
                        heartRate = heartRate2;
                        zoneId = zoneId3;
                    } else {
                        list7 = restHR;
                        TimeStampedData timeStampedData2 = new TimeStampedData();
                        heartRate = heartRate2;
                        zoneId = zoneId3;
                        timeStampedData2.setTimestamp(heartRate.getDataCreatedTimestamp());
                        timeStampedData2.setY(heartRate.getHeartRateValue());
                        timeStampedData2.setHeartRateType(heartRate.getHeartRateType());
                        arrayList5.add(timeStampedData2);
                    }
                    if (heartRate.getDataCreatedTimestamp() <= epochMilli2) {
                        i17++;
                        restHR = list7;
                        zoneId3 = zoneId;
                    } else if (i17 > 0) {
                        i10 = i17 - 1;
                    }
                }
                i10 = i17;
            }
            r49Var.F(arrayList5);
            ArrayList arrayList6 = new ArrayList();
            List<HeartRateDataStat> histogramHalfAnHour = heartRateReadNewDayCardQ.getHistogramHalfAnHour();
            if (bwa.a(histogramHalfAnHour)) {
                j3 = epochMilli;
                str2 = str6;
            } else {
                float low = 210.0f;
                int i18 = i11;
                float f2 = 0.0f;
                float f3 = 0.0f;
                float f4 = 0.0f;
                float f5 = 0.0f;
                while (true) {
                    float f6 = low;
                    if (i18 >= histogramHalfAnHour.size()) {
                        j3 = epochMilli;
                        i3 = i18;
                        str2 = str6;
                        break;
                    }
                    HeartRateDataStat heartRateDataStat = histogramHalfAnHour.get(i18);
                    i3 = i18;
                    long jT = heartRateCardViewModel.T(heartRateDataStat.getDate() * 1000);
                    long j6 = jT + 1800000;
                    if (jT < epochMilli || jT > epochMilli2) {
                        j3 = epochMilli;
                        list6 = histogramHalfAnHour;
                        str2 = str6;
                        low = f6;
                    } else {
                        list6 = histogramHalfAnHour;
                        TimeStampedCandleEntry timeStampedCandleEntry = new TimeStampedCandleEntry();
                        timeStampedCandleEntry.setTimestamp(jT);
                        timeStampedCandleEntry.setEndTimestamp(j6);
                        timeStampedCandleEntry.setHigh(heartRateDataStat.getMaxHeartRate());
                        timeStampedCandleEntry.setLow(heartRateDataStat.getMinHeartRate());
                        if (r49Var.e() != null) {
                            q49 q49VarE3 = r49Var.e();
                            Iterator<HeartRateWarning> it2 = q49VarE3.d().iterator();
                            while (it2.hasNext()) {
                                HeartRateWarning next = it2.next();
                                if (next.getEndTimestamp() <= jT || next.getEndTimestamp() >= j6) {
                                    q49Var = q49VarE3;
                                    it = it2;
                                } else {
                                    q49Var = q49VarE3;
                                    it = it2;
                                    if (next.getWarningType() == 2) {
                                        timeStampedCandleEntry.setMiddleHigh(next.getMaxHeartRate());
                                        timeStampedCandleEntry.setMiddleLow(next.getMinHeartRate());
                                        j4 = epochMilli;
                                        timeStampedCandleEntry.setMiddleStartTime(next.getStartTimestamp());
                                        timeStampedCandleEntry.setMiddleEndTime(next.getEndTimestamp());
                                        timeStampedCandleEntry.setMiddleType(next.getWarningHeartRateType());
                                    }
                                    q49VarE3 = q49Var;
                                    it2 = it;
                                    epochMilli = j4;
                                }
                                j4 = epochMilli;
                                q49VarE3 = q49Var;
                                it2 = it;
                                epochMilli = j4;
                            }
                            j3 = epochMilli;
                            for (HeartRateWarning heartRateWarning2 : q49VarE3.e()) {
                                if (heartRateWarning2.getEndTimestamp() > jT && heartRateWarning2.getEndTimestamp() < j6 && heartRateWarning2.getWarningType() == 1) {
                                    timeStampedCandleEntry.setMiddleHighV2(heartRateWarning2.getMaxHeartRate());
                                    timeStampedCandleEntry.setMiddleLowV2(heartRateWarning2.getMinHeartRate());
                                    timeStampedCandleEntry.setMiddleStartTimeV2(heartRateWarning2.getStartTimestamp());
                                    timeStampedCandleEntry.setMiddleEndTimeV2(heartRateWarning2.getEndTimestamp());
                                    timeStampedCandleEntry.setMiddleTypeV2(heartRateWarning2.getWarningHeartRateType());
                                }
                            }
                        } else {
                            j3 = epochMilli;
                        }
                        String metadata = heartRateDataStat.getMetadata();
                        if (TextUtils.isEmpty(metadata)) {
                            str2 = str6;
                        } else {
                            try {
                                jSONObject = new JSONObject(metadata);
                                if (jSONObject.has(HeartRateDataStat.QUIET_HR_HIGH_MAX)) {
                                    timeStampedCandleEntry.setMiddleHigh(jSONObject.getInt(HeartRateDataStat.QUIET_HR_HIGH_MAX));
                                }
                                if (jSONObject.has(HeartRateDataStat.QUIET_HR_HIGH_MIN)) {
                                    timeStampedCandleEntry.setMiddleLow(jSONObject.getInt(HeartRateDataStat.QUIET_HR_HIGH_MIN));
                                }
                                if (jSONObject.has(HeartRateDataStat.QUIET_HR_HIGH_TIME_START)) {
                                    timeStampedCandleEntry.setMiddleStartTime(jSONObject.getInt(HeartRateDataStat.QUIET_HR_HIGH_TIME_START) * 1000);
                                }
                                if (jSONObject.has(HeartRateDataStat.QUIET_HR_HIGH_TIME_END)) {
                                    timeStampedCandleEntry.setMiddleEndTime(jSONObject.getInt(HeartRateDataStat.QUIET_HR_HIGH_TIME_END) * 1000);
                                }
                                String str10 = str9;
                                try {
                                    if (jSONObject.has(str10)) {
                                        timeStampedCandleEntry.setMiddleHighV2(jSONObject.getInt(str10));
                                    }
                                    String str11 = str8;
                                    try {
                                        if (jSONObject.has(str11)) {
                                            timeStampedCandleEntry.setMiddleLowV2(jSONObject.getInt(str11));
                                        }
                                        str9 = str10;
                                        str = str7;
                                    } catch (Exception e) {
                                        e = e;
                                        str9 = str10;
                                    }
                                    try {
                                        if (jSONObject.has(str)) {
                                            str7 = str;
                                            str8 = str11;
                                            timeStampedCandleEntry.setMiddleStartTimeV2(jSONObject.getInt(str) * 1000);
                                        } else {
                                            str7 = str;
                                            str8 = str11;
                                        }
                                        str2 = str6;
                                    } catch (Exception e2) {
                                        e = e2;
                                        str7 = str;
                                        str8 = str11;
                                        str2 = str6;
                                        sm8.b("HeartRateCardViewModel", e.toString());
                                        arrayList6.add(timeStampedCandleEntry);
                                        if (timeStampedCandleEntry.getHigh() > f2) {
                                        }
                                        if (timeStampedCandleEntry.getLow() < f6) {
                                        }
                                        if (timeStampedCandleEntry.getMiddleHigh() > f3) {
                                        }
                                        if (timeStampedCandleEntry.getMiddleHighV2() > f4) {
                                        }
                                        if (timeStampedCandleEntry.getMiddleLowV2() > 0.0f) {
                                            if (jT > epochMilli2) {
                                            }
                                        }
                                        if (arrayList6.size() <= 0) {
                                        }
                                        arrayList3.add(r49Var);
                                        i7 = i2;
                                        arrayList = arrayList3;
                                        localDateTimeAtStartOfDay = localDateTime;
                                        str3 = str7;
                                        str4 = str8;
                                        str5 = str9;
                                        i8 = i;
                                        listC = list5;
                                        zoneId2 = zoneId;
                                        heartRateCardViewModel = this;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    str9 = str10;
                                }
                            } catch (Exception e4) {
                                e = e4;
                            }
                            try {
                                if (jSONObject.has(str2)) {
                                    timeStampedCandleEntry.setMiddleEndTimeV2(jSONObject.getInt(str2) * 1000);
                                }
                            } catch (Exception e5) {
                                e = e5;
                                sm8.b("HeartRateCardViewModel", e.toString());
                                arrayList6.add(timeStampedCandleEntry);
                                if (timeStampedCandleEntry.getHigh() > f2) {
                                }
                                if (timeStampedCandleEntry.getLow() < f6) {
                                }
                                if (timeStampedCandleEntry.getMiddleHigh() > f3) {
                                }
                                if (timeStampedCandleEntry.getMiddleHighV2() > f4) {
                                }
                                if (timeStampedCandleEntry.getMiddleLowV2() > 0.0f) {
                                }
                                if (arrayList6.size() <= 0) {
                                }
                                arrayList3.add(r49Var);
                                i7 = i2;
                                arrayList = arrayList3;
                                localDateTimeAtStartOfDay = localDateTime;
                                str3 = str7;
                                str4 = str8;
                                str5 = str9;
                                i8 = i;
                                listC = list5;
                                zoneId2 = zoneId;
                                heartRateCardViewModel = this;
                            }
                        }
                        arrayList6.add(timeStampedCandleEntry);
                        if (timeStampedCandleEntry.getHigh() > f2) {
                            float high = timeStampedCandleEntry.getHigh();
                            r49Var.s(high);
                            r49Var.r(arrayList6.size() - 1);
                            f2 = high;
                        }
                        if (timeStampedCandleEntry.getLow() < f6) {
                            low = timeStampedCandleEntry.getLow();
                            r49Var.t(low);
                        } else {
                            low = f6;
                        }
                        if (timeStampedCandleEntry.getMiddleHigh() > f3) {
                            float middleHigh = timeStampedCandleEntry.getMiddleHigh();
                            r49Var.D(middleHigh);
                            r49Var.E(arrayList6.size() - 1);
                            f3 = middleHigh;
                        }
                        if (timeStampedCandleEntry.getMiddleHighV2() > f4) {
                            float middleHighV2 = timeStampedCandleEntry.getMiddleHighV2();
                            r49Var.z(middleHighV2);
                            r49Var.A(arrayList6.size() - 1);
                            f4 = middleHighV2;
                        }
                        if (timeStampedCandleEntry.getMiddleLowV2() > 0.0f && (timeStampedCandleEntry.getMiddleLowV2() < f5 || f5 == 0.0f)) {
                            float middleLowV2 = timeStampedCandleEntry.getMiddleLowV2();
                            r49Var.B(middleLowV2);
                            r49Var.C(arrayList6.size() - 1);
                            f5 = middleLowV2;
                        }
                    }
                    if (jT > epochMilli2) {
                        i18 = i3 + 1;
                        heartRateCardViewModel = this;
                        str6 = str2;
                        histogramHalfAnHour = list6;
                        epochMilli = j3;
                    } else if (i3 > 0) {
                        i11 = i3 - 1;
                    }
                }
                i11 = i3;
            }
            if (arrayList6.size() <= 0) {
                r49Var.n(j3, epochMilli2);
            } else {
                r49Var.G(arrayList6);
            }
            arrayList3.add(r49Var);
            i7 = i2;
            arrayList = arrayList3;
            localDateTimeAtStartOfDay = localDateTime;
            str3 = str7;
            str4 = str8;
            str5 = str9;
            i8 = i;
            listC = list5;
            zoneId2 = zoneId;
            heartRateCardViewModel = this;
        }
    }

    public void S(@NonNull String str) {
        this.j.q(str);
    }

    public final long T(long j) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdSystemDefault);
        int minute = localDateTimeOfInstant.getMinute();
        int i = 30;
        if (minute >= 0 && minute < 30) {
            i = 0;
        }
        return localDateTimeOfInstant.withMinute(i).withSecond(0).withNano(0).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
    }

    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final void P(final List<q49> list, final long j, final long j2, final HealthFrgType healthFrgType) {
        ocd ocdVarD0 = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.u39
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.I(list, healthFrgType, j2, j, addVar);
            }
        }).D0(mqh.d());
        final OLiveData<u79> oLiveData = this.n;
        Objects.requireNonNull(oLiveData);
        n(ocdVarD0.b(new a04() { // from class: com.oplus.aiunit.vision.v39
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                oLiveData.postValue((u79) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.w39
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.K(j, (Throwable) obj);
            }
        }));
    }

    @SuppressLint({"CheckResult"})
    public OLiveData<y29> y(long j, long j2) {
        sm8.c("HeartRateCardViewModel", "fetchHeartRateCardData startTime:" + i55.a(j, "yyyy-MM-dd HH:mm:ss") + "endTime:" + i55.a(j2, "yyyy-MM-dd HH:mm:ss"));
        ocd ocdVarW0 = ocd.W0(this.j.n(j, j2, 0), this.j.k(j, j2, 4), new mk1() { // from class: com.oplus.aiunit.vision.s39
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.L((List) obj, (List) obj2);
            }
        });
        final OLiveData<y29> oLiveData = this.m;
        Objects.requireNonNull(oLiveData);
        n(ocdVarW0.d(new a04() { // from class: com.oplus.aiunit.vision.t39
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                oLiveData.postValue((y29) obj);
            }
        }));
        return this.m;
    }

    public OLiveData<List<r49>> z(long j, long j2) {
        return A(j, j2, -1, true);
    }
}
