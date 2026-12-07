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
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.base.view.BounceNestedScrollView;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.daily.R$id;
import com.heytap.health.daily.R$layout;
import com.heytap.health.daily.view.NestedScrollableHost;

/* loaded from: classes10.dex */
public final class HealthDailyFragmentConsumptionDayBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout i;

    @NonNull
    public final View j;

    @NonNull
    public final ImageView k;

    @NonNull
    public final ImageView l;

    @NonNull
    public final ImageView m;

    @NonNull
    public final NestedScrollableHost n;

    @NonNull
    public final RecyclerView o;

    @NonNull
    public final BounceNestedScrollView p;

    @NonNull
    public final ConstraintLayout q;

    @NonNull
    public final TextView r;

    @NonNull
    public final ViewPager2 s;

    @NonNull
    public final CommonScrollTopLineView t;

    public HealthDailyFragmentConsumptionDayBinding(@NonNull RelativeLayout relativeLayout, @NonNull View view, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull NestedScrollableHost nestedScrollableHost, @NonNull RecyclerView recyclerView, @NonNull BounceNestedScrollView bounceNestedScrollView, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ViewPager2 viewPager2, @NonNull CommonScrollTopLineView commonScrollTopLineView) {
        this.i = relativeLayout;
        this.j = view;
        this.k = imageView;
        this.l = imageView2;
        this.m = imageView3;
        this.n = nestedScrollableHost;
        this.o = recyclerView;
        this.p = bounceNestedScrollView;
        this.q = constraintLayout;
        this.r = textView;
        this.s = viewPager2;
        this.t = commonScrollTopLineView;
    }

    @NonNull
    public static HealthDailyFragmentConsumptionDayBinding a(@NonNull View view) {
        int i = R$id.chart_loading_layout;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R$id.iv_down;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R$id.iv_last;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R$id.iv_next;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView3 != null) {
                        i = R$id.pager_container;
                        NestedScrollableHost nestedScrollableHost = (NestedScrollableHost) ViewBindings.findChildViewById(view, i);
                        if (nestedScrollableHost != null) {
                            i = R$id.recycler_view;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView != null) {
                                i = R$id.sv_content;
                                BounceNestedScrollView bounceNestedScrollView = (BounceNestedScrollView) ViewBindings.findChildViewById(view, i);
                                if (bounceNestedScrollView != null) {
                                    i = R$id.top_view;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                    if (constraintLayout != null) {
                                        i = R$id.tv_date;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R$id.vp_chart;
                                            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                                            if (viewPager2 != null) {
                                                i = R$id.vp_line;
                                                CommonScrollTopLineView commonScrollTopLineView = (CommonScrollTopLineView) ViewBindings.findChildViewById(view, i);
                                                if (commonScrollTopLineView != null) {
                                                    return new HealthDailyFragmentConsumptionDayBinding((RelativeLayout) view, viewFindChildViewById, imageView, imageView2, imageView3, nestedScrollableHost, recyclerView, bounceNestedScrollView, constraintLayout, textView, viewPager2, commonScrollTopLineView);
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
    public static HealthDailyFragmentConsumptionDayBinding c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.health_daily_fragment_consumption_day, viewGroup, false);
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
