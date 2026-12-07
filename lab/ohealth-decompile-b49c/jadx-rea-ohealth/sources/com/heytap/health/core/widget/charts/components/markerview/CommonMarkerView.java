package com.heytap.health.core.widget.charts.components.markerview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.health.base.R$color;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$drawable;
import com.heytap.health.lib_chart.R$id;
import com.oplus.aiunit.vision.ml0;

/* loaded from: classes10.dex */
public class CommonMarkerView extends TopMarkerView {
    private int contentColor;
    private int contentColorInNight;
    private TextView contentView;
    private float lineOffsetBottom;
    private float lineOffsetTop;
    private Paint mIndicatorLinePaint;
    private MarkerViewValueFormatter markerViewValueFormatter;
    private int titleColor;
    private int titleColorInNight;
    private TextView titleView;

    public CommonMarkerView(@NonNull Context context, @NonNull MarkerViewValueFormatter markerViewValueFormatter, float f) {
        this(context, markerViewValueFormatter);
        this.lineOffsetBottom = f;
    }

    @Override // com.heytap.health.core.widget.charts.components.markerview.BaseMarkerView
    public void drawIndicatorLine(Canvas canvas, float f, float f2) {
        int iSave = canvas.save();
        this.mIndicatorLinePaint.setColor(this.indicatorLineColor);
        this.mIndicatorLinePaint.setAlpha(getAlphaInt(this.alpha));
        this.mIndicatorLinePaint.setStrokeWidth(this.indicatorLineWidth);
        Path path = new Path();
        path.moveTo(f, f2 - this.lineOffsetBottom);
        MPPointF offsetForDrawingAtPoint = getOffsetForDrawingAtPoint(f, f2);
        if (offsetForDrawingAtPoint != null) {
            path.lineTo(f, f2 + offsetForDrawingAtPoint.y + getHeight());
        }
        canvas.drawPath(path, this.mIndicatorLinePaint);
        canvas.restoreToCount(iSave);
    }

    public void setContentColor(int i) {
        this.contentColor = i;
        this.contentView.setTextColor(i);
    }

    public void setContentSingleLine(boolean z) {
        this.contentView.setSingleLine(z);
    }

    public void setTitleColor(int i) {
        this.titleColor = i;
        this.titleView.setTextColor(i);
    }

    public void showTitleView(Boolean bool) {
        if (bool.booleanValue()) {
            this.titleView.setVisibility(0);
        } else {
            this.titleView.setVisibility(8);
        }
    }

    public CommonMarkerView(@NonNull Context context, @NonNull MarkerViewValueFormatter markerViewValueFormatter) {
        super(context, markerViewValueFormatter);
        this.titleColor = ContextCompat.getColor(getContext(), R$color.lib_base_white_85alpha);
        this.contentColor = ContextCompat.getColor(getContext(), R$color.lib_base_white);
        Context context2 = getContext();
        int i = com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_line_circle_color;
        this.titleColorInNight = ContextCompat.getColor(context2, i);
        this.contentColorInNight = ContextCompat.getColor(getContext(), i);
        this.lineOffsetTop = UIUtil.dip(context, 4.0f);
        this.markerViewValueFormatter = markerViewValueFormatter;
        this.titleView = (TextView) findViewById(R$id.title);
        this.contentView = (TextView) findViewById(R$id.content);
        if (ml0.o(getContext())) {
            this.titleView.setTextColor(this.titleColorInNight);
            this.contentView.setTextColor(this.contentColorInNight);
            setBackgroundResource(R$drawable.lib_core_charts_commom_marker_view_bg_night);
            setIndicatorLineColor(ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_disturb_bar_hint_night));
        } else {
            this.titleView.setTextColor(this.titleColor);
            this.contentView.setTextColor(this.contentColor);
            setBackgroundResource(R$drawable.lib_core_charts_commom_marker_view_bg);
            setIndicatorLineColor(ContextCompat.getColor(getContext(), R$color.lib_base_black_85alpha));
        }
        setValueMarkerOffset(Utils.convertDpToPixel(2.0f));
        Paint paint = new Paint();
        this.mIndicatorLinePaint = paint;
        paint.setFlags(1);
        this.mIndicatorLinePaint.setStyle(Paint.Style.STROKE);
    }
}
