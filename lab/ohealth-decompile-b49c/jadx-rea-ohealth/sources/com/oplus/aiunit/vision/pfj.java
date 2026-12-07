package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0011\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0018\u00100\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/oplus/aiunit/vision/pfj;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/qfj;", "sleepTimeComparedBean", "r", "(Lcom/oplus/aiunit/vision/qfj;)V", "afterTotalTime", "beforeTotalTime", "", "isWeekend", "Landroid/text/SpannableString;", "t", "(IIZ)Landroid/text/SpannableString;", "naturalWeek", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/qfj;Z)V", "sleepTime", "", "q", "(I)Ljava/lang/String;", TtmlNode.TAG_P, "Lcom/heytap/health/base/base/BaseFragment;", "getFragment", "()Lcom/heytap/health/base/base/BaseFragment;", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "tvStatus", "tvDetailStatus", "tvDetailStatus2", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "weekTrentChart", "", "u", UserInfo.SEX_FEMALE, "imageViewHeight", "v", "Lcom/oplus/aiunit/vision/qfj;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepTimeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepTimeCard.kt\ncom/heytap/health/sleep/week/card/SleepTimeCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,296:1\n1869#2,2:297\n1869#2,2:299\n*S KotlinDebug\n*F\n+ 1 SleepTimeCard.kt\ncom/heytap/health/sleep/week/card/SleepTimeCard\n*L\n241#1:297,2\n255#1:299,2\n*E\n"})
/* loaded from: classes11.dex */
public final class pfj extends ss8 {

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
    public WeekTrentChart weekTrentChart;

    /* renamed from: u, reason: from kotlin metadata */
    public float imageViewHeight;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public qfj sleepTimeComparedBean;

    public pfj(@NotNull BaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.sleep.R$layout.health_sleep_history_view_time_card;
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
        Context context2;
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
        View viewA4 = a(cardView, com.heytap.health.sleep.R$id.week_trent_chart);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.customChart.WeekTrentChart");
        WeekTrentChart weekTrentChart = (WeekTrentChart) viewA4;
        this.weekTrentChart = weekTrentChart;
        if (weekTrentChart != null) {
            context2 = context;
            weekTrentChart.setBuilder(new WeekTrentChart.Builder(context2, new WeekTrentChart.StepTrent(new WeekTrentChart.SingleChartData("", 0, CollectionsKt.emptyList()), new WeekTrentChart.SingleChartData("", 0, CollectionsKt.emptyList()), CollectionsKt.emptyList()), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 1020, null).drawRightLine(true).rightOffset(oth.a(context2, 62.0f)));
        } else {
            context2 = context;
        }
        this.imageViewHeight = UIUtil.dip(context2, 16.0f);
        qfj qfjVar = this.sleepTimeComparedBean;
        if (qfjVar != null) {
            r(qfjVar);
        }
    }

    public final String q(int sleepTime) {
        if (sleepTime % 60 == 0) {
            return "\u202a" + d3d.e(sleepTime / 60) + "H\u202c";
        }
        return "\u202a" + d3d.b(new BigDecimal(sleepTime / 60.0d).setScale(1, 1).doubleValue(), 1) + "H\u202c";
    }

