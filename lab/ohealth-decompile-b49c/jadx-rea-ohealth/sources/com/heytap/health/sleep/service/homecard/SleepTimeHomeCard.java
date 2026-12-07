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
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.service.homecard.SleepTimeHomeCard;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f09;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.ofj;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qfj;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R*\u00102\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/health/sleep/service/homecard/SleepTimeHomeCard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/oplus/aiunit/vision/qfj;", "sleepTimeComparedBean", "", "setChartData", "(Lcom/oplus/aiunit/vision/qfj;)V", "sleepTime", "", "c", "(I)Ljava/lang/String;", "d", "f", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "tvDetailStatus", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "j", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "weekTrentChart", "Landroid/widget/FrameLayout;", "k", "Landroid/widget/FrameLayout;", "cardHeelLayout", "", CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_FEMALE, "imageViewHeight", "", CmcdData.OBJECT_TYPE_MANIFEST, "J", "startTime", "Lkotlin/Function0;", "n", "Lkotlin/jvm/functions/Function0;", "getOnCardClick", "()Lkotlin/jvm/functions/Function0;", "setOnCardClick", "(Lkotlin/jvm/functions/Function0;)V", "onCardClick", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepTimeHomeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepTimeHomeCard.kt\ncom/heytap/health/sleep/service/homecard/SleepTimeHomeCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,262:1\n1869#2,2:263\n1869#2,2:265\n*S KotlinDebug\n*F\n+ 1 SleepTimeHomeCard.kt\ncom/heytap/health/sleep/service/homecard/SleepTimeHomeCard\n*L\n180#1:263,2\n201#1:265,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepTimeHomeCard extends ConstraintLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public TextView tvDetailStatus;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public WeekTrentChart weekTrentChart;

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
    public SleepTimeHomeCard(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String c(int sleepTime) {
        if (sleepTime % 60 == 0) {
            return "\u202a" + d3d.e(sleepTime / 60) + "H\u202c";
        }
        return "\u202a" + d3d.b(new BigDecimal(sleepTime / 60.0d).setScale(1, 1).doubleValue(), 1) + "H\u202c";
    }

    public static final void e(SleepTimeHomeCard sleepTimeHomeCard, View view) {
        long j = sleepTimeHomeCard.startTime;
        Function0<Unit> function0 = sleepTimeHomeCard.onCardClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setChartData(qfj sleepTimeComparedBean) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Context context = getContext();
        int i = R$string.health_sleep_snore_time_range;
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{op9.d(sleepTimeComparedBean.getBeforeChartLowestVisibleTime(), "MMMdd"), op9.d(sleepTimeComparedBean.getBeforeChartHighestVisibleTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string2 = getContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{op9.d(sleepTimeComparedBean.getAfterChartLowestVisibleTime(), "MMMdd"), op9.d(sleepTimeComparedBean.getAfterChartHighestVisibleTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ofj beforeSleepTimeData = sleepTimeComparedBean.getBeforeSleepTimeData();
        int totalSleepAverageTime = beforeSleepTimeData != null ? beforeSleepTimeData.getTotalSleepAverageTime() : 0;
        ofj afterSleepTimeData = sleepTimeComparedBean.getAfterSleepTimeData();
        int totalSleepAverageTime2 = afterSleepTimeData != null ? afterSleepTimeData.getTotalSleepAverageTime() : 0;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sleepTimeComparedBean.i().iterator();
        while (it.hasNext()) {
            arrayList.add(new WeekTrentChart.SingleEntry((int) ((SleepDataStat) it.next()).getTotalSleepTime(), CollectionsKt.mutableListOf(Integer.valueOf(totalSleepAverageTime)), ContextCompat.getColor(getContext(), R$color.health_base_black_10alpha), CollectionsKt.listOf(Integer.valueOf(ContextCompat.getColor(getContext(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3)))));
        }
        WeekTrentChart.SingleChartData singleChartData = new WeekTrentChart.SingleChartData(str, ContextCompat.getColor(getContext(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3), arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = sleepTimeComparedBean.c().iterator();
        while (it2.hasNext()) {
            arrayList2.add(new WeekTrentChart.SingleEntry((int) ((SleepDataStat) it2.next()).getTotalSleepTime(), CollectionsKt.mutableListOf(Integer.valueOf(totalSleepAverageTime2)), ContextCompat.getColor(getContext(), com.heytap.health.sleep.R$color.health_sleep_667366FF), CollectionsKt.listOf(Integer.valueOf(ContextCompat.getColor(getContext(), com.heytap.health.sleep.R$color.health_sleep_7366FF)))));
        }
        Context context2 = getContext();
        int i2 = com.heytap.health.sleep.R$color.health_sleep_7366FF;
        WeekTrentChart.SingleChartData singleChartData2 = new WeekTrentChart.SingleChartData(str2, ContextCompat.getColor(context2, i2), arrayList2);
        Context context3 = getContext();
        int i3 = R$string.health_sleep_average_data_time_tip;
        String string3 = context3.getString(i3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        WeekTrentChart.RightLineMsg rightLineMsg = new WeekTrentChart.RightLineMsg(string3, totalSleepAverageTime2, c(totalSleepAverageTime2), ContextCompat.getColor(getContext(), i2));
        String string4 = getContext().getString(i3);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        WeekTrentChart.StepTrent stepTrent = new WeekTrentChart.StepTrent(singleChartData, singleChartData2, CollectionsKt.listOf((Object[]) new WeekTrentChart.RightLineMsg[]{rightLineMsg, new WeekTrentChart.RightLineMsg(string4, totalSleepAverageTime, c(totalSleepAverageTime), ContextCompat.getColor(getContext(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3))}));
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

    public final void d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.health_sleep_time_home_card, (ViewGroup) this, true);
        this.tvDetailStatus = (TextView) findViewById(R$id.tv_detail_status);
        this.weekTrentChart = (WeekTrentChart) findViewById(R$id.week_trent_chart);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.card_hell_layout);
        this.cardHeelLayout = frameLayout;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rfj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SleepTimeHomeCard.e(this.i, view);
                }
            });
        }
        WeekTrentChart weekTrentChart = this.weekTrentChart;
        if (weekTrentChart != null) {
            weekTrentChart.setBuilder(new WeekTrentChart.Builder(context, new WeekTrentChart.StepTrent(new WeekTrentChart.SingleChartData("", 0, CollectionsKt.emptyList()), new WeekTrentChart.SingleChartData("", 0, CollectionsKt.emptyList()), CollectionsKt.emptyList()), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 1020, null).drawRightLine(true).rightOffset(oth.a(context, 62.0f)));
        }
        this.imageViewHeight = UIUtil.dip(context, 16.0f);
    }

    public final void f(@NotNull qfj sleepTimeComparedBean) {
        String string;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(sleepTimeComparedBean, "sleepTimeComparedBean");
        this.startTime = sleepTimeComparedBean.getAfterChartLowestVisibleTime();
        ofj afterSleepTimeData = sleepTimeComparedBean.getAfterSleepTimeData();
        int totalSleepAverageTime = afterSleepTimeData != null ? afterSleepTimeData.getTotalSleepAverageTime() : 0;
        ofj beforeSleepTimeData = sleepTimeComparedBean.getBeforeSleepTimeData();
        int totalSleepAverageTime2 = beforeSleepTimeData != null ? beforeSleepTimeData.getTotalSleepAverageTime() : 0;
        TextView textView = this.tvDetailStatus;
        if (textView != null) {
            textView.setVisibility(0);
        }
        WeekTrentChart weekTrentChart = this.weekTrentChart;
        if (weekTrentChart != null) {
            weekTrentChart.setVisibility(0);
        }
        if (totalSleepAverageTime <= 0 || totalSleepAverageTime2 <= 0) {
            return;
        }
        if (totalSleepAverageTime > totalSleepAverageTime2) {
            String strC = j55.c(totalSleepAverageTime - totalSleepAverageTime2, false);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string2 = getContext().getString(R$string.health_sleep_average_data_time_tip1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string = String.format(string2, Arrays.copyOf(new Object[]{strC}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            drawable = getContext().getDrawable(R$drawable.health_sleep_ic_flag_up);
            Intrinsics.checkNotNull(drawable);
        } else if (totalSleepAverageTime < totalSleepAverageTime2) {
            String strC2 = j55.c(totalSleepAverageTime2 - totalSleepAverageTime, false);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string3 = getContext().getString(R$string.health_sleep_average_data_time_tip2);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            string = String.format(string3, Arrays.copyOf(new Object[]{strC2}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            drawable = getContext().getDrawable(R$drawable.health_sleep_ic_flag_down);
            Intrinsics.checkNotNull(drawable);
        } else {
            string = getContext().getString(R$string.health_sleep_average_data_time_tip3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            drawable = getContext().getDrawable(R$drawable.health_sleep_ic_flag_even);
            Intrinsics.checkNotNull(drawable);
        }
        TextView textView2 = this.tvDetailStatus;
        if (textView2 != null) {
            float f = this.imageViewHeight;
            textView2.setText(f09.b(string, (int) f, (int) f, drawable));
        }
        WeekTrentChart weekTrentChart2 = this.weekTrentChart;
        if (weekTrentChart2 == null || weekTrentChart2.getVisibility() != 0) {
            return;
        }
        setChartData(sleepTimeComparedBean);
    }

    @Nullable
    public final Function0<Unit> getOnCardClick() {
        return this.onCardClick;
    }

    public final void setOnCardClick(@Nullable Function0<Unit> function0) {
        this.onCardClick = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepTimeHomeCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        d(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepTimeHomeCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        d(context);
    }
}
