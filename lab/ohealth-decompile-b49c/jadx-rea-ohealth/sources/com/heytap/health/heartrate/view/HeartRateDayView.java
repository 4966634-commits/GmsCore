package com.heytap.health.heartrate.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.HeartRateCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartClashTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.heartrate.R$id;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.R$string;
import com.heytap.health.heartrate.ui.HeartRateDayHorizontalActivity;
import com.heytap.health.heartrate.utils.ChartType;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.q49;
import com.oplus.aiunit.vision.r49;
import com.oplus.aiunit.vision.sm8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class HeartRateDayView extends ViewPager {
    public Context i;
    public Fragment j;
    public LayoutInflater k;
    public a l;
    public List<r49> m;
    public final float[] n;
    public String o;
    public ChartType p;

    public class a extends PagerAdapter {
        public final LinkedList<View> a;
        public final Map<Integer, View> b;
        public int c;

        /* renamed from: com.heytap.health.heartrate.view.HeartRateDayView$a$a, reason: collision with other inner class name */
        public class C0352a {
            public TextView a;
            public TextView b;
            public TextView c;
            public TextView d;
            public HeartRateDayChart e;
            public ImageView f;

            /* renamed from: com.heytap.health.heartrate.view.HeartRateDayView$a$a$a, reason: collision with other inner class name */
            public class C0353a extends MarkerViewValueFormatter {
                public final Map<Object, String> a = new HashMap();
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;

                public C0353a(String str, String str2) {
                    this.b = str;
                    this.c = str2;
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getContentLabel(Entry entry) {
                    if (entry == null) {
                        return null;
                    }
                    if (!(entry instanceof HeartRateCandleEntry)) {
                        return String.format(this.c, Integer.valueOf((int) entry.getY()));
                    }
                    HeartRateCandleEntry heartRateCandleEntry = (HeartRateCandleEntry) entry;
                    return String.format(this.b, Integer.valueOf((int) heartRateCandleEntry.getLow()), Integer.valueOf((int) heartRateCandleEntry.getHigh()));
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getTitleLabel(Entry entry) {
                    String strD = this.a.get(entry.getData());
                    if (!TextUtils.isEmpty(strD)) {
                        return strD;
                    }
                    if (entry.getData() instanceof TimeStampedData) {
                        strD = op9.d(((TimeStampedData) entry.getData()).getTimestamp(), "HH:mm");
                    } else if (entry.getData() instanceof TimeStampedCandleEntry) {
                        TimeStampedCandleEntry timeStampedCandleEntry = (TimeStampedCandleEntry) entry.getData();
                        strD = op9.d(timeStampedCandleEntry.getTimestamp(), "HH:mm") + "-" + op9.d(timeStampedCandleEntry.getEndTimestamp(), "HH:mm");
                    }
                    this.a.put(entry.getData(), strD);
                    return strD;
                }
            }

            /* renamed from: com.heytap.health.heartrate.view.HeartRateDayView$a$a$b */
            public class b implements OnChartValueSelectedListener {
                public b() {
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onNothingSelected() {
                    C0352a.this.a.setAlpha(1.0f);
                    C0352a.this.c.setAlpha(1.0f);
                    C0352a.this.d.setAlpha(1.0f);
                    C0352a.this.b.setAlpha(1.0f);
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onValueSelected(Entry entry, Highlight highlight) {
                    if (entry == null || entry.getY() <= 0.0f) {
                        return;
                    }
                    C0352a.this.a.setAlpha(0.0f);
                    C0352a.this.c.setAlpha(0.0f);
                    C0352a.this.d.setAlpha(0.0f);
                    C0352a.this.b.setAlpha(0.0f);
                }
            }

            public C0352a(@NonNull View view) {
                this.a = (TextView) view.findViewById(R$id.tv_heart_rate_title);
                this.b = (TextView) view.findViewById(R$id.tv_no_data);
                this.c = (TextView) view.findViewById(R$id.tv_heart_rate_range);
                this.d = (TextView) view.findViewById(R$id.tv_heart_rate_unit);
                this.e = (HeartRateDayChart) view.findViewById(R$id.line_candle_chart);
                this.f = (ImageView) view.findViewById(R$id.iv_full_screen);
            }

            public void f(final r49 r49Var) {
                f2b.c("HeartRateDayView", "init");
                this.e.initLifecycle(HeartRateDayView.this.j);
                this.e.setXAxisTimeUnit(TimeUnit.MINUTE);
                this.e.setCandleRadius(2.0f);
                CommonMarkerView commonMarkerView = new CommonMarkerView(this.e.getContext(), new C0353a(HeartRateDayView.this.getContext().getString(R$string.health_heart_rate_charts_marker_content_format), HeartRateDayView.this.getContext().getString(R$string.health_heart_rate_charts_line_marker_content_format)));
                this.e.setMarker(commonMarkerView);
                commonMarkerView.setChartView(this.e);
                this.e.enableLastBarNotDraw();
                float f = 1440;
                this.e.setBarWidth(3.0f, f);
                this.e.setHighlightPerTapEnabled(true);
                this.e.setHighlightPerDragEnabled(false);
                this.e.setXAxisLabelCount(5);
                this.e.getXAxis().setGranularity(108.0f);
                this.e.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.a59
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return d3d.e(i * 6);
                    }
                });
                if (r49Var.b() == 0.0f || r49Var.c() == 0.0f || r49Var.b() < r49Var.c()) {
                    this.e.setYAxisRightValues(HeartRateDayView.this.n);
                } else {
                    this.e.c((int) r49Var.c(), (int) r49Var.b());
                }
                this.e.customOffsetsEnabled(true);
                this.e.setOffsets(0.0f, 84.0f, 34.0f, 40.0f);
                this.e.enableSkipBarWidthOffset();
                HeartRateDayChart heartRateDayChart = this.e;
                BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
                heartRateDayChart.setGridLineStartPos(linePosition, 0.0f);
                this.e.setGridLineEndPos(linePosition, 26.0f);
                this.e.getAxisRight().setXOffset(12.0f);
                this.e.getXAxis().setYOffset(8.0f);
                this.e.getXAxis().setDrawAxisLine(true);
                this.e.getXAxis().setAxisLineWidth(0.6f);
                this.e.getXAxis().setAxisLineDashedLine(new DashPathEffect(new float[]{oth.a(this.e.getContext(), 3.0f), oth.a(this.e.getContext(), 3.0f)}, 0.0f));
                this.e.getAxisRight().setAxisLineDashedLine(new DashPathEffect(new float[]{oth.a(this.e.getContext(), 3.0f), oth.a(this.e.getContext(), 3.0f)}, 0.0f));
                this.e.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{oth.a(this.e.getContext(), 3.0f), oth.a(this.e.getContext(), 3.0f)}, 0.0f));
                this.e.getAxisRight().setGridLineWidth(0.6f);
                if (this.e.getRendererRightYAxis() instanceof BaseYAxisRenderer) {
                    ((BaseYAxisRenderer) this.e.getRendererRightYAxis()).setUseDefaultLabelPosition(true);
                }
                if (this.e.getRendererRightYAxis() instanceof LineCombinedChartYAxisRenderer) {
                    ((LineCombinedChartYAxisRenderer) this.e.getRendererRightYAxis()).setDrawZeroGridLine(true);
                    this.e.setShowYAxisStartLine(true);
                }
                this.e.post(new Runnable() { // from class: com.oplus.aiunit.vision.b59
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.g();
                    }
                });
                this.e.getAxisRight().setLabelCount(3, true);
                this.e.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.c59
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return d3d.e((int) d);
                    }
                });
                this.e.setForceLabelMultipleOfGranularity(true);
                this.e.setTimeXAxisMinimum(r49Var.h());
                this.e.setTimeXAxisMaximum(r49Var.d());
                this.e.setVisibleXRange(f, f);
                HeartRateDayChart heartRateDayChart2 = this.e;
                HeartRateDayChart heartRateDayChart3 = this.e;
                heartRateDayChart2.setOnTouchListener((ChartTouchListener) new HealthBarLineChartClashTouchListener(heartRateDayChart3, heartRateDayChart3.getViewPortHandler().getMatrixTouch(), 3.0f, new HealthChartInterceptListener() { // from class: com.oplus.aiunit.vision.d59
                    @Override // com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener
                    public final void onVerticalIntercept() {
                        this.a.h();
                    }
                }));
                if (r49Var.isUndue()) {
                    this.e.setEntryData(r49Var.l(), r49Var.k(), true);
                } else {
                    this.e.setEntryData(r49Var.j(), r49Var.i(), true);
                }
                this.e.reset();
                if (HeartRateDayView.this.p == ChartType.LINE) {
                    this.e.setOnlyDrawLine(true, false);
                } else {
                    this.e.setOnlyDrawLine(false, true);
                }
                this.e.setOnChartValueSelectedListener(new b());
                this.e.highlightValue((Highlight) null, true);
                this.f.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.e59
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.i.i(r49Var, view);
                    }
                });
                q49 q49VarE = r49Var.e();
                if (q49VarE == null || q49VarE.i() <= 0 || q49VarE.h() <= 0) {
                    this.b.setVisibility(0);
                    this.c.setVisibility(8);
                    this.d.setVisibility(8);
                } else {
                    this.c.setText(d3d.j(q49VarE.i(), q49VarE.h()));
                    this.c.setVisibility(0);
                    this.d.setVisibility(0);
                    this.b.setVisibility(8);
                }
            }

            public final /* synthetic */ void g() {
                if (this.e.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
                    ((LineCombinedXAxisRenderer) this.e.getRendererXAxis()).setGridLinePos(new float[]{this.e.getViewPortHandler().contentLeft(), this.e.getViewPortHandler().contentRight()});
                }
            }

            public final /* synthetic */ void h() {
                HeartRateDayView.this.getParent().requestDisallowInterceptTouchEvent(false);
            }

            public final /* synthetic */ void i(r49 r49Var, View view) {
                HeartRateDayHorizontalActivity.Ia(HeartRateDayView.this.i, r49Var.h(), HeartRateDayView.this.o);
            }
        }

        private View f(int i) {
            return this.b.get(Integer.valueOf(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(final int i) {
            f2b.c("HeartRateDayView", "pageSelected position is " + i);
            if (this.c < 0) {
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z49
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.g(i);
                    }
                }, 30L);
            } else {
                g(i);
            }
            if (this.c != i) {
                i();
            }
            this.c = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i() {
            HeartRateDayChart heartRateDayChartE = e();
            if (heartRateDayChartE != null) {
                heartRateDayChartE.reset();
            }
        }

        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public final void g(int i) {
            HeartRateDayChart heartRateDayChart;
            View viewF = f(i);
            f2b.c("HeartRateDayView", "animateByPosition position is " + i + " view is " + viewF);
            if (viewF == null || (heartRateDayChart = (HeartRateDayChart) viewF.findViewById(R$id.line_candle_chart)) == null) {
                return;
            }
            heartRateDayChart.animateWaveY();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, @NonNull Object obj) {
            View view = (View) obj;
            viewGroup.removeView(view);
            this.a.add(view);
            this.b.remove(Integer.valueOf(i));
        }

        public HeartRateDayChart e() {
            View view = this.b.get(Integer.valueOf(this.c));
            if (view != null) {
                return (HeartRateDayChart) view.findViewById(R$id.line_candle_chart);
            }
            return null;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return HeartRateDayView.this.m.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            View viewRemoveFirst;
            C0352a c0352a;
            f2b.c("HeartRateDayView", "instantiateItem position is " + i + " cache size is " + this.a.size());
            if (this.a.size() == 0) {
                viewRemoveFirst = HeartRateDayView.this.k.inflate(R$layout.health_heart_rate_day_view_chart, viewGroup, false);
                c0352a = new C0352a(viewRemoveFirst);
                viewRemoveFirst.setTag(c0352a);
            } else {
                viewRemoveFirst = this.a.removeFirst();
                c0352a = (C0352a) viewRemoveFirst.getTag();
            }
            c0352a.f((r49) HeartRateDayView.this.m.get(i));
            this.b.put(Integer.valueOf(i), viewRemoveFirst);
            viewGroup.addView(viewRemoveFirst);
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

    public HeartRateDayView(@NonNull Context context) throws Resources.NotFoundException {
        super(context);
        this.k = null;
        this.m = new ArrayList();
        this.n = new float[]{40.0f, 80.0f, 120.0f};
        this.p = ChartType.BAR;
        j(context);
    }

    private void j(Context context) throws Resources.NotFoundException {
        this.i = context;
        this.k = LayoutInflater.from(context);
        a aVar = new a();
        this.l = aVar;
        setAdapter(aVar);
    }

    public List<r49> getData() {
        return this.m;
    }

    public void h() {
        HeartRateDayChart heartRateDayChartE = this.l.e();
        f2b.c("HeartRateDayView", "animatePage chart is " + heartRateDayChartE);
        if (heartRateDayChartE != null) {
            heartRateDayChartE.animateWaveY();
        }
    }

    public void i(ChartType chartType) {
        this.p = chartType;
        this.l.notifyDataSetChanged();
    }

    public void k(int i) {
        this.l.h(i);
    }

    public void l() {
        f2b.c("HeartRateDayView", "reset");
        this.l.i();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            getParent().requestDisallowInterceptTouchEvent(true);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e) {
            sm8.b("HeartRateDayView", e.toString());
            return false;
        }
    }

    public void setData(List<r49> list) {
        this.m = list;
        this.l.notifyDataSetChanged();
    }

    public void setFragment(Fragment fragment) {
        this.j = fragment;
    }

    public void setSsoid(String str) {
        this.o = str;
    }

    public HeartRateDayView(@NonNull Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.k = null;
        this.m = new ArrayList();
        this.n = new float[]{40.0f, 80.0f, 120.0f};
        this.p = ChartType.BAR;
        j(context);
    }
}