    public final void r(@NotNull qfj sleepTimeComparedBean) {
        String string;
        Intrinsics.checkNotNullParameter(sleepTimeComparedBean, "sleepTimeComparedBean");
        this.sleepTimeComparedBean = sleepTimeComparedBean;
        if (this.tvStatus == null) {
            return;
        }
        boolean z = wv8.a.g(sleepTimeComparedBean.getAfterChartLowestVisibleTime()) == DayOfWeek.MONDAY;
        ofj afterSleepTimeData = sleepTimeComparedBean.getAfterSleepTimeData();
        int totalSleepAverageTime = afterSleepTimeData != null ? afterSleepTimeData.getTotalSleepAverageTime() : 0;
        ofj afterWorkingDaySleepTimeData = sleepTimeComparedBean.getAfterWorkingDaySleepTimeData();
        int totalSleepAverageTime2 = afterWorkingDaySleepTimeData != null ? afterWorkingDaySleepTimeData.getTotalSleepAverageTime() : 0;
        ofj afterWeekendDaySleepTimeData = sleepTimeComparedBean.getAfterWeekendDaySleepTimeData();
        int totalSleepAverageTime3 = afterWeekendDaySleepTimeData != null ? afterWeekendDaySleepTimeData.getTotalSleepAverageTime() : 0;
        ofj beforeSleepTimeData = sleepTimeComparedBean.getBeforeSleepTimeData();
        int totalSleepAverageTime4 = beforeSleepTimeData != null ? beforeSleepTimeData.getTotalSleepAverageTime() : 0;
        ofj beforeWorkingDaySleepTimeData = sleepTimeComparedBean.getBeforeWorkingDaySleepTimeData();
        int totalSleepAverageTime5 = beforeWorkingDaySleepTimeData != null ? beforeWorkingDaySleepTimeData.getTotalSleepAverageTime() : 0;
        ofj beforeWeekendDaySleepTimeData = sleepTimeComparedBean.getBeforeWeekendDaySleepTimeData();
        int totalSleepAverageTime6 = beforeWeekendDaySleepTimeData != null ? beforeWeekendDaySleepTimeData.getTotalSleepAverageTime() : 0;
        TextView textView = this.tvDetailStatus;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.tvDetailStatus2;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        WeekTrentChart weekTrentChart = this.weekTrentChart;
        if (weekTrentChart != null) {
            weekTrentChart.setVisibility(0);
        }
        if (totalSleepAverageTime > 0 && totalSleepAverageTime4 > 0) {
            if (totalSleepAverageTime > totalSleepAverageTime4) {
                String strC = j55.c(totalSleepAverageTime - totalSleepAverageTime4, false);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip1);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = String.format(string2, Arrays.copyOf(new Object[]{strC}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else if (totalSleepAverageTime < totalSleepAverageTime4) {
                String strC2 = j55.c(totalSleepAverageTime4 - totalSleepAverageTime, false);
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String string3 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip2);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                string = String.format(string3, Arrays.copyOf(new Object[]{strC2}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else {
                string = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip3);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            TextView textView3 = this.tvDetailStatus;
            if (textView3 != null) {
                textView3.setText(t(totalSleepAverageTime2, totalSleepAverageTime5, false));
            }
            if (totalSleepAverageTime3 > 0) {
                TextView textView4 = this.tvDetailStatus2;
                if (textView4 != null) {
                    textView4.setText(t(totalSleepAverageTime3, totalSleepAverageTime6, true));
                }
            } else {
                TextView textView5 = this.tvDetailStatus2;
                if (textView5 != null) {
                    textView5.setVisibility(8);
                }
            }
        } else if (totalSleepAverageTime > 0) {
            String strC3 = j55.c(totalSleepAverageTime, false);
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String string4 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip4);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            string = String.format(string4, Arrays.copyOf(new Object[]{strC3}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            ofj afterWorkingDaySleepTimeData2 = sleepTimeComparedBean.getAfterWorkingDaySleepTimeData();
            int totalSleepAverageTime7 = afterWorkingDaySleepTimeData2 != null ? afterWorkingDaySleepTimeData2.getTotalSleepAverageTime() : 0;
            ofj afterWeekendDaySleepTimeData2 = sleepTimeComparedBean.getAfterWeekendDaySleepTimeData();
            int totalSleepAverageTime8 = afterWeekendDaySleepTimeData2 != null ? afterWeekendDaySleepTimeData2.getTotalSleepAverageTime() : 0;
            TextView textView6 = this.tvDetailStatus;
            if (textView6 != null) {
                String string5 = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip13);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String str = String.format(string5, Arrays.copyOf(new Object[]{j55.c(totalSleepAverageTime7, true), j55.c(totalSleepAverageTime8, true)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView6.setText(str);
            }
            TextView textView7 = this.tvDetailStatus2;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
        } else if (totalSleepAverageTime4 > 0) {
            string = n().getString(com.heytap.health.health_base.R$string.health_base_no_data);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextView textView8 = this.tvDetailStatus;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
            TextView textView9 = this.tvDetailStatus2;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
        } else {
            string = n().getString(com.heytap.health.health_base.R$string.health_base_no_data);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextView textView10 = this.tvDetailStatus;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
            TextView textView11 = this.tvDetailStatus2;
            if (textView11 != null) {
                textView11.setVisibility(8);
            }
            WeekTrentChart weekTrentChart2 = this.weekTrentChart;
            if (weekTrentChart2 != null) {
                weekTrentChart2.setVisibility(8);
            }
        }
        TextView textView12 = this.tvStatus;
        if (textView12 != null) {
            textView12.setText(string);
        }
        if (!z) {
            TextView textView13 = this.tvDetailStatus;
            if (textView13 != null) {
                textView13.setVisibility(8);
            }
            TextView textView14 = this.tvDetailStatus2;
            if (textView14 != null) {
                textView14.setVisibility(8);
            }
        }
        WeekTrentChart weekTrentChart3 = this.weekTrentChart;
        if (weekTrentChart3 == null || weekTrentChart3.getVisibility() != 0) {
            return;
        }
        s(sleepTimeComparedBean, z);
    }

    public final void s(qfj sleepTimeComparedBean, boolean naturalWeek) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Context contextN = n();
        int i = com.heytap.health.sleep.R$string.health_sleep_snore_time_range;
        String string = contextN.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = String.format(string, Arrays.copyOf(new Object[]{op9.d(sleepTimeComparedBean.getBeforeChartLowestVisibleTime(), "MMMdd"), op9.d(sleepTimeComparedBean.getBeforeChartHighestVisibleTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
        String string3 = n().getString(i);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = String.format(string3, Arrays.copyOf(new Object[]{op9.d(sleepTimeComparedBean.getAfterChartLowestVisibleTime(), "MMMdd"), op9.d(sleepTimeComparedBean.getAfterChartHighestVisibleTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(string4, "format(...)");
        ofj beforeSleepTimeData = sleepTimeComparedBean.getBeforeSleepTimeData();
        int totalSleepAverageTime = beforeSleepTimeData != null ? beforeSleepTimeData.getTotalSleepAverageTime() : 0;
        ofj afterSleepTimeData = sleepTimeComparedBean.getAfterSleepTimeData();
        int totalSleepAverageTime2 = afterSleepTimeData != null ? afterSleepTimeData.getTotalSleepAverageTime() : 0;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sleepTimeComparedBean.i().iterator();
        while (it.hasNext()) {
            arrayList.add(new WeekTrentChart.SingleEntry((int) ((SleepDataStat) it.next()).getTotalSleepTime(), CollectionsKt.mutableListOf(Integer.valueOf(totalSleepAverageTime)), ContextCompat.getColor(n(), com.heytap.health.health_base.R$color.health_base_black_10alpha), CollectionsKt.listOf(Integer.valueOf(ContextCompat.getColor(n(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3)))));
        }
        if (naturalWeek) {
            string2 = n().getString(com.heytap.health.sleep.R$string.health_sleep_snore_last_week);
        }
        Intrinsics.checkNotNull(string2);
        WeekTrentChart.SingleChartData singleChartData = new WeekTrentChart.SingleChartData(string2, ContextCompat.getColor(n(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3), arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = sleepTimeComparedBean.c().iterator();
        while (it2.hasNext()) {
            arrayList2.add(new WeekTrentChart.SingleEntry((int) ((SleepDataStat) it2.next()).getTotalSleepTime(), CollectionsKt.mutableListOf(Integer.valueOf(totalSleepAverageTime2)), ContextCompat.getColor(n(), com.heytap.health.sleep.R$color.health_sleep_667366FF), CollectionsKt.listOf(Integer.valueOf(ContextCompat.getColor(n(), com.heytap.health.sleep.R$color.health_sleep_7366FF)))));
        }
        if (naturalWeek) {
            string4 = n().getString(com.heytap.health.sleep.R$string.health_sleep_snore_cur_week);
        }
        Intrinsics.checkNotNull(string4);
        Context contextN2 = n();
        int i2 = com.heytap.health.sleep.R$color.health_sleep_7366FF;
        WeekTrentChart.SingleChartData singleChartData2 = new WeekTrentChart.SingleChartData(string4, ContextCompat.getColor(contextN2, i2), arrayList2);
        Context contextN3 = n();
        int i3 = com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip;
        String string5 = contextN3.getString(i3);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        WeekTrentChart.RightLineMsg rightLineMsg = new WeekTrentChart.RightLineMsg(string5, totalSleepAverageTime2, q(totalSleepAverageTime2), ContextCompat.getColor(n(), i2));
        String string6 = n().getString(i3);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        WeekTrentChart.StepTrent stepTrent = new WeekTrentChart.StepTrent(singleChartData, singleChartData2, CollectionsKt.listOf((Object[]) new WeekTrentChart.RightLineMsg[]{rightLineMsg, new WeekTrentChart.RightLineMsg(string6, totalSleepAverageTime, q(totalSleepAverageTime), ContextCompat.getColor(n(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3))}));
        if (totalSleepAverageTime <= 0 || totalSleepAverageTime2 <= 0) {
            WeekTrentChart weekTrentChart = this.weekTrentChart;
            if (weekTrentChart != null) {
                weekTrentChart.refreshData(stepTrent, false);
                return;
            }
            return;
        }
        WeekTrentChart weekTrentChart2 = this.weekTrentChart;
        if (weekTrentChart2 != null) {
            weekTrentChart2.refreshData(stepTrent, true);
        }
    }

    public final SpannableString t(int afterTotalTime, int beforeTotalTime, boolean isWeekend) {
        String str;
        Drawable drawable;
        String strC = j55.c(afterTotalTime, false);
        if (afterTotalTime > beforeTotalTime) {
            String strC2 = j55.c(afterTotalTime - beforeTotalTime, false);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = n().getString(isWeekend ? com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip10_1 : com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip7_1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            str = String.format(string, Arrays.copyOf(new Object[]{strC, strC2}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            drawable = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_up);
            Intrinsics.checkNotNull(drawable);
        } else if (afterTotalTime < beforeTotalTime) {
            String strC3 = j55.c(beforeTotalTime - afterTotalTime, false);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = n().getString(isWeekend ? com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip11_1 : com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip8_1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str = String.format(string2, Arrays.copyOf(new Object[]{strC, strC3}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            drawable = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_down);
            Intrinsics.checkNotNull(drawable);
        } else {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String string3 = n().getString(isWeekend ? com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip12_1 : com.heytap.health.sleep.R$string.health_sleep_average_data_time_tip9_1);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            str = String.format(string3, Arrays.copyOf(new Object[]{strC}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            drawable = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_even);
            Intrinsics.checkNotNull(drawable);
        }
        float f = this.imageViewHeight;
        SpannableString spannableStringB = f09.b(str, (int) f, (int) f, drawable);
        Intrinsics.checkNotNullExpressionValue(spannableStringB, "setImageSpanToEnd(...)");
        return spannableStringB;
    }
}
