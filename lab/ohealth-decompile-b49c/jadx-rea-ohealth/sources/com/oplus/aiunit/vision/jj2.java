package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.core.widget.charts.customChart.WeekMultiTrentChart;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010#\u001a\u00020\"2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00105\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b0\u0010\u000fR\u001b\u00106\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u00104\u001a\u0004\b3\u0010\u000fR\u0014\u00109\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u0010<\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00108R\u0014\u0010>\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00108¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/jj2;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/oplus/aiunit/vision/nj2;", "csPageType", "<init>", "(Lcom/oplus/aiunit/vision/nj2;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", CmcdData.STREAMING_FORMAT_SS, "()V", "", "leftStartTime", "leftEndTime", "", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", "leftList", "rightStartTime", "rightEndTime", "rightList", "y", "(JJLjava/util/List;JJLjava/util/List;)V", "dataList", "", "isLeft", "", DBHealthReviewPlan.TITLE, "Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$SingleChartData;", "v", "(Ljava/util/List;ZLjava/lang/String;)Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$SingleChartData;", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "tvSummary", "q", "tvDesc1", "r", "tvDesc2", "Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart;", "Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart;", "multiTrentChart", "t", "Landroid/view/View;", "mLayoutBottom", "u", "Lkotlin/Lazy;", "leftColor1", "leftColor2", "w", "I", "rightColor1", "x", "rightColor2", "leftTitleColor", "z", "rightTitleColor", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCSHeadDownRatioCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSHeadDownRatioCard.kt\ncom/heytap/health/cervical_vertebra/ui/card/CSHeadDownRatioCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n2746#2,3:187\n1869#2,2:190\n1869#2,2:192\n1869#2,2:194\n*S KotlinDebug\n*F\n+ 1 CSHeadDownRatioCard.kt\ncom/heytap/health/cervical_vertebra/ui/card/CSHeadDownRatioCard\n*L\n54#1:187,3\n68#1:190,2\n72#1:192,2\n151#1:194,2\n*E\n"})
/* loaded from: classes8.dex */
public final class jj2 extends ss8 {

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TextView tvSummary;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TextView tvDesc1;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView tvDesc2;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public WeekMultiTrentChart multiTrentChart;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public View mLayoutBottom;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy leftColor1;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy leftColor2;

    /* renamed from: w, reason: from kotlin metadata */
    public final int rightColor1;

    /* renamed from: x, reason: from kotlin metadata */
    public final int rightColor2;

    /* renamed from: y, reason: from kotlin metadata */
    public final int leftTitleColor;

    /* renamed from: z, reason: from kotlin metadata */
    public final int rightTitleColor;

