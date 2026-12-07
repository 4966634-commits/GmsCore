package com.heytap.health.main.card.common;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hkc;

/* loaded from: classes10.dex */
public abstract class HealthBaseCard extends hkc {
    public Context j;
    public FragmentActivity k;
    public MultiLayoutAdapter l;
    public int m;
    public int n;
    public View o;
    public HealthCommonCardView p;
    public HomeCardDataEnum$CardUiMode u;
    public HomeCardDataEnum$DataType v;
    public long x;
    public String i = getClass().getSimpleName();
    public boolean q = true;
    public boolean r = true;
    public CardType s = CardType.WEARABLE;
    public CardMode t = CardMode.COMMON;
    public String w = getClass().getName();

    public enum CardMode {
        DRAG,
        COMMON,
        DEVICE_BIND_RECOMMEND
    }

    public enum CardType {
        WEARABLE,
        WRONG
    }

    public interface a {
    }

    public HealthBaseCard(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        this.k = fragmentActivity;
        this.j = fragmentActivity;
        this.l = multiLayoutAdapter;
        x(l());
    }

    public final boolean A() {
        HomeCardDataEnum$DataType homeCardDataEnum$DataTypeI = i();
        return homeCardDataEnum$DataTypeI == HomeCardDataEnum$DataType.WRIST_TEMPERATURE || homeCardDataEnum$DataTypeI == HomeCardDataEnum$DataType.CARDIOVASCULAR;
    }

    @Override // com.oplus.aiunit.vision.hkc
    public int a() {
        CardMode cardMode = this.t;
        if (cardMode == CardMode.DRAG) {
            return k();
        }
        if (cardMode == CardMode.COMMON) {
            return h();
        }
        if (cardMode == CardMode.DEVICE_BIND_RECOMMEND) {
            return j();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.hkc
    public void b(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        this.m = i;
        CardMode cardMode = this.t;
        if (cardMode == CardMode.DRAG) {
            p(viewHolder, i, context);
        } else if (cardMode == CardMode.COMMON) {
            n(viewHolder, i, context);
        } else if (cardMode == CardMode.DEVICE_BIND_RECOMMEND) {
            o(viewHolder, i, context);
        }
    }

    public void d() {
    }

    public boolean e() {
        if (!this.q) {
            return false;
        }
        this.q = false;
        return true;
    }

    public HomeCardDataEnum$CardUiMode f() {
        return this.u;
    }

    public int g() {
        return AnimatorUtil.getHomeCardAnimateDur();
    }

    public int h() {
        return A() ? R$layout.health_multiline_title_card : R$layout.health_common_card;
    }

    public abstract HomeCardDataEnum$DataType i();

    public int j() {
        return R$layout.health_common_card;
    }

    public int k() {
        return R$layout.health_viewholder_data_card_two_span;
    }

    public abstract HomeCardDataEnum$CardUiMode l();

    public final /* synthetic */ void m(Context context, View view) {
        v(context);
    }

    public void n(RecyclerView.ViewHolder viewHolder, int i, final Context context) {
        f2b.c(this.i, "onCommonBindViewHolder() position = " + i + "; class = " + getClass().getSimpleName() + "; holder = " + viewHolder);
        View viewFindViewById = viewHolder.itemView.findViewById(R$id.rootView);
        this.o = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rs8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.m(context, view);
            }
        });
        HealthCommonCardView healthCommonCardView = (HealthCommonCardView) viewHolder.itemView.findViewById(R$id.health_common_card_view);
        boolean zA = A();
        if (this.p == null || zA) {
            this.p = healthCommonCardView;
        }
        if (healthCommonCardView != null) {
            healthCommonCardView.setMultilineTitle(zA);
        }
        if (s()) {
            this.p.getFrameLayout().removeAllViews();
        }
    }

    public void o(RecyclerView.ViewHolder viewHolder, int i, Context context) {
    }

    public void p(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        ((TextView) viewHolder.itemView.findViewById(R$id.card_content)).setText(context.getString(this.v.titleStrId));
    }

    public abstract void q();

    public void r() {
        if (this.l != null) {
            f2b.o(this.i, "refreshCardView position:" + this.m);
            this.l.notifyItemChanged(this.m, "");
            this.x = System.currentTimeMillis();
        }
    }

    public boolean s() {
        return true;
    }

    public void setOnCardClickedListener(a aVar) {
    }

    public void t() {
    }

    public void u() {
        this.q = true;
    }

    public abstract void v(Context context);

    public HealthBaseCard w(CardMode cardMode) {
        this.t = cardMode;
        return this;
    }

    public void x(HomeCardDataEnum$CardUiMode homeCardDataEnum$CardUiMode) {
        this.u = homeCardDataEnum$CardUiMode;
    }

    public void y(HomeCardDataEnum$DataType homeCardDataEnum$DataType) {
        this.v = homeCardDataEnum$DataType;
    }

    public void z(int i) {
        this.n = i;
    }
}
