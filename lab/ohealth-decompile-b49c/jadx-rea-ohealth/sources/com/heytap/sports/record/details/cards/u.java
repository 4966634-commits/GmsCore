package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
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
import com.oplus.aiunit.vision.pkg;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0013\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/heytap/sports/record/details/cards/u;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "onetimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "textViewId", "", DataCollection.CONTENT, UserInfo.SEX_FEMALE, "(Landroid/view/View;ILjava/lang/String;)V", DataCollection.COUNT, Element.ELEMENT_NAME_TOTAL, ExifInterface.LONGITUDE_EAST, "(II)Ljava/lang/String;", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "getOnetimeSport", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class u extends e0 {
    public static final int v = 8;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport onetimeSport;

    public u(@NotNull OneTimeSport onetimeSport) {
        Intrinsics.checkNotNullParameter(onetimeSport, "onetimeSport");
        this.onetimeSport = onetimeSport;
    }

    public final String E(int count, int total) {
        if (total == 0 || count <= 0) {
            return null;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf((count * 100) / total));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%.2f%%", Arrays.copyOf(new Object[]{bigDecimal.setScale(2, RoundingMode.DOWN)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void F(View cardView, int textViewId, String content) {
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
        return R$layout.sports_card_padel_tennis_detail;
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
        int totalBatting = runExtra.getTotalBatting();
        pkg pkgVar = pkg.a;
        int iK = pkgVar.k(runExtra);
        int i = pkgVar.i(runExtra);
        View viewA = a(cardView, R$id.tv_batting_count_value);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewA).setText(c3d.h(totalBatting));
        View viewA2 = a(cardView, R$id.tv_forehand_count_value);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewA2).setText(c3d.h(iK));
        View viewA3 = a(cardView, R$id.tv_backhand_count_value);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewA3).setText(c3d.h(i));
        View viewA4 = a(cardView, R$id.detail_chat);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type com.heytap.sports.record.details.widget.TennisDetailDistributionMapView");
        TennisDetailDistributionMapView tennisDetailDistributionMapView = (TennisDetailDistributionMapView) viewA4;
        tennisDetailDistributionMapView.b(CollectionsKt.listOf((Object[]) new Integer[]{-14037656, -14758451}), false);
        tennisDetailDistributionMapView.c(CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iK), Integer.valueOf(i)}), true);
        F(cardView, R$id.tv_forehand_percent, E(iK, totalBatting));
        F(cardView, R$id.tv_backhand_percent, E(i, totalBatting));
    }
}
