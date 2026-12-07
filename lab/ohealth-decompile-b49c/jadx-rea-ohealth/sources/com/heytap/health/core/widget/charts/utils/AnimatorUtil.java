package com.heytap.health.core.widget.charts.utils;

import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.R$integer;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/core/widget/charts/utils/AnimatorUtil;", "", "<init>", "()V", "Companion", "ChartType", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AnimatorUtil {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "AnimatorUtil";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/core/widget/charts/utils/AnimatorUtil$ChartType;", "", "<init>", "(Ljava/lang/String;I)V", "DAY", "WEEK", "MONTH", "YEAR", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ChartType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ChartType[] $VALUES;
        public static final ChartType DAY = new ChartType("DAY", 0);
        public static final ChartType WEEK = new ChartType("WEEK", 1);
        public static final ChartType MONTH = new ChartType("MONTH", 2);
        public static final ChartType YEAR = new ChartType("YEAR", 3);

        private static final /* synthetic */ ChartType[] $values() {
            return new ChartType[]{DAY, WEEK, MONTH, YEAR};
        }

        static {
            ChartType[] chartTypeArr$values = $values();
            $VALUES = chartTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(chartTypeArr$values);
        }

        private ChartType(String str, int i) {
        }

        @NotNull
        public static EnumEntries<ChartType> getEntries() {
            return $ENTRIES;
        }

        public static ChartType valueOf(String str) {
            return (ChartType) Enum.valueOf(ChartType.class, str);
        }

        public static ChartType[] values() {
            return (ChartType[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0007J0\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0007J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0007J0\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0007J8\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0007J \u0010\u0014\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0007J \u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0007J \u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0007J\b\u0010\u001a\u001a\u00020\u001bH\u0007J\b\u0010\u001c\u001a\u00020\u001dH\u0007J\b\u0010\u001e\u001a\u00020\u001dH\u0007J\u0018\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0007J3\u0010$\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010'\u001a\u0004\u0018\u00010(H\u0007¢\u0006\u0002\u0010)J;\u0010$\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\u0006\u0010*\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010'\u001a\u0004\u0018\u00010(H\u0007¢\u0006\u0002\u0010+J.\u0010,\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020(2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dH\u0002J\u001e\u00102\u001a\u00020(2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u00103\u001a\u00020\u001dH\u0002J)\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u00106R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/heytap/health/core/widget/charts/utils/AnimatorUtil$Companion;", "", "<init>", "()V", "TAG", "", "getAnimatedRectFByPhaseY", "Landroid/graphics/RectF;", TypedValues.CycleType.S_WAVE_PHASE, "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "getAnimatedMidRectFByPhaseY", "rectF", "getAnimatedRectFByPhaseX", "getAnimatedRectFByPhaseXY", "phaseX", "phaseY", "getAnimatedTop", "getAnimatedBottom", "getAnimatedTopByHeight", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "getCommonEasingFunc", "Lcom/github/mikephil/charting/animation/Easing$EasingFunction;", "getCommonInterpolator", "Landroid/animation/TimeInterpolator;", "getDetailAnimateDur", "", "getHomeCardAnimateDur", "getChartLabelCount", "chart", "Lcom/github/mikephil/charting/interfaces/dataprovider/BarLineScatterCandleBubbleDataProvider;", "chartType", "Lcom/heytap/health/core/widget/charts/utils/AnimatorUtil$ChartType;", "getVisibleEntryCount", "fromX", "toX", "filterInvalidValue", "", "(Lcom/github/mikephil/charting/interfaces/dataprovider/BarLineScatterCandleBubbleDataProvider;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;)I", "dataSetIndex", "(Lcom/github/mikephil/charting/interfaces/dataprovider/BarLineScatterCandleBubbleDataProvider;ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;)I", "getValidCount", "dataSet", "Lcom/github/mikephil/charting/interfaces/datasets/IDataSet;", "Lcom/github/mikephil/charting/data/Entry;", "min", "max", "isValidEntry", "index", "adjustLabelCount", "visibleCount", "(ILjava/lang/Float;Ljava/lang/Float;)I", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ChartType.values().length];
                try {
                    iArr[ChartType.DAY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ChartType.WEEK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ChartType.MONTH.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ChartType.YEAR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int adjustLabelCount(int visibleCount, Float fromX, Float toX) {
            if (visibleCount == 0 && fromX != null && toX != null) {
                visibleCount = (int) Math.abs(toX.floatValue() - fromX.floatValue());
            }
            if (visibleCount <= 0) {
                return 24;
            }
            return visibleCount;
        }

        private final int getValidCount(boolean filterInvalidValue, IDataSet<Entry> dataSet, int min, int max) {
            if (!filterInvalidValue) {
                return (max - min) + 1;
            }
            int i = 0;
            if (min <= max) {
                while (true) {
                    if (isValidEntry(dataSet, min)) {
                        i++;
                    }
                    if (min == max) {
                        break;
                    }
                    min++;
                }
            }
            return RangesKt.coerceAtLeast(i + 1, 1);
        }

        private final boolean isValidEntry(IDataSet<Entry> dataSet, int index) {
            return index >= 0 && index < dataSet.getEntryCount() && dataSet.getEntryForIndex(index).getY() > 0.0f;
        }

        @JvmStatic
        public final float getAnimatedBottom(float phase, float top, float bottom) {
            float fCoerceAtLeast = RangesKt.coerceAtLeast(top, bottom);
            float fCoerceAtMost = RangesKt.coerceAtMost(top, bottom);
            return fCoerceAtMost + ((fCoerceAtLeast - fCoerceAtMost) * phase);
        }

        @JvmStatic
        @NotNull
        public final RectF getAnimatedMidRectFByPhaseY(float phase, float left, float top, float right, float bottom) {
            if (phase >= 1.0f) {
                return new RectF(left, top, right, bottom);
            }
            float f = (bottom + top) / 2;
            return new RectF(left, ((top - f) * phase) + f, right, f + ((bottom - f) * phase));
        }

        @JvmStatic
        @NotNull
        public final RectF getAnimatedRectFByPhaseX(float phase, float left, float top, float right, float bottom) {
            return phase >= 1.0f ? new RectF(left, top, right, bottom) : new RectF(left, top, ((right - left) * phase) + left, bottom);
        }

        @JvmStatic
        @NotNull
        public final RectF getAnimatedRectFByPhaseXY(float phaseX, float phaseY, float left, float top, float right, float bottom) {
            float fAbs = Math.abs(left - right);
            float fAbs2 = Math.abs(bottom - top);
            float fCoerceAtMost = RangesKt.coerceAtMost(left, right);
            float fCoerceAtLeast = RangesKt.coerceAtLeast(top, bottom);
            return new RectF(fCoerceAtMost, fCoerceAtLeast - (phaseY * fAbs2), (fAbs * phaseX) + fCoerceAtMost, fCoerceAtLeast);
        }

        @JvmStatic
        @NotNull
        public final RectF getAnimatedRectFByPhaseY(float phase, float left, float top, float right, float bottom) {
            return phase >= 1.0f ? new RectF(left, top, right, bottom) : new RectF(left, bottom - (phase * (bottom - top)), right, bottom);
        }

        @JvmStatic
        public final float getAnimatedTop(float phase, float top, float bottom) {
            float fCoerceAtLeast = RangesKt.coerceAtLeast(top, bottom);
            return fCoerceAtLeast - ((fCoerceAtLeast - RangesKt.coerceAtMost(top, bottom)) * phase);
        }

        @JvmStatic
        public final float getAnimatedTopByHeight(float phase, float height, float bottom) {
            return bottom - (height * phase);
        }

        @JvmStatic
        public final int getChartLabelCount(@NotNull BarLineScatterCandleBubbleDataProvider chart, @NotNull ChartType chartType) {
            Intrinsics.checkNotNullParameter(chart, "chart");
            Intrinsics.checkNotNullParameter(chartType, "chartType");
            int i = WhenMappings.$EnumSwitchMapping$0[chartType.ordinal()];
            if (i == 1) {
                return getVisibleEntryCount(chart, Float.valueOf(chart.getXChartMin()), Float.valueOf(chart.getXChartMax()), Boolean.TRUE);
            }
            if (i == 2) {
                return 7;
            }
            if (i == 3) {
                return 30;
            }
            if (i == 4) {
                return 12;
            }
            throw new NoWhenBranchMatchedException();
        }

        @JvmStatic
        @NotNull
        public final Easing.EasingFunction getCommonEasingFunc() {
            final PathInterpolator pathInterpolator = new PathInterpolator(0.2f, 0.0f, 0.2f, 1.0f);
            return new Easing.EasingFunction() { // from class: com.oplus.aiunit.vision.cf0
                @Override // com.github.mikephil.charting.animation.Easing.EasingFunction, android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    return pathInterpolator.getInterpolation(f);
                }
            };
        }

        @JvmStatic
        @NotNull
        public final TimeInterpolator getCommonInterpolator() {
            Path path = new Path();
            path.moveTo(0.0f, 0.0f);
            path.cubicTo(0.2f, 0.0f, 0.2f, 1.0f, 1.0f, 1.0f);
            Interpolator interpolatorCreate = PathInterpolatorCompat.create(path);
            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
            return interpolatorCreate;
        }

        @JvmStatic
        public final int getDetailAnimateDur() {
            return jf8.a().getResources().getInteger(R$integer.lib_base_detail_animate_common_time);
        }

        @JvmStatic
        public final int getHomeCardAnimateDur() {
            return jf8.a().getResources().getInteger(R$integer.lib_base_home_card_animate_common_time);
        }

        @JvmStatic
        public final int getVisibleEntryCount(@NotNull BarLineScatterCandleBubbleDataProvider chart, @Nullable Float fromX, @Nullable Float toX, @Nullable Boolean filterInvalidValue) {
            Intrinsics.checkNotNullParameter(chart, "chart");
            return getVisibleEntryCount(chart, 0, fromX, toX, filterInvalidValue);
        }

        private Companion() {
        }

        @JvmStatic
        public final int getVisibleEntryCount(@NotNull BarLineScatterCandleBubbleDataProvider chart, int dataSetIndex, @Nullable Float fromX, @Nullable Float toX, @Nullable Boolean filterInvalidValue) {
            Intrinsics.checkNotNullParameter(chart, "chart");
            if (fromX == null || toX == null || chart.getData() == null) {
                return adjustLabelCount(MathKt.roundToInt(chart.getHighestVisibleX() - chart.getLowestVisibleX()), fromX, toX);
            }
            IBarLineScatterCandleBubbleDataSet iBarLineScatterCandleBubbleDataSet = (IBarLineScatterCandleBubbleDataSet) chart.getData().getDataSetByIndex(dataSetIndex);
            if (iBarLineScatterCandleBubbleDataSet == null) {
                return MathKt.roundToInt(chart.getHighestVisibleX() - chart.getLowestVisibleX());
            }
            Object entryForXValue = iBarLineScatterCandleBubbleDataSet.getEntryForXValue(fromX.floatValue(), Float.NaN, DataSet.Rounding.DOWN);
            Object entryForXValue2 = iBarLineScatterCandleBubbleDataSet.getEntryForXValue(toX.floatValue(), Float.NaN, DataSet.Rounding.UP);
            f2b.o(AnimatorUtil.TAG, "getVisibleEntryCount fromX:" + fromX + ", toX:" + toX + ", entryFrom:" + entryForXValue + ", entryTo:" + entryForXValue2);
            if (entryForXValue == null || entryForXValue2 == null) {
                return adjustLabelCount(MathKt.roundToInt(chart.getHighestVisibleX() - chart.getLowestVisibleX()), fromX, toX);
            }
            return getValidCount(filterInvalidValue != null ? filterInvalidValue.booleanValue() : true, iBarLineScatterCandleBubbleDataSet, MathKt.roundToInt(iBarLineScatterCandleBubbleDataSet.getEntryIndex(entryForXValue)), MathKt.roundToInt(iBarLineScatterCandleBubbleDataSet.getEntryIndex(entryForXValue2)));
        }

        @JvmStatic
        @NotNull
        public final RectF getAnimatedMidRectFByPhaseY(float phase, @NotNull RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "rectF");
            if (phase >= 1.0f) {
                return rectF;
            }
            float f = rectF.top;
            float f2 = rectF.bottom;
            float f3 = (f2 + f) / 2;
            rectF.top = ((f - f3) * phase) + f3;
            rectF.bottom = f3 + ((f2 - f3) * phase);
            return rectF;
        }
    }

    @JvmStatic
    public static final float getAnimatedBottom(float f, float f2, float f3) {
        return INSTANCE.getAnimatedBottom(f, f2, f3);
    }

    @JvmStatic
    @NotNull
    public static final RectF getAnimatedMidRectFByPhaseY(float f, float f2, float f3, float f4, float f5) {
        return INSTANCE.getAnimatedMidRectFByPhaseY(f, f2, f3, f4, f5);
    }

    @JvmStatic
    @NotNull
    public static final RectF getAnimatedRectFByPhaseX(float f, float f2, float f3, float f4, float f5) {
        return INSTANCE.getAnimatedRectFByPhaseX(f, f2, f3, f4, f5);
    }

    @JvmStatic
    @NotNull
    public static final RectF getAnimatedRectFByPhaseXY(float f, float f2, float f3, float f4, float f5, float f6) {
        return INSTANCE.getAnimatedRectFByPhaseXY(f, f2, f3, f4, f5, f6);
    }

    @JvmStatic
    @NotNull
    public static final RectF getAnimatedRectFByPhaseY(float f, float f2, float f3, float f4, float f5) {
        return INSTANCE.getAnimatedRectFByPhaseY(f, f2, f3, f4, f5);
    }

    @JvmStatic
    public static final float getAnimatedTop(float f, float f2, float f3) {
        return INSTANCE.getAnimatedTop(f, f2, f3);
    }

    @JvmStatic
    public static final float getAnimatedTopByHeight(float f, float f2, float f3) {
        return INSTANCE.getAnimatedTopByHeight(f, f2, f3);
    }

    @JvmStatic
    public static final int getChartLabelCount(@NotNull BarLineScatterCandleBubbleDataProvider barLineScatterCandleBubbleDataProvider, @NotNull ChartType chartType) {
        return INSTANCE.getChartLabelCount(barLineScatterCandleBubbleDataProvider, chartType);
    }

    @JvmStatic
    @NotNull
    public static final Easing.EasingFunction getCommonEasingFunc() {
        return INSTANCE.getCommonEasingFunc();
    }

    @JvmStatic
    @NotNull
    public static final TimeInterpolator getCommonInterpolator() {
        return INSTANCE.getCommonInterpolator();
    }

    @JvmStatic
    public static final int getDetailAnimateDur() {
        return INSTANCE.getDetailAnimateDur();
    }

    @JvmStatic
    public static final int getHomeCardAnimateDur() {
        return INSTANCE.getHomeCardAnimateDur();
    }

    @JvmStatic
    public static final int getVisibleEntryCount(@NotNull BarLineScatterCandleBubbleDataProvider barLineScatterCandleBubbleDataProvider, int i, @Nullable Float f, @Nullable Float f2, @Nullable Boolean bool) {
        return INSTANCE.getVisibleEntryCount(barLineScatterCandleBubbleDataProvider, i, f, f2, bool);
    }

    @JvmStatic
    @NotNull
    public static final RectF getAnimatedMidRectFByPhaseY(float f, @NotNull RectF rectF) {
        return INSTANCE.getAnimatedMidRectFByPhaseY(f, rectF);
    }

    @JvmStatic
    public static final int getVisibleEntryCount(@NotNull BarLineScatterCandleBubbleDataProvider barLineScatterCandleBubbleDataProvider, @Nullable Float f, @Nullable Float f2, @Nullable Boolean bool) {
        return INSTANCE.getVisibleEntryCount(barLineScatterCandleBubbleDataProvider, f, f2, bool);
    }
}
