package com.heytap.sports.ui.statistics.ui;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.sports.R$color;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.ui.statistics.bean.StepChartType;
import com.heytap.sports.ui.statistics.listener.SportBarChartTouchListener;
import com.heytap.sports.ui.statistics.viewmodel.StepDataViewModel;
import com.heytap.sports.ui.statistics.viewmodel.StepGoalViewModel;
import com.oplus.aiunit.vision.bdl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gwk;
import com.oplus.aiunit.vision.i55;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class StepRecordBaseFragment extends BaseFragment {
    public static final String C = "StepRecordBaseFragment";
    public SportDataStat B;
    public StepDataViewModel n;
    public StepStatChartView o;
    public HealthTimeXBarChart p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public LinearLayout u;
    public StepDataObserver v;
    public StepStatDataObserver w;
    public float x = -2.1474836E9f;
    public LimitLine y = null;
    public int z = 8000;
    public boolean A = false;

    public class StepDataObserver implements Observer<List<TimeStampedData>> {
        public StepDataObserver() {
        }

        public final /* synthetic */ void b() {
            StepRecordBaseFragment.this.p.setVisibility(0);
            StepRecordBaseFragment.this.u.setVisibility(8);
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<TimeStampedData> list) {
            f2b.c(StepRecordBaseFragment.C, "StepDataObserver onChanged data:" + list);
            StepRecordBaseFragment.this.p0(list);
            StepRecordBaseFragment.this.p.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.ndl
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.b();
                }
            }, StepRecordBaseFragment.this.n0() == StepChartType.DAY ? 100L : 50L);
        }
    }

    public class StepStatDataObserver implements Observer<List<SportDataStat>> {
        public StepStatDataObserver() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<SportDataStat> list) {
            f2b.c(StepRecordBaseFragment.C, "StepStatDataObserver onChanged data:" + list);
            StepRecordBaseFragment.this.q0(list);
        }
    }

    public static List<TimeStampedData> m0(List<TimeStampedData> list, int i) {
        ArrayList arrayList = new ArrayList();
        long jK = i55.k(System.currentTimeMillis());
        long jMin = jK - ((i - 1) * 86400000);
        if (!list.isEmpty()) {
            jMin = Math.min(jMin, i55.k(list.get(0).getTimestamp()));
        }
        for (long j = jMin; j <= jK; j += 86400000) {
            arrayList.add(new TimeStampedData(j, 0.0f));
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.set((int) ((list.get(i2).getTimestamp() - jMin) / 86400000), list.get(i2));
        }
        return arrayList;
    }

    private void w0(float f, float f2) {
        int i = 3;
        float f3 = 1000.0f;
        if (n0() == StepChartType.DAY) {
            if (f2 <= 500.0f) {
                f2 = 500.0f;
            } else if (f2 <= 500.0f || f2 > 1000.0f) {
                if (f2 > 1000.0f && f2 <= 2000.0f) {
                    f3 = 500.0f;
                    f2 = 2000.0f;
                } else if (f2 > 2000.0f && f2 <= 3000.0f) {
                    f2 = 3000.0f;
                } else if (f2 <= 3000.0f || f2 > 4000.0f) {
                    if (f2 <= 4000.0f || f2 > 6000.0f) {
                        if (f2 <= 6000.0f || f2 > 8000.0f) {
                            if (f2 > 8000.0f && f2 <= 12000.0f) {
                                f2 = 12000.0f;
                            } else if (f2 > 12000.0f) {
                                if (f2 % 4000.0f != 0.0f) {
                                    f2 = ((int) ((f2 / 4000.0f) + 1.0f)) * 4000;
                                }
                                f2 = Math.min(f2, 18000.0f);
                                i = ((int) f2) / 4000;
                                if (f2 == 18000.0f) {
                                    i = 5;
                                }
                            }
                            f3 = 4000.0f;
                        } else {
                            f2 = 8000.0f;
                            f3 = 2000.0f;
                        }
                    }
                    f2 = 6000.0f;
                    f3 = 2000.0f;
                } else {
                    f2 = 4000.0f;
                }
                i = 4;
            } else {
                f2 = 1000.0f;
                i = 2;
                f3 = 500.0f;
            }
            f3 = 250.0f;
            i = 2;
        } else {
            f2 = Math.max(f, f2);
            if (f2 <= 2000.0f) {
                f2 = 2000.0f;
            } else {
                if (f2 > 2000.0f && f2 <= 6000.0f) {
                    f2 = 6000.0f;
                } else if (f2 > 6000.0f && f2 <= 10000.0f) {
                    f2 = 10000.0f;
                    i = 5;
                } else if (f2 <= 10000.0f || f2 > 20000.0f) {
                    if (f2 > 20000.0f && f2 <= 50000.0f) {
                        f3 = 10000.0f;
                        f2 = 50000.0f;
                    } else if (f2 > 50000.0f && f2 <= 100000.0f) {
                        f2 = 100000.0f;
                        f3 = 20000.0f;
                    } else if (f2 > 100000.0f) {
                        if (f2 % 20000.0f != 0.0f) {
                            f2 = ((int) ((f2 / 20000.0f) + 1.0f)) * AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
                        }
                        f2 = Math.min(f2, 100000.0f);
                        i = ((int) f2) / AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
                        f3 = 20000.0f;
                    }
                    i = 5;
                } else {
                    f2 = 20000.0f;
                    i = 5;
                    f3 = 4000.0f;
                }
                f3 = 2000.0f;
            }
            i = 2;
        }
        int i2 = i + 1;
        float[] fArr = new float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 == i) {
                fArr[i3] = f2;
            } else {
                fArr[i3] = i3 * f3;
            }
        }
        this.p.getAxisRight().setLabelCount(i2, true);
        this.p.setYAxisValues(fArr, true);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_fragment_step_base;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        this.v = new StepDataObserver();
        this.w = new StepStatDataObserver();
        this.n = (StepDataViewModel) ViewModelProviders.of(this).get(StepDataViewModel.class);
        ((StepGoalViewModel) ViewModelProviders.of((FragmentActivity) this.i).get(StepGoalViewModel.class)).n().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.mdl
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws NumberFormatException {
                this.i.u0((String) obj);
            }
        });
        s0(this.z);
        this.B = ((StepGoalViewModel) ViewModelProviders.of((FragmentActivity) this.i).get(StepGoalViewModel.class)).o();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public void initView(View view) {
        StepStatChartView stepStatChartView = (StepStatChartView) view.findViewById(R$id.view_step_chart_base);
        this.o = stepStatChartView;
        this.p = stepStatChartView.getBarChart();
        this.q = this.o.getTvTotalStep();
        this.r = this.o.getTvTotalDistance();
        this.s = this.o.getTvTotalCalories();
        this.t = this.o.getTvTotalTime();
        this.u = this.o.getLoading();
        this.p.setOnTouchListener(new gwk());
        HealthTimeXBarChart healthTimeXBarChart = this.p;
        HealthTimeXBarChart healthTimeXBarChart2 = this.p;
        healthTimeXBarChart.setOnTouchListener((ChartTouchListener) new SportBarChartTouchListener(this, healthTimeXBarChart2, healthTimeXBarChart2.getViewPortHandler().getMatrixTouch(), 3.0f, n0()));
        this.p.setForceDarkAllowed(false);
        o0();
        this.o.setHasExtendStepCounter(bdl.i().n());
    }

    public abstract StepChartType n0();

    public abstract void o0();

    public abstract void p0(List<TimeStampedData> list);

    public abstract void q0(List<SportDataStat> list);

    public void r0() {
        this.x = this.p.getVisibleRangeMaxValue(false);
        s0(this.z);
    }

    public void s0(float f) {
        if (getContext() == null || !isAdded()) {
            return;
        }
        double lowestVisibleValueX = this.p.getLowestVisibleValueX();
        if (n0() != StepChartType.DAY) {
            LimitLine limitLine = new LimitLine(f, Math.round(f / 1000.0d) + "k");
            this.y = limitLine;
            limitLine.setLineWidth(0.7f);
            LimitLine limitLine2 = this.y;
            Resources resources = getResources();
            int i = R$color.sports_step_chart_limit_line_color;
            limitLine2.setLineColor(resources.getColor(i));
            this.y.setTextColor(getResources().getColor(i));
            this.p.getAxisRight().removeAllLimitLines();
            this.p.getAxisRight().addLimitLine(this.y);
        }
        w0(f, this.x);
        this.p.notifyDataSetChanged();
        this.p.moveToDataX(lowestVisibleValueX);
        this.p.invalidate();
    }

    public void t0(List<TimeStampedData> list) {
        if (list != null) {
            for (TimeStampedData timeStampedData : list) {
                if (timeStampedData.getY() > this.x) {
                    this.x = timeStampedData.getY();
                }
            }
        }
    }

    public void u0(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            f2b.g(C, "step goal is null!");
            return;
        }
        f2b.c(C, "stepGoal change:  " + str);
        int i = Integer.parseInt(str);
        this.z = i;
        s0((float) i);
    }
}
