package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.customChart.WeekTrendLineChart;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.oplus.aiunit.vision.abj;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0011\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/zaj;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/abj;", "sleepScoreComparedBean", "q", "(Lcom/oplus/aiunit/vision/abj;)V", "r", TtmlNode.TAG_P, "Lcom/heytap/health/base/base/BaseFragment;", "getFragment", "()Lcom/heytap/health/base/base/BaseFragment;", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "tvStatus", "tvDetailStatus", CmcdData.STREAMING_FORMAT_SS, "tvDetailStatus2", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart;", "t", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart;", "weekTrendLineChart", "", "u", UserInfo.SEX_FEMALE, "imageViewHeight", "v", "Lcom/oplus/aiunit/vision/abj;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepScoreCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreCard.kt\ncom/heytap/health/sleep/week/card/SleepScoreCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n1869#2,2:220\n1869#2,2:222\n*S KotlinDebug\n*F\n+ 1 SleepScoreCard.kt\ncom/heytap/health/sleep/week/card/SleepScoreCard\n*L\n174#1:220,2\n187#1:222,2\n*E\n"})
/* loaded from: classes11.dex */
public final class zaj extends ss8 {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TextView tvStatus;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView tvDetailStatus;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView tvDetailStatus2;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public WeekTrendLineChart weekTrendLineChart;

    /* renamed from: u, reason: from kotlin metadata */
    public float imageViewHeight;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public abj sleepScoreComparedBean;

