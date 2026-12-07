package com.heytap.health.daily.ui.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.daily.R$plurals;
import com.heytap.health.daily.R$string;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment;
import com.heytap.health.daily.ui.fragment.DailyConsumptionMonthFragment;
import com.heytap.health.daily.utils.ScrollMode;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.g9e;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pen;
import com.oplus.aiunit.vision.u45;
import com.oplus.aiunit.vision.xt7;
import com.oplus.wearable.linkservice.sdk.Node;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 ;2\u00020\u0001:\u0003\u001e<=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010\u0003J\u001d\u0010*\u001a\u00020\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0)H\u0002¢\u0006\u0004\b*\u0010+R\u0018\u0010/\u001a\u00060,R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u000600R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006>"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;", "<init>", "()V", "", "startDateTimee", "endDateTime", "", "W0", "(JJ)Ljava/lang/String;", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "", "lowX", "highX", "startTime", "endTime", Node.I_TAG, "(FFJJ)V", "Z1", "Lcom/oplus/aiunit/vision/pen;", "timeStampedData", "S1", "(Lcom/oplus/aiunit/vision/pen;)V", "U1", "Ljava/time/LocalDate;", "date", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "startDate", "endDate", "", "Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "dataList", "d3", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;)Ljava/util/List;", "c3", "g3", "", "b3", "(Ljava/util/List;)V", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment$c;", "Q", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment$c;", "myMonthStatDataObserver", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment$b;", "R", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment$b;", "myMonthDayDataObserver", "q1", "()J", "statStartTime", "Lcom/heytap/health/daily/utils/ScrollMode;", "k1", "()Lcom/heytap/health/daily/utils/ScrollMode;", "scrollMode", ExifInterface.LONGITUDE_WEST, "b", "c", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDailyConsumptionMonthFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyConsumptionMonthFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,375:1\n774#2:376\n865#2,2:377\n*S KotlinDebug\n*F\n+ 1 DailyConsumptionMonthFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment\n*L\n105#1:376\n105#1:377,2\n*E\n"})
/* loaded from: classes10.dex */
public class DailyConsumptionMonthFragment extends DailyConsumptionBaseFragment {

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final c myMonthStatDataObserver = new c();

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final b myMonthDayDataObserver = new b();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment;", "", "TAG", "Ljava/lang/String;", "", "MONTH_RANGE_DAYS", UserInfo.SEX_FEMALE, "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.daily.ui.fragment.DailyConsumptionMonthFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DailyConsumptionMonthFragment a() {
            return new DailyConsumptionMonthFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment$b;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment$BaseDataObserver;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;", "<init>", "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends DailyConsumptionBaseFragment.BaseDataObserver {
        public b() {
            super();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment$c;", "Landroidx/lifecycle/Observer;", "", "Lcom/heytap/databaseengine/model/SportDataStat;", "<init>", "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment;)V", "sportDataStats", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class c implements Observer<List<? extends SportDataStat>> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@NotNull List<? extends SportDataStat> sportDataStats) throws Resources.NotFoundException {
            String quantityString;
            Resources resources;
            Intrinsics.checkNotNullParameter(sportDataStats, "sportDataStats");
            f2b.o("DailyConsumptionMonthFragment", "observe month consumption stat data");
            int iE = fwk.e(sportDataStats.get(0).getTotalSteps());
            if (fwk.K()) {
                Context context = DailyConsumptionMonthFragment.this.getContext();
                if (context == null || (resources = context.getResources()) == null) {
                    quantityString = null;
                } else {
                    int i = iE / 1000;
                    quantityString = resources.getQuantityString(R$plurals.health_daily_activity_kilojoule, i, Integer.valueOf(i));
                }
            } else {
                quantityString = xt7.g(R$string.health_daily_calorie, c3d.h(iE / 1000));
            }
            DailyConsumptionMonthFragment.this.Q0().u.setText(new g9e.a(DailyConsumptionMonthFragment.this.getContext(), quantityString).i(ViewCompat.MEASURED_STATE_MASK).j(2).l(oth.n(DailyConsumptionMonthFragment.this.getContext(), 34.0f)).h().a());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment$d", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends MarkerViewValueFormatter {
        public d() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Resources resources;
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof TimeStampedData)) {
                return null;
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            int iCoerceAtMost = RangesKt.coerceAtMost((int) (((TimeStampedData) data).getY() / 1000.0f), 9999);
            if (fwk.K()) {
                Context context = DailyConsumptionMonthFragment.this.getContext();
                if (context == null || (resources = context.getResources()) == null) {
                    return null;
                }
                return resources.getQuantityString(R$plurals.health_daily_activity_kilojoule, iCoerceAtMost, Integer.valueOf(iCoerceAtMost));
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = DailyConsumptionMonthFragment.this.getString(R$string.health_daily_calorie);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{c3d.h(iCoerceAtMost)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof TimeStampedData)) {
                return null;
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            return op9.d(((TimeStampedData) data).getTimestamp(), "yyyMMMd");
        }
    }