    public jj2(@NotNull nj2 csPageType) {
        Intrinsics.checkNotNullParameter(csPageType, "csPageType");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.leftColor1 = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.hj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(jj2.w());
            }
        });
        this.leftColor2 = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.ij2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(jj2.x());
            }
        });
        this.rightColor1 = Color.parseColor("#991ECDCD");
        this.rightColor2 = Color.parseColor("#4C1ECDCD");
        this.leftTitleColor = Color.parseColor("#B3B3B3");
        this.rightTitleColor = Color.parseColor("#1ECDCD");
    }

    public static final int w() {
        return xt7.b(com.heytap.health.health_base.R$color.health_base_black_20alpha);
    }

    public static final int x() {
        return xt7.b(com.heytap.health.health_base.R$color.health_base_black_8alpha);
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.cervical_vertebra.R$layout.health_cs_layout_head_down_ratio_card;
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        this.tvSummary = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_summary);
        this.tvDesc1 = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_desc1);
        this.tvDesc2 = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_desc2);
        this.multiTrentChart = (WeekMultiTrentChart) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.chart);
        this.mLayoutBottom = cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.layout_bottom);
    }

    public final void s() {
        WeekMultiTrentChart weekMultiTrentChart = this.multiTrentChart;
        if (weekMultiTrentChart != null) {
            weekMultiTrentChart.animateY();
        }
    }

    public final int t() {
        return ((Number) this.leftColor1.getValue()).intValue();
    }

    public final int u() {
        return ((Number) this.leftColor2.getValue()).intValue();
    }

    public final WeekMultiTrentChart.SingleChartData v(List<CSData> dataList, boolean isLeft, String title) {
        ArrayList arrayList = new ArrayList();
        for (CSData cSData : dataList) {
            ArrayList arrayList2 = new ArrayList();
            if (isLeft) {
                arrayList2.add(new WeekMultiTrentChart.SingleEntry(cSData.getLowHeadSeconds(), CollectionsKt.mutableListOf(10000), t(), CollectionsKt.emptyList()));
                arrayList2.add(new WeekMultiTrentChart.SingleEntry(cSData.getWearSeconds(), CollectionsKt.mutableListOf(10000), u(), CollectionsKt.emptyList()));
            } else {
                arrayList2.add(new WeekMultiTrentChart.SingleEntry(cSData.getLowHeadSeconds(), CollectionsKt.mutableListOf(10000), this.rightColor1, CollectionsKt.emptyList()));
                arrayList2.add(new WeekMultiTrentChart.SingleEntry(cSData.getWearSeconds(), CollectionsKt.mutableListOf(10000), this.rightColor2, CollectionsKt.emptyList()));
            }
            arrayList.add(arrayList2);
        }
        return new WeekMultiTrentChart.SingleChartData(isLeft ? TuplesKt.to(title, Integer.valueOf(this.leftTitleColor)) : TuplesKt.to(title, Integer.valueOf(this.rightTitleColor)), arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(long leftStartTime, long leftEndTime, @NotNull List<CSData> leftList, long rightStartTime, long rightEndTime, @NotNull List<CSData> rightList) {
        List<CSData> list;
        Iterator<T> it;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        WeekMultiTrentChart weekMultiTrentChart;
        View view;
        Intrinsics.checkNotNullParameter(leftList, "leftList");
        Intrinsics.checkNotNullParameter(rightList, "rightList");
        List<CSData> list2 = leftList;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((CSData) it2.next()).isNullData()) {
                    break;
                }
            }
            list = rightList;
            if ((list instanceof Collection) || !list.isEmpty()) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (!((CSData) it.next()).isNullData()) {
                    }
                }
            }
            textView = this.tvSummary;
            if (textView != null) {
                textView.setText(xt7.f(com.heytap.health.health_base.R$string.health_base_no_data));
            }
            textView2 = this.tvSummary;
            if (textView2 != null) {
                textView2.setTextSize(14.0f);
            }
            textView3 = this.tvDesc1;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            textView4 = this.tvDesc2;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            weekMultiTrentChart = this.multiTrentChart;
            if (weekMultiTrentChart != null) {
                weekMultiTrentChart.setVisibility(8);
            }
            view = this.mLayoutBottom;
            if (view == null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        list = rightList;
        if (list instanceof Collection) {
        }
        it = list.iterator();
        while (it.hasNext()) {
        }
        textView = this.tvSummary;
        if (textView != null) {
        }
        textView2 = this.tvSummary;
        if (textView2 != null) {
        }
        textView3 = this.tvDesc1;
        if (textView3 != null) {
        }
        textView4 = this.tvDesc2;
        if (textView4 != null) {
        }
        weekMultiTrentChart = this.multiTrentChart;
        if (weekMultiTrentChart != null) {
        }
        view = this.mLayoutBottom;
        if (view == null) {
        }
        int wearSeconds = 0;
        int lowHeadSeconds = 0;
        for (CSData cSData : list2) {
            wearSeconds += cSData.getWearSeconds();
            lowHeadSeconds += cSData.getLowHeadSeconds();
        }
        int lowHeadSeconds2 = 0;
        int wearSeconds2 = 0;
        for (CSData cSData2 : rightList) {
            wearSeconds2 += cSData2.getWearSeconds();
            lowHeadSeconds2 += cSData2.getLowHeadSeconds();
        }
        float f = 100;
        int iCoerceAtLeast = (int) ((lowHeadSeconds / RangesKt.coerceAtLeast(wearSeconds, 1)) * f);
        int iCoerceAtLeast2 = (int) ((lowHeadSeconds2 / RangesKt.coerceAtLeast(wearSeconds2, 1)) * f);
        int i = iCoerceAtLeast2 - iCoerceAtLeast;
        TextView textView5 = this.tvSummary;
        if (textView5 != null) {
            textView5.setTextSize(20.0f);
        }
        TextView textView6 = this.tvSummary;
        if (textView6 != null) {
            textView6.setText(i < 0 ? xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_head_down_time_ratio_decrease, Integer.valueOf(i * (-1))) : i > 0 ? xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_head_down_time_ratio_increase, Integer.valueOf(i)) : xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_head_down_time_ratio_same));
        }
        String strK = ej2.k(true, x45.c(leftStartTime), x45.c(leftEndTime), false, 8, null);
        String strK2 = ej2.k(false, x45.c(rightStartTime), x45.c(rightEndTime), false, 8, null);
        if (iCoerceAtLeast > 0) {
            TextView textView7 = this.tvDesc1;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            TextView textView8 = this.tvDesc1;
            if (textView8 != null) {
                textView8.setText(xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_head_down_time_ratio_desc, strK, j55.b(wearSeconds / 60), j55.b(lowHeadSeconds / 60), iCoerceAtLeast + "%"));
            }
        } else {
            TextView textView9 = this.tvDesc1;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
        }
        if (iCoerceAtLeast2 > 0) {
            TextView textView10 = this.tvDesc2;
            if (textView10 != null) {
                textView10.setVisibility(0);
            }
            TextView textView11 = this.tvDesc2;
            if (textView11 != null) {
                textView11.setText(xt7.g(com.heytap.health.cervical_vertebra.R$string.health_cs_head_down_time_ratio_desc, strK2, j55.b(wearSeconds2 / 60), j55.b(lowHeadSeconds2 / 60), iCoerceAtLeast2 + "%"));
            }
        } else {
            TextView textView12 = this.tvDesc2;
            if (textView12 != null) {
                textView12.setVisibility(8);
            }
        }
        if (leftList.isEmpty() || rightList.isEmpty()) {
            WeekMultiTrentChart weekMultiTrentChart2 = this.multiTrentChart;
            if (weekMultiTrentChart2 != null) {
                weekMultiTrentChart2.setVisibility(8);
            }
            View view2 = this.mLayoutBottom;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        WeekMultiTrentChart weekMultiTrentChart3 = this.multiTrentChart;
        if (weekMultiTrentChart3 != null) {
            weekMultiTrentChart3.setVisibility(0);
        }
        View view3 = this.mLayoutBottom;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        String strF = xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_head_down_time_ratio);
        WeekMultiTrentChart.SingleChartData singleChartDataV = v(leftList, true, strK);
        WeekMultiTrentChart.SingleChartData singleChartDataV2 = v(rightList, false, strK2);
        Intrinsics.checkNotNull(strF);
        WeekMultiTrentChart.StepTrent stepTrent = new WeekMultiTrentChart.StepTrent(singleChartDataV, singleChartDataV2, CollectionsKt.listOf((Object[]) new WeekMultiTrentChart.RightLineMsg[]{new WeekMultiTrentChart.RightLineMsg(strF, iCoerceAtLeast, "%", this.leftTitleColor), new WeekMultiTrentChart.RightLineMsg(strF, iCoerceAtLeast2, "%", this.rightTitleColor)}));
        WeekMultiTrentChart weekMultiTrentChart4 = this.multiTrentChart;
        if (weekMultiTrentChart4 != null) {
            weekMultiTrentChart4.refreshData(stepTrent, false);
        }
    }
}
