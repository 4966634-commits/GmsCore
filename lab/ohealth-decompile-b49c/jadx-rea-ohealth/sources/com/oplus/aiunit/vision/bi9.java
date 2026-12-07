package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.animator.WaveAnimatorHelper;
import com.heytap.health.core.widget.charts.data.HealthGradientColor;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.SingleBarColorChangeBean;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.listener.OnHighestVisibleIndexValueChangeListener;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 f2\u00020\u0001:\u0001%B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010!\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0013H\u0004¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&J'\u0010+\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u0013H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b2\u00103J'\u00106\u001a\u00020\u00152\u0006\u00105\u001a\u0002042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b6\u00107J/\u0010<\u001a\u00020\u00152\u0006\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u001fH\u0002¢\u0006\u0004\b<\u0010=R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010>R\u0016\u0010@\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010BR\u0016\u0010F\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010?R\u0016\u0010J\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010?R\u0016\u0010L\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010?R\"\u0010R\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bM\u0010E\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Y\u001a\u00020\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010TR\"\u0010d\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010T\u001a\u0004\bd\u0010V\"\u0004\be\u0010X¨\u0006g"}, d2 = {"Lcom/oplus/aiunit/vision/bi9;", "Lcom/heytap/health/core/widget/charts/renderer/BaseBarChartRenderer;", "Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Landroid/graphics/Canvas;", "c", "Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;", "dataSet", "Lcom/github/mikephil/charting/buffer/BarBuffer;", "buffer", "", "drawBar", "(Landroid/graphics/Canvas;Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;Lcom/github/mikephil/charting/buffer/BarBuffer;)V", "", "entryIndex", "", "drawLastBarNotEnabled", "(Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;I)Z", "j", "setBarPaintColor", "(Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;Lcom/github/mikephil/charting/buffer/BarBuffer;I)V", "Lcom/heytap/health/core/widget/charts/listener/OnHighestVisibleIndexValueChangeListener;", "listener", "setOnHighestVisibleIndexValueChangeListener", "(Lcom/heytap/health/core/widget/charts/listener/OnHighestVisibleIndexValueChangeListener;)V", "", "phaseY", "drawRoundBar", "(Landroid/graphics/Canvas;Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;Lcom/github/mikephil/charting/buffer/BarBuffer;IF)V", "setRoundBarColor", "(Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Canvas;Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;)V", "Landroid/graphics/Paint;", "paint", "", "rangeArea", "b", "(Landroid/graphics/Canvas;Landroid/graphics/Paint;[F)V", "index", "getBarPhaseY", "(I)F", "getValidIndex", "(Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;I)I", "findVisibleXMin", "(Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;)I", "Lcom/github/mikephil/charting/data/BarEntry;", "entry", "setCustomBarPaintColor", "(Lcom/github/mikephil/charting/data/BarEntry;Lcom/github/mikephil/charting/buffer/BarBuffer;I)Z", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "judgeHalfWidthBiggerThanHeight", "(FFFF)Z", "Lcom/heytap/health/core/widget/charts/listener/OnHighestVisibleIndexValueChangeListener;", UserInfo.SEX_FEMALE, "highestVisibleYValue", "Lcom/heytap/health/core/widget/charts/data/SingleBarColorChangeBean;", "Lcom/heytap/health/core/widget/charts/data/SingleBarColorChangeBean;", "singleBarColorChangeBean", "d", "I", "notWholeMonthBarColor", "e", "defaultBatHeightScale", "f", "minY", "g", "maxY", CmcdData.STREAMING_FORMAT_HLS, "getLastBarNotEnabledColor", "()I", "setLastBarNotEnabledColor", "(I)V", "lastBarNotEnabledColor", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "getLastBarNotEnabled", "()Z", "setLastBarNotEnabled", "(Z)V", "lastBarNotEnabled", "Ljava/time/LocalDate;", "Ljava/time/LocalDate;", "lowestLocalDate", "Lcom/heytap/health/core/widget/charts/animator/WaveAnimatorHelper;", "k", "Lcom/heytap/health/core/widget/charts/animator/WaveAnimatorHelper;", "waveAnimatorHelper", CmcdData.STREAM_TYPE_LIVE, "lastBarNotDraw", CmcdData.OBJECT_TYPE_MANIFEST, "isNeedChangeMonthBar", "setNeedChangeMonthBar", "n", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class bi9 extends BaseBarChartRenderer {
    public static final int o = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public OnHighestVisibleIndexValueChangeListener listener;

    /* renamed from: b, reason: from kotlin metadata */
    public float highestVisibleYValue;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public SingleBarColorChangeBean singleBarColorChangeBean;

    /* renamed from: d, reason: from kotlin metadata */
    public int notWholeMonthBarColor;

    /* renamed from: e, reason: from kotlin metadata */
    public float defaultBatHeightScale;

    /* renamed from: f, reason: from kotlin metadata */
    public float minY;

    /* renamed from: g, reason: from kotlin metadata */
    public float maxY;

    /* renamed from: h, reason: from kotlin metadata */
    public int lastBarNotEnabledColor;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean lastBarNotEnabled;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public LocalDate lowestLocalDate;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public WaveAnimatorHelper waveAnimatorHelper;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean lastBarNotDraw;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isNeedChangeMonthBar;

    public bi9(@Nullable BarDataProvider barDataProvider, @Nullable ChartAnimator chartAnimator, @Nullable ViewPortHandler viewPortHandler) {
        super(barDataProvider, chartAnimator, viewPortHandler);
        this.highestVisibleYValue = -1.0f;
        this.notWholeMonthBarColor = -7829368;
    }

    public final void a(Canvas c, IBarDataSet dataSet) {
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{75, 50, 25});
        float[] fArr = {0.0f, ((Number) listListOf.get(0)).intValue(), 0.0f, ((Number) listListOf.get(1)).intValue(), 0.0f, ((Number) listListOf.get(2)).intValue()};
        this.mChart.getTransformer(dataSet.getAxisDependency()).pointValuesToPixel(fArr);
        Paint paint = new Paint();
        paint.setColor(w0h.d().getColor(com.heytap.health.hrv.R$color.health_hrv_chart_background));
        paint.setStyle(Paint.Style.FILL);
        if (c == null) {
            return;
        }
        b(c, paint, new float[]{this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), fArr[1]});
        b(c, paint, new float[]{this.mViewPortHandler.contentLeft(), fArr[1], this.mViewPortHandler.contentRight(), fArr[3]});
        b(c, paint, new float[]{this.mViewPortHandler.contentLeft(), fArr[3], this.mViewPortHandler.contentRight(), fArr[5]});
        b(c, paint, new float[]{this.mViewPortHandler.contentLeft(), fArr[5], this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom()});
    }

    public final void b(Canvas c, Paint paint, float[] rangeArea) {
        c.save();
        c.clipRect(rangeArea[0], rangeArea[1], rangeArea[2], rangeArea[3]);
        c.drawRoundRect(new RectF(rangeArea[0], rangeArea[1], rangeArea[2], rangeArea[3] - 3), 12.0f, 12.0f, paint);
        c.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    public void drawBar(@NotNull Canvas c, @NotNull IBarDataSet dataSet, @NotNull BarBuffer buffer) {
        int i;
        float f;
        float[] fArr;
        IBarDataSet dataSet2 = dataSet;
        int i2 = 4;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(dataSet2, "dataSet");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ChartAnimator chartAnimator = this.mAnimator;
        if (chartAnimator instanceof CustomChartAnimator) {
            Intrinsics.checkNotNull(chartAnimator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
            this.waveAnimatorHelper = ((CustomChartAnimator) chartAnimator).getWaveAnimatorHelper();
        }
        this.mXBounds.min = findVisibleXMin(dataSet2);
        int validIndex = getValidIndex(dataSet2, this.mXBounds.min);
        int validIndex2 = getValidIndex(dataSet2, this.mXBounds.max);
        boolean z = dataSet2.getBarBorderWidth() > 0.0f;
        Transformer transformer = this.mChart.getTransformer(dataSet2.getAxisDependency());
        float f2 = this.maxY * this.defaultBatHeightScale;
        float[] fArr2 = {0.0f, f2};
        transformer.pointValuesToPixel(fArr2);
        this.lowestLocalDate = null;
        float validIndex3 = getValidIndex(dataSet2, Math.round(AnimatorUtil.INSTANCE.getAnimatedBottom(this.mAnimator.getPhaseX(), validIndex, validIndex2)));
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        if (waveAnimatorHelper != null) {
            Intrinsics.checkNotNull(waveAnimatorHelper);
            ChartAnimator chartAnimator2 = this.mAnimator;
            f = 0.0f;
            BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
            i = 2;
            waveAnimatorHelper.setBarPhases(dataSet2, chartAnimator2, xBounds.min, xBounds.max);
        } else {
            i = 2;
            f = 0.0f;
        }
        a(c, dataSet);
        float f3 = -1.0f;
        if (dataSet2.getEntryCount() > 0) {
            int i3 = validIndex * 4;
            while (i3 <= i2 * validIndex3) {
                int i4 = i3 + 2;
                if (!this.mViewPortHandler.isInBoundsLeft(buffer.buffer[i4])) {
                    i3 += i2;
                } else {
                    if (!this.mViewPortHandler.isInBoundsRight(buffer.buffer[i3])) {
                        break;
                    }
                    float[] fArr3 = buffer.buffer;
                    float f4 = fArr3[i3];
                    int i5 = i3 + 1;
                    float f5 = fArr3[i5];
                    int i6 = i2;
                    float[] fArr4 = new float[i];
                    fArr4[0] = f4;
                    fArr4[1] = f5;
                    transformer.pixelsToValue(fArr4);
                    float f6 = fArr4[1];
                    if (f6 > f3) {
                        f3 = f6;
                    }
                    int i7 = i3 / 4;
                    if (this.lastBarNotDraw) {
                        int highestVisibleX = (int) this.mChart.getHighestVisibleX();
                        fArr = fArr4;
                        if (((BarEntry) dataSet2.getEntryForIndex(i7)).getX() == highestVisibleX && highestVisibleX % 24 == 0) {
                            f2b.b("skip draw last bar for 24:" + highestVisibleX);
                            i3 += 4;
                        }
                        i2 = i6;
                        i = 2;
                    } else {
                        fArr = fArr4;
                    }
                    if (!drawLastBarNotEnabled(dataSet2, i7)) {
                        setBarPaintColor(dataSet2, buffer, i3);
                    }
                    if (fArr[1] > this.minY || f2 <= f) {
                        if (this.barStyle == BaseBarChartRenderer.BarStyle.ROUND) {
                            drawRoundBar(c, dataSet2, buffer, i3, getBarPhaseY(i7));
                        } else {
                            AnimatorUtil.Companion companion = AnimatorUtil.INSTANCE;
                            float phaseY = this.mAnimator.getPhaseY();
                            float[] fArr5 = buffer.buffer;
                            c.drawRect(companion.getAnimatedRectFByPhaseY(phaseY, fArr5[i3], fArr5[i5], fArr5[i4], fArr5[i3 + 3]), this.mRenderPaint);
                        }
                        if (z) {
                            AnimatorUtil.Companion companion2 = AnimatorUtil.INSTANCE;
                            float phaseY2 = this.mAnimator.getPhaseY();
                            float[] fArr6 = buffer.buffer;
                            c.drawRect(companion2.getAnimatedRectFByPhaseY(phaseY2, fArr6[i3], fArr6[i5], fArr6[i4], fArr6[i3 + 3]), this.mBarBorderPaint);
                        }
                    } else {
                        AnimatorUtil.Companion companion3 = AnimatorUtil.INSTANCE;
                        float phaseY3 = this.mAnimator.getPhaseY();
                        float[] fArr7 = buffer.buffer;
                        c.drawRect(companion3.getAnimatedRectFByPhaseY(phaseY3, fArr7[i3], fArr2[1], fArr7[i4], fArr7[i3 + 3]), this.mRenderPaint);
                    }
                    i3 += 4;
                    dataSet2 = dataSet;
                    i2 = i6;
                    i = 2;
                }
            }
        }
        OnHighestVisibleIndexValueChangeListener onHighestVisibleIndexValueChangeListener = this.listener;
        if (onHighestVisibleIndexValueChangeListener != null && this.highestVisibleYValue != f3) {
            Intrinsics.checkNotNull(onHighestVisibleIndexValueChangeListener);
            onHighestVisibleIndexValueChangeListener.onHighestVisibleIndexValueChange(-1, f3);
        }
        this.highestVisibleYValue = f3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean drawLastBarNotEnabled(@NotNull IBarDataSet dataSet, int entryIndex) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        if (!this.lastBarNotEnabled) {
            return false;
        }
        BarDataProvider barDataProvider = this.mChart;
        if (!(barDataProvider instanceof HealthBarChart)) {
            return false;
        }
        float lowestVisibleX = barDataProvider.getLowestVisibleX();
        Intrinsics.checkNotNull(this.mChart, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthBarChart");
        int iRound = Math.round(lowestVisibleX + ((HealthBarChart) r1).getBarWidth());
        BarEntry barEntry = (BarEntry) dataSet.getEntryForIndex(entryIndex);
        Object data = barEntry.getData();
        if (barEntry.getX() == iRound) {
            if (!(data instanceof TimeStampedData)) {
                return false;
            }
            this.lowestLocalDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) data).getTimestamp()), ZoneId.systemDefault()).toLocalDate();
            return false;
        }
        LocalDate localDate = this.lowestLocalDate;
        if (localDate == null) {
            return false;
        }
        Intrinsics.checkNotNull(localDate);
        if (localDate.getDayOfMonth() != 1 || !(data instanceof TimeStampedData)) {
            return false;
        }
        int monthValue = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) data).getTimestamp()), ZoneId.systemDefault()).toLocalDate().getMonthValue();
        LocalDate localDate2 = this.lowestLocalDate;
        Intrinsics.checkNotNull(localDate2);
        if (monthValue == localDate2.getMonthValue()) {
            return false;
        }
        this.mRenderPaint.setColor(this.lastBarNotEnabledColor);
        this.mRenderPaint.setShader(null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0074  */
    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawRoundBar(@NotNull Canvas c, @NotNull IBarDataSet dataSet, @NotNull BarBuffer buffer, int j, float phaseY) {
        float f;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.roundPath.reset();
        float fAbs = this.radius;
        boolean z = this.showBarRoundTop;
        if (z && !this.showBarRoundBottom) {
            f = 0.0f;
        } else if (z || !this.showBarRoundBottom) {
            f = fAbs;
        } else {
            f = fAbs;
            fAbs = 0.0f;
        }
        if (this.forceRadiusHalfBarWidth) {
            float[] fArr = buffer.buffer;
            int i = j + 2;
            int i2 = j + 3;
            if (judgeHalfWidthBiggerThanHeight(fArr[j], fArr[j + 1], fArr[i], fArr[i2])) {
                float[] fArr2 = buffer.buffer;
                float fAbs2 = (float) (Math.abs(fArr2[i] - fArr2[j]) / 2);
                Path path = this.roundPath;
                float[] fArr3 = buffer.buffer;
                path.addCircle((fArr3[i] + fArr3[j]) / 2, fArr3[i2], fAbs2, Path.Direction.CW);
            } else {
                if (this.forceRadiusHalfBarWidth) {
                    if (this.showBarRoundTop) {
                        float[] fArr4 = buffer.buffer;
                        fAbs = (float) (Math.abs(fArr4[j + 2] - fArr4[j]) / 2);
                    } else {
                        fAbs = 0.0f;
                    }
                    f = this.showBarRoundBottom ? fAbs : 0.0f;
                }
                Path path2 = this.roundPath;
                AnimatorUtil.Companion companion = AnimatorUtil.INSTANCE;
                float[] fArr5 = buffer.buffer;
                path2.addRoundRect(companion.getAnimatedRectFByPhaseY(phaseY, fArr5[j], fArr5[j + 1], fArr5[j + 2], fArr5[j + 3]), new float[]{fAbs, fAbs, fAbs, fAbs, f, f, f, f}, Path.Direction.CW);
            }
        }
        if (this.isNeedChangeMonthBar) {
            setRoundBarColor(dataSet, j);
        }
        c.drawPath(this.roundPath, this.mRenderPaint);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.github.mikephil.charting.data.Entry, java.lang.Object] */
    public final int findVisibleXMin(IBarDataSet dataSet) {
        int i = this.mXBounds.min;
        int entryCount = dataSet.getEntryCount();
        int i2 = this.mXBounds.max;
        if (i <= i2) {
            for (int i3 = i; i3 < entryCount; i3++) {
                ?? entryForIndex = dataSet.getEntryForIndex(i3);
                Intrinsics.checkNotNullExpressionValue(entryForIndex, "getEntryForIndex(...)");
                if (entryForIndex.getX() >= this.mChart.getLowestVisibleX()) {
                    return i3;
                }
                if (i3 == i2) {
                    break;
                }
            }
        }
        return i;
    }

    public final float getBarPhaseY(int index) {
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        if (waveAnimatorHelper == null) {
            return this.mAnimator.getPhaseY();
        }
        Intrinsics.checkNotNull(waveAnimatorHelper);
        return waveAnimatorHelper.getBarPhaseY(this.mAnimator, index);
    }

    public final int getValidIndex(IBarDataSet dataSet, int index) {
        return (int) Math.min(dataSet.getEntryCount() - 1, Math.max(AudioStats.AUDIO_AMPLITUDE_NONE, index));
    }

    public final boolean judgeHalfWidthBiggerThanHeight(float left, float top, float right, float bottom) {
        return top != bottom && Math.abs((double) (right - left)) > Math.abs((double) (bottom - top)) * ((double) 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    public void setBarPaintColor(@NotNull IBarDataSet dataSet, @NotNull BarBuffer buffer, int j) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        boolean z = dataSet.getColors().size() == 1;
        if (z) {
            this.mRenderPaint.setColor(dataSet.getColor());
        } else {
            this.mRenderPaint.setColor(dataSet.getColor(j / 4));
        }
        int i = j / 4;
        if (i < dataSet.getEntryCount()) {
            BarEntry barEntry = (BarEntry) dataSet.getEntryForIndex(i);
            if (barEntry instanceof HealthSingleBarEntry) {
                HealthSingleBarEntry healthSingleBarEntry = (HealthSingleBarEntry) barEntry;
                if (healthSingleBarEntry.getColor() != 0) {
                    this.mRenderPaint.setColor(healthSingleBarEntry.getColor());
                } else if (z) {
                    this.mRenderPaint.setColor(dataSet.getColor());
                } else {
                    this.mRenderPaint.setColor(dataSet.getColor(i));
                }
                if (setCustomBarPaintColor(barEntry, buffer, j)) {
                    return;
                }
                if (healthSingleBarEntry.getGradientColor() == null) {
                    this.mRenderPaint.setShader(null);
                    return;
                }
                Paint paint = this.mRenderPaint;
                float[] fArr = buffer.buffer;
                float f = fArr[j];
                paint.setShader(new LinearGradient(f, fArr[j + 3], f, fArr[j + 1], healthSingleBarEntry.getGradientColor().getStartColor(), healthSingleBarEntry.getGradientColor().getEndColor(), Shader.TileMode.MIRROR));
            }
        }
    }

    public final boolean setCustomBarPaintColor(BarEntry entry, BarBuffer buffer, int j) {
        HealthGradientColor gradientColor;
        SingleBarColorChangeBean singleBarColorChangeBean = this.singleBarColorChangeBean;
        if (singleBarColorChangeBean == null) {
            return false;
        }
        Intrinsics.checkNotNull(singleBarColorChangeBean);
        if (!singleBarColorChangeBean.isEnable()) {
            return false;
        }
        SingleBarColorChangeBean singleBarColorChangeBean2 = this.singleBarColorChangeBean;
        Intrinsics.checkNotNull(singleBarColorChangeBean2);
        if (singleBarColorChangeBean2.getColor() != 0) {
            Paint paint = this.mRenderPaint;
            float y = entry.getY();
            SingleBarColorChangeBean singleBarColorChangeBean3 = this.singleBarColorChangeBean;
            Intrinsics.checkNotNull(singleBarColorChangeBean3);
            float targetY = singleBarColorChangeBean3.getTargetY();
            SingleBarColorChangeBean singleBarColorChangeBean4 = this.singleBarColorChangeBean;
            Intrinsics.checkNotNull(singleBarColorChangeBean4);
            paint.setColor(y >= targetY ? singleBarColorChangeBean4.getStandardsColor() : singleBarColorChangeBean4.getColor());
            Unit unit = Unit.INSTANCE;
        } else {
            SingleBarColorChangeBean singleBarColorChangeBean5 = this.singleBarColorChangeBean;
            Intrinsics.checkNotNull(singleBarColorChangeBean5);
            if (singleBarColorChangeBean5.getGradientColor() != null) {
                Paint paint2 = this.mRenderPaint;
                float[] fArr = buffer.buffer;
                float f = fArr[j];
                float f2 = fArr[j + 3];
                float f3 = fArr[j + 1];
                float y2 = entry.getY();
                SingleBarColorChangeBean singleBarColorChangeBean6 = this.singleBarColorChangeBean;
                Intrinsics.checkNotNull(singleBarColorChangeBean6);
                if (y2 >= singleBarColorChangeBean6.getTargetY()) {
                    SingleBarColorChangeBean singleBarColorChangeBean7 = this.singleBarColorChangeBean;
                    Intrinsics.checkNotNull(singleBarColorChangeBean7);
                    gradientColor = singleBarColorChangeBean7.getStandardsGradientColor();
                } else {
                    SingleBarColorChangeBean singleBarColorChangeBean8 = this.singleBarColorChangeBean;
                    Intrinsics.checkNotNull(singleBarColorChangeBean8);
                    gradientColor = singleBarColorChangeBean8.getGradientColor();
                }
                int startColor = gradientColor.getStartColor();
                float y3 = entry.getY();
                SingleBarColorChangeBean singleBarColorChangeBean9 = this.singleBarColorChangeBean;
                Intrinsics.checkNotNull(singleBarColorChangeBean9);
                float targetY2 = singleBarColorChangeBean9.getTargetY();
                SingleBarColorChangeBean singleBarColorChangeBean10 = this.singleBarColorChangeBean;
                Intrinsics.checkNotNull(singleBarColorChangeBean10);
                paint2.setShader(new LinearGradient(f, f2, f, f3, startColor, (y3 >= targetY2 ? singleBarColorChangeBean10.getStandardsGradientColor() : singleBarColorChangeBean10.getGradientColor()).getEndColor(), Shader.TileMode.MIRROR));
            } else {
                this.mRenderPaint.setShader(null);
            }
        }
        return true;
    }

    public final void setOnHighestVisibleIndexValueChangeListener(@Nullable OnHighestVisibleIndexValueChangeListener listener) {
        this.listener = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setRoundBarColor(@NotNull IBarDataSet dataSet, int j) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        BarDataProvider barDataProvider = this.mChart;
        if (barDataProvider instanceof HealthTimeXBarChart) {
            Intrinsics.checkNotNull(barDataProvider, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthTimeXBarChart");
            LocalDateTime lowestVisiableDate = ((HealthTimeXBarChart) barDataProvider).getLowestVisiableDate();
            int i = j / 4;
            if (((BarEntry) dataSet.getEntryForIndex(i)).getData() instanceof TimeStampedData) {
                Object data = ((BarEntry) dataSet.getEntryForIndex(i)).getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) data).getTimestamp()), ZoneId.systemDefault()).toLocalDate();
                if (lowestVisiableDate.getDayOfMonth() != 1 || localDate.getMonthValue() == lowestVisiableDate.getMonthValue()) {
                    return;
                }
                this.mRenderPaint.setColor(this.notWholeMonthBarColor);
            }
        }
    }
}
