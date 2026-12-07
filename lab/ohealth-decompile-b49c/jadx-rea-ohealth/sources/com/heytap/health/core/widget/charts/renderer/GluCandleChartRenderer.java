package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.interfaces.dataprovider.CandleDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ICandleDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.GluCombineChart;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.animator.WaveAnimatorHelper;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0014J\u0010\u0010G\u001a\u00020\u000f2\u0006\u0010H\u001a\u000204H\u0002J8\u0010I\u001a\u00020B2\u0006\u0010J\u001a\u00020D2\u0006\u00103\u001a\u0002042\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020\u000fH\u0002J\"\u0010O\u001a\u00020B2\u0006\u0010P\u001a\u00020D2\u0006\u0010;\u001a\u00020<2\b\u0010Q\u001a\u0004\u0018\u00010\rH\u0002J*\u0010O\u001a\u00020B2\u0006\u0010P\u001a\u00020D2\u0006\u0010;\u001a\u00020<2\u0006\u0010R\u001a\u00020\"2\b\u0010Q\u001a\u0004\u0018\u00010\rH\u0002J$\u0010S\u001a\u00020B2\u0006\u0010T\u001a\u00020:2\b\u0010R\u001a\u0004\u0018\u00010\"2\b\u0010Q\u001a\u0004\u0018\u00010\rH\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\u001c\u0010*\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R\u001c\u0010-\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010$\"\u0004\b/\u0010&R\u001a\u00100\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010 R\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/GluCandleChartRenderer;", "Lcom/heytap/health/core/widget/charts/renderer/BaseCandleStickChartRenderer;", "chart", "Lcom/github/mikephil/charting/interfaces/dataprovider/CandleDataProvider;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/CandleDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "waveAnimatorHelper", "Lcom/heytap/health/core/widget/charts/animator/WaveAnimatorHelper;", "mBodyBuffers", "", "radius", "", "heightNumber", "getHeightNumber", "()F", "setHeightNumber", "(F)V", "lowNumber", "getLowNumber", "setLowNumber", "barWidth", "getBarWidth", "setBarWidth", "sectionDraw", "", "getSectionDraw", "()Z", "setSectionDraw", "(Z)V", "completeGradientColor", "Lcom/github/mikephil/charting/model/GradientColor;", "getCompleteGradientColor", "()Lcom/github/mikephil/charting/model/GradientColor;", "setCompleteGradientColor", "(Lcom/github/mikephil/charting/model/GradientColor;)V", "heightGradientColor", "getHeightGradientColor", "setHeightGradientColor", "normalGradientColor", "getNormalGradientColor", "setNormalGradientColor", "lowGradientColor", "getLowGradientColor", "setLowGradientColor", "candleMode", "getCandleMode", "setCandleMode", "maskColor", "", "getMaskColor", "()I", "setMaskColor", "(I)V", "maskPaint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "rectF", "Landroid/graphics/RectF;", "pair", "pair2", "drawDataSet", "", "c", "Landroid/graphics/Canvas;", "dataSet", "Lcom/github/mikephil/charting/interfaces/datasets/ICandleDataSet;", "getBarPhaseY", "index", "drawMask", "canvas", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "drawCanvas", "mBitmapCanvas", "fillArea", "gradientColor", "setPaintColor", "paint", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class GluCandleChartRenderer extends BaseCandleStickChartRenderer {
    private float barWidth;
    private boolean candleMode;

    @Nullable
    private GradientColor completeGradientColor;

    @Nullable
    private GradientColor heightGradientColor;
    private float heightNumber;

    @Nullable
    private GradientColor lowGradientColor;
    private float lowNumber;

    @NotNull
    private final float[] mBodyBuffers;
    private int maskColor;

    @NotNull
    private final Paint maskPaint;

    @Nullable
    private GradientColor normalGradientColor;

    @NotNull
    private final float[] pair;

    @NotNull
    private final float[] pair2;

    @NotNull
    private final Path path;
    private float radius;

    @NotNull
    private final RectF rectF;
    private boolean sectionDraw;

    @Nullable
    private WaveAnimatorHelper waveAnimatorHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GluCandleChartRenderer(@NotNull CandleDataProvider chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        this.mBodyBuffers = new float[4];
        this.radius = Utils.convertDpToPixel(2.0f);
        this.heightNumber = 7.8f;
        this.lowNumber = 3.9f;
        this.barWidth = 4.0f;
        Paint paint = new Paint(1);
        this.maskPaint = paint;
        this.pair = new float[4];
        this.pair2 = new float[4];
        paint.setStyle(Paint.Style.FILL);
        setDrawHighlightedCenterY(false);
        this.path = new Path();
        this.rectF = new RectF();
    }

    private final void drawCanvas(Canvas mBitmapCanvas, Path path, float[] fillArea) {
        if (fillArea == null || fillArea.length != 4) {
            return;
        }
        RtlTransformer.mirrorRectBufferX(this.mChart, this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentRight(), fillArea);
        mBitmapCanvas.save();
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        mBitmapCanvas.clipRect(fillArea[0], fillArea[1], fillArea[2], fillArea[3]);
        mBitmapCanvas.drawPath(path, this.mRenderPaint);
        mBitmapCanvas.restore();
    }

    private final void drawMask(Canvas canvas, int maskColor, float left, float top, float right, float bottom) {
        this.maskPaint.setColor(maskColor);
        canvas.drawRect(left, top, right, bottom, this.maskPaint);
    }

    private final float getBarPhaseY(int index) {
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        if (waveAnimatorHelper == null) {
            return this.mAnimator.getPhaseY();
        }
        Intrinsics.checkNotNull(waveAnimatorHelper);
        return waveAnimatorHelper.getBarPhaseY(this.mAnimator, index);
    }

    private final void setPaintColor(Paint paint, GradientColor gradientColor, float[] fillArea) {
        if (gradientColor == null || fillArea == null || fillArea.length != 4) {
            return;
        }
        float f = fillArea[0];
        paint.setShader(new LinearGradient(f, fillArea[1], fillArea[2], f, gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.MIRROR));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.CandleStickChartRenderer
    public void drawDataSet(@NotNull Canvas c, @NotNull ICandleDataSet dataSet) {
        char c2;
        char c3;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        if (this.candleMode) {
            ChartAnimator chartAnimator = this.mAnimator;
            if (chartAnimator instanceof CustomChartAnimator) {
                Intrinsics.checkNotNull(chartAnimator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
                this.waveAnimatorHelper = ((CustomChartAnimator) chartAnimator).getWaveAnimatorHelper();
            }
            Transformer transformer = this.mChart.getTransformer(dataSet.getAxisDependency());
            this.mXBounds.set(this.mChart, dataSet);
            this.path.reset();
            WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
            if (waveAnimatorHelper != null) {
                Intrinsics.checkNotNull(waveAnimatorHelper);
                ChartAnimator chartAnimator2 = this.mAnimator;
                BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
                waveAnimatorHelper.setBarPhases(dataSet, chartAnimator2, xBounds.min, xBounds.max);
            }
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            int i = xBounds2.min;
            int i2 = xBounds2.range + i;
            if (i <= i2) {
                while (true) {
                    CandleEntry candleEntry = (CandleEntry) dataSet.getEntryForIndex(i);
                    if (candleEntry == null) {
                        c2 = 3;
                        c3 = 0;
                    } else {
                        float x = candleEntry.getX();
                        float high = candleEntry.getHigh();
                        float low = candleEntry.getLow();
                        float[] fArr = this.mBodyBuffers;
                        c2 = 3;
                        float f = this.barWidth;
                        c3 = 0;
                        float f2 = 2;
                        fArr[0] = x - (f / f2);
                        fArr[1] = high;
                        fArr[2] = x + (f / f2);
                        fArr[3] = low;
                        transformer.pointValuesToPixel(fArr);
                        RtlTransformer.normalizeRectBuffer(this.mBodyBuffers);
                        float[] fArr2 = this.mBodyBuffers;
                        float fAbs = Math.abs(fArr2[2] - fArr2[0]);
                        float[] fArr3 = this.mBodyBuffers;
                        float fAbs2 = Math.abs(fArr3[3] - fArr3[1]);
                        if (fAbs2 < fAbs) {
                            float f3 = (fAbs - fAbs2) / 2.0f;
                            float[] fArr4 = this.mBodyBuffers;
                            float f4 = fArr4[1];
                            float f5 = fArr4[3];
                            if (f4 > f5) {
                                fArr4[1] = f4 + f3;
                                fArr4[3] = f5 - f3;
                            } else {
                                fArr4[1] = f4 - f3;
                                fArr4[3] = f5 + f3;
                            }
                        }
                        RectF rectF = this.rectF;
                        float[] fArr5 = this.mBodyBuffers;
                        rectF.left = fArr5[0];
                        rectF.top = fArr5[1];
                        rectF.right = fArr5[2];
                        rectF.bottom = fArr5[3];
                        Path path = this.path;
                        RectF animatedMidRectFByPhaseY = AnimatorUtil.INSTANCE.getAnimatedMidRectFByPhaseY(getBarPhaseY(i), this.rectF);
                        float f6 = this.radius;
                        path.addRoundRect(animatedMidRectFByPhaseY, new float[]{f6, f6, f6, f6, f6, f6, f6, f6}, Path.Direction.CW);
                    }
                    if (i == i2) {
                        break;
                    } else {
                        i++;
                    }
                }
            } else {
                c2 = 3;
                c3 = 0;
            }
            float fContentRight = this.mViewPortHandler.contentRight();
            if (this.needChangeMonthBar) {
                CandleDataProvider candleDataProvider = this.mChart;
                if (candleDataProvider instanceof GluCombineChart) {
                    Intrinsics.checkNotNull(candleDataProvider, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.GluCombineChart");
                    LocalDateTime lowestVisibleDate = ((GluCombineChart) candleDataProvider).getLowestVisibleDate();
                    if (lowestVisibleDate.getDayOfMonth() == 1) {
                        int iLengthOfMonth = lowestVisibleDate.toLocalDate().lengthOfMonth();
                        if (31 - iLengthOfMonth > 0) {
                            fContentRight = ((iLengthOfMonth * (this.mViewPortHandler.contentRight() - this.mViewPortHandler.contentLeft())) / 31) + this.mViewPortHandler.contentLeft();
                        }
                    }
                }
            }
            if (this.sectionDraw) {
                float[] fArr6 = this.pair;
                fArr6[c3] = 0.0f;
                fArr6[1] = this.heightNumber;
                fArr6[2] = 0.0f;
                fArr6[c2] = this.lowNumber;
                transformer.pointValuesToPixel(fArr6);
                this.pair[2] = fContentRight;
                GradientColor gradientColor = this.heightGradientColor;
                if (gradientColor != null) {
                    Path path2 = this.path;
                    Intrinsics.checkNotNull(gradientColor);
                    float fContentLeft = this.mViewPortHandler.contentLeft();
                    float fContentTop = this.mViewPortHandler.contentTop();
                    float[] fArr7 = this.pair;
                    float f7 = fArr7[2];
                    float f8 = fArr7[1];
                    float[] fArr8 = new float[4];
                    fArr8[c3] = fContentLeft;
                    fArr8[1] = fContentTop;
                    fArr8[2] = f7;
                    fArr8[c2] = f8;
                    drawCanvas(c, path2, gradientColor, fArr8);
                }
                GradientColor gradientColor2 = this.normalGradientColor;
                if (gradientColor2 != null) {
                    Path path3 = this.path;
                    Intrinsics.checkNotNull(gradientColor2);
                    float fContentLeft2 = this.mViewPortHandler.contentLeft();
                    float[] fArr9 = this.pair;
                    float f9 = fArr9[1];
                    float f10 = fArr9[2];
                    float f11 = fArr9[c2];
                    float[] fArr10 = new float[4];
                    fArr10[c3] = fContentLeft2;
                    fArr10[1] = f9;
                    fArr10[2] = f10;
                    fArr10[c2] = f11;
                    drawCanvas(c, path3, gradientColor2, fArr10);
                }
                GradientColor gradientColor3 = this.lowGradientColor;
                if (gradientColor3 != null) {
                    Path path4 = this.path;
                    Intrinsics.checkNotNull(gradientColor3);
                    float fContentLeft3 = this.mViewPortHandler.contentLeft();
                    float[] fArr11 = this.pair;
                    float f12 = fArr11[c2];
                    float f13 = fArr11[2];
                    float fContentBottom = this.mViewPortHandler.contentBottom();
                    float[] fArr12 = new float[4];
                    fArr12[c3] = fContentLeft3;
                    fArr12[1] = f12;
                    fArr12[2] = f13;
                    fArr12[c2] = fContentBottom;
                    drawCanvas(c, path4, gradientColor3, fArr12);
                }
            } else {
                GradientColor gradientColor4 = this.completeGradientColor;
                if (gradientColor4 != null) {
                    Path path5 = this.path;
                    Intrinsics.checkNotNull(gradientColor4);
                    float fContentLeft4 = this.mViewPortHandler.contentLeft();
                    float fContentTop2 = this.mViewPortHandler.contentTop();
                    float fContentRight2 = this.mViewPortHandler.contentRight();
                    float fContentBottom2 = this.mViewPortHandler.contentBottom();
                    float[] fArr13 = new float[4];
                    fArr13[c3] = fContentLeft4;
                    fArr13[1] = fContentTop2;
                    fArr13[2] = fContentRight2;
                    fArr13[c2] = fContentBottom2;
                    drawCanvas(c, path5, gradientColor4, fArr13);
                } else {
                    this.mRenderPaint.setColor(dataSet.getColor());
                    Path path6 = this.path;
                    float fContentLeft5 = this.mViewPortHandler.contentLeft();
                    float fContentTop3 = this.mViewPortHandler.contentTop();
                    float fContentRight3 = this.mViewPortHandler.contentRight();
                    float fContentBottom3 = this.mViewPortHandler.contentBottom();
                    float[] fArr14 = new float[4];
                    fArr14[c3] = fContentLeft5;
                    fArr14[1] = fContentTop3;
                    fArr14[2] = fContentRight3;
                    fArr14[c2] = fContentBottom3;
                    drawCanvas(c, path6, fArr14);
                }
            }
            if (this.needChangeMonthBar && fContentRight < this.mViewPortHandler.contentRight()) {
                int i3 = this.notWholeMonthBarColor;
                GradientColor gradientColor5 = new GradientColor(i3, i3);
                Path path7 = this.path;
                float fContentTop4 = this.mViewPortHandler.contentTop();
                float fContentRight4 = this.mViewPortHandler.contentRight();
                float fContentBottom4 = this.mViewPortHandler.contentBottom();
                float[] fArr15 = new float[4];
                fArr15[c3] = fContentRight;
                fArr15[1] = fContentTop4;
                fArr15[2] = fContentRight4;
                fArr15[c2] = fContentBottom4;
                drawCanvas(c, path7, gradientColor5, fArr15);
            }
            if (this.maskColor != 0) {
                float[] fArr16 = this.pair2;
                fArr16[c3] = 0.0f;
                fArr16[1] = this.heightNumber;
                fArr16[2] = 0.0f;
                fArr16[c2] = this.lowNumber;
                transformer.pointValuesToPixel(fArr16);
                drawMask(c, this.maskColor, this.mViewPortHandler.contentLeft(), this.pair2[1], this.mViewPortHandler.contentRight(), this.pair2[c2]);
            }
        }
    }

    public final float getBarWidth() {
        return this.barWidth;
    }

    public final boolean getCandleMode() {
        return this.candleMode;
    }

    @Nullable
    public final GradientColor getCompleteGradientColor() {
        return this.completeGradientColor;
    }

    @Nullable
    public final GradientColor getHeightGradientColor() {
        return this.heightGradientColor;
    }

    public final float getHeightNumber() {
        return this.heightNumber;
    }

    @Nullable
    public final GradientColor getLowGradientColor() {
        return this.lowGradientColor;
    }

    public final float getLowNumber() {
        return this.lowNumber;
    }

    public final int getMaskColor() {
        return this.maskColor;
    }

    @Nullable
    public final GradientColor getNormalGradientColor() {
        return this.normalGradientColor;
    }

    public final boolean getSectionDraw() {
        return this.sectionDraw;
    }

    public final void setBarWidth(float f) {
        this.barWidth = f;
    }

    public final void setCandleMode(boolean z) {
        this.candleMode = z;
    }

    public final void setCompleteGradientColor(@Nullable GradientColor gradientColor) {
        this.completeGradientColor = gradientColor;
    }

    public final void setHeightGradientColor(@Nullable GradientColor gradientColor) {
        this.heightGradientColor = gradientColor;
    }

    public final void setHeightNumber(float f) {
        this.heightNumber = f;
    }

    public final void setLowGradientColor(@Nullable GradientColor gradientColor) {
        this.lowGradientColor = gradientColor;
    }

    public final void setLowNumber(float f) {
        this.lowNumber = f;
    }

    public final void setMaskColor(int i) {
        this.maskColor = i;
    }

    public final void setNormalGradientColor(@Nullable GradientColor gradientColor) {
        this.normalGradientColor = gradientColor;
    }

    public final void setSectionDraw(boolean z) {
        this.sectionDraw = z;
    }

    private final void drawCanvas(Canvas mBitmapCanvas, Path path, GradientColor gradientColor, float[] fillArea) {
        if (fillArea == null || fillArea.length != 4) {
            return;
        }
        RtlTransformer.mirrorRectBufferX(this.mChart, this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentRight(), fillArea);
        mBitmapCanvas.save();
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        mBitmapCanvas.clipRect(fillArea[0], fillArea[1], fillArea[2], fillArea[3]);
        Paint mRenderPaint = this.mRenderPaint;
        Intrinsics.checkNotNullExpressionValue(mRenderPaint, "mRenderPaint");
        setPaintColor(mRenderPaint, gradientColor, fillArea);
        mBitmapCanvas.drawPath(path, this.mRenderPaint);
        mBitmapCanvas.restore();
    }
}
