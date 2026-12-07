package com.heytap.health.bloodoxygen.viewmodel;

import android.annotation.SuppressLint;
import android.text.format.DateFormat;
import androidx.lifecycle.LiveData;
import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturationDataStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.bloodoxygen.viewmodel.BloodOxygenViewModel;
import com.heytap.health.core.widget.charts.data.HeartRateData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.dp1;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.jxj;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.nt1;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oy0;
import com.oplus.aiunit.vision.ur1;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public class BloodOxygenViewModel extends BaseViewModel {
    public final String j = "BloodOxygenViewModel";
    public final OLiveData<List<dp1>> k = new OLiveData<>();
    public final OLiveData<List<BloodOxygenSaturation>> l = new OLiveData<>();
    public final OLiveData<List<Spo2Warning>> m = new OLiveData<>();
    public final OLiveData<TimeStampedData> n = new OLiveData<>();
    public String q = bm.a().getSsoid();
    public final ur1 o = new ur1();
    public final jxj p = new jxj();

    public static /* synthetic */ List p(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ TimeStampedData r(List list) {
        if (bwa.a(list)) {
            return new TimeStampedData(0L, 0.0f);
        }
        BloodOxygenSaturation bloodOxygenSaturation = (BloodOxygenSaturation) list.get(list.size() - 1);
        TimeStampedData timeStampedData = new TimeStampedData();
        timeStampedData.setTimestamp(bloodOxygenSaturation.getDataCreatedTimestamp());
        timeStampedData.setY(bloodOxygenSaturation.getBloodOxygenSaturationValue());
        return timeStampedData;
    }

    @SuppressLint({"CheckResult"})
    public LiveData<List<BloodOxygenSaturationDataStat>> A(long j, long j2, int i) {
        long j3 = j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME ? 1546257600000L : j;
        OLiveData oLiveData = new OLiveData();
        oy0.c("BloodOxygenViewModel", "queryStatData: ,startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j3)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j2)));
        this.o.o(this.q, j3, j2, i).n0(new g98() { // from class: com.oplus.aiunit.vision.mt1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return BloodOxygenViewModel.p((Throwable) obj);
            }
        }).d(new nt1(oLiveData));
        return oLiveData;
    }

    public void B(String str) {
        this.q = str;
    }

    @SuppressLint({"CheckResult"})
    public LiveData<List<Spo2Warning>> t(long j, long j2, int i) {
        oy0.c("BloodOxygenViewModel", "fetchSpo2Warning: ,startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j2)));
        ocd<List<Spo2Warning>> ocdVarK = this.o.k(this.q, j, j2, i);
        OLiveData<List<Spo2Warning>> oLiveData = this.m;
        Objects.requireNonNull(oLiveData);
        ocdVarK.d(new nt1(oLiveData));
        return this.m;
    }

    public OLiveData<TimeStampedData> u() {
        return this.n;
    }

    public List<HeartRateData> v(long j, long j2, List<HeartRateData> list) {
        if (list == null || list.isEmpty()) {
            return list;
        }
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault());
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        int totalMonths = (int) (Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), localDateTimeOfInstant.toLocalDate().withDayOfMonth(1)).toTotalMonths() + 1);
        ArrayList arrayList = new ArrayList(totalMonths);
        for (int i = 0; i < totalMonths; i++) {
            HeartRateData heartRateData = new HeartRateData();
            heartRateData.setMinimum(0);
            heartRateData.setMaximum(0);
            heartRateData.setTimestamp(localDateTimeAtStartOfDay.plusMonths(i).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            arrayList.add(heartRateData);
        }
        for (HeartRateData heartRateData2 : list) {
            int totalMonths2 = (int) Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(heartRateData2.getTimestamp()), ZoneId.systemDefault()).toLocalDate().withDayOfMonth(1)).toTotalMonths();
            if (totalMonths2 < totalMonths) {
                arrayList.set(totalMonths2, heartRateData2);
            }
        }
        return arrayList;
    }

    public final /* synthetic */ List w(long j, long j2, List list, List list2) throws Throwable {
        return this.p.b(j, j2, list, list2);
    }

    public final /* synthetic */ List x(long j, long j2, Throwable th) throws Throwable {
        f2b.o("BloodOxygenViewModel", "queryBloodDetailAllData error:" + th.getMessage());
        return this.p.b(j, j2, new ArrayList(), new ArrayList());
    }

    @SuppressLint({"CheckResult"})
    public LiveData<List<dp1>> y(long j, final long j2) {
        final long j3 = j < SlicePageUtil.CHART_DETAILS_START_TIME ? 1546272000000L : j;
        oy0.c("BloodOxygenViewModel", "queryBloodDetailAllData: ,startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j3)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j2)));
        ocd ocdVarN0 = ocd.W0(this.o.l(this.q, j3, j2, 0), this.o.k(this.q, j3, j2, 3), new mk1() { // from class: com.oplus.aiunit.vision.ot1
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.w(j3, j2, (List) obj, (List) obj2);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.pt1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.x(j3, j2, (Throwable) obj);
            }
        });
        OLiveData<List<dp1>> oLiveData = this.k;
        Objects.requireNonNull(oLiveData);
        ocdVarN0.d(new nt1(oLiveData));
        return this.k;
    }

    @SuppressLint({"CheckResult"})
    public LiveData<TimeStampedData> z() {
        oy0.c("BloodOxygenViewModel", "queryLastSpo2CardData: ");
        ocd<R> ocdVarE0 = this.o.n().e0(new g98() { // from class: com.oplus.aiunit.vision.kt1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return BloodOxygenViewModel.r((List) obj);
            }
        });
        final OLiveData<TimeStampedData> oLiveData = this.n;
        Objects.requireNonNull(oLiveData);
        ocdVarE0.d(new a04() { // from class: com.oplus.aiunit.vision.lt1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                oLiveData.postValue((TimeStampedData) obj);
            }
        });
        return this.n;
    }
}
