package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.data.HealthLimitLine;
import com.heytap.health.core.widget.charts.data.LabelPos;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 <2\u00020\u0001:\u0002<=B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0014J\b\u0010$\u001a\u00020!H\u0002J\u0010\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020'H\u0016J \u0010(\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001cH\u0014J\u0010\u0010,\u001a\u00020!2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010-\u001a\u00020!2\u0006\u0010&\u001a\u00020'H\u0016J \u0010.\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\u001cH\u0002J \u00101\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\rH\u0002J\u0010\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\rH\u0002J\u0010\u00106\u001a\u00020\u00162\u0006\u00107\u001a\u00020\rH\u0002J\u0018\u00108\u001a\u00020\u00162\u0006\u00109\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020\u001eH\u0002J\u000e\u0010;\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/SportYAxisRenderer;", "Lcom/heytap/health/core/widget/charts/renderer/HealthYAxisRenderer;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "yAxis", "Lcom/github/mikephil/charting/components/YAxis;", "trans", "Lcom/github/mikephil/charting/utils/Transformer;", "<init>", "(Lcom/github/mikephil/charting/utils/ViewPortHandler;Lcom/github/mikephil/charting/components/YAxis;Lcom/github/mikephil/charting/utils/Transformer;)V", "limitLabelBgRect", "Landroid/graphics/RectF;", "limitLabelBgHorizontalPadding", "", "limitLabelBgVerticalPadding", "drawLabelMinY", "drawLabelMaxY", "limitLabelBgRectRangeArray", "", "limitClippingRectRange", "Lcom/heytap/health/core/widget/charts/renderer/SportYAxisRenderer$LimitClippingRectRange;", "noDrawFirstEndLastYLabel", "", "getNoDrawFirstEndLastYLabel", "()Z", "setNoDrawFirstEndLastYLabel", "(Z)V", "limitLineArray", "", "yLabelsPosList", "Lcom/heytap/health/core/widget/charts/data/LabelPos;", "yLabelsPosMargin", "computeAxisValues", "", "min", "max", "computeLabelRange", "renderLimitLines", "c", "Landroid/graphics/Canvas;", "renderLimitLabel", CmcdData.STREAM_TYPE_LIVE, "Lcom/github/mikephil/charting/components/LimitLine;", "pts", "setLimitLabelBgPadding", "renderAxisLabels", "drawYLabels", "fixedPosition", "positions", "drawLabel", "textHeightHalf", "textBaseLinePos", "labelPosBorder", "yPos", "judgeLabelCoincideWithLimit", "y", "isMixedLabelPos", "prevLabelPos", "curLabelPos", "setLimitClippingRectRange", "Companion", "LimitClippingRectRange", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportYAxisRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportYAxisRenderer.kt\ncom/heytap/health/core/widget/charts/renderer/SportYAxisRenderer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,497:1\n1869#2,2:498\n*S KotlinDebug\n*F\n+ 1 SportYAxisRenderer.kt\ncom/heytap/health/core/widget/charts/renderer/SportYAxisRenderer\n*L\n447#1:498,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SportYAxisRenderer extends HealthYAxisRenderer {

    @NotNull
    private static final String TAG = "SportYAxisRenderer";
    private float drawLabelMaxY;
    private float drawLabelMinY;

    @NotNull
    private LimitClippingRectRange limitClippingRectRange;
    private final float limitLabelBgHorizontalPadding;

    @NotNull
    private final RectF limitLabelBgRect;

    @NotNull
    private List<Float> limitLabelBgRectRangeArray;
    private final float limitLabelBgVerticalPadding;

    @NotNull
    private float[] limitLineArray;
    private boolean noDrawFirstEndLastYLabel;

    @NotNull
    private List<LabelPos> yLabelsPosList;
    private final float yLabelsPosMargin;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/SportYAxisRenderer$LimitClippingRectRange;", "", "<init>", "(Ljava/lang/String;I)V", "FOLLOW_GRID_LINE", "FOLLOW_CHART", "DEFAULT", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LimitClippingRectRange {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LimitClippingRectRange[] $VALUES;
        public static final LimitClippingRectRange FOLLOW_GRID_LINE = new LimitClippingRectRange("FOLLOW_GRID_LINE", 0);
        public static final LimitClippingRectRange FOLLOW_CHART = new LimitClippingRectRange("FOLLOW_CHART", 1);
        public static final LimitClippingRectRange DEFAULT = new LimitClippingRectRange("DEFAULT", 2);

        private static final /* synthetic */ LimitClippingRectRange[] $values() {
            return new LimitClippingRectRange[]{FOLLOW_GRID_LINE, FOLLOW_CHART, DEFAULT};
        }

        static {
            LimitClippingRectRange[] limitClippingRectRangeArr$values = $values();
            $VALUES = limitClippingRectRangeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(limitClippingRectRangeArr$values);
        }

        private LimitClippingRectRange(String str, int i) {
        }

        @NotNull
        public static EnumEntries<LimitClippingRectRange> getEntries() {
            return $ENTRIES;
        }

        public static LimitClippingRectRange valueOf(String str) {
            return (LimitClippingRectRange) Enum.valueOf(LimitClippingRectRange.class, str);
        }

        public static LimitClippingRectRange[] values() {
            return (LimitClippingRectRange[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LimitClippingRectRange.values().length];
            try {
                iArr[LimitClippingRectRange.FOLLOW_CHART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LimitClippingRectRange.FOLLOW_GRID_LINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportYAxisRenderer(@NotNull ViewPortHandler viewPortHandler, @NotNull YAxis yAxis, @NotNull Transformer trans) {
        super(viewPortHandler, yAxis, trans);
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        Intrinsics.checkNotNullParameter(yAxis, "yAxis");
        Intrinsics.checkNotNullParameter(trans, "trans");
        this.limitLabelBgRect = new RectF();
        this.limitLabelBgHorizontalPadding = Utils.convertDpToPixel(4.0f);
        this.limitLabelBgVerticalPadding = Utils.convertDpToPixel(2.0f);
        this.limitLabelBgRectRangeArray = new ArrayList();
        this.limitClippingRectRange = LimitClippingRectRange.DEFAULT;
        this.limitLineArray = new float[2];
        this.yLabelsPosList = new ArrayList();
        this.yLabelsPosMargin = Utils.convertDpToPixel(6.0f);
    }

    private final void computeLabelRange() {
        float[] transformedPositions = getTransformedPositions();
        int i = this.mYAxis.isDrawTopYLabelEntryEnabled() ? this.mYAxis.mEntryCount : this.mYAxis.mEntryCount - 1;
        float fCalcTextHeight = (Utils.calcTextHeight(this.mAxisLabelPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS) / 2.5f) + this.mYAxis.getYOffset();
        float f = 0.0f;
        this.drawLabelMaxY = (!this.mYAxis.isDrawBottomYLabelEntryEnabled() || transformedPositions.length <= 1) ? 0.0f : transformedPositions[1] - (fCalcTextHeight / 2);
        if (this.mYAxis.isDrawTopYLabelEntryEnabled() && transformedPositions.length > 1) {
            f = transformedPositions[((i - 1) * 2) + 1] + fCalcTextHeight;
        }
        this.drawLabelMinY = f;
    }

    private final void drawLabel(Canvas c, float textHeightHalf, float textBaseLinePos) {
        if (this.yLabelsPosList.isEmpty()) {
            return;
        }
        if (this.yLabelsPosList.size() == 1) {
            LabelPos labelPos = this.yLabelsPosList.get(0);
            c.drawText(labelPos.getText(), labelPos.getX(), labelPos.getY(), this.mAxisLabelPaint);
            return;
        }
        List<LabelPos> list = this.yLabelsPosList;
        if (list.get(list.size() - 1).getY() < this.drawLabelMinY) {
            for (int size = this.yLabelsPosList.size() - 2; size >= 0; size--) {
                LabelPos labelPos2 = this.yLabelsPosList.get(size + 1);
                LabelPos labelPos3 = this.yLabelsPosList.get(size);
                if (isMixedLabelPos(labelPos2, labelPos3)) {
                    if (!labelPos2.getIsCalibration()) {
                        labelPos2.setY(labelPosBorder((((((labelPos2.getTextRectBottom() - labelPos3.getTextRectTop()) / 2) + labelPos3.getTextRectTop()) - textHeightHalf) + textBaseLinePos) - this.yLabelsPosMargin));
                        labelPos2.setCenterY(labelPos2.getY() - textBaseLinePos);
                        labelPos2.setTextRectBottom(labelPos2.getCenterY() + textHeightHalf);
                        labelPos2.setTextRectTop(labelPos2.getCenterY() - textHeightHalf);
                        labelPos2.setCalibration(true);
                    }
                    labelPos3.setY(labelPos2.getTextRectBottom() + textHeightHalf + textBaseLinePos + this.yLabelsPosMargin);
                    labelPos3.setCenterY(labelPos3.getY() - textBaseLinePos);
                    labelPos3.setTextRectBottom(labelPos3.getCenterY() + textHeightHalf);
                    labelPos3.setTextRectTop(labelPos3.getCenterY() - textHeightHalf);
                    labelPos3.setCalibration(true);
                }
            }
        } else {
            int size2 = this.yLabelsPosList.size();
            for (int i = 1; i < size2; i++) {
                LabelPos labelPos4 = this.yLabelsPosList.get(i - 1);
                LabelPos labelPos5 = this.yLabelsPosList.get(i);
                if (isMixedLabelPos(labelPos4, labelPos5)) {
                    if (!labelPos4.getIsCalibration()) {
                        labelPos4.setY(labelPosBorder(((labelPos4.getTextRectBottom() - labelPos5.getTextRectTop()) / 2) + labelPos5.getTextRectTop() + textHeightHalf + textBaseLinePos + this.yLabelsPosMargin));
                        labelPos4.setCenterY(labelPos4.getY() - textBaseLinePos);
                        labelPos4.setTextRectBottom(labelPos4.getCenterY() + textHeightHalf);
                        labelPos4.setTextRectTop(labelPos4.getCenterY() - textHeightHalf);
                        labelPos4.setCalibration(true);
                    }
                    labelPos5.setY(((labelPos4.getTextRectTop() - textHeightHalf) + textBaseLinePos) - this.yLabelsPosMargin);
                    labelPos5.setCenterY(labelPos5.getY() - textBaseLinePos);
                    labelPos5.setTextRectBottom(labelPos5.getCenterY() + textHeightHalf);
                    labelPos5.setTextRectTop(labelPos5.getCenterY() - textHeightHalf);
                    labelPos5.setCalibration(true);
                }
            }
        }
        for (LabelPos labelPos6 : this.yLabelsPosList) {
            c.drawText(labelPos6.getText(), labelPos6.getX(), labelPos6.getY(), this.mAxisLabelPaint);
        }
    }

    private final void drawYLabels(Canvas c, float fixedPosition, float[] positions) {
        float fCalcTextHeight = Utils.calcTextHeight(this.mAxisLabelPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        float f = fCalcTextHeight / 2.0f;
        float f2 = fCalcTextHeight / 2.5f;
        float yOffset = this.mYAxis.getYOffset() + f2;
        int i = !this.mYAxis.isDrawBottomYLabelEntryEnabled() ? 1 : 0;
        int i2 = this.mYAxis.isDrawTopYLabelEntryEnabled() ? this.mYAxis.mEntryCount : this.mYAxis.mEntryCount - 1;
        while (i < i2) {
            if ((this.drawZeroYLabel || i != 0) && ((this.drawTopGridLine || i != i2 - 1) && ((!this.noDrawFirstEndLastYLabel || (i != 0 && i != i2 - 1)) && !judgeAxisValueInLimit(this.mYAxis.mEntries[i])))) {
                String formattedLabel = this.mYAxis.getFormattedLabel(i);
                this.mAxisLabelPaint.setAntiAlias(true);
                float f3 = (i != 0 || yOffset <= 0.0f) ? i == i2 + (-1) ? positions[(i * 2) + 1] + yOffset : positions[(i * 2) + 1] + f2 : positions[1] - (yOffset / 2);
                if (!judgeLabelCoincideWithLimit(f3)) {
                    float f4 = f3 - f2;
                    LabelPos labelPos = new LabelPos();
                    Intrinsics.checkNotNull(formattedLabel);
                    labelPos.setText(formattedLabel);
                    labelPos.setX(fixedPosition);
                    labelPos.setY(f3);
                    labelPos.setCenterY(f4);
                    labelPos.setTextRectTop(f4 - f);
                    labelPos.setTextRectBottom(f4 + f);
                    this.yLabelsPosList.add(labelPos);
                }
            }
            i++;
        }
        drawLabel(c, f, f2);
    }

    private final boolean isMixedLabelPos(LabelPos prevLabelPos, LabelPos curLabelPos) {
        float textRectTop = prevLabelPos.getTextRectTop() - this.yLabelsPosMargin;
        float textRectBottom = prevLabelPos.getTextRectBottom() + this.yLabelsPosMargin;
        if (curLabelPos.getTextRectTop() <= textRectTop || curLabelPos.getTextRectTop() >= textRectBottom) {
            return curLabelPos.getTextRectBottom() > textRectTop && curLabelPos.getTextRectBottom() < textRectBottom;
        }
        return true;
    }

    private final boolean judgeLabelCoincideWithLimit(float y) {
        for (int i = 0; i < this.limitLabelBgRectRangeArray.size(); i += 4) {
            float fFloatValue = this.limitLabelBgRectRangeArray.get(i + 1).floatValue();
            float fFloatValue2 = this.limitLabelBgRectRangeArray.get(i + 3).floatValue();
            if (fFloatValue <= y && y <= fFloatValue2) {
                return true;
            }
        }
        return false;
    }

    private final float labelPosBorder(float yPos) {
        float f = this.drawLabelMaxY;
        if (f != 0.0f && yPos > f) {
            return f;
        }
        float f2 = this.drawLabelMinY;
        return (f2 != 0.0f && yPos < f2) ? f2 : yPos;
    }

    private final void setLimitLabelBgPadding(RectF limitLabelBgRect) {
        float f = limitLabelBgRect.left;
        float f2 = this.limitLabelBgHorizontalPadding;
        limitLabelBgRect.left = f - f2;
        float f3 = limitLabelBgRect.top;
        float f4 = this.limitLabelBgVerticalPadding;
        limitLabelBgRect.top = f3 - f4;
        limitLabelBgRect.right += f2;
        limitLabelBgRect.bottom += f4;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void computeAxisValues(float min, float max) {
        super.computeAxisValues(min, max);
        computeLabelRange();
    }

    public final boolean getNoDrawFirstEndLastYLabel() {
        return this.noDrawFirstEndLastYLabel;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer, com.github.mikephil.charting.renderer.YAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderAxisLabels(@NotNull Canvas c) {
        float fContentRight;
        float fContentRight2;
        float f;
        Intrinsics.checkNotNullParameter(c, "c");
        if (this.mYAxis.isEnabled() && this.mYAxis.isDrawLabelsEnabled()) {
            float[] transformedPositions = getTransformedPositions();
            this.yLabelsPosList.clear();
            this.mAxisLabelPaint.setTypeface(this.mYAxis.getTypeface());
            this.mAxisLabelPaint.setTextSize(this.mYAxis.getTextSize());
            this.mAxisLabelPaint.setColor(this.mYAxis.getTextColor());
            float xOffset = this.mYAxis.getXOffset();
            YAxis.AxisDependency axisDependencyVisualAxisDependency = visualAxisDependency();
            YAxis.YAxisLabelPosition labelPosition = this.mYAxis.getLabelPosition();
            if (axisDependencyVisualAxisDependency == YAxis.AxisDependency.LEFT) {
                if (labelPosition == YAxis.YAxisLabelPosition.OUTSIDE_CHART) {
                    this.mAxisLabelPaint.setTextAlign(Paint.Align.RIGHT);
                    fContentRight = this.mViewPortHandler.offsetLeft();
                    f = fContentRight - xOffset;
                } else {
                    this.mAxisLabelPaint.setTextAlign(Paint.Align.LEFT);
                    fContentRight2 = this.mViewPortHandler.offsetLeft();
                    f = fContentRight2 + xOffset;
                }
            } else if (labelPosition == YAxis.YAxisLabelPosition.OUTSIDE_CHART) {
                this.mAxisLabelPaint.setTextAlign(Paint.Align.LEFT);
                fContentRight2 = this.mViewPortHandler.contentRight();
                f = fContentRight2 + xOffset;
            } else {
                this.mAxisLabelPaint.setTextAlign(Paint.Align.RIGHT);
                fContentRight = this.mViewPortHandler.contentRight();
                f = fContentRight - xOffset;
            }
            Intrinsics.checkNotNull(transformedPositions);
            drawYLabels(c, f, transformedPositions);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0052 A[PHI: r4
  0x0052: PHI (r4v32 float) = (r4v4 float), (r4v3 float) binds: [B:16:0x005d, B:10:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void renderLimitLabel(@NotNull Canvas c, @NotNull LimitLine l, @NotNull float[] pts) {
        float f;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(l, "l");
        Intrinsics.checkNotNullParameter(pts, "pts");
        String label = l.getLabel();
        if (label == null || Intrinsics.areEqual(label, "")) {
            return;
        }
        Paint limitLinePaintForLabel = setLimitLinePaintForLabel(l);
        this.mLimitTextPaint = limitLinePaintForLabel;
        float fCalcTextHeight = Utils.calcTextHeight(limitLinePaintForLabel, label);
        int iCalcTextWidth = Utils.calcTextWidth(this.mLimitTextPaint, label);
        float fConvertDpToPixel = Utils.convertDpToPixel(4.0f) + l.getXOffset();
        float lineWidth = pts[1] + l.getLineWidth() + l.getYOffset();
        float f2 = this.drawLabelMaxY;
        if (f2 != 0.0f && lineWidth > f2) {
            lineWidth = f2;
        } else {
            f2 = this.drawLabelMinY;
            if (f2 != 0.0f && lineWidth < f2) {
            }
        }
        if (l instanceof HealthLimitLine) {
            boolean z = ((HealthLimitLine) l).getLimitLabelPosition2() == HealthLimitLine.LimitLabelPosition2.LEFT;
            if (RtlTransformer.isRtl(resolveChartView())) {
                z = !z;
            }
            if (z) {
                this.mLimitTextPaint.setTextAlign(Paint.Align.LEFT);
                f = this.mLimitLineClippingRect.left + fConvertDpToPixel;
                this.limitLabelBgRect.set(f, lineWidth - fCalcTextHeight, iCalcTextWidth + f, lineWidth);
            } else {
                this.mLimitTextPaint.setTextAlign(Paint.Align.RIGHT);
                f = this.mLimitLineClippingRect.right - fConvertDpToPixel;
                this.limitLabelBgRect.set(f - iCalcTextWidth, lineWidth - fCalcTextHeight, f, lineWidth);
            }
        } else if (visualAxisDependency() == YAxis.AxisDependency.LEFT) {
            this.mLimitTextPaint.setTextAlign(Paint.Align.LEFT);
            f = this.mLimitLineClippingRect.left + fConvertDpToPixel;
            this.limitLabelBgRect.set(f, lineWidth - fCalcTextHeight, iCalcTextWidth + f, lineWidth);
        } else {
            this.mLimitTextPaint.setTextAlign(Paint.Align.RIGHT);
            f = this.mLimitLineClippingRect.right - fConvertDpToPixel;
            this.limitLabelBgRect.set(f - iCalcTextWidth, lineWidth - fCalcTextHeight, f, lineWidth);
        }
        pts[0] = lineWidth - fCalcTextHeight;
        pts[1] = lineWidth;
        this.mLimitTextPaint.setColor(l.getLineColor());
        setLimitLabelBgPadding(this.limitLabelBgRect);
        this.limitLabelBgRectRangeArray.add(Float.valueOf(this.limitLabelBgRect.left));
        this.limitLabelBgRectRangeArray.add(Float.valueOf(this.limitLabelBgRect.top));
        this.limitLabelBgRectRangeArray.add(Float.valueOf(this.limitLabelBgRect.right));
        this.limitLabelBgRectRangeArray.add(Float.valueOf(this.limitLabelBgRect.bottom));
        c.drawRoundRect(this.limitLabelBgRect, 20.0f, 20.0f, this.mLimitTextPaint);
        this.mLimitTextPaint.setColor(l.getTextColor());
        c.drawText(label, f, lineWidth, this.mLimitTextPaint);
        this.mLimitTextPaint.reset();
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer, com.github.mikephil.charting.renderer.YAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderLimitLines(@NotNull Canvas c) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(c, "c");
        f2b.o(TAG, "renderLimitLines left:" + this.mViewPortHandler.contentLeft() + " ,top:" + this.mViewPortHandler.contentTop() + " ,right:" + this.mViewPortHandler.contentRight() + " ,bottom:" + this.mViewPortHandler.contentBottom());
        this.limitLabelBgRectRangeArray.clear();
        List<LimitLine> limitLines = this.mYAxis.getLimitLines();
        if (limitLines == null || limitLines.size() <= 0) {
            return;
        }
        float[] fArr = this.mRenderLimitLinesBuffer;
        boolean z2 = false;
        fArr[0] = 0.0f;
        int i2 = 1;
        fArr[1] = 0.0f;
        Path path = this.mRenderLimitLines;
        path.reset();
        int size = limitLines.size();
        int i3 = 0;
        while (i3 < size) {
            LimitLine limitLine = limitLines.get(i3);
            if (limitLine.isEnabled()) {
                int iSave = c.save();
                int i4 = WhenMappings.$EnumSwitchMapping$0[this.limitClippingRectRange.ordinal()];
                if (i4 == i2) {
                    z = z2;
                    i = i2;
                    this.mLimitLineClippingRect.set(0.0f, 0.0f, this.mViewPortHandler.getChartWidth(), this.mViewPortHandler.getChartHeight());
                } else if (i4 != 2) {
                    this.mLimitLineClippingRect.set(this.mViewPortHandler.getContentRect());
                    z = z2;
                    i = i2;
                } else {
                    z = z2;
                    i = i2;
                    this.mLimitLineClippingRect.set(this.lineStartPosInPx, this.mViewPortHandler.contentTop(), this.lineEndPosInPx, this.mViewPortHandler.contentBottom());
                }
                this.mLimitLineClippingRect.inset(0.0f, -limitLine.getLineWidth());
                c.clipRect(this.mLimitLineClippingRect);
                this.mLimitLinePaint.setStyle(Paint.Style.STROKE);
                this.mLimitLinePaint.setColor(limitLine.getLineColor());
                this.mLimitLinePaint.setStrokeWidth(limitLine.getLineWidth());
                this.mLimitLinePaint.setPathEffect(limitLine.getDashPathEffect());
                fArr[i] = limitLine.getLimit();
                this.mTrans.pointValuesToPixel(fArr);
                if (limitLine instanceof HealthLimitLine) {
                    HealthLimitLine healthLimitLine = (HealthLimitLine) limitLine;
                    this.limitLineArray[z ? 1 : 0] = healthLimitLine.getValue();
                    this.mTrans.pointValuesToPixel(this.limitLineArray);
                    float f = this.limitLineArray[z ? 1 : 0];
                    if (f < this.mViewPortHandler.contentLeft() || f > this.mViewPortHandler.contentRight()) {
                        f2b.o(TAG, "parameter error");
                        return;
                    } else if (healthLimitLine.getLimitLabelPosition2() == HealthLimitLine.LimitLabelPosition2.LEFT) {
                        path.moveTo(this.mViewPortHandler.contentLeft(), fArr[i]);
                        path.lineTo(f, fArr[i]);
                    } else if (healthLimitLine.getLimitLabelPosition2() == HealthLimitLine.LimitLabelPosition2.RIGHT) {
                        path.moveTo(f, fArr[i]);
                        path.lineTo(this.mViewPortHandler.contentRight(), fArr[i]);
                    }
                } else {
                    path.moveTo(this.mViewPortHandler.contentLeft(), fArr[i]);
                    path.lineTo(this.mViewPortHandler.contentRight(), fArr[i]);
                }
                c.drawPath(path, this.mLimitLinePaint);
                path.reset();
                Intrinsics.checkNotNull(limitLine);
                Intrinsics.checkNotNull(fArr);
                renderLimitLabel(c, limitLine, fArr);
                c.restoreToCount(iSave);
            } else {
                z = z2;
                i = i2;
            }
            i3++;
            z2 = z;
            i2 = i;
        }
    }

    public final void setLimitClippingRectRange(@NotNull LimitClippingRectRange limitClippingRectRange) {
        Intrinsics.checkNotNullParameter(limitClippingRectRange, "limitClippingRectRange");
        this.limitClippingRectRange = limitClippingRectRange;
    }

    public final void setNoDrawFirstEndLastYLabel(boolean z) {
        this.noDrawFirstEndLastYLabel = z;
    }
}
