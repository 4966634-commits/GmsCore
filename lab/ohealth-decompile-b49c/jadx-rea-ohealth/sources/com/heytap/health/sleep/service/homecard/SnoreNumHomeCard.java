package com.heytap.health.sleep.service.homecard;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$plurals;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.service.homecard.SnoreNumHomeCard;
import com.oplus.aiunit.vision.f09;
import com.oplus.aiunit.vision.npj;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0005J5\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010\u001b\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R*\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/heytap/health/sleep/service/homecard/SnoreNumHomeCard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "lastWeekAverageSnoreNum", "curWeekAverageSnoreNum", "", "lastWeekTimeRangeStr", "curWeekTimeRangeStr", "", "f", "(IILjava/lang/String;Ljava/lang/String;)V", "c", "Lcom/oplus/aiunit/vision/npj;", "snoreRangeControlBean", "", "borderStartTime", "borderEndTime", "curDayStartTime", "curDayEndTime", "e", "(Lcom/oplus/aiunit/vision/npj;JJJJ)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "Landroid/view/View;", "j", "Landroid/view/View;", "rootView", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "tvTitle", CmcdData.STREAM_TYPE_LIVE, "tvStatus", "Landroid/widget/LinearLayout;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/widget/LinearLayout;", "linBottom", "", "n", "Ljava/util/List;", "lastWeekList", "o", "curWeekList", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", TtmlNode.TAG_P, "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "weekTrentChart", "q", "J", "r", CmcdData.STREAMING_FORMAT_SS, "t", "Lkotlin/Function0;", "u", "Lkotlin/jvm/functions/Function0;", "getOnCardClick", "()Lkotlin/jvm/functions/Function0;", "setOnCardClick", "(Lkotlin/jvm/functions/Function0;)V", "onCardClick", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreNumHomeCard extends ConstraintLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Context context;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public TextView tvTitle;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public TextView tvStatus;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public LinearLayout linBottom;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> lastWeekList;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> curWeekList;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public WeekTrentChart weekTrentChart;

    /* renamed from: q, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: r, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: s, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: t, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onCardClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoreNumHomeCard(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lastWeekList = new ArrayList();
        this.curWeekList = new ArrayList();
        this.context = context;
    }

    public static final void d(SnoreNumHomeCard snoreNumHomeCard, View view) {
        Function0<Unit> function0 = snoreNumHomeCard.onCardClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void f(int lastWeekAverageSnoreNum, int curWeekAverageSnoreNum, String lastWeekTimeRangeStr, String curWeekTimeRangeStr) {
        ArrayList arrayList = new ArrayList();
        int size = this.lastWeekList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new WeekTrentChart.SingleEntry(this.lastWeekList.get(i).intValue(), CollectionsKt.mutableListOf(Integer.valueOf(lastWeekAverageSnoreNum), Integer.valueOf(curWeekAverageSnoreNum)), ContextCompat.getColor(this.context, R$color.health_base_black_10alpha), CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ContextCompat.getColor(this.context, com.heytap.health.sleep.R$color.health_sleep_b3b3b3)), Integer.valueOf(ContextCompat.getColor(this.context, com.heytap.health.sleep.R$color.health_sleep_7366FF))})));
        }
        WeekTrentChart.SingleChartData singleChartData = new WeekTrentChart.SingleChartData(lastWeekTimeRangeStr, ContextCompat.getColor(this.context, com.heytap.health.sleep.R$color.health_sleep_b3b3b3), arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size2 = this.curWeekList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            int iIntValue = this.curWeekList.get(i2).intValue();
            List listMutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(lastWeekAverageSnoreNum), Integer.valueOf(curWeekAverageSnoreNum));
            Context context = this.context;
            int i3 = com.heytap.health.sleep.R$color.health_sleep_7366FF;
            arrayList2.add(new WeekTrentChart.SingleEntry(iIntValue, listMutableListOf, ContextCompat.getColor(context, i3), CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ContextCompat.getColor(this.context, com.heytap.health.sleep.R$color.health_sleep_b3b3b3)), Integer.valueOf(ContextCompat.getColor(this.context, i3))})));
        }
        Context context2 = this.context;
        int i4 = com.heytap.health.sleep.R$color.health_sleep_7366FF;
        WeekTrentChart.SingleChartData singleChartData2 = new WeekTrentChart.SingleChartData(curWeekTimeRangeStr, ContextCompat.getColor(context2, i4), arrayList2);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Context context3 = this.context;
        int i5 = R$string.health_sleep_count;
        String string = context3.getString(i5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(curWeekAverageSnoreNum)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        WeekTrentChart.RightLineMsg rightLineMsg = new WeekTrentChart.RightLineMsg("", curWeekAverageSnoreNum, str, ContextCompat.getColor(this.context, i4));
        String string2 = this.context.getString(i5);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(lastWeekAverageSnoreNum)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        WeekTrentChart.StepTrent stepTrent = new WeekTrentChart.StepTrent(singleChartData, singleChartData2, CollectionsKt.listOf((Object[]) new WeekTrentChart.RightLineMsg[]{rightLineMsg, new WeekTrentChart.RightLineMsg("", lastWeekAverageSnoreNum, str2, ContextCompat.getColor(this.context, com.heytap.health.sleep.R$color.health_sleep_b3b3b3))}));
        WeekTrentChart weekTrentChart = this.weekTrentChart;
        if (weekTrentChart != null) {
            weekTrentChart.refreshData(stepTrent, true);
        }
    }

    public final void c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.health_sleep_snore_card_view, (ViewGroup) this, true);
        this.rootView = findViewById(R$id.rootView);
        this.tvTitle = (TextView) findViewById(R$id.tv_title);
        this.tvStatus = (TextView) findViewById(R$id.tv_status);
        this.linBottom = (LinearLayout) findViewById(R$id.lin_bottom);
        View view = this.rootView;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.moj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SnoreNumHomeCard.d(this.i, view2);
                }
            });
        }
        this.weekTrentChart = new WeekTrentChart.Builder(context, new WeekTrentChart.StepTrent(new WeekTrentChart.SingleChartData("", 0, CollectionsKt.emptyList()), new WeekTrentChart.SingleChartData("", 0, CollectionsKt.emptyList()), CollectionsKt.emptyList()), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 1020, null).drawRightLine(true).build();
        LinearLayout linearLayout = this.linBottom;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        LinearLayout linearLayout2 = this.linBottom;
        if (linearLayout2 != null) {
            linearLayout2.addView(this.weekTrentChart, new FrameLayout.LayoutParams(-1, oth.a(context, 138.0f)));
        }
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(context.getString(R$string.health_sleep_snore_count));
        }
    }

    public final void e(@NotNull npj snoreRangeControlBean, long borderStartTime, long borderEndTime, long curDayStartTime, long curDayEndTime) {
        String string;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(snoreRangeControlBean, "snoreRangeControlBean");
        this.borderStartTime = borderStartTime;
        this.borderEndTime = borderEndTime;
        this.curDayStartTime = curDayStartTime;
        this.curDayEndTime = curDayEndTime;
        this.lastWeekList.clear();
        int leftIndex = snoreRangeControlBean.getLeftIndex();
        int snoreSumNum = 0;
        int i = 0;
        for (int lastRangeLeftIndex = snoreRangeControlBean.getLastRangeLeftIndex(); lastRangeLeftIndex < leftIndex; lastRangeLeftIndex++) {
            List<SnoreLevelData> listA = snoreRangeControlBean.a();
            Intrinsics.checkNotNull(listA);
            SnoreLevelData snoreLevelData = listA.get(lastRangeLeftIndex);
            snoreSumNum += (int) snoreLevelData.getSnoreSumNum();
            this.lastWeekList.add(Integer.valueOf((int) snoreLevelData.getSnoreSumNum()));
            if (snoreLevelData.getSnoreSumNum() > 0.0f) {
                i++;
            }
        }
        if (this.lastWeekList.isEmpty()) {
            this.lastWeekList.add(0);
        }
        this.curWeekList.clear();
        int leftIndex2 = snoreRangeControlBean.getLeftIndex();
        int rightIndex = snoreRangeControlBean.getRightIndex();
        int snoreSumNum2 = 0;
        int i2 = 0;
        if (leftIndex2 <= rightIndex) {
            while (true) {
                List<SnoreLevelData> listA2 = snoreRangeControlBean.a();
                Intrinsics.checkNotNull(listA2);
                SnoreLevelData snoreLevelData2 = listA2.get(leftIndex2);
                snoreSumNum2 += (int) snoreLevelData2.getSnoreSumNum();
                this.curWeekList.add(Integer.valueOf((int) snoreLevelData2.getSnoreSumNum()));
                if (snoreLevelData2.getSnoreSumNum() > 0.0f) {
                    i2++;
                }
                if (leftIndex2 == rightIndex) {
                    break;
                } else {
                    leftIndex2++;
                }
            }
        }
        if (this.curWeekList.isEmpty()) {
            this.curWeekList.add(0);
        }
        int i3 = i > 0 ? snoreSumNum / i : 0;
        int i4 = i2 > 0 ? snoreSumNum2 / i2 : 0;
        float fDip = UIUtil.dip(this.context, 16.0f);
        LinearLayout linearLayout = this.linBottom;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Context context = this.context;
        int i5 = R$string.health_sleep_snore_time_range;
        String string2 = context.getString(i5);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{op9.d(snoreRangeControlBean.getLastWeekStartTime(), "MMMdd"), op9.d(snoreRangeControlBean.getLastWeekEndTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string3 = this.context.getString(i5);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str2 = String.format(string3, Arrays.copyOf(new Object[]{op9.d(snoreRangeControlBean.getStartTime(), "MMMdd"), op9.d(snoreRangeControlBean.getEndTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        TextView textView = this.tvStatus;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (i3 == 0 && i4 == 0) {
            TextView textView2 = this.tvStatus;
            if (textView2 != null) {
                textView2.setText(R$string.health_sleep_common_no_data);
                return;
            }
            return;
        }
        if (i4 <= 0) {
            TextView textView3 = this.tvStatus;
            if (textView3 != null) {
                textView3.setText(R$string.health_sleep_common_no_data);
                return;
            }
            return;
        }
        if (i3 <= 0) {
            TextView textView4 = this.tvStatus;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.linBottom;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            f(i3, i4, str, str2);
            return;
        }
        if (i4 > i3) {
            int i6 = i4 - i3;
            String quantityString = this.context.getResources().getQuantityString(R$plurals.health_sleep_snore_week_num_tip2, i6);
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            string = String.format(quantityString, Arrays.copyOf(new Object[]{Integer.valueOf(i6)}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            drawable = this.context.getDrawable(R$drawable.health_sleep_ic_flag_up);
            Intrinsics.checkNotNull(drawable);
        } else if (i4 < i3) {
            int i7 = i3 - i4;
            String quantityString2 = this.context.getResources().getQuantityString(R$plurals.health_sleep_snore_week_num_tip3, i7);
            Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
            string = String.format(quantityString2, Arrays.copyOf(new Object[]{Integer.valueOf(i7)}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            drawable = this.context.getDrawable(R$drawable.health_sleep_ic_flag_down);
            Intrinsics.checkNotNull(drawable);
        } else {
            string = this.context.getString(R$string.health_sleep_snore_week_time_tip4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            drawable = this.context.getDrawable(R$drawable.health_sleep_ic_flag_even);
            Intrinsics.checkNotNull(drawable);
        }
        TextView textView5 = this.tvStatus;
        if (textView5 != null) {
            int i8 = (int) fDip;
            textView5.setText(f09.b(string, i8, i8, drawable));
        }
        String string4 = this.context.getString(R$string.health_sleep_snore_week_num_tip1_1);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Intrinsics.checkNotNullExpressionValue(String.format(string4, Arrays.copyOf(new Object[]{str2, String.valueOf(i4)}, 2)), "format(...)");
        LinearLayout linearLayout3 = this.linBottom;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        f(i3, i4, str, str2);
    }

    @Nullable
    public final Function0<Unit> getOnCardClick() {
        return this.onCardClick;
    }

    public final void setOnCardClick(@Nullable Function0<Unit> function0) {
        this.onCardClick = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoreNumHomeCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lastWeekList = new ArrayList();
        this.curWeekList = new ArrayList();
        this.context = context;
        c(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoreNumHomeCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lastWeekList = new ArrayList();
        this.curWeekList = new ArrayList();
        this.context = context;
        c(context);
    }
}
