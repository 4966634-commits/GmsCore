package com.heytap.health.sleep.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;

/* loaded from: classes11.dex */
public final class HealthSleepActivityDisturbBinding implements ViewBinding {

    @NonNull
    public final LinearLayout i;

    @NonNull
    public final ViewPagerTabLayout j;

    @NonNull
    public final ViewPager2 k;

    public HealthSleepActivityDisturbBinding(@NonNull LinearLayout linearLayout, @NonNull ViewPagerTabLayout viewPagerTabLayout, @NonNull ViewPager2 viewPager2) {
        this.i = linearLayout;
        this.j = viewPagerTabLayout;
        this.k = viewPager2;
    }

    @NonNull
    public static HealthSleepActivityDisturbBinding a(@NonNull View view) {
        int i = R$id.tabDisturb;
        ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) ViewBindings.findChildViewById(view, i);
        if (viewPagerTabLayout != null) {
            i = R$id.vpDisturb;
            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
            if (viewPager2 != null) {
                return new HealthSleepActivityDisturbBinding((LinearLayout) view, viewPagerTabLayout, viewPager2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static HealthSleepActivityDisturbBinding c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static HealthSleepActivityDisturbBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.health_sleep_activity_disturb, viewGroup, false);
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
