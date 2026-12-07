package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.adapter.ActionDetailAdapter;
import com.oplus.aiunit.vision.bfk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/record/details/cards/a;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "Landroid/widget/TextView;", "u", "Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "Landroidx/recyclerview/widget/RecyclerView;", "v", "Landroidx/recyclerview/widget/RecyclerView;", "actionDetails", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActionDetailsCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionDetailsCard.kt\ncom/heytap/sports/record/details/cards/ActionDetailsCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
/* loaded from: classes7.dex */
public final class a extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView title;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public RecyclerView actionDetails;

    public a(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_action_detail_card;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k(@Nullable Context context, @Nullable View cardView) throws Resources.NotFoundException {
        RecyclerView recyclerView;
        int iIntValue;
        Resources resources;
        Integer numValueOf;
        super.k(context, cardView);
        String quantityString = null;
        this.title = cardView != null ? (TextView) cardView.findViewById(R$id.tv_card_title) : null;
        if (cardView == null || (recyclerView = (RecyclerView) cardView.findViewById(R$id.rv_action_detail)) == null) {
            recyclerView = null;
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        }
        this.actionDetails = recyclerView;
        Context mContext = getMContext();
        ActionDetailAdapter actionDetailAdapter = mContext != null ? new ActionDetailAdapter(mContext, this.oneTimeSport.getSportMode()) : null;
        if (this.oneTimeSport.getMetaData() == null) {
            iIntValue = 0;
        } else {
            if (actionDetailAdapter != null) {
                String metaData = this.oneTimeSport.getMetaData();
                Intrinsics.checkNotNullExpressionValue(metaData, "getMetaData(...)");
                numValueOf = Integer.valueOf(actionDetailAdapter.v(metaData));
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
        }
        if (bfk.l(this.oneTimeSport.getSportMode())) {
            TextView textView = this.title;
            if (textView != null) {
                if (textView != null && (resources = textView.getResources()) != null) {
                    quantityString = resources.getQuantityString(R$plurals.sports_swim_action_list_titles, iIntValue, Integer.valueOf(iIntValue));
                }
                textView.setText(quantityString);
            }
        } else {
            TextView textView2 = this.title;
            if (textView2 != null) {
                textView2.setText(R$string.sports_action_detail);
            }
        }
        if (iIntValue <= 0) {
            if (cardView != null) {
                cardView.setVisibility(8);
            }
        } else {
            RecyclerView recyclerView2 = this.actionDetails;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(actionDetailAdapter);
            }
        }
    }
}
