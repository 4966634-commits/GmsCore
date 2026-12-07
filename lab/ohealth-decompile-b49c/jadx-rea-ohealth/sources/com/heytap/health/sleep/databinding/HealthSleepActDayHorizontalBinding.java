package com.heytap.health.sleep.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.core.widget.charts.SleepCombinedChart;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;

/* loaded from: classes11.dex */
public final class HealthSleepActDayHorizontalBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout i;

    @NonNull
    public final TextView j;

    @NonNull
    public final TextView k;

    @NonNull
    public final COUIToolbar l;

    @NonNull
    public final TextView m;

    @NonNull
    public final ConstraintLayout n;

    @NonNull
    public final View o;

    @NonNull
    public final TextView p;

    @NonNull
    public final SleepCombinedChart q;

    @NonNull
    public final TextView r;

    @NonNull
    public final TextView s;

    @NonNull
    public final TextView t;

    public HealthSleepActDayHorizontalBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull COUIToolbar cOUIToolbar, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout2, @NonNull View view, @NonNull TextView textView4, @NonNull SleepCombinedChart sleepCombinedChart, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7) {
        this.i = constraintLayout;
        this.j = textView;
        this.k = textView2;
        this.l = cOUIToolbar;
        this.m = textView3;
        this.n = constraintLayout2;
        this.o = view;
        this.p = textView4;
        this.q = sleepCombinedChart;
        this.r = textView5;
        this.s = textView6;
        this.t = textView7;
    }

    @NonNull
    public static HealthSleepActDayHorizontalBinding a(@NonNull View view) {
        View viewFindChildViewById;
        int i = R$id.deepSleep;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R$id.heartRate;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R$id.lib_base_toolbar;
                COUIToolbar cOUIToolbar = (COUIToolbar) ViewBindings.findChildViewById(view, i);
                if (cOUIToolbar != null) {
                    i = R$id.lightSleep;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R$id.linButton;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.rank_loading_layout))) != null) {
                            i = R$id.remSleep;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R$id.sleepCombinedChart;
                                SleepCombinedChart sleepCombinedChart = (SleepCombinedChart) ViewBindings.findChildViewById(view, i);
                                if (sleepCombinedChart != null) {
                                    i = R$id.spo2;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView5 != null) {
                                        i = R$id.tv_sleep_title;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView6 != null) {
                                            i = R$id.wakeSleep;
                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView7 != null) {
                                                return new HealthSleepActDayHorizontalBinding((ConstraintLayout) view, textView, textView2, cOUIToolbar, textView3, constraintLayout, viewFindChildViewById, textView4, sleepCombinedChart, textView5, textView6, textView7);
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
    public static HealthSleepActDayHorizontalBinding c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static HealthSleepActDayHorizontalBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.health_sleep_act_day_horizontal, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.i;
    }
}
