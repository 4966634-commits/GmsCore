package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.heytap.health.health.insight.Bar;
import com.heytap.health.health.insight.ColorfulBar;
import com.heytap.health.health.insight.ColorfulChartBean;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.HorizonChartBean;
import com.heytap.health.health.insight.SignsChart;
import com.heytap.health.health.insight.Zone;
import com.heytap.health.insight.constant.Constant$ChartDataType;
import com.heytap.health.insight.net.Axis;
import com.heytap.health.insight.net.AxisValue;
import com.heytap.health.insight.net.Data;
import com.heytap.health.insight.net.Entry;
import com.heytap.health.insight.net.SignsChartBean;
import com.heytap.health.insight.net.SignsChartType;
import com.heytap.health.insight.net.StackValues;
import com.heytap.health.insight.net.Value;
import com.heytap.health.insight.newChart.InsightChartHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\fR\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/igi;", "", "<init>", "()V", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "", "j", "(Lcom/heytap/health/health/insight/DevSignsData;)Z", "", "chart", "e", "(Ljava/lang/String;)Z", "Lcom/heytap/health/insight/net/SignsChartBean;", "signsChartBean", "f", "(Lcom/heytap/health/insight/net/SignsChartBean;)Z", "d", "Lcom/heytap/health/insight/net/AxisValue;", "axis", "g", "(Lcom/heytap/health/insight/net/AxisValue;)Z", "b", "c", "Lcom/heytap/health/insight/newChart/InsightChartHelper;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/insight/newChart/InsightChartHelper;", "insightChartHelper", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSignsChartChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignsChartChecker.kt\ncom/heytap/health/insight/net/dataChecker/SignsChartChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1869#2:180\n1869#2,2:181\n1870#2:183\n*S KotlinDebug\n*F\n+ 1 SignsChartChecker.kt\ncom/heytap/health/insight/net/dataChecker/SignsChartChecker\n*L\n93#1:180\n98#1:181,2\n93#1:183\n*E\n"})
/* loaded from: classes10.dex */
public final class igi {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy insightChartHelper = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hgi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return igi.i();
        }
    });

    public static final InsightChartHelper i() {
        return new InsightChartHelper();
    }

    public final boolean b(String chart) {
        try {
            HorizonChartBean horizonChartBean = (HorizonChartBean) new Gson().fromJson(chart, HorizonChartBean.class);
            List<Bar> bars = horizonChartBean.getBars();
            if (bars != null && !bars.isEmpty()) {
                List<Bar> bars2 = horizonChartBean.getBars();
                Intrinsics.checkNotNull(bars2);
                if (bars2.size() >= 2) {
                    return true;
                }
                List<Bar> bars3 = horizonChartBean.getBars();
                Intrinsics.checkNotNull(bars3);
                f2b.g("InsightSignsChartChecker", "checkBarChart barSize error:" + bars3.size());
                return false;
            }
            f2b.g("InsightSignsChartChecker", "checkBarChart bars:" + horizonChartBean.getBars());
            return false;
        } catch (Exception e) {
            f2b.g("InsightSignsChartChecker", "checkBarChart error:" + e.getMessage());
            return false;
        }
    }

    public final boolean c(String chart) {
        try {
            ColorfulChartBean colorfulChartBean = (ColorfulChartBean) new Gson().fromJson(chart, ColorfulChartBean.class);
            List<ColorfulBar> bars = colorfulChartBean.getBars();
            if (bars != null && !bars.isEmpty()) {
                List<ColorfulBar> bars2 = colorfulChartBean.getBars();
                Intrinsics.checkNotNull(bars2);
                if (bars2.size() < 2) {
                    List<ColorfulBar> bars3 = colorfulChartBean.getBars();
                    Intrinsics.checkNotNull(bars3);
                    f2b.g("InsightSignsChartChecker", "checkColorfulBarChart barSize error:" + bars3.size());
                    return false;
                }
                List<ColorfulBar> bars4 = colorfulChartBean.getBars();
                Intrinsics.checkNotNull(bars4);
                for (ColorfulBar colorfulBar : bars4) {
                    List<Zone> zones = colorfulBar.getZones();
                    if (zones == null || zones.isEmpty()) {
                        f2b.g("InsightSignsChartChecker", "checkColorfulBarChart zone:" + colorfulBar);
                        return false;
                    }
                }
                return true;
            }
            f2b.g("InsightSignsChartChecker", "checkColorfulBarChart bars:" + colorfulChartBean.getBars());
            return false;
        } catch (Exception e) {
            f2b.g("InsightSignsChartChecker", "checkColorfulBarChart error:" + e.getMessage());
            return false;
        }
    }

    public final boolean d(SignsChartBean signsChartBean) {
        f2b.o("InsightSignsChartChecker", "checkCombinedAxis");
        if (signsChartBean.getAxis() == null) {
            return false;
        }
        Axis axis = signsChartBean.getAxis();
        Intrinsics.checkNotNull(axis);
        if (axis.getX() != null) {
            Axis axis2 = signsChartBean.getAxis();
            Intrinsics.checkNotNull(axis2);
            AxisValue x = axis2.getX();
            Intrinsics.checkNotNull(x);
            if (g(x)) {
                Axis axis3 = signsChartBean.getAxis();
                Intrinsics.checkNotNull(axis3);
                if (axis3.getLeft() != null) {
                    return true;
                }
                Axis axis4 = signsChartBean.getAxis();
                Intrinsics.checkNotNull(axis4);
                if (axis4.getRight() != null) {
                    return true;
                }
                f2b.g("InsightSignsChartChecker", "checkCombinedChart axisLeft and axisRight both null");
                return false;
            }
        }
        f2b.g("InsightSignsChartChecker", "checkCombinedChart xAxis error!");
        return false;
    }

    public final boolean e(String chart) {
        try {
            SignsChartBean signsChartBean = (SignsChartBean) new Gson().fromJson(chart, SignsChartBean.class);
            Intrinsics.checkNotNull(signsChartBean);
            if (d(signsChartBean)) {
                return f(signsChartBean);
            }
            return false;
        } catch (Exception e) {
            f2b.g("InsightSignsChartChecker", "checkCombinedChart:" + e.getMessage());
            return false;
        }
    }

    public final boolean f(SignsChartBean signsChartBean) {
        f2b.o("InsightSignsChartChecker", "checkCombinedDataSet");
        List<Data> dataSet = signsChartBean.getDataSet();
        if (dataSet == null || dataSet.isEmpty()) {
            f2b.g("InsightSignsChartChecker", "checkCombinedDataSet dataset is null");
            return false;
        }
        List<Data> dataSet2 = signsChartBean.getDataSet();
        Intrinsics.checkNotNull(dataSet2);
        for (Data data : dataSet2) {
            List<Entry> entries = data.getEntries();
            if (entries != null && !entries.isEmpty()) {
                if (data.getType() == Constant$ChartDataType.STACKED_BAR.getType()) {
                    List<Entry> entries2 = data.getEntries();
                    Intrinsics.checkNotNull(entries2);
                    Iterator<T> it = entries2.iterator();
                    while (it.hasNext()) {
                        List<StackValues> ys = ((Entry) it.next()).getYs();
                        if (ys == null || ys.isEmpty()) {
                            f2b.g("InsightSignsChartChecker", "checkCombinedDataSet yVals == null");
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean g(AxisValue axis) {
        List<Value> values = axis.getValues();
        if (values == null || values.isEmpty()) {
            f2b.g("InsightSignsChartChecker", "checkSingleAxis values is null");
            return false;
        }
        if (axis.getMin() < axis.getMax()) {
            return true;
        }
        f2b.g("InsightSignsChartChecker", "min, max invalid");
        return false;
    }

    public final InsightChartHelper h() {
        return (InsightChartHelper) this.insightChartHelper.getValue();
    }

    public boolean j(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        SignsChart signsChartContent = devSignsData.getSignsChartContent();
        if ((signsChartContent != null ? signsChartContent.getChartData() : null) != null) {
            SignsChart signsChartContent2 = devSignsData.getSignsChartContent();
            if ((signsChartContent2 != null ? signsChartContent2.getChartType() : null) != null) {
                SignsChart signsChartContent3 = devSignsData.getSignsChartContent();
                Intrinsics.checkNotNull(signsChartContent3);
                if (h().d(SignsChartType.COMBINED_SIGN, signsChartContent3.getChartType())) {
                    String chartData = signsChartContent3.getChartData();
                    Intrinsics.checkNotNull(chartData);
                    boolean zE = e(chartData);
                    f2b.o("InsightSignsChartChecker", "checkCombinedChart result:" + zE);
                    return zE;
                }
                if (h().d(SignsChartType.COLOR, signsChartContent3.getChartType())) {
                    String chartData2 = signsChartContent3.getChartData();
                    Intrinsics.checkNotNull(chartData2);
                    boolean zC = c(chartData2);
                    f2b.o("InsightSignsChartChecker", "checkColorfulBarChart result:" + zC);
                    return zC;
                }
                if (h().d(SignsChartType.HORIZON, signsChartContent3.getChartType())) {
                    String chartData3 = signsChartContent3.getChartData();
                    Intrinsics.checkNotNull(chartData3);
                    boolean zB = b(chartData3);
                    f2b.o("InsightSignsChartChecker", "checkBarChart result:" + zB);
                    return zB;
                }
                if (devSignsData.getAppTitle().length() == 0 || devSignsData.getAppContent().length() == 0) {
                    f2b.g("InsightSignsChartChecker", "isDataRight unknown chartType, and title content is empty:" + signsChartContent3.getChartType());
                    return false;
                }
                f2b.o("InsightSignsChartChecker", "isDataRight unknown chartType:" + signsChartContent3.getChartType());
                return true;
            }
        }
        f2b.g("InsightSignsChartChecker", "chart content is null," + devSignsData.getSignsChartContent());
        return false;
    }
}
