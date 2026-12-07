package com.heytap.health.daily.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.heytap.health.base.view.BounceNestedScrollView;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.daily.R$id;
import com.heytap.health.daily.R$layout;
import com.heytap.health.daily.view.DailyCustBarChart;

/* loaded from: classes10.dex */
public final class HealthDailyFragmentConsumptionBaseBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout i;

    @NonNull
    public final ConstraintLayout j;

    @NonNull
    public final View k;

    @NonNull
    public final Group l;

    @NonNull
    public final ImageView m;

    @NonNull
    public final ImageView n;

    @NonNull
    public final ImageView o;

    @NonNull
    public final RecyclerView p;

    @NonNull
    public final BounceNestedScrollView q;

    @NonNull
    public final ConstraintLayout r;

    @NonNull
    public final TextView s;

    @NonNull
    public final TextView t;

    @NonNull
    public final TextView u;

    @NonNull
    public final DailyCustBarChart v;

    @NonNull
    public final CommonScrollTopLineView w;

    public HealthDailyFragmentConsumptionBaseBinding(@NonNull RelativeLayout relativeLayout, @NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull Group group, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull RecyclerView recyclerView, @NonNull BounceNestedScrollView bounceNestedScrollView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull DailyCustBarChart dailyCustBarChart, @NonNull CommonScrollTopLineView commonScrollTopLineView) {
        this.i = relativeLayout;
        this.j = constraintLayout;
        this.k = view;
        this.l = group;
        this.m = imageView;
        this.n = imageView2;
        this.o = imageView3;
        this.p = recyclerView;
        this.q = bounceNestedScrollView;
        this.r = constraintLayout2;
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.v = dailyCustBarChart;
        this.w = commonScrollTopLineView;
    }

    @NonNull
    public static HealthDailyFragmentConsumptionBaseBinding a(@NonNull View view) {
        View viewFindChildViewById;
        int i = R$id.chart_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.chart_loading_layout))) != null) {
            i = R$id.header_msg_group;
            Group group = (Group) ViewBindings.findChildViewById(view, i);
            if (group != null) {
                i = R$id.iv_down;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R$id.iv_last;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R$id.iv_next;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView3 != null) {
                            i = R$id.recycler_view;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView != null) {
                                i = R$id.sv_content;
                                BounceNestedScrollView bounceNestedScrollView = (BounceNestedScrollView) ViewBindings.findChildViewById(view, i);
                                if (bounceNestedScrollView != null) {
                                    i = R$id.top_view;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                    if (constraintLayout2 != null) {
                                        i = R$id.tv_date;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R$id.tv_desc;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R$id.tv_total_calorie;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R$id.view_daily_consumption_chart_base;
                                                    DailyCustBarChart dailyCustBarChart = (DailyCustBarChart) ViewBindings.findChildViewById(view, i);
                                                    if (dailyCustBarChart != null) {
                                                        i = R$id.vp_line;
                                                        CommonScrollTopLineView commonScrollTopLineView = (CommonScrollTopLineView) ViewBindings.findChildViewById(view, i);
                                                        if (commonScrollTopLineView != null) {
                                                            return new HealthDailyFragmentConsumptionBaseBinding((RelativeLayout) view, constraintLayout, viewFindChildViewById, group, imageView, imageView2, imageView3, recyclerView, bounceNestedScrollView, constraintLayout2, textView, textView2, textView3, dailyCustBarChart, commonScrollTopLineView);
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
    public static HealthDailyFragmentConsumptionBaseBinding c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.health_daily_fragment_consumption_base, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.i;
    }
}