    public zaj(@NotNull BaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.sleep.R$layout.health_sleep_history_view_score_card;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        if (cardView != null) {
            rlo.d(this.fragment, cardView);
        }
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, com.heytap.health.sleep.R$id.tv_status);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        this.tvStatus = (TextView) viewA;
        View viewA2 = a(cardView, com.heytap.health.sleep.R$id.tv_detail_status);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        this.tvDetailStatus = (TextView) viewA2;
        View viewA3 = a(cardView, com.heytap.health.sleep.R$id.tv_detail_status2);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        this.tvDetailStatus2 = (TextView) viewA3;
        View viewA4 = a(cardView, com.heytap.health.sleep.R$id.week_trend_line_chart);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.customChart.WeekTrendLineChart");
        WeekTrendLineChart weekTrendLineChart = (WeekTrendLineChart) viewA4;
        this.weekTrendLineChart = weekTrendLineChart;
        if (weekTrendLineChart != null) {
            weekTrendLineChart.setFillLeftDrawable(ContextCompat.getDrawable(context, com.heytap.health.sleep.R$drawable.health_sleep_bg_last_week_score_fill));
        }
        WeekTrendLineChart weekTrendLineChart2 = this.weekTrendLineChart;
        if (weekTrendLineChart2 != null) {
            weekTrendLineChart2.setFillRightDrawable(ContextCompat.getDrawable(context, com.heytap.health.sleep.R$drawable.health_sleep_bg_sleep_cur_week_score_fill));
        }
        this.imageViewHeight = UIUtil.dip(context, 16.0f);
        abj abjVar = this.sleepScoreComparedBean;
        if (abjVar != null) {
            q(abjVar);
        }
    }

    public final void q(@NotNull abj sleepScoreComparedBean) {
        String string;
        TextView textView;
        String str;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(sleepScoreComparedBean, "sleepScoreComparedBean");
        this.sleepScoreComparedBean = sleepScoreComparedBean;
        if (this.tvStatus == null) {
            return;
        }
        int beforeSleepAverageScore = sleepScoreComparedBean.getBeforeSleepAverageScore();
        int afterSleepAverageScore = sleepScoreComparedBean.getAfterSleepAverageScore();
        TextView textView2 = this.tvDetailStatus;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.tvDetailStatus2;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        WeekTrendLineChart weekTrendLineChart = this.weekTrendLineChart;
        if (weekTrendLineChart != null) {
            weekTrendLineChart.setVisibility(0);
        }
        if (beforeSleepAverageScore > 0 && afterSleepAverageScore > 0) {
            if (afterSleepAverageScore > beforeSleepAverageScore) {
                int i = afterSleepAverageScore - beforeSleepAverageScore;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_score_tip);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                String string3 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_score_tip3);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                str = String.format(string3, Arrays.copyOf(new Object[]{String.valueOf(afterSleepAverageScore), String.valueOf(i)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                drawable = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_up);
                Intrinsics.checkNotNull(drawable);
            } else if (afterSleepAverageScore < beforeSleepAverageScore) {
                int i2 = beforeSleepAverageScore - afterSleepAverageScore;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String string4 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_score_tip1);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                string = String.format(string4, Arrays.copyOf(new Object[]{String.valueOf(i2)}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                String string5 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_score_tip4);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                str = String.format(string5, Arrays.copyOf(new Object[]{String.valueOf(afterSleepAverageScore), String.valueOf(i2)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                drawable = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_down);
                Intrinsics.checkNotNull(drawable);
            } else {
                String string6 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_score_tip2);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                String string7 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_score_tip5);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String str2 = String.format(string7, Arrays.copyOf(new Object[]{String.valueOf(afterSleepAverageScore)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                Drawable drawable2 = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_even);
                Intrinsics.checkNotNull(drawable2);
                string = string6;
                str = str2;
                drawable = drawable2;
            }
            TextView textView4 = this.tvDetailStatus;
            if (textView4 != null) {
                float f = this.imageViewHeight;
                textView4.setText(f09.b(str, (int) f, (int) f, drawable));
            }
            abj.a maxScore = sleepScoreComparedBean.getMaxScore();
            if (maxScore != null) {
                String string8 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_score_tip6);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                String str3 = String.format(string8, Arrays.copyOf(new Object[]{String.valueOf(maxScore.getSleepScore()), op9.d(maxScore.getTimestamp(), "MMMdd"), vgp.e(maxScore.getTimestamp())}, 3));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                TextView textView5 = this.tvDetailStatus2;
                if (textView5 != null) {
                    float f2 = this.imageViewHeight;
                    textView5.setText(f09.b(str3, (int) f2, (int) f2, n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_star)));
                }
            }
        } else if (afterSleepAverageScore > 0) {
            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
            String string9 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_score_tip7);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            string = String.format(string9, Arrays.copyOf(new Object[]{String.valueOf(afterSleepAverageScore)}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            abj.a maxScore2 = sleepScoreComparedBean.getMaxScore();
            TextView textView6 = this.tvDetailStatus2;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            if (maxScore2 != null && (textView = this.tvDetailStatus) != null) {
                String string10 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_score_tip6);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                String str4 = String.format(string10, Arrays.copyOf(new Object[]{String.valueOf(maxScore2.getSleepScore()), op9.d(maxScore2.getTimestamp(), "MMMdd"), vgp.e(maxScore2.getTimestamp())}, 3));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                textView.setText(str4);
            }
        } else if (beforeSleepAverageScore > 0) {
            string = n().getString(com.heytap.health.health_base.R$string.health_base_no_data);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextView textView7 = this.tvDetailStatus;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            TextView textView8 = this.tvDetailStatus2;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
        } else {
            string = n().getString(com.heytap.health.health_base.R$string.health_base_no_data);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextView textView9 = this.tvDetailStatus;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
            TextView textView10 = this.tvDetailStatus2;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
            WeekTrendLineChart weekTrendLineChart2 = this.weekTrendLineChart;
            if (weekTrendLineChart2 != null) {
                weekTrendLineChart2.setVisibility(8);
            }
        }
        TextView textView11 = this.tvStatus;
        if (textView11 != null) {
            textView11.setText(string);
        }
        WeekTrendLineChart weekTrendLineChart3 = this.weekTrendLineChart;
        if (weekTrendLineChart3 == null || weekTrendLineChart3.getVisibility() != 0) {
            return;
        }
        r(sleepScoreComparedBean);
    }

    public final void r(abj sleepScoreComparedBean) {
        boolean z = wv8.a.g(sleepScoreComparedBean.getAfterChartLowestVisibleTime()) == DayOfWeek.MONDAY;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Context contextN = n();
        int i = com.heytap.health.sleep.R$string.health_sleep_snore_time_range;
        String string = contextN.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = String.format(string, Arrays.copyOf(new Object[]{op9.d(sleepScoreComparedBean.getBeforeChartLowestVisibleTime(), "MMMdd"), op9.d(sleepScoreComparedBean.getBeforeChartHighestVisibleTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
        String string3 = n().getString(i);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = String.format(string3, Arrays.copyOf(new Object[]{op9.d(sleepScoreComparedBean.getAfterChartLowestVisibleTime(), "MMMdd"), op9.d(sleepScoreComparedBean.getAfterChartHighestVisibleTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(string4, "format(...)");
        int beforeSleepAverageScore = sleepScoreComparedBean.getBeforeSleepAverageScore();
        int afterSleepAverageScore = sleepScoreComparedBean.getAfterSleepAverageScore();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sleepScoreComparedBean.f().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            List listMutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(beforeSleepAverageScore));
            Context contextN2 = n();
            int i2 = com.heytap.health.sleep.R$color.health_sleep_b3b3b3;
            arrayList.add(new WeekTrendLineChart.SingleEntry(iIntValue, listMutableListOf, ContextCompat.getColor(contextN2, i2), CollectionsKt.listOf(Integer.valueOf(ContextCompat.getColor(n(), i2)))));
        }
        if (z) {
            string2 = n().getString(com.heytap.health.sleep.R$string.health_sleep_snore_last_week);
        }
        Intrinsics.checkNotNull(string2);
        WeekTrendLineChart.SingleChartData singleChartData = new WeekTrendLineChart.SingleChartData(string2, ContextCompat.getColor(n(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3), arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = sleepScoreComparedBean.b().iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            List listMutableListOf2 = CollectionsKt.mutableListOf(Integer.valueOf(afterSleepAverageScore));
            Context contextN3 = n();
            int i3 = com.heytap.health.sleep.R$color.health_sleep_7366FF;
            arrayList2.add(new WeekTrendLineChart.SingleEntry(iIntValue2, listMutableListOf2, ContextCompat.getColor(contextN3, i3), CollectionsKt.listOf(Integer.valueOf(ContextCompat.getColor(n(), i3)))));
        }
        if (z) {
            string4 = n().getString(com.heytap.health.sleep.R$string.health_sleep_snore_cur_week);
        }
        Intrinsics.checkNotNull(string4);
        Context contextN4 = n();
        int i4 = com.heytap.health.sleep.R$color.health_sleep_7366FF;
        WeekTrendLineChart.SingleChartData singleChartData2 = new WeekTrendLineChart.SingleChartData(string4, ContextCompat.getColor(contextN4, i4), arrayList2);
        Context contextN5 = n();
        int i5 = com.heytap.health.sleep.R$string.health_sleep_average_data_score_tip8;
        String string5 = contextN5.getString(i5);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        Context contextN6 = n();
        int i6 = com.heytap.health.sleep.R$string.health_sleep_score_fraction;
        WeekTrendLineChart.RightLineMsg rightLineMsg = new WeekTrendLineChart.RightLineMsg(string5, afterSleepAverageScore, afterSleepAverageScore + contextN6.getString(i6), ContextCompat.getColor(n(), i4));
        String string6 = n().getString(i5);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        WeekTrendLineChart.StepTrent stepTrent = new WeekTrendLineChart.StepTrent(singleChartData, singleChartData2, CollectionsKt.listOf((Object[]) new WeekTrendLineChart.RightLineMsg[]{rightLineMsg, new WeekTrendLineChart.RightLineMsg(string6, beforeSleepAverageScore, beforeSleepAverageScore + n().getString(i6), ContextCompat.getColor(n(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3))}));
        if (beforeSleepAverageScore == 0 || beforeSleepAverageScore == afterSleepAverageScore) {
            WeekTrendLineChart weekTrendLineChart = this.weekTrendLineChart;
            if (weekTrendLineChart != null) {
                weekTrendLineChart.refreshData(stepTrent, false);
                return;
            }
            return;
        }
        WeekTrendLineChart weekTrendLineChart2 = this.weekTrendLineChart;
        if (weekTrendLineChart2 != null) {
            weekTrendLineChart2.refreshData(stepTrent, true);
        }
    }
}
