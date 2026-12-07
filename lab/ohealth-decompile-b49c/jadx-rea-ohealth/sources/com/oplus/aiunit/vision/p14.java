package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.ui.itemview.CardMode;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.u45;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Ja\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015Jy\u0010\"\u001a\u00020 2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162`\u0010!\u001a\\\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u0018¢\u0006\u0004\b\"\u0010#J%\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$¢\u0006\u0004\b(\u0010)J-\u0010+\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010*\u001a\u00020'¢\u0006\u0004\b+\u0010,J-\u00102\u001a\u0002012\u0006\u0010*\u001a\u00020'2\u0006\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020$2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b2\u00103J-\u00105\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b5\u00106J9\u0010:\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000e08¢\u0006\u0004\b:\u0010;J9\u0010<\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000e08¢\u0006\u0004\b<\u0010;JI\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010=\u001a\u00020\u0011H\u0002¢\u0006\u0004\b?\u0010@J+\u0010B\u001a\u00020$2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\bF\u0010EJ\u001f\u0010G\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0011H\u0002¢\u0006\u0004\bG\u0010HJ\u001f\u0010I\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0011H\u0002¢\u0006\u0004\bI\u0010HJ%\u0010L\u001a\u00020$2\u0006\u0010J\u001a\u00020\u00062\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\bL\u0010MJ_\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00112\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010P\u001a\u00020\u0011H\u0002¢\u0006\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lcom/oplus/aiunit/vision/p14;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/daily/ui/itemview/CardMode;", "cardMode", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "", "Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "beforeStatList", "afterStatList", "", "isConsumptionGoalView", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$StepTrent;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Lcom/heytap/health/daily/ui/itemview/CardMode;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;Z)Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$StepTrent;", "Landroid/view/View;", "subViewRoot", "Lkotlin/Function4;", "Landroid/widget/TextView;", "Lkotlin/ParameterName;", "name", "tvTitle", "tvDesc1", "tvDesc2", "tvDesc3", "", "customDesc", "o", "(Landroid/view/View;Lkotlin/jvm/functions/Function4;)V", "", "stringId", "num", "", "j", "(Landroid/content/Context;II)Ljava/lang/String;", "str", "k", "(Landroid/content/Context;IILjava/lang/String;)Ljava/lang/String;", "imageWidthPx", "imageHeightPx", "Landroid/graphics/drawable/Drawable;", ResourcesUtil.ResourceType.DRAWABLE, "Landroid/text/SpannableString;", TtmlNode.TAG_P, "(Ljava/lang/String;IILandroid/graphics/drawable/Drawable;)Landroid/text/SpannableString;", "beforeChart", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;ZLjava/time/LocalDate;Ljava/time/LocalDate;)Ljava/lang/String;", "freshData", "", "statList", "c", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;)V", "d", "isGoalView", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$RightLineMsg;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/daily/ui/itemview/CardMode;Ljava/util/List;Ljava/util/List;Z)Ljava/util/List;", "beforeStat", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Ljava/util/List;)I", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/lang/String;", "n", "g", "(Landroid/content/Context;Z)I", "f", "mode", "chartStat", "e", "(Lcom/heytap/health/daily/ui/itemview/CardMode;Ljava/util/List;)I", "beforeStepStatList", "afterStepStatList", "isStepGoalView", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$SingleEntry;", "b", "(Landroid/content/Context;Lcom/heytap/health/daily/ui/itemview/CardMode;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Z)Ljava/util/List;", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConsumptionItemDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConsumptionItemDataHandler.kt\ncom/heytap/health/daily/utils/ConsumptionItemDataHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,433:1\n774#2:434\n865#2,2:435\n774#2:437\n865#2,2:438\n774#2:441\n865#2,2:442\n1869#2,2:444\n1869#2,2:446\n1573#2:448\n1604#2,4:449\n1#3:440\n*S KotlinDebug\n*F\n+ 1 ConsumptionItemDataHandler.kt\ncom/heytap/health/daily/utils/ConsumptionItemDataHandler\n*L\n120#1:434\n120#1:435,2\n122#1:437\n122#1:438,2\n289#1:441\n289#1:442,2\n312#1:444,2\n351#1:446,2\n410#1:448\n410#1:449,4\n*E\n"})
/* loaded from: classes10.dex */
public final class p14 {
    public final List<WeekTrentChart.RightLineMsg> a(Context context, CardMode cardMode, List<ConsumptionCompareData> beforeStatList, List<ConsumptionCompareData> afterStatList, boolean isGoalView) {
        ArrayList arrayList = new ArrayList();
        if (isGoalView) {
            int iL = l(beforeStatList, afterStatList);
            arrayList.add(new WeekTrentChart.RightLineMsg("", iL, c3d.h(iL), g(context, false)));
            return arrayList;
        }
        int iE = e(cardMode, beforeStatList);
        int i = com.heytap.health.daily.R$string.health_daily_average_consumption;
        String strF = xt7.f(i);
        Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
        arrayList.add(new WeekTrentChart.RightLineMsg(strF, iE, c3d.h(iE), g(context, true)));
        int iE2 = e(cardMode, afterStatList);
        String strF2 = xt7.f(i);
        Intrinsics.checkNotNullExpressionValue(strF2, "findString(...)");
        arrayList.add(new WeekTrentChart.RightLineMsg(strF2, iE2, c3d.h(iE2), g(context, false)));
        return arrayList;
    }

