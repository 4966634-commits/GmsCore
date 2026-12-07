package com.oplus.aiunit.vision;

import android.graphics.Paint;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.CombinedChartRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u0017R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/hwp;", "Lcom/github/mikephil/charting/renderer/CombinedChartRenderer;", "Lcom/github/mikephil/charting/charts/CombinedChart;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/charts/CombinedChart;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "", "createRenderers", "()V", "Lcom/github/mikephil/charting/model/GradientColor;", "heightGradientColor", "normalGradientColor", "lowGradientColor", "", "maskColor", "b", "(Lcom/github/mikephil/charting/model/GradientColor;Lcom/github/mikephil/charting/model/GradientColor;Lcom/github/mikephil/charting/model/GradientColor;I)V", "type", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "", "ifDrawMask", "c", "(Z)V", "setMaskColor", "Lcom/oplus/aiunit/vision/ryp;", "Lcom/oplus/aiunit/vision/ryp;", "gluLineChartRenderer", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class hwp extends CombinedChartRenderer {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public ryp gluLineChartRenderer;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CombinedChart.DrawOrder.values().length];
            try {
                iArr[CombinedChart.DrawOrder.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwp(@NotNull CombinedChart chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        ChartAnimator mAnimator = this.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        ryp rypVar = new ryp(chart, mAnimator, mViewPortHandler);
        this.gluLineChartRenderer = rypVar;
        Intrinsics.checkNotNull(rypVar);
        rypVar.getPaintRender().setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a(int type) {
        ryp rypVar = this.gluLineChartRenderer;
        if (rypVar != null) {
            rypVar.b(type);
        }
    }

    public final void b(@NotNull GradientColor heightGradientColor, @NotNull GradientColor normalGradientColor, @NotNull GradientColor lowGradientColor, int maskColor) {
        Intrinsics.checkNotNullParameter(heightGradientColor, "heightGradientColor");
        Intrinsics.checkNotNullParameter(normalGradientColor, "normalGradientColor");
        Intrinsics.checkNotNullParameter(lowGradientColor, "lowGradientColor");
        ryp rypVar = this.gluLineChartRenderer;
        if (rypVar != null) {
            rypVar.setHeightGradientColor(heightGradientColor);
        }
        ryp rypVar2 = this.gluLineChartRenderer;
        if (rypVar2 != null) {
            rypVar2.setNormalGradientColor(normalGradientColor);
        }
        ryp rypVar3 = this.gluLineChartRenderer;
        if (rypVar3 != null) {
            rypVar3.setLowGradientColor(lowGradientColor);
        }
        ryp rypVar4 = this.gluLineChartRenderer;
        if (rypVar4 != null) {
            rypVar4.setMaskColor(maskColor);
        }
    }

    public final void c(boolean ifDrawMask) {
        ryp rypVar = this.gluLineChartRenderer;
        if (rypVar != null) {
            rypVar.c(ifDrawMask);
        }
    }

    @Override // com.github.mikephil.charting.renderer.CombinedChartRenderer
    public void createRenderers() {
        ryp rypVar;
        super.createRenderers();
        this.mRenderers.clear();
        CombinedChart combinedChart = (CombinedChart) this.mChart.get();
        if (combinedChart != null) {
            CombinedChart.DrawOrder[] drawOrder = combinedChart.getDrawOrder();
            int length = drawOrder.length;
            for (int i = 0; i < length; i++) {
                CombinedChart.DrawOrder drawOrder2 = drawOrder[i];
                if ((drawOrder2 == null ? -1 : a.$EnumSwitchMapping$0[drawOrder2.ordinal()]) == 1 && combinedChart.getLineData() != null && (rypVar = this.gluLineChartRenderer) != null) {
                    this.mRenderers.add(rypVar);
                }
            }
        }
    }

    public final void setMaskColor(int maskColor) {
        ryp rypVar = this.gluLineChartRenderer;
        if (rypVar != null) {
            rypVar.setMaskColor(maskColor);
        }
    }
}
