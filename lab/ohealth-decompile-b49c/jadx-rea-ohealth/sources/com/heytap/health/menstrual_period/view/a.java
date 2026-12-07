package com.heytap.health.menstrual_period.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.interfaces.datasets.IPieDataSet;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.renderer.BasePieChartRenderer;
import com.heytap.health.menstrual_period.view.MenstrualPieChart;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ'\u0010\u001c\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0002¢\u0006\u0004\b\u001c\u0010$¨\u0006%"}, d2 = {"Lcom/heytap/health/menstrual_period/view/a;", "Lcom/heytap/health/core/widget/charts/renderer/BasePieChartRenderer;", "Lcom/github/mikephil/charting/charts/PieChart;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/charts/PieChart;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Lcom/github/mikephil/charting/interfaces/datasets/IPieDataSet;", "dataSet", "Landroid/graphics/RectF;", "circleBox", "Lcom/github/mikephil/charting/utils/MPPointF;", TtmlNode.CENTER, "", "radius", "innerRadius", "rotationAngle", "", "drawRealDataSet", "(Lcom/github/mikephil/charting/interfaces/datasets/IPieDataSet;Landroid/graphics/RectF;Lcom/github/mikephil/charting/utils/MPPointF;FFF)V", "", "Lcom/heytap/health/menstrual_period/view/a$a;", "b", "(Lcom/github/mikephil/charting/interfaces/datasets/IPieDataSet;)Ljava/util/List;", "Landroid/graphics/Canvas;", "c", "drawValues", "(Landroid/graphics/Canvas;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "index", "typeIndex", "Lcom/heytap/health/menstrual_period/view/MenstrualPieChart$EntryType;", "(Lcom/github/mikephil/charting/interfaces/datasets/IPieDataSet;II)Lcom/heytap/health/menstrual_period/view/MenstrualPieChart$EntryType;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class a extends BasePieChartRenderer {

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u0012\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/menstrual_period/view/a$a;", "", "", "startValue", "endValue", "", "color", "<init>", "(FFI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "c", "()F", "e", "(F)V", "b", "d", "I", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.view.a$a, reason: collision with other inner class name and from toString */
    public static final /* data */ class EntryValue {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public float startValue;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public float endValue;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int color;

        public EntryValue(float f, float f2, int i) {
            this.startValue = f;
            this.endValue = f2;
            this.color = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        /* renamed from: b, reason: from getter */
        public final float getEndValue() {
            return this.endValue;
        }

        /* renamed from: c, reason: from getter */
        public final float getStartValue() {
            return this.startValue;
        }

        public final void d(float f) {
            this.endValue = f;
        }

        public final void e(float f) {
            this.startValue = f;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntryValue)) {
                return false;
            }
            EntryValue entryValue = (EntryValue) other;
            return Float.compare(this.startValue, entryValue.startValue) == 0 && Float.compare(this.endValue, entryValue.endValue) == 0 && this.color == entryValue.color;
        }

        public int hashCode() {
            return (((Float.hashCode(this.startValue) * 31) + Float.hashCode(this.endValue)) * 31) + Integer.hashCode(this.color);
        }

        @NotNull
        public String toString() {
            return "EntryValue(startValue=" + this.startValue + ", endValue=" + this.endValue + ", color=" + this.color + ")";
        }
    }

    public a(@Nullable PieChart pieChart, @Nullable ChartAnimator chartAnimator, @Nullable ViewPortHandler viewPortHandler) {
        super(pieChart, chartAnimator, viewPortHandler);
    }

    public final List<EntryValue> a(IPieDataSet dataSet) {
        List<EntryValue> listB = b(dataSet);
        int entryCount = dataSet.getEntryCount();
        for (EntryValue entryValue : listB) {
            float f = entryCount;
            float startValue = entryValue.getStartValue() / f;
            float f2 = LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
            entryValue.e(startValue * f2);
            entryValue.d((entryValue.getEndValue() / f) * f2);
        }
        return listB;
    }

    @NotNull
    public final List<EntryValue> b(@NotNull IPieDataSet dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        ArrayList arrayList = new ArrayList();
        int length = MenstrualPieChart.EntryType.values().length;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            for (int i4 = 0; i4 < dataSet.getEntryCount(); i4++) {
                MenstrualPieChart.EntryType entryTypeC = c(dataSet, i4, i3);
                if (!z && entryTypeC != MenstrualPieChart.EntryType.Normal) {
                    z = true;
                    i = i4;
                    i2 = i;
                }
                if (z) {
                    MenstrualPieChart.EntryType entryTypeC2 = c(dataSet, i, i3);
                    if (entryTypeC == MenstrualPieChart.EntryType.Normal || entryTypeC2 != entryTypeC) {
                        arrayList.add(new EntryValue(i, i2 - 1, entryTypeC2.getColor()));
                        z = false;
                    } else {
                        i2++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final MenstrualPieChart.EntryType c(IPieDataSet dataSet, int index, int typeIndex) {
        if (index >= dataSet.getEntryCount()) {
            return MenstrualPieChart.EntryType.Normal;
        }
        Object data = dataSet.getEntryForIndex(index).getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.menstrual_period.view.MenstrualPieChart.EntryData");
        List<MenstrualPieChart.EntryType> listB = ((MenstrualPieChart.EntryData) data).b();
        return typeIndex >= listB.size() ? MenstrualPieChart.EntryType.Normal : listB.get(typeIndex);
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BasePieChartRenderer
    public void drawRealDataSet(@NotNull IPieDataSet dataSet, @NotNull RectF circleBox, @NotNull MPPointF center, float radius, float innerRadius, float rotationAngle) {
        a aVar = this;
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        Intrinsics.checkNotNullParameter(circleBox, "circleBox");
        Intrinsics.checkNotNullParameter(center, "center");
        if (dataSet.getEntryCount() < 1) {
            f2b.g(BasePieChartRenderer.TAG, "entry count error");
            return;
        }
        aVar.mRenderPaint.setColor(Color.parseColor("#F5F5F5"));
        Canvas mBitmapCanvas = aVar.mBitmapCanvas;
        Intrinsics.checkNotNullExpressionValue(mBitmapCanvas, "mBitmapCanvas");
        Paint mRenderPaint = aVar.mRenderPaint;
        Intrinsics.checkNotNullExpressionValue(mRenderPaint, "mRenderPaint");
        aVar.drawRingBg(mBitmapCanvas, mRenderPaint, circleBox, radius, innerRadius);
        for (EntryValue entryValue : a(dataSet)) {
            aVar.mRenderPaint.setColor(w0h.e(entryValue.getColor()));
            Canvas mBitmapCanvas2 = aVar.mBitmapCanvas;
            Intrinsics.checkNotNullExpressionValue(mBitmapCanvas2, "mBitmapCanvas");
            Paint mRenderPaint2 = aVar.mRenderPaint;
            Intrinsics.checkNotNullExpressionValue(mRenderPaint2, "mRenderPaint");
            aVar.drawSliceAngle(mBitmapCanvas2, mRenderPaint2, false, center.x, center.y, radius, innerRadius, rotationAngle + entryValue.getStartValue(), entryValue.getEndValue() - entryValue.getStartValue(), true, true);
            aVar = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.renderer.BasePieChartRenderer, com.github.mikephil.charting.renderer.PieChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawValues(@NotNull Canvas c) {
        int i;
        int i2;
        IPieDataSet iPieDataSet;
        int i3;
        MPPointF mPPointF;
        a aVar = this;
        Intrinsics.checkNotNullParameter(c, "c");
        MPPointF centerCircleBox = aVar.mChart.getCenterCircleBox();
        float radius = aVar.mChart.getRadius();
        float rotationAngle = aVar.mChart.getRotationAngle();
        aVar.mChart.getDrawAngles();
        float[] absoluteAngles = aVar.mChart.getAbsoluteAngles();
        float phaseX = aVar.mAnimator.getPhaseX();
        float phaseY = aVar.mAnimator.getPhaseY();
        float holeRadius = (radius - ((aVar.mChart.getHoleRadius() * radius) / 100.0f)) / 2.0f;
        float holeRadius2 = aVar.mChart.getHoleRadius() / 100.0f;
        float f = (radius / 10.0f) * 3.6f;
        if (aVar.mChart.isDrawHoleEnabled()) {
            f = (radius - (holeRadius2 * radius)) / 2.0f;
            if (!aVar.mChart.isDrawSlicesUnderHoleEnabled() && aVar.mChart.isDrawRoundedSlicesEnabled()) {
                rotationAngle += (float) ((holeRadius * LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) / (radius * 6.283185307179586d));
            }
        }
        float f2 = rotationAngle;
        float f3 = radius - f;
        List<IPieDataSet> dataSets = ((PieData) aVar.mChart.getData()).getDataSets();
        boolean zIsDrawEntryLabelsEnabled = aVar.mChart.isDrawEntryLabelsEnabled();
        c.save();
        int size = dataSets.size();
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            IPieDataSet iPieDataSet2 = dataSets.get(i4);
            if (iPieDataSet2.isDrawValuesEnabled() || zIsDrawEntryLabelsEnabled) {
                int entryCount = iPieDataSet2.getEntryCount();
                aVar.getSliceSpace(iPieDataSet2);
                MPPointF mPPointF2 = MPPointF.getInstance(iPieDataSet2.getIconsOffset());
                mPPointF2.x = Utils.convertDpToPixel(mPPointF2.x);
                mPPointF2.y = Utils.convertDpToPixel(mPPointF2.y);
                int i6 = i5;
                int i7 = 0;
                while (i7 < entryCount) {
                    PieEntry entryForIndex = iPieDataSet2.getEntryForIndex(i7);
                    int i8 = i6;
                    int i9 = i4;
                    double d = (f2 + ((i6 == 0 ? 0.0f : absoluteAngles[i6 - 1] * phaseX) * phaseY)) * 0.017453292f;
                    float fCos = (float) Math.cos(d);
                    float fSin = (float) Math.sin(d);
                    if (entryForIndex.getIcon() == null || !iPieDataSet2.isDrawIconsEnabled()) {
                        i2 = i7;
                        iPieDataSet = iPieDataSet2;
                        i3 = entryCount;
                        mPPointF = mPPointF2;
                    } else {
                        Drawable icon = entryForIndex.getIcon();
                        float f4 = mPPointF2.y;
                        float f5 = ((f3 + f4) * fCos) + centerCircleBox.x;
                        float f6 = ((f3 + f4) * fSin) + centerCircleBox.y + mPPointF2.x;
                        i3 = entryCount;
                        mPPointF = mPPointF2;
                        i2 = i7;
                        iPieDataSet = iPieDataSet2;
                        Utils.drawImage(c, icon, (int) f5, (int) f6, icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                    }
                    i7 = i2 + 1;
                    iPieDataSet2 = iPieDataSet;
                    i6 = i8 + 1;
                    entryCount = i3;
                    i4 = i9;
                    mPPointF2 = mPPointF;
                }
                i = i4;
                MPPointF.recycleInstance(mPPointF2);
                i5 = i6;
            } else {
                i = i4;
            }
            i4 = i + 1;
            aVar = this;
        }
        MPPointF.recycleInstance(centerCircleBox);
        c.restore();
    }
}
