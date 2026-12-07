package com.heytap.health.core.widget.charts.customChart;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import androidx.annotation.Keep;
import androidx.core.view.ViewCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.lib_chart.R$color;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 <2\u00020\u0001:\u0002<=B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0014J\u000e\u0010(\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010)\u001a\u00020\rH\u0002J\b\u0010*\u001a\u00020\rH\u0002J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0\u00192\u0006\u0010,\u001a\u00020\rH\u0002J\u0010\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rH\u0002J\u0010\u0010/\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u00100\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u001e\u00101\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\u0019H\u0002J\u001e\u00103\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\u0019H\u0002J\u0006\u00107\u001a\u00020%J\u000e\u00108\u001a\u00020%2\u0006\u00104\u001a\u00020\rJ\u0006\u00109\u001a\u00020\rJ\u0010\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\rH\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart;", "Landroid/view/View;", "context", "Landroid/content/Context;", "horizonData", "Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart$HorizonData;", "<init>", "(Landroid/content/Context;Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart$HorizonData;)V", "getHorizonData", "()Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart$HorizonData;", "setHorizonData", "(Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart$HorizonData;)V", "barSpacePercent", "", "rightTextMaxWidth", "getRightTextMaxWidth", "()F", "setRightTextMaxWidth", "(F)V", "spaceByRightText", "", "spaceByStartText", "spaceByTopText", "barMaxWidth", "barWidthList", "", "barHeight", "getBarHeight", "setBarHeight", "paint", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "topTextSize", "rightTextSize", "barMinWidth", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "refreshData", "countTextMaxWidth", "calMaxTextWidth", "getBarWidthList", "maxBarWidth", "countTextHeight", "textSize", "drawTopText", "drawBarText", "drawBar", "barWidth", "drawRightText", "phaseX", "phaseAnimator", "Landroid/animation/ObjectAnimator;", "animateX", "setPhaseX", "getPhaseX", "dp", "dpValue", "Companion", "HorizonData", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nWeekHorizonChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekHorizonChart.kt\ncom/heytap/health/core/widget/charts/customChart/WeekHorizonChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,258:1\n1563#2:259\n1634#2,2:260\n1636#2:263\n1563#2:264\n1634#2,3:265\n1878#2,3:268\n1878#2,3:271\n1878#2,3:274\n1878#2,3:277\n1#3:262\n*S KotlinDebug\n*F\n+ 1 WeekHorizonChart.kt\ncom/heytap/health/core/widget/charts/customChart/WeekHorizonChart\n*L\n102#1:259\n102#1:260,2\n102#1:263\n121#1:264\n121#1:265,3\n134#1:268,3\n150#1:271,3\n163#1:274,3\n185#1:277,3\n*E\n"})
/* loaded from: classes10.dex */
public final class WeekHorizonChart extends View {

    @NotNull
    public static final String TAG = "StepDetailHorizonChart";
    private float barHeight;
    private float barMaxWidth;
    private final float barMinWidth;
    private final float barSpacePercent;

    @NotNull
    private List<Float> barWidthList;

    @Nullable
    private HorizonData horizonData;

    @NotNull
    private final Paint paint;

