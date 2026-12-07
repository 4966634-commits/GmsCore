package com.heytap.health.sleep.disturb.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.disturb.bean.DisturbDayBean;
import com.heytap.health.sleep.disturb.view.DisturbDayChart;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.bm.Languages;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002/0B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010%\u001a\b\u0018\u00010\"R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00061"}, d2 = {"Lcom/heytap/health/sleep/disturb/view/DisturbDayChart;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "Landroidx/lifecycle/MutableLiveData;", "getUpdateLiveData", "()Landroidx/lifecycle/MutableLiveData;", "", "Lcom/heytap/health/sleep/disturb/bean/DisturbDayBean;", "dataList", "", "setData", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "Landroid/view/LayoutInflater;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/LayoutInflater;", "layoutInflater", "Ljava/util/ArrayList;", "j", "Ljava/util/ArrayList;", "dataBeanList", "Lcom/heytap/health/sleep/disturb/view/DisturbDayChart$b;", "k", "Lcom/heytap/health/sleep/disturb/view/DisturbDayChart$b;", "dayPagerAdapter", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", "updateChartLiveData", "Ljava/util/LinkedList;", "Landroid/view/View;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/LinkedList;", "viewCache", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DisturbDayChart extends ViewPager {
    public static final int o = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final LayoutInflater layoutInflater;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<DisturbDayBean> dataBeanList;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public b dayPagerAdapter;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> updateChartLiveData;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<View> viewCache;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\fJ\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/sleep/disturb/view/DisturbDayChart$b;", "Landroidx/viewpager/widget/PagerAdapter;", "<init>", "(Lcom/heytap/health/sleep/disturb/view/DisturbDayChart;)V", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "", "position", "", Languages.ANY, "", "setPrimaryItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "getCount", "()I", "Landroid/view/View;", "view", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "getItemPosition", "(Ljava/lang/Object;)I", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "destroyItem", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroid/view/View;", "Landroid/view/View;", "currentView", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends PagerAdapter {

        /* renamed from: a, reason: from kotlin metadata */
        public View currentView;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/sleep/disturb/view/DisturbDayChart$b$a;", "", "Landroid/view/View;", "contentView", "<init>", "(Lcom/heytap/health/sleep/disturb/view/DisturbDayChart$b;Landroid/view/View;)V", "Lcom/heytap/health/sleep/disturb/bean/DisturbDayBean;", "data", "", "d", "(Lcom/heytap/health/sleep/disturb/bean/DisturbDayBean;)V", "Lcom/heytap/health/sleep/disturb/view/DisturbBarChart;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/sleep/disturb/view/DisturbBarChart;", "chart", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class a {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final DisturbBarChart chart;
            public final /* synthetic */ b b;

            public a(@NotNull b bVar, View contentView) {
                Intrinsics.checkNotNullParameter(contentView, "contentView");
                this.b = bVar;
                View viewFindViewById = contentView.findViewById(R$id.chartUsageDay);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.chart = (DisturbBarChart) viewFindViewById;
            }

            public static final void e(DisturbDayChart disturbDayChart) {
                disturbDayChart.getParent().requestDisallowInterceptTouchEvent(false);
            }

            public static final void f(DisturbBarChart disturbBarChart, a aVar) {
                if (disturbBarChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
                    float[] fArr = {0.0f, aVar.chart.getWidth() - oth.a(disturbBarChart.getContext(), 38.0f)};
                    float[] fArr2 = {0.0f, aVar.chart.getWidth()};
                    XAxisRenderer rendererXAxis = disturbBarChart.getRendererXAxis();
                    Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
                    ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(fArr);
                    XAxisRenderer rendererXAxis2 = disturbBarChart.getRendererXAxis();
                    Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
                    ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(fArr2);
                }
            }

            public static final String g(int i, double d) {
                if (i == 1) {
                    String string = jf8.a().getString(R$string.health_sleep_disturb_chart_minute, 15);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                if (i != 2) {
                    return "";
                }
                String string2 = jf8.a().getString(R$string.health_sleep_disturb_chart_minute, 30);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }

            public final void d(@NotNull DisturbDayBean data) {
                Intrinsics.checkNotNullParameter(data, "data");
                DisturbBarChart disturbBarChart = this.chart;
                Matrix matrixTouch = disturbBarChart.getViewPortHandler().getMatrixTouch();
                final DisturbDayChart disturbDayChart = DisturbDayChart.this;
                HealthBarLineChartTouchListener healthBarLineChartTouchListener = new HealthBarLineChartTouchListener(disturbBarChart, matrixTouch, 3.0f, new HealthChartInterceptListener() { // from class: com.oplus.aiunit.vision.vc6
                    @Override // com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener
                    public final void onVerticalIntercept() {
                        DisturbDayChart.b.a.e(disturbDayChart);
                    }
                });
                final DisturbBarChart disturbBarChart2 = this.chart;
                disturbBarChart2.setRadius(0.0f);
                disturbBarChart2.setBarWidth(0.8f);
                disturbBarChart2.getXAxis().setDrawLabels(false);
                disturbBarChart2.setBarStyle(BaseBarChartRenderer.BarStyle.RECT);
                disturbBarChart2.setShowBarRoundTop(false);
                disturbBarChart2.setYAxisLabelCount(2);
                disturbBarChart2.setYAxisMinimum(0.0f);
                disturbBarChart2.setYAxisMaximum(1800.0f);
                disturbBarChart2.setShowYAxisStartLine(true);
                disturbBarChart2.setShowYAxisEndLine(true);
                disturbBarChart2.setTouchEnabled(true);
                disturbBarChart2.getAxisRight().setYOffset(10.0f);
                disturbBarChart2.getAxisRight().setXOffset(6.0f);
                disturbBarChart2.getXAxis().setYOffset(0.0f);
                disturbBarChart2.setOnTouchListener((ChartTouchListener) healthBarLineChartTouchListener);
                disturbBarChart2.getAxisRight().setPosition(YAxis.YAxisLabelPosition.OUTSIDE_CHART);
                disturbBarChart2.customOffsetsEnabled(false, false, false, true);
                disturbBarChart2.setExtraOffsets(0.0f, 55.0f, 0.0f, 0.0f);
                disturbBarChart2.setUseDefaultLabelPosition(true);
                disturbBarChart2.setYLabelsIndent(true);
                disturbBarChart2.enableSkipBarWidthOffset();
                disturbBarChart2.setDrawMarkers(false);
                disturbBarChart2.setHighlightPerTapEnabled(false);
                disturbBarChart2.setHighlightPerDragEnabled(false);
                disturbBarChart2.setOffsets(12.0f, 0.0f, 38.0f, 0.0f);
                disturbBarChart2.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbBarChart2.getContext(), 3.67f), UIUtil.dip(disturbBarChart2.getContext(), 3.67f)}, 0.0f));
                disturbBarChart2.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbBarChart2.getContext(), 3.67f), UIUtil.dip(disturbBarChart2.getContext(), 3.67f)}, 0.0f));
                disturbBarChart2.setGridLineEndPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
                disturbBarChart2.setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
                disturbBarChart2.post(new Runnable() { // from class: com.oplus.aiunit.vision.wc6
                    @Override // java.lang.Runnable
                    public final void run() {
                        DisturbDayChart.b.a.f(disturbBarChart2, this);
                    }
                });
                disturbBarChart2.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.xc6
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return DisturbDayChart.b.a.g(i, d);
                    }
                });
                if (data.isUndue()) {
                    disturbBarChart2.setDisturbBarData(data.getUndueDataList());
                } else {
                    disturbBarChart2.setDisturbBarData(data.getDataList());
                }
            }
        }

        public b() {
        }

        @NotNull
        public final View a() {
            View view = this.currentView;
            if (view != null) {
                return view;
            }
            Intrinsics.throwUninitializedPropertyAccessException("currentView");
            return null;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object any) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(any, "any");
            View view = (View) any;
            container.removeView(view);
            DisturbDayChart.this.viewCache.add(view);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return DisturbDayChart.this.dataBeanList.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NotNull Object any) {
            Intrinsics.checkNotNullParameter(any, "any");
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup container, int position) {
            View viewInflate;
            a aVar;
            Intrinsics.checkNotNullParameter(container, "container");
            if (DisturbDayChart.this.viewCache.isEmpty()) {
                viewInflate = DisturbDayChart.this.layoutInflater.inflate(R$layout.health_sleep_view_disturb_day_chart_page, (ViewGroup) null, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                aVar = new a(this, viewInflate);
                viewInflate.setTag(aVar);
            } else {
                Object objRemoveFirst = DisturbDayChart.this.viewCache.removeFirst();
                Intrinsics.checkNotNullExpressionValue(objRemoveFirst, "removeFirst(...)");
                viewInflate = (View) objRemoveFirst;
                Object tag = viewInflate.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.heytap.health.sleep.disturb.view.DisturbDayChart.DisturbDayPagerAdapter.ViewHolder");
                aVar = (a) tag;
            }
            Object obj = DisturbDayChart.this.dataBeanList.get(position);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            aVar.d((DisturbDayBean) obj);
            container.addView(viewInflate);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View view, @NotNull Object any) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(any, "any");
            return Intrinsics.areEqual(view, any);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(@NotNull ViewGroup container, int position, @NotNull Object any) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(any, "any");
            super.setPrimaryItem(container, position, any);
            this.currentView = (View) any;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisturbDayChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
        this.dataBeanList = new ArrayList<>();
        this.updateChartLiveData = new MutableLiveData<>();
        this.viewCache = new LinkedList<>();
    }

    @NotNull
    public final List<DisturbDayBean> getData() {
        return this.dataBeanList;
    }

    @NotNull
    public final MutableLiveData<Boolean> getUpdateLiveData() {
        return this.updateChartLiveData;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent ev) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onInterceptTouchEvent(ev);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent ev) {
        b bVar;
        if ((ev == null || ev.getAction() != 0) && (bVar = this.dayPagerAdapter) != null) {
            Intrinsics.checkNotNull(bVar);
            DisturbBarChart disturbBarChart = (DisturbBarChart) bVar.a().findViewById(R$id.chartUsageDay);
            disturbBarChart.dispatchTouchEvent(ev);
            if (disturbBarChart.getOnTouchListener().getTouchMode() == 10) {
                return false;
            }
        }
        return super.onTouchEvent(ev);
    }

    public final void setData(@NotNull List<? extends DisturbDayBean> dataList) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.dataBeanList.clear();
        this.dataBeanList.addAll(dataList);
        b bVar = new b();
        this.dayPagerAdapter = bVar;
        setAdapter(bVar);
        this.updateChartLiveData.postValue(Boolean.TRUE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DisturbDayChart(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
