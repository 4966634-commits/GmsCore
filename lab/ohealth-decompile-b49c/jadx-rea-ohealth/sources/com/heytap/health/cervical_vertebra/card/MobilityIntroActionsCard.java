package com.heytap.health.cervical_vertebra.card;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.view.recyclercard.a;
import com.heytap.health.cervical_vertebra.R$drawable;
import com.heytap.health.cervical_vertebra.R$id;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/cervical_vertebra/card/MobilityIntroActionsCard;", "Lcom/heytap/health/base/view/recyclercard/a;", "<init>", "()V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/health/cervical_vertebra/card/MobilityIntroActionsCard$a;", "n", "()Ljava/util/List;", "", "o", "Ljava/util/List;", "itemList", TtmlNode.TAG_P, "Landroid/content/Context;", "MobilityIntroActionsAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class MobilityIntroActionsCard extends a {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final List<IntroActionItem> itemList = new ArrayList();

    /* renamed from: p, reason: from kotlin metadata */
    public Context context;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/cervical_vertebra/card/MobilityIntroActionsCard$MobilityIntroActionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/cervical_vertebra/card/MobilityIntroActionsCard$MobilityIntroActionsAdapter$ViewHolder;", "", "Lcom/heytap/health/cervical_vertebra/card/MobilityIntroActionsCard$a;", "list", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/cervical_vertebra/card/MobilityIntroActionsCard$MobilityIntroActionsAdapter$ViewHolder;", "holder", "position", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/cervical_vertebra/card/MobilityIntroActionsCard$MobilityIntroActionsAdapter$ViewHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "dataList", "ViewHolder", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MobilityIntroActionsAdapter extends RecyclerView.Adapter<ViewHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<IntroActionItem> dataList;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/cervical_vertebra/card/MobilityIntroActionsCard$MobilityIntroActionsAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "G", "()Landroid/widget/ImageView;", "imageView", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final ImageView imageView;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final TextView title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(@NotNull View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
                View viewFindViewById = view.findViewById(R$id.iv_cervical_mobility_view_intro_action);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.imageView = (ImageView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(R$id.tv_cervical_mobility_view_intro_action);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.title = (TextView) viewFindViewById2;
            }

            @NotNull
            /* renamed from: G, reason: from getter */
            public final ImageView getImageView() {
                return this.imageView;
            }

            @NotNull
            /* renamed from: H, reason: from getter */
            public final TextView getTitle() {
                return this.title;
            }
        }

        public MobilityIntroActionsAdapter(@NotNull List<IntroActionItem> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.dataList = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.dataList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            IntroActionItem introActionItem = this.dataList.get(position);
            holder.getTitle().setText(introActionItem.getTitleStr());
            holder.getImageView().setImageResource(introActionItem.getActionResId());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_cervical_vertebra_item_intro_action, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new ViewHolder(viewInflate);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/cervical_vertebra/card/MobilityIntroActionsCard$a;", "", "", "actionResId", "", "titleStr", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Ljava/lang/String;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cervical_vertebra.card.MobilityIntroActionsCard$a, reason: from toString */
    public static final /* data */ class IntroActionItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int actionResId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String titleStr;

        public IntroActionItem(int i, @NotNull String titleStr) {
            Intrinsics.checkNotNullParameter(titleStr, "titleStr");
            this.actionResId = i;
            this.titleStr = titleStr;
        }

        /* renamed from: a, reason: from getter */
        public final int getActionResId() {
            return this.actionResId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitleStr() {
            return this.titleStr;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IntroActionItem)) {
                return false;
            }
            IntroActionItem introActionItem = (IntroActionItem) other;
            return this.actionResId == introActionItem.actionResId && Intrinsics.areEqual(this.titleStr, introActionItem.titleStr);
        }

        public int hashCode() {
            return (Integer.hashCode(this.actionResId) * 31) + this.titleStr.hashCode();
        }

        @NotNull
        public String toString() {
            return "IntroActionItem(actionResId=" + this.actionResId + ", titleStr=" + this.titleStr + ")";
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_cervical_vertebra_card_mobility_intro_actions;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @NotNull View cardView) {
        Context context2;
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        super.k(context, cardView);
        if (context == null) {
            context2 = cardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        } else {
            context2 = context;
        }
        this.context = context2;
        View viewA = a(cardView, R$id.rv_cervical_mobility_intro_actions);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewA;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        MobilityIntroActionsAdapter mobilityIntroActionsAdapter = new MobilityIntroActionsAdapter(this.itemList);
        recyclerView.setAdapter(mobilityIntroActionsAdapter);
        this.itemList.clear();
        this.itemList.addAll(n());
        mobilityIntroActionsAdapter.notifyItemRangeChanged(0, this.itemList.size());
    }

    public final List<IntroActionItem> n() {
        ArrayList arrayList = new ArrayList();
        int i = R$drawable.cervical_vertebra_mobility_action_prepare;
        Context context = this.context;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String string = context.getString(R$string.health_cervical_vertebra_action_prepare);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(new IntroActionItem(i, string));
        int i2 = R$drawable.cervical_vertebra_mobility_action_rotate_left;
        Context context3 = this.context;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        String string2 = context3.getString(R$string.health_cervical_vertebra_action_rotate_left);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(new IntroActionItem(i2, string2));
        int i3 = R$drawable.cervical_vertebra_mobility_action_rotate_right;
        Context context4 = this.context;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        String string3 = context4.getString(R$string.health_cervical_vertebra_action_rotate_right);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(new IntroActionItem(i3, string3));
        int i4 = R$drawable.cervical_vertebra_mobility_action_forward;
        Context context5 = this.context;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context5 = null;
        }
        String string4 = context5.getString(R$string.health_cervical_vertebra_action_forward);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList.add(new IntroActionItem(i4, string4));
        int i5 = R$drawable.cervical_vertebra_mobility_action_backward;
        Context context6 = this.context;
        if (context6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context6 = null;
        }
        String string5 = context6.getString(R$string.health_cervical_vertebra_action_backward);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        arrayList.add(new IntroActionItem(i5, string5));
        int i6 = R$drawable.cervical_vertebra_mobility_action_left_flexion;
        Context context7 = this.context;
        if (context7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context7 = null;
        }
        String string6 = context7.getString(R$string.health_cervical_vertebra_action_left_flexion);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        arrayList.add(new IntroActionItem(i6, string6));
        int i7 = R$drawable.cervical_vertebra_mobility_action_right_flexion;
        Context context8 = this.context;
        if (context8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            context2 = context8;
        }
        String string7 = context2.getString(R$string.health_cervical_vertebra_action_right_flexion);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        arrayList.add(new IntroActionItem(i7, string7));
        return arrayList;
    }
}
