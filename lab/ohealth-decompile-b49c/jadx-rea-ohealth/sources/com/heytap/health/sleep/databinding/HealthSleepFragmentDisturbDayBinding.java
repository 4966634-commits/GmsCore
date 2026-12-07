package com.heytap.health.sleep.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.recyclercard.RecyclerCardLayout;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.disturb.view.DisturbDayChart;

/* loaded from: classes11.dex */
public final class HealthSleepFragmentDisturbDayBinding implements ViewBinding {

    @NonNull
    public final LinearLayout i;

    @NonNull
    public final TextView j;

    @NonNull
    public final TextView k;

    @NonNull
    public final TextView l;

    @NonNull
    public final DisturbDayChart m;

    @NonNull
    public final ConstraintLayout n;

    @NonNull
    public final ImageView o;

    @NonNull
    public final ImageView p;

    @NonNull
    public final HealthSleepDisturbTypeBinding q;

    @NonNull
    public final View r;

    @NonNull
    public final RecyclerCardLayout s;

    @NonNull
    public final NestedScrollView t;

    @NonNull
    public final CommonScrollTopLineView u;

    @NonNull
    public final TextView v;

    @NonNull
    public final TextView w;

    @NonNull
    public final TextView x;

    public HealthSleepFragmentDisturbDayBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull DisturbDayChart disturbDayChart, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull HealthSleepDisturbTypeBinding healthSleepDisturbTypeBinding, @NonNull View view, @NonNull RecyclerCardLayout recyclerCardLayout, @NonNull NestedScrollView nestedScrollView, @NonNull CommonScrollTopLineView commonScrollTopLineView, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.i = linearLayout;
        this.j = textView;
        this.k = textView2;
        this.l = textView3;
        this.m = disturbDayChart;
        this.n = constraintLayout;
        this.o = imageView;
        this.p = imageView2;
        this.q = healthSleepDisturbTypeBinding;
        this.r = view;
        this.s = recyclerCardLayout;
        this.t = nestedScrollView;
        this.u = commonScrollTopLineView;
        this.v = textView4;
        this.w = textView5;
        this.x = textView6;
    }

    @NonNull
    public static HealthSleepFragmentDisturbDayBinding a(@NonNull View view) {
        View viewFindChildViewById;
        int i = R$id.chartBottomCenter;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R$id.chartBottomLeft;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R$id.chartBottomRight;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R$id.chartDisturbDay;
                    DisturbDayChart disturbDayChart = (DisturbDayChart) ViewBindings.findChildViewById(view, i);
                    if (disturbDayChart != null) {
                        i = R$id.flUsageChart;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout != null) {
                            i = R$id.ivUsageChartBtnLast;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R$id.ivUsageChartBtnNext;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.llUsageChartType))) != null) {
                                    HealthSleepDisturbTypeBinding healthSleepDisturbTypeBindingA = HealthSleepDisturbTypeBinding.a(viewFindChildViewById);
                                    i = R$id.loadingUsageChart;
                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
                                    if (viewFindChildViewById2 != null) {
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
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        i = R$id.tvUsageChartTime;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView5 != null) {
                                                            i = R$id.tvUsageChartTitle;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView6 != null) {
                                                                return new HealthSleepFragmentDisturbDayBinding((LinearLayout) view, textView, textView2, textView3, disturbDayChart, constraintLayout, imageView, imageView2, healthSleepDisturbTypeBindingA, viewFindChildViewById2, recyclerCardLayout, nestedScrollView, commonScrollTopLineView, textView4, textView5, textView6);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
    public static HealthSleepFragmentDisturbDayBinding c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.health_sleep_fragment_disturb_day, viewGroup, false);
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
