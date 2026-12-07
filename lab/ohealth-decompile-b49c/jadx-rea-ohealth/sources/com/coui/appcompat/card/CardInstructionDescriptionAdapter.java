package com.coui.appcompat.card;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.card.BaseCardInstructionAdapter;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.oplus.aiunit.vision.a71;
import com.oplus.aiunit.vision.cd0;
import com.oplus.aiunit.vision.ew2;
import com.oplus.aiunit.vision.p0a;
import com.oplus.anim.EffectiveAnimationView;
import com.support.card.R$dimen;
import com.support.card.R$id;
import com.support.card.R$layout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u000f2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003\u0010\u0011\u0012B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter;", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter;", "Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter$DescriptionHolder;", "", "Lcom/oplus/aiunit/vision/a71;", "displayInfos", "<init>", "(Ljava/util/List;)V", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "(Landroid/view/ViewGroup;I)Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter$DescriptionHolder;", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "DescriptionHolder", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CardInstructionDescriptionAdapter extends BaseCardInstructionAdapter<DescriptionHolder> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter$DescriptionHolder;", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter$BaseHolder;", "Landroid/view/View;", "itemView", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter;", "adapter", "<init>", "(Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter;Landroid/view/View;Lcom/coui/appcompat/card/BaseCardInstructionAdapter;)V", "Lcom/oplus/aiunit/vision/a71;", "displayInfo", "", "H", "(Lcom/oplus/aiunit/vision/a71;)V", "Lcom/oplus/aiunit/vision/cd0;", "K", "(Lcom/oplus/aiunit/vision/cd0;)V", "Lcom/oplus/aiunit/vision/p0a;", "L", "(Lcom/oplus/aiunit/vision/p0a;)V", "Landroid/widget/LinearLayout;", "j", "Landroid/widget/LinearLayout;", "animContainer", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, CmcdData.STREAM_TYPE_LIVE, "summary", CmcdData.OBJECT_TYPE_MANIFEST, "summaryContainer", "Lcom/coui/appcompat/card/COUIMutableSizeScrollView;", "n", "Lcom/coui/appcompat/card/COUIMutableSizeScrollView;", "scrollViewContainer", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCardInstructionDescriptionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardInstructionDescriptionAdapter.kt\ncom/coui/appcompat/card/CardInstructionDescriptionAdapter$DescriptionHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,254:1\n252#2:255\n*S KotlinDebug\n*F\n+ 1 CardInstructionDescriptionAdapter.kt\ncom/coui/appcompat/card/CardInstructionDescriptionAdapter$DescriptionHolder\n*L\n87#1:255\n*E\n"})
    public final class DescriptionHolder extends BaseCardInstructionAdapter.BaseHolder {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final LinearLayout animContainer;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final TextView title;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final TextView summary;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final LinearLayout summaryContainer;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public final COUIMutableSizeScrollView scrollViewContainer;
        public final /* synthetic */ CardInstructionDescriptionAdapter o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DescriptionHolder(@NotNull CardInstructionDescriptionAdapter cardInstructionDescriptionAdapter, @NotNull View itemView, BaseCardInstructionAdapter<?> adapter) {
            super(itemView, adapter);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            this.o = cardInstructionDescriptionAdapter;
            View viewFindViewById = itemView.findViewById(R$id.anim_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.anim_container)");
            this.animContainer = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.title)");
            this.title = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.summary);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.summary)");
            this.summary = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.summary_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.id.summary_container)");
            this.summaryContainer = (LinearLayout) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.content_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "itemView.findViewById(R.id.content_container)");
            this.scrollViewContainer = (COUIMutableSizeScrollView) viewFindViewById5;
        }

        @Override // com.coui.appcompat.card.BaseCardInstructionAdapter.BaseHolder
        public void H(@NotNull a71 displayInfo) throws Resources.NotFoundException {
            int i;
            Intrinsics.checkNotNullParameter(displayInfo, "displayInfo");
            BaseCardInstructionAdapter.Companion companion = BaseCardInstructionAdapter.INSTANCE;
            companion.a(this.title, displayInfo.getTitle());
            companion.b(this.summary, displayInfo.getSummary(), this.summaryContainer);
            if (this.title.getVisibility() == 0) {
                COUIMutableSizeScrollView cOUIMutableSizeScrollView = this.scrollViewContainer;
                cOUIMutableSizeScrollView.setMaxHeight(cOUIMutableSizeScrollView.getResources().getDimensionPixelSize(R$dimen.coui_component_card_instruction_content_height_complete));
                i = R$dimen.coui_component_card_instruction_summary_margin_top_small;
            } else {
                COUIMutableSizeScrollView cOUIMutableSizeScrollView2 = this.scrollViewContainer;
                cOUIMutableSizeScrollView2.setMaxHeight(cOUIMutableSizeScrollView2.getResources().getDimensionPixelSize(R$dimen.coui_component_card_instruction_content_height_part));
                i = R$dimen.coui_component_card_instruction_summary_margin_top_large;
            }
            LinearLayout linearLayout = this.summaryContainer;
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = ew2.b(this.summaryContainer, i);
            linearLayout.setLayoutParams(layoutParams2);
            if (displayInfo instanceof cd0) {
                K((cd0) displayInfo);
            } else if (displayInfo instanceof p0a) {
                L((p0a) displayInfo);
            }
        }

        public final void K(cd0 displayInfo) throws Resources.NotFoundException {
            int dimensionPixelSize = this.animContainer.getContext().getResources().getDimensionPixelSize(R$dimen.coui_component_card_instruction_divider_width);
            if (!displayInfo.h().isEmpty() && !displayInfo.i().isEmpty()) {
                throw new IllegalArgumentException("imageAssets and imageResources cannot be used at the same time. Please use only one at once.");
            }
            if (displayInfo.b().size() > 0 && displayInfo.h().size() + displayInfo.i().size() != displayInfo.b().size()) {
                throw new IllegalArgumentException("the image count must equals to the animTitle count");
            }
            int size = displayInfo.i().size();
            for (int i = 0; i < size; i++) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
                a aVar = new a(context);
                aVar.a(displayInfo, i);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
                layoutParams.weight = 1.0f;
                if (this.animContainer.getChildCount() != 0) {
                    layoutParams.setMarginStart(dimensionPixelSize);
                }
                aVar.getRootView().setLayoutParams(layoutParams);
                this.animContainer.addView(aVar.getRootView());
            }
            int size2 = displayInfo.h().size();
            for (int i2 = 0; i2 < size2; i2++) {
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "itemView.context");
                a aVar2 = new a(context2);
                aVar2.a(displayInfo, i2);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
                layoutParams2.weight = 1.0f;
                if (this.animContainer.getChildCount() != 0) {
                    layoutParams2.setMarginStart(dimensionPixelSize);
                }
                aVar2.getRootView().setLayoutParams(layoutParams2);
                this.animContainer.addView(aVar2.getRootView());
            }
        }

        public final void L(p0a displayInfo) throws Resources.NotFoundException {
            if (displayInfo.b().size() > 0 && displayInfo.getImageResources().length != displayInfo.b().size()) {
                throw new IllegalArgumentException("the anim count must equals to the animTitle count");
            }
            int dimensionPixelSize = this.animContainer.getContext().getResources().getDimensionPixelSize(R$dimen.coui_component_card_instruction_divider_width);
            int length = displayInfo.getImageResources().length;
            for (int i = 0; i < length; i++) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
                a aVar = new a(context);
                aVar.b(displayInfo, i);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
                layoutParams.weight = 1.0f;
                if (this.animContainer.getChildCount() != 0) {
                    layoutParams.setMarginStart(dimensionPixelSize);
                }
                aVar.getRootView().setLayoutParams(layoutParams);
                this.animContainer.addView(aVar.getRootView());
            }
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\u001a\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u001f\u001a\n \u0016*\u0004\u0018\u00010\u001b0\u001b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter$a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/p0a;", "displayInfo", "", "index", "", "b", "(Lcom/oplus/aiunit/vision/p0a;I)V", "Lcom/oplus/aiunit/vision/cd0;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/cd0;I)V", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "c", "()Landroid/widget/LinearLayout;", "rootView", "Lcom/oplus/anim/EffectiveAnimationView;", "kotlin.jvm.PlatformType", "Lcom/oplus/anim/EffectiveAnimationView;", "getAnimView", "()Lcom/oplus/anim/EffectiveAnimationView;", "animView", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "getAnimTitle", "()Landroid/widget/TextView;", "animTitle", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCardInstructionDescriptionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardInstructionDescriptionAdapter.kt\ncom/coui/appcompat/card/CardInstructionDescriptionAdapter$AnimViewGroup\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,254:1\n254#2,2:255\n254#2,2:257\n*S KotlinDebug\n*F\n+ 1 CardInstructionDescriptionAdapter.kt\ncom/coui/appcompat/card/CardInstructionDescriptionAdapter$AnimViewGroup\n*L\n195#1:255,2\n212#1:257,2\n*E\n"})
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final LinearLayout rootView;

        /* renamed from: b, reason: from kotlin metadata */
        public final EffectiveAnimationView animView;

        /* renamed from: c, reason: from kotlin metadata */
        public final TextView animTitle;

        public a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            View viewInflate = View.inflate(context, R$layout.coui_component_card_instruction_anim, null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout = (LinearLayout) viewInflate;
            this.rootView = linearLayout;
            this.animView = (EffectiveAnimationView) linearLayout.findViewById(R$id.anim_view);
            this.animTitle = (TextView) linearLayout.findViewById(R$id.anim_title);
        }

        public final void a(@NotNull cd0 displayInfo, int index) {
            Intrinsics.checkNotNullParameter(displayInfo, "displayInfo");
            if (displayInfo.b().size() > 0) {
                this.animTitle.setText(displayInfo.b().get(index));
            } else {
                TextView animTitle = this.animTitle;
                Intrinsics.checkNotNullExpressionValue(animTitle, "animTitle");
                animTitle.setVisibility(8);
            }
            if (displayInfo.i().size() > 0) {
                this.animView.setAnimation(displayInfo.i().get(index).intValue());
                EffectiveAnimationView effectiveAnimationView = this.animView;
                effectiveAnimationView.setLayoutParams(CardInstructionDescriptionAdapter.INSTANCE.b(effectiveAnimationView.getLayoutParams(), displayInfo.getAnimWidth(), displayInfo.getAnimHeight()));
            } else {
                this.animView.setAnimation(displayInfo.h().get(index));
                EffectiveAnimationView effectiveAnimationView2 = this.animView;
                effectiveAnimationView2.setLayoutParams(CardInstructionDescriptionAdapter.INSTANCE.b(effectiveAnimationView2.getLayoutParams(), displayInfo.getAnimWidth(), displayInfo.getAnimHeight()));
            }
        }

        public final void b(@NotNull p0a displayInfo, int index) {
            Intrinsics.checkNotNullParameter(displayInfo, "displayInfo");
            if (displayInfo.b().size() > 0) {
                TextView animTitle = this.animTitle;
                Intrinsics.checkNotNullExpressionValue(animTitle, "animTitle");
                animTitle.setVisibility(0);
                this.animTitle.setText(displayInfo.b().get(index));
            }
            this.animView.setImageResource(displayInfo.getImageResources()[index].intValue());
            EffectiveAnimationView effectiveAnimationView = this.animView;
            effectiveAnimationView.setLayoutParams(CardInstructionDescriptionAdapter.INSTANCE.b(effectiveAnimationView.getLayoutParams(), displayInfo.getAnimWidth(), displayInfo.getAnimHeight()));
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final LinearLayout getRootView() {
            return this.rootView;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter$b;", "", "<init>", "()V", "Landroid/view/ViewGroup$LayoutParams;", "layoutParams", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Landroid/widget/LinearLayout$LayoutParams;", "b", "(Landroid/view/ViewGroup$LayoutParams;II)Landroid/widget/LinearLayout$LayoutParams;", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.coui.appcompat.card.CardInstructionDescriptionAdapter$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LinearLayout.LayoutParams b(ViewGroup.LayoutParams layoutParams, int width, int height) {
            LinearLayout.LayoutParams layoutParams2 = (layoutParams == null || !(layoutParams instanceof LinearLayout.LayoutParams)) ? new LinearLayout.LayoutParams(-2, -2) : (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 1;
            if (width > 0 && height > 0) {
                layoutParams2.height = height;
                layoutParams2.width = width;
            }
            return layoutParams2;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardInstructionDescriptionAdapter(@NotNull List<a71> displayInfos) {
        super(displayInfos);
        Intrinsics.checkNotNullParameter(displayInfos, "displayInfos");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public DescriptionHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.coui_component_card_instruction_description_page, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context)\n   …      false\n            )");
        return new DescriptionHolder(this, viewInflate, this);
    }

    public CardInstructionDescriptionAdapter() {
        this(new ArrayList());
    }
}
