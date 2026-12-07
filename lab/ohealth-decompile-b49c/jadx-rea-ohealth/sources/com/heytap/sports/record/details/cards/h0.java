package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.record.details.widget.TennisDetailDistributionMapView;
import com.oplus.aiunit.vision.c3d;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/sports/record/details/cards/h0;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "onetimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "Landroid/view/View;", "cardView", "", "textViewId", "", DataCollection.CONTENT, "", UserInfo.SEX_FEMALE, "(Landroid/view/View;ILjava/lang/String;)V", DataCollection.COUNT, Element.ELEMENT_NAME_TOTAL, ExifInterface.LONGITUDE_EAST, "(II)Ljava/lang/String;", "e", "()I", "Landroid/content/Context;", "context", "k", "(Landroid/content/Context;Landroid/view/View;)V", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "getOnetimeSport", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class h0 extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport onetimeSport;

    public h0(@NotNull OneTimeSport onetimeSport) {
        Intrinsics.checkNotNullParameter(onetimeSport, "onetimeSport");
        this.onetimeSport = onetimeSport;
    }

    private final String E(int count, int total) {
        if (total == 0 || count <= 0) {
            return null;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf((count * 100) / total));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%.2f%%", Arrays.copyOf(new Object[]{bigDecimal.setScale(2, RoundingMode.DOWN)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void F(View cardView, int textViewId, String content) {
        View viewA = a(cardView, textViewId);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewA;
        if (content != null && content.length() != 0) {
            textView.setText(content);
            return;
        }
        Object parent = textView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setVisibility(8);
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_card_tennis_detail;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(this.onetimeSport.getMetaData(), SportMetaData.class);
        RunExtra runExtra = sportMetaData != null ? (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class) : null;
        if (runExtra == null || runExtra.getTotalBatting() <= 0) {
            if (cardView != null) {
                cardView.setVisibility(8);
            }
            l(false);
            return;
        }
        List<Integer> listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(runExtra.getForeHandTopspin()), Integer.valueOf(runExtra.getForeHandSlice()), Integer.valueOf(runExtra.getBackHandTopspin()), Integer.valueOf(runExtra.getBackHandSlice()), Integer.valueOf(runExtra.getTennisServe())});
        int totalBatting = runExtra.getTotalBatting();
        View viewA = a(cardView, R$id.tv_batting_count_value);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewA).setText(c3d.h(totalBatting));
        View viewA2 = a(cardView, R$id.tv_serve_count_value);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewA2).setText(c3d.h(listListOf.get(4).intValue()));
        int iIntValue = listListOf.get(0).intValue() + listListOf.get(1).intValue();
        View viewA3 = a(cardView, R$id.tv_forehand_count_value);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewA3).setText(c3d.h(iIntValue));
        int iIntValue2 = listListOf.get(2).intValue() + listListOf.get(3).intValue();
        View viewA4 = a(cardView, R$id.tv_backhand_count_value);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewA4).setText(c3d.h(iIntValue2));
        View viewA5 = a(cardView, R$id.detail_chat);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type com.heytap.sports.record.details.widget.TennisDetailDistributionMapView");
        ((TennisDetailDistributionMapView) viewA5).c(listListOf, true);
        F(cardView, R$id.tv_forehand_topspin_percent, E(listListOf.get(0).intValue(), totalBatting));
        F(cardView, R$id.tv_forehand_slice_percent, E(listListOf.get(1).intValue(), totalBatting));
        F(cardView, R$id.tv_backhand_topspin_percent, E(listListOf.get(2).intValue(), totalBatting));
        F(cardView, R$id.tv_backhand_slice_percent, E(listListOf.get(3).intValue(), totalBatting));
        F(cardView, R$id.tv_serve_percent, E(listListOf.get(4).intValue(), totalBatting));
    }
}
