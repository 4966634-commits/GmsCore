package com.heytap.sports.home.view;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.renderer.SleepRoundChartRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.oplus.aiunit.vision.oth;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"Lcom/heytap/sports/home/view/SubsectionChart;", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", DBTableConstants.BreathRateTable.CONFIG, "", "setRadius", "radius", "", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SubsectionChart extends HealthTimeXBarChart {
    public SubsectionChart(@Nullable Context context) {
        super(context);
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXBarChart, com.heytap.health.core.widget.charts.HealthBarChart
    public void config() {
        super.config();
        setHighlightFullBarEnabled(true);
        this.mRenderer = new SleepRoundChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{oth.a(getContext(), 3.0f), oth.a(getContext(), 3.0f)}, 0.0f));
        setGridLinePos(new float[]{UIUtil.dip(getContext(), 0.0f), oth.e(getContext()) - UIUtil.dip(getContext(), 85.0f)});
        setDefaultBatHeightScale(0.0f);
        setVibrate(false);
        setShowYAxisStartLine(true);
        setYAxisLabelCount(2);
        customOffsetsEnabled(true, false, true, false);
        setOffsets(10.0f, 0.0f, 35.0f, 0.0f);
        ((HealthBarChart) this).barWidth = 0.5f;
        setVisibleXRange(6.0f, 6.0f);
        getXAxis().setLabelCount(7, false);
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void setRadius(float radius) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BaseBarChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer");
            ((BaseBarChartRenderer) dataRenderer).setRadius(Utils.convertDpToPixel(radius));
        }
    }

    public SubsectionChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SubsectionChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