    public static final String h3(DailyConsumptionMonthFragment dailyConsumptionMonthFragment, int i, double d2) {
        long unit = (long) (d2 * dailyConsumptionMonthFragment.M0().getXAxisTimeUnit().getUnit());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(unit));
        return i == 0 ? op9.d(unit, "MMMd") : op9.b(unit, System.currentTimeMillis()) ? dailyConsumptionMonthFragment.getString(com.heytap.health.base.R$string.lib_base_chart_today) : c3d.h(calendar.get(5));
    }

    public static final String j3(int i, double d2) {
        return c3d.h(MathKt.roundToInt(d2 / 1000.0f));
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void R1(float lowX, float highX, long startTime, long endTime) {
        super.R1(lowX, highX, startTime, endTime);
        f2b.o("DailyConsumptionMonthFragment", "onScrollStateChanged startTime " + startTime + " endTime" + endTime);
        x2(LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        w2(LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - ((long) 1000));
        if (op9.b(getLastStartTime(), startTime) && op9.b(getLastEndTime(), endTime)) {
            return;
        }
        G2(startTime);
        E2(endTime);
        h2();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void S1(@NotNull pen timeStampedData) {
        Intrinsics.checkNotNullParameter(timeStampedData, "timeStampedData");
        f2b.c("DailyConsumptionMonthFragment", "get month day data success");
        ArrayList arrayList = new ArrayList();
        List<ConsumptionCompareData> listB = timeStampedData.b();
        Intrinsics.checkNotNullExpressionValue(listB, "getDataList(...)");
        arrayList.addAll(listB);
        BuildersKt__Builders_commonKt.launch$default(this, getMExceptionHandler(), null, new DailyConsumptionMonthFragment$onConsumptionDataChange$1(this, timeStampedData, arrayList, null), 2, null);
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void U1() {
        super.U1();
        s1().v(8, getLastStartTime(), getLastEndTime()).observe(this, this.myMonthStatDataObserver);
        c3();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    @NotNull
    public String W0(long startDateTimee, long endDateTime) {
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDateJ = companion.j(startDateTimee);
        LocalDate localDateJ2 = companion.j(endDateTime);
        if (localDateJ.getDayOfMonth() == 1) {
            String strD = op9.d(companion.p(localDateJ), "yyyyMMM");
            Intrinsics.checkNotNull(strD);
            return strD;
        }
        String str = (localDateJ.getYear() == companion.o().getYear() && localDateJ2.getYear() == companion.o().getYear()) ? "MMMdd" : "yyyyMMMdd";
        return op9.d(companion.p(localDateJ), str) + "-" + op9.d(RangesKt.coerceAtMost(companion.p(localDateJ2), companion.p(companion.o())), str);
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void Z1() {
        s1().u(4, 0L, getEndTime(), getDefaultStartTime(), 2).observe(this, this.myMonthDayDataObserver);
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.daily.ui.fragment.CalendarPanelFragment.b
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        super.a(date);
        LocalDateTime localDateTimeAtStartOfDay = u45.INSTANCE.j(getLastStartTime()).atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        float fDate2XAxisOffset = M0().date2XAxisOffset(localDateTimeAtStartOfDay);
        float barWidth = 30 + fDate2XAxisOffset + (M0().getBarWidth() / 2) + M0().getExtraXAxisSpace();
        M0().moveViewToX(fDate2XAxisOffset);
        h2();
        M0().animateWaveY(Float.valueOf(fDate2XAxisOffset), Float.valueOf(barWidth));
    }

    public final void b3(List<ConsumptionCompareData> dataList) {
        LocalDate localDateZ = u45.INSTANCE.z(((ConsumptionCompareData) CollectionsKt.first((List) dataList)).getTimestamp());
        int dayOfMonth = localDateZ.getDayOfMonth() - 1;
        if (dayOfMonth > 0) {
            int iCount = CollectionsKt.count(new IntRange(1, dayOfMonth));
            for (int i = 0; i < iCount; i++) {
                localDateZ = localDateZ.minusDays(1L);
                Intrinsics.checkNotNullExpressionValue(localDateZ, "minusDays(...)");
                ConsumptionCompareData consumptionCompareData = new ConsumptionCompareData();
                consumptionCompareData.setY(0.0f);
                consumptionCompareData.setTimestamp(u45.INSTANCE.y(localDateZ));
                dataList.add(0, consumptionCompareData);
            }
        }
    }

    public final void c3() {
        BuildersKt__Builders_commonKt.launch$default(this, getMExceptionHandler(), null, new DailyConsumptionMonthFragment$getCompareData$1(this, null), 2, null);
    }

    public final List<ConsumptionCompareData> d3(LocalDate startDate, LocalDate endDate, List<ConsumptionCompareData> dataList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : dataList) {
            u45.Companion companion = u45.INSTANCE;
            if (companion.v(startDate, endDate, companion.j(((ConsumptionCompareData) obj).getTimestamp()))) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final void g3() {
        M0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.tu4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return DailyConsumptionMonthFragment.h3(this.a, i, d2);
            }
        });
        M0().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.uu4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return DailyConsumptionMonthFragment.j3(i, d2);
            }
        });
        M0().setMarker(new CommonMarkerView(M0().getContext(), new d()));
        M0().setExtraTopOffset(54.0f);
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        M0().setXAxisTimeUnit(TimeUnit.DAY);
        M0().enableFormatXLabelFromLowX();
        g3();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    @NotNull
    public ScrollMode k1() {
        return ScrollMode.MONTH;
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public long q1() {
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDateWith = companion.z(getEndTime()).with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return companion.y(localDateWith);
    }
}
