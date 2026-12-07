package com.heytap.health.daily.ui.fragment;

import android.content.res.Resources;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.daily.ui.fragment.DailyConsumptionDayFragment$initView$2$1;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u45;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$initView$2$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageSelected", "", "position", "", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DailyConsumptionDayFragment$initView$2$1 extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ DailyConsumptionDayFragment i;

    public DailyConsumptionDayFragment$initView$2$1(DailyConsumptionDayFragment dailyConsumptionDayFragment) {
        this.i = dailyConsumptionDayFragment;
    }

    public static final void b(DailyConsumptionDayFragment dailyConsumptionDayFragment, int i) {
        dailyConsumptionDayFragment.h4(i, dailyConsumptionDayFragment.currentPosition);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(final int position) throws Resources.NotFoundException {
        super.onPageSelected(position);
        f2b.c("DailyConsumptionDayFragment", "registerOnPageChangeCallback onPageSelected position is " + position);
        if (position < 0) {
            return;
        }
        int size = this.i.mDataTimeList.size();
        if (position == 0) {
            long jLongValue = ((Number) this.i.mDataTimeList.get(0)).longValue();
            u45.Companion companion = u45.INSTANCE;
            LocalDate localDateMinusDays = companion.z(jLongValue).minusDays(4L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            long jY = companion.y(localDateMinusDays);
            LocalDate localDatePlusDays = companion.z(jLongValue).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            this.i.i4(jY, companion.y(localDatePlusDays) - 1000);
        } else {
            int i = size - 1;
            if (position == i) {
                long jLongValue2 = ((Number) this.i.mDataTimeList.get(i)).longValue();
                u45.Companion companion2 = u45.INSTANCE;
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                if (jLongValue2 < companion2.y(localDateNow)) {
                    LocalDate localDatePlusDays2 = companion2.z(jLongValue2).plusDays(1L);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
                    long jY2 = companion2.y(localDatePlusDays2);
                    LocalDate localDatePlusDays3 = companion2.z(jLongValue2).plusDays(4L);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays3, "plusDays(...)");
                    this.i.i4(jY2, companion2.y(localDatePlusDays3) - 1000);
                }
            }
        }
        u45.Companion companion3 = u45.INSTANCE;
        LocalDate localDateZ = companion3.z(((Number) this.i.mDataTimeList.get(position)).longValue());
        if (this.i.currentPosition == -1 || !Intrinsics.areEqual(this.i.currentDate, localDateZ) || this.i.mClickDate) {
            DailyConsumptionDayFragment dailyConsumptionDayFragment = this.i;
            dailyConsumptionDayFragment.j4(companion3.z(((Number) dailyConsumptionDayFragment.mDataTimeList.get(position)).longValue()));
            DailyConsumptionDayFragment dailyConsumptionDayFragment2 = this.i;
            if (!dailyConsumptionDayFragment2.h4(position, dailyConsumptionDayFragment2.currentPosition)) {
                ViewPager2 viewPager2 = this.i.M3().s;
                final DailyConsumptionDayFragment dailyConsumptionDayFragment3 = this.i;
                viewPager2.post(new Runnable() { // from class: com.oplus.aiunit.vision.su4
                    @Override // java.lang.Runnable
                    public final void run() {
                        DailyConsumptionDayFragment$initView$2$1.b(dailyConsumptionDayFragment3, position);
                    }
                });
            }
        }
        this.i.mClickDate = false;
        this.i.currentPosition = position;
    }
}
