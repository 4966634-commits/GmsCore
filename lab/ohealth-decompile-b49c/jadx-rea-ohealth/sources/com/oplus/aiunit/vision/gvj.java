package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryActivity;
import com.heytap.health.bloodoxygen.viewmodel.BloodOxygenViewModel;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.healthbase.view.HealthProgressBarView;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class gvj extends gt8 {
    public TimeStampedData A;
    public BloodOxygenViewModel B;
    public View C;
    public View D;
    public int E;
    public final Observer<TimeStampedData> F;

    public gvj(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.E = 0;
        this.F = new Observer() { // from class: com.oplus.aiunit.vision.fvj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.H((TimeStampedData) obj);
            }
        };
        F();
    }

    public final void F() {
        f2b.c("BloodOxygenCard", "fetchLastSpo2Data");
        if (this.B == null) {
            BloodOxygenViewModel bloodOxygenViewModel = (BloodOxygenViewModel) new ViewModelProvider(this.k).get(BloodOxygenViewModel.class);
            this.B = bloodOxygenViewModel;
            bloodOxygenViewModel.u().observe(this.k, this.F);
        }
        this.B.z();
        D();
    }

    public boolean G() {
        TimeStampedData timeStampedData = this.A;
        return timeStampedData == null || timeStampedData.getY() <= 0.0f;
    }

    public final /* synthetic */ void H(TimeStampedData timeStampedData) {
        this.A = timeStampedData;
        r();
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.BLOOD_OX;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        super.n(viewHolder, i, context);
        boolean zG = G();
        f2b.c("BloodOxygenCard", "onCommonBindViewHolder | isEmpty is " + zG);
        if (zG) {
            if (this.C == null) {
                View viewInflate = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_common_card_guide, (ViewGroup) this.p.getFrameLayout(), false);
                this.C = viewInflate;
                HealthProgressBarView healthProgressBarView = (HealthProgressBarView) viewInflate.findViewById(com.heytap.health.health.impl.R$id.progress_bar_view);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new b1f(70.0f, 90.0f, ContextCompat.getColor(this.C.getContext(), com.heytap.health.health.impl.R$color.health_19000000), d3d.i(70), ""));
                arrayList.add(new b1f(90.0f, 100.0f, ContextCompat.getColor(this.C.getContext(), com.heytap.health.health.impl.R$color.health_0F000000), "", d3d.i(100)));
                healthProgressBarView.setData(arrayList);
                healthProgressBarView.setIntervalPx(0);
            }
            if (this.y != 1) {
                this.p.addView(this.C);
                this.y = 1;
            }
            this.p.d(context.getString(com.heytap.health.bloodoxygen.R$string.health_blood_oxygen), context.getString(com.heytap.health.health.impl.R$string.health_common_no_data), "");
        } else {
            this.p.setDataModel(context.getString(com.heytap.health.bloodoxygen.R$string.health_blood_oxygen));
            if (this.D == null) {
                this.D = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_common_blood_oxygen_card, (ViewGroup) this.p.getFrameLayout(), false);
            }
            if (this.y != 2) {
                this.p.addView(this.D);
                this.y = 2;
            }
            TextView textView = (TextView) this.D.findViewById(com.heytap.health.health.impl.R$id.tv_cur_value);
            TextView textView2 = (TextView) this.D.findViewById(com.heytap.health.health.impl.R$id.tv_target_value);
            TextView textView3 = (TextView) this.D.findViewById(com.heytap.health.health.impl.R$id.tv_time);
            textView.setText(d3d.e((int) this.A.getY()));
            textView2.setText("%");
            HealthProgressBarView healthProgressBarView2 = (HealthProgressBarView) this.D.findViewById(com.heytap.health.health.impl.R$id.progress_bar_view);
            healthProgressBarView2.setDrawCursor(true);
            healthProgressBarView2.setIntervalPx(0);
            healthProgressBarView2.setCursorColor(ContextCompat.getColor(context, com.heytap.health.base.R$color.lib_base_colorBlack));
            healthProgressBarView2.setCurSorType(HealthProgressBarView.CurSorType.TRULY);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new b1f(70.0f, 89.0f, ContextCompat.getColor(this.D.getContext(), this.A.getY() < 90.0f ? com.heytap.health.health.impl.R$color.health_FFEC3E3E : com.heytap.health.health.impl.R$color.health_19000000), d3d.i(70), ""));
            arrayList2.add(new b1f(90.0f, 100.0f, ContextCompat.getColor(this.D.getContext(), this.A.getY() >= 90.0f ? com.heytap.health.health.impl.R$color.health_FF266BF5 : com.heytap.health.health.impl.R$color.health_0F000000), "", d3d.i(100)));
            healthProgressBarView2.setData(arrayList2, this.A.getY());
            if (this.E == 0) {
                healthProgressBarView2.animateY();
                this.E++;
            }
            this.p.f(textView3, this.A.getTimestamp());
        }
        this.p.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_icon_spo2);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        boolean zB = B();
        f2b.o("BloodOxygenCard", "refresh start! canRefresh is " + zB);
        if (zB) {
            F();
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void r() {
        super.r();
        f2b.c("BloodOxygenCard", "refreshCardView");
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        at.c(this.k, new Intent(this.j, (Class<?>) BloodOxygenHistoryActivity.class), this.p);
    }
}
