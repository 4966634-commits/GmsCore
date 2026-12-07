package com.heytap.health.daily.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.model.GradientColor;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.daily.R$id;
import com.heytap.health.daily.R$layout;
import com.heytap.health.daily.R$plurals;
import com.heytap.health.daily.R$string;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import com.heytap.health.daily.bean.DailyActivityDetailBean;
import com.heytap.health.daily.ui.DailyActivityPagerFragment;
import com.heytap.health.daily.view.drawable.DailyActivityDrawableViewOnePlus;
import com.heytap.health.daily.viewmodel.DailyActivityCardViewModel;
import com.heytap.health.daily.viewmodel.DailyActivityDetailViewModel;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.sports.utils.EvaluateHelper;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.ec2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.gv4;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jg3;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.yq4;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Locale;

/* loaded from: classes10.dex */
public class DailyActivityPagerFragment extends BaseFragment {
    public DailyActivityDetailBean B;
    public DailyActivityDetailBean C;
    public DailyActivityDetailBean D;
    public DailyActivityDetailBean E;
    public boolean F;
    public View H;
    public LinearLayout I;
    public TextView L;
    public TextView M;
    public TextView Q;
    public TextView R;
    public TextView W;
    public TextView X;
    public TextView Y;
    public TextView Z;
    public TextView d0;
    public TextView e0;
    public TextView f0;
    public TextView g0;
    public TextView h0;
    public TextView i0;
    public TextView j0;
    public TextView k0;
    public HealthBarChart l0;
    public HealthBarChart m0;
    public DailyActivityDetailViewModel n;
    public HealthBarChart n0;
    public DailyActivityDetailViewModel o;
    public HealthBarChart o0;
    public DailyActivityCardViewModel p;
    public RecyclerView p0;
    public View q0;

    /* renamed from: r0, reason: collision with root package name */
    public ConstraintLayout f111r0;
    public DailyActivityDrawableViewOnePlus s0;
    public LocalDate v;
    public ScrollView v0;
    public jg3 w;
    public FamilyMoreDataDetailConfigBean w0;
    public int x;
    public DailyActivityDayBean x0;
    public final MutableLiveData<DailyActivityDetailBean> q = new MutableLiveData<>();
    public final MutableLiveData<DailyActivityDetailBean> r = new MutableLiveData<>();
    public final MutableLiveData<DailyActivityDetailBean> s = new MutableLiveData<>();
    public final MutableLiveData<DailyActivityDayBean> t = new MutableLiveData<>();
    public final MutableLiveData<DailyActivityDayBean> u = new MutableLiveData<>();
    public int y = 24;
    public Float z = Float.valueOf(5.0f);
    public Float A = Float.valueOf(0.0f);
    public boolean G = false;
    public boolean t0 = false;
    public boolean u0 = false;

    private void Q0() {
        f2b.c("DailyActivityPagerFragment", "animate");
        Y1();
        R0();
        P0();
        w2();
        x2();
    }

    public static DailyActivityPagerFragment S1(LocalDate localDate, int i, FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("DATE", localDate);
        bundle.putSerializable("INDEX", Integer.valueOf(i));
        bundle.putSerializable("ARGUMENT_MORE_DATA_DETAIL", familyMoreDataDetailConfigBean);
        DailyActivityPagerFragment dailyActivityPagerFragment = new DailyActivityPagerFragment();
        dailyActivityPagerFragment.setArguments(bundle);
        return dailyActivityPagerFragment;
    }

    private int V0() {
        return TypedValues.TransitionType.TYPE_DURATION;
    }

    private void c1() {
        CommonScrollTopLineView commonScrollTopLineView = (CommonScrollTopLineView) g0(R$id.health_daily_detail_top_line);
        this.v0 = (ScrollView) g0(R$id.health_daily_detail_scroll_view);
        commonScrollTopLineView.l(getActivity(), this.v0);
    }

