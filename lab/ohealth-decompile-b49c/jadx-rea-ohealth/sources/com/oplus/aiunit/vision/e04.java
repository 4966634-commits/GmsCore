package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.daily.ui.itemview.CardMode;
import com.heytap.health.daily.view.CardProgressView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001%B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/e04;", "Lcom/oplus/aiunit/vision/b04;", "Lcom/heytap/health/daily/ui/itemview/CardMode;", "mode", "<init>", "(Lcom/heytap/health/daily/ui/itemview/CardMode;)V", "", "o", "()I", "", "e", "()Ljava/lang/String;", "d", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "Landroid/content/Context;", "context", "", "b", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/content/Context;)V", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "n", "currentDayCalorieGoal", "totalCalorie", TtmlNode.TAG_P, "(II)V", "c", "()V", "Landroid/view/View;", "Landroid/view/View;", "rootView", CmcdData.OBJECT_TYPE_MANIFEST, "I", "currentCalorieGoal", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class e04 extends b04 {

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: m, reason: from kotlin metadata */
    public int currentCalorieGoal;

    /* renamed from: n, reason: from kotlin metadata */
    public int totalCalorie;

    /* JADX WARN: Multi-variable type inference failed */
    public e04() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final int o() {
        return com.heytap.health.daily.R$layout.health_daily_view_consumption_card_item;
    }

    @Override // com.oplus.aiunit.vision.b04, com.oplus.aiunit.vision.hkc
    public void b(@Nullable RecyclerView.ViewHolder holder, int position, @Nullable Context context) throws Resources.NotFoundException {
        int i;
        if ((holder != null ? holder.itemView : null) != null) {
            View view = holder.itemView;
            this.rootView = view;
            if (view != null) {
                TextView textView = (TextView) view.findViewById(com.heytap.health.daily.R$id.card_title);
                TextView textView2 = (TextView) holder.itemView.findViewById(com.heytap.health.daily.R$id.card_msg);
                ImageView imageView = (ImageView) holder.itemView.findViewById(com.heytap.health.daily.R$id.right_arrow);
                ImageView imageView2 = (ImageView) holder.itemView.findViewById(com.heytap.health.daily.R$id.divider_line);
                FrameLayout frameLayout = (FrameLayout) holder.itemView.findViewById(com.heytap.health.daily.R$id.sub_view);
                textView.setText(e());
                textView2.setText(d());
                imageView.setVisibility(l() ? 0 : 8);
                imageView2.setVisibility(n() ? 0 : 8);
                View viewInflate = LayoutInflater.from(context).inflate(o(), (ViewGroup) null, false);
                frameLayout.removeAllViews();
                frameLayout.addView(viewInflate);
            }
            int i2 = this.totalCalorie;
            if (i2 == 0 || (i = this.currentCalorieGoal) == 0) {
                return;
            }
            p(i, i2);
        }
    }

    @Override // com.oplus.aiunit.vision.b04
    public void c() {
        super.c();
        View view = this.rootView;
        CardProgressView cardProgressView = view != null ? (CardProgressView) view.findViewById(com.heytap.health.daily.R$id.tv_card_progress_view) : null;
        if (cardProgressView != null) {
            cardProgressView.h();
        }
    }

    @Override // com.oplus.aiunit.vision.b04
    @NotNull
    public String d() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.b04
    @NotNull
    public String e() {
        String string = jf8.a().getString(com.heytap.health.daily.R$string.health_daily_card_reach_goal_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.b04
    public boolean l() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.b04
    public boolean n() {
        return i();
    }

    public final void p(int currentDayCalorieGoal, int totalCalorie) throws Resources.NotFoundException {
        String quantityString;
        this.currentCalorieGoal = currentDayCalorieGoal;
        this.totalCalorie = totalCalorie;
        if (currentDayCalorieGoal <= 0) {
            View view = this.rootView;
            if (view != null) {
                TextView textView = (TextView) view.findViewById(com.heytap.health.daily.R$id.tv_card_tips);
                CardProgressView cardProgressView = (CardProgressView) view.findViewById(com.heytap.health.daily.R$id.tv_card_progress_view);
                TextView textView2 = (TextView) view.findViewById(com.heytap.health.daily.R$id.tv_card_goal_end);
                TextView textView3 = (TextView) view.findViewById(com.heytap.health.daily.R$id.tv_card_goal_start);
                textView.setText("--");
                cardProgressView.g(0, 0);
                textView2.setText("--");
                textView3.setText("--");
                return;
            }
            return;
        }
        float f = (totalCalorie * 100.0f) / currentDayCalorieGoal;
        if (f > 100.0f) {
            f = 100.0f;
        }
        f2b.o("ConsumptionGoalCardView", "refresh percent is " + f + ", rootView is " + this.rootView);
        View view2 = this.rootView;
        if (view2 != null) {
            TextView textView4 = (TextView) view2.findViewById(com.heytap.health.daily.R$id.tv_card_tips);
            CardProgressView cardProgressView2 = (CardProgressView) view2.findViewById(com.heytap.health.daily.R$id.tv_card_progress_view);
            TextView textView5 = (TextView) view2.findViewById(com.heytap.health.daily.R$id.tv_card_goal_end);
            TextView textView6 = (TextView) view2.findViewById(com.heytap.health.daily.R$id.tv_card_goal_start);
            if (f == 100.0f) {
                quantityString = view2.getContext().getString(com.heytap.health.daily.R$string.health_daily_card_tip_complete);
            } else if (fwk.K()) {
                int i = (currentDayCalorieGoal / 1000) - (totalCalorie / 1000);
                quantityString = view2.getContext().getResources().getQuantityString(com.heytap.health.daily.R$plurals.health_daily_card_tip_kj, i, Integer.valueOf(i));
            } else {
                quantityString = view2.getContext().getString(com.heytap.health.daily.R$string.health_daily_card_tip, Integer.valueOf((currentDayCalorieGoal / 1000) - (totalCalorie / 1000)));
            }
            textView4.setText(quantityString);
            cardProgressView2.g(totalCalorie, currentDayCalorieGoal);
            textView6.setText(c3d.h(0));
            textView5.setText(c3d.h(currentDayCalorieGoal / 1000));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e04(@NotNull CardMode mode) {
        super(mode);
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    public /* synthetic */ e04(CardMode cardMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CardMode.DAY : cardMode);
    }
}
