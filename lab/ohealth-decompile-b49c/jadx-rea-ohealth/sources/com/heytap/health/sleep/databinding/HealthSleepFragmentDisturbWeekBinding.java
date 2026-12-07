package com.heytap.health.sleep.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.recyclercard.RecyclerCardLayout;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.disturb.view.DisturbBarChart;

/* loaded from: classes11.dex */
public final class HealthSleepFragmentDisturbWeekBinding implements ViewBinding {

    @NonNull
    public final LinearLayout i;

    @NonNull
    public final DisturbBarChart j;

    @NonNull
    public final ImageView k;

    @NonNull
    public final ImageView l;

    @NonNull
    public final View m;

    @NonNull
    public final RecyclerCardLayout n;

    @NonNull
    public final NestedScrollView o;

    @NonNull
    public final CommonScrollTopLineView p;

    @NonNull
    public final TextView q;

    @NonNull
    public final TextView r;

    @NonNull
    public final TextView s;

    public HealthSleepFragmentDisturbWeekBinding(@NonNull LinearLayout linearLayout, @NonNull DisturbBarChart disturbBarChart, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull View view, @NonNull RecyclerCardLayout recyclerCardLayout, @NonNull NestedScrollView nestedScrollView, @NonNull CommonScrollTopLineView commonScrollTopLineView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.i = linearLayout;
        this.j = disturbBarChart;
        this.k = imageView;
        this.l = imageView2;
        this.m = view;
        this.n = recyclerCardLayout;
        this.o = nestedScrollView;
        this.p = commonScrollTopLineView;
        this.q = textView;
        this.r = textView2;
        this.s = textView3;
    }

    @NonNull
    public static HealthSleepFragmentDisturbWeekBinding a(@NonNull View view) {
        View viewFindChildViewById;
        int i = R$id.chartUsageWeek;
        DisturbBarChart disturbBarChart = (DisturbBarChart) ViewBindings.findChildViewById(view, i);
        if (disturbBarChart != null) {
            i = R$id.ivUsageChartBtnLast;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R$id.ivUsageChartBtnNext;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.loadingUsageChart))) != null) {
                    i = R$id.rvDisturbFragment;
                    RecyclerCardLayout recyclerCardLayout = (RecyclerCardLayout) ViewBindings.findChildViewById(view, i);
                    if (recyclerCardLayout != null) {
                        i = R$id.scrollView;
                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                        if (nestedScrollView != null) {
                            i = R$id.top_line_consumption_history;
                            CommonScrollTopLineView commonScrollTopLineView = (CommonScrollTopLineView) ViewBindings.findChildViewById(view, i);
                            if (commonScrollTopLineView != null) {
                                i = R$id.tvUsageChartDuration;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R$id.tvUsageChartTime;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R$id.tvUsageChartTitle;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            return new HealthSleepFragmentDisturbWeekBinding((LinearLayout) view, disturbBarChart, imageView, imageView2, viewFindChildViewById, recyclerCardLayout, nestedScrollView, commonScrollTopLineView, textView, textView2, textView3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static HealthSleepFragmentDisturbWeekBinding c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.health_sleep_fragment_disturb_week, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.i;
    }
}
