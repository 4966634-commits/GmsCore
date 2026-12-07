package com.oplus.aiunit.vision;

import android.graphics.Paint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.CombinedChartRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b!\u0010\u001cJ\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010*¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/b53;", "Lcom/github/mikephil/charting/renderer/CombinedChartRenderer;", "Lcom/github/mikephil/charting/charts/CombinedChart;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/charts/CombinedChart;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "", "createRenderers", "()V", "Lcom/github/mikephil/charting/model/GradientColor;", "excellentGradientColor", "goodGradientColor", "normalGradientColor", "restGradientColor", "", "maskColor", "c", "(Lcom/github/mikephil/charting/model/GradientColor;Lcom/github/mikephil/charting/model/GradientColor;Lcom/github/mikephil/charting/model/GradientColor;Lcom/github/mikephil/charting/model/GradientColor;I)V", "", "baseLines", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "type", "b", "(I)V", "", "ifDrawMask", "d", "(Z)V", "setMaskColor", "", "xCutInterval", "setXCutInterval", "(F)V", "Lcom/oplus/aiunit/vision/vua;", "Lcom/oplus/aiunit/vision/vua;", "gluLineChartRenderer", "Lcom/oplus/aiunit/vision/bi9;", "Lcom/oplus/aiunit/vision/bi9;", "gluBarChartRenderer", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class b53 extends CombinedChartRenderer {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public vua gluLineChartRenderer;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public bi9 gluBarChartRenderer;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CombinedChart.DrawOrder.values().length];
            try {
                iArr[CombinedChart.DrawOrder.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CombinedChart.DrawOrder.BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b53(@NotNull CombinedChart chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        ChartAnimator mAnimator = this.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        vua vuaVar = new vua(chart, mAnimator, mViewPortHandler);
        this.gluLineChartRenderer = vuaVar;
        Intrinsics.checkNotNull(vuaVar);
        vuaVar.getPaintRender().setStrokeCap(Paint.Cap.ROUND);
        bi9 bi9Var = new bi9(chart, this.mAnimator, this.mViewPortHandler);
        this.gluBarChartRenderer = bi9Var;
        bi9Var.setForceRadiusHalfBarWidth(true);
        bi9 bi9Var2 = this.gluBarChartRenderer;
        if (bi9Var2 != null) {
            bi9Var2.setShowBarRoundTop(true);
        }
        bi9 bi9Var3 = this.gluBarChartRenderer;
        if (bi9Var3 != null) {
            bi9Var3.setShowBarRoundBottom(true);
        }
        bi9 bi9Var4 = this.gluBarChartRenderer;
        if (bi9Var4 != null) {
            bi9Var4.setRadius(Utils.convertDpToPixel(10.0f));
        }
    }

    public final void a(@NotNull List<Integer> baseLines) {
        Intrinsics.checkNotNullParameter(baseLines, "baseLines");
        vua vuaVar = this.gluLineChartRenderer;
        if (vuaVar != null) {
            vuaVar.k(baseLines);
        }
    }

    public final void b(int type) {
        vua vuaVar = this.gluLineChartRenderer;
        if (vuaVar != null) {
            vuaVar.g(type);
        }
    }

    public final void c(@NotNull GradientColor excellentGradientColor, @NotNull GradientColor goodGradientColor, @NotNull GradientColor normalGradientColor, @NotNull GradientColor restGradientColor, int maskColor) {
        Intrinsics.checkNotNullParameter(excellentGradientColor, "excellentGradientColor");
        Intrinsics.checkNotNullParameter(goodGradientColor, "goodGradientColor");
        Intrinsics.checkNotNullParameter(normalGradientColor, "normalGradientColor");
        Intrinsics.checkNotNullParameter(restGradientColor, "restGradientColor");
        vua vuaVar = this.gluLineChartRenderer;
        if (vuaVar != null) {
            vuaVar.h(excellentGradientColor);
        }
        vua vuaVar2 = this.gluLineChartRenderer;
        if (vuaVar2 != null) {
            vuaVar2.i(goodGradientColor);
        }
        vua vuaVar3 = this.gluLineChartRenderer;
        if (vuaVar3 != null) {
            vuaVar3.setNormalGradientColor(normalGradientColor);
        }
        vua vuaVar4 = this.gluLineChartRenderer;
        if (vuaVar4 != null) {
            vuaVar4.l(restGradientColor);
        }
        vua vuaVar5 = this.gluLineChartRenderer;
        if (vuaVar5 != null) {
            vuaVar5.setMaskColor(maskColor);
        }
    }

    @Override // com.github.mikephil.charting.renderer.CombinedChartRenderer
    public void createRenderers() {
        vua vuaVar;
        bi9 bi9Var;
        super.createRenderers();
        this.mRenderers.clear();
        CombinedChart combinedChart = (CombinedChart) this.mChart.get();
        if (combinedChart != null) {
            CombinedChart.DrawOrder[] drawOrder = combinedChart.getDrawOrder();
            int length = drawOrder.length;
            for (int i = 0; i < length; i++) {
                CombinedChart.DrawOrder drawOrder2 = drawOrder[i];
                int i2 = drawOrder2 == null ? -1 : a.$EnumSwitchMapping$0[drawOrder2.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2 && combinedChart.getBarData() != null && (bi9Var = this.gluBarChartRenderer) != null) {
                        this.mRenderers.add(bi9Var);
                    }
                } else if (combinedChart.getLineData() != null && (vuaVar = this.gluLineChartRenderer) != null) {
                    this.mRenderers.add(vuaVar);
                }
            }
        }
    }

    public final void d(boolean ifDrawMask) {
        vua vuaVar = this.gluLineChartRenderer;
        if (vuaVar != null) {
            vuaVar.j(ifDrawMask);
        }
    }

    public final void setMaskColor(int maskColor) {
        vua vuaVar = this.gluLineChartRenderer;
        if (vuaVar != null) {
            vuaVar.setMaskColor(maskColor);
        }
    }

    public final void setXCutInterval(float xCutInterval) {
        vua vuaVar = this.gluLineChartRenderer;
        if (vuaVar != null) {
            vuaVar.setXCutInterval(xCutInterval);
        }
    }
}
