package com.heytap.health.daily.calendar;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.daily.bean.DailyActivityCalendarDayBean;
import com.oplus.aiunit.vision.br4;
import com.oplus.aiunit.vision.jm2;
import java.time.LocalDate;
import java.util.Map;

/* loaded from: classes10.dex */
public class CalendarMonthViewModel extends ViewModel {
    public final String j = "2020-01-01";
    public final MutableLiveData<Object> i = new MutableLiveData<>();
    public final MutableLiveData<SportDataStat> k = new MutableLiveData<>();
    public final MutableLiveData<SportDataStat> l = new MutableLiveData<>();
    public final MutableLiveData<Integer> m = new MutableLiveData<>();
    public final MutableLiveData<LocalDate> n = new MutableLiveData<>();
    public final jm2 o = new jm2();
    public final MutableLiveData<Map<LocalDate, DailyActivityCalendarDayBean>> p = new MutableLiveData<>();
    public final MutableLiveData<Map<LocalDate, br4>> q = new MutableLiveData<>();

    public MutableLiveData<Map<LocalDate, DailyActivityCalendarDayBean>> n() {
        return this.p;
    }

    public MutableLiveData<Map<LocalDate, br4>> o() {
        return this.q;
    }

    public void p(@NonNull String str) {
        this.o.c(str);
    }

    public void r() {
        this.o.a(this.p);
    }

    public void s() {
        this.o.b(this.q);
    }
}
