package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.core.provider.ProviderConstant;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import com.heytap.health.daily.ui.DailyActivityDetailActivity;
import com.heytap.health.daily.view.drawable.DailyActivityDrawableViewOnePlus;
import com.heytap.health.daily.viewmodel.DailyActStoreViewModel;
import com.heytap.health.daily.viewmodel.DailyActivityCardViewModel;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import java.lang.ref.WeakReference;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/* loaded from: classes10.dex */
public class vq4 extends gt8 {
    public DailyActivityDayBean A;
    public TextView B;
    public TextView C;
    public TextView D;
    public TextView E;
    public b<Object> F;
    public int G;
    public int H;
    public int I;
    public int L;
    public int M;
    public int Q;
    public boolean R;
    public long W;
    public ConstraintLayout X;
    public TextView Y;
    public TextView Z;
    public TextView d0;
    public TextView e0;
    public TextView f0;
    public TextView g0;
    public TextView h0;
    public TextView i0;
    public Float j0;
    public Float k0;
    public xfl l0;
    public DailyActivityCardViewModel m0;
    public yq4 n0;
    public View o0;
    public boolean p0;
    public int q0;

    /* renamed from: r0, reason: collision with root package name */
    public final Observer<DailyActivityDayBean> f133r0;

    public class a extends xfl {
        public a(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(@NonNull yfl yflVar) {
            f2b.o("DailyActCard", "prepareFetchData: " + this.c);
            if (d(this.c)) {
                vq4 vq4Var = vq4.this;
                vq4Var.A = vq4Var.m0.u();
                vq4.this.r();
            } else {
                vq4.this.R = i();
                vq4.this.W = this.c;
                vq4.this.P(this.c);
            }
        }
    }

    public static class b<T> extends OLiveData<T> {
        public final c k;
        public final Context l;

        public b(Context context, vq4 vq4Var) {
            this.k = new c(new Handler(), vq4Var);
            this.l = context.getApplicationContext();
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            f2b.c("DailyActCard", "onActive");
            this.l.getContentResolver().registerContentObserver(Uri.parse(ProviderConstant.SPORT_URI), true, this.k);
        }

        @Override // androidx.lifecycle.LiveData
        public void onInactive() {
            super.onInactive();
            f2b.c("DailyActCard", "onInactive");
            this.l.getContentResolver().unregisterContentObserver(this.k);
        }
    }

    public static class c extends ContentObserver {
        public final WeakReference<vq4> a;

        public c(Handler handler, vq4 vq4Var) {
            super(handler);
            this.a = new WeakReference<>(vq4Var);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            vq4 vq4Var = this.a.get();
            int iP = hnh.l().p("daily_step_sport_mode", -2);
            if (vq4Var != null) {
                boolean unused = vq4Var.R;
            }
            f2b.c("DailyActCard", "onChange: refreshCardView_  sportMode is " + iP);
        }
    }

    public vq4(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.G = 0;
        this.H = 0;
        this.I = 8000;
        this.L = 300;
        this.M = 12;
        this.Q = 30;
        this.W = System.currentTimeMillis();
        this.j0 = Float.valueOf(4.67f);
        this.k0 = Float.valueOf(0.0f);
        this.p0 = false;
        this.q0 = 0;
        this.f133r0 = new Observer() { // from class: com.oplus.aiunit.vision.uq4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.L((DailyActivityDayBean) obj);
            }
        };
        f2b.c("DailyActCard", "DailyActCard create _ ");
        b<Object> bVar = new b<>(fragmentActivity, this);
        this.F = bVar;
        bVar.onActive();
        M();
    }

    private void M() {
        if (this.m0 == null) {
            DailyActivityCardViewModel dailyActivityCardViewModel = (DailyActivityCardViewModel) new ViewModelProvider(this.k).get(DailyActivityCardViewModel.class);
            this.m0 = dailyActivityCardViewModel;
            dailyActivityCardViewModel.s().observe(this.k, this.f133r0);
        }
        if (this.l0 == null) {
            this.l0 = new a(this.k);
        }
        this.l0.f(DailyActStoreViewModel.class);
        D();
    }