    private boolean i1() {
        return this.w0 != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n1(View view) {
        if (i1()) {
            return;
        }
        pqc.a().a("moduleid", 3).a("position1", 1).a("element", getString(R$string.health_daily_step_count)).b();
        u1.c().a("/step/StepHistoryActivity").withSerializable("jump_date", this.v).navigation(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o1(View view) {
        u1.c().a("/daily/ConsumptionHistoryActivity").withSerializable("jump_date", this.v).navigation();
    }

    public static /* synthetic */ String s0(int i, double d) {
        return "";
    }

    public final /* synthetic */ void A1(Integer num) {
        G2();
    }

    public final /* synthetic */ void B1(Integer num) {
        this.n.z(this.v);
        this.p.y(this.v);
        G2();
        B2();
    }

    public final void B2() {
        f2b.c("DailyActivityPagerFragment", "updateDetailData");
        DailyActivityDetailViewModel dailyActivityDetailViewModel = this.n;
        if (dailyActivityDetailViewModel != null) {
            dailyActivityDetailViewModel.A(this.v, this.q);
            this.n.x(this.v, this.r);
        }
    }

    public final /* synthetic */ void C1(DailyActivityDayBean dailyActivityDayBean) throws Resources.NotFoundException {
        if (dailyActivityDayBean != null) {
            int targetStep = dailyActivityDayBean.getTargetStep();
            f2b.o("DailyActivityPagerFragment", "mStepTitleData update step title data end targetStep is " + targetStep);
            if (targetStep == 0) {
                this.n.y(this.u, this.v);
            } else {
                L1(dailyActivityDayBean);
            }
        }
    }

    @SuppressLint({"StringFormatInvalid"})
    /* renamed from: E2, reason: merged with bridge method [inline-methods] */
    public void L1(DailyActivityDayBean dailyActivityDayBean) throws Resources.NotFoundException {
        String string;
        String string2;
        v2b.e("DailyActivityPagerFragment", this.v.toString() + ", update step data: " + dailyActivityDayBean.toString());
        this.x0 = dailyActivityDayBean;
        int currentStep = dailyActivityDayBean.getCurrentStep();
        int currentCalorie = this.x0.getCurrentCalorie();
        int iE = fwk.e(this.x0.getTargetCalorie());
        this.x0.setTargetCalorie(iE);
        if (fwk.K()) {
            DailyActivityDayBean dailyActivityDayBean2 = this.x0;
            dailyActivityDayBean2.setCurrentCalorie(fwk.v(dailyActivityDayBean2.getCurrentCalorie()));
            currentCalorie = this.x0.getCurrentCalorie();
            string = getResources().getQuantityString(R$plurals.health_daily_activity_kilojoule, iE, Integer.valueOf(iE));
            string2 = getResources().getQuantityString(R$plurals.health_daily_detail_kilojoule, iE, Integer.valueOf(currentCalorie), Integer.valueOf(iE));
        } else {
            string = getString(R$string.health_daily_activity_consumption_unit, Integer.valueOf(iE));
            string2 = getResources().getString(R$string.health_daily_detail_consumption_v1, Integer.valueOf(currentCalorie), Integer.valueOf(iE));
        }
        v2b.e("DailyActivityPagerFragment", "step:" + currentStep + "calorie:" + currentCalorie);
        String str = String.format(getResources().getString(R$string.health_daily_detail_step_v1), Integer.valueOf(currentStep), Integer.valueOf(this.x0.getTargetStep()));
        TextView textView = this.M;
        DailyActivityDetailViewModel dailyActivityDetailViewModel = this.n;
        Context context = getContext();
        Resources resources = getResources();
        int i = R$color.lib_base_colorBlack;
        textView.setText(dailyActivityDetailViewModel.v(context, str, resources.getColor(i, null)));
        this.L.setText(this.n.v(getContext(), string2, getResources().getColor(i, null)));
        this.X.setText(d3d.e(currentStep));
        this.W.setText(d3d.e(currentCalorie));
        z2(this.x0);
        if (bra.i()) {
            this.e0.setText(requireContext().getResources().getQuantityString(R$plurals.health_daily_activity_step_unit, this.x0.getTargetStep(), Integer.valueOf(this.x0.getTargetStep())));
        } else {
            this.e0.setText(d3d.e(this.x0.getTargetStep()));
        }
        this.d0.setText(string);
        if (DailyActivityDetailActivity.B) {
            this.s0.setData(this.x0);
            this.s0.invalidate();
            return;
        }
        yq4 yq4Var = new yq4(requireView());
        yq4Var.a(requireContext(), (this.x0.getCurrentStep() * 1.0f) / this.x0.getTargetStep(), (this.x0.getCurrentCalorie() * 1.0f) / this.x0.getTargetCalorie(), (this.x0.getCurrentTime() * 1.0f) / this.x0.getTargetTime(), (this.x0.getCurrentActive() * 1.0f) / this.x0.getTargetActive(), this.z.floatValue(), this.A.floatValue());
        if (this.G) {
            yq4Var.d();
        } else {
            yq4Var.b();
        }
        T0();
    }

    public final void G2() {
        f2b.c("DailyActivityPagerFragment", "updateStepData");
        DailyActivityDetailViewModel dailyActivityDetailViewModel = this.n;
        if (dailyActivityDetailViewModel != null) {
            dailyActivityDetailViewModel.B(this.v, this.s);
            this.n.C(this.v, this.t);
        }
    }

    public final /* synthetic */ void N1(DailyActivityDetailBean dailyActivityDetailBean) {
        f2b.o("DailyActivityPagerFragment", "update step data end");
        p2(dailyActivityDetailBean);
        m2(dailyActivityDetailBean);
        w2();
        R0();
    }

    public final void P0() {
        HealthBarChart healthBarChart = this.n0;
        if (healthBarChart == null || healthBarChart.getBarData().getEntryCount() <= 0) {
            return;
        }
        this.n0.animateY(V0(), AnimatorUtil.getCommonEasingFunc());
    }

    public final void R0() {
        HealthBarChart healthBarChart = this.l0;
        if (healthBarChart == null || healthBarChart.getBarData().getEntryCount() <= 0) {
            return;
        }
        this.l0.animateY(V0(), AnimatorUtil.getCommonEasingFunc());
    }

    public final /* synthetic */ void R1() {
        B2();
        G2();
    }

    public final void S0(ViewGroup viewGroup, View view) {
        if (viewGroup == null || view == null) {
            return;
        }
        int[] iArr = {0, 0};
        Point point = new Point(0, 0);
        try {
            viewGroup.getLocationOnScreen(iArr);
            WindowManager windowManager = (WindowManager) requireContext().getSystemService("window");
            if (windowManager != null) {
                windowManager.getDefaultDisplay().getRealSize(point);
            }
            int height = ((point.y - iArr[1]) - view.getHeight()) / 2;
            if (!(view.getLayoutParams() instanceof RelativeLayout.LayoutParams) || height <= 0) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(layoutParams.leftMargin, height, layoutParams.rightMargin, layoutParams.bottomMargin);
            layoutParams.removeRule(13);
            layoutParams.addRule(14);
            view.setLayoutParams(layoutParams);
            view.requestLayout();
            if (this.t0 && this.u0) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        } catch (Exception unused) {
        }
    }

    public final void T0() {
        boolean zEquals = LocalDate.now().equals(this.v);
        f2b.c("DailyActivityPagerFragment", "checkAndEvaluate() called isToday = " + zEquals);
        if (zEquals) {
            DailyActivityDayBean dailyActivityDayBean = this.x0;
            boolean z = dailyActivityDayBean.getCurrentActive() >= dailyActivityDayBean.getTargetActive() && dailyActivityDayBean.getCurrentCalorie() >= dailyActivityDayBean.getTargetCalorie() && dailyActivityDayBean.getCurrentStep() >= dailyActivityDayBean.getTargetStep() && dailyActivityDayBean.getCurrentTime() >= dailyActivityDayBean.getTargetTime();
            f2b.c("DailyActivityPagerFragment", "checkAndEvaluate activityDayBean is " + dailyActivityDayBean + ", achieve = " + z);
            if (z) {
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.bt4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.j1();
                    }
                }, 200L);
            }
        }
    }

