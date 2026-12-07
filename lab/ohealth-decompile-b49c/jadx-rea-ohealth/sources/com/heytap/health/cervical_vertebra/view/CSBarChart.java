package com.heytap.health.cervical_vertebra.view;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.cervical_vertebra.R$color;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.SleepRoundChartRenderer;
import com.heytap.health.core.widget.charts.utils.UIExtensionKt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.x45;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001@B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\f2\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0013¢\u0006\u0004\b\u001d\u0010\u0017J%\u0010\u001d\u001a\u00020\f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00132\u0006\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001fJ\u001d\u0010 \u001a\u00020\f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0013¢\u0006\u0004\b \u0010\u0017J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010\u0012J\u001f\u0010%\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000fH\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010.\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010)R\u0014\u00101\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u00100R*\u0010:\u001a\u0002022\u0006\u00103\u001a\u0002028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0014\u0010<\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010)R\u001e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/heytap/health/cervical_vertebra/view/CSBarChart;", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", DBTableConstants.BreathRateTable.CONFIG, "()V", "", "maxValue", "c", "(F)V", "", "Lcom/github/mikephil/charting/data/BarEntry;", "data", "setCSEntryData", "(Ljava/util/List;)V", "Landroidx/lifecycle/MutableLiveData;", "", "getObservableChartData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", "setChartData", "xValueIsTime", "(Ljava/util/List;Z)V", "setChartOriData", "radius", "setRadius", "minXRange", "maxXRange", "setVisibleXRange", "(FF)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "MINUTE", "j", "HOUR", "k", "DAY", CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_FEMALE, "MAX_Y", "Lcom/heytap/health/cervical_vertebra/view/CSBarChart$Style;", "value", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/cervical_vertebra/view/CSBarChart$Style;", "getMStyle", "()Lcom/heytap/health/cervical_vertebra/view/CSBarChart$Style;", "setMStyle", "(Lcom/heytap/health/cervical_vertebra/view/CSBarChart$Style;)V", "mStyle", "n", "intervalTime", "o", "Landroidx/lifecycle/MutableLiveData;", "mObservableChartData", "Style", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CSBarChart extends HealthTimeXBarChart {

    /* renamed from: i, reason: from kotlin metadata */
    public final long MINUTE;

    /* renamed from: j, reason: from kotlin metadata */
    public final long HOUR;

    /* renamed from: k, reason: from kotlin metadata */
    public final long DAY;

    /* renamed from: l, reason: from kotlin metadata */
    public final float MAX_Y;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public Style mStyle;

    /* renamed from: n, reason: from kotlin metadata */
    public final long intervalTime;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public MutableLiveData<Boolean> mObservableChartData;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/cervical_vertebra/view/CSBarChart$Style;", "", "<init>", "(Ljava/lang/String;I)V", "DAY", "WEEK", "MONTH", "YEAR", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        public static final Style DAY = new Style("DAY", 0);
        public static final Style WEEK = new Style("WEEK", 1);
        public static final Style MONTH = new Style("MONTH", 2);
        public static final Style YEAR = new Style("YEAR", 3);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{DAY, WEEK, MONTH, YEAR};
        }

        static {
            Style[] styleArr$values = $values();
            $VALUES = styleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr$values);
        }

        private Style(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CSBarChart(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void c(float maxValue) {
        float[] fArr;
        if (this.mStyle == Style.DAY) {
            long j = this.MINUTE;
            if (maxValue <= 20 * j) {
                fArr = new float[]{0.0f, j * 10.0f, j * 20.0f};
            } else {
                fArr = (maxValue > ((float) j) * 40.0f || ((float) j) * 20.0f > maxValue) ? new float[]{0.0f, j * 30.0f, j * 60.0f} : new float[]{0.0f, j * 20.0f, j * 40.0f};
            }
        } else {
            long j2 = this.HOUR;
            if (maxValue <= j2) {
                fArr = new float[]{0.0f, j2 * 0.5f, j2 * 1.0f};
            } else {
                float f = j2 * 1.0f;
                if (maxValue > j2 * 2.0f || f > maxValue) {
                    float f2 = j2 * 2.0f;
                    if (maxValue > j2 * 3.0f || f2 > maxValue) {
                        float f3 = j2 * 3.0f;
                        if (maxValue > j2 * 4.0f || f3 > maxValue) {
                            float f4 = j2 * 4.0f;
                            if (maxValue > j2 * 8.0f || f4 > maxValue) {
                                float f5 = j2 * 8.0f;
                                if (maxValue > j2 * 12.0f || f5 > maxValue) {
                                    float f6 = j2 * 12.0f;
                                    if (maxValue > j2 * 18.0f || f6 > maxValue) {
                                        float f7 = j2 * 18.0f;
                                        if (maxValue > j2 * 24.0f || f7 > maxValue) {
                                            float f8 = j2 * 24.0f;
                                            if (maxValue > j2 * 48.0f || f8 > maxValue) {
                                                float f9 = j2 * 48.0f;
                                                if (maxValue > j2 * 96.0f || f9 > maxValue) {
                                                    float f10 = j2 * 96.0f;
                                                    if (maxValue > j2 * 192.0f || f10 > maxValue) {
                                                        fArr = (maxValue > ((float) j2) * 384.0f || ((float) j2) * 192.0f > maxValue) ? new float[]{0.0f, j2 * 384.0f, j2 * 768.0f} : new float[]{0.0f, j2 * 192.0f, j2 * 384.0f};
                                                    } else {
                                                        fArr = new float[]{0.0f, j2 * 96.0f, j2 * 192.0f};
                                                    }
                                                } else {
                                                    fArr = new float[]{0.0f, j2 * 48.0f, j2 * 96.0f};
                                                }
                                            } else {
                                                fArr = new float[]{0.0f, j2 * 24.0f, j2 * 48.0f};
                                            }
                                        } else {
                                            fArr = new float[]{0.0f, j2 * 12.0f, j2 * 24.0f};
                                        }
                                    } else {
                                        fArr = new float[]{0.0f, j2 * 9.0f, j2 * 18.0f};
                                    }
                                } else {
                                    fArr = new float[]{0.0f, j2 * 6.0f, j2 * 12.0f};
                                }
                            } else {
                                fArr = new float[]{0.0f, j2 * 4.0f, j2 * 8.0f};
                            }
                        } else {
                            fArr = new float[]{0.0f, j2 * 2.0f, j2 * 4.0f};
                        }
                    } else {
                        fArr = new float[]{0.0f, j2 * 1.5f, j2 * 3.0f};
                    }
                } else {
                    fArr = new float[]{0.0f, j2 * 1.0f, j2 * 2.0f};
                }
            }
        }
        setYAxisValues(fArr, false);
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXBarChart, com.heytap.health.core.widget.charts.HealthBarChart
    public void config() {
        super.config();
        this.mRenderer = new SleepRoundChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        setExtraTopOffset(55.0f);
        YAxis axisRight = getAxisRight();
        axisRight.setDrawAxisLine(false);
        axisRight.setDrawZeroLine(false);
        axisRight.setAxisMinimum(0.0f);
        axisRight.setLabelCount(6);
        axisRight.setGranularity(2.0f);
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        Intrinsics.checkNotNull(yAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer");
        ((HealthYAxisRenderer) yAxisRenderer).setDrawZeroGridLine(true);
        axisRight.setGridDashedLine(new DashPathEffect(new float[]{UIExtensionKt.getPx(3.67f), UIExtensionKt.getPx(3.67f)}, 0.0f));
    }

    @NotNull
    public final Style getMStyle() {
        return this.mStyle;
    }

    @Nullable
    public final MutableLiveData<Boolean> getObservableChartData() {
        if (this.mObservableChartData == null) {
            this.mObservableChartData = new MutableLiveData<>();
        }
        return this.mObservableChartData;
    }

    public final void setCSEntryData(@Nullable List<? extends BarEntry> data) {
        if (data == null) {
            clear();
            return;
        }
        BarDataSet barDataSet = new BarDataSet(new ArrayList(data), "CS Bar Chart");
        barDataSet.setDrawIcons(false);
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        int i = R$color.health_cs_weight_good;
        arrayList.add(new GradientColor(ContextCompat.getColor(context, i), ContextCompat.getColor(getContext(), i)));
        Context context2 = getContext();
        int i2 = R$color.health_cs_weight_light;
        arrayList.add(new GradientColor(ContextCompat.getColor(context2, i2), ContextCompat.getColor(getContext(), i2)));
        Context context3 = getContext();
        int i3 = R$color.health_cs_weight_severe;
        arrayList.add(new GradientColor(ContextCompat.getColor(context3, i3), ContextCompat.getColor(getContext(), i3)));
        barDataSet.setGradientColors(arrayList);
        barDataSet.setDrawValues(false);
        barDataSet.setHighLightAlpha(0);
        barDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(barDataSet);
        BarData barData = new BarData(arrayList2);
        barData.setBarWidth(((HealthBarChart) this).barWidth);
        setData(barData);
        invalidate();
    }

    public final void setChartData(@Nullable List<CSData> data) {
        setChartData(data, true);
    }

    public final void setChartOriData(@Nullable List<CSData> data) {
        if (data == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(data.size());
        int size = data.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new BarEntry(x45.d(r5.getDate()).getHour(), new float[]{(r5.getGoodSeconds() * 1000.0f) / this.HOUR, (r5.getMildSeconds() * 1000.0f) / this.HOUR, (r5.getHeavySeconds() * 1000.0f) / this.HOUR}, data.get(i)));
        }
        setCSEntryData(arrayList);
    }

    public final void setMStyle(@NotNull Style value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mStyle = value;
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void setRadius(float radius) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BaseBarChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer");
            ((BaseBarChartRenderer) dataRenderer).setRadius(Utils.convertDpToPixel(radius));
        }
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart, com.github.mikephil.charting.charts.BarLineChartBase
    public void setVisibleXRange(float minXRange, float maxXRange) {
        f2b.o("CSBARCHART", "setVisibleXRange minXRange:" + minXRange + ",maxRange:" + maxXRange);
        String string = Arrays.toString(new Throwable().getStackTrace());
        StringBuilder sb = new StringBuilder();
        sb.append("getCaller:");
        sb.append(string);
        f2b.o("CSBARCHART", sb.toString());
        super.setVisibleXRange(minXRange, maxXRange);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CSBarChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setChartData(@Nullable List<CSData> data, boolean xValueIsTime) {
        if (data == null) {
            clear();
            return;
        }
        ArrayList arrayList = new ArrayList(data.size());
        int size = data.size();
        int iMax = 0;
        for (int i = 0; i < size; i++) {
            CSData cSData = data.get(i);
            iMax = Math.max(iMax, (cSData.getGoodSeconds() * 1000) + (cSData.getMildSeconds() * 1000) + (cSData.getHeavySeconds() * 1000));
            arrayList.add(new BarEntry(xValueIsTime ? (float) (this.xAxisTimeUnit.timeStampToUnitDouble(cSData.getDate()) - this.xStart) : i, new float[]{cSData.getGoodSeconds() * 1000.0f, cSData.getMildSeconds() * 1000.0f, cSData.getHeavySeconds() * 1000.0f}, cSData));
        }
        c(iMax);
        setCSEntryData(arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBarChart(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.MINUTE = 60000L;
        long j = 60 * 60000;
        this.HOUR = j;
        this.DAY = 24 * j;
        this.MAX_Y = 10.0f;
        this.mStyle = Style.WEEK;
        this.intervalTime = 10800000L;
    }
}