    @Nullable
    private ObjectAnimator phaseAnimator;
    private float phaseX;
    private float rightTextMaxWidth;
    private final float rightTextSize;
    private final int spaceByRightText;
    private final int spaceByStartText;
    private final int spaceByTopText;
    private final float topTextSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekHorizonChart(@NotNull Context context, @Nullable HorizonData horizonData) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.horizonData = horizonData;
        this.barSpacePercent = 0.625f;
        this.spaceByRightText = dp(6.0f);
        this.spaceByStartText = dp(0.0f);
        this.spaceByTopText = dp(4.0f);
        this.barWidthList = CollectionsKt.emptyList();
        Paint paint = new Paint();
        this.paint = paint;
        this.topTextSize = 12.0f;
        this.rightTextSize = 14.0f;
        this.barMinWidth = 12.0f;
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.phaseX = 1.0f;
    }

    private final float calMaxTextWidth() {
        List<Float> barValue;
        String strH;
        HorizonData horizonData = this.horizonData;
        if (horizonData == null || (barValue = horizonData.getBarValue()) == null) {
            return 0.0f;
        }
        List<Float> list = barValue;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            HorizonData horizonData2 = this.horizonData;
            Intrinsics.checkNotNull(horizonData2);
            if (horizonData2.getBarValueFormat() != null) {
                strH = horizonData2.getBarValueFormat().invoke(Float.valueOf(fFloatValue));
            } else {
                HorizonData horizonData3 = this.horizonData;
                Intrinsics.checkNotNull(horizonData3);
                strH = horizonData3.getBarValueInteger() ? c3d.h((int) fFloatValue) : d3d.b(fFloatValue, 2);
            }
            arrayList.add(Float.valueOf(this.paint.measureText(strH)));
        }
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) arrayList);
        if (fMaxOrNull != null) {
            return fMaxOrNull.floatValue();
        }
        return 0.0f;
    }

    private final float countTextHeight(float textSize) {
        this.paint.setTextSize(dp(textSize));
        return this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top;
    }

    private final float countTextMaxWidth() {
        this.paint.setTextSize(dp(this.rightTextSize));
        this.paint.setStyle(Paint.Style.FILL);
        return calMaxTextWidth() + this.spaceByRightText;
    }

    private final int dp(float dpValue) {
        return oth.a(getContext(), dpValue);
    }

    private final void drawBar(Canvas canvas, List<Float> barWidth) {
        this.paint.setStyle(Paint.Style.FILL);
        float fCountTextHeight = countTextHeight(this.topTextSize);
        int i = 0;
        for (Object obj : barWidth) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float fFloatValue = ((Number) obj).floatValue();
            Paint paint = this.paint;
            HorizonData horizonData = this.horizonData;
            Intrinsics.checkNotNull(horizonData);
            paint.setColor(horizonData.getBarColor().get(i).intValue());
            float f = this.barHeight;
            float f2 = f + (this.barSpacePercent * f) + fCountTextHeight;
            int i3 = this.spaceByTopText;
            float f3 = (i * (f2 + i3)) + fCountTextHeight + i3;
            canvas.drawRoundRect(AnimatorUtil.INSTANCE.getAnimatedRectFByPhaseX(this.phaseX, getPaddingLeft(), f3, getPaddingLeft() + fFloatValue, f3 + this.barHeight), dp(2.0f), dp(2.0f), this.paint);
            i = i2;
        }
    }

    private final void drawBarText(Canvas canvas) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setTextAlign(Paint.Align.LEFT);
        this.paint.setTextSize(dp(10.0f));
        HorizonData horizonData = this.horizonData;
        Intrinsics.checkNotNull(horizonData);
        int i = 0;
        for (Object obj : horizonData.getBarText()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Paint paint = this.paint;
            HorizonData horizonData2 = this.horizonData;
            Intrinsics.checkNotNull(horizonData2);
            paint.setColor(horizonData2.getBarTextColor().get(i).intValue());
            float f = this.barHeight;
            float f2 = i * (f + (this.barSpacePercent * f));
            float f3 = this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top;
            canvas.drawText((String) obj, getPaddingLeft() + this.spaceByStartText, ((f2 + ((this.barHeight - f3) / 2)) + f3) - this.paint.getFontMetrics().descent, this.paint);
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void drawRightText(Canvas canvas, List<Float> barWidth) {
        String strH;
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setTextAlign(Paint.Align.LEFT);
        this.paint.setTextSize(dp(this.rightTextSize));
        float fCountTextHeight = countTextHeight(this.topTextSize);
        HorizonData horizonData = this.horizonData;
        Intrinsics.checkNotNull(horizonData);
        int i = 0;
        for (Object obj : horizonData.getBarValue()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float fFloatValue = ((Number) obj).floatValue();
            float f = this.barHeight;
            float f2 = f + (this.barSpacePercent * f) + fCountTextHeight;
            int i3 = this.spaceByTopText;
            float f3 = (i * (f2 + i3)) + fCountTextHeight + i3;
            float f4 = this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top;
            float f5 = ((f3 + ((this.barHeight - f4) / 2)) + f4) - this.paint.getFontMetrics().descent;
            Paint paint = this.paint;
            HorizonData horizonData2 = this.horizonData;
            Intrinsics.checkNotNull(horizonData2);
            Integer num = (Integer) CollectionsKt.getOrNull(horizonData2.getRightTextColor(), i);
            paint.setColor(num != null ? num.intValue() : ViewCompat.MEASURED_STATE_MASK);
            HorizonData horizonData3 = this.horizonData;
            if (horizonData3 == null) {
                strH = "";
            } else {
                if (horizonData3.getBarValueFormat() != null) {
                    strH = horizonData3.getBarValueFormat().invoke(Float.valueOf(fFloatValue));
                } else {
                    HorizonData horizonData4 = this.horizonData;
                    Intrinsics.checkNotNull(horizonData4);
                    strH = horizonData4.getBarValueInteger() ? c3d.h((int) fFloatValue) : d3d.b(fFloatValue, 2);
                }
                if (strH == null) {
                }
            }
            canvas.drawText(strH, (barWidth.get(i).floatValue() * this.phaseX) + this.spaceByRightText + getPaddingLeft(), f5, this.paint);
            i = i2;
        }
    }

    private final void drawTopText(Canvas canvas) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setTextAlign(Paint.Align.LEFT);
        this.paint.setTextSize(dp(this.topTextSize));
        float fCountTextHeight = countTextHeight(this.topTextSize);
        HorizonData horizonData = this.horizonData;
        Intrinsics.checkNotNull(horizonData);
        int i = 0;
        for (Object obj : horizonData.getBarText()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            this.paint.setColor(getContext().getColor(R$color.lib_core_color_8C000000));
            float f = this.barHeight;
            float f2 = i * (f + (this.barSpacePercent * f) + fCountTextHeight + this.spaceByTopText);
            float f3 = this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top;
            canvas.drawText((String) obj, getPaddingLeft() + this.spaceByStartText, ((f2 + ((this.barHeight - f3) / 2)) + f3) - this.paint.getFontMetrics().descent, this.paint);
            i = i2;
        }
    }

    private final List<Float> getBarWidthList(float maxBarWidth) {
        HorizonData horizonData = this.horizonData;
        Intrinsics.checkNotNull(horizonData);
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) horizonData.getBarValue());
        float fFloatValue = fMaxOrNull != null ? fMaxOrNull.floatValue() : 0.0f;
        if (fFloatValue <= 0.0f) {
            fFloatValue = 1.0f;
        }
        HorizonData horizonData2 = this.horizonData;
        Intrinsics.checkNotNull(horizonData2);
        List<Float> barValue = horizonData2.getBarValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(barValue, 10));
        Iterator<T> it = barValue.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(RangesKt.coerceAtLeast((((Number) it.next()).floatValue() / fFloatValue) * maxBarWidth, dp(this.barMinWidth))));
        }
        return arrayList;
    }

    public final void animateX() {
        ObjectAnimator objectAnimator = this.phaseAnimator;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.phaseAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseX", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(466L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.heytap.health.core.widget.charts.customChart.WeekHorizonChart$animateX$animator$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.this$0.phaseAnimator == animation) {
                    this.this$0.phaseX = 1.0f;
                    this.this$0.invalidate();
                }
            }
        });
        this.phaseAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    public final float getBarHeight() {
        return this.barHeight;
    }

    @Nullable
    public final HorizonData getHorizonData() {
        return this.horizonData;
    }

    @NotNull
    public final Paint getPaint() {
        return this.paint;
    }

    public final float getPhaseX() {
        return this.phaseX;
    }

    public final float getRightTextMaxWidth() {
        return this.rightTextMaxWidth;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.horizonData != null && canvas.getWidth() > 0 && canvas.getHeight() > 0) {
            float f = 2;
            this.barHeight = ((canvas.getHeight() - (countTextHeight(this.topTextSize) * f)) - (this.spaceByTopText * 2)) / (f + this.barSpacePercent);
            this.rightTextMaxWidth = countTextMaxWidth();
            float width = ((canvas.getWidth() - this.rightTextMaxWidth) - getPaddingLeft()) - getPaddingRight();
            this.barMaxWidth = width;
            this.barWidthList = getBarWidthList(width);
            drawTopText(canvas);
            drawBar(canvas, this.barWidthList);
            drawRightText(canvas, this.barWidthList);
        }
    }

    public final void refreshData(@NotNull HorizonData horizonData) {
        Intrinsics.checkNotNullParameter(horizonData, "horizonData");
        f2b.o(TAG, "refreshData:" + horizonData);
        this.horizonData = horizonData;
        this.phaseX = 1.0f;
        requestLayout();
        post(new Runnable() { // from class: com.oplus.aiunit.vision.egp
            @Override // java.lang.Runnable
            public final void run() {
                this.i.invalidate();
            }
        });
    }

    public final void setBarHeight(float f) {
        this.barHeight = f;
    }

    public final void setHorizonData(@Nullable HorizonData horizonData) {
        this.horizonData = horizonData;
    }

    public final void setPhaseX(float phaseX) {
        this.phaseX = phaseX;
        invalidate();
    }

    public final void setRightTextMaxWidth(float f) {
        this.rightTextMaxWidth = f;
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u001b\u001a\u00020\bH\u0016J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J\u0017\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u000eHÆ\u0003J{\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart$HorizonData;", "", "barValue", "", "", "barColor", "", "barText", "", "barTextColor", "rightTextColor", "barValueInteger", "", "barValueFormat", "Lkotlin/Function1;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLkotlin/jvm/functions/Function1;)V", "getBarValue", "()Ljava/util/List;", "getBarColor", "getBarText", "getBarTextColor", "getRightTextColor", "getBarValueInteger", "()Z", "getBarValueFormat", "()Lkotlin/jvm/functions/Function1;", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HorizonData {

        @NotNull
        private final List<Integer> barColor;

        @NotNull
        private final List<String> barText;

        @NotNull
        private final List<Integer> barTextColor;

        @NotNull
        private final List<Float> barValue;

        @Nullable
        private final Function1<Float, String> barValueFormat;
        private final boolean barValueInteger;

        @NotNull
        private final List<Integer> rightTextColor;

        /* JADX WARN: Multi-variable type inference failed */
        public HorizonData(@NotNull List<Float> barValue, @NotNull List<Integer> barColor, @NotNull List<String> barText, @NotNull List<Integer> barTextColor, @NotNull List<Integer> rightTextColor, boolean z, @Nullable Function1<? super Float, String> function1) {
            Intrinsics.checkNotNullParameter(barValue, "barValue");
            Intrinsics.checkNotNullParameter(barColor, "barColor");
            Intrinsics.checkNotNullParameter(barText, "barText");
            Intrinsics.checkNotNullParameter(barTextColor, "barTextColor");
            Intrinsics.checkNotNullParameter(rightTextColor, "rightTextColor");
            this.barValue = barValue;
            this.barColor = barColor;
            this.barText = barText;
            this.barTextColor = barTextColor;
            this.rightTextColor = rightTextColor;
            this.barValueInteger = z;
            this.barValueFormat = function1;
        }

        public static /* synthetic */ HorizonData copy$default(HorizonData horizonData, List list, List list2, List list3, List list4, List list5, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                list = horizonData.barValue;
            }
            if ((i & 2) != 0) {
                list2 = horizonData.barColor;
            }
            if ((i & 4) != 0) {
                list3 = horizonData.barText;
            }
            if ((i & 8) != 0) {
                list4 = horizonData.barTextColor;
            }
            if ((i & 16) != 0) {
                list5 = horizonData.rightTextColor;
            }
            if ((i & 32) != 0) {
                z = horizonData.barValueInteger;
            }
            if ((i & 64) != 0) {
                function1 = horizonData.barValueFormat;
            }
            boolean z2 = z;
            Function1 function12 = function1;
            List list6 = list5;
            List list7 = list3;
            return horizonData.copy(list, list2, list7, list4, list6, z2, function12);
        }

        @NotNull
        public final List<Float> component1() {
            return this.barValue;
        }

        @NotNull
        public final List<Integer> component2() {
            return this.barColor;
        }

        @NotNull
        public final List<String> component3() {
            return this.barText;
        }

        @NotNull
        public final List<Integer> component4() {
            return this.barTextColor;
        }

        @NotNull
        public final List<Integer> component5() {
            return this.rightTextColor;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getBarValueInteger() {
            return this.barValueInteger;
        }

        @Nullable
        public final Function1<Float, String> component7() {
            return this.barValueFormat;
        }

        @NotNull
        public final HorizonData copy(@NotNull List<Float> barValue, @NotNull List<Integer> barColor, @NotNull List<String> barText, @NotNull List<Integer> barTextColor, @NotNull List<Integer> rightTextColor, boolean barValueInteger, @Nullable Function1<? super Float, String> barValueFormat) {
            Intrinsics.checkNotNullParameter(barValue, "barValue");
            Intrinsics.checkNotNullParameter(barColor, "barColor");
            Intrinsics.checkNotNullParameter(barText, "barText");
            Intrinsics.checkNotNullParameter(barTextColor, "barTextColor");
            Intrinsics.checkNotNullParameter(rightTextColor, "rightTextColor");
            return new HorizonData(barValue, barColor, barText, barTextColor, rightTextColor, barValueInteger, barValueFormat);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HorizonData)) {
                return false;
            }
            HorizonData horizonData = (HorizonData) other;
            return Intrinsics.areEqual(this.barValue, horizonData.barValue) && Intrinsics.areEqual(this.barColor, horizonData.barColor) && Intrinsics.areEqual(this.barText, horizonData.barText) && Intrinsics.areEqual(this.barTextColor, horizonData.barTextColor) && Intrinsics.areEqual(this.rightTextColor, horizonData.rightTextColor) && this.barValueInteger == horizonData.barValueInteger && Intrinsics.areEqual(this.barValueFormat, horizonData.barValueFormat);
        }

        @NotNull
        public final List<Integer> getBarColor() {
            return this.barColor;
        }

        @NotNull
        public final List<String> getBarText() {
            return this.barText;
        }

        @NotNull
        public final List<Integer> getBarTextColor() {
            return this.barTextColor;
        }

        @NotNull
        public final List<Float> getBarValue() {
            return this.barValue;
        }

        @Nullable
        public final Function1<Float, String> getBarValueFormat() {
            return this.barValueFormat;
        }

        public final boolean getBarValueInteger() {
            return this.barValueInteger;
        }

        @NotNull
        public final List<Integer> getRightTextColor() {
            return this.rightTextColor;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.barValue.hashCode() * 31) + this.barColor.hashCode()) * 31) + this.barText.hashCode()) * 31) + this.barTextColor.hashCode()) * 31) + this.rightTextColor.hashCode()) * 31) + Boolean.hashCode(this.barValueInteger)) * 31;
            Function1<Float, String> function1 = this.barValueFormat;
            return iHashCode + (function1 == null ? 0 : function1.hashCode());
        }

        @NotNull
        public String toString() {
            return "HorizonData:" + this.barValue + Consistents.SPLIT_DOS + this.barText;
        }

        public /* synthetic */ HorizonData(List list, List list2, List list3, List list4, List list5, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, list2, list3, list4, (i & 16) != 0 ? CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), Integer.valueOf(ViewCompat.MEASURED_STATE_MASK)}) : list5, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : function1);
        }
    }

    public /* synthetic */ WeekHorizonChart(Context context, HorizonData horizonData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : horizonData);
    }
}
