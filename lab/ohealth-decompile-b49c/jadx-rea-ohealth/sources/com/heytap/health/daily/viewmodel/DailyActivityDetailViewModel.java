package com.heytap.health.daily.viewmodel;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import com.heytap.health.daily.bean.DailyActivityDetailBean;
import com.oplus.aiunit.vision.es4;
import com.oplus.aiunit.vision.fs4;
import com.oplus.aiunit.vision.gs4;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oth;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes10.dex */
public class DailyActivityDetailViewModel extends BaseViewModel {
    public final MutableLiveData<Integer> k = new MutableLiveData<>();
    public final MutableLiveData<DailyActivityDayBean> l = new MutableLiveData<>();
    public final es4 j = new es4();

    public enum ChartType {
        CALORIE,
        STEP,
        ACTIVE,
        TIME
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ChartType.values().length];
            a = iArr;
            try {
                iArr[ChartType.CALORIE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ChartType.TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ChartType.STEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void A(LocalDate localDate, MutableLiveData<DailyActivityDetailBean> mutableLiveData) {
        ocd<DailyActivityDetailBean> ocdVarW = this.j.w(localDate, -3);
        Objects.requireNonNull(mutableLiveData);
        n(ocdVarW.d(new gs4(mutableLiveData)));
    }

    public void B(LocalDate localDate, MutableLiveData<DailyActivityDetailBean> mutableLiveData) {
        ocd<DailyActivityDetailBean> ocdVarW = this.j.w(localDate, s());
        Objects.requireNonNull(mutableLiveData);
        n(ocdVarW.d(new gs4(mutableLiveData)));
    }

    public void C(LocalDate localDate, MutableLiveData<DailyActivityDayBean> mutableLiveData) {
        ocd<DailyActivityDayBean> ocdVarV = this.j.v(localDate, s());
        Objects.requireNonNull(mutableLiveData);
        n(ocdVarV.d(new fs4(mutableLiveData)));
    }

    public MutableLiveData<DailyActivityDayBean> p() {
        return this.l;
    }

    public TimeStampedData r(List<TimeStampedData> list) {
        TimeStampedData timeStampedData = list.size() == 1 ? list.get(0) : list.size() > 1 ? (TimeStampedData) Collections.max(list, new Comparator() { // from class: com.oplus.aiunit.vision.hs4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Float.compare(((TimeStampedData) obj).getY(), ((TimeStampedData) obj2).getY());
            }
        }) : null;
        return timeStampedData == null ? new TimeStampedData() : timeStampedData;
    }

    public int s() {
        return hnh.l().p("daily_step_sport_mode", -2);
    }

    public MutableLiveData<Integer> t() {
        return this.k;
    }

    public void u(@NonNull String str) {
        this.j.A(str);
    }

    public SpannableString v(Context context, String str, int i) {
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf = str.indexOf(47);
        if (iIndexOf <= 0) {
            return spannableString;
        }
        spannableString.setSpan(new ForegroundColorSpan(i), 0, iIndexOf, 17);
        spannableString.setSpan(new AbsoluteSizeSpan(oth.n(context, 26.0f)), 0, iIndexOf, 17);
        spannableString.setSpan(new StyleSpan(1), 0, iIndexOf, 17);
        return spannableString;
    }

    public TimeStampedData w(List<TimeStampedData> list, ChartType chartType) {
        TimeStampedData timeStampedDataR = r(list);
        TimeStampedData timeStampedData = new TimeStampedData();
        timeStampedData.setY(timeStampedDataR.getY());
        float y = timeStampedData.getY();
        int i = a.a[chartType.ordinal()];
        if (i == 1) {
            if (y <= 20000.0f) {
                y = 20000.0f;
            } else if (y % 10000.0f > 0.0f) {
                y = ((((int) y) / 10000) + 1) * 10000;
            }
            timeStampedData.setY(y);
            return timeStampedData;
        }
        if (i == 2) {
            if (y <= 10.0f) {
                y = 10.0f;
            } else if (y % 10.0f > 0.0f) {
                y = ((((int) y) / 10) + 1) * 10;
            }
            timeStampedData.setY(y);
            return timeStampedData;
        }
        if (i != 3) {
            return timeStampedData;
        }
        if (y >= 1000.0f) {
            int i2 = (int) y;
            if (i2 % 1000 > 0) {
                y = ((i2 / 1000) + 1) * 1000;
            }
        } else {
            y = y > 500.0f ? 1000.0f : 500.0f;
        }
        timeStampedData.setY(y);
        return timeStampedData;
    }

    public void x(LocalDate localDate, MutableLiveData<DailyActivityDetailBean> mutableLiveData) {
        ocd<DailyActivityDetailBean> ocdVarU = this.j.u(localDate, -3);
        Objects.requireNonNull(mutableLiveData);
        n(ocdVarU.d(new gs4(mutableLiveData)));
    }

    public void y(MutableLiveData<DailyActivityDayBean> mutableLiveData, LocalDate localDate) {
        ocd<DailyActivityDayBean> ocdVarV = this.j.v(localDate, -3);
        Objects.requireNonNull(mutableLiveData);
        n(ocdVarV.d(new fs4(mutableLiveData)));
    }

    public void z(LocalDate localDate) {
        ocd<DailyActivityDayBean> ocdVarV = this.j.v(localDate, s());
        MutableLiveData<DailyActivityDayBean> mutableLiveData = this.l;
        Objects.requireNonNull(mutableLiveData);
        n(ocdVarV.d(new fs4(mutableLiveData)));
    }
}
