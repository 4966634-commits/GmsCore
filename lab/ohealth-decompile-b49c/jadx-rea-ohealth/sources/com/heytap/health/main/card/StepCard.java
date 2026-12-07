package com.heytap.health.main.card;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.support.v4.app.ActivityOptionsCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.core.provider.ProviderConstant;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import com.heytap.health.daily.viewmodel.DailyActivityCardViewModel;
import com.heytap.health.health.impl.R$drawable;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.impl.R$plurals;
import com.heytap.health.health.impl.R$string;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.main.viewmodel.StepViewModel;
import com.heytap.health.sport.view.StepCardProgressView;
import com.heytap.health.sport.viewmodel.StepStoreViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.at;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gt8;
import com.oplus.aiunit.vision.gua;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import java.time.LocalDate;

/* loaded from: classes10.dex */
public class StepCard extends gt8 implements LifecycleEventObserver {
    public long A;
    public long B;
    public long C;
    public SportDataStat D;
    public long E;
    public xfl F;
    public StepViewModel G;
    public DailyActivityCardViewModel H;
    public View I;
    public final Observer<String> L;
    public final Observer<DailyActivityDayBean> M;
    public final b Q;

    public class a extends xfl {
        public a(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(@NonNull yfl yflVar) {
            StepCard.this.E = this.c;
            f2b.o("StepCard", "prepareFetchData:" + this.c);
            if (i()) {
                StepCard.this.U();
                if (StepCard.this.G == null) {
                    StepCard.this.G = (StepViewModel) new ViewModelProvider(this.f).get(StepViewModel.class);
                    StepCard.this.G.n().removeObservers(this.f);
                }
                StepCard.this.G.n().observe(this.f, StepCard.this.L);
                StepCard.this.G.o();
            } else if (yflVar.b() == null || !(yflVar.b() instanceof SportDataStat)) {
                StepCard.this.V(null);
            } else {
                StepCard.this.V((SportDataStat) yflVar.b());
            }
            StepCard.this.r();
        }
    }

    public class b extends ContentObserver {
        public b(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            f2b.o("StepCard", "provider change, call update data");
            super.onChange(z);
            StepCard.this.U();
            StepCard.this.r();
        }
    }

