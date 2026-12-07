package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.calendar.MonthRowView;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/aec;", "", "Lcom/oplus/aiunit/vision/km2;", "monthViewAdapter", "<init>", "(Lcom/oplus/aiunit/vision/km2;)V", "Landroid/view/ViewGroup;", "rootView", "Landroid/view/View;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/ViewGroup;)Landroid/view/View;", "monthView", "Ljava/time/LocalDate;", "month", "", "b", "(Landroid/view/ViewGroup;Ljava/time/LocalDate;)V", "Lcom/oplus/aiunit/vision/km2;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class aec {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final km2 monthViewAdapter;

    public aec(@NotNull km2 monthViewAdapter) {
        Intrinsics.checkNotNullParameter(monthViewAdapter, "monthViewAdapter");
        this.monthViewAdapter = monthViewAdapter;
    }

    @NotNull
    public final View a(@NotNull ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(this.monthViewAdapter.a(), rootView, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        for (int i = 0; i < 6; i++) {
            Context context = rootView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MonthRowView monthRowView = new MonthRowView(context, this.monthViewAdapter);
            monthRowView.setPadding(0, 0, 0, oth.a(rootView.getContext(), 10.0f) * 2);
            viewGroup.addView(monthRowView, -1, oth.a(rootView.getContext(), 66.0f));
        }
        return viewGroup;
    }

    public final void b(@NotNull ViewGroup monthView, @NotNull LocalDate month) {
        Intrinsics.checkNotNullParameter(monthView, "monthView");
        Intrinsics.checkNotNullParameter(month, "month");
        this.monthViewAdapter.e(monthView, month);
        LocalDate localDateWith = month.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));
        int childCount = monthView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (monthView.getChildAt(i) instanceof MonthRowView) {
                View childAt = monthView.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.heytap.health.base.view.calendar.MonthRowView");
                MonthRowView monthRowView = (MonthRowView) childAt;
                monthRowView.setVisibility(0);
                if (localDateWith.getMonthValue() == month.getMonthValue() || localDateWith.plusDays(6L).getMonthValue() == month.getMonthValue()) {
                    Intrinsics.checkNotNull(localDateWith);
                    monthRowView.b(localDateWith, month);
                    localDateWith = localDateWith.plusDays(7L);
                } else {
                    monthRowView.setVisibility(8);
                    localDateWith = localDateWith.plusDays(7L);
                }
            }
        }
    }
}
