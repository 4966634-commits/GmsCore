package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.progressbar.COUILoadingView;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.cervical_vertebra.datamodel.Procedure;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0002\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0011J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0011R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 ¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/jbc;", "Lcom/heytap/health/base/view/recyclercard/a;", "<init>", "()V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;", "procedure", TtmlNode.TAG_P, "(Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;)V", "", "angle", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;Ljava/lang/String;)V", "q", "r", "o", "n", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", TtmlNode.TAG_LAYOUT, "Landroid/content/Context;", "", "Lcom/oplus/aiunit/vision/jbc$b;", "[Lcom/oplus/aiunit/vision/jbc$b;", "items", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class jbc extends com.heytap.health.base.view.recyclercard.a {

    /* renamed from: o, reason: from kotlin metadata */
    public ViewGroup layout;

    /* renamed from: p, reason: from kotlin metadata */
    public Context context;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final ItemViewHolder[] items = new ItemViewHolder[7];

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0016\u0010 R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\u001a\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/jbc$b;", "", "Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "subtitle", "Landroid/widget/ImageView;", "statusImg", "Landroid/view/View;", "loading", "skip", "<init>", "(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/view/View;Landroid/view/View;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "b", "d", "c", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "Landroid/view/View;", "()Landroid/view/View;", "e", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jbc$b, reason: from toString */
    public static final /* data */ class ItemViewHolder {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TextView title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TextView subtitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImageView statusImg;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final View loading;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final View skip;

        public ItemViewHolder(@NotNull TextView title, @NotNull TextView subtitle, @NotNull ImageView statusImg, @NotNull View loading, @NotNull View skip) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(statusImg, "statusImg");
            Intrinsics.checkNotNullParameter(loading, "loading");
            Intrinsics.checkNotNullParameter(skip, "skip");
            this.title = title;
            this.subtitle = subtitle;
            this.statusImg = statusImg;
            this.loading = loading;
            this.skip = skip;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final View getLoading() {
            return this.loading;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final View getSkip() {
            return this.skip;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ImageView getStatusImg() {
            return this.statusImg;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final TextView getSubtitle() {
            return this.subtitle;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemViewHolder)) {
                return false;
            }
            ItemViewHolder itemViewHolder = (ItemViewHolder) other;
            return Intrinsics.areEqual(this.title, itemViewHolder.title) && Intrinsics.areEqual(this.subtitle, itemViewHolder.subtitle) && Intrinsics.areEqual(this.statusImg, itemViewHolder.statusImg) && Intrinsics.areEqual(this.loading, itemViewHolder.loading) && Intrinsics.areEqual(this.skip, itemViewHolder.skip);
        }

        public int hashCode() {
            return (((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.statusImg.hashCode()) * 31) + this.loading.hashCode()) * 31) + this.skip.hashCode();
        }

        @NotNull
        public String toString() {
            return "ItemViewHolder(title=" + this.title + ", subtitle=" + this.subtitle + ", statusImg=" + this.statusImg + ", loading=" + this.loading + ", skip=" + this.skip + ")";
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.cervical_vertebra.R$layout.health_cervical_vertebra_card_mobility_evaluate;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        super.k(context, cardView);
        View viewA = a(cardView, com.heytap.health.cervical_vertebra.R$id.ll_mobility_evaluate_actions_container);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.view.ViewGroup");
        this.layout = (ViewGroup) viewA;
        if (context == null) {
            context = cardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        }
        this.context = context;
        o();
    }

    public final void n(Procedure procedure) {
        Context context = this.context;
        ViewGroup viewGroup = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = com.heytap.health.cervical_vertebra.R$layout.health_cervical_vertebra_item_evaluate;
        ViewGroup viewGroup2 = this.layout;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TtmlNode.TAG_LAYOUT);
            viewGroup2 = null;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, viewGroup2, false);
        viewInflate.setTag(procedure);
        TextView textView = (TextView) viewInflate.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_mobility_evaluate_item_title);
        TextView textView2 = (TextView) viewInflate.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_mobility_evaluate_item_subtitle);
        ImageView imageView = (ImageView) viewInflate.findViewById(com.heytap.health.cervical_vertebra.R$id.iv_mobility_evaluate_item_status);
        COUILoadingView cOUILoadingView = (COUILoadingView) viewInflate.findViewById(com.heytap.health.cervical_vertebra.R$id.progress_mobility_evaluate_item_loading);
        View viewFindViewById = viewInflate.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_mobility_evaluate_item_skip);
        sbc sbcVar = sbc.a;
        Context context2 = this.context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        textView.setText(sbcVar.b(procedure, context2));
        Context context3 = this.context;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        textView2.setText(sbcVar.a(1, context3));
        Intrinsics.checkNotNull(textView);
        Intrinsics.checkNotNull(textView2);
        Intrinsics.checkNotNull(imageView);
        Intrinsics.checkNotNull(cOUILoadingView);
        Intrinsics.checkNotNull(viewFindViewById);
        this.items[procedure.ordinal()] = new ItemViewHolder(textView, textView2, imageView, cOUILoadingView, viewFindViewById);
        ViewGroup viewGroup3 = this.layout;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TtmlNode.TAG_LAYOUT);
        } else {
            viewGroup = viewGroup3;
        }
        viewGroup.addView(viewInflate);
    }

    public final void o() {
        Iterator it = ArraysKt.take(Procedure.values(), 7).iterator();
        while (it.hasNext()) {
            n((Procedure) it.next());
        }
    }

    public final void p(@NotNull Procedure procedure) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        ItemViewHolder itemViewHolder = this.items[procedure.ordinal()];
        if (itemViewHolder != null) {
            TextView subtitle = itemViewHolder.getSubtitle();
            sbc sbcVar = sbc.a;
            Context context = this.context;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            subtitle.setText(sbcVar.a(2, context));
            itemViewHolder.getStatusImg().setVisibility(8);
            itemViewHolder.getLoading().setVisibility(0);
        }
    }

    public final void q(@NotNull Procedure procedure) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        ItemViewHolder itemViewHolder = this.items[procedure.ordinal()];
        if (itemViewHolder != null) {
            TextView subtitle = itemViewHolder.getSubtitle();
            sbc sbcVar = sbc.a;
            Context context = this.context;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            subtitle.setText(sbcVar.a(3, context));
            itemViewHolder.getStatusImg().setVisibility(0);
            itemViewHolder.getStatusImg().setImageResource(com.heytap.health.cervical_vertebra.R$drawable.ic_evaluate_failed);
            itemViewHolder.getLoading().setVisibility(8);
        }
    }

    public final void r(@NotNull Procedure procedure) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        ItemViewHolder itemViewHolder = this.items[procedure.ordinal()];
        if (itemViewHolder != null) {
            itemViewHolder.getSubtitle().setText("");
            itemViewHolder.getStatusImg().setVisibility(8);
            itemViewHolder.getLoading().setVisibility(8);
            itemViewHolder.getSkip().setVisibility(0);
        }
    }

    public final void s(@NotNull Procedure procedure, @Nullable String angle) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        ItemViewHolder itemViewHolder = this.items[procedure.ordinal()];
        if (itemViewHolder != null) {
            if (TextUtils.isEmpty(angle)) {
                itemViewHolder.getSubtitle().setVisibility(8);
            } else {
                itemViewHolder.getSubtitle().setText(angle);
            }
            itemViewHolder.getStatusImg().setVisibility(0);
            itemViewHolder.getStatusImg().setImageResource(com.heytap.health.cervical_vertebra.R$drawable.ic_evaluate_success);
            itemViewHolder.getLoading().setVisibility(8);
        }
    }
}
