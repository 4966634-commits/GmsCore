package com.oplus.aiunit.vision;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.weiget.CardItem;
import com.heytap.sporthealth.blib.weiget.CardViewBean;
import com.heytap.sporthealth.blib.weiget.ItemSettingListAutoShapeCard;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/tec;", "Lcom/heytap/sporthealth/blib/weiget/CardViewBean;", "", "Lcom/oplus/aiunit/vision/w26;", "cardItems", "<init>", "(Ljava/util/List;)V", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreSettingCards.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreSettingCards.kt\ncom/heytap/health/settings/watch/moresettings/ability/MoreSettingsCardViewBean\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,217:1\n200#2:218\n1869#3:219\n1870#3:221\n1#4:220\n*S KotlinDebug\n*F\n+ 1 MoreSettingCards.kt\ncom/heytap/health/settings/watch/moresettings/ability/MoreSettingsCardViewBean\n*L\n39#1:218\n41#1:219\n41#1:221\n*E\n"})
/* loaded from: classes11.dex */
public final class tec extends CardViewBean {
    public static final int l = CardViewBean.k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tec(@NotNull List<? extends w26> cardItems) {
        super(cardItems);
        Intrinsics.checkNotNullParameter(cardItems, "cardItems");
    }

    public static final void g(tec tecVar, CardItem cardItem, OnViewClickListener onViewClickListener, View view) {
        tecVar.e(cardItem);
        if (onViewClickListener != null) {
            onViewClickListener.onItemClicked(view, tecVar);
        }
    }

    @Override // com.heytap.sporthealth.blib.weiget.CardViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvData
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
            for (final CardItem cardItem : b()) {
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String strF2 = xt7.f(cardItem.getCom.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan.TITLE java.lang.String());
                Intrinsics.checkNotNullExpressionValue(strF2, "findString(...)");
                Integer subTitle = cardItem.getSubTitle();
                if (subTitle == null || (strF = xt7.f(subTitle.intValue())) == null) {
                    strF = "";
                }
                String str = strF;
                Integer numValueOf = Integer.valueOf(cardItem.getIcon());
                Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
                Integer color = cardItem.getColor();
                Integer assignment = cardItem.getAssignment();
                ItemSettingListAutoShapeCard itemSettingListAutoShapeCardQ = ItemSettingListAutoShapeCard.q(new ItemSettingListAutoShapeCard(context, strF2, str, true, num, assignment != null ? xt7.f(assignment.intValue()) : null, color, null, null, RendererCapabilities.DECODER_SUPPORT_MASK, null), null, 1, null);
                itemSettingListAutoShapeCardQ.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sec
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        tec.g(this.i, cardItem, viewClickListener, view2);
                    }
                });
                linearLayout.addView(itemSettingListAutoShapeCardQ, -1, -2);
                ((TextView) itemSettingListAutoShapeCardQ.findViewById(R.id.title)).setTypeface(Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0));
            }
        }
    }
}
