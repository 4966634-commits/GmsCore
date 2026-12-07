package com.heytap.health.daily.ui.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.camera.video.AudioStats;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.daily.R$plurals;
import com.heytap.health.daily.R$string;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment;
import com.heytap.health.daily.ui.fragment.DailyConsumptionYearFragment;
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
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 A2\u00020\u0001:\u0003 BCB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J3\u0010'\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0)H\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0,H\u0002¢\u0006\u0004\b-\u0010.J#\u00100\u001a\b\u0012\u0004\u0012\u00020/0$2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b0\u00101R\u0018\u00105\u001a\u000602R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u000606R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006D"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;", "<init>", "()V", "", "h3", "m3", "", "startDateTimee", "endDateTime", "", "W0", "(JJ)Ljava/lang/String;", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "", "lowX", "highX", "startTime", "endTime", Node.I_TAG, "(FFJJ)V", "Z1", "Lcom/oplus/aiunit/vision/pen;", "timeStampedData", "S1", "(Lcom/oplus/aiunit/vision/pen;)V", "U1", "Ljava/time/LocalDate;", "date", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "startDate", "endDate", "", "Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "dataList", "j3", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;)Ljava/util/List;", "", "g3", "(Ljava/util/List;)V", "Lkotlin/Pair;", "l3", "()Lkotlin/Pair;", "Lcom/heytap/health/core/widget/charts/data/HealthSingleBarEntry;", "d3", "(Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment$b;", "Q", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment$b;", "myYearDayDataObserver", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment$c;", "R", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment$c;", "myYearStatDataObserver", "Lcom/heytap/health/daily/utils/ScrollMode;", "k1", "()Lcom/heytap/health/daily/utils/ScrollMode;", "scrollMode", "q1", "()J", "statStartTime", ExifInterface.LONGITUDE_WEST, "b", "c", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDailyConsumptionYearFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyConsumptionYearFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,436:1\n774#2:437\n865#2,2:438\n1491#2:440\n1516#2,3:441\n1519#2,3:451\n1869#2,2:455\n382#3,7:444\n216#4:454\n217#4:457\n*S KotlinDebug\n*F\n+ 1 DailyConsumptionYearFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment\n*L\n90#1:437\n90#1:438,2\n94#1:440\n94#1:441,3\n94#1:451,3\n107#1:455,2\n94#1:444,7\n99#1:454\n99#1:457\n*E\n"})
/* loaded from: classes10.dex */
public final class DailyConsumptionYearFragment extends DailyConsumptionBaseFragment {

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final b myYearDayDataObserver = new b();

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final c myYearStatDataObserver = new c();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment;", "", "TAG", "Ljava/lang/String;", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.daily.ui.fragment.DailyConsumptionYearFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DailyConsumptionYearFragment a() {
            return new DailyConsumptionYearFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment$b;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment$BaseDataObserver;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;", "<init>", "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends DailyConsumptionBaseFragment.BaseDataObserver {
        public b() {
            super();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment$c;", "Landroidx/lifecycle/Observer;", "", "Lcom/heytap/databaseengine/model/SportDataStat;", "<init>", "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment;)V", "sportDataStats", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class c implements Observer<List<? extends SportDataStat>> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@NotNull List<? extends SportDataStat> sportDataStats) throws Resources.NotFoundException {
            String quantityString;
            Resources resources;
            Intrinsics.checkNotNullParameter(sportDataStats, "sportDataStats");
            int iE = fwk.e(sportDataStats.get(0).getTotalSteps());
            if (fwk.K()) {
                Context context = DailyConsumptionYearFragment.this.getContext();
                if (context == null || (resources = context.getResources()) == null) {
                    quantityString = null;
                } else {
                    int i = iE / 1000;
                    quantityString = resources.getQuantityString(R$plurals.health_daily_activity_kilojoule, i, Integer.valueOf(i));
                }
            } else {
                quantityString = xt7.g(R$string.health_daily_calorie, c3d.h(iE / 1000));
            }
            DailyConsumptionYearFragment.this.Q0().u.setText(new g9e.a(DailyConsumptionYearFragment.this.getContext(), quantityString).i(ViewCompat.MEASURED_STATE_MASK).j(2).l(oth.n(DailyConsumptionYearFragment.this.getContext(), 34.0f)).h().a());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/daily/ui/fragment/DailyConsumptionYearFragment$d", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
                Context context = DailyConsumptionYearFragment.this.getContext();
                if (context == null || (resources = context.getResources()) == null) {
                    return null;
                }
                return resources.getQuantityString(R$plurals.health_daily_activity_kilojoule, iCoerceAtMost, Integer.valueOf(iCoerceAtMost));
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = DailyConsumptionYearFragment.this.getString(R$string.health_daily_calorie);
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
            return op9.d(LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) data).getTimestamp()), ZoneId.systemDefault()).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), "yyyMMM");
        }
    }

    private final void h3() {
        if (L0().isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, getMExceptionHandler(), null, new DailyConsumptionYearFragment$getCompareData$1(this, null), 2, null);
    }

    private final void m3() {
        M0().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.yu4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return DailyConsumptionYearFragment.n3(i, d2);
            }
        });
        M0().setMarker(new CommonMarkerView(M0().getContext(), new d()));
        M0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.zu4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return DailyConsumptionYearFragment.q3(this.a, i, d2);
            }
        });
        P0().k(new Function4() { // from class: com.oplus.aiunit.vision.av4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return DailyConsumptionYearFragment.s3(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Long) obj3).longValue(), ((Long) obj4).longValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.bv4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DailyConsumptionYearFragment.t3(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.cv4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DailyConsumptionYearFragment.u3(this.i);
            }
        });
    }

    public static final String n3(int i, double d2) {
        return c3d.h(MathKt.roundToInt(d2 / 1000.0f));
    }

    public static final String q3(DailyConsumptionYearFragment dailyConsumptionYearFragment, int i, double d2) {
        int i2;
        if (d2 % 1 != AudioStats.AUDIO_AMPLITUDE_NONE || (i2 = (int) d2) < 0 || i2 >= dailyConsumptionYearFragment.r1().size()) {
            return "";
        }
        long timestamp = dailyConsumptionYearFragment.r1().get(i2).getTimestamp();
        return i == 0 ? op9.d(timestamp, "MMM") : c3d.h(LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).getMonthValue());
    }

    public static final Unit s3(DailyConsumptionYearFragment dailyConsumptionYearFragment, float f, float f2, long j, long j2) {
        Pair<LocalDate, LocalDate> pairL3 = dailyConsumptionYearFragment.l3();
        LocalDate localDateComponent1 = pairL3.component1();
        LocalDate localDateComponent2 = pairL3.component2();
        u45.Companion companion = u45.INSTANCE;
        long jP = companion.p(localDateComponent1);
        long jP2 = companion.p(localDateComponent2);
        if (Intrinsics.compare(dailyConsumptionYearFragment.getLastStartTime(), jP) != 0 && Intrinsics.compare(dailyConsumptionYearFragment.getLastEndTime(), jP2) != 0) {
            float f3 = 2;
            dailyConsumptionYearFragment.R1((float) ((dailyConsumptionYearFragment.M0().getLowestVisibleValueX() - dailyConsumptionYearFragment.M0().getxStart()) + (dailyConsumptionYearFragment.M0().getBarWidth() / f3) + dailyConsumptionYearFragment.M0().getExtraXAxisSpace()), (float) (((dailyConsumptionYearFragment.M0().getHighestVisibleValueX() - dailyConsumptionYearFragment.M0().getxStart()) - (dailyConsumptionYearFragment.M0().getBarWidth() / f3)) - dailyConsumptionYearFragment.M0().getExtraXAxisSpace()), jP, jP2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit t3(DailyConsumptionYearFragment dailyConsumptionYearFragment, float f, float f2) {
        if (dailyConsumptionYearFragment.P0().q(f, f2) || dailyConsumptionYearFragment.P0().s(f, f2, 1.0f) == -1.0f) {
            DailyConsumptionBaseFragment.P2(dailyConsumptionYearFragment, dailyConsumptionYearFragment.M0(), -1.0f, false, 4, null);
        } else {
            float fS = dailyConsumptionYearFragment.P0().s(f, f2, 1.0f);
            BarEntry barEntry = (BarEntry) ((IBarDataSet) ((BarData) dailyConsumptionYearFragment.M0().getData()).getDataSetByIndex(0)).getEntryForXValue(fS, 0.0f);
            f2b.o("DailyConsumptionYearFragment", "final highlightX:" + fS + ",find highlightX:" + barEntry.getX());
            DailyConsumptionBaseFragment.P2(dailyConsumptionYearFragment, dailyConsumptionYearFragment.M0(), fS == barEntry.getX() ? fS : -1.0f, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit u3(DailyConsumptionYearFragment dailyConsumptionYearFragment) {
        dailyConsumptionYearFragment.Q0().l.setVisibility(4);
        return Unit.INSTANCE;
    }

    public static final void v3(DailyConsumptionYearFragment dailyConsumptionYearFragment) {
        dailyConsumptionYearFragment.M0().moveToIndex(dailyConsumptionYearFragment.r1().size() - 1);
        dailyConsumptionYearFragment.h2();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void R1(float lowX, float highX, long startTime, long endTime) {
        super.R1(lowX, highX, startTime, endTime);
        if (op9.c(getLastStartTime(), startTime) && op9.c(getLastEndTime(), endTime)) {
            return;
        }
        G2(startTime);
        E2(endTime);
        h2();
        x2(LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().withDayOfMonth(1).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() + 1);
        w2(LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).plusMonths(1L).withDayOfMonth(1).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1);
        if (getDateStatusEndTime() > getDefaultEndTime()) {
            w2(getDefaultEndTime());
        }
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void S1(@NotNull pen timeStampedData) {
        Intrinsics.checkNotNullParameter(timeStampedData, "timeStampedData");
        K2(timeStampedData.c());
        List<ConsumptionCompareData> listB = timeStampedData.b();
        if (listB != null) {
            L0().clear();
            g3(listB);
            L0().addAll(listB);
            J2(((ConsumptionCompareData) CollectionsKt.first((List) L0())).getTimestamp());
            L2(listB);
            f2b.c("DailyConsumptionYearFragment", "get year day data success " + r1());
            List<HealthSingleBarEntry> listD3 = d3(r1());
            if (M0().getXAxis().getAxisMaximum() > 0.0f) {
                f2b.o("DailyConsumptionYearFragment", "set chart Data change");
                M0().setEntryList(listD3);
            } else {
                M0().setXAxisLabelCount(12);
                M0().setXAxisMinimum(0.0f);
                LocalDate localDateJ = u45.INSTANCE.j(r1().get(r1().size() - 1).getTimestamp());
                int value = 12 - localDateJ.getMonth().getValue();
                LocalDate element = localDateJ.plusMonths(1L);
                if (value >= 0) {
                    int i = 0;
                    while (true) {
                        List<ConsumptionCompareData> listR1 = r1();
                        ConsumptionCompareData consumptionCompareData = new ConsumptionCompareData();
                        u45.Companion companion = u45.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(element, "element");
                        consumptionCompareData.setTimestamp(companion.y(element));
                        listR1.add(consumptionCompareData);
                        element = element.plusMonths(1L);
                        if (i == value) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                M0().setXAxisMaximum((listD3.size() + 11) - r1);
                M0().setVisibleXRange(11.0f, 11.0f);
                M0().setEntryList(listD3);
                M0().moveToIndex(listD3.size() - 1);
                M0().addViewportJob(new Runnable() { // from class: com.oplus.aiunit.vision.dv4
                    @Override // java.lang.Runnable
                    public final void run() {
                        DailyConsumptionYearFragment.v3(this.i);
                    }
                });
                if (!getMSelected()) {
                    ChartAnimator animator = M0().getAnimator();
                    if (animator instanceof CustomChartAnimator) {
                        ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
                    }
                }
            }
            h3();
        }
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void U1() {
        super.U1();
        s1().v(8, getLastStartTime(), getLastEndTime()).observe(this, this.myYearStatDataObserver);
        h3();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    @NotNull
    public String W0(long startDateTimee, long endDateTime) {
        u45.Companion companion = u45.INSTANCE;
        String strD = op9.d(companion.f(startDateTimee), "yyyyMMM");
        String strD2 = op9.d(RangesKt.coerceAtMost(companion.h(endDateTime), companion.p(companion.u())), "yyyyMMM");
        if (companion.j(startDateTimee).getMonthValue() == 1) {
            String strD3 = op9.d(companion.f(startDateTimee), "yyyy");
            Intrinsics.checkNotNull(strD3);
            return strD3;
        }
        return strD + "-" + strD2;
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void Z1() {
        s1().u(6, 0L, getEndTime(), getDefaultStartTime(), 3).observe(this, this.myYearDayDataObserver);
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.daily.ui.fragment.CalendarPanelFragment.b
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        super.a(date);
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDateJ = companion.j(L0().get(0).getTimestamp());
        LocalDateTime localDateTimeAtStartOfDay = companion.j(getLastStartTime()).atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        LocalDate localDate = localDateTimeAtStartOfDay.toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        float fB = companion.b(localDateJ, localDate);
        h2();
        M0().moveViewToX((fB - (M0().getBarWidth() / 2)) - M0().getExtraXAxisSpace());
    }

    public final List<HealthSingleBarEntry> d3(List<ConsumptionCompareData> timeStampedData) {
        LinkedList linkedList = new LinkedList();
        int size = timeStampedData.size();
        for (int i = 0; i < size; i++) {
            ConsumptionCompareData consumptionCompareData = timeStampedData.get(i);
            linkedList.add(new HealthSingleBarEntry(i, consumptionCompareData.getY(), consumptionCompareData, consumptionCompareData.getColor(), consumptionCompareData.getGradientColor()));
        }
        return linkedList;
    }

    public final void g3(List<ConsumptionCompareData> dataList) {
        LocalDate localDateZ = u45.INSTANCE.z(((ConsumptionCompareData) CollectionsKt.first((List) dataList)).getTimestamp());
        int value = localDateZ.getMonth().getValue() - 1;
        if (value > 0) {
            int iCount = CollectionsKt.count(new IntRange(1, value));
            for (int i = 0; i < iCount; i++) {
                localDateZ = localDateZ.minusMonths(1L);
                Intrinsics.checkNotNullExpressionValue(localDateZ, "minusMonths(...)");
                ConsumptionCompareData consumptionCompareData = new ConsumptionCompareData();
                consumptionCompareData.setY(0.0f);
                consumptionCompareData.setTimestamp(u45.INSTANCE.y(localDateZ));
                dataList.add(0, consumptionCompareData);
            }
        }
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        m3();
    }

    public final List<ConsumptionCompareData> j3(LocalDate startDate, LocalDate endDate, List<ConsumptionCompareData> dataList) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        for (Object obj : dataList) {
            u45.Companion companion = u45.INSTANCE;
            if (companion.v(startDate, endDate, companion.j(((ConsumptionCompareData) obj).getTimestamp()))) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            LocalDate localDateJ = u45.INSTANCE.j(((ConsumptionCompareData) obj2).getTimestamp());
            String str = localDateJ.getYear() + "-" + localDateJ.getMonthValue();
            Object arrayList2 = linkedHashMap.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(str, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int reachGoalDays = 0;
            int i = Integer.parseInt((String) StringsKt.split$default((CharSequence) entry.getKey(), new String[]{"-"}, false, 0, 6, (Object) null).get(0));
            int i2 = Integer.parseInt((String) StringsKt.split$default((CharSequence) entry.getKey(), new String[]{"-"}, false, 0, 6, (Object) null).get(1));
            u45.Companion companion2 = u45.INSTANCE;
            LocalDate localDateOf = LocalDate.of(i, i2, 1);
            Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
            long jP = companion2.p(localDateOf);
            int monthTotalValidDays = 0;
            double dCoerceAtLeast = 0.0d;
            double monthTotalCalorie = 0.0d;
            for (ConsumptionCompareData consumptionCompareData : (Iterable) entry.getValue()) {
                dCoerceAtLeast += RangesKt.coerceAtLeast(consumptionCompareData.getCalorie(), AudioStats.AUDIO_AMPLITUDE_NONE);
                monthTotalCalorie = consumptionCompareData.getMonthTotalCalorie();
                reachGoalDays = consumptionCompareData.getReachGoalDays();
                monthTotalValidDays = consumptionCompareData.getMonthTotalValidDays();
            }
            ConsumptionCompareData consumptionCompareData2 = new ConsumptionCompareData();
            consumptionCompareData2.setTimestamp(jP);
            consumptionCompareData2.setCalorie(dCoerceAtLeast);
            consumptionCompareData2.setTotalValidDays(reachGoalDays);
            consumptionCompareData2.setMonthTotalCalorie(monthTotalCalorie);
            consumptionCompareData2.setMonthAverageCalorie(dCoerceAtLeast);
            consumptionCompareData2.setReachGoalDays(reachGoalDays);
            consumptionCompareData2.setMonthTotalValidDays(monthTotalValidDays);
            arrayList3.add(consumptionCompareData2);
        }
        return arrayList3;
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    @NotNull
    public ScrollMode k1() {
        return ScrollMode.YEAR;
    }

    public final Pair<LocalDate, LocalDate> l3() {
        LocalDate localDateZ = u45.INSTANCE.z(((ConsumptionCompareData) CollectionsKt.first((List) L0())).getTimestamp());
        float f = 2;
        return TuplesKt.to(localDateZ.plusMonths(MathKt.roundToInt(M0().getLowestVisibleValueX() + (M0().getBarWidth() / f) + M0().getExtraXAxisSpace())), localDateZ.plusMonths(MathKt.roundToInt((M0().getHighestVisibleValueX() - (M0().getBarWidth() / f)) - M0().getExtraXAxisSpace())).with(TemporalAdjusters.lastDayOfMonth()));
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public long q1() {
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDateWith = companion.z(getEndTime()).with(TemporalAdjusters.firstDayOfYear());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return companion.y(localDateWith);
    }
}
