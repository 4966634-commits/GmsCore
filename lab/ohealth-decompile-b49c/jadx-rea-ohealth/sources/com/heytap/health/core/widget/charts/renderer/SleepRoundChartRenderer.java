package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.animator.WaveAnimatorHelper;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.PathUtil;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class SleepRoundChartRenderer extends HealthBarChartRenderer {
    private final String TAG;
    private Path barPath;
    private RectF barRect;
    private ArrayList<Float> posList;
    protected boolean showBarRoundBottom;
    protected boolean showBarRoundTop;
    private WaveAnimatorHelper waveAnimatorHelper;

    public SleepRoundChartRenderer(BarDataProvider barDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(barDataProvider, chartAnimator, viewPortHandler);
        this.TAG = "SleepRoundChartRenderer";
        this.barRect = new RectF();
        this.barPath = new Path();
        this.showBarRoundTop = true;
        this.showBarRoundBottom = false;
        this.posList = new ArrayList<>();
    }

    private float getBarPhaseY(int i) {
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        return waveAnimatorHelper != null ? waveAnimatorHelper.getBarPhaseY(this.mAnimator, i) : this.mAnimator.getPhaseY();
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [com.heytap.health.core.widget.charts.renderer.SleepRoundChartRenderer$1] */
    private LinearGradient getLinearGradient(float f, float f2, float f3, float f4, ArrayList<Float> arrayList, ArrayList<Integer> arrayList2) {
        Collections.reverse(arrayList);
        Collections.reverse(arrayList2);
        this.posList.clear();
        float fFloatValue = 0.0f;
        this.posList.add(Float.valueOf(0.0f));
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            if (i == arrayList.size() - 1) {
                this.posList.add(Float.valueOf(1.0f));
                break;
            }
            fFloatValue += arrayList.get(i).floatValue() / (f4 - f2);
            this.posList.add(Float.valueOf(fFloatValue));
            if (i < arrayList.size() - 1) {
                this.posList.add(Float.valueOf(fFloatValue));
            }
            i++;
        }
        float[] floatValues = new Object() { // from class: com.heytap.health.core.widget.charts.renderer.SleepRoundChartRenderer.1
            public float[] toFloatValues() {
                float[] fArr = new float[SleepRoundChartRenderer.this.posList.size()];
                Iterator it = SleepRoundChartRenderer.this.posList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    fArr[i2] = ((Float) it.next()).floatValue();
                    i2++;
                }
                return fArr;
            }
        }.toFloatValues();
        int[] iArr = new int[arrayList2.size()];
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            iArr[i2] = arrayList2.get(i2).intValue();
        }
        return new LinearGradient(f, f2, f, f4, iArr, floatValues, Shader.TileMode.CLAMP);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x026c A[EDGE_INSN: B:116:0x026c->B:83:0x026c BREAK  A[LOOP:1: B:61:0x01e2->B:82:0x0260], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0272  */
    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer, com.github.mikephil.charting.renderer.BarChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawDataSet(Canvas canvas, IBarDataSet iBarDataSet, int i) {
        int i2;
        char c;
        int i3;
        int i4;
        float f;
        BarBuffer barBuffer;
        int i5;
        int i6;
        float f2;
        int i7;
        float f3;
        BarBuffer barBuffer2;
        float f4;
        int i8;
        float f5;
        float f6;
        int i9;
        int i10 = 0;
        char c2 = 2;
        int i11 = 1;
        int i12 = 4;
        float f7 = 0.0f;
        if (this.mAnimator.getPhaseY() <= 0.0f) {
            return;
        }
        ChartAnimator chartAnimator = this.mAnimator;
        if (chartAnimator instanceof CustomChartAnimator) {
            this.waveAnimatorHelper = ((CustomChartAnimator) chartAnimator).getWaveAnimatorHelper();
        }
        Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
        this.mBarBorderPaint.setColor(iBarDataSet.getBarBorderColor());
        this.mBarBorderPaint.setStrokeWidth(Utils.convertDpToPixel(iBarDataSet.getBarBorderWidth()));
        this.mXBounds.set(this.mChart, iBarDataSet);
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        if (waveAnimatorHelper != null) {
            ChartAnimator chartAnimator2 = this.mAnimator;
            BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
            waveAnimatorHelper.setBarPhases(iBarDataSet, chartAnimator2, xBounds.min, xBounds.max);
        }
        if (this.mChart.isDrawBarShadowEnabled()) {
            drawBarShadow(canvas, iBarDataSet, transformer);
        }
        BarBuffer barBuffer3 = this.mBarBuffers[i];
        barBuffer3.setDataSet(i);
        barBuffer3.setInverted(this.mChart.isInverted(iBarDataSet.getAxisDependency()));
        barBuffer3.setBarWidth(this.mChart.getBarData().getBarWidth());
        barBuffer3.feed(iBarDataSet);
        transformer.pointValuesToPixel(barBuffer3.buffer);
        RtlTransformer.normalizeRectBuffer(barBuffer3.buffer);
        if (iBarDataSet.getColors().size() == 1) {
            this.mRenderPaint.setColor(iBarDataSet.getColor());
        }
        int iSave = canvas.save();
        if (this.showBarRoundTop || this.showBarRoundBottom) {
            int iMax = Math.max(0, (this.mXBounds.min - 1) * 4 * iBarDataSet.getStackSize());
            int iMin = Math.min(barBuffer3.buffer.length - 1, (this.mXBounds.max + 1) * 4 * iBarDataSet.getStackSize());
            boolean zIsRtl = RtlTransformer.isRtl(this.mChart);
            float[] fArr = {0.0f, 0.0f};
            transformer.pointValuesToPixel(fArr);
            float f8 = fArr[1];
            ArrayList<Integer> arrayList = new ArrayList<>();
            ArrayList<Float> arrayList2 = new ArrayList<>();
            LocalDate localDate = null;
            while (iMax <= iMin) {
                float[] fArr2 = barBuffer3.buffer;
                int i13 = iSave;
                float f9 = fArr2[iMax];
                int i14 = iMax + 2;
                float f10 = fArr2[i14];
                arrayList.clear();
                arrayList2.clear();
                if (zIsRtl) {
                    i2 = i10;
                    c = c2;
                    if (!this.mViewPortHandler.isInBoundsRight(barBuffer3.buffer[iMax])) {
                        iMax += i12;
                        iSave = i13;
                        i10 = i2;
                        c2 = c;
                    } else if (zIsRtl) {
                        if (!this.mViewPortHandler.isInBoundsRight(barBuffer3.buffer[iMax])) {
                            i3 = i13;
                            break;
                        }
                        int i15 = iMax / 16;
                        if (this.lastBarNotEnabled) {
                        }
                        f = f7;
                        barBuffer = barBuffer3;
                        i5 = i2;
                        float f11 = f8;
                        i6 = iMax;
                        f2 = f11;
                        while (true) {
                            i7 = i11;
                            f3 = f;
                            barBuffer2 = barBuffer;
                            if (i6 <= iMin) {
                            }
                            i6 += 4;
                            f = f3;
                            barBuffer = barBuffer2;
                            i11 = i7;
                            iMin = i9;
                        }
                        int i16 = iMin;
                        if (f2 >= f8) {
                        }
                        f8 = f4;
                        iSave = i8;
                        barBuffer3 = barBuffer2;
                        iMax = i6;
                        i12 = i4;
                        i10 = i2;
                        c2 = c;
                        i11 = i7;
                        iMin = i16;
                        f7 = f3;
                    } else {
                        if (!this.mViewPortHandler.isInBoundsLeft(barBuffer3.buffer[i14])) {
                            i3 = i13;
                            break;
                        }
                        int i152 = iMax / 16;
                        if (this.lastBarNotEnabled) {
                            i4 = i12;
                        } else {
                            i4 = i12;
                            if (this.mChart instanceof HealthBarChart) {
                                f = f7;
                                barBuffer = barBuffer3;
                                int iRound = Math.round(r11.getLowestVisibleX() + ((HealthBarChart) this.mChart).getBarWidth());
                                BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForIndex(i152);
                                Object data = barEntry.getData();
                                if (barEntry.getX() != iRound) {
                                    if (localDate != null && localDate.getDayOfMonth() == i11 && (data instanceof TimeStampedData) && LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) data).getTimestamp()), ZoneId.systemDefault()).toLocalDate().getMonthValue() != localDate.getMonthValue()) {
                                        i5 = i11;
                                    }
                                    float f112 = f8;
                                    i6 = iMax;
                                    f2 = f112;
                                    while (true) {
                                        i7 = i11;
                                        f3 = f;
                                        barBuffer2 = barBuffer;
                                        if (i6 <= iMin) {
                                            break;
                                        }
                                        float[] fArr3 = barBuffer2.buffer;
                                        if (fArr3[i6] != f9) {
                                            break;
                                        }
                                        int i17 = i6 + 3;
                                        float f12 = fArr3[i17];
                                        int i18 = i6 + 1;
                                        float f13 = fArr3[i18];
                                        if (f12 - f13 > f3) {
                                            arrayList2.add(Float.valueOf(f12 - f13));
                                            if (i5 == 0) {
                                                int i19 = i6 / 4;
                                                i9 = iMin;
                                                arrayList.add(Integer.valueOf(iBarDataSet.getGradientColor(i19).getStartColor()));
                                                arrayList.add(Integer.valueOf(iBarDataSet.getGradientColor(i19).getEndColor()));
                                            } else {
                                                i9 = iMin;
                                                arrayList.add(Integer.valueOf(this.lastBarNotEnabledColor));
                                                arrayList.add(Integer.valueOf(this.lastBarNotEnabledColor));
                                            }
                                        } else {
                                            i9 = iMin;
                                        }
                                        float[] fArr4 = barBuffer2.buffer;
                                        float f14 = fArr4[i17];
                                        if (f14 <= f8) {
                                            float f15 = fArr4[i18];
                                            if (f2 > f15) {
                                                f2 = f15;
                                            }
                                        } else if (fArr4[i18] >= f8 && f112 < f14) {
                                            f112 = f14;
                                        }
                                        i6 += 4;
                                        f = f3;
                                        barBuffer = barBuffer2;
                                        i11 = i7;
                                        iMin = i9;
                                    }
                                    int i162 = iMin;
                                    if (f2 >= f8) {
                                        RectF rectF = this.barRect;
                                        rectF.left = f9;
                                        rectF.top = f2;
                                        rectF.right = f10;
                                        rectF.bottom = f8;
                                        this.barPath.reset();
                                        float fWidth = (this.barRect.width() < this.barRect.height() ? this.barRect.width() : this.barRect.height()) / 2.0f;
                                        float f16 = this.radius;
                                        float f17 = (f16 <= f3 || f16 >= fWidth) ? fWidth : f16;
                                        float radius = getRadius();
                                        if (radius > f3) {
                                            Path path = this.barPath;
                                            float barPhaseY = getBarPhaseY(i152);
                                            RectF rectF2 = this.barRect;
                                            f5 = f9;
                                            f6 = f8;
                                            RectF animatedRectFByPhaseY = AnimatorUtil.getAnimatedRectFByPhaseY(barPhaseY, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
                                            float[] fArr5 = new float[8];
                                            fArr5[i2] = radius;
                                            fArr5[i7] = radius;
                                            fArr5[c] = radius;
                                            fArr5[3] = radius;
                                            fArr5[i4] = f3;
                                            fArr5[5] = f3;
                                            fArr5[6] = f3;
                                            fArr5[7] = f3;
                                            path.addRoundRect(animatedRectFByPhaseY, fArr5, Path.Direction.CW);
                                        } else {
                                            f5 = f9;
                                            f6 = f8;
                                            float barPhaseY2 = getBarPhaseY(i152);
                                            RectF rectF3 = this.barRect;
                                            RectF animatedRectFByPhaseY2 = AnimatorUtil.getAnimatedRectFByPhaseY(barPhaseY2, rectF3.left, rectF3.top, rectF3.right, rectF3.bottom);
                                            Path path2 = this.barPath;
                                            float f18 = animatedRectFByPhaseY2.left;
                                            float f19 = animatedRectFByPhaseY2.top;
                                            float f20 = animatedRectFByPhaseY2.right;
                                            float f21 = animatedRectFByPhaseY2.bottom;
                                            boolean z = this.showBarRoundTop;
                                            boolean z2 = this.showBarRoundBottom;
                                            path2.addPath(PathUtil.roundedRectPath(f18, f19, f20, f21, f17, f17, z, z, z2, z2));
                                        }
                                        i8 = i13;
                                        f4 = f6;
                                        this.mRenderPaint.setShader(getLinearGradient(f5, f2, f10, f4, arrayList2, arrayList));
                                        canvas.drawPath(this.barPath, this.mRenderPaint);
                                    } else {
                                        f4 = f8;
                                        i8 = i13;
                                    }
                                    f8 = f4;
                                    iSave = i8;
                                    barBuffer3 = barBuffer2;
                                    iMax = i6;
                                    i12 = i4;
                                    i10 = i2;
                                    c2 = c;
                                    i11 = i7;
                                    iMin = i162;
                                    f7 = f3;
                                } else if (data instanceof TimeStampedData) {
                                    localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) data).getTimestamp()), ZoneId.systemDefault()).toLocalDate();
                                }
                            }
                            i5 = i2;
                            float f1122 = f8;
                            i6 = iMax;
                            f2 = f1122;
                            while (true) {
                                i7 = i11;
                                f3 = f;
                                barBuffer2 = barBuffer;
                                if (i6 <= iMin) {
                                }
                                i6 += 4;
                                f = f3;
                                barBuffer = barBuffer2;
                                i11 = i7;
                                iMin = i9;
                            }
                            int i1622 = iMin;
                            if (f2 >= f8) {
                            }
                            f8 = f4;
                            iSave = i8;
                            barBuffer3 = barBuffer2;
                            iMax = i6;
                            i12 = i4;
                            i10 = i2;
                            c2 = c;
                            i11 = i7;
                            iMin = i1622;
                            f7 = f3;
                        }
                        f = f7;
                        barBuffer = barBuffer3;
                        i5 = i2;
                        float f11222 = f8;
                        i6 = iMax;
                        f2 = f11222;
                        while (true) {
                            i7 = i11;
                            f3 = f;
                            barBuffer2 = barBuffer;
                            if (i6 <= iMin) {
                            }
                            i6 += 4;
                            f = f3;
                            barBuffer = barBuffer2;
                            i11 = i7;
                            iMin = i9;
                        }
                        int i16222 = iMin;
                        if (f2 >= f8) {
                        }
                        f8 = f4;
                        iSave = i8;
                        barBuffer3 = barBuffer2;
                        iMax = i6;
                        i12 = i4;
                        i10 = i2;
                        c2 = c;
                        i11 = i7;
                        iMin = i16222;
                        f7 = f3;
                    }
                } else {
                    i2 = i10;
                    c = c2;
                    if (!this.mViewPortHandler.isInBoundsLeft(barBuffer3.buffer[i14])) {
                        iMax += i12;
                        iSave = i13;
                        i10 = i2;
                        c2 = c;
                    } else if (zIsRtl) {
                    }
                }
            }
            i3 = iSave;
        } else {
            i3 = iSave;
        }
        canvas.restoreToCount(i3);
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    public RectF getBarRect() {
        return this.mBarRect;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    public boolean isShowBarRoundBottom() {
        return this.showBarRoundBottom;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    public boolean isShowBarRoundTop() {
        return this.showBarRoundTop;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    public void setShowBarRoundBottom(boolean z) {
        this.showBarRoundBottom = z;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    public void setShowBarRoundTop(boolean z) {
        this.showBarRoundTop = z;
    }
}
