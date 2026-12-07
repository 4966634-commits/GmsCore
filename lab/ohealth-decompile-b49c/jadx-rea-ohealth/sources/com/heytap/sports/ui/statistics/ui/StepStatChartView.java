package com.heytap.sports.ui.statistics.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.R$styleable;
import com.oplus.aiunit.vision.bra;

/* loaded from: classes7.dex */
public class StepStatChartView extends FrameLayout {
    public HealthTimeXBarChart i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public LinearLayout p;
    public boolean q;

    public StepStatChartView(@NonNull Context context) {
        this(context, null);
    }

    public final void a(TypedArray typedArray) {
        View.inflate(getContext(), R$layout.sports_step_history_chart_common, this);
        this.i = (HealthTimeXBarChart) findViewById(R$id.view_step_chart);
        this.j = (TextView) findViewById(R$id.tv_average_step);
        this.k = (TextView) findViewById(R$id.tv_step_total_distance);
        this.l = (TextView) findViewById(R$id.tv_step_calories);
        this.m = (TextView) findViewById(R$id.tv_step_achieve_days);
        this.n = (TextView) findViewById(R$id.achieve_days_unit);
        this.o = (TextView) findViewById(R$id.achieve_days_bottom_unit);
        this.p = (LinearLayout) findViewById(R$id.ll_loading);
        c();
    }

    public void b(@NonNull Context context) {
        TextView textView = (TextView) findViewById(R$id.tv_step_average_step_desc);
        TextView textView2 = (TextView) findViewById(R$id.tv_step_calories_desc);
        TextView textView3 = (TextView) findViewById(R$id.tv_step_total_distance_desc);
        TextView textView4 = (TextView) findViewById(R$id.tv_step_achieve_days_desc);
        textView.setText(context.getString(R$string.sports_stat_day_step_title));
        textView3.setText(context.getString(R$string.sports_stat_day_dis_title));
        textView2.setText(context.getString(R$string.sports_stat_day_cal_title));
        textView4.setText(context.getString(R$string.sports_stat_day_goal_title));
        this.n.setText("%");
        this.o.setText("%");
    }

    public void c() {
        TextView textView = (TextView) findViewById(R$id.step_unit);
        TextView textView2 = (TextView) findViewById(R$id.distance_unit);
        TextView textView3 = (TextView) findViewById(R$id.calories_unit);
        TextView textView4 = (TextView) findViewById(R$id.distance_bottom_unit);
        TextView textView5 = (TextView) findViewById(R$id.calories_bottom_unit);
        if (bra.k("my") || bra.k("bn") || bra.k("km")) {
            this.o.setVisibility(0);
            textView5.setVisibility(0);
            textView4.setVisibility(0);
            this.o.setVisibility(0);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            textView3.setVisibility(8);
            this.n.setVisibility(8);
        }
    }

    public HealthTimeXBarChart getBarChart() {
        return this.i;
    }

    public LinearLayout getLoading() {
        return this.p;
    }

    public TextView getTvTotalCalories() {
        return this.l;
    }

    public TextView getTvTotalDistance() {
        return this.k;
    }

    public TextView getTvTotalStep() {
        return this.j;
    }

    public TextView getTvTotalTime() {
        return this.m;
    }

    public void setHasExtendStepCounter(boolean z) {
        this.q = z;
    }

    public StepStatChartView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StepStatChartView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public StepStatChartView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.q = false;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.sports_step_chart_view, i2, i2);
        a(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }
}
