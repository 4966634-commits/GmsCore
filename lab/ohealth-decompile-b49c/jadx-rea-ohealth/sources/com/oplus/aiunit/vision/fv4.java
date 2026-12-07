package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.daily.ui.DailyMonthRowView;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/fv4;", "", "Lcom/oplus/aiunit/vision/pt4;", "monthViewAdapter", "<init>", "(Lcom/oplus/aiunit/vision/pt4;)V", "Landroid/view/ViewGroup;", "rootView", "Landroid/view/View;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/ViewGroup;)Landroid/view/View;", "monthView", "Ljava/time/LocalDate;", "month", "", "b", "(Landroid/view/ViewGroup;Ljava/time/LocalDate;)V", "Lcom/oplus/aiunit/vision/pt4;", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class fv4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final pt4 monthViewAdapter;

    public fv4(@NotNull pt4 monthViewAdapter) {
        Intrinsics.checkNotNullParameter(monthViewAdapter, "monthViewAdapter");
        this.monthViewAdapter = monthViewAdapter;
    }

    @NotNull
    public final View a(@NotNull ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(this.monthViewAdapter.b(), rootView, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        for (int i = 0; i < 6; i++) {
            viewGroup.addView(new DailyMonthRowView(rootView.getContext(), this.monthViewAdapter, rootView), -1, oth.a(rootView.getContext(), 76.0f));
        }
        View view = new View(rootView.getContext());
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, ec2.a(46)));
        viewGroup.addView(view);
        return viewGroup;
    }

    public final void b(@NotNull ViewGroup monthView, @NotNull LocalDate month) {
        Intrinsics.checkNotNullParameter(monthView, "monthView");
        Intrinsics.checkNotNullParameter(month, "month");
        this.monthViewAdapter.d(monthView, month);
        LocalDate localDateWith = month.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));
        int childCount = monthView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (monthView.getChildAt(i) instanceof DailyMonthRowView) {
                View childAt = monthView.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.heytap.health.daily.ui.DailyMonthRowView");
                DailyMonthRowView dailyMonthRowView = (DailyMonthRowView) childAt;
                dailyMonthRowView.setVisibility(0);
                if (localDateWith.getMonthValue() == month.getMonthValue() || localDateWith.plusDays(6L).getMonthValue() == month.getMonthValue()) {
                    dailyMonthRowView.d(localDateWith, month);
                    localDateWith = localDateWith.plusDays(7L);
                } else {
                    dailyMonthRowView.setVisibility(8);
                    localDateWith = localDateWith.plusDays(7L);
                }
            }
        }
    }
}
