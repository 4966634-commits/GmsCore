package com.heytap.health.daily.ui.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.camera.video.AudioStats;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.daily.R$plurals;
import com.heytap.health.daily.R$string;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.ui.ConsumptionHistoryActivity;
import com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment;
import com.heytap.health.daily.ui.fragment.DailyConsumptionWeekFragment;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u0003\"45B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010\u0003J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010#R\u0018\u0010'\u001a\u00060$R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u00060(R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;", "<init>", "()V", "Ljava/time/LocalDate;", "startDate", "endDate", "", "Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "dataList", "b3", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;)Ljava/util/List;", "", "c3", "a3", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "", "lowX", "highX", "", "startTime", "endTime", Node.I_TAG, "(FFJJ)V", "Z1", "Lcom/oplus/aiunit/vision/pen;", "timeStampedData", "S1", "(Lcom/oplus/aiunit/vision/pen;)V", "U1", "date", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment$c;", "Q", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment$c;", "myWeekStatDataObserver", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment$b;", "R", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment$b;", "myWeekDataObserver", "q1", "()J", "statStartTime", "Lcom/heytap/health/daily/utils/ScrollMode;", "k1", "()Lcom/heytap/health/daily/utils/ScrollMode;", "scrollMode", ExifInterface.LONGITUDE_WEST, "b", "c", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDailyConsumptionWeekFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyConsumptionWeekFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n774#2:306\n865#2,2:307\n1#3:309\n*S KotlinDebug\n*F\n+ 1 DailyConsumptionWeekFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment\n*L\n72#1:306\n72#1:307,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DailyConsumptionWeekFragment extends DailyConsumptionBaseFragment {

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final c myWeekStatDataObserver = new c();

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final b myWeekDataObserver = new b();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment;", "", "TAG", "Ljava/lang/String;", "", "WEEK_DAY_RANGE", UserInfo.SEX_FEMALE, "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.daily.ui.fragment.DailyConsumptionWeekFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DailyConsumptionWeekFragment a() {
            return new DailyConsumptionWeekFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment$b;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment$BaseDataObserver;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;", "<init>", "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends DailyConsumptionBaseFragment.BaseDataObserver {
        public b() {
            super();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment$c;", "Landroidx/lifecycle/Observer;", "", "Lcom/heytap/databaseengine/model/SportDataStat;", "<init>", "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment;)V", "sportDataStats", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class c implements Observer<List<? extends SportDataStat>> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@NotNull List<? extends SportDataStat> sportDataStats) throws Resources.NotFoundException {
            String quantityString;
            Resources resources;
            Intrinsics.checkNotNullParameter(sportDataStats, "sportDataStats");
            f2b.o("DailyConsumptionWeekFragment", "observe week consumption stat data");
            int iE = fwk.e(sportDataStats.get(0).getTotalSteps());
            if (fwk.K()) {
                Context context = DailyConsumptionWeekFragment.this.getContext();
                if (context == null || (resources = context.getResources()) == null) {
                    quantityString = null;
                } else {
                    int i = iE / 1000;
                    quantityString = resources.getQuantityString(R$plurals.health_daily_activity_kilojoule, i, Integer.valueOf(i));
                }
            } else {
                quantityString = xt7.g(R$string.health_daily_calorie, c3d.h(iE / 1000));
            }
            DailyConsumptionWeekFragment.this.Q0().u.setText(new g9e.a(DailyConsumptionWeekFragment.this.getContext(), quantityString).i(ViewCompat.MEASURED_STATE_MASK).j(2).l(oth.n(DailyConsumptionWeekFragment.this.getContext(), 34.0f)).h().a());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/daily/ui/fragment/DailyConsumptionWeekFragment$d", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            int iMin = Math.min((int) (((TimeStampedData) data).getY() / 1000.0f), 9999);
            if (fwk.K()) {
                Context context = DailyConsumptionWeekFragment.this.getContext();
                if (context == null || (resources = context.getResources()) == null) {
                    return null;
                }
                return resources.getQuantityString(R$plurals.health_daily_activity_kilojoule, iMin, Integer.valueOf(iMin));
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = DailyConsumptionWeekFragment.this.getString(R$string.health_daily_calorie);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{c3d.h(iMin)}, 1));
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

    private final void a3() {
        BuildersKt__Builders_commonKt.launch$default(this, getMExceptionHandler(), null, new DailyConsumptionWeekFragment$getCompareData$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ConsumptionCompareData> b3(LocalDate startDate, LocalDate endDate, List<ConsumptionCompareData> dataList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : dataList) {
            u45.Companion companion = u45.INSTANCE;
            if (companion.v(startDate, endDate, companion.j(((ConsumptionCompareData) obj).getTimestamp()))) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    private final void c3() {
        M0().setXAxisTimeUnit(TimeUnit.DAY);
        M0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.vu4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return DailyConsumptionWeekFragment.d3(this.a, i, d2);
            }
        });
        M0().setYAxisMinimum(0.0f);
        M0().setYAxisLabelCount(4);
        M0().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.wu4
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return DailyConsumptionWeekFragment.g3(i, d2);
            }
        });
        M0().setMarker(new CommonMarkerView(M0().getContext(), new d()));
        M0().setExtraTopOffset(54.0f);
    }

    public static final String d3(DailyConsumptionWeekFragment dailyConsumptionWeekFragment, int i, double d2) {
        long unit = (long) (d2 * dailyConsumptionWeekFragment.M0().getXAxisTimeUnit().getUnit());
        return op9.b(unit, System.currentTimeMillis()) ? dailyConsumptionWeekFragment.getString(com.heytap.health.base.R$string.lib_base_chart_today) : op9.a(dailyConsumptionWeekFragment.M0().getContext(), unit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g3(int i, double d2) {
        return c3d.h(MathKt.roundToInt(d2 / 1000.0d));
    }

    public static final void h3(DailyConsumptionWeekFragment dailyConsumptionWeekFragment) {
        dailyConsumptionWeekFragment.M0().moveToDataX(dailyConsumptionWeekFragment.M0().getXAxisTimeUnit().timeStampToUnitDouble(dailyConsumptionWeekFragment.getDefaultStartTime()));
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void R1(float lowX, float highX, long startTime, long endTime) {
        super.R1(lowX, highX, startTime, endTime);
        x2(LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        w2(LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000);
        if (op9.b(getLastStartTime(), startTime) && op9.b(getLastEndTime(), endTime)) {
            return;
        }
        G2(startTime);
        E2(endTime);
        h2();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void S1(@NotNull pen timeStampedData) {
        Object next;
        long minTime;
        Intrinsics.checkNotNullParameter(timeStampedData, "timeStampedData");
        f2b.c("DailyConsumptionWeekFragment", "get week day data success");
        K2(timeStampedData.c());
        List<ConsumptionCompareData> listB = timeStampedData.b();
        Intrinsics.checkNotNullExpressionValue(listB, "getDataList(...)");
        L2(listB);
        L0().clear();
        L0().addAll(r1());
        J2(u45.INSTANCE.x(((ConsumptionCompareData) CollectionsKt.first((List) L0())).getTimestamp()));
        if (getActivity() instanceof ConsumptionHistoryActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.daily.ui.ConsumptionHistoryActivity");
            ConsumptionHistoryActivity consumptionHistoryActivity = (ConsumptionHistoryActivity) activity;
            Iterator<T> it = L0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((ConsumptionCompareData) next).getCalorie() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        break;
                    }
                }
            }
            ConsumptionCompareData consumptionCompareData = (ConsumptionCompareData) next;
            if (consumptionCompareData != null) {
                minTime = u45.INSTANCE.x(consumptionCompareData.getTimestamp());
            } else {
                minTime = getMinTime();
            }
            consumptionHistoryActivity.za(minTime);
        }
        if (M0().getXAxis().getAxisMaximum() > 0.0f) {
            f2b.o("DailyConsumptionWeekFragment", "set chart Data change");
            M0().setConsumptionData(r1());
        } else {
            M0().setXStart(M0().getXAxisTimeUnit().timeStampToUnitDouble(timeStampedData.a()));
            M0().setXAxisMinimum(0.0f);
            M0().setXAxisMaximum((r1().size() + 6) - u45.INSTANCE.j(r1().get(r1().size() - 1).getTimestamp()).getDayOfWeek().getValue());
            M0().setVisibleXRange(6.0f, 6.0f);
            M0().setConsumptionData(r1());
            if (getMSelected()) {
                M0().animateWaveY();
            } else {
                ChartAnimator animator = M0().getAnimator();
                if (animator instanceof CustomChartAnimator) {
                    ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
                }
            }
            h2();
            M0().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.xu4
                @Override // java.lang.Runnable
                public final void run() {
                    DailyConsumptionWeekFragment.h3(this.i);
                }
            }, 150L);
        }
        a3();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void U1() {
        super.U1();
        s1().v(8, getLastStartTime(), getLastEndTime()).observe(this, this.myWeekStatDataObserver);
        a3();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void Z1() {
        s1().u(4, 0L, getEndTime(), getDefaultStartTime(), 1).observe(this, this.myWeekDataObserver);
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.daily.ui.fragment.CalendarPanelFragment.b
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        super.a(date);
        LocalDateTime localDateTimeAtStartOfDay = u45.INSTANCE.j(getLastStartTime()).atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        float fDate2XAxisOffset = M0().date2XAxisOffset(localDateTimeAtStartOfDay);
        float barWidth = 6 + fDate2XAxisOffset + (M0().getBarWidth() / 2) + M0().getExtraXAxisSpace();
        f2b.o("DailyConsumptionWeekFragment", "onClickDate move to startX:" + fDate2XAxisOffset);
        M0().moveViewToX(fDate2XAxisOffset);
        h2();
        M0().animateWaveY(Float.valueOf(fDate2XAxisOffset), Float.valueOf(barWidth));
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        c3();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    @NotNull
    public ScrollMode k1() {
        return ScrollMode.WEEK;
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public long q1() {
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDateMinusDays = LocalDate.now().minusDays(LocalDate.now().getDayOfWeek().getValue() - 1);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        return companion.y(localDateMinusDays);
    }
}
