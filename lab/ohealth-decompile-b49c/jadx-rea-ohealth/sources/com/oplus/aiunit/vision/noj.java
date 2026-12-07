package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\"R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\b0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/noj;", "Lcom/oplus/aiunit/vision/mpj;", "Lcom/heytap/health/base/base/BaseFragment;", "mFragment", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Landroid/view/ViewGroup;)V", "", "lastWeekAverageSnoreNum", "curWeekAverageSnoreNum", "", "naturalWeek", "", "lastWeekTimeRangeStr", "curWeekTimeRangeStr", "", "q", "(IIZLjava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "view", "b", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/npj;", "snoreRangeControlBean", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/npj;)V", "g", "Landroid/view/View;", "rootView", "Landroid/widget/TextView;", CmcdData.STREAMING_FORMAT_HLS, "Landroid/widget/TextView;", "tvTitle", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "tvStatus", "j", "tvDetailStatus", "Landroid/widget/LinearLayout;", "k", "Landroid/widget/LinearLayout;", "linBottom", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "lastWeekList", CmcdData.OBJECT_TYPE_MANIFEST, "curWeekList", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "n", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "weekTrentChart", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class noj extends mpj {

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public TextView tvTitle;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public TextView tvStatus;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public TextView tvDetailStatus;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public LinearLayout linBottom;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> lastWeekList;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> curWeekList;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public WeekTrentChart weekTrentChart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public noj(@NotNull BaseFragment mFragment, @NotNull ViewGroup viewGroup) {
        super(mFragment, viewGroup);
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.lastWeekList = new ArrayList();
        this.curWeekList = new ArrayList();
    }

    private final void q(int lastWeekAverageSnoreNum, int curWeekAverageSnoreNum, boolean naturalWeek, String lastWeekTimeRangeStr, String curWeekTimeRangeStr) {
        ArrayList arrayList = new ArrayList();
        int size = this.lastWeekList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new WeekTrentChart.SingleEntry(this.lastWeekList.get(i).intValue(), CollectionsKt.mutableListOf(Integer.valueOf(lastWeekAverageSnoreNum), Integer.valueOf(curWeekAverageSnoreNum)), ContextCompat.getColor(getFragmentActivity(), com.heytap.health.health_base.R$color.health_base_black_10alpha), CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ContextCompat.getColor(getFragmentActivity(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3)), Integer.valueOf(ContextCompat.getColor(getFragmentActivity(), com.heytap.health.sleep.R$color.health_sleep_7366FF))})));
        }
        String string = naturalWeek ? getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_last_week) : lastWeekTimeRangeStr;
        Intrinsics.checkNotNull(string);
        WeekTrentChart.SingleChartData singleChartData = new WeekTrentChart.SingleChartData(string, ContextCompat.getColor(getFragmentActivity(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3), arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size2 = this.curWeekList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            int iIntValue = this.curWeekList.get(i2).intValue();
            List listMutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(lastWeekAverageSnoreNum), Integer.valueOf(curWeekAverageSnoreNum));
            FragmentActivity fragmentActivity = getFragmentActivity();
            int i3 = com.heytap.health.sleep.R$color.health_sleep_7366FF;
            arrayList2.add(new WeekTrentChart.SingleEntry(iIntValue, listMutableListOf, ContextCompat.getColor(fragmentActivity, i3), CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ContextCompat.getColor(getFragmentActivity(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3)), Integer.valueOf(ContextCompat.getColor(getFragmentActivity(), i3))})));
        }
        String string2 = naturalWeek ? getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_cur_week) : curWeekTimeRangeStr;
        Intrinsics.checkNotNull(string2);
        FragmentActivity fragmentActivity2 = getFragmentActivity();
        int i4 = com.heytap.health.sleep.R$color.health_sleep_7366FF;
        WeekTrentChart.SingleChartData singleChartData2 = new WeekTrentChart.SingleChartData(string2, ContextCompat.getColor(fragmentActivity2, i4), arrayList2);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        FragmentActivity fragmentActivity3 = getFragmentActivity();
        int i5 = com.heytap.health.sleep.R$string.health_sleep_count;
        String string3 = fragmentActivity3.getString(i5);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str = String.format(string3, Arrays.copyOf(new Object[]{String.valueOf(curWeekAverageSnoreNum)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        WeekTrentChart.RightLineMsg rightLineMsg = new WeekTrentChart.RightLineMsg("", curWeekAverageSnoreNum, str, ContextCompat.getColor(getFragmentActivity(), i4));
        String string4 = getFragmentActivity().getString(i5);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String str2 = String.format(string4, Arrays.copyOf(new Object[]{String.valueOf(lastWeekAverageSnoreNum)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        WeekTrentChart.StepTrent stepTrent = new WeekTrentChart.StepTrent(singleChartData, singleChartData2, CollectionsKt.listOf((Object[]) new WeekTrentChart.RightLineMsg[]{rightLineMsg, new WeekTrentChart.RightLineMsg("", lastWeekAverageSnoreNum, str2, ContextCompat.getColor(getFragmentActivity(), com.heytap.health.sleep.R$color.health_sleep_b3b3b3))}));
        WeekTrentChart weekTrentChart = this.weekTrentChart;
        if (weekTrentChart != null) {
            weekTrentChart.refreshData(stepTrent, true);
        }
    }

    @Override // com.oplus.aiunit.vision.ow9
    public int a() {
        return com.heytap.health.sleep.R$layout.health_sleep_frg_snore_history_week_time_view;
    }

    @Override // com.oplus.aiunit.vision.ow9
    public void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.rootView = view.findViewById(com.heytap.health.sleep.R$id.rootView);
        this.tvTitle = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tv_title);
        this.tvStatus = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tv_status);
        this.tvDetailStatus = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tv_detail_status);
        this.linBottom = (LinearLayout) view.findViewById(com.heytap.health.sleep.R$id.lin_bottom);
        this.weekTrentChart = new WeekTrentChart.Builder(getFragmentActivity(), new WeekTrentChart.StepTrent(new WeekTrentChart.SingleChartData("", 0, CollectionsKt.emptyList()), new WeekTrentChart.SingleChartData("", 0, CollectionsKt.emptyList()), CollectionsKt.emptyList()), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 1020, null).drawRightLine(true).build();
        LinearLayout linearLayout = this.linBottom;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        LinearLayout linearLayout2 = this.linBottom;
        if (linearLayout2 != null) {
            linearLayout2.addView(this.weekTrentChart, new FrameLayout.LayoutParams(-1, oth.a(getFragmentActivity(), 138.0f)));
        }
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_count));
        }
    }

    @Override // com.oplus.aiunit.vision.mpj
    public void p(@NotNull npj snoreRangeControlBean) throws Resources.NotFoundException {
        String string;
        Drawable drawable;
        String str;
        Intrinsics.checkNotNullParameter(snoreRangeControlBean, "snoreRangeControlBean");
        super.p(snoreRangeControlBean);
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
        float fDip = UIUtil.dip(getFragmentActivity(), 16.0f);
        LinearLayout linearLayout = this.linBottom;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        boolean z = wv8.a.g(snoreRangeControlBean.getStartTime()) == DayOfWeek.MONDAY;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        FragmentActivity fragmentActivity = getFragmentActivity();
        int i5 = com.heytap.health.sleep.R$string.health_sleep_snore_time_range;
        String string2 = fragmentActivity.getString(i5);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{op9.d(snoreRangeControlBean.getLastWeekStartTime(), "MMMdd"), op9.d(snoreRangeControlBean.getLastWeekEndTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String string3 = getFragmentActivity().getString(i5);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        int i6 = i4;
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{op9.d(snoreRangeControlBean.getStartTime(), "MMMdd"), op9.d(snoreRangeControlBean.getEndTime(), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        TextView textView = this.tvStatus;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (i3 == 0 && i6 == 0) {
            TextView textView2 = this.tvStatus;
            if (textView2 != null) {
                textView2.setText(com.heytap.health.sleep.R$string.health_sleep_common_no_data);
            }
            TextView textView3 = this.tvDetailStatus;
            if (textView3 != null) {
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        if (i6 <= 0) {
            TextView textView4 = this.tvStatus;
            if (textView4 != null) {
                textView4.setText(com.heytap.health.sleep.R$string.health_sleep_common_no_data);
            }
            TextView textView5 = this.tvDetailStatus;
            if (textView5 != null) {
                textView5.setVisibility(8);
                return;
            }
            return;
        }
        if (i3 <= 0) {
            TextView textView6 = this.tvStatus;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            if (z) {
                TextView textView7 = this.tvDetailStatus;
                if (textView7 != null) {
                    String string4 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_week_num_tip1);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String str4 = String.format(string4, Arrays.copyOf(new Object[]{String.valueOf(i6)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    textView7.setText(str4);
                }
            } else {
                TextView textView8 = this.tvDetailStatus;
                if (textView8 != null) {
                    String string5 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_week_num_tip1_1);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String str5 = String.format(string5, Arrays.copyOf(new Object[]{str3, String.valueOf(i6)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    textView8.setText(str5);
                }
            }
            TextView textView9 = this.tvDetailStatus;
            if (textView9 != null) {
                textView9.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.linBottom;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            q(i3, i6, z, str2, str3);
            return;
        }
        int i7 = i3;
        if (i6 > i7) {
            int i8 = i6 - i7;
            String quantityString = getFragmentActivity().getResources().getQuantityString(com.heytap.health.sleep.R$plurals.health_sleep_snore_week_num_tip2, i8);
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            string = String.format(quantityString, Arrays.copyOf(new Object[]{Integer.valueOf(i8)}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            drawable = getFragmentActivity().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_up);
            Intrinsics.checkNotNull(drawable);
        } else if (i6 < i7) {
            int i9 = i7 - i6;
            String quantityString2 = getFragmentActivity().getResources().getQuantityString(com.heytap.health.sleep.R$plurals.health_sleep_snore_week_num_tip3, i9);
            Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
            string = String.format(quantityString2, Arrays.copyOf(new Object[]{Integer.valueOf(i9)}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            drawable = getFragmentActivity().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_down);
            Intrinsics.checkNotNull(drawable);
        } else {
            string = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_week_time_tip4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            drawable = getFragmentActivity().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_even);
            Intrinsics.checkNotNull(drawable);
        }
        TextView textView10 = this.tvStatus;
        if (textView10 != null) {
            int i10 = (int) fDip;
            textView10.setText(f09.b(string, i10, i10, drawable));
        }
        if (z) {
            String string6 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_week_num_tip1);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            str = String.format(string6, Arrays.copyOf(new Object[]{String.valueOf(i6)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            String string7 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_week_num_tip1_1);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            str = String.format(string7, Arrays.copyOf(new Object[]{str3, String.valueOf(i6)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        TextView textView11 = this.tvDetailStatus;
        if (textView11 != null) {
            textView11.setText(str);
        }
        TextView textView12 = this.tvDetailStatus;
        if (textView12 != null) {
            textView12.setVisibility(0);
        }
        LinearLayout linearLayout3 = this.linBottom;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        q(i7, i6, z, str2, str3);
    }
}