    public StepCard(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.B = DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT;
        this.E = System.currentTimeMillis();
        this.L = new Observer() { // from class: com.oplus.aiunit.vision.s7l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Q((String) obj);
            }
        };
        this.M = new Observer() { // from class: com.oplus.aiunit.vision.t7l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.R((DailyActivityDayBean) obj);
            }
        };
        this.Q = new b(new Handler());
        f2b.c("StepCard", "StepCard");
        if (this.l != null) {
            gua.b(fragmentActivity.getLifecycle(), this);
            O();
        }
    }

    private void O() {
        if (this.F == null) {
            this.F = new a(this.k);
        }
        this.F.f(StepStoreViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(DailyActivityDayBean dailyActivityDayBean) {
        f2b.c("StepCard", "mDayBeanObserver() called dailyActivityDayBean: " + dailyActivityDayBean);
        this.A = (long) dailyActivityDayBean.getCurrentStep();
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (this.H == null) {
            DailyActivityCardViewModel dailyActivityCardViewModel = (DailyActivityCardViewModel) new ViewModelProvider(this.k).get(DailyActivityCardViewModel.class);
            this.H = dailyActivityCardViewModel;
            dailyActivityCardViewModel.s().observe(this.k, this.M);
        }
        this.H.y(LocalDate.now());
    }

    public final String N(long j, long j2) {
        long j3 = j2 - j;
        return !w45.l(w45.g(this.E), LocalDate.now()) ? this.p.a(this.E, true) : j3 >= 0 ? this.p.getResources().getQuantityString(R$plurals.health_step_card_desc_diff, (int) j3, Long.valueOf(j3)) : this.p.getContext().getString(R$string.health_step_card_step_has_reached_goal);
    }

    public final void P() {
        SportDataStat sportDataStat;
        U();
        if (this.A >= this.B) {
            hnh.m("step_card_details_stat").A("home_punch_btn_status", System.currentTimeMillis());
        }
        if (this.A <= 0 && this.C > 0 && (sportDataStat = this.D) != null) {
            this.A = sportDataStat.getTotalSteps();
            this.B = this.D.getCurrentDayStepsGoal();
        }
        if (com.heytap.health.base.resposiveui.config.a.m(this.k).p().getValue() == NearUIConfig.Status.UNFOLD) {
            u1.c().a("/step/StepHistoryActivity").withInt("step", (int) this.A).withInt("stepGoal", (int) this.B).navigation(this.k);
            f2b.c("StepCard", " 开始跳转111");
        } else {
            ActivityOptionsCompat activityOptionsCompatA = at.a(this.k, this.p);
            u1.c().a("/step/StepHistoryActivity").withString("CUS_TRANSITION_NAME", this.p.getTransitionName()).withOptionsCompat(ActivityOptionsCompat.fromBundle(activityOptionsCompatA != null ? activityOptionsCompatA.toBundle() : null)).withInt("step", (int) this.A).withInt("stepGoal", (int) this.B).navigation(this.k);
            f2b.c("StepCard", " 开始跳转222");
        }
    }

    public final /* synthetic */ void Q(String str) {
        f2b.o("StepCard", "step goal: " + str);
        this.B = str != null ? Long.parseLong(str) : DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT;
        r();
    }

    public final void S(View view, long j, long j2) {
        T(view);
        ((TextView) view.findViewById(R$id.step_number)).setText(d3d.f(j));
        ((TextView) view.findViewById(R$id.goal)).setText(d3d.f(j2));
        ((StepCardProgressView) view.findViewById(R$id.progress_view)).setData((int) j, (int) j2);
    }

    public final void T(View view) {
        view.findViewById(R$id.step_text_no_data).setVisibility(8);
        view.findViewById(R$id.go_authorize).setVisibility(8);
        view.findViewById(R$id.step_number).setVisibility(0);
        view.findViewById(R$id.tv_desc).setVisibility(0);
        view.findViewById(R$id.progress_view).setVisibility(0);
    }

    public void V(SportDataStat sportDataStat) {
        this.D = sportDataStat;
        long totalSteps = sportDataStat != null ? sportDataStat.getTotalSteps() : 0L;
        this.A = totalSteps;
        this.C = totalSteps;
        this.B = sportDataStat != null ? sportDataStat.getCurrentDayStepsGoal() : 0L;
        f2b.c("StepCard", "updateData :" + this.A + Consistents.CONTACT_DOS + this.B);
        v2b.e("StepCard", "updateData :" + this.A + Consistents.CONTACT_DOS + this.B);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.STEP;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        super.n(viewHolder, i, context);
        f2b.c("StepCard", "onCommonBindViewHolder mCurrentViewType is " + this.y);
        long j = this.E;
        if (j <= 0 || j > System.currentTimeMillis() + 31536000000L) {
            this.E = System.currentTimeMillis();
        }
        this.p.setDataModel(context.getString(com.heytap.health.daily.R$string.health_daily_step_count));
        this.p.setTitleIcon(R$drawable.health_icon_step);
        if (this.I == null) {
            this.I = LayoutInflater.from(context).inflate(R$layout.health_common_daily_step_card, (ViewGroup) this.p.getFrameLayout(), false);
        }
        if (this.y != 2) {
            this.p.addView(this.I);
            this.y = 2;
        }
        this.p.f(null, -1L);
        S(this.I, this.A, this.B);
        ((TextView) this.I.findViewById(R$id.tv_desc)).setText(N(this.A, this.B));
        d();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        f2b.c("StepCard", "onStateChanged :" + event);
        if (event == Lifecycle.Event.ON_RESUME) {
            this.k.getContentResolver().registerContentObserver(Uri.parse(ProviderConstant.SPORT_URI), true, this.Q);
        } else if (event == Lifecycle.Event.ON_STOP) {
            this.k.getContentResolver().unregisterContentObserver(this.Q);
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        f2b.o("StepCard", "refresh start! canRefresh is ");
        O();
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        P();
    }
}
