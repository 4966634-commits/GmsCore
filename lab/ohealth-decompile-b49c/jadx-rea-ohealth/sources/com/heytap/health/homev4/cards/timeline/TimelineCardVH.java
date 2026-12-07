package com.heytap.health.homev4.cards.timeline;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.home.impl.R$id;
import com.heytap.health.home.impl.R$layout;
import com.heytap.health.homev4.HomeCardVH;
import com.heytap.health.homev4.cards.timeline.TimelineCardVH;
import com.heytap.sporthealth.blib.weiget.ZFlowLayout;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.gin;
import com.oplus.aiunit.vision.hhn;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.phn;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vjm;
import com.oplus.aiunit.vision.whn;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010$R\u0016\u0010+\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010$R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineCardVH;", "Lcom/heytap/health/homev4/HomeCardVH;", "Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "viewModel", "", "position", "", "Q", "(Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;I)V", "", "Lcom/oplus/aiunit/vision/hhn;", "itemList", "Lcom/oplus/aiunit/vision/vjm;", "tagList", "S", "(Ljava/util/List;Ljava/util/List;)V", "", "text", "Landroid/view/ViewGroup;", "parent", "P", "(Ljava/lang/String;Landroid/view/ViewGroup;)Landroid/view/View;", CmcdData.STREAM_TYPE_LIVE, "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, CmcdData.OBJECT_TYPE_MANIFEST, "itemContainer", "Lcom/heytap/sporthealth/blib/weiget/ZFlowLayout;", "n", "Lcom/heytap/sporthealth/blib/weiget/ZFlowLayout;", "tagContainer", "o", "Landroid/view/View;", "contentContainer", TtmlNode.TAG_P, "emptyContainer", "q", "layoutFirstIn", "r", "lineBg", "", CmcdData.STREAMING_FORMAT_SS, "Z", "hasInTimeline", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TimelineCardVH extends HomeCardVH<TimelineCardVM> {
    public static final int u = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public ViewGroup container;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public ViewGroup itemContainer;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public ZFlowLayout tagContainer;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public View contentContainer;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public View emptyContainer;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public View layoutFirstIn;

    /* renamed from: r, reason: from kotlin metadata */
    public View lineBg;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean hasInTimeline;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineCardVH(@NotNull View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public static final void R(TimelineCardVH timelineCardVH, TimelineCardVM timelineCardVM, View view) {
        u1.c().a("/home/TimelineIntroductionActivity").navigation();
        phn.a.d();
        timelineCardVH.hasInTimeline = true;
        timelineCardVM.j(true);
    }

    public static final void T(TimelineCardVH timelineCardVH, View view) {
        u1.c().a("/home/TimelineIntroductionActivity").navigation();
        whn.a.a().a("moduleid", Integer.valueOf(timelineCardVH.G())).a("position1", 1).b();
    }

    public static final void U(vjm vjmVar, View view) {
        vjmVar.a().invoke();
    }

    public static final Unit V(TimelineCardVH timelineCardVH, int i, hhn hhnVar) {
        whn.a.a().a("moduleid", Integer.valueOf(timelineCardVH.G())).a("position1", Integer.valueOf(i + 2)).a("element", hhnVar.getType()).b();
        hhnVar.m().invoke();
        return Unit.INSTANCE;
    }

    public static final void W(View view, TimelineCardVH timelineCardVH) {
        int height = view.getHeight() - ((FrameLayout) view.findViewById(R$id.timeline_icon_bg)).getBottom();
        View view2 = timelineCardVH.lineBg;
        View view3 = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lineBg");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = height;
        View view4 = timelineCardVH.lineBg;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lineBg");
        } else {
            view3 = view4;
        }
        view3.setLayoutParams(layoutParams2);
    }

    public final View P(String text, ViewGroup parent) {
        View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(R$layout.home_card_timeline_tag, parent, false);
        ((TextView) viewInflate.findViewById(R$id.tv_timeline_tag)).setText(text);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // com.heytap.health.homev4.HomeCardVH
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void H(@NotNull final TimelineCardVM viewModel, int position) {
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        super.H(viewModel, position);
        if (this.container == null) {
            this.container = (ViewGroup) this.itemView.findViewById(R$id.ll_timeline_container);
            this.itemContainer = (ViewGroup) this.itemView.findViewById(R$id.ll_timeline_item_container);
            ZFlowLayout zFlowLayout = (ZFlowLayout) this.itemView.findViewById(R$id.zflow_timeline_tags_container);
            zFlowLayout.n(false);
            zFlowLayout.m(10);
            zFlowLayout.l(oth.a(zFlowLayout.getContext(), 4.0f));
            zFlowLayout.o(oth.a(zFlowLayout.getContext(), 8.0f));
            zFlowLayout.k(false);
            this.tagContainer = zFlowLayout;
            this.contentContainer = this.itemView.findViewById(R$id.fl_timeline_content_container);
            this.emptyContainer = this.itemView.findViewById(R$id.fl_timeline_empty_container);
            viewStub = (ViewStub) this.itemView.findViewById(R$id.layout_timeline_first_in);
            View viewFindViewById = this.itemView.findViewById(R$id.view_timeline_line_bg);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.lineBg = viewFindViewById;
        } else {
            viewStub = null;
        }
        boolean zC = phn.a.c();
        this.hasInTimeline = zC;
        gin ginVar = gin.a;
        ginVar.c("TimelineCardVH", "hasInTimeline=" + zC);
        if (this.hasInTimeline) {
            ginVar.c("TimelineCardVH", "show normal card");
            ViewGroup viewGroup = this.container;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view = this.layoutFirstIn;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            if (this.layoutFirstIn == null) {
                Intrinsics.checkNotNull(viewStub);
                this.layoutFirstIn = viewStub.inflate();
            }
            View view2 = this.layoutFirstIn;
            Intrinsics.checkNotNull(view2);
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kgn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    TimelineCardVH.R(this.i, viewModel, view3);
                }
            });
            view2.setVisibility(0);
            ViewGroup viewGroup2 = this.container;
            Intrinsics.checkNotNull(viewGroup2);
            viewGroup2.setVisibility(8);
        }
        TimelineData value = viewModel.g().getValue();
        if (value != null) {
            S(value.c(), value.d());
        }
    }

    public final void S(List<? extends hhn> itemList, List<? extends vjm> tagList) {
        gin.a.c("renderView", "itemList size=" + itemList.size() + " tagList=" + tagList.size());
        List<? extends hhn> list = itemList;
        int i = 8;
        if (!list.isEmpty()) {
            ViewGroup viewGroup = this.container;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view = this.layoutFirstIn;
            if (view != null) {
                view.setVisibility(8);
            }
            if (!this.hasInTimeline) {
                phn.a.d();
                this.hasInTimeline = true;
            }
        }
        ((TextView) this.itemView.findViewById(R$id.tv_timeline_date)).setText(op9.d(System.currentTimeMillis(), "MMMd"));
        ((ImageView) this.itemView.findViewById(R$id.img_timeline_intro)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lgn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TimelineCardVH.T(this.i, view2);
            }
        });
        if (itemList.isEmpty()) {
            View view2 = this.contentContainer;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.emptyContainer;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        } else {
            View view4 = this.contentContainer;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = this.emptyContainer;
            if (view5 != null) {
                view5.setVisibility(8);
            }
        }
        ZFlowLayout zFlowLayout = this.tagContainer;
        if (zFlowLayout != null) {
            if (!tagList.isEmpty() && !itemList.isEmpty()) {
                i = 0;
            }
            zFlowLayout.setVisibility(i);
            zFlowLayout.removeAllViews();
            for (final vjm vjmVar : tagList) {
                View viewP = P(vjmVar.getText(), zFlowLayout);
                viewP.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mgn
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view6) {
                        TimelineCardVH.U(vjmVar, view6);
                    }
                });
                zFlowLayout.addView(viewP);
            }
        }
        ViewGroup viewGroup2 = this.itemContainer;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
            int size = list.size();
            for (final int i2 = 0; i2 < size; i2++) {
                final hhn hhnVar = itemList.get(i2);
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final View viewS = hhnVar.s(context, viewGroup2, new Function0() { // from class: com.oplus.aiunit.vision.ngn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimelineCardVH.V(this.i, i2, hhnVar);
                    }
                });
                viewGroup2.addView(viewS);
                whn.a.b().a("moduleid", Integer.valueOf(G())).a("position1", Integer.valueOf(i2 + 2)).a("element", hhnVar.getType()).b();
                if (i2 == CollectionsKt.getLastIndex(itemList)) {
                    viewS.post(new Runnable() { // from class: com.oplus.aiunit.vision.ogn
                        @Override // java.lang.Runnable
                        public final void run() {
                            TimelineCardVH.W(viewS, this);
                        }
                    });
                }
            }
        }
        gin ginVar = gin.a;
        ZFlowLayout zFlowLayout2 = this.tagContainer;
        Integer numValueOf = zFlowLayout2 != null ? Integer.valueOf(zFlowLayout2.getChildCount()) : null;
        ViewGroup viewGroup3 = this.itemContainer;
        ginVar.c("renderView", "tags size=" + numValueOf + ", item size=" + (viewGroup3 != null ? Integer.valueOf(viewGroup3.getChildCount()) : null));
    }
}
