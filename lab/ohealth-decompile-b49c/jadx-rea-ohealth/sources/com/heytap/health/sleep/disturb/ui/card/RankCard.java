package com.heytap.health.sleep.disturb.ui.card;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.disturb.bean.RankItem;
import com.heytap.health.sleep.disturb.ui.UsageRankActivity;
import com.heytap.health.sleep.disturb.ui.card.RankCard;
import com.heytap.health.sleep.disturb.util.UsageRankAdapter;
import com.oplus.aiunit.vision.pqc;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010\nR\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/card/RankCard;", "Lcom/heytap/health/sleep/disturb/ui/card/a;", "", "startTime", "endTime", "", "viewSource", "<init>", "(JJI)V", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "n", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/health/sleep/disturb/bean/RankItem;", "itemList", "q", "(Ljava/util/List;)V", "r", "(JJ)V", "o", "J", "getStartTime", "()J", "setStartTime", "(J)V", TtmlNode.TAG_P, "getEndTime", "setEndTime", "I", "getViewSource", "Lcom/heytap/health/sleep/disturb/util/UsageRankAdapter;", "Lcom/heytap/health/sleep/disturb/util/UsageRankAdapter;", "adapter", "Landroid/widget/ImageView;", CmcdData.STREAMING_FORMAT_SS, "Landroid/widget/ImageView;", "ivNext", "Landroidx/recyclerview/widget/RecyclerView;", "t", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Landroid/widget/TextView;", "u", "Landroid/widget/TextView;", "tvNoData", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRankCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RankCard.kt\ncom/heytap/health/sleep/disturb/ui/card/RankCard\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,81:1\n254#2:82\n*S KotlinDebug\n*F\n+ 1 RankCard.kt\ncom/heytap/health/sleep/disturb/ui/card/RankCard\n*L\n58#1:82\n*E\n"})
/* loaded from: classes11.dex */
public final class RankCard extends a {

    /* renamed from: o, reason: from kotlin metadata */
    public long startTime;

    /* renamed from: p, reason: from kotlin metadata */
    public long endTime;

    /* renamed from: q, reason: from kotlin metadata */
    public final int viewSource;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final UsageRankAdapter adapter = new UsageRankAdapter(new ArrayList());

    /* renamed from: s, reason: from kotlin metadata */
    public ImageView ivNext;

    /* renamed from: t, reason: from kotlin metadata */
    public RecyclerView recycler;

    /* renamed from: u, reason: from kotlin metadata */
    public TextView tvNoData;

    public RankCard(long j, long j2, int i) {
        this.startTime = j;
        this.endTime = j2;
        this.viewSource = i;
    }

    public static final void p(RankCard rankCard, Context context, View view) {
        pqc.a().a("moduleid", 4).a("position1", 1).b();
        TextView textView = rankCard.tvNoData;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoData");
            textView = null;
        }
        if (textView.getVisibility() == 0) {
            return;
        }
        UsageRankActivity.qa(context, rankCard.startTime, rankCard.endTime, rankCard.viewSource);
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_view_disturb_common_list_card;
    }

    @Override // com.heytap.health.sleep.disturb.ui.card.a
    public void n(@NotNull final Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, R$id.tvCardTitle);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewA).setText(R$string.health_sleep_disturb_rank_v2);
        View viewA2 = a(cardView, R$id.ivNext);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.ImageView");
        this.ivNext = (ImageView) viewA2;
        View viewA3 = a(cardView, R$id.tvNoData);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        this.tvNoData = (TextView) viewA3;
        View viewA4 = a(cardView, R$id.rvCardList);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewA4;
        this.recycler = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycler");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.heytap.health.sleep.disturb.ui.card.RankCard$initView$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        RecyclerView recyclerView3 = this.recycler;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycler");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setAdapter(this.adapter);
        View viewA5 = a(cardView, R$id.clCommonListCard);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ((ConstraintLayout) viewA5).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.glf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankCard.p(this.i, context, view);
            }
        });
    }

    public final void q(@NotNull List<? extends RankItem> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        RecyclerView recyclerView = null;
        if (itemList.isEmpty()) {
            TextView textView = this.tvNoData;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNoData");
                textView = null;
            }
            textView.setVisibility(0);
            ImageView imageView = this.ivNext;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivNext");
                imageView = null;
            }
            imageView.setVisibility(8);
            RecyclerView recyclerView2 = this.recycler;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recycler");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setVisibility(8);
            return;
        }
        TextView textView2 = this.tvNoData;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoData");
            textView2 = null;
        }
        textView2.setVisibility(8);
        ImageView imageView2 = this.ivNext;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNext");
            imageView2 = null;
        }
        imageView2.setVisibility(0);
        RecyclerView recyclerView3 = this.recycler;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycler");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.setVisibility(0);
        this.adapter.u(itemList);
    }

    public final void r(long startTime, long endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
