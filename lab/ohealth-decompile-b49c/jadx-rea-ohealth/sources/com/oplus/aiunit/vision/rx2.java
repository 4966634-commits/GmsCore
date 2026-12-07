package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.homecard.constant.HomeCardDataEnum$SpanNum;
import com.heytap.health.homecard.constant.HomeCardDataEnum$TextOneSpanStyle;
import com.heytap.health.homecard.recycle.HomeCardAdapter;
import com.heytap.health.homecard.viewholder.HomeCardViewHolder;
import com.heytap.health.main.card.common.HealthBaseCard;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class rx2 implements bha {
    public HomeCardAdapter a;
    public List<HealthBaseCard> b;
    public HealthBaseCard c = new g7n(HomeCardDataEnum$TextOneSpanStyle.CONTENT);
    public HealthBaseCard d = new g7n(HomeCardDataEnum$TextOneSpanStyle.SECOND_CONTENT);
    public cw2<HealthBaseCard> e = new cw2<>();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HomeCardDataEnum$CardUiMode.values().length];
            a = iArr;
            try {
                iArr[HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[HomeCardDataEnum$CardUiMode.CARD_ONE_LINE_FOLLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[HomeCardDataEnum$CardUiMode.CARD_ONE_LINE_NOT_FOLLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public rx2(HomeCardAdapter homeCardAdapter) {
        this.a = homeCardAdapter;
        this.b = homeCardAdapter.s();
    }

    public final void A(int i, int i2) {
        while (i < i2) {
            HealthBaseCard healthBaseCard = this.b.get(i);
            int i3 = a.a[healthBaseCard.f().ordinal()];
            if (i3 == 3) {
                healthBaseCard.x(HomeCardDataEnum$CardUiMode.CARD_ONE_LINE_FOLLOWED);
            } else if (i3 == 4) {
                healthBaseCard.x(HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED);
            }
            i++;
        }
    }

    public final void B(RecyclerView recyclerView) {
        int iL = l(recyclerView);
        A(0, iL);
        C(iL + 2, this.a.s().size());
    }

    public final void C(int i, int i2) {
        while (i < i2) {
            HealthBaseCard healthBaseCard = this.b.get(i);
            int i3 = a.a[healthBaseCard.f().ordinal()];
            if (i3 == 1) {
                healthBaseCard.x(HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED);
            } else if (i3 == 2) {
                healthBaseCard.x(HomeCardDataEnum$CardUiMode.CARD_ONE_LINE_NOT_FOLLOWED);
            }
            i++;
        }
    }

    @Override // com.oplus.aiunit.vision.bha
    public boolean a(RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
        f2b.c("CardSwapManager", "onViewHolderMove:" + viewHolder.getAdapterPosition() + ",target position:" + viewHolder2.getAdapterPosition());
        if (!(viewHolder instanceof HomeCardViewHolder) || !(viewHolder2 instanceof HomeCardViewHolder)) {
            return false;
        }
        HomeCardViewHolder homeCardViewHolder = (HomeCardViewHolder) viewHolder2;
        if (homeCardViewHolder.G() == HomeCardDataEnum$CardUiMode.TEXT_ONE_LINE) {
            z(recyclerView, (HomeCardViewHolder) viewHolder, homeCardViewHolder);
        } else {
            HomeCardViewHolder homeCardViewHolder2 = (HomeCardViewHolder) viewHolder;
            if (i(recyclerView, homeCardViewHolder2, homeCardViewHolder)) {
                if (r(homeCardViewHolder2, homeCardViewHolder)) {
                    x(homeCardViewHolder2, homeCardViewHolder);
                } else {
                    w(recyclerView, homeCardViewHolder2, homeCardViewHolder);
                }
            }
        }
        f(recyclerView, viewHolder.getAdapterPosition(), viewHolder2.getAdapterPosition());
        B(recyclerView);
        return true;
    }

    @Override // com.oplus.aiunit.vision.bha
    public void b(@Nullable RecyclerView.ViewHolder viewHolder, int i) {
        if (i != 2 || viewHolder == null) {
            return;
        }
        t(viewHolder.itemView);
    }

    @Override // com.oplus.aiunit.vision.bha
    public void c(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
    }

    @Override // com.oplus.aiunit.vision.bha
    public void d(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        f2b.c("CardSwapManager", "onViewHolderAniEnd");
        e();
        u(viewHolder.itemView);
    }

    public final void e() {
        if (p(this.a.s())) {
            return;
        }
        dw2 dw2Var = new dw2();
        if (dw2Var.e(this.a.s(), true).size() == 0) {
            this.a.s().add(1, this.c);
            this.a.notifyItemInserted(1);
        } else if (dw2Var.e(this.a.s(), false).size() == 0) {
            this.a.s().add(this.a.s().size(), this.d);
            HomeCardAdapter homeCardAdapter = this.a;
            homeCardAdapter.notifyItemInserted(homeCardAdapter.s().size());
        }
    }

    public final void f(RecyclerView recyclerView, int i, int i2) {
        this.a.s().size();
        l(recyclerView);
        g(recyclerView, i, i2, true);
    }

    public final void g(RecyclerView recyclerView, int i, int i2, boolean z) {
        int i3;
        if (recyclerView.findViewHolderForAdapterPosition(k(recyclerView, 0, this.a.s().size())) == null || bwa.a(j())) {
            return;
        }
        int iM = m(recyclerView, 1, this.a.s().size());
        int[] iArrE = this.e.e(this.b, iM, i < i2);
        if (this.e.g(this.b, iArrE)) {
            f2b.c("CardSwapManager", "splitPos:" + iM + ",emptyPos:" + iArrE[0] + ",toSwapPos:" + iArrE[1]);
            int i4 = iArrE[0];
            if (i4 >= iM || (i3 = iArrE[1]) >= iM) {
                return;
            }
            Collections.swap(this.b, i4, i3);
            this.a.notifyItemMoved(iArrE[0], iArrE[1]);
        }
    }

    public final int h(RecyclerView recyclerView, HomeCardViewHolder homeCardViewHolder, HomeCardViewHolder homeCardViewHolder2) {
        HomeCardViewHolder homeCardViewHolder3;
        int iMin = Math.min(Math.max(homeCardViewHolder2.getAdapterPosition(), 1), this.a.s().size() - 1);
        if (homeCardViewHolder2.G() == HomeCardDataEnum$CardUiMode.TEXT_ONE_LINE && (homeCardViewHolder2.H() instanceof g7n)) {
            if (homeCardViewHolder2.getAdapterPosition() >= 1 && homeCardViewHolder2.getAdapterPosition() < this.a.s().size() - 1) {
                if (((g7n) homeCardViewHolder2.H()).B() == HomeCardDataEnum$TextOneSpanStyle.TIPS) {
                    f2b.g("CardSwapManager", "========  swap with tips =============");
                    if (homeCardViewHolder.getAdapterPosition() < homeCardViewHolder2.getAdapterPosition()) {
                        f2b.o("CardSwapManager", "你现在拖动的是已关注数据");
                        return homeCardViewHolder2.getAdapterPosition() - 1;
                    }
                    HomeCardViewHolder homeCardViewHolder4 = (HomeCardViewHolder) recyclerView.findViewHolderForAdapterPosition(Math.max(0, homeCardViewHolder2.getAdapterPosition() - 1));
                    if (homeCardViewHolder4 == null) {
                        return -1;
                    }
                    if (s(homeCardViewHolder4.H())) {
                        y(homeCardViewHolder, homeCardViewHolder4);
                        f2b.o("CardSwapManager", "changeWith no contentholder");
                        return -1;
                    }
                } else if (((g7n) homeCardViewHolder2.H()).B() == HomeCardDataEnum$TextOneSpanStyle.SECOND_TITLE) {
                    f2b.g("CardSwapManager", "========  swap with SECOND_TITLE ====");
                    if (homeCardViewHolder.getAdapterPosition() >= homeCardViewHolder2.getAdapterPosition() || (homeCardViewHolder3 = (HomeCardViewHolder) recyclerView.findViewHolderForAdapterPosition(Math.min(homeCardViewHolder2.getAdapterPosition() + 1, this.a.s().size() - 1))) == null) {
                        return -1;
                    }
                    if (s(homeCardViewHolder3.H())) {
                        y(homeCardViewHolder, homeCardViewHolder3);
                    } else {
                        x(homeCardViewHolder, homeCardViewHolder2);
                    }
                }
            }
            return iMin;
        }
        return -1;
    }

    public final boolean i(RecyclerView recyclerView, HomeCardViewHolder homeCardViewHolder, HomeCardViewHolder homeCardViewHolder2) {
        HomeCardDataEnum$CardUiMode homeCardDataEnum$CardUiModeG = homeCardViewHolder.G();
        HomeCardDataEnum$CardUiMode homeCardDataEnum$CardUiMode = HomeCardDataEnum$CardUiMode.TEXT_ONE_LINE;
        if (homeCardDataEnum$CardUiModeG == homeCardDataEnum$CardUiMode || homeCardViewHolder2.G() == homeCardDataEnum$CardUiMode) {
            return false;
        }
        return homeCardViewHolder.G().followed || homeCardViewHolder2.G().followed;
    }

    public final List<HealthBaseCard> j() {
        if (bwa.a(this.b)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (HealthBaseCard healthBaseCard : this.b) {
            if (healthBaseCard.f().span == HomeCardDataEnum$SpanNum.ONE_LINE && healthBaseCard.i() != HomeCardDataEnum$DataType.NOT_VALID_DATA) {
                arrayList.add(healthBaseCard);
            }
        }
        return arrayList;
    }

    public final int k(RecyclerView recyclerView, int i, int i2) {
        for (int i3 = i; i3 < i2; i3++) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i3);
            if ((viewHolderFindViewHolderForAdapterPosition instanceof HomeCardViewHolder) && q((HomeCardViewHolder) viewHolderFindViewHolderForAdapterPosition)) {
                return i3 - i;
            }
        }
        return -1;
    }

    public final int l(RecyclerView recyclerView) {
        return m(recyclerView, 1, this.a.s().size());
    }

    public final int m(RecyclerView recyclerView, int i, int i2) {
        while (i < i2) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            if ((viewHolderFindViewHolderForAdapterPosition instanceof HomeCardViewHolder) && ((HomeCardViewHolder) viewHolderFindViewHolderForAdapterPosition).G() == HomeCardDataEnum$CardUiMode.TEXT_ONE_LINE) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final int n(RecyclerView recyclerView, HomeCardViewHolder homeCardViewHolder, HomeCardViewHolder homeCardViewHolder2) {
        return Math.min(Math.max(homeCardViewHolder2.getAdapterPosition(), 1), this.a.s().size() - 1);
    }

    public final int o(int i) {
        return Math.min(this.b.size() - 1, Math.max(i, 0));
    }

    public final boolean p(List<HealthBaseCard> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        if (s(list.get(1)) || s(list.get(list.size() - 1))) {
            return true;
        }
        Iterator<HealthBaseCard> it = list.iterator();
        while (it.hasNext()) {
            if (s(it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean q(HomeCardViewHolder homeCardViewHolder) {
        return (homeCardViewHolder.G().span != HomeCardDataEnum$SpanNum.ONE_LINE || homeCardViewHolder.G() == HomeCardDataEnum$CardUiMode.NOT_VALID_DATA || homeCardViewHolder.G() == HomeCardDataEnum$CardUiMode.TEXT_ONE_LINE) ? false : true;
    }

    public final boolean r(HomeCardViewHolder homeCardViewHolder, HomeCardViewHolder homeCardViewHolder2) {
        if (!homeCardViewHolder.G().followed || homeCardViewHolder2.G().followed) {
            return false;
        }
        HomeCardDataEnum$CardUiMode homeCardDataEnum$CardUiModeG = homeCardViewHolder.G();
        HomeCardDataEnum$CardUiMode homeCardDataEnum$CardUiMode = HomeCardDataEnum$CardUiMode.TEXT_ONE_LINE;
        return (homeCardDataEnum$CardUiModeG == homeCardDataEnum$CardUiMode || homeCardViewHolder2.G() == homeCardDataEnum$CardUiMode) ? false : true;
    }

    public final boolean s(HealthBaseCard healthBaseCard) {
        if (!(healthBaseCard instanceof g7n)) {
            return false;
        }
        g7n g7nVar = (g7n) healthBaseCard;
        return g7nVar.B() == HomeCardDataEnum$TextOneSpanStyle.CONTENT || g7nVar.B() == HomeCardDataEnum$TextOneSpanStyle.SECOND_CONTENT;
    }

    public final void t(View view) {
        ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("elevation", 0.0f, 15.0f), PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.1f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.1f)).setDuration(233L).start();
    }

    public final void u(View view) {
        ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("elevation", 15.0f, 0.0f), PropertyValuesHolder.ofFloat("scaleX", 1.1f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.1f, 1.0f)).setDuration(233L).start();
    }

    public final void v(int i, int i2) {
        f2b.c("CardSwapManager", "=== swapCard === ");
        int iO = o(i);
        int iO2 = o(i2);
        if (iO == iO2) {
            return;
        }
        try {
            f2b.c("CardSwapManager", "fromPos:" + iO + ",toPos:" + iO2);
            if (iO > iO2) {
                for (int i3 = iO; i3 > iO2; i3--) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("swap:");
                    sb.append(i3);
                    sb.append(",toPos:");
                    int i4 = i3 - 1;
                    sb.append(i4);
                    f2b.c("CardSwapManager", sb.toString());
                    Collections.swap(this.b, i3, i4);
                }
            } else {
                int i5 = iO;
                while (i5 < iO2) {
                    int i6 = i5 + 1;
                    Collections.swap(this.b, i5, i6);
                    i5 = i6;
                }
            }
            this.a.notifyItemMoved(iO, iO2);
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public final void w(RecyclerView recyclerView, HomeCardViewHolder homeCardViewHolder, HomeCardViewHolder homeCardViewHolder2) {
        int adapterPosition = homeCardViewHolder.getAdapterPosition();
        int iN = n(recyclerView, homeCardViewHolder, homeCardViewHolder2);
        f2b.c("CardSwapManager", "final swap position:" + adapterPosition + ",toPos:" + iN);
        v(adapterPosition, iN);
    }

    public final void x(HomeCardViewHolder homeCardViewHolder, HomeCardViewHolder homeCardViewHolder2) {
        f2b.c("CardSwapManager", "swapFromFollowedToUnFollowed");
        v(homeCardViewHolder.getAdapterPosition(), qx2.b(this.a.s(), homeCardViewHolder.H()));
    }

    public final void y(HomeCardViewHolder homeCardViewHolder, HomeCardViewHolder homeCardViewHolder2) {
        int adapterPosition = homeCardViewHolder2.getAdapterPosition();
        this.a.s().remove(homeCardViewHolder2.H());
        this.a.notifyItemRemoved(adapterPosition);
        this.a.notifyItemRangeChanged(adapterPosition, 1);
        v(homeCardViewHolder.getAdapterPosition(), adapterPosition);
    }

    public final void z(RecyclerView recyclerView, HomeCardViewHolder homeCardViewHolder, HomeCardViewHolder homeCardViewHolder2) {
        if (s(homeCardViewHolder2.H())) {
            y(homeCardViewHolder, homeCardViewHolder2);
            return;
        }
        int iH = h(recyclerView, homeCardViewHolder, homeCardViewHolder2);
        if (iH != -1) {
            v(homeCardViewHolder.getAdapterPosition(), iH);
        }
    }
}
