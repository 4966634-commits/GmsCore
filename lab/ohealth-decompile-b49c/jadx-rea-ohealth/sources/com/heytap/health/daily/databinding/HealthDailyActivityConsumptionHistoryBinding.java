package com.heytap.health.daily.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.daily.R$id;
import com.heytap.health.daily.R$layout;

/* loaded from: classes10.dex */
public final class HealthDailyActivityConsumptionHistoryBinding implements ViewBinding {

    @NonNull
    public final LinearLayout i;

    @NonNull
    public final ViewPagerTabLayout j;

    @NonNull
    public final CommonScrollTopLineView k;

    @NonNull
    public final LinearLayout l;

    @NonNull
    public final ViewPager2 m;

    public HealthDailyActivityConsumptionHistoryBinding(@NonNull LinearLayout linearLayout, @NonNull ViewPagerTabLayout viewPagerTabLayout, @NonNull CommonScrollTopLineView commonScrollTopLineView, @NonNull LinearLayout linearLayout2, @NonNull ViewPager2 viewPager2) {
        this.i = linearLayout;
        this.j = viewPagerTabLayout;
        this.k = commonScrollTopLineView;
        this.l = linearLayout2;
        this.m = viewPager2;
    }

    @NonNull
    public static HealthDailyActivityConsumptionHistoryBinding a(@NonNull View view) {
        int i = R$id.tab_layout_consumption_history;
        ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) ViewBindings.findChildViewById(view, i);
        if (viewPagerTabLayout != null) {
            i = R$id.top_line_consumption_history;
            CommonScrollTopLineView commonScrollTopLineView = (CommonScrollTopLineView) ViewBindings.findChildViewById(view, i);
            if (commonScrollTopLineView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R$id.viewpager_consumption_history;
                ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                if (viewPager2 != null) {
                    return new HealthDailyActivityConsumptionHistoryBinding(linearLayout, viewPagerTabLayout, commonScrollTopLineView, linearLayout, viewPager2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static HealthDailyActivityConsumptionHistoryBinding c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static HealthDailyActivityConsumptionHistoryBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.health_daily_activity_consumption_history, viewGroup, false);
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
