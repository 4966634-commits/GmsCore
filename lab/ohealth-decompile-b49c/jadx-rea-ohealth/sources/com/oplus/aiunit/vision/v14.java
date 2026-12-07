package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.ui.itemview.CardMode;
import com.oplus.aiunit.vision.u45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u00017B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J/\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJI\u0010#\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b#\u0010$J-\u0010%\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b%\u0010\u0010J\u000f\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010'R\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020 0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010)R\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u00106\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00105¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/v14;", "Lcom/oplus/aiunit/vision/b04;", "Lcom/heytap/health/daily/ui/itemview/CardMode;", "mode", "<init>", "(Lcom/heytap/health/daily/ui/itemview/CardMode;)V", "", TtmlNode.TAG_P, "()I", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "", "q", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "r", "t", "", "e", "()Ljava/lang/String;", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "Landroid/view/View;", "rootView", "Landroid/widget/FrameLayout;", "subViewRoot", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/view/View;Landroid/widget/FrameLayout;)V", "", "Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "beforeStatList", "afterStatList", CmcdData.STREAMING_FORMAT_SS, "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;)V", "v", "c", "()V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "n", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "weekTrentChart", "Landroid/widget/LinearLayout;", "o", "Landroid/widget/LinearLayout;", "chartParent", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/p14;", "Lcom/oplus/aiunit/vision/p14;", "dataHandler", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConsumptionTrentView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConsumptionTrentView.kt\ncom/heytap/health/daily/ui/itemview/ConsumptionTrentView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n1#2:309\n774#3:310\n865#3,2:311\n774#3:313\n865#3,2:314\n1999#3,14:316\n*S KotlinDebug\n*F\n+ 1 ConsumptionTrentView.kt\ncom/heytap/health/daily/ui/itemview/ConsumptionTrentView\n*L\n181#1:310\n181#1:311,2\n182#1:313\n182#1:314,2\n209#1:316,14\n*E\n"})
/* loaded from: classes10.dex */
public final class v14 extends b04 {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<ConsumptionCompareData> beforeStatList;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<ConsumptionCompareData> afterStatList;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public WeekTrentChart weekTrentChart;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public LinearLayout chartParent;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public View subViewRoot;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final p14 dataHandler;

    /* JADX WARN: Multi-variable type inference failed */
    public v14() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final int p() {
        return com.heytap.health.daily.R$layout.health_daily_view_trent;
    }

