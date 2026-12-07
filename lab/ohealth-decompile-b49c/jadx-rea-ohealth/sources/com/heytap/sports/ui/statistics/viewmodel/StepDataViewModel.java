package com.heytap.sports.ui.statistics.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.oplus.aiunit.vision.cel;
import com.oplus.aiunit.vision.t65;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class StepDataViewModel extends ViewModel {
    public cel i = new cel();
    public t65 j = new t65();
    public MutableLiveData<List<TimeStampedData>> k = new MutableLiveData<>();
    public MutableLiveData<List<TimeStampedData>> l = new MutableLiveData<>();
    public MutableLiveData<List<SportDataStat>> m = new MutableLiveData<>();

    public MutableLiveData<List<SportDataStat>> n(long j, long j2) {
        this.i.b(this.m, j, j2);
        return this.m;
    }

    public MutableLiveData<List<TimeStampedData>> o(long j, long j2) {
        this.j.e(this.l, j, j2);
        return this.l;
    }

    public MutableLiveData<List<TimeStampedData>> p(int i, long j, long j2) {
        this.i.c(i, this.k, j, j2);
        return this.k;
    }

    public List<TimeStampedData> r(List<TimeStampedData> list) {
        long timestamp = list.get(0).getTimestamp();
        long jMax = Math.max(System.currentTimeMillis(), list.get(list.size() - 1).getTimestamp());
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
        LocalDateTime localDateTimeOfInstant2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(jMax), ZoneId.systemDefault());
        int totalMonths = (int) (Period.between(localDateTimeOfInstant.toLocalDate().withDayOfMonth(1), localDateTimeOfInstant2.toLocalDate().withDayOfMonth(1)).toTotalMonths() + 1);
        if (totalMonths < 12) {
            localDateTimeOfInstant = localDateTimeOfInstant2.minusMonths(11L);
            totalMonths = 12;
        }
        ArrayList arrayList = new ArrayList(totalMonths);
        for (int i = 0; i < totalMonths; i++) {
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setY(0.0f);
            timeStampedData.setTimestamp(localDateTimeOfInstant.plusMonths(i).toEpochSecond(ZoneOffset.UTC) * 1000);
            arrayList.add(timeStampedData);
        }
        for (TimeStampedData timeStampedData2 : list) {
            arrayList.set((int) Period.between(localDateTimeOfInstant.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStampedData2.getTimestamp()), ZoneId.systemDefault()).toLocalDate().withDayOfMonth(1)).toTotalMonths(), timeStampedData2);
        }
        return arrayList;
    }
}
