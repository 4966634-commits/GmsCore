package com.oplus.aiunit.vision;

import android.content.Context;
import android.support.v4.app.ActivityOptionsCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.cardiovascular.viewmodel.CardiovascularCardViewModel;
import com.heytap.health.health.cardiovascular.CardiovascularService;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.main.card.common.HealthCommonCardView;

/* loaded from: classes10.dex */
public class iy2 extends gt8 {
    public AssessmentRecord A;
    public CardiovascularCardViewModel B;
    public View C;
    public final int D;

    public iy2(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.D = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_title;
        f2b.c("CardiovascularCard", "CardiovascularCard");
        E();
    }

    public final void E() {
        if (this.B == null) {
            CardiovascularCardViewModel cardiovascularCardViewModel = (CardiovascularCardViewModel) new ViewModelProvider(this.k).get(CardiovascularCardViewModel.class);
            this.B = cardiovascularCardViewModel;
            cardiovascularCardViewModel.r().removeObservers(this.k);
        }
        this.B.r().observe(this.k, new Observer() { // from class: com.oplus.aiunit.vision.hy2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.G((AssessmentRecord) obj);
            }
        });
        this.B.p();
    }

    public boolean F() {
        return this.A == null;
    }

    public void G(AssessmentRecord assessmentRecord) {
        this.A = assessmentRecord;
        f2b.c("CardiovascularCard", "updateData");
        r();
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.CARDIOVASCULAR;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        HealthCommonCardView healthCommonCardView = this.p;
        super.n(viewHolder, i, context);
        HealthCommonCardView healthCommonCardView2 = this.p;
        if (healthCommonCardView != healthCommonCardView2) {
            this.C = null;
        }
        healthCommonCardView2.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_icon_cardiovascular);
        if (F()) {
            this.p.e(context.getString(this.D), context.getString(com.heytap.health.health.impl.R$string.health_common_no_data), "", false);
        } else {
            boolean zH3 = ((CardiovascularService) u1.c().a("/cardiovascular/CardiovascularService").navigation()).H3(this.A);
            this.p.e(context.getString(this.D), zH3 ? context.getResources().getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_card_risk) : context.getResources().getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_card_no_risk), this.p.a(this.A.getEndTimestamp(), false), false);
        }
        if (this.C == null) {
            this.C = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_cardiovascular_card_guide, (ViewGroup) this.p.getFrameLayout(), false);
        }
        if (this.C.getParent() != this.p.getFrameLayout()) {
            this.p.addView(this.C);
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void p(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        super.p(viewHolder, i, context);
        ((TextView) viewHolder.itemView.findViewById(com.heytap.health.health.impl.R$id.card_content)).setText(context.getString(this.D));
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        boolean zB = B();
        f2b.o("CardiovascularCard", "refresh start! canRefresh is " + zB);
        if (zB) {
            E();
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        if (context == null) {
            return;
        }
        ActivityOptionsCompat activityOptionsCompatA = at.a(this.k, this.p);
        u1.c().a("/cardiovascular/CardiovascularRecordsActivity").withString("CUS_TRANSITION_NAME", this.p.getTransitionName()).withOptionsCompat(ActivityOptionsCompat.fromBundle(activityOptionsCompatA != null ? activityOptionsCompatA.toBundle() : null)).navigation(context);
    }
}
