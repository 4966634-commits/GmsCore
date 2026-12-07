package com.heytap.health.daily.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.heytap.health.daily.R$drawable;
import com.heytap.health.daily.R$id;
import com.heytap.health.daily.R$string;
import com.heytap.health.daily.bean.DailyActivityCalendarDayBean;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import com.heytap.health.daily.view.drawable.DailyActivityDrawableViewOnePlus;
import com.heytap.health.health_base.R$color;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.ml0;
import java.time.LocalDate;
import java.util.Locale;

/* loaded from: classes10.dex */
public class DailyView extends LinearLayout {
    public Context i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public LocalDate s;
    public a t;
    public Boolean u;

    public interface a {
        void a(LocalDate localDate);
    }

    public DailyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = 8000;
        this.o = 300;
        this.p = 30;
        this.q = 12;
        this.r = 0;
        this.s = LocalDate.now();
        this.t = null;
        this.u = Boolean.FALSE;
        this.i = context;
        c();
    }

    public void a() {
        this.t.a(this.s);
    }

    public void b() {
        float f = (this.j * 1.0f) / this.n;
        float f2 = (this.k * 1.0f) / this.o;
        float f3 = (this.l * 1.0f) / this.p;
        float f4 = (this.m * 1.0f) / this.q;
        if (!this.u.booleanValue()) {
            ((DailyProcessView) findViewById(R$id.health_iv_daily_activity)).a(f, f2, f3, f4);
            return;
        }
        DailyActivityDrawableViewOnePlus dailyActivityDrawableViewOnePlus = (DailyActivityDrawableViewOnePlus) findViewById(R$id.health_iv_daily_activity_one_plus);
        DailyActivityDayBean dailyActivityDayBean = new DailyActivityDayBean();
        dailyActivityDayBean.setCurrentStep(this.j);
        dailyActivityDayBean.setCurrentCalorie(this.k);
        dailyActivityDayBean.setCurrentTime(this.l);
        dailyActivityDayBean.setCurrentActive(this.m);
        dailyActivityDayBean.setTargetStep(this.n);
        dailyActivityDayBean.setTargetCalorie(this.o);
        dailyActivityDayBean.setTargetTime(this.p);
        dailyActivityDayBean.setTargetActive(this.q);
        dailyActivityDrawableViewOnePlus.setData(dailyActivityDayBean);
        dailyActivityDrawableViewOnePlus.invalidate();
    }

    public void c() {
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
    }

    public void d(DailyActivityCalendarDayBean dailyActivityCalendarDayBean, Boolean bool) {
        this.j = dailyActivityCalendarDayBean.getSteps();
        this.n = dailyActivityCalendarDayBean.getStepsTarget();
        this.k = dailyActivityCalendarDayBean.getCalories();
        this.o = dailyActivityCalendarDayBean.getCaloriesTarget();
        this.m = dailyActivityCalendarDayBean.getActives();
        this.q = dailyActivityCalendarDayBean.getActivesTarget();
        this.l = dailyActivityCalendarDayBean.getTimes();
        this.p = dailyActivityCalendarDayBean.getTimesTarget();
        this.u = bool;
        b();
    }

    @SuppressLint({"ResourceAsColor"})
    public void e() {
        TextView textView = (TextView) findViewById(R$id.health_tv_calendar_date);
        LocalDate localDateNow = LocalDate.now();
        LocalDate localDate = DailyActivityDetailActivity.z;
        int year = (localDateNow.getYear() * 10000) + (localDateNow.getMonthValue() * 100) + localDateNow.getDayOfMonth();
        int year2 = (this.s.getYear() * 10000) + (this.s.getMonthValue() * 100) + this.s.getDayOfMonth();
        if ((localDate.getYear() * 10000) + (localDate.getMonthValue() * 100) + localDate.getDayOfMonth() == year2) {
            if (ml0.o(this.i)) {
                textView.setBackgroundResource(R$drawable.health_daily_calendar_toady_black_night);
            } else {
                textView.setBackgroundResource(R$drawable.health_daily_calendar_toady_black);
            }
        }
        if (year == year2 && bra.c().equals(Locale.CHINA.getLanguage())) {
            textView.setText(R$string.health_daily_activity_today);
        } else {
            textView.setText(this.s.getDayOfMonth() + "");
        }
        if (this.s.isAfter(localDateNow)) {
            textView.setTextColor(getResources().getColor(R$color.health_base_CECECE, null));
        } else {
            textView.setTextColor(getResources().getColor(com.heytap.health.base.R$color.lib_base_colorBlack, null));
        }
    }
}
