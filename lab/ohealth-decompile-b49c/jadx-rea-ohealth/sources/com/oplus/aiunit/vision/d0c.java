package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.highlight.PieHighlighter;
import com.heytap.health.menstrual_period.view.MenstrualPieChart;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/d0c;", "Lcom/github/mikephil/charting/highlight/PieHighlighter;", "Lcom/heytap/health/menstrual_period/view/MenstrualPieChart;", "chart", "<init>", "(Lcom/heytap/health/menstrual_period/view/MenstrualPieChart;)V", "", "x", "y", "Lcom/github/mikephil/charting/highlight/Highlight;", "getHighlight", "(FF)Lcom/github/mikephil/charting/highlight/Highlight;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class d0c extends PieHighlighter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0c(@NotNull MenstrualPieChart chart) {
        super(chart);
        Intrinsics.checkNotNullParameter(chart, "chart");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.highlight.PieRadarHighlighter, com.github.mikephil.charting.highlight.IHighlighter
    @Nullable
    public Highlight getHighlight(float x, float y) {
        ((PieChart) this.mChart).distanceToCenter(x, y);
        float angleForPoint = ((PieChart) this.mChart).getAngleForPoint(x, y);
        T t = this.mChart;
        if (t != 0) {
            angleForPoint /= ((PieChart) t).getAnimator().getPhaseY();
        }
        int indexForAngle = ((PieChart) this.mChart).getIndexForAngle(angleForPoint);
        if (indexForAngle < 0 || indexForAngle >= ((PieData) ((PieChart) this.mChart).getData()).getMaxEntryCountSet().getEntryCount()) {
            return null;
        }
        return getClosestHighlight(indexForAngle, x, y);
    }
}