    public final float U0(float f) {
        return new BigDecimal(f).setScale(2, RoundingMode.DOWN).floatValue();
    }

    public final void U1() {
        this.q.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ps4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.s1((DailyActivityDetailBean) obj);
            }
        });
        this.r.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.at4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.u1((DailyActivityDetailBean) obj);
            }
        });
        this.n.p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.dt4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                this.i.z1((DailyActivityDayBean) obj);
            }
        });
        this.n.t().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.et4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.A1((Integer) obj);
            }
        });
        this.o.t().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ft4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.B1((Integer) obj);
            }
        });
        this.t.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.gt4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                this.i.C1((DailyActivityDayBean) obj);
            }
        });
        this.u.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ht4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                this.i.L1((DailyActivityDayBean) obj);
            }
        });
        this.s.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.it4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.N1((DailyActivityDetailBean) obj);
            }
        });
    }

    public final void W0() {
        this.n0.setYAxisMaximum(5.0f);
        this.n0.setYAxisMinimum(0.0f);
        this.n0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.vs4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return DailyActivityPagerFragment.s0(i, d);
            }
        });
        this.n0.setShowYAxisStartLine(true);
        this.n0.setYAxisLabelCount(2);
        if (ml0.o(getContext())) {
            this.n0.getAxisRight().setGridColor(getResources().getColor(com.heytap.health.daily.R$color.health_daily_grid_line_night, null));
        } else {
            this.n0.getAxisRight().setGridColor(getResources().getColor(com.heytap.health.daily.R$color.health_daily_grid_line, null));
        }
        this.n0.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 3.67f));
        this.n0.setXAxisTimeUnit(TimeUnit.HOUR);
        this.n0.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ws4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return d3d.e((int) ((((d * 60.0d) * 60.0d) * 1000.0d) / 3600000.0d));
            }
        });
        this.n0.setGridLinePos(new float[]{UIUtil.dip(getContext(), 20.0f), oth.e(getContext()) - UIUtil.dip(getContext(), 48.0f)});
        this.n0.setBarWidth(0.8333333f);
        this.n0.setXAxisMinimum(0.0f);
        this.n0.setXAxisMaximum(24.0f);
        this.n0.getXAxis().setLabelCount(5);
        this.n0.setRadius(3.0f);
        this.n0.setExtraTopOffset(0.0f);
        this.n0.setBarColor(this.w.a());
        this.n0.setDefaultBatHeightScale(0.0f);
        this.n0.setBarGradientColor(new GradientColor(this.w.a(), this.w.a()));
        this.n0.setVibrate(false);
        this.n0.setData(new BarData());
    }

    public final void X0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.v = (LocalDate) arguments.getSerializable("DATE");
            this.x = arguments.getInt("INDEX");
            this.w0 = (FamilyMoreDataDetailConfigBean) arguments.getSerializable("ARGUMENT_MORE_DATA_DETAIL");
            f2b.c("DailyActivityPagerFragment", "initArgument mDate = " + this.v + ", familyDetailConfig = " + this.w0);
        }
    }

    public void X1(boolean z) {
        f2b.c("DailyActivityPagerFragment", "onPageSelected selected is " + z);
        this.F = z;
        h2(this.B);
        s2(this.C);
        m2(this.D);
        p2(this.E);
        if (z) {
            Q0();
        }
    }

    public final void Y1() {
        this.G = true;
        View view = getView();
        if (this.x0 == null || view == null) {
            return;
        }
        yq4 yq4Var = new yq4(view);
        yq4Var.a(view.getContext(), (this.x0.getCurrentStep() * 1.0f) / this.x0.getTargetStep(), (this.x0.getCurrentCalorie() * 1.0f) / this.x0.getTargetCalorie(), (this.x0.getCurrentTime() * 1.0f) / this.x0.getTargetTime(), (this.x0.getCurrentActive() * 1.0f) / this.x0.getTargetActive(), this.z.floatValue(), this.A.floatValue());
        yq4Var.d();
        this.G = false;
    }

    public final void Z0() {
        a1(this.l0);
        this.l0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.zs4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return String.format(Locale.getDefault(), "%.0f", Double.valueOf(d / 1000.0d));
            }
        });
        this.l0.setBarColor(this.w.c());
        this.l0.setYAxisLabelCount(2);
        this.l0.setShowYAxisStartLine(true);
        this.l0.setDefaultBatHeightScale(0.0f);
        this.l0.setData(new BarData());
    }

    public final void Z1(View view) {
        if (view == null) {
            return;
        }
        yq4 yq4Var = new yq4(view);
        yq4Var.a(requireContext(), 0.0f, 0.0f, 0.0f, 0.0f, this.z.floatValue(), this.A.floatValue());
        yq4Var.b();
    }

    public final void a1(HealthBarChart healthBarChart) {
        healthBarChart.setXAxisTimeUnit(TimeUnit.HALF_AN_HOUR);
        healthBarChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ct4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return d3d.e((int) ((((d * 30.0d) * 60.0d) * 1000.0d) / 3600000.0d));
            }
        });
        healthBarChart.setBarWidth(0.7222222f);
        healthBarChart.setXAxisMinimum(0.0f);
        healthBarChart.setXAxisMaximum(48.0f);
        healthBarChart.getXAxis().setLabelCount(5);
        healthBarChart.setRadius(3.0f);
        healthBarChart.setYAxisMinimum(0.0f);
        if (ml0.o(getContext())) {
            healthBarChart.getAxisRight().setGridColor(getResources().getColor(com.heytap.health.daily.R$color.health_daily_grid_line_night, null));
        } else {
            healthBarChart.getAxisRight().setGridColor(getResources().getColor(com.heytap.health.daily.R$color.health_daily_grid_line, null));
        }
        healthBarChart.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        healthBarChart.setVibrate(false);
        healthBarChart.setGridLinePos(new float[]{UIUtil.dip(getContext(), 22.0f), oth.e(getContext()) - UIUtil.dip(getContext(), 61.0f)});
    }

    public void b1() {
        if (i1()) {
            this.p0.setVisibility(8);
            g0(R$id.iv_step_arrow_right).setVisibility(8);
            g0(R$id.iv_consumption_arrow_right).setVisibility(8);
        }
    }

    public final void e1() {
        a1(this.m0);
        this.m0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ys4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return this.a.k1(i, d);
            }
        });
        this.m0.setBarColor(this.w.g());
        this.m0.setYAxisLabelCount(2);
        this.m0.setShowYAxisStartLine(true);
        this.m0.setDefaultBatHeightScale(0.0f);
        this.m0.setData(new BarData());
    }

    public final void f1() {
        a1(this.o0);
        this.o0.setBarColor(this.w.e());
        this.o0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ss4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return d3d.e((int) d);
            }
        });
        this.o0.setYAxisLabelCount(2);
        this.o0.setShowYAxisStartLine(true);
        this.o0.setDefaultBatHeightScale(0.0f);
        this.o0.setData(new BarData());
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_daily_fragment_activity_pager;
    }

    public final void h2(DailyActivityDetailBean dailyActivityDetailBean) {
        if (dailyActivityDetailBean == null) {
            return;
        }
        this.B = dailyActivityDetailBean;
        TimeStampedData timeStampedDataW = this.n.w(dailyActivityDetailBean.getActives(), DailyActivityDetailViewModel.ChartType.ACTIVE);
        if (timeStampedDataW == null || timeStampedDataW.getY() <= 0.0f) {
            this.n0.setYAxisMaximum(1.176f);
        } else {
            this.n0.setYAxisMaximum(timeStampedDataW.getY() + 0.176f);
        }
        if (this.F) {
            this.n0.setBarData(dailyActivityDetailBean.getActives());
        } else {
            this.n0.setData(new BarData());
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        f2b.c("DailyActivityPagerFragment", "initData getUserVisibleHint is " + getUserVisibleHint());
        this.n = (DailyActivityDetailViewModel) ViewModelProviders.of(this).get(DailyActivityDetailViewModel.class);
        this.o = (DailyActivityDetailViewModel) ViewModelProviders.of(requireActivity()).get(DailyActivityDetailViewModel.class);
        this.p = (DailyActivityCardViewModel) ViewModelProviders.of(this).get(DailyActivityCardViewModel.class);
        if (i1()) {
            String ssoid = this.w0.getSsoid();
            this.n.u(ssoid);
            this.o.u(ssoid);
            this.p.t(ssoid);
        }
        this.n.z(this.v);
        U1();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        X0();
        this.w = new jg3(requireContext());
        this.H = g0(R$id.daily_detail_loading_layout);
        this.I = (LinearLayout) g0(R$id.health_linearlayout);
        this.L = (TextView) g0(R$id.tv_daily_detail_consumption);
        this.M = (TextView) g0(R$id.tv_daily_detail_step);
        this.Q = (TextView) g0(R$id.tv_daily_detail_sport_times);
        this.R = (TextView) g0(R$id.tv_daily_detail_exercise_time);
        this.p0 = (RecyclerView) g0(R$id.recyclerview_achievement);
        this.q0 = g0(R$id.daily_other_data_container);
        this.X = (TextView) g0(R$id.tv_step_value);
        this.W = (TextView) g0(R$id.tv_consume_value);
        this.Y = (TextView) g0(R$id.tv_act_num_value);
        this.Z = (TextView) g0(R$id.tv_daily_act_value);
        this.e0 = (TextView) g0(R$id.tv_step_value_small);
        this.d0 = (TextView) g0(R$id.tv_consume_value_small);
        this.f0 = (TextView) g0(R$id.tv_act_num_value_small);
        this.g0 = (TextView) g0(R$id.tv_daily_act_value_small);
        this.h0 = (TextView) g0(R$id.tv_daily_activity_step);
        this.i0 = (TextView) g0(R$id.tv_daily_activity_consume);
        this.j0 = (TextView) g0(R$id.tv_daily_activity_activity_times);
        this.k0 = (TextView) g0(R$id.tv_daily_activity_exercise_time);
        TextView textView = (TextView) g0(R$id.tv_daily_detail_consumption_title);
        if (fwk.K()) {
            TextView textView2 = this.i0;
            int i = R$string.health_daily_card_consumption_kilojoule;
            textView2.setText(i);
            textView.setText(i);
        } else {
            this.i0.setText(R$string.health_daily_card_consumption);
            textView.setText(R$string.health_daily_card_total_calorie);
        }
        ((CardView) g0(R$id.health_daily_activity_step_card)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jt4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.i.n1(view2);
            }
        });
        ((CardView) g0(R$id.health_daily_activity_consumption_card)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kt4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.i.o1(view2);
            }
        });
        this.l0 = (HealthBarChart) g0(R$id.view_daily_detail_consumption_chart);
        this.m0 = (HealthBarChart) g0(R$id.view_daily_detail_step_chart);
        this.n0 = (HealthBarChart) g0(R$id.view_daily_detail_sport_active_chart);
        this.o0 = (HealthBarChart) g0(R$id.view_daily_detail_exercise_time_chart);
        this.H.setVisibility(0);
        W0();
        f1();
        Z0();
        e1();
        this.H.post(new Runnable() { // from class: com.oplus.aiunit.vision.qs4
            @Override // java.lang.Runnable
            public final void run() {
                this.i.q1();
            }
        });
        this.f111r0 = (ConstraintLayout) g0(R$id.health_iv_daily_activity);
        this.s0 = (DailyActivityDrawableViewOnePlus) g0(R$id.health_iv_daily_activity_one_plus);
        n2();
        if (DailyActivityDetailActivity.B) {
            this.f111r0.setVisibility(8);
        } else {
            this.s0.setVisibility(8);
        }
        t2();
        if (hnh.m("device_bind_list").g("device_bind_support_ecg")) {
            g0(R$id.health_authentication_explanation_tv).setVisibility(0);
        }
        Z1(view);
        c1();
        b1();
        rlo.d(this, g0(R$id.lib_base_content_container));
        rlo.e(this, g0(R$id.lib_base_view_top_1));
    }

    public final /* synthetic */ void j1() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        EvaluateHelper.a.i(activity, getString(R$string.health_daily_achieve_goals));
    }

    public final /* synthetic */ String k1(int i, double d) {
        if (d < 1000.0d) {
            return d3d.e((int) d);
        }
        if (d % 1000.0d == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return d3d.e((int) Math.ceil(d / 1000.0d)) + "k";
        }
        return U0(((float) d) / 1000.0f) + "k";
    }

    public final void m2(DailyActivityDetailBean dailyActivityDetailBean) {
        if (dailyActivityDetailBean == null) {
            return;
        }
        this.D = dailyActivityDetailBean;
        if (fwk.K()) {
            for (int i = 0; i < dailyActivityDetailBean.getCalories().size(); i++) {
                dailyActivityDetailBean.getCalories().get(i).setY(fwk.v((int) r1.getY()));
            }
        }
        TimeStampedData timeStampedDataW = this.n.w(dailyActivityDetailBean.getCalories(), DailyActivityDetailViewModel.ChartType.CALORIE);
        if (timeStampedDataW == null || timeStampedDataW.getY() <= 0.0f) {
            this.l0.setYAxisMaximum(20000.0f);
            this.l0.setData(new BarData());
            return;
        }
        this.l0.setYAxisMaximum(timeStampedDataW.getY());
        if (this.F) {
            this.l0.setBarData(dailyActivityDetailBean.getCalories());
        } else {
            this.l0.setData(new BarData());
        }
    }

    public final void n2() {
        jg3 jg3Var = new jg3(this.i);
        this.h0.setTextColor(jg3Var.g());
        this.i0.setTextColor(jg3Var.c());
        this.k0.setTextColor(jg3Var.e());
        this.j0.setTextColor(jg3Var.a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        boolean userVisibleHint = getUserVisibleHint();
        f2b.c("DailyActivityPagerFragment", "onStart isUserHint is " + userVisibleHint);
        this.F = true;
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.rs4
            @Override // java.lang.Runnable
            public final void run() {
                this.i.R1();
            }
        }, userVisibleHint ? 0L : 100L);
    }

    public final void p2(DailyActivityDetailBean dailyActivityDetailBean) {
        if (dailyActivityDetailBean == null) {
            return;
        }
        this.E = dailyActivityDetailBean;
        TimeStampedData timeStampedDataW = this.n.w(dailyActivityDetailBean.getSteps(), DailyActivityDetailViewModel.ChartType.STEP);
        if (timeStampedDataW == null || timeStampedDataW.getY() <= 0.0f) {
            this.m0.setYAxisMaximum(500.0f);
            this.m0.setData(new BarData());
            return;
        }
        this.m0.setYAxisMaximum(timeStampedDataW.getY());
        if (this.F) {
            this.m0.setBarData(dailyActivityDetailBean.getSteps());
        } else {
            this.m0.setData(new BarData());
        }
    }

    public final /* synthetic */ void q1() {
        View view = this.H;
        S0((ViewGroup) view, ((ViewGroup) view).getChildAt(0));
    }

    public final /* synthetic */ void r1() {
        this.H.setVisibility(8);
    }

    public final /* synthetic */ void s1(DailyActivityDetailBean dailyActivityDetailBean) {
        f2b.o("DailyActivityPagerFragment", "update detail time observe data end");
        s2(dailyActivityDetailBean);
        this.t0 = true;
        x2();
        if (this.u0) {
            this.I.setVisibility(0);
            this.H.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.ts4
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.r1();
                }
            }, 50L);
        }
    }

    public final void s2(DailyActivityDetailBean dailyActivityDetailBean) {
        if (dailyActivityDetailBean == null) {
            return;
        }
        this.C = dailyActivityDetailBean;
        TimeStampedData timeStampedDataW = this.n.w(dailyActivityDetailBean.getTimes(), DailyActivityDetailViewModel.ChartType.TIME);
        if (timeStampedDataW == null || timeStampedDataW.getY() <= 0.0f) {
            this.o0.setYAxisMaximum(10.0f);
            this.o0.setData(new BarData());
            return;
        }
        this.o0.setYAxisMaximum(timeStampedDataW.getY());
        if (this.F) {
            this.o0.setBarData(dailyActivityDetailBean.getTimes());
        } else {
            this.o0.setData(new BarData());
        }
    }

    public final /* synthetic */ void t1() {
        this.H.setVisibility(8);
    }

    public void t2() {
        int width = ((WindowManager) this.i.getSystemService("window")).getDefaultDisplay().getWidth();
        int iE = oth.e(this.i);
        int iB = oth.b();
        if (width < 1080 || iE < iB) {
            this.y = 20;
            this.z = Float.valueOf(4.2f);
            this.A = Float.valueOf(2.25f);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f111r0.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).width = ec2.a(98);
            ((ViewGroup.MarginLayoutParams) layoutParams).height = ec2.a(98);
            this.f111r0.setLayoutParams(layoutParams);
        }
    }

    public final /* synthetic */ void u1(DailyActivityDetailBean dailyActivityDetailBean) {
        f2b.o("DailyActivityPagerFragment", "update detail active observe data end");
        h2(dailyActivityDetailBean);
        this.t0 = true;
        P0();
        if (this.u0) {
            this.H.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.xs4
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.t1();
                }
            }, 50L);
        }
    }

    public final /* synthetic */ void v1() {
        this.H.setVisibility(8);
    }

    public final void w2() {
        HealthBarChart healthBarChart = this.m0;
        if (healthBarChart == null || healthBarChart.getBarData().getEntryCount() <= 0) {
            return;
        }
        this.m0.animateY(V0(), AnimatorUtil.getCommonEasingFunc());
    }

    public final void x2() {
        HealthBarChart healthBarChart = this.o0;
        if (healthBarChart == null || healthBarChart.getBarData().getEntryCount() <= 0) {
            return;
        }
        this.o0.animateY(V0(), AnimatorUtil.getCommonEasingFunc());
    }

    public final /* synthetic */ void z1(DailyActivityDayBean dailyActivityDayBean) throws Resources.NotFoundException {
        f2b.o("DailyActivityPagerFragment", "update week observe data end");
        z2(dailyActivityDayBean);
        this.u0 = true;
        this.I.setVisibility(0);
        if (this.t0) {
            this.H.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.us4
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.v1();
                }
            }, 50L);
        }
    }

    public final void z2(DailyActivityDayBean dailyActivityDayBean) throws Resources.NotFoundException {
        v2b.e("DailyActivityPagerFragment", this.v.toString() + ", update Calorie,time,number data: " + dailyActivityDayBean.toString());
        String str = String.format(getResources().getString(R$string.health_daily_detail_sport_times_v1), Integer.valueOf(dailyActivityDayBean.getCurrentActive()), Integer.valueOf(dailyActivityDayBean.getTargetActive()));
        String str2 = String.format(getResources().getString(R$string.health_daily_detail_exercise_time_v1), Integer.valueOf(dailyActivityDayBean.getCurrentTime()), Integer.valueOf(dailyActivityDayBean.getTargetTime()));
        TextView textView = this.Q;
        DailyActivityDetailViewModel dailyActivityDetailViewModel = this.n;
        Context context = getContext();
        Resources resources = getResources();
        int i = R$color.lib_base_colorBlack;
        textView.setText(dailyActivityDetailViewModel.v(context, str, resources.getColor(i, null)));
        this.R.setText(this.n.v(getContext(), str2, getResources().getColor(i, null)));
        String quantityString = this.i.getResources().getQuantityString(R$plurals.health_daily_activity_frequency_unit, dailyActivityDayBean.getTargetActive(), Integer.valueOf(dailyActivityDayBean.getTargetActive()));
        String str3 = String.format(getString(R$string.health_daily_activity_duration_unit), Integer.valueOf(dailyActivityDayBean.getTargetTime()));
        this.Y.setText(d3d.e(dailyActivityDayBean.getCurrentActive()));
        this.Z.setText(d3d.e(dailyActivityDayBean.getCurrentTime()));
        this.f0.setText(quantityString);
        this.g0.setText(str3);
        gv4.a(requireContext(), this.q0, dailyActivityDayBean);
    }
}
