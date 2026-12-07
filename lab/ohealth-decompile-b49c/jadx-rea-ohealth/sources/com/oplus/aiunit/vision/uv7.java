package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.calendar.FixedMonthView;
import java.time.LocalDate;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/uv7;", "", "Lcom/oplus/aiunit/vision/km2;", "monthViewAdapter", "", "mondayFirst", "<init>", "(Lcom/oplus/aiunit/vision/km2;Z)V", "Landroid/view/ViewGroup;", "rootView", "", "monthHeight", "Landroid/view/View;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/ViewGroup;F)Landroid/view/View;", "circleHeight", "bottomPadding", "b", "(Landroid/view/ViewGroup;FF)Landroid/view/View;", "monthView", "Ljava/time/LocalDate;", "month", "", "e", "(Landroid/view/ViewGroup;Ljava/time/LocalDate;)V", "", "needUpdateDate", "d", "(Landroid/view/ViewGroup;Ljava/time/LocalDate;Ljava/util/Set;)V", "Lcom/oplus/aiunit/vision/km2;", "Z", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class uv7 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final km2 monthViewAdapter;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean mondayFirst;

    public uv7(@NotNull km2 monthViewAdapter, boolean z) {
        Intrinsics.checkNotNullParameter(monthViewAdapter, "monthViewAdapter");
        this.monthViewAdapter = monthViewAdapter;
        this.mondayFirst = z;
    }

    public static /* synthetic */ View c(uv7 uv7Var, ViewGroup viewGroup, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 33.0f;
        }
        if ((i & 4) != 0) {
            f2 = 30.0f;
        }
        return uv7Var.b(viewGroup, f, f2);
    }

    @NotNull
    public final View a(@NotNull ViewGroup rootView, float monthHeight) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(this.monthViewAdapter.a(), rootView, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        if (this.monthViewAdapter.b() == null) {
            viewGroup = viewGroup2;
        } else {
            Integer numB = this.monthViewAdapter.b();
            Intrinsics.checkNotNull(numB);
            View viewFindViewById = viewGroup2.findViewById(numB.intValue());
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            viewGroup = (ViewGroup) viewFindViewById;
        }
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewGroup.addView(new FixedMonthView(context, this.monthViewAdapter, false, this.mondayFirst, 4, null), -1, o96.a(monthHeight));
        return viewGroup2;
    }

    @NotNull
    public final View b(@NotNull ViewGroup rootView, float circleHeight, float bottomPadding) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(this.monthViewAdapter.a(), rootView, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        if (this.monthViewAdapter.b() == null) {
            viewGroup = viewGroup2;
        } else {
            Integer numB = this.monthViewAdapter.b();
            Intrinsics.checkNotNull(numB);
            View viewFindViewById = viewGroup2.findViewById(numB.intValue());
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            viewGroup = (ViewGroup) viewFindViewById;
        }
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewGroup.addView(new FixedMonthView(context, this.monthViewAdapter, false, this.mondayFirst), -1, (o96.a(circleHeight) + o96.a(bottomPadding)) * 6);
        return viewGroup2;
    }

    public final void d(@NotNull ViewGroup monthView, @NotNull LocalDate month, @Nullable Set<LocalDate> needUpdateDate) {
        Intrinsics.checkNotNullParameter(monthView, "monthView");
        Intrinsics.checkNotNullParameter(month, "month");
        int childCount = monthView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (monthView.getChildAt(i) instanceof FixedMonthView) {
                View childAt = monthView.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.heytap.health.base.view.calendar.FixedMonthView");
                ((FixedMonthView) childAt).e(month);
            }
        }
    }

    public final void e(@NotNull ViewGroup monthView, @NotNull LocalDate month) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(monthView, "monthView");
        Intrinsics.checkNotNullParameter(month, "month");
        if (this.monthViewAdapter.b() == null) {
            viewGroup = monthView;
        } else {
            Integer numB = this.monthViewAdapter.b();
            Intrinsics.checkNotNull(numB);
            View viewFindViewById = monthView.findViewById(numB.intValue());
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            viewGroup = (ViewGroup) viewFindViewById;
        }
        this.monthViewAdapter.e(monthView, month);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (viewGroup.getChildAt(i) instanceof FixedMonthView) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.heytap.health.base.view.calendar.FixedMonthView");
                ((FixedMonthView) childAt).e(month);
                return;
            }
        }
    }

    public /* synthetic */ uv7(km2 km2Var, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(km2Var, (i & 2) != 0 ? false : z);
    }
}
