package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.relax.Relax;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.relax.ui.RelaxActivity;
import com.heytap.health.relax.viewModel.RelaxCardViewModel;
import com.heytap.health.relax.viewModel.RelaxStoreViewModel;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class csg extends gt8 {
    public xfl A;
    public RelaxCardViewModel B;
    public List<Relax> C;
    public View D;
    public View E;
    public TextView F;
    public TextView G;
    public TextView H;
    public TextView I;
    public final Observer<List<Relax>> L;

    public class a extends xfl {
        public a(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(@NonNull yfl yflVar) {
            rtg.c("RelaxCard", "prepareFetchData:" + this.c);
            if (d(this.c)) {
                csg.this.C = new ArrayList();
            } else {
                LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.c), ZoneId.systemDefault());
                csg.this.H(LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            }
        }
    }

    public csg(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.C = new ArrayList();
        this.L = new Observer() { // from class: com.oplus.aiunit.vision.bsg
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.K((List) obj);
            }
        };
        f2b.c("RelaxCard", "RelaxCard");
        I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(List list) {
        f2b.c("RelaxCard", "mCardDataObserver size is " + list.size());
        this.C.clear();
        this.C.addAll(list);
        if (this.C.isEmpty()) {
            return;
        }
        r();
    }

    public final void H(long j, long j2) {
        this.B.r(j, j2);
    }

    public final void I() {
        f2b.c("RelaxCard", "initStoreViewModel");
        if (this.A == null) {
            this.A = new a(this.k).k(DataModel.LAST);
        }
        if (this.B == null) {
            RelaxCardViewModel relaxCardViewModel = (RelaxCardViewModel) new ViewModelProvider(this.k).get(RelaxCardViewModel.class);
            this.B = relaxCardViewModel;
            relaxCardViewModel.s().observe(this.k, this.L);
        }
        this.A.f(RelaxStoreViewModel.class);
        D();
    }

    public boolean J() {
        return bwa.a(this.C);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.RELAX;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        super.n(viewHolder, i, context);
        boolean zJ = J();
        f2b.c("RelaxCard", "onCommonBindViewHolder isEmpty is " + zJ + " mCurrentViewType is " + this.y);
        if (zJ) {
            this.p.d(context.getString(com.heytap.health.relax.R$string.health_relax), context.getString(com.heytap.health.health.impl.R$string.health_common_no_data), "");
            if (this.D == null) {
                this.D = LayoutInflater.from(context).inflate(com.heytap.health.relax.R$layout.health_relax_card_gudie, (ViewGroup) this.p.getFrameLayout(), false);
            }
            if (this.y != 1) {
                this.p.addView(this.D);
                this.y = 1;
            }
        } else {
            this.p.setDataModel(context.getString(com.heytap.health.relax.R$string.health_relax));
            Relax relax = this.C.get(0);
            if (this.E == null) {
                View viewInflate = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_common_relax_card, (ViewGroup) this.p.getFrameLayout(), false);
                this.E = viewInflate;
                this.F = (TextView) viewInflate.findViewById(com.heytap.health.health.impl.R$id.tv_health_relax_card_name);
                this.G = (TextView) this.E.findViewById(com.heytap.health.health.impl.R$id.tv_health_relax_card_duration);
                this.H = (TextView) this.E.findViewById(com.heytap.health.health.impl.R$id.tv_health_relax_card_date);
                this.I = (TextView) this.E.findViewById(com.heytap.health.health.impl.R$id.tv_time);
            }
            this.F.setText(gtg.e(relax.getType(), relax.getSubType()));
            this.G.setText(gtg.b(relax.getRelaxDuration()));
            this.H.setText(this.p.a(relax.getStartTimestamp(), false));
            this.p.f(this.I, relax.getStartTimestamp());
            if (this.y != 2) {
                this.p.addView(this.E);
                this.y = 2;
            }
        }
        this.p.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_icon_relax);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        boolean zB = B();
        f2b.o("RelaxCard", "refresh start! canRefresh is " + zB);
        if (zB) {
            I();
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        at.c(this.k, new Intent(this.j, (Class<?>) RelaxActivity.class), this.p);
    }
}
