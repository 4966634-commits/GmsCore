package com.heytap.health.cervical_vertebra.ui;

import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.cervical_vertebra.ui.CSDayFragment$initViewPager$1$1;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.x45;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CSDayFragment$initViewPager$1$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageSelected", "", "position", "", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CSDayFragment$initViewPager$1$1 extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ CSDayFragment i;

    public CSDayFragment$initViewPager$1$1(CSDayFragment cSDayFragment) {
        this.i = cSDayFragment;
    }

    public static final void b(CSDayFragment cSDayFragment, int i) {
        cSDayFragment.g3(i, cSDayFragment.currentPosition);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(final int position) {
        super.onPageSelected(position);
        f2b.c("CSDayFragment", "registerOnPageChangeCallback onPageSelected position is " + position);
        int size = this.i.mDataTimeList.size();
        if (position == 0) {
            long jLongValue = ((Number) this.i.mDataTimeList.get(0)).longValue();
            LocalDate localDateMinusDays = x45.c(jLongValue).minusDays(4L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            long jB = x45.b(localDateMinusDays);
            LocalDate localDatePlusDays = x45.c(jLongValue).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            this.i.h3(jB, x45.b(localDatePlusDays) - 1000);
        } else {
            int i = size - 1;
            if (position == i) {
                long jLongValue2 = ((Number) this.i.mDataTimeList.get(i)).longValue();
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                if (jLongValue2 < x45.b(localDateNow)) {
                    LocalDate localDatePlusDays2 = x45.c(jLongValue2).plusDays(1L);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
                    long jB2 = x45.b(localDatePlusDays2);
                    LocalDate localDatePlusDays3 = x45.c(jLongValue2).plusDays(4L);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays3, "plusDays(...)");
                    this.i.h3(jB2, x45.b(localDatePlusDays3) - 1000);
                }
            }
        }
        LocalDate localDateC = x45.c(((Number) this.i.mDataTimeList.get(position)).longValue());
        if (this.i.currentPosition == -1 || !Intrinsics.areEqual(this.i.currentDate, localDateC) || this.i.mClickDate) {
            CSDayFragment cSDayFragment = this.i;
            cSDayFragment.j3(x45.c(((Number) cSDayFragment.mDataTimeList.get(position)).longValue()));
            CSDayFragment cSDayFragment2 = this.i;
            if (!cSDayFragment2.g3(position, cSDayFragment2.currentPosition)) {
                ViewPager2 viewPager2 = this.i.vpChart;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vpChart");
                    viewPager2 = null;
                }
                final CSDayFragment cSDayFragment3 = this.i;
                viewPager2.post(new Runnable() { // from class: com.oplus.aiunit.vision.yi2
                    @Override // java.lang.Runnable
                    public final void run() {
                        CSDayFragment$initViewPager$1$1.b(cSDayFragment3, position);
                    }
                });
            }
        }
        this.i.mClickDate = false;
        this.i.currentPosition = position;
    }
}
