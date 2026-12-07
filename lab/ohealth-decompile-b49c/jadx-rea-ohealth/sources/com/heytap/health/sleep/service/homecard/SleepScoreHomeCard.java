package com.heytap.health.sleep.service.homecard;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.customChart.WeekTrendLineChart;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.sleep.R$color;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.service.homecard.SleepScoreHomeCard;
import com.oplus.aiunit.vision.abj;
import com.oplus.aiunit.vision.f09;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.vgp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/heytap/health/sleep/service/homecard/SleepScoreHomeCard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/oplus/aiunit/vision/abj;", "sleepScoreComparedBean", "", "setChartData", "(Lcom/oplus/aiunit/vision/abj;)V", "c", "e", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "tvDetailStatus", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart;", "j", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart;", "weekTrendLineChart", "Landroid/widget/FrameLayout;", "k", "Landroid/widget/FrameLayout;", "cardHeelLayout", "", CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_FEMALE, "imageViewHeight", "", CmcdData.OBJECT_TYPE_MANIFEST, "J", "startTime", "Lkotlin/Function0;", "n", "Lkotlin/jvm/functions/Function0;", "getOnCardClick", "()Lkotlin/jvm/functions/Function0;", "setOnCardClick", "(Lkotlin/jvm/functions/Function0;)V", "onCardClick", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepScoreHomeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreHomeCard.kt\ncom/heytap/health/sleep/service/homecard/SleepScoreHomeCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n1869#2,2:211\n1869#2,2:213\n*S KotlinDebug\n*F\n+ 1 SleepScoreHomeCard.kt\ncom/heytap/health/sleep/service/homecard/SleepScoreHomeCard\n*L\n156#1:211,2\n169#1:213,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepScoreHomeCard extends ConstraintLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public TextView tvDetailStatus;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public WeekTrendLineChart weekTrendLineChart;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public FrameLayout cardHeelLayout;

    /* renamed from: l, reason: from kotlin metadata */
    public float imageViewHeight;

    /* renamed from: m, reason: from kotlin metadata */
    public long startTime;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onCardClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepScoreHomeCard(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void d(SleepScoreHomeCard sleepScoreHomeCard, View view) {
        long j = sleepScoreHomeCard.startTime;
        Function0<Unit> function0 = sleepScoreHomeCard.onCardClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setChartData(abj sleepScoreComparedBean) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Context context = getContext();
        int i = R$string.health_sleep_snore_time_range;
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{op9.d(sleepScoreComparedBean.getBeforeChartLowestVisibleTime(), "MMMdd"), op9.d(sleepScoreComparedBean.getBeforeChartHighestVisibleTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string2 = getContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{op9.d(sleepScoreComparedBean.getAfterChartLowestVisibleTime(), "MMMdd"), op9.d(sleepScoreComparedBean.getAfterChartHighestVisibleTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        int beforeSleepAverageScore = sleepScoreComparedBean.getBeforeSleepAverageScore();
        int afterSleepAverageScore = sleepScoreComparedBean.getAfterSleepAverageScore();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sleepScoreComparedBean.f().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            List listMutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(beforeSleepAverageScore));
            Context context2 = getContext();
            int i2 = R$color.health_sleep_b3b3b3;
            arrayList.add(new WeekTrendLineChart.SingleEntry(iIntValue, listMutableListOf, ContextCompat.getColor(context2, i2), CollectionsKt.listOf(Integer.valueOf(ContextCompat.getColor(getContext(), i2)))));
        }
        WeekTrendLineChart.SingleChartData singleChartData = new WeekTrendLineChart.SingleChartData(str, ContextCompat.getColor(getContext(), R$color.health_sleep_b3b3b3), arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = sleepScoreComparedBean.b().iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            List listMutableListOf2 = CollectionsKt.mutableListOf(Integer.valueOf(afterSleepAverageScore));
            Context context3 = getContext();
            int i3 = R$color.health_sleep_7366FF;
            arrayList2.add(new WeekTrendLineChart.SingleEntry(iIntValue2, listMutableListOf2, ContextCompat.getColor(context3, i3), CollectionsKt.listOf(Integer.valueOf(ContextCompat.getColor(getContext(), i3)))));
        }
        Context context4 = getContext();
        int i4 = R$color.health_sleep_7366FF;
        WeekTrendLineChart.SingleChartData singleChartData2 = new WeekTrendLineChart.SingleChartData(str2, ContextCompat.getColor(context4, i4), arrayList2);
        Context context5 = getContext();
        int i5 = R$string.health_sleep_average_data_score_tip8;
        String string3 = context5.getString(i5);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Context context6 = getContext();
        int i6 = R$string.health_sleep_score_fraction;
        WeekTrendLineChart.RightLineMsg rightLineMsg = new WeekTrendLineChart.RightLineMsg(string3, afterSleepAverageScore, afterSleepAverageScore + context6.getString(i6), ContextCompat.getColor(getContext(), i4));
        String string4 = getContext().getString(i5);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        WeekTrendLineChart.StepTrent stepTrent = new WeekTrendLineChart.StepTrent(singleChartData, singleChartData2, CollectionsKt.listOf((Object[]) new WeekTrendLineChart.RightLineMsg[]{rightLineMsg, new WeekTrendLineChart.RightLineMsg(string4, beforeSleepAverageScore, beforeSleepAverageScore + getContext().getString(i6), ContextCompat.getColor(getContext(), R$color.health_sleep_b3b3b3))}));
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

    public final void c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.health_sleep_score_home_card, (ViewGroup) this, true);
        this.tvDetailStatus = (TextView) findViewById(R$id.tv_detail_status);
        this.weekTrendLineChart = (WeekTrendLineChart) findViewById(R$id.week_trend_line_chart);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.card_hell_layout);
        this.cardHeelLayout = frameLayout;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hbj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SleepScoreHomeCard.d(this.i, view);
                }
            });
        }
        WeekTrendLineChart weekTrendLineChart = this.weekTrendLineChart;
        if (weekTrendLineChart != null) {
            weekTrendLineChart.setFillLeftDrawable(ContextCompat.getDrawable(context, R$drawable.health_sleep_bg_last_week_score_fill));
        }
        WeekTrendLineChart weekTrendLineChart2 = this.weekTrendLineChart;
        if (weekTrendLineChart2 != null) {
            weekTrendLineChart2.setFillRightDrawable(ContextCompat.getDrawable(context, R$drawable.health_sleep_bg_sleep_cur_week_score_fill));
        }
        this.imageViewHeight = UIUtil.dip(context, 16.0f);
    }

    public final void e(@NotNull abj sleepScoreComparedBean) {
        TextView textView;
        String string;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(sleepScoreComparedBean, "sleepScoreComparedBean");
        this.startTime = sleepScoreComparedBean.getAfterChartLowestVisibleTime();
        int beforeSleepAverageScore = sleepScoreComparedBean.getBeforeSleepAverageScore();
        int afterSleepAverageScore = sleepScoreComparedBean.getAfterSleepAverageScore();
        TextView textView2 = this.tvDetailStatus;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        WeekTrendLineChart weekTrendLineChart = this.weekTrendLineChart;
        if (weekTrendLineChart != null) {
            weekTrendLineChart.setVisibility(0);
        }
        if (beforeSleepAverageScore > 0 && afterSleepAverageScore > 0) {
            if (afterSleepAverageScore > beforeSleepAverageScore) {
                int i = afterSleepAverageScore - beforeSleepAverageScore;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = getContext().getString(R$string.health_sleep_average_data_score_tip);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                drawable = getContext().getDrawable(R$drawable.health_sleep_ic_flag_up);
                Intrinsics.checkNotNull(drawable);
            } else if (afterSleepAverageScore < beforeSleepAverageScore) {
                int i2 = beforeSleepAverageScore - afterSleepAverageScore;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String string3 = getContext().getString(R$string.health_sleep_average_data_score_tip1);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                string = String.format(string3, Arrays.copyOf(new Object[]{String.valueOf(i2)}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                drawable = getContext().getDrawable(R$drawable.health_sleep_ic_flag_down);
                Intrinsics.checkNotNull(drawable);
            } else {
                string = getContext().getString(R$string.health_sleep_average_data_score_tip2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                drawable = getContext().getDrawable(R$drawable.health_sleep_ic_flag_even);
                Intrinsics.checkNotNull(drawable);
            }
            TextView textView3 = this.tvDetailStatus;
            if (textView3 != null) {
                float f = this.imageViewHeight;
                textView3.setText(f09.b(string, (int) f, (int) f, drawable));
            }
        } else if (afterSleepAverageScore > 0) {
            abj.a maxScore = sleepScoreComparedBean.getMaxScore();
            if (maxScore != null && (textView = this.tvDetailStatus) != null) {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                String string4 = getContext().getString(R$string.health_sleep_average_data_score_tip6);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String str = String.format(string4, Arrays.copyOf(new Object[]{String.valueOf(maxScore.getSleepScore()), op9.d(maxScore.getTimestamp(), "MMMdd"), vgp.e(maxScore.getTimestamp())}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }
        } else if (beforeSleepAverageScore > 0) {
            TextView textView4 = this.tvDetailStatus;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
        } else {
            TextView textView5 = this.tvDetailStatus;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            WeekTrendLineChart weekTrendLineChart2 = this.weekTrendLineChart;
            if (weekTrendLineChart2 != null) {
                weekTrendLineChart2.setVisibility(8);
            }
        }
        WeekTrendLineChart weekTrendLineChart3 = this.weekTrendLineChart;
        if (weekTrendLineChart3 == null || weekTrendLineChart3.getVisibility() != 0) {
            return;
        }
        setChartData(sleepScoreComparedBean);
    }

    @Nullable
    public final Function0<Unit> getOnCardClick() {
        return this.onCardClick;
    }

    public final void setOnCardClick(@Nullable Function0<Unit> function0) {
        this.onCardClick = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepScoreHomeCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        c(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepScoreHomeCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        c(context);
    }
}
