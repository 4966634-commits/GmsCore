package com.heytap.sporthealth.blib.weiget;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.weiget.CardViewBean;
import com.oplus.aiunit.vision.xt7;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/CardViewBean;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "", "Lcom/heytap/sporthealth/blib/weiget/CardItem;", "cardItems", "<init>", "(Ljava/util/List;)V", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "b", "()Ljava/util/List;", "j", "Lcom/heytap/sporthealth/blib/weiget/CardItem;", "c", "()Lcom/heytap/sporthealth/blib/weiget/CardItem;", "e", "(Lcom/heytap/sporthealth/blib/weiget/CardItem;)V", "clickedItem", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecycleCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleCardView.kt\ncom/heytap/sporthealth/blib/weiget/CardViewBean\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n200#2:80\n1869#3:81\n1870#3:83\n1#4:82\n*S KotlinDebug\n*F\n+ 1 RecycleCardView.kt\ncom/heytap/sporthealth/blib/weiget/CardViewBean\n*L\n60#1:80\n62#1:81\n62#1:83\n*E\n"})
/* loaded from: classes10.dex */
public class CardViewBean extends JViewBean {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<CardItem> cardItems;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public CardItem clickedItem;

    /* JADX WARN: Multi-variable type inference failed */
    public CardViewBean(@NotNull List<? extends CardItem> cardItems) {
        Intrinsics.checkNotNullParameter(cardItems, "cardItems");
        this.cardItems = cardItems;
        this.clickedItem = cardItems.isEmpty() ? null : (CardItem) CollectionsKt.first((List) cardItems);
    }

    public static final void d(CardViewBean cardViewBean, CardItem cardItem, OnViewClickListener onViewClickListener, View view) {
        cardViewBean.e(cardItem);
        if (onViewClickListener != null) {
            onViewClickListener.onItemClicked(view, cardViewBean);
        }
    }

    @NotNull
    public final List<CardItem> b() {
        return this.cardItems;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return R$layout.lib_ui_card_item;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public CardItem getClickedItem() {
        return this.clickedItem;
    }

    public void e(@Nullable CardItem cardItem) {
        this.clickedItem = cardItem;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable final OnViewClickListener<Object> viewClickListener) {
        String strF;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        if (!(view instanceof LinearLayout)) {
            view = null;
        }
        LinearLayout linearLayout = (LinearLayout) view;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            for (final CardItem cardItem : this.cardItems) {
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String strF2 = xt7.f(cardItem.getCom.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan.TITLE java.lang.String());
                Intrinsics.checkNotNullExpressionValue(strF2, "findString(...)");
                Integer subTitle = cardItem.getSubTitle();
                if (subTitle == null || (strF = xt7.f(subTitle.intValue())) == null) {
                    strF = "";
                }
                String str = strF;
                int icon = cardItem.getIcon();
                Integer color = cardItem.getColor();
                Integer assignment = cardItem.getAssignment();
                ItemSettingListAutoShapeCard itemSettingListAutoShapeCardQ = ItemSettingListAutoShapeCard.q(new ItemSettingListAutoShapeCard(context, strF2, str, true, Integer.valueOf(icon), assignment != null ? xt7.f(assignment.intValue()) : null, color, null, null, RendererCapabilities.DECODER_SUPPORT_MASK, null), null, 1, null);
                itemSettingListAutoShapeCardQ.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vx2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        CardViewBean.d(this.i, cardItem, viewClickListener, view2);
                    }
                });
                linearLayout.addView(itemSettingListAutoShapeCardQ, -1, -2);
            }
        }
    }
}
