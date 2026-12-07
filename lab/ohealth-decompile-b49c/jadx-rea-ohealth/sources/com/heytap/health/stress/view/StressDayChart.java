package com.heytap.health.stress.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.stress.R$id;
import com.heytap.health.stress.R$layout;
import com.heytap.health.stress.bean.StressDayBean;
import com.heytap.health.stress.bean.StressTSData;
import com.heytap.health.stress.view.StressDayChart;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rnl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public class StressDayChart extends ViewPager {
    public final List<StressDayBean> i;
    public a j;
    public LayoutInflater k;
    public final MutableLiveData<Boolean> l;
    public OnChartValueSelectedListener m;

    public class a extends PagerAdapter {
        public final LinkedList<View> a;
        public final Map<Integer, View> b;
        public int c;

        /* renamed from: com.heytap.health.stress.view.StressDayChart$a$a, reason: collision with other inner class name */
        public class C0396a {
            public View a;
            public final StressBarChart b;

            /* renamed from: com.heytap.health.stress.view.StressDayChart$a$a$a, reason: collision with other inner class name */
            public class C0397a extends MarkerViewValueFormatter {
                public C0397a() {
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getContentLabel(Entry entry) {
                    StressTSData stressTSData = (StressTSData) entry.getData();
                    if (stressTSData == null) {
                        return null;
                    }
                    return String.format(Locale.getDefault(), "%d-%d", Integer.valueOf(stressTSData.getMinStress()), Integer.valueOf(stressTSData.getMaxStress()));
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getTitleLabel(Entry entry) {
                    StressTSData stressTSData = (StressTSData) entry.getData();
                    if (stressTSData == null) {
                        return null;
                    }
                    long timestamp = stressTSData.getTimestamp();
                    long timestamp2 = stressTSData.getTimestamp();
                    TimeUnit timeUnit = TimeUnit.HOUR;
                    long unit = timestamp - (timestamp2 % (((long) timeUnit.getUnit()) / 2));
                    return op9.d(unit, "HH:mm") + "-" + op9.d(unit + (((long) timeUnit.getUnit()) / 2), "HH:mm");
                }
            }

            public C0396a(@NonNull View view) {
                this.a = view;
                this.b = (StressBarChart) view.findViewById(R$id.chart_health_stress_history_day_pager);
            }

            public static /* synthetic */ String b(int i, double d) {
                return i == 0 ? "" : d3d.e((int) d);
            }

            public void e(StressDayBean stressDayBean) {
                this.b.setNoDataText("");
                this.b.setBarWidth(0.6666667f);
                this.b.setXAxisMinimum(0.0f);
                this.b.setXAxisMaximum(48.0f);
                this.b.setRadius(3.0f);
                this.b.setXAxisLabelCount(5);
                this.b.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ljl
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return StressDayChart.a.C0396a.b(i, d);
                    }
                });
                this.b.setYAxisMinimum(0.0f);
                this.b.setYAxisMaximum(100.0f);
                this.b.setShowYAxisStartLine(true);
                this.b.setShowYAxisEndLine(true);
                this.b.setYAxisValues(new float[]{0.0f, 30.0f, 60.0f, 80.0f, 100.0f});
                this.b.setHighlightFullBarEnabled(true);
                this.b.setLeftOffset(6.0f);
                this.b.setExtraTopOffset(78.0f);
                this.b.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{oth.a(StressDayChart.this.getContext(), 3.0f), oth.a(StressDayChart.this.getContext(), 3.0f)}, 0.0f));
                this.b.setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
                this.b.setGridLineEndPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
                this.b.setUseDefaultLabelPosition(true);
                this.b.getAxisRight().setYOffset(10.0f);
                this.b.getAxisRight().setXOffset(5.6f);
                StressBarChart stressBarChart = this.b;
                StressBarChart stressBarChart2 = this.b;
                stressBarChart.setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(stressBarChart2, stressBarChart2.getViewPortHandler().getMatrixTouch(), 3.0f, new HealthChartInterceptListener() { // from class: com.oplus.aiunit.vision.mjl
                    @Override // com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener
                    public final void onVerticalIntercept() {
                        this.a.f();
                    }
                }));
                this.b.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.njl
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return d3d.e(((int) (((d * TimeUnit.HOUR.getUnit()) / 2.0d) / 1800000.0d)) / 2);
                    }
                });
                CommonMarkerView commonMarkerView = new CommonMarkerView(StressDayChart.this.getContext(), new C0397a());
                if (stressDayBean.isEmptyData()) {
                    this.b.setDrawMarkers(false);
                } else {
                    this.b.setMarker(commonMarkerView);
                    this.b.setDrawMarkers(true);
                }
                this.b.setHighlightPerTapEnabled(true);
                this.b.setHighlightPerDragEnabled(false);
                this.b.highlightValue((Highlight) null, true);
                this.b.setOnChartValueSelectedListener(StressDayChart.this.m);
                if (stressDayBean.isUndue()) {
                    this.b.setStressBarData(stressDayBean.getUndueDataList());
                } else {
                    this.b.setStressBarData(stressDayBean.getDataList());
                }
                this.b.post(new Runnable() { // from class: com.oplus.aiunit.vision.ojl
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.g();
                    }
                });
                this.b.reset();
                rnl.c("StressDayChart", "init day item chart end");
            }

            public final /* synthetic */ void f() {
                StressDayChart.this.getParent().requestDisallowInterceptTouchEvent(false);
            }

            public final /* synthetic */ void g() {
                if (this.b.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
                    float width = this.b.getWidth() - oth.a(StressDayChart.this.getContext(), 34.0f);
                    ((LineCombinedXAxisRenderer) this.b.getRendererXAxis()).setGridLinePos(new float[]{0.0f, width / 2.0f, width});
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void e(int i) {
            StressBarChart stressBarChart;
            View viewD = d(i);
            f2b.c("StressDayChart", "animateByPosition position is " + i + " view is " + viewD);
            if (viewD == null || (stressBarChart = (StressBarChart) viewD.findViewById(R$id.chart_health_stress_history_day_pager)) == null) {
                return;
            }
            stressBarChart.animateWaveY();
        }

        private View d(int i) {
            return this.b.get(Integer.valueOf(i));
        }

        public StressBarChart c() {
            View view = this.b.get(Integer.valueOf(this.c));
            f2b.c("StressDayChart", "getCurrentChart mCurrentPosition is " + this.c);
            if (view != null) {
                return (StressBarChart) view.findViewById(R$id.chart_health_stress_history_day_pager);
            }
            return null;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            View view = (View) obj;
            viewGroup.removeView(view);
            this.a.add(view);
            this.b.remove(Integer.valueOf(i));
        }

        public void f(final int i) {
            f2b.c("StressDayChart", "pageSelected position is " + i + " mCurrentPosition is " + this.c);
            if (this.c < 0) {
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.kjl
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.e(i);
                    }
                }, 30L);
            } else {
                e(i);
            }
            if (this.c != i) {
                g();
            }
            this.c = i;
        }

        public void g() {
            StressBarChart stressBarChartC = c();
            f2b.c("StressDayChart", "reset chart is " + stressBarChartC);
            if (stressBarChartC != null) {
                stressBarChartC.reset();
                stressBarChartC.highlightValue((Highlight) null, true);
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return StressDayChart.this.i.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            View viewRemoveFirst;
            C0396a c0396a;
            f2b.c("StressDayChart", "instantiateItem position is " + i + " cache size is " + this.a.size());
            if (this.a.isEmpty()) {
                viewRemoveFirst = StressDayChart.this.k.inflate(R$layout.health_stress_activity_day_pager_content, (ViewGroup) null, false);
                c0396a = new C0396a(viewRemoveFirst);
                viewRemoveFirst.setTag(c0396a);
            } else {
                viewRemoveFirst = this.a.removeFirst();
                c0396a = (C0396a) viewRemoveFirst.getTag();
            }
            c0396a.e((StressDayBean) StressDayChart.this.i.get(i));
            viewGroup.addView(viewRemoveFirst);
            this.b.put(Integer.valueOf(i), viewRemoveFirst);
            return viewRemoveFirst;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view == obj;
        }

        public a() {
            this.a = new LinkedList<>();
            this.b = new HashMap();
            this.c = -1;
        }
    }

    public StressDayChart(@NonNull Context context) throws Resources.NotFoundException {
        super(context);
        this.i = new ArrayList();
        this.l = new MutableLiveData<>();
        e(context);
    }

    private void e(Context context) throws Resources.NotFoundException {
        this.k = LayoutInflater.from(context);
        a aVar = new a();
        this.j = aVar;
        setAdapter(aVar);
    }

    public void d() {
        StressBarChart stressBarChartC = this.j.c();
        f2b.c("StressDayChart", "animatePage chart is " + stressBarChartC);
        if (stressBarChartC != null) {
            stressBarChartC.animateWaveY();
        }
    }

    public void f(int i) {
        this.j.f(i);
    }

    public void g() {
        f2b.c("StressDayChart", "resetLastChart");
        this.j.g();
    }

    public List<StressDayBean> getData() {
        return this.i;
    }

    public MutableLiveData<Boolean> getUpdateChartLiveData() {
        return this.l;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            getParent().requestDisallowInterceptTouchEvent(true);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e) {
            rnl.b("StressDayChart", "onInterceptTouchEvent:" + e.toString());
            return false;
        }
    }

    public void setData(List<StressDayBean> list) {
        this.i.clear();
        this.i.addAll(list);
        this.j.notifyDataSetChanged();
        this.l.postValue(Boolean.TRUE);
    }

    public void setOnChartValueSelectedListener(OnChartValueSelectedListener onChartValueSelectedListener) {
        this.m = onChartValueSelectedListener;
    }

    public StressDayChart(@NonNull Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.i = new ArrayList();
        this.l = new MutableLiveData<>();
        e(context);
    }
}