    private final void q(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        Iterator<T> it = this.beforeStatList.iterator();
        double calorie = 0.0d;
        while (it.hasNext()) {
            calorie += ((ConsumptionCompareData) it.next()).getCalorie();
        }
        if (calorie == AudioStats.AUDIO_AMPLITUDE_NONE) {
            Iterator<T> it2 = this.afterStatList.iterator();
            double calorie2 = 0.0d;
            while (it2.hasNext()) {
                calorie2 += ((ConsumptionCompareData) it2.next()).getCalorie();
            }
            if (calorie2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
                LinearLayout linearLayout = this.chartParent;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                    return;
                }
                return;
            }
        }
        LinearLayout linearLayout2 = this.chartParent;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        r(beforeStartDate, beforeEndDate, startDate, endDate);
    }

    private final void r(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        WeekTrentChart.StepTrent stepTrentI = this.dataHandler.i(getContext(), getMode(), beforeStartDate, beforeEndDate, startDate, endDate, this.beforeStatList, this.afterStatList, false);
        f2b.c("ConsumptionTrentView", "refresh refreshTrentData:" + stepTrentI);
        WeekTrentChart weekTrentChart = this.weekTrentChart;
        if (weekTrentChart != null) {
            weekTrentChart.refreshData(stepTrentI, true);
        }
    }

    private final void t(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        f2b.c("ConsumptionTrentView", "refreshDesc startDate:" + startDate);
        final String strH = this.dataHandler.h(getContext(), false, startDate, endDate);
        this.dataHandler.o(this.subViewRoot, new Function4() { // from class: com.oplus.aiunit.vision.u14
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return v14.u(this.i, strH, (TextView) obj, (TextView) obj2, (TextView) obj3, (TextView) obj4);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit u(v14 v14Var, String str, TextView tvTitle, TextView tvDesc1, TextView tvDesc2, TextView tvDesc3) throws Resources.NotFoundException {
        Object next;
        int i;
        Drawable drawable;
        String string;
        Intrinsics.checkNotNullParameter(tvTitle, "tvTitle");
        Intrinsics.checkNotNullParameter(tvDesc1, "tvDesc1");
        Intrinsics.checkNotNullParameter(tvDesc2, "tvDesc2");
        Intrinsics.checkNotNullParameter(tvDesc3, "tvDesc3");
        Iterator<T> it = v14Var.beforeStatList.iterator();
        double monthTotalCalorie = 0.0d;
        while (it.hasNext()) {
            monthTotalCalorie += ((ConsumptionCompareData) it.next()).getMonthTotalCalorie();
        }
        int i2 = (int) monthTotalCalorie;
        Iterator<T> it2 = v14Var.afterStatList.iterator();
        double monthTotalCalorie2 = 0.0d;
        while (it2.hasNext()) {
            monthTotalCalorie2 += ((ConsumptionCompareData) it2.next()).getMonthTotalCalorie();
        }
        int i3 = (int) monthTotalCalorie2;
        CopyOnWriteArrayList<ConsumptionCompareData> copyOnWriteArrayList = v14Var.afterStatList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (((ConsumptionCompareData) obj).getCalorie() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                arrayList.add(obj);
            }
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(arrayList.size(), 1);
        CopyOnWriteArrayList<ConsumptionCompareData> copyOnWriteArrayList2 = v14Var.beforeStatList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : copyOnWriteArrayList2) {
            if (((ConsumptionCompareData) obj2).getCalorie() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                arrayList2.add(obj2);
            }
        }
        int iCoerceAtLeast2 = i3 / iCoerceAtLeast;
        int iCoerceAtLeast3 = i2 / RangesKt.coerceAtLeast(arrayList2.size(), 1);
        if (v14Var.getMode() == CardMode.YEAR) {
            Iterator<T> it3 = v14Var.afterStatList.iterator();
            double monthAverageCalorie = 0.0d;
            while (it3.hasNext()) {
                monthAverageCalorie += ((ConsumptionCompareData) it3.next()).getMonthAverageCalorie() * r14.getMonthTotalValidDays();
            }
            float f = (float) monthAverageCalorie;
            Iterator<T> it4 = v14Var.afterStatList.iterator();
            int monthTotalValidDays = 0;
            while (it4.hasNext()) {
                monthTotalValidDays += ((ConsumptionCompareData) it4.next()).getMonthTotalValidDays();
            }
            iCoerceAtLeast2 = (int) (f / RangesKt.coerceAtLeast(monthTotalValidDays, 1));
            Iterator<T> it5 = v14Var.beforeStatList.iterator();
            double monthAverageCalorie2 = AudioStats.AUDIO_AMPLITUDE_NONE;
            while (it5.hasNext()) {
                monthAverageCalorie2 += ((ConsumptionCompareData) it5.next()).getMonthAverageCalorie() * r8.getMonthTotalValidDays();
            }
            float f2 = (float) monthAverageCalorie2;
            Iterator<T> it6 = v14Var.beforeStatList.iterator();
            int monthTotalValidDays2 = 0;
            while (it6.hasNext()) {
                monthTotalValidDays2 += ((ConsumptionCompareData) it6.next()).getMonthTotalValidDays();
            }
            iCoerceAtLeast3 = (int) (f2 / RangesKt.coerceAtLeast(monthTotalValidDays2, 1));
        }
        if (i2 == 0 && i3 == 0) {
            tvTitle.setText(v14Var.getContext().getString(com.heytap.health.daily.R$string.health_daily_consumption_constant));
            tvDesc1.setText(v14Var.getContext().getString(com.heytap.health.daily.R$string.health_daily_a_total_of_consumption, str, Integer.valueOf(i3)));
            tvDesc2.setVisibility(8);
            tvDesc3.setVisibility(8);
            return Unit.INSTANCE;
        }
        tvDesc2.setVisibility(0);
        tvDesc3.setVisibility(8);
        Iterator<T> it7 = v14Var.afterStatList.iterator();
        if (it7.hasNext()) {
            next = it7.next();
            if (it7.hasNext()) {
                double calorie = ((ConsumptionCompareData) next).getCalorie();
                while (true) {
                    Object next2 = it7.next();
                    i = iCoerceAtLeast3;
                    double calorie2 = ((ConsumptionCompareData) next2).getCalorie();
                    if (Double.compare(calorie, calorie2) < 0) {
                        calorie = calorie2;
                        next = next2;
                    }
                    if (!it7.hasNext()) {
                        break;
                    }
                    iCoerceAtLeast3 = i;
                }
            } else {
                i = iCoerceAtLeast3;
            }
        } else {
            i = iCoerceAtLeast3;
            next = null;
        }
        ConsumptionCompareData consumptionCompareData = (ConsumptionCompareData) next;
        if (v14Var.getMode() != CardMode.WEEK || v14Var.afterStatList.isEmpty()) {
            tvDesc2.setVisibility(8);
        } else if ((consumptionCompareData != null ? consumptionCompareData.getCalorie() : AudioStats.AUDIO_AMPLITUDE_NONE) > 200.0d) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string2 = v14Var.getContext().getString(com.heytap.health.daily.R$string.health_daily_consumption_max);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{op9.a(v14Var.getContext(), consumptionCompareData != null ? consumptionCompareData.getTimestamp() : System.currentTimeMillis())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            tvDesc2.setText(str2);
            Drawable drawable2 = v14Var.getContext().getDrawable(com.heytap.health.daily.R$drawable.health_daily_ic_consumption_bravo);
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, oth.a(v14Var.getContext(), 16.0f), oth.a(v14Var.getContext(), 16.0f));
            }
            tvDesc2.setCompoundDrawables(null, null, drawable2, null);
        }
        int iDip = (int) UIUtil.dip(v14Var.getContext(), 16.0f);
        int i4 = i;
        if (i4 < iCoerceAtLeast2) {
            drawable = v14Var.getContext().getDrawable(com.heytap.health.daily.R$drawable.health_daily_ic_consumption_increase);
            Intrinsics.checkNotNull(drawable);
            if (fwk.K()) {
                int i5 = iCoerceAtLeast2 - i4;
                string = v14Var.getContext().getResources().getQuantityString(com.heytap.health.daily.R$plurals.health_daily_average_consumption_increase_ratio_kj, i5, Integer.valueOf(i5));
                Intrinsics.checkNotNull(string);
            } else {
                string = v14Var.getContext().getString(com.heytap.health.daily.R$string.health_daily_average_consumption_increase_ratio, Integer.valueOf(iCoerceAtLeast2 - i4));
                Intrinsics.checkNotNull(string);
            }
        } else if (i4 == iCoerceAtLeast2) {
            drawable = v14Var.getContext().getDrawable(com.heytap.health.daily.R$drawable.health_daily_ic_consumption_constant);
            Intrinsics.checkNotNull(drawable);
            if (fwk.K()) {
                int i6 = i4 - iCoerceAtLeast2;
                string = v14Var.getContext().getResources().getQuantityString(com.heytap.health.daily.R$plurals.health_daily_average_consumption_decrease_ratio_kj, i6, Integer.valueOf(i6));
                Intrinsics.checkNotNull(string);
            } else {
                string = v14Var.getContext().getString(com.heytap.health.daily.R$string.health_daily_average_consumption_constant_ratio);
                Intrinsics.checkNotNull(string);
            }
        } else {
            drawable = v14Var.getContext().getDrawable(com.heytap.health.daily.R$drawable.health_daily_ic_consumption_decrease);
            Intrinsics.checkNotNull(drawable);
            if (fwk.K()) {
                int i7 = i4 - iCoerceAtLeast2;
                string = v14Var.getContext().getResources().getQuantityString(com.heytap.health.daily.R$plurals.health_daily_average_consumption_decrease_ratio_kj, i7, Integer.valueOf(i7));
                Intrinsics.checkNotNull(string);
            } else {
                string = v14Var.getContext().getString(com.heytap.health.daily.R$string.health_daily_average_consumption_decrease_ratio, Integer.valueOf(i4 - iCoerceAtLeast2));
                Intrinsics.checkNotNull(string);
            }
        }
        tvTitle.setText(v14Var.dataHandler.p(string, iDip, iDip, drawable));
        if (i3 == 0) {
            if (fwk.K()) {
                String quantityString = v14Var.getContext().getResources().getQuantityString(com.heytap.health.daily.R$plurals.health_daily_a_total_of_consumption_kj, i3, str, Integer.valueOf(i3));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                tvDesc1.setText(quantityString);
            } else {
                String string3 = v14Var.getContext().getString(com.heytap.health.daily.R$string.health_daily_a_total_of_consumption, str, Integer.valueOf(i3));
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                tvDesc1.setText(string3);
            }
        } else if (fwk.K()) {
            String quantityString2 = v14Var.getContext().getResources().getQuantityString(com.heytap.health.daily.R$plurals.health_daily_a_total_and_avg_of_consumption_kj, i3, str, Integer.valueOf(i3), Integer.valueOf(iCoerceAtLeast2));
            Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
            tvDesc1.setText(quantityString2);
        } else {
            String string4 = v14Var.getContext().getString(com.heytap.health.daily.R$string.health_daily_a_total_and_avg_of_consumption, str, Integer.valueOf(i3), Integer.valueOf(iCoerceAtLeast2));
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            tvDesc1.setText(string4);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.b04
    public void c() {
        super.c();
        WeekTrentChart weekTrentChart = this.weekTrentChart;
        if (weekTrentChart != null) {
            weekTrentChart.animateY();
        }
    }

    @Override // com.oplus.aiunit.vision.b04
    @NotNull
    public String e() {
        String strF = xt7.f(com.heytap.health.daily.R$string.health_daily_card_trend_title);
        Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
        return strF;
    }

    @Override // com.oplus.aiunit.vision.b04
    public void h(@NotNull View rootView, @NotNull FrameLayout subViewRoot) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(subViewRoot, "subViewRoot");
        View viewInflate = LayoutInflater.from(getContext()).inflate(p(), (ViewGroup) subViewRoot, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        this.subViewRoot = linearLayout;
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(com.heytap.health.daily.R$id.chart_content);
        this.chartParent = linearLayout2;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        u45.Companion.WeekPair weekPairG = u45.INSTANCE.g(getMode());
        LocalDate beforeStartDate = weekPairG.getBeforeStartDate();
        LocalDate beforeEndDate = weekPairG.getBeforeEndDate();
        LocalDate startDate = weekPairG.getStartDate();
        LocalDate endDate = weekPairG.getEndDate();
        p14 p14Var = this.dataHandler;
        Context context = getContext();
        CardMode mode = getMode();
        LocalDate localDateMinusDays = LocalDate.now().minusDays(6L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        WeekTrentChart.StepTrent stepTrentI = p14Var.i(context, mode, beforeStartDate, beforeEndDate, localDateMinusDays, localDateNow, this.beforeStatList, this.afterStatList, false);
        WeekTrentChart weekTrentChartBuild = new WeekTrentChart.Builder(getContext(), stepTrentI, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 1020, null).drawRightLine(true).build();
        this.weekTrentChart = weekTrentChartBuild;
        if (weekTrentChartBuild != null) {
            weekTrentChartBuild.setForceDarkAllowed(false);
        }
        f2b.c("ConsumptionTrentView", "inflateSubView trentData:" + stepTrentI);
        LinearLayout linearLayout3 = this.chartParent;
        if (linearLayout3 != null) {
            linearLayout3.addView(this.weekTrentChart, new FrameLayout.LayoutParams(-1, oth.a(getContext(), 138.0f)));
        }
        q(beforeStartDate, beforeEndDate, startDate, endDate);
        t(beforeStartDate, beforeEndDate, startDate, endDate);
        subViewRoot.removeAllViews();
        subViewRoot.addView(linearLayout);
    }

    @Override // com.oplus.aiunit.vision.b04
    public boolean l() {
        return false;
    }

    public final void s(@NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<ConsumptionCompareData> beforeStatList, @NotNull List<ConsumptionCompareData> afterStatList) {
        Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
        Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(beforeStatList, "beforeStatList");
        Intrinsics.checkNotNullParameter(afterStatList, "afterStatList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (getMode() == CardMode.YEAR) {
            this.dataHandler.d(beforeStartDate, beforeEndDate, beforeStatList, this.beforeStatList);
            this.dataHandler.d(startDate, endDate, afterStatList, this.afterStatList);
        } else {
            this.dataHandler.c(beforeStartDate, beforeEndDate, beforeStatList, this.beforeStatList);
            this.dataHandler.c(startDate, endDate, afterStatList, this.afterStatList);
        }
        f2b.c("ConsumptionTrentView", "refreshData beforeStartDate:" + beforeStartDate + ",beforeEndDate:" + beforeEndDate + ",startDate:" + startDate + ",endDate:" + endDate);
        CopyOnWriteArrayList<ConsumptionCompareData> copyOnWriteArrayList = this.beforeStatList;
        StringBuilder sb = new StringBuilder();
        sb.append("refreshData beforeStatList: ");
        sb.append(copyOnWriteArrayList);
        f2b.c("ConsumptionTrentView", sb.toString());
        f2b.c("ConsumptionTrentView", "refreshData afterStatList: " + this.afterStatList);
        f2b.o("ConsumptionTrentView", "refreshData cost : " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final void v(@NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
        Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        long jCurrentTimeMillis = System.currentTimeMillis();
        t(beforeStartDate, beforeEndDate, startDate, endDate);
        q(beforeStartDate, beforeEndDate, startDate, endDate);
        c();
        f2b.o("ConsumptionTrentView", "refreshView cost : " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v14(@NotNull CardMode mode) {
        super(mode);
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.beforeStatList = new CopyOnWriteArrayList<>();
        this.afterStatList = new CopyOnWriteArrayList<>();
        this.dataHandler = new p14();
    }

    public /* synthetic */ v14(CardMode cardMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CardMode.WEEK : cardMode);
    }
}
