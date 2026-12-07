package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.renderer.CombinedChartRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ytl;", "Lcom/github/mikephil/charting/renderer/CombinedChartRenderer;", "Lcom/github/mikephil/charting/charts/CombinedChart;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/charts/CombinedChart;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "", "createRenderers", "()V", "", "", "baseLines", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "type", "c", "(I)V", "color", "b", "Lcom/oplus/aiunit/vision/ttl;", "Lcom/oplus/aiunit/vision/ttl;", "gluBarChartRenderer", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ytl extends CombinedChartRenderer {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public ttl gluBarChartRenderer;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CombinedChart.DrawOrder.values().length];
            try {
                iArr[CombinedChart.DrawOrder.BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ytl(@NotNull CombinedChart chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        ttl ttlVar = new ttl(chart, this.mAnimator, this.mViewPortHandler);
        this.gluBarChartRenderer = ttlVar;
        ttlVar.setForceRadiusHalfBarWidth(true);
        ttl ttlVar2 = this.gluBarChartRenderer;
        if (ttlVar2 != null) {
            ttlVar2.setShowBarRoundTop(true);
        }
        ttl ttlVar3 = this.gluBarChartRenderer;
        if (ttlVar3 != null) {
            ttlVar3.setRadius(Utils.convertDpToPixel(10.0f));
        }
    }

    public final void a(@NotNull List<Integer> baseLines) {
        Intrinsics.checkNotNullParameter(baseLines, "baseLines");
    }

    public final void b(int color) {
        ttl ttlVar = this.gluBarChartRenderer;
        if (ttlVar != null) {
            ttlVar.a(color);
        }
    }

    public final void c(int type) {
    }

    @Override // com.github.mikephil.charting.renderer.CombinedChartRenderer
    public void createRenderers() {
        ttl ttlVar;
        super.createRenderers();
        this.mRenderers.clear();
        CombinedChart combinedChart = (CombinedChart) this.mChart.get();
        if (combinedChart != null) {
            CombinedChart.DrawOrder[] drawOrder = combinedChart.getDrawOrder();
            int length = drawOrder.length;
            for (int i = 0; i < length; i++) {
                CombinedChart.DrawOrder drawOrder2 = drawOrder[i];
                if ((drawOrder2 == null ? -1 : a.$EnumSwitchMapping$0[drawOrder2.ordinal()]) == 1 && combinedChart.getBarData() != null && (ttlVar = this.gluBarChartRenderer) != null) {
                    this.mRenderers.add(ttlVar);
                }
            }
        }
    }
}
