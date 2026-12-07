package com.heytap.health.cervical_vertebra.ui;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$string;
import com.heytap.health.base.view.recyclercard.a;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.repository.CSRepository;
import com.heytap.health.cervical_vertebra.ui.CSWeekFragment;
import com.heytap.health.cervical_vertebra.util.CSChartTouchListener;
import com.heytap.health.cervical_vertebra.view.CSBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.oplus.aiunit.vision.ck2;
import com.oplus.aiunit.vision.ej2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jj2;
import com.oplus.aiunit.vision.kj2;
import com.oplus.aiunit.vision.nj2;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.vgp;
import com.oplus.aiunit.vision.x45;
import com.oplus.aiunit.vision.xt7;
import java.time.LocalDate;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSWeekFragment;", "Lcom/heytap/health/cervical_vertebra/ui/CSBaseFragment;", "<init>", "()V", "", "R0", "initData", "V0", "W0", "", "Lcom/heytap/health/base/view/recyclercard/a;", "r0", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/ck2;", UserInfo.SEX_FEMALE, "Lcom/oplus/aiunit/vision/ck2;", "csWeightBearingCard", "Lcom/oplus/aiunit/vision/jj2;", "G", "Lcom/oplus/aiunit/vision/jj2;", "csHeadDownRatioCard", "H", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCSWeekFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSWeekFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSWeekFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n774#2:190\n865#2,2:191\n774#2:193\n865#2,2:194\n*S KotlinDebug\n*F\n+ 1 CSWeekFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSWeekFragment\n*L\n146#1:190\n146#1:191,2\n152#1:193\n152#1:194,2\n*E\n"})
/* loaded from: classes8.dex */
public final class CSWeekFragment extends CSBaseFragment {

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final ck2 csWeightBearingCard;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final jj2 csHeadDownRatioCard;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSWeekFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/cervical_vertebra/ui/CSWeekFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/cervical_vertebra/ui/CSWeekFragment;", "", "TAG", "Ljava/lang/String;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cervical_vertebra.ui.CSWeekFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CSWeekFragment a() {
            return new CSWeekFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CSWeekFragment$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends SimpleChartGestureListener {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == ChartScrollState.IDLE) {
                long lowestVisibleValueX = (long) ((CSWeekFragment.this.p0().getLowestVisibleValueX() + CSWeekFragment.this.p0().getBarWidth() + CSWeekFragment.this.p0().getExtraXAxisSpace()) * CSWeekFragment.this.p0().getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) (CSWeekFragment.this.p0().getHighestVisibleValueX() * CSWeekFragment.this.p0().getXAxisTimeUnit().getUnit());
                long jA = x45.a(lowestVisibleValueX);
                LocalDate localDatePlusDays = x45.c(highestVisibleValueX).plusDays(1L);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                long jB = x45.b(localDatePlusDays) - 1000;
                f2b.o("CSWeekFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", jA)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", jB)));
                if (CSWeekFragment.this.getLastStartTime() == jA && CSWeekFragment.this.getLastEndTime() == jB) {
                    return;
                }
                CSWeekFragment.this.n1(jA);
                CSWeekFragment.this.k1(jB);
                CSWeekFragment.this.V0();
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.cervical_vertebra.ui.CSWeekFragment$initData$1", f = "CSWeekFragment.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.cervical_vertebra.ui.CSWeekFragment$initData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CSWeekFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<CSData> listF0;
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CSWeekFragment.this.q1(0L);
                CSWeekFragment cSWeekFragment = CSWeekFragment.this;
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                cSWeekFragment.o1(cSWeekFragment.M0(localDateNow));
                CSWeekFragment.this.F0().clear();
                listF0 = CSWeekFragment.this.F0();
                CSRepository repository = CSWeekFragment.this.getRepository();
                long mStartTime = CSWeekFragment.this.getMStartTime();
                long mEndTime = CSWeekFragment.this.getMEndTime();
                this.L$0 = listF0;
                this.label = 1;
                objA = repository.a(4, mStartTime, mEndTime, this);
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
            CSWeekFragment cSWeekFragment2 = CSWeekFragment.this;
            cSWeekFragment2.k1(cSWeekFragment2.getMEndTime());
            CSWeekFragment cSWeekFragment3 = CSWeekFragment.this;
            cSWeekFragment3.n1(cSWeekFragment3.P0(x45.c(cSWeekFragment3.getLastEndTime())));
            if (CSWeekFragment.this.F0().isEmpty()) {
                CSWeekFragment cSWeekFragment4 = CSWeekFragment.this;
                cSWeekFragment4.q1(cSWeekFragment4.getLastStartTime());
                CSWeekFragment.this.p0().setXStart(CSWeekFragment.this.p0().getXAxisTimeUnit().timeStampToUnitDouble(CSWeekFragment.this.getLastStartTime()));
                CSWeekFragment.this.p0().setChartData(CSWeekFragment.this.getRepository().c(CSWeekFragment.this.getLastStartTime(), CSWeekFragment.this.getLastEndTime(), CSWeekFragment.this.F0(), 1));
                CSWeekFragment.this.csWeightBearingCard.P();
                CSWeekFragment.this.csHeadDownRatioCard.y(0L, 0L, CSWeekFragment.this.F0(), 0L, 0L, CSWeekFragment.this.F0());
                CSWeekFragment cSWeekFragment5 = CSWeekFragment.this;
                cSWeekFragment5.f1(cSWeekFragment5.getLastStartTime(), CSWeekFragment.this.getLastEndTime(), "MMM-dd", "yyy-MMM-dd");
                return Unit.INSTANCE;
            }
            CSWeekFragment cSWeekFragment6 = CSWeekFragment.this;
            cSWeekFragment6.q1(cSWeekFragment6.P0(x45.c(((CSData) CollectionsKt.first((List) cSWeekFragment6.F0())).getDate())));
            List<CSData> listC = CSWeekFragment.this.getRepository().c(CSWeekFragment.this.getMStartTime(), CSWeekFragment.this.getMEndTime(), CSWeekFragment.this.F0(), 1);
            CSWeekFragment.this.F0().clear();
            CSWeekFragment.this.F0().addAll(listC);
            CSWeekFragment.this.p0().setXStart(CSWeekFragment.this.p0().getXAxisTimeUnit().timeStampToUnitDouble(((CSData) CollectionsKt.first((List) CSWeekFragment.this.F0())).getDate()));
            float fTimeStampToUnitDouble = (float) (CSWeekFragment.this.p0().getXAxisTimeUnit().timeStampToUnitDouble(((CSData) CollectionsKt.last((List) CSWeekFragment.this.F0())).getDate()) - CSWeekFragment.this.p0().getxStart());
            CSWeekFragment.this.p0().setXAxisMinimum(0.0f);
            CSWeekFragment.this.p0().setXAxisMaximum(fTimeStampToUnitDouble);
            CSWeekFragment.this.p0().setChartData(CSWeekFragment.this.F0());
            CSWeekFragment.this.p0().moveViewToX(fTimeStampToUnitDouble);
            CSWeekFragment.this.p0().setVisibleXRange(6.0f, 6.0f);
            CSWeekFragment.this.V0();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CSWeekFragment() {
        nj2.b bVar = nj2.b.a;
        this.csWeightBearingCard = new ck2(bVar);
        this.csHeadDownRatioCard = new jj2(bVar);
    }

    public static final String B1(CSBarChart cSBarChart, int i, double d) {
        long unit = (long) (d * cSBarChart.getXAxisTimeUnit().getUnit());
        long jA = x45.a(unit);
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return jA == x45.b(localDateNow) ? xt7.f(R$string.lib_base_chart_today) : vgp.e(unit);
    }

    public static final String C1(CSWeekFragment cSWeekFragment, int i, double d) {
        return ej2.i().format(d / 3600000.0f) + cSWeekFragment.getHourUnit();
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void R0() {
        b1(new CSChartTouchListener(getActivity(), p0(), p0().getViewPortHandler().getMatrixTouch(), 3.0f, 0));
        s0().setOnChartScrollListener(D0());
        Context context = p0().getContext();
        Context context2 = p0().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CommonMarkerView commonMarkerView = new CommonMarkerView(context, new kj2(context2));
        commonMarkerView.setChartView(p0());
        final CSBarChart cSBarChartP0 = p0();
        cSBarChartP0.initLifecycle(this);
        cSBarChartP0.setNoDataText("");
        cSBarChartP0.setOnTouchListener((ChartTouchListener) s0());
        cSBarChartP0.setXAxisTimeUnit(TimeUnit.DAY);
        cSBarChartP0.setBarWidth(0.5f);
        cSBarChartP0.setXAxisLabelCount(7);
        cSBarChartP0.setRadius(2.0f);
        cSBarChartP0.getXAxis().setGranularity(1.0f);
        cSBarChartP0.setMarker(commonMarkerView);
        cSBarChartP0.getXAxis().setYOffset(8.0f);
        cSBarChartP0.setExtraXAxisSpace((1 - cSBarChartP0.getBarWidth()) / 2);
        cSBarChartP0.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.tj2
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return CSWeekFragment.B1(cSBarChartP0, i, d);
            }
        });
        cSBarChartP0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.uj2
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return CSWeekFragment.C1(this.a, i, d);
            }
        });
        p0().setOnChartGestureListener(new b());
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void V0() {
        super.V0();
        f1(getLastStartTime(), getLastEndTime(), "MMM-dd", "yyy-MMM-dd");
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
        LocalDate localDateMinusDays = x45.c(getLastStartTime()).minusDays(7L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        long jB = x45.b(localDateMinusDays);
        long lastStartTime2 = getLastStartTime() - 1000;
        List<CSData> listF02 = F0();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listF02) {
            long date2 = ((CSData) obj2).getDate();
            if (jB <= date2 && date2 <= lastStartTime2) {
                arrayList2.add(obj2);
            }
        }
        f2b.o("CSWeekFragment", "lastStartTime " + x45.c(getLastStartTime()) + " , lastStartTime " + x45.c(getLastEndTime()) + ", lastDataStartTime " + x45.c(jB) + ", lastDataEndTime " + x45.c(lastStartTime2));
        this.csHeadDownRatioCard.y(jB, lastStartTime2, arrayList2, getLastStartTime(), getLastEndTime(), arrayList);
        this.csWeightBearingCard.O(arrayList2, arrayList, ej2.q(jB, lastStartTime2, arrayList2), ej2.q(getLastStartTime(), getLastEndTime(), arrayList));
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void W0() {
        super.W0();
        this.csWeightBearingCard.x();
        this.csHeadDownRatioCard.s();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    @NotNull
    public List<a> r0() {
        return CollectionsKt.listOf((Object[]) new ss8[]{this.csWeightBearingCard, this.csHeadDownRatioCard});
    }
}