    private void N() {
        jg3 jg3Var = new jg3(this.j);
        this.B.setTextColor(jg3Var.g());
        this.C.setTextColor(jg3Var.c());
        this.E.setTextColor(jg3Var.e());
        this.D.setTextColor(jg3Var.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(long j) {
        f2b.o("DailyActCard", "updateData start!");
        this.m0.y(LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate());
    }

    public final /* synthetic */ void L(DailyActivityDayBean dailyActivityDayBean) {
        f2b.o("DailyActCard", "dayBeanObserver");
        this.A = dailyActivityDayBean;
        this.G = dailyActivityDayBean.getCurrentStep();
        this.H = fwk.e(dailyActivityDayBean.getCurrentCalorie());
        this.I = dailyActivityDayBean.getTargetStep();
        this.L = fwk.e(dailyActivityDayBean.getTargetCalorie());
        this.M = dailyActivityDayBean.getTargetActive();
        this.Q = dailyActivityDayBean.getTargetTime();
        this.p0 = true;
        v2b.e("DailyActCard", "mCurrentStep:" + this.G + " mCurrentCalorie:" + this.H + " mCurrentActive:" + this.A.getCurrentActive() + " mCurrentTime:" + this.A.getCurrentTime());
        f2b.c("DailyActCard", "mCurrentStep:" + this.G + " mCurrentCalorie:" + this.H + " mCurrentActive:" + this.A.getCurrentActive() + " mCurrentTime:" + this.A.getCurrentTime());
        v2b.e("DailyActCard", "mTargetStep:" + this.I + " mTargetCalorie:" + this.L + " mTargetActive:" + this.M + " mTargetTime:" + this.Q);
        f2b.c("DailyActCard", "mTargetStep:" + this.I + " mTargetCalorie:" + this.L + " mTargetActive:" + this.M + " mTargetTime:" + this.Q);
        r();
    }

    public void O() {
        int iE = oth.e(this.j);
        int iB = oth.b();
        if (((WindowManager) this.j.getSystemService("window")).getDefaultDisplay().getWidth() < 1080 || iE < iB) {
            this.j0 = Float.valueOf(4.2f);
            this.k0 = Float.valueOf(2.25f);
            this.Y.setTextSize(20.0f);
            this.Z.setTextSize(20.0f);
            this.d0.setTextSize(20.0f);
            this.e0.setTextSize(20.0f);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.C.getLayoutParams();
            layoutParams.setMarginStart(ec2.a(75));
            this.C.setLayoutParams(layoutParams);
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.X.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = ec2.a(98);
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = ec2.a(98);
            this.X.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.DAILY_ACTIVITY;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_ONE_LINE_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) throws Resources.NotFoundException {
        int i2;
        int i3;
        int currentActive;
        int currentTime;
        String string;
        super.n(viewHolder, i, context);
        f2b.o("DailyActCard", "DailyActCard onCommonBindViewHolder start!");
        if (this.A == null) {
            this.A = this.m0.u();
        }
        this.p.setDataModel(context.getString(com.heytap.health.daily.R$string.health_daily_activity));
        this.p.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_daily_icon);
        this.p.setExtendStr(this.p.a(this.W, true));
        if (this.o0 == null) {
            f2b.c("DailyActCard", "initView");
            View viewInflate = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_common_daily_activity_card, (ViewGroup) this.p.getFrameLayout(), false);
            this.o0 = viewInflate;
            this.B = (TextView) viewInflate.findViewById(com.heytap.health.health.impl.R$id.tv_daily_activity_step);
            this.C = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_daily_activity_consume);
            this.D = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_daily_activity_activity_times);
            this.E = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_daily_activity_exercise_time);
            this.X = (ConstraintLayout) this.o0.findViewById(com.heytap.health.health.impl.R$id.health_iv_daily_activity);
            this.Y = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_step_value);
            this.f0 = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_step_value_small);
            this.Z = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_daily_act_value);
            this.g0 = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_daily_act_value_small);
            this.d0 = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_consume_value);
            this.h0 = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_consume_value_small);
            this.e0 = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_act_num_value);
            this.i0 = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_act_num_value_small);
            this.p.setCustomHeight(FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE);
            O();
            this.n0 = new yq4(this.X);
            this.p.addView(this.o0);
        }
        this.C = (TextView) this.o0.findViewById(com.heytap.health.health.impl.R$id.tv_daily_activity_consume);
        if (fwk.K()) {
            this.C.setText(com.heytap.health.daily.R$string.health_daily_card_consumption_kilojoule);
        } else {
            this.C.setText(com.heytap.health.daily.R$string.health_daily_card_consumption);
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) this.o0.findViewById(com.heytap.health.health.impl.R$id.cl_common);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) this.o0.findViewById(com.heytap.health.health.impl.R$id.cl_un_bind);
        DailyActivityDrawableViewOnePlus dailyActivityDrawableViewOnePlus = (DailyActivityDrawableViewOnePlus) this.o0.findViewById(com.heytap.health.health.impl.R$id.health_iv_daily_activity_one_plus);
        boolean z = this.p0 && this.q0 == 0;
        N();
        dailyActivityDrawableViewOnePlus.init();
        dailyActivityDrawableViewOnePlus.setVisibility(8);
        this.X.setVisibility(0);
        this.n0.a(this.j, (this.G * 1.0f) / this.I, (this.H * 1.0f) / this.L, (this.A.getCurrentTime() * 1.0f) / this.Q, (this.A.getCurrentActive() * 1.0f) / this.M, this.j0.floatValue(), this.k0.floatValue());
        if (z) {
            this.n0.d();
            this.q0++;
            this.p0 = false;
        } else {
            this.n0.b();
        }
        int i4 = this.I;
        if (i4 != 0) {
            int i5 = this.G;
            i2 = (i5 * 100) / i4;
            this.Y.setText(d3d.e(i5));
            if (bra.i()) {
                Resources resources = this.j.getResources();
                int i6 = com.heytap.health.daily.R$plurals.health_daily_activity_step_unit;
                int i7 = this.I;
                this.f0.setText(resources.getQuantityString(i6, i7, Integer.valueOf(i7)));
            } else {
                this.f0.setText(d3d.e(this.I));
            }
        } else {
            i2 = 0;
        }
        int i8 = this.L;
        if (i8 != 0) {
            int i9 = this.H;
            i3 = (i9 * 100) / i8;
            this.d0.setText(d3d.e(i9));
            if (fwk.K()) {
                Resources resources2 = context.getResources();
                int i10 = com.heytap.health.daily.R$plurals.health_daily_activity_kilojoule;
                int i11 = this.L;
                string = resources2.getQuantityString(i10, i11, Integer.valueOf(i11));
            } else {
                string = context.getString(com.heytap.health.daily.R$string.health_daily_activity_consumption_unit, Integer.valueOf(this.L));
            }
            this.h0.setText(string);
        } else {
            i3 = 0;
        }
        if (this.M != 0) {
            currentActive = (this.A.getCurrentActive() * 100) / this.M;
            this.e0.setText(d3d.e(this.A.getCurrentActive()));
            Resources resources3 = this.j.getResources();
            int i12 = com.heytap.health.daily.R$plurals.health_daily_activity_frequency_unit;
            int i13 = this.M;
            this.i0.setText(resources3.getQuantityString(i12, i13, Integer.valueOf(i13)));
        } else {
            currentActive = 0;
        }
        if (this.Q != 0) {
            currentTime = (this.A.getCurrentTime() * 100) / this.Q;
            this.Z.setText(d3d.e(this.A.getCurrentTime()));
            this.g0.setText(String.format(this.j.getString(com.heytap.health.daily.R$string.health_daily_activity_duration_unit), Integer.valueOf(this.Q)));
        } else {
            currentTime = 0;
        }
        f2b.c("DailyActCard", "onCommonBindViewHolder activePercent = " + currentActive + ", calPercent = " + i3 + ", stepPercent = " + i2 + ",durationPercent = " + currentTime + " startAnimation is " + z);
        constraintLayout.setVisibility(0);
        constraintLayout2.setVisibility(8);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        boolean zB = B();
        f2b.o("DailyActCard", "DailyActCard refresh start! canRefresh is " + zB);
        if (zB) {
            M();
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void r() {
        super.r();
        f2b.c("DailyActCard", "refreshCardView");
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        at.c(this.k, new Intent(this.k, (Class<?>) DailyActivityDetailActivity.class), this.p);
    }
}