    public final List<WeekTrentChart.SingleEntry> b(Context context, CardMode mode, boolean beforeChart, List<ConsumptionCompareData> beforeStepStatList, List<ConsumptionCompareData> afterStepStatList, List<ConsumptionCompareData> chartStat, boolean isStepGoalView) {
        p14 p14Var = this;
        f2b.c("ConsumptionItemDataHandler", "buildSingleEntry chartStat:" + chartStat);
        Integer num = 0;
        if (chartStat.isEmpty()) {
            ArrayList arrayList = new ArrayList(7);
            for (int i = 0; i < 7; i++) {
                arrayList.add(new WeekTrentChart.SingleEntry(0, CollectionsKt.mutableListOf(num, num), p14Var.f(context, beforeChart), CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(p14Var.f(context, false)), Integer.valueOf(p14Var.f(context, true))})));
            }
            return arrayList;
        }
        int size = beforeStepStatList.size();
        int size2 = afterStepStatList.size();
        f2b.c("ConsumptionItemDataHandler", "buildSingleEntry beforeStepSize:" + size + "  afterStepSize: " + size2);
        List<ConsumptionCompareData> list = chartStat;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ConsumptionCompareData consumptionCompareData = (ConsumptionCompareData) obj;
            Integer num2 = num;
            arrayList2.add(new WeekTrentChart.SingleEntry((int) (mode == CardMode.YEAR ? consumptionCompareData.getMonthAverageCalorie() : consumptionCompareData.getCalorie()), isStepGoalView ? CollectionsKt.mutableListOf(Integer.valueOf((!beforeChart || i2 < 0 || i2 >= size) ? (beforeChart || i2 < 0 || i2 >= size2) ? 0 : afterStepStatList.get(i2).getCalorieGoal() : beforeStepStatList.get(i2).getCalorieGoal())) : CollectionsKt.mutableListOf(num2, num2), p14Var.f(context, beforeChart), CollectionsKt.listOf(Integer.valueOf(p14Var.f(context, beforeChart)))));
            p14Var = this;
            i2 = i3;
            num = num2;
        }
        return arrayList2;
    }

    public final void c(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<ConsumptionCompareData> freshData, @NotNull List<ConsumptionCompareData> statList) {
        int i;
        LocalDate startDate2 = startDate;
        Intrinsics.checkNotNullParameter(startDate2, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(freshData, "freshData");
        Intrinsics.checkNotNullParameter(statList, "statList");
        f2b.c("ConsumptionItemDataHandler", "fillStat startDate:" + startDate2 + ", endDate:" + endDate + ",freshData:" + freshData + ",originData: " + statList);
        statList.clear();
        Iterator<T> it = freshData.iterator();
        LocalDate localDatePlusDays = startDate2;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ConsumptionCompareData consumptionCompareData = (ConsumptionCompareData) it.next();
            u45.Companion companion = u45.INSTANCE;
            LocalDate localDateJ = companion.j(consumptionCompareData.getTimestamp());
            if (localDateJ.isAfter(localDatePlusDays)) {
                int iA = companion.a(localDatePlusDays, localDateJ);
                ArrayList arrayList = new ArrayList(iA);
                while (i < iA) {
                    ConsumptionCompareData consumptionCompareData2 = new ConsumptionCompareData();
                    u45.Companion companion2 = u45.INSTANCE;
                    LocalDate localDatePlusDays2 = localDatePlusDays.plusDays(i);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
                    companion2.p(localDatePlusDays2);
                    arrayList.add(consumptionCompareData2);
                    i++;
                }
                statList.addAll(arrayList);
            }
            statList.add(consumptionCompareData);
            localDatePlusDays = localDateJ.plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        }
        if (!statList.isEmpty()) {
            startDate2 = u45.INSTANCE.j(((ConsumptionCompareData) CollectionsKt.last((List) statList)).getTimestamp()).plusDays(1L);
        }
        if (!startDate2.isAfter(endDate)) {
            u45.Companion companion3 = u45.INSTANCE;
            Intrinsics.checkNotNull(startDate2);
            int iA2 = companion3.a(startDate2, endDate) + 1;
            ArrayList arrayList2 = new ArrayList(iA2);
            while (i < iA2) {
                ConsumptionCompareData consumptionCompareData3 = new ConsumptionCompareData();
                u45.Companion companion4 = u45.INSTANCE;
                LocalDate localDatePlusDays3 = startDate2.plusDays(i);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays3, "plusDays(...)");
                companion4.p(localDatePlusDays3);
                arrayList2.add(consumptionCompareData3);
                i++;
            }
            statList.addAll(arrayList2);
        }
        f2b.c("ConsumptionItemDataHandler", "fillStat finalStatList " + statList);
    }

    public final void d(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<ConsumptionCompareData> freshData, @NotNull List<ConsumptionCompareData> statList) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(freshData, "freshData");
        Intrinsics.checkNotNullParameter(statList, "statList");
        String str2 = "ConsumptionItemDataHandler";
        f2b.c("ConsumptionItemDataHandler", "fillStat startDate:" + startDate + ", endDate:" + endDate + ",freshData:" + freshData + ",originData: " + statList);
        statList.clear();
        int i2 = 1;
        LocalDate element = startDate.withDayOfMonth(1);
        Iterator<T> it = freshData.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ConsumptionCompareData consumptionCompareData = (ConsumptionCompareData) it.next();
            u45.Companion companion = u45.INSTANCE;
            LocalDate localDateWithDayOfMonth = companion.j(consumptionCompareData.getTimestamp()).withDayOfMonth(i2);
            if (localDateWithDayOfMonth.isAfter(element)) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                Intrinsics.checkNotNull(localDateWithDayOfMonth);
                int iB = companion.b(element, localDateWithDayOfMonth);
                ArrayList arrayList = new ArrayList(iB);
                while (i < iB) {
                    ConsumptionCompareData consumptionCompareData2 = new ConsumptionCompareData();
                    u45.Companion companion2 = u45.INSTANCE;
                    LocalDate localDatePlusMonths = element.plusMonths(i);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
                    companion2.p(localDatePlusMonths);
                    arrayList.add(consumptionCompareData2);
                    i++;
                    str2 = str2;
                }
                str = str2;
                statList.addAll(arrayList);
            } else {
                str = str2;
            }
            statList.add(consumptionCompareData);
            element = localDateWithDayOfMonth.withDayOfMonth(1).plusMonths(1L);
            str2 = str;
            i2 = 1;
        }
        int i3 = i2;
        String str3 = str2;
        LocalDate localDateWithDayOfMonth2 = statList.isEmpty() ? startDate.withDayOfMonth(i3) : u45.INSTANCE.j(((ConsumptionCompareData) CollectionsKt.last((List) statList)).getTimestamp()).withDayOfMonth(i3).plusMonths(1L);
        if (localDateWithDayOfMonth2.isBefore(endDate.withDayOfMonth(i3))) {
            u45.Companion companion3 = u45.INSTANCE;
            Intrinsics.checkNotNull(localDateWithDayOfMonth2);
            int iB2 = companion3.b(localDateWithDayOfMonth2, endDate) + i3;
            ArrayList arrayList2 = new ArrayList(iB2);
            while (i < iB2) {
                ConsumptionCompareData consumptionCompareData3 = new ConsumptionCompareData();
                u45.Companion companion4 = u45.INSTANCE;
                LocalDate localDatePlusMonths2 = localDateWithDayOfMonth2.plusMonths(i);
                Intrinsics.checkNotNullExpressionValue(localDatePlusMonths2, "plusMonths(...)");
                companion4.p(localDatePlusMonths2);
                arrayList2.add(consumptionCompareData3);
                i++;
            }
            statList.addAll(arrayList2);
        }
        f2b.c(str3, "fillStat finalStatList " + statList);
    }

    public final int e(CardMode mode, List<ConsumptionCompareData> chartStat) {
        CardMode cardMode = CardMode.YEAR;
        int monthTotalValidDays = 0;
        double calorie = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (mode == cardMode) {
            List<ConsumptionCompareData> list = chartStat;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                monthTotalValidDays += ((ConsumptionCompareData) it.next()).getMonthTotalValidDays();
            }
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                calorie += ((ConsumptionCompareData) it2.next()).getMonthAverageCalorie() * r6.getMonthTotalValidDays();
            }
            return (int) (((float) calorie) / RangesKt.coerceAtLeast(monthTotalValidDays, 1));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : chartStat) {
            if (((ConsumptionCompareData) obj).getCalorie() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            calorie += ((ConsumptionCompareData) it3.next()).getCalorie();
        }
        return (int) (calorie / arrayList.size());
    }

    public final int f(Context context, boolean beforeChart) {
        return beforeChart ? context.getColor(com.heytap.health.daily.R$color.health_daily_19000000) : context.getColor(com.heytap.health.daily.R$color.lib_core_charts_daily_consumption_primary_color);
    }

    public final int g(Context context, boolean beforeChart) {
        return beforeChart ? context.getColor(com.heytap.health.daily.R$color.health_daily_FFB3B3B3) : context.getColor(com.heytap.health.daily.R$color.lib_core_charts_daily_consumption_primary_color);
    }

    @NotNull
    public final String h(@NotNull Context context, boolean beforeChart, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        u45.Companion companion = u45.INSTANCE;
        if (companion.a(startDate, endDate) == 6) {
            if (startDate.getDayOfWeek() != DayOfWeek.MONDAY) {
                return m(startDate, endDate);
            }
            if (beforeChart) {
                String string = context.getString(com.heytap.health.daily.R$string.health_daily_records_stat_last_week);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = context.getString(com.heytap.health.daily.R$string.health_daily_records_stat_this_week);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (companion.b(startDate, endDate) == 11) {
            if (startDate.getMonthValue() != 1) {
                return n(startDate, endDate);
            }
            String strD = op9.d(companion.p(startDate), "yyyy");
            Intrinsics.checkNotNull(strD);
            return strD;
        }
        if (startDate.getDayOfMonth() != 1) {
            return m(startDate, endDate);
        }
        String strD2 = op9.d(companion.p(startDate), "MMM");
        Intrinsics.checkNotNull(strD2);
        return strD2;
    }

    @NotNull
    public final WeekTrentChart.StepTrent i(@NotNull Context context, @NotNull CardMode cardMode, @NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<ConsumptionCompareData> beforeStatList, @NotNull List<ConsumptionCompareData> afterStatList, boolean isConsumptionGoalView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardMode, "cardMode");
        Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
        Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(beforeStatList, "beforeStatList");
        Intrinsics.checkNotNullParameter(afterStatList, "afterStatList");
        return new WeekTrentChart.StepTrent(new WeekTrentChart.SingleChartData(h(context, true, beforeStartDate, beforeEndDate), g(context, true), b(context, cardMode, true, beforeStatList, afterStatList, beforeStatList, isConsumptionGoalView)), new WeekTrentChart.SingleChartData(h(context, false, startDate, endDate), g(context, false), b(context, cardMode, false, beforeStatList, afterStatList, afterStatList, isConsumptionGoalView)), a(context, cardMode, beforeStatList, afterStatList, isConsumptionGoalView));
    }

    @NotNull
    public final String j(@NotNull Context context, int stringId, int num) {
        Intrinsics.checkNotNullParameter(context, "context");
        String quantityString = context.getResources().getQuantityString(stringId, num, Integer.valueOf(num));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    @NotNull
    public final String k(@NotNull Context context, int stringId, int num, @NotNull String str) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String quantityString = context.getResources().getQuantityString(stringId, num);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        String str2 = String.format(quantityString, Arrays.copyOf(new Object[]{str, Integer.valueOf(num)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final int l(List<ConsumptionCompareData> beforeStat, List<ConsumptionCompareData> afterStatList) {
        if (afterStatList.isEmpty() && beforeStat.isEmpty()) {
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : afterStatList) {
            if (((ConsumptionCompareData) obj).getCalorieGoal() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = new ArrayList();
            for (Object obj2 : beforeStat) {
                if (((ConsumptionCompareData) obj2).getCalorieGoal() > 0) {
                    arrayList.add(obj2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return -1;
        }
        return ((ConsumptionCompareData) CollectionsKt.last((List) arrayList)).getCalorieGoal();
    }

    public final String m(LocalDate startDate, LocalDate endDate) {
        u45.Companion companion = u45.INSTANCE;
        long jP = companion.p(startDate);
        long jP2 = companion.p(endDate);
        return op9.d(jP, "MMMdd") + "-" + op9.d(jP2, "MMMdd");
    }

    public final String n(LocalDate startDate, LocalDate endDate) {
        u45.Companion companion = u45.INSTANCE;
        long jP = companion.p(startDate);
        long jP2 = companion.p(endDate);
        return op9.d(jP, "yyyyMMM") + "-" + op9.d(jP2, "yyyyMMM");
    }

    public final void o(@Nullable View subViewRoot, @NotNull Function4<? super TextView, ? super TextView, ? super TextView, ? super TextView, Unit> customDesc) {
        Intrinsics.checkNotNullParameter(customDesc, "customDesc");
        if (subViewRoot != null) {
            TextView textView = (TextView) subViewRoot.findViewById(com.heytap.health.daily.R$id.tv_title);
            TextView textView2 = (TextView) subViewRoot.findViewById(com.heytap.health.daily.R$id.tv_desc_1);
            TextView textView3 = (TextView) subViewRoot.findViewById(com.heytap.health.daily.R$id.tv_desc_2);
            TextView textView4 = (TextView) subViewRoot.findViewById(com.heytap.health.daily.R$id.tv_desc_3);
            if (textView == null || textView2 == null || textView3 == null || textView4 == null) {
                f2b.c("ConsumptionItemDataHandler", "refreshDesc tv is null");
            } else {
                customDesc.invoke(textView, textView2, textView3, textView4);
            }
        }
    }

    @NotNull
    public final SpannableString p(@NotNull String str, int imageWidthPx, int imageHeightPx, @NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        String str2 = str + " #";
        SpannableString spannableString = new SpannableString(str2);
        drawable.setBounds(0, 0, imageWidthPx, imageHeightPx);
        spannableString.setSpan(new ImageSpan(drawable, 0), str2.length() - 1, str2.length(), 33);
        return spannableString;
    }
}
