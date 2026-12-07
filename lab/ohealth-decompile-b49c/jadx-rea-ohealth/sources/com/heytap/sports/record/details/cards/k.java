package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.core.widget.charts.PercentPieChart;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.ni7;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/record/details/cards/k;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "<init>", "(Lcom/heytap/databaseengine/model/SportMetaData;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "t", "Lcom/heytap/databaseengine/model/SportMetaData;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatReduceCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatReduceCard.kt\ncom/heytap/sports/record/details/cards/FatReduceCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
/* loaded from: classes7.dex */
public final class k extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final SportMetaData metaData;

    public k(@NotNull SportMetaData metaData) {
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.metaData = metaData;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_pie_card;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        int fatTime;
        TextView textView6;
        super.k(context, cardView);
        if (cardView != null) {
            View viewA = a(cardView, R$id.iv_title_info);
            if (viewA != null) {
                viewA.setVisibility(8);
            }
            View viewA2 = a(cardView, R$id.tv_title);
            if (viewA2 != null) {
                viewA2.setVisibility(8);
            }
            textView = (TextView) a(cardView, R$id.tv_effictive_score);
            textView2 = (TextView) a(cardView, R$id.tv_score_unit);
            textView3 = (TextView) a(cardView, R$id.tv_score_level);
            textView4 = (TextView) a(cardView, R$id.tv_score_desc);
        } else {
            textView = null;
            textView2 = null;
            textView3 = null;
            textView4 = null;
        }
        if (hnh.m("sport_debug_mode_sp").h("sport_debug_isOpen", false)) {
            fatTime = hnh.m("sport_debug_mode_sp").p("sport_debug_fat", 0);
            String string = context != null ? context.getString(R$string.sports_health_record_fat_reduce_time_long) : null;
            textView5 = textView;
            String str = string + " " + i55.b((this.metaData.getTotalTime() * fatTime) / 100, "HH:mm:ss", TimeZone.getTimeZone("UTC"));
            if (textView4 != null) {
                textView4.setText(str);
            }
            textView6 = textView2;
        } else {
            textView5 = textView;
            SportChartDataViewModel viewModel = getViewModel();
            RunExtra runExtraY = viewModel != null ? viewModel.Y(this.metaData.getRunExtra()) : null;
            if (runExtraY == null || this.metaData.getTotalTime() == 0) {
                if (cardView != null) {
                    cardView.setVisibility(8);
                    return;
                }
                return;
            }
            String str2 = runExtraY.getFatTime() < 3600 ? "mm:ss" : "HH:mm:ss";
            fatTime = (int) ((runExtraY.getFatTime() * 100000) / this.metaData.getTotalTime());
            Context mContext = getMContext();
            String string2 = mContext != null ? mContext.getString(R$string.sports_health_record_fat_reduce_time_long) : null;
            textView6 = textView2;
            String str3 = string2 + " " + i55.b(runExtraY.getFatTime() * 1000, str2, TimeZone.getTimeZone("UTC"));
            if (textView4 != null) {
                textView4.setText(str3);
            }
        }
        if (textView5 != null) {
            textView5.setText(String.valueOf(fatTime));
        }
        if (textView6 != null) {
            textView6.setText("%");
        }
        if (textView3 != null) {
            textView3.setText("(" + (context != null ? context.getString(ni7.a.a(fatTime)) : null) + ")");
        }
        PercentPieChart percentPieChart = (PercentPieChart) a(cardView, R$id.chart_view);
        if (percentPieChart != null) {
            percentPieChart.setPercentData(fatTime / 100.0f);
            if (ml0.o(getMContext())) {
                percentPieChart.setPercentColor(Color.parseColor("#FF4AA67A"));
            } else {
                percentPieChart.setPercentColor(Color.parseColor("#FF67D9A2"));
            }
            percentPieChart.setLeastColor(Color.parseColor("#0D000000"));
        }
    }
}
