package com.heytap.health.cervical_vertebra.ui;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.recyclercard.a;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.repository.CSRepository;
import com.heytap.health.cervical_vertebra.ui.CSYearFragment;
import com.heytap.health.cervical_vertebra.util.CSChartTouchListener;
import com.heytap.health.cervical_vertebra.view.CSBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.ck2;
import com.oplus.aiunit.vision.ej2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jj2;
import com.oplus.aiunit.vision.kj2;
import com.oplus.aiunit.vision.nj2;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.t45;
import com.oplus.aiunit.vision.vv8;
import com.oplus.aiunit.vision.x45;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0003R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSYearFragment;", "Lcom/heytap/health/cervical_vertebra/ui/CSBaseFragment;", "<init>", "()V", "", "startTime", "endTime", "", "N1", "(JJ)V", "R0", "Ljava/time/LocalDate;", "date", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "V0", "P0", "(Ljava/time/LocalDate;)J", "M0", "", "Lcom/heytap/health/base/view/recyclercard/a;", "r0", "()Ljava/util/List;", "initData", "W0", "Lcom/oplus/aiunit/vision/ck2;", UserInfo.SEX_FEMALE, "Lcom/oplus/aiunit/vision/ck2;", "mCSWeightBearingCard", "Lcom/oplus/aiunit/vision/jj2;", "G", "Lcom/oplus/aiunit/vision/jj2;", "mCSHeadDownRatioCard", "H", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCSYearFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSYearFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSYearFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,236:1\n774#2:237\n865#2,2:238\n774#2:240\n865#2,2:241\n*S KotlinDebug\n*F\n+ 1 CSYearFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSYearFragment\n*L\n132#1:237\n132#1:238,2\n137#1:240\n137#1:241,2\n*E\n"})
/* loaded from: classes8.dex */
public final class CSYearFragment extends CSBaseFragment {

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final ck2 mCSWeightBearingCard;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final jj2 mCSHeadDownRatioCard;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSYearFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/cervical_vertebra/ui/CSYearFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/cervical_vertebra/ui/CSYearFragment;", "", "TAG", "Ljava/lang/String;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cervical_vertebra.ui.CSYearFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CSYearFragment a() {
            return new CSYearFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CSYearFragment$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends SimpleChartGestureListener {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (!CSYearFragment.this.F0().isEmpty() && state == ChartScrollState.IDLE) {
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(CSYearFragment.this.F0().get(MathKt.roundToInt((float) (CSYearFragment.this.p0().getLowestVisibleValueX() + CSYearFragment.this.p0().getBarWidth() + CSYearFragment.this.p0().getExtraXAxisSpace()))).getDate()), zoneIdSystemDefault).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli), zoneIdSystemDefault).plusYears(1L).toLocalDate().atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1000;
                f2b.o("CSYearFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli2)));
                if (CSYearFragment.this.getLastStartTime() == epochMilli && CSYearFragment.this.getLastEndTime() == epochMilli2) {
                    return;
                }
                CSYearFragment.this.n1(epochMilli);
                CSYearFragment.this.k1(epochMilli2);
                CSYearFragment.this.V0();
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.cervical_vertebra.ui.CSYearFragment$initData$1", f = "CSYearFragment.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.cervical_vertebra.ui.CSYearFragment$initData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CSYearFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<CSData> listF0;
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CSYearFragment.this.q1(0L);
                CSYearFragment cSYearFragment = CSYearFragment.this;
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                cSYearFragment.o1(cSYearFragment.M0(localDateNow));
                CSYearFragment.this.F0().clear();
                listF0 = CSYearFragment.this.F0();
                CSRepository repository = CSYearFragment.this.getRepository();
                long mStartTime = CSYearFragment.this.getMStartTime();
                long mEndTime = CSYearFragment.this.getMEndTime();
                this.L$0 = listF0;
                this.label = 1;
                objA = repository.a(6, mStartTime, mEndTime, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List<CSData> list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                listF0 = list;
                objA = obj;
            }
            listF0.addAll((Collection) objA);
            CSYearFragment cSYearFragment2 = CSYearFragment.this;
            cSYearFragment2.k1(cSYearFragment2.getMEndTime());
            CSYearFragment cSYearFragment3 = CSYearFragment.this;
            cSYearFragment3.n1(cSYearFragment3.P0(x45.c(cSYearFragment3.getLastEndTime())));
            if (CSYearFragment.this.F0().isEmpty()) {
                CSYearFragment cSYearFragment4 = CSYearFragment.this;
                cSYearFragment4.q1(cSYearFragment4.getLastStartTime());
                CSYearFragment.this.mCSWeightBearingCard.P();
                CSYearFragment.this.mCSHeadDownRatioCard.y(0L, 0L, CSYearFragment.this.F0(), 0L, 0L, CSYearFragment.this.F0());
                CSYearFragment cSYearFragment5 = CSYearFragment.this;
                cSYearFragment5.N1(cSYearFragment5.getLastStartTime(), CSYearFragment.this.getLastEndTime());
                CSYearFragment.this.F0().addAll(CSYearFragment.this.getRepository().c(CSYearFragment.this.getLastStartTime(), CSYearFragment.this.getLastEndTime(), CSYearFragment.this.F0(), 2));
                CSYearFragment.this.p0().setChartData(CSYearFragment.this.F0(), false);
                return Unit.INSTANCE;
            }
            CSYearFragment cSYearFragment6 = CSYearFragment.this;
            cSYearFragment6.q1(cSYearFragment6.P0(x45.c(((CSData) CollectionsKt.first((List) cSYearFragment6.F0())).getDate())));
            List<CSData> listC = CSYearFragment.this.getRepository().c(CSYearFragment.this.getMStartTime(), CSYearFragment.this.getMEndTime(), CSYearFragment.this.F0(), 2);
            CSYearFragment.this.F0().clear();
            CSYearFragment.this.F0().addAll(listC);
            CSYearFragment cSYearFragment7 = CSYearFragment.this;
            cSYearFragment7.q1(cSYearFragment7.P0(x45.c(((CSData) CollectionsKt.first((List) cSYearFragment7.F0())).getDate())));
            int size = CSYearFragment.this.F0().size() - 1;
            CSYearFragment.this.p0().setXAxisMinimum(0.0f);
            float f = size;
            CSYearFragment.this.p0().setXAxisMaximum(f);
            CSYearFragment.this.p0().setChartData(CSYearFragment.this.F0(), false);
            CSYearFragment.this.p0().moveViewToX(f);
            CSYearFragment.this.p0().setVisibleXRange(11.0f, 11.0f);
            CSYearFragment.this.V0();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CSYearFragment() {
        nj2.c cVar = nj2.c.a;
        this.mCSWeightBearingCard = new ck2(cVar);
        this.mCSHeadDownRatioCard = new jj2(cVar);
    }

    public static final String C1(CSYearFragment cSYearFragment, int i, double d) {
        return ej2.i().format(d / 3600000.0f) + cSYearFragment.getHourUnit();
    }

    public static final String L1(CSYearFragment cSYearFragment, int i, double d) {
        int i2;
        if (d % 1 != AudioStats.AUDIO_AMPLITUDE_NONE || (i2 = (int) d) < 0 || i2 >= cSYearFragment.F0().size()) {
            return "";
        }
        long date = cSYearFragment.F0().get(i2).getDate();
        return i == 0 ? op9.d(date, "MMM") : c3d.h(LocalDateTime.ofInstant(Instant.ofEpochMilli(date), ZoneId.systemDefault()).getMonthValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N1(long startTime, long endTime) {
        if (x45.c(startTime).getYear() == x45.c(endTime).getYear()) {
            e1(startTime, endTime, vv8.a.c(startTime, "yyy"));
            return;
        }
        vv8 vv8Var = vv8.a;
        e1(startTime, endTime, vv8Var.c(startTime, "yyyMMM") + "-" + vv8Var.c(endTime, "yyyMMM"));
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public long M0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDatePlusDays = date.with(TemporalAdjusters.lastDayOfYear()).plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return x45.b(localDatePlusDays) - 1000;
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public long P0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDateWith = date.with(TemporalAdjusters.firstDayOfYear());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return x45.b(localDateWith);
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void R0() {
        b1(new CSChartTouchListener(getActivity(), p0(), p0().getViewPortHandler().getMatrixTouch(), 3.0f, 2));
        s0().setOnChartScrollListener(D0());
        Context context = p0().getContext();
        Context context2 = p0().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        kj2 kj2Var = new kj2(context2);
        kj2Var.b("yyyMMM");
        CommonMarkerView commonMarkerView = new CommonMarkerView(context, kj2Var);
        commonMarkerView.setChartView(p0());
        CSBarChart cSBarChartP0 = p0();
        cSBarChartP0.initLifecycle(this);
        cSBarChartP0.setNoDataText("");
        cSBarChartP0.setOnTouchListener((ChartTouchListener) s0());
        cSBarChartP0.setBarWidth(0.5f);
        cSBarChartP0.setRadius(2.0f);
        cSBarChartP0.getXAxis().setLabelCount(12, true);
        cSBarChartP0.setForceGranularity(true);
        cSBarChartP0.getXAxis().setGranularity(1.0f);
        cSBarChartP0.enableFormatXLabelFromLowX();
        cSBarChartP0.setMarker(commonMarkerView);
        cSBarChartP0.getXAxis().setYOffset(8.0f);
        cSBarChartP0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ek2
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return CSYearFragment.C1(this.a, i, d);
            }
        });
        cSBarChartP0.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.fk2
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return CSYearFragment.L1(this.a, i, d);
            }
        });
        cSBarChartP0.setOnChartGestureListener(new b());
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void V0() {
        List<CSData> list;
        long j;
        long j2;
        super.V0();
        N1(getLastStartTime(), getLastEndTime());
        List<CSData> listF0 = F0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF0) {
            long lastStartTime = getLastStartTime();
            long lastEndTime = getLastEndTime();
            long date = ((CSData) obj).getDate();
            if (lastStartTime <= date && date <= lastEndTime) {
                arrayList.add(obj);
            }
        }
        LocalDate localDateMinusYears = x45.c(getLastStartTime()).minusYears(1L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusYears, "minusYears(...)");
        long jB = x45.b(localDateMinusYears);
        long lastStartTime2 = getLastStartTime() - 1000;
        List<CSData> listF02 = F0();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listF02) {
            long date2 = ((CSData) obj2).getDate();
            if (jB <= date2 && date2 <= lastStartTime2) {
                arrayList2.add(obj2);
            }
        }
        List<CSData> mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        if (jB < getMStartTime()) {
            j2 = jB;
            list = mutableList;
            j = lastStartTime2;
            List<CSData> listC = getRepository().c(j2, j, list, 2);
            list.clear();
            list.addAll(listC);
        } else {
            list = mutableList;
            j = lastStartTime2;
            j2 = jB;
        }
        f2b.o("CSYearFragment", "lastStartTime " + x45.c(getLastStartTime()) + " ,lastEndTime " + x45.c(getLastEndTime()) + ", lastDataStartTime " + x45.c(j2) + ", lastDataEndTime " + x45.c(j));
        long j3 = j2;
        long j4 = j;
        List<CSData> list2 = list;
        this.mCSHeadDownRatioCard.y(j3, j4, list2, getLastStartTime(), getLastEndTime(), arrayList);
        this.mCSWeightBearingCard.O(list2, arrayList, ej2.q(j3, j4, list2), ej2.q(getLastStartTime(), getLastEndTime(), arrayList));
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void W0() {
        super.W0();
        this.mCSWeightBearingCard.x();
        this.mCSHeadDownRatioCard.s();
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment, com.heytap.health.cervical_vertebra.ui.CalendarPanelFragment.b
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        n1(P0(date));
        k1(M0(date));
        V0();
        Intrinsics.checkNotNull(getActivity(), "null cannot be cast to non-null type com.heytap.health.cervical_vertebra.ui.CervicalSpineActivity");
        p0().moveViewToX((t45.INSTANCE.b(x45.c(P0(x45.c(((CervicalSpineActivity) r4).getMFirstDataTime()))), x45.c(getLastStartTime())) - (p0().getBarWidth() / 2)) - p0().getExtraXAxisSpace());
        COUIBottomSheetDialogFragment dialogFragment = getDialogFragment();
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    @NotNull
    public List<a> r0() {
        return CollectionsKt.listOf((Object[]) new ss8[]{this.mCSWeightBearingCard, this.mCSHeadDownRatioCard});
    }
}
