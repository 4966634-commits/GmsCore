package com.heytap.health.menstrual_period.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.calendar.FixedMonthView;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.menstrual_period.R$id;
import com.oplus.aiunit.vision.d73;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.odc;
import com.oplus.aiunit.vision.uv7;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0010¨\u0006)"}, d2 = {"Lcom/heytap/health/menstrual_period/adapter/DetailMonthHolder;", "Lcom/heytap/health/menstrual_period/adapter/BaseMonthHolder;", "Landroid/view/View;", "itemView", "Lcom/oplus/aiunit/vision/odc;", "monthDataTransfer", "<init>", "(Landroid/view/View;Lcom/oplus/aiunit/vision/odc;)V", "Lcom/oplus/aiunit/vision/uv7;", "monthBuilder", "Ljava/time/LocalDate;", "date", "", "J", "(Lcom/oplus/aiunit/vision/uv7;Ljava/time/LocalDate;)V", "K", "(Ljava/time/LocalDate;)V", "Lcom/oplus/aiunit/vision/odc$a;", "cycleMonthData", "startDate", "endDate", "", "isPeriod", "G", "(Lcom/oplus/aiunit/vision/odc$a;Ljava/time/LocalDate;Ljava/time/LocalDate;Z)V", "Lcom/heytap/health/base/view/calendar/FixedMonthView;", "I", "()Lcom/heytap/health/base/view/calendar/FixedMonthView;", "", "Lcom/heytap/health/base/view/calendar/a;", "H", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/odc;", "j", "Ljava/time/LocalDate;", "getDate", "()Ljava/time/LocalDate;", "setDate", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDetailMonthHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailMonthHolder.kt\ncom/heytap/health/menstrual_period/adapter/DetailMonthHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,65:1\n1869#2,2:66\n1869#2,2:68\n3829#3:70\n4344#3,2:71\n*S KotlinDebug\n*F\n+ 1 DetailMonthHolder.kt\ncom/heytap/health/menstrual_period/adapter/DetailMonthHolder\n*L\n47#1:66,2\n54#1:68,2\n63#1:70\n63#1:71,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DetailMonthHolder extends BaseMonthHolder {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final odc monthDataTransfer;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public LocalDate date;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailMonthHolder(@NotNull View itemView, @NotNull odc monthDataTransfer) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(monthDataTransfer, "monthDataTransfer");
        this.monthDataTransfer = monthDataTransfer;
    }

    public final void G(@NotNull odc.CycleMonthData cycleMonthData, @NotNull LocalDate startDate, @NotNull LocalDate endDate, boolean isPeriod) {
        Intrinsics.checkNotNullParameter(cycleMonthData, "cycleMonthData");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        f2b.o("DetailMonthHolder", "changeDateRangeAttr " + startDate + " - " + endDate);
        Iterator<Integer> it = RangesKt.until(0, y45.f(startDate, endDate)).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            odc odcVar = this.monthDataTransfer;
            LocalDate localDatePlusDays = startDate.plusDays(iNextInt);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            odcVar.b(cycleMonthData, localDatePlusDays, isPeriod);
        }
        for (a aVar : H(startDate, endDate)) {
            if (aVar instanceof d73) {
                ((d73) aVar).C(aVar.getDate(), this.monthDataTransfer.c(aVar.getDate(), cycleMonthData));
            }
        }
        this.itemView.invalidate();
    }

    public final List<a> H(LocalDate startDate, LocalDate endDate) {
        a[] dayViews = I().getDayViews();
        ArrayList arrayList = new ArrayList();
        for (a aVar : dayViews) {
            if (y45.n(aVar.getDate(), startDate, endDate)) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public final FixedMonthView I() {
        View childAt = ((FrameLayout) this.itemView.findViewById(R$id.month_view)).getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.heytap.health.base.view.calendar.FixedMonthView");
        return (FixedMonthView) childAt;
    }

    public final void J(@NotNull uv7 monthBuilder, @Nullable LocalDate date) {
        Intrinsics.checkNotNullParameter(monthBuilder, "monthBuilder");
        f2b.o("DetailMonthHolder", "refreshHolder " + date);
        this.date = date;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        Intrinsics.checkNotNull(date);
        monthBuilder.e((ViewGroup) view, date);
    }

    public final void K(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.o("DetailMonthHolder", "setDaySelected " + date);
        I().setSelectedDay(date);
    }
}
