package com.heytap.health.core.widget.charts;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.heytap.health.base.R$color;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.listener.BasePieRadarChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.StepPieChartRenderer;
import com.heytap.health.lib_chart.R$style;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class StepPieChart extends PieChart {
    private SpannableStringBuilder builder;
    private String centerText;
    private float goal;
    private float step;

    public StepPieChart(Context context) {
        super(context);
        this.centerText = "";
        this.step = 0.0f;
        this.goal = 8000.0f;
        config();
    }

    private SpannableStringBuilder buildCenterText() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = this.centerText;
        spannableStringBuilder.append((CharSequence) str);
        int iMax = Math.max(str.indexOf("\n"), 0);
        TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(getContext(), R$style.lib_core_step_pie_chart_step_count_highlight);
        TextAppearanceSpan textAppearanceSpan2 = new TextAppearanceSpan(getContext(), R$style.lib_core_step_pie_chart_step_count_unhighlight);
        spannableStringBuilder.setSpan(textAppearanceSpan, 0, iMax, 33);
        spannableStringBuilder.setSpan(textAppearanceSpan2, iMax, str.length(), 33);
        return spannableStringBuilder;
    }

    private void config() {
        getDescription().setEnabled(false);
        getLegend().setEnabled(false);
        setDrawEntryLabels(false);
        setDrawHoleEnabled(true);
        setHighlightPerTapEnabled(false);
        setTouchEnabled(false);
        setRotationEnabled(false);
        setDrawRoundedSlices(true);
        setHoleRadius(87.0f);
        setHoleColor(getContext().getColor(R$color.lib_base_color_nx_transparence));
        setTransparentCircleRadius(0.0f);
        setCenterText(buildCenterText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(ValueAnimator valueAnimator) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    public int getAnimateTime() {
        if (this.goal == 0.0f) {
            this.goal = 8000.0f;
        }
        return (int) Math.max((this.step / this.goal) * 667.0f, 667.0f);
    }

    @Override // com.github.mikephil.charting.charts.PieChart, com.github.mikephil.charting.charts.PieRadarChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mChartTouchListener = new BasePieRadarChartTouchListener(this);
        this.mAnimator = new CustomChartAnimator(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.edl
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.lambda$init$0(valueAnimator);
            }
        });
        this.mRenderer = new StepPieChartRenderer(this, this.mAnimator, this.mViewPortHandler);
    }

    public void setCenterText(String str) {
        this.centerText = str;
        SpannableStringBuilder spannableStringBuilderBuildCenterText = buildCenterText();
        this.builder = spannableStringBuilderBuildCenterText;
        setCenterText(spannableStringBuilderBuildCenterText);
    }

    public void setStepData(float f, float f2) {
        this.step = f;
        this.goal = f2;
        ArrayList arrayList = new ArrayList();
        float fMax = f / Math.max(1.0f, f2);
        arrayList.add(new PieEntry(fMax));
        arrayList.add(new PieEntry(Math.max(0.0f, 1.0f - fMax)));
        f2b.o("StepPieChart", "highlightPercent" + fMax);
        PieDataSet pieDataSet = new PieDataSet(arrayList, "");
        pieDataSet.setSliceSpace(3.0f);
        pieDataSet.setDrawIcons(false);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(getContext().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_pie_highlight)));
        arrayList2.add(Integer.valueOf(getContext().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_pie_unhighlight)));
        pieDataSet.setColors(arrayList2);
        pieDataSet.setDrawValues(false);
        setData(new PieData(pieDataSet));
        invalidate();
    }

    public void setCenterText(String str, View.OnClickListener onClickListener) {
        this.centerText = str;
        SpannableStringBuilder spannableStringBuilderBuildCenterText = buildCenterText(onClickListener);
        this.builder = spannableStringBuilderBuildCenterText;
        setCenterText(spannableStringBuilderBuildCenterText);
    }

    public StepPieChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.centerText = "";
        this.step = 0.0f;
        this.goal = 8000.0f;
        config();
    }

    private SpannableStringBuilder buildCenterText(final View.OnClickListener onClickListener) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = this.centerText;
        spannableStringBuilder.append((CharSequence) str);
        int iMax = Math.max(str.indexOf("\n"), 0);
        TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(getContext(), R$style.lib_core_step_pie_chart_step_text_highlight);
        TextAppearanceSpan textAppearanceSpan2 = new TextAppearanceSpan(getContext(), R$style.lib_core_step_pie_chart_step_text_unhighlight);
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.heytap.health.core.widget.charts.StepPieChart.1
            @Override // android.text.style.ClickableSpan
            public void onClick(@NonNull View view) {
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NonNull TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setAntiAlias(true);
                textPaint.setUnderlineText(false);
            }
        };
        spannableStringBuilder.setSpan(textAppearanceSpan, 0, iMax, 33);
        spannableStringBuilder.setSpan(textAppearanceSpan2, iMax, str.length(), 33);
        spannableStringBuilder.setSpan(clickableSpan, iMax, str.length(), 33);
        return spannableStringBuilder;
    }

    public StepPieChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.centerText = "";
        this.step = 0.0f;
        this.goal = 8000.0f;
        config();
    }
}
