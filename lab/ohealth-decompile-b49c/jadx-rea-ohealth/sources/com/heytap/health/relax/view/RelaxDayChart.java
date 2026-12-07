package com.heytap.health.relax.view;

import android.content.Context;
import android.content.res.Resources;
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
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener;
import com.heytap.health.health_base.R$string;
import com.heytap.health.relax.R$id;
import com.heytap.health.relax.R$layout;
import com.heytap.health.relax.bean.RelaxBarData;
import com.heytap.health.relax.bean.RelaxDayBean;
import com.heytap.health.relax.view.RelaxBarChart;
import com.heytap.health.relax.view.RelaxDayChart;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.gtg;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pug;
import com.oplus.aiunit.vision.rtg;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public class RelaxDayChart extends ViewPager {
    public final List<RelaxDayBean> i;
    public a j;
    public Context k;
    public LayoutInflater l;
    public final MutableLiveData<Boolean> m;
    public final LinkedList<View> n;

    public class a extends PagerAdapter {
        public View a;

        /* renamed from: com.heytap.health.relax.view.RelaxDayChart$a$a, reason: collision with other inner class name */
        public class C0370a {
            public View a;
            public final RelaxBarChart b;

            /* renamed from: com.heytap.health.relax.view.RelaxDayChart$a$a$a, reason: collision with other inner class name */
            public class C0371a extends MarkerViewValueFormatter {
                public C0371a() {
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getContentLabel(Entry entry) {
                    RelaxBarData relaxBarData = (RelaxBarData) entry.getData();
                    if (relaxBarData == null) {
                        return null;
                    }
                    return RelaxDayChart.this.k.getString(R$string.health_base_minute, d3d.e(new BigDecimal(relaxBarData.getTotalDuration()).divide(new BigDecimal(60), 0, RoundingMode.HALF_UP).intValue()));
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getTitleLabel(Entry entry) {
                    return op9.d(((RelaxBarData) entry.getData()).getTimestamp(), "MMMdd") + " " + gtg.a((int) entry.getX());
                }
            }

            public C0370a(@NonNull View view) {
                this.a = view;
                this.b = (RelaxBarChart) view.findViewById(R$id.chart_health_relaxation_history_day_pager);
            }

            public static /* synthetic */ String b(RelaxDayBean relaxDayBean, int i, double d) {
                if (i != 1) {
                    return gtg.a(i);
                }
                return op9.d(relaxDayBean.getCurPageTimestamp(), "d") + " " + gtg.a(i);
            }

            public void c(final RelaxDayBean relaxDayBean) {
                this.b.setStyle(RelaxBarChart.Style.DAY);
                this.b.setBarWidth(0.2857143f);
                this.b.setXAxisMinimum(0.0f);
                this.b.setXAxisMaximum(8.0f);
                this.b.setRadius(5.0f);
                this.b.setXAxisLabelCount(9);
                this.b.setYAxisValueFormatter(new pug());
                this.b.setYAxisMinimum(0.0f);
                this.b.setShowYAxisStartLine(true);
                this.b.setShowYAxisEndLine(true);
                this.b.setExtraTopOffset(54.0f);
                this.b.setHighlightFullBarEnabled(true);
                RelaxBarChart relaxBarChart = this.b;
                RelaxBarChart relaxBarChart2 = this.b;
                relaxBarChart.setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(relaxBarChart2, relaxBarChart2.getViewPortHandler().getMatrixTouch(), 3.0f, new HealthChartInterceptListener() { // from class: com.oplus.aiunit.vision.wsg
                    @Override // com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener
                    public final void onVerticalIntercept() {
                        this.a.d();
                    }
                }));
                this.b.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.xsg
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return RelaxDayChart.a.C0370a.b(relaxDayBean, i, d);
                    }
                });
                this.b.setMarker(new CommonMarkerView(RelaxDayChart.this.k, new C0371a()));
                this.b.setHighlightPerTapEnabled(true);
                this.b.setHighlightPerDragEnabled(false);
                if (relaxDayBean.isUndue()) {
                    this.b.setRelaxBarData(relaxDayBean.getUndueDataList());
                } else {
                    this.b.setRelaxBarData(relaxDayBean.getDataList());
                }
                if (this.b.getAxisRight().getAxisMaximum() != this.b.h(relaxDayBean.getYMaxValue())) {
                    this.b.l(relaxDayBean.getYMaxValue(), false);
                }
                rtg.c("RelaxDayChart", "init day item chart end");
            }

            public final /* synthetic */ void d() {
                RelaxDayChart.this.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }

        public View a() {
            return this.a;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            View view = (View) obj;
            viewGroup.removeView(view);
            RelaxDayChart.this.n.add(view);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return RelaxDayChart.this.i.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            View viewInflate;
            C0370a c0370a;
            if (RelaxDayChart.this.n.isEmpty()) {
                viewInflate = RelaxDayChart.this.l.inflate(R$layout.health_relax_activity_day_pager_content, (ViewGroup) null, false);
                c0370a = new C0370a(viewInflate);
                viewInflate.setTag(c0370a);
            } else {
                viewInflate = (View) RelaxDayChart.this.n.removeFirst();
                c0370a = (C0370a) viewInflate.getTag();
            }
            c0370a.c((RelaxDayBean) RelaxDayChart.this.i.get(i));
            viewGroup.addView(viewInflate);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view == obj;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            super.setPrimaryItem(viewGroup, i, obj);
            this.a = (View) obj;
        }

        public a() {
        }
    }

    public RelaxDayChart(@NonNull Context context) throws Resources.NotFoundException {
        super(context);
        this.i = new ArrayList();
        this.m = new MutableLiveData<>();
        this.n = new LinkedList<>();
        e(context);
    }

    private void e(Context context) throws Resources.NotFoundException {
        this.k = context;
        this.l = LayoutInflater.from(context);
        a aVar = new a();
        this.j = aVar;
        setAdapter(aVar);
    }

    public List<RelaxDayBean> getData() {
        return this.i;
    }

    public MutableLiveData<Boolean> getUpdateChartLiveData() {
        return this.m;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View viewA;
        if (motionEvent.getAction() != 0 && (viewA = this.j.a()) != null) {
            RelaxBarChart relaxBarChart = (RelaxBarChart) viewA.findViewById(R$id.chart_health_relaxation_history_day_pager);
            relaxBarChart.dispatchTouchEvent(motionEvent);
            if (relaxBarChart.getOnTouchListener().getTouchMode() == 10) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setData(List<RelaxDayBean> list) {
        this.i.clear();
        this.i.addAll(list);
        this.j.notifyDataSetChanged();
        this.m.postValue(Boolean.TRUE);
    }

    public RelaxDayChart(@NonNull Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.i = new ArrayList();
        this.m = new MutableLiveData<>();
        this.n = new LinkedList<>();
        e(context);
    }
}
