package com.heytap.health.cervical_vertebra.ui;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$string;
import com.heytap.health.base.view.recyclercard.a;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.repository.CSRepository;
import com.heytap.health.cervical_vertebra.ui.CSMonthFragment;
import com.heytap.health.cervical_vertebra.util.CSChartTouchListener;
import com.heytap.health.cervical_vertebra.view.CSBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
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
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J'\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"¨\u0006("}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSMonthFragment;", "Lcom/heytap/health/cervical_vertebra/ui/CSBaseFragment;", "<init>", "()V", "", "R0", "V0", "W0", "Ljava/time/LocalDate;", "date", "", "P0", "(Ljava/time/LocalDate;)J", "M0", "", "Lcom/heytap/health/base/view/recyclercard/a;", "r0", "()Ljava/util/List;", "initData", "startTime", "endTime", "", "naturalMonth", "X1", "(JJZ)V", "Lcom/oplus/aiunit/vision/ck2;", UserInfo.SEX_FEMALE, "Lcom/oplus/aiunit/vision/ck2;", "csWeightBearingCard", "Lcom/oplus/aiunit/vision/jj2;", "G", "Lcom/oplus/aiunit/vision/jj2;", "csHeadDownRatioCard", "H", "J", "chartLowestVisibleTime", "I", "chartHighestVisibleTime", "L", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCSMonthFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSMonthFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSMonthFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,326:1\n774#2:327\n865#2,2:328\n774#2:330\n865#2,2:331\n*S KotlinDebug\n*F\n+ 1 CSMonthFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSMonthFragment\n*L\n154#1:327\n154#1:328,2\n160#1:330\n160#1:331,2\n*E\n"})
/* loaded from: classes8.dex */
public final class CSMonthFragment extends CSBaseFragment {

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final ck2 csWeightBearingCard;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final jj2 csHeadDownRatioCard;

    /* renamed from: H, reason: from kotlin metadata */
    public long chartLowestVisibleTime;

    /* renamed from: I, reason: from kotlin metadata */
    public long chartHighestVisibleTime;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSMonthFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/cervical_vertebra/ui/CSMonthFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/cervical_vertebra/ui/CSMonthFragment;", "", "TAG", "Ljava/lang/String;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cervical_vertebra.ui.CSMonthFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CSMonthFragment a() {
            return new CSMonthFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CSMonthFragment$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends SimpleChartGestureListener {
        public final /* synthetic */ CSBarChart a;
        public final /* synthetic */ CSMonthFragment b;

        public b(CSBarChart cSBarChart, CSMonthFragment cSMonthFragment) {
            this.a = cSBarChart;
            this.b = cSMonthFragment;
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            boolean z;
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == ChartScrollState.IDLE) {
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                long lowestVisibleValueX = (long) ((this.a.getLowestVisibleValueX() + this.a.getBarWidth() + this.a.getExtraXAxisSpace()) * this.a.getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) (this.a.getHighestVisibleValueX() * this.a.getXAxisTimeUnit().getUnit());
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleValueX), zoneIdSystemDefault).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), zoneIdSystemDefault).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                f2b.o("CSMonthFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli2)));
                this.b.chartLowestVisibleTime = epochMilli;
                vv8 vv8Var = vv8.a;
                if (vv8Var.b(this.b.chartLowestVisibleTime)) {
                    CSMonthFragment cSMonthFragment = this.b;
                    cSMonthFragment.chartHighestVisibleTime = vv8Var.a(cSMonthFragment.chartLowestVisibleTime);
                    z = true;
                } else {
                    this.b.chartHighestVisibleTime = epochMilli2;
                    z = false;
                }
                boolean z2 = z;
                if (this.b.getLastStartTime() == this.b.chartLowestVisibleTime && this.b.getLastEndTime() == this.b.chartHighestVisibleTime) {
                    return;
                }
                CSMonthFragment cSMonthFragment2 = this.b;
                cSMonthFragment2.n1(cSMonthFragment2.chartLowestVisibleTime);
                CSMonthFragment cSMonthFragment3 = this.b;
                cSMonthFragment3.k1(cSMonthFragment3.chartHighestVisibleTime);
                this.b.V0();
                CSMonthFragment cSMonthFragment4 = this.b;
                cSMonthFragment4.X1(cSMonthFragment4.chartLowestVisibleTime, this.b.chartHighestVisibleTime, z2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.cervical_vertebra.ui.CSMonthFragment$initData$1", f = "CSMonthFragment.kt", i = {}, l = {UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCSMonthFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSMonthFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSMonthFragment$initData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,326:1\n1869#2,2:327\n774#2:329\n865#2,2:330\n774#2:332\n865#2,2:333\n*S KotlinDebug\n*F\n+ 1 CSMonthFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSMonthFragment$initData$1\n*L\n274#1:327,2\n295#1:329\n295#1:330,2\n300#1:332\n300#1:333,2\n*E\n"})
    /* renamed from: com.heytap.health.cervical_vertebra.ui.CSMonthFragment$initData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CSMonthFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<CSData> listF0;
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CSMonthFragment.this.q1(0L);
                CSMonthFragment cSMonthFragment = CSMonthFragment.this;
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                cSMonthFragment.o1(cSMonthFragment.M0(localDateNow));
                CSMonthFragment cSMonthFragment2 = CSMonthFragment.this;
                cSMonthFragment2.k1(cSMonthFragment2.getMEndTime());
                CSMonthFragment cSMonthFragment3 = CSMonthFragment.this;
                LocalDate localDateNow2 = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
                cSMonthFragment3.n1(cSMonthFragment3.P0(localDateNow2));
                CSMonthFragment.this.F0().clear();
                listF0 = CSMonthFragment.this.F0();
                CSRepository repository = CSMonthFragment.this.getRepository();
                long mStartTime = CSMonthFragment.this.getMStartTime();
                long mEndTime = CSMonthFragment.this.getMEndTime();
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
            if (CSMonthFragment.this.F0().isEmpty()) {
                CSMonthFragment cSMonthFragment4 = CSMonthFragment.this;
                cSMonthFragment4.q1(cSMonthFragment4.getLastStartTime());
                CSMonthFragment.this.p0().setXStart(CSMonthFragment.this.p0().getXAxisTimeUnit().timeStampToUnitDouble(CSMonthFragment.this.getLastStartTime()));
                CSMonthFragment.this.p0().setChartData(CSMonthFragment.this.getRepository().c(CSMonthFragment.this.getLastStartTime(), CSMonthFragment.this.getLastEndTime(), CSMonthFragment.this.F0(), 1));
                CSMonthFragment.this.csWeightBearingCard.P();
                CSMonthFragment.this.csHeadDownRatioCard.y(0L, 0L, CSMonthFragment.this.F0(), 0L, 0L, CSMonthFragment.this.F0());
                CSMonthFragment cSMonthFragment5 = CSMonthFragment.this;
                cSMonthFragment5.X1(cSMonthFragment5.getLastStartTime(), CSMonthFragment.this.getLastEndTime(), vv8.a.b(CSMonthFragment.this.chartLowestVisibleTime));
                return Unit.INSTANCE;
            }
            CSMonthFragment cSMonthFragment6 = CSMonthFragment.this;
            cSMonthFragment6.q1(cSMonthFragment6.P0(x45.c(((CSData) CollectionsKt.first((List) cSMonthFragment6.F0())).getDate())));
            List<CSData> listC = CSMonthFragment.this.getRepository().c(CSMonthFragment.this.getMStartTime(), CSMonthFragment.this.getMEndTime(), CSMonthFragment.this.F0(), 1);
            if (CSMonthFragment.this.getActivity() instanceof CervicalSpineActivity) {
                FragmentActivity activity = CSMonthFragment.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.cervical_vertebra.ui.CervicalSpineActivity");
                Map<Long, CSData> mapTa = ((CervicalSpineActivity) activity).ta();
                FragmentActivity activity2 = CSMonthFragment.this.getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.heytap.health.cervical_vertebra.ui.CervicalSpineActivity");
                ((CervicalSpineActivity) activity2).Ba(((CSData) CollectionsKt.first((List) CSMonthFragment.this.F0())).getDate());
                for (CSData cSData : CSMonthFragment.this.F0()) {
                    mapTa.put(Boxing.boxLong(x45.a(cSData.getDate())), cSData);
                }
            }
            CSMonthFragment.this.F0().clear();
            CSMonthFragment.this.F0().addAll(listC);
            CSMonthFragment.this.p0().setXStart(CSMonthFragment.this.p0().getXAxisTimeUnit().timeStampToUnitDouble(((CSData) CollectionsKt.first((List) CSMonthFragment.this.F0())).getDate()));
            float size = (CSMonthFragment.this.F0().size() + 30) - t45.INSTANCE.c(((CSData) CollectionsKt.last((List) CSMonthFragment.this.F0())).getDate()).getDayOfMonth();
            CSMonthFragment.this.p0().setXAxisMinimum(0.0f);
            CSMonthFragment.this.p0().setXAxisMaximum(size);
            CSMonthFragment.this.p0().moveViewToX(size);
            CSMonthFragment.this.p0().setChartData(CSMonthFragment.this.F0());
            CSMonthFragment.this.p0().setVisibleXRange(30.0f, 30.0f);
            CSMonthFragment cSMonthFragment7 = CSMonthFragment.this;
            cSMonthFragment7.X1(cSMonthFragment7.getLastStartTime(), CSMonthFragment.this.getLastEndTime(), vv8.a.b(CSMonthFragment.this.chartLowestVisibleTime));
            List<CSData> listF02 = CSMonthFragment.this.F0();
            CSMonthFragment cSMonthFragment8 = CSMonthFragment.this;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listF02) {
                long lastStartTime = cSMonthFragment8.getLastStartTime();
                long lastEndTime = cSMonthFragment8.getLastEndTime();
                long date = ((CSData) obj2).getDate();
                if (lastStartTime <= date && date <= lastEndTime) {
                    arrayList.add(obj2);
                }
            }
            CSMonthFragment cSMonthFragment9 = CSMonthFragment.this;
            LocalDate localDateMinusDays = x45.c(cSMonthFragment9.getLastStartTime()).minusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            long jP0 = cSMonthFragment9.P0(localDateMinusDays);
            long jM0 = CSMonthFragment.this.M0(x45.c(jP0));
            List<CSData> listF03 = CSMonthFragment.this.F0();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : listF03) {
                long date2 = ((CSData) obj3).getDate();
                if (jP0 <= date2 && date2 <= jM0) {
                    arrayList2.add(obj3);
                }
            }
            f2b.o("CSMonthFragment", "lastStartTime " + x45.c(CSMonthFragment.this.getLastStartTime()) + " ,lastStartTime " + x45.c(CSMonthFragment.this.getLastEndTime()) + ", lastDataStartTime " + x45.c(jP0) + ", lastDataEndTime " + x45.c(jM0));
            CSMonthFragment.this.csHeadDownRatioCard.y(jP0, jM0, arrayList2, CSMonthFragment.this.getLastStartTime(), CSMonthFragment.this.getLastEndTime(), arrayList);
            CSMonthFragment.this.csWeightBearingCard.O(arrayList2, arrayList, ej2.q(jP0, jM0, arrayList2), ej2.q(CSMonthFragment.this.getLastStartTime(), CSMonthFragment.this.getLastEndTime(), arrayList));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CSMonthFragment() {
        nj2.a aVar = nj2.a.a;
        this.csWeightBearingCard = new ck2(aVar);
        this.csHeadDownRatioCard = new jj2(aVar);
    }

    public static final String S1(CSMonthFragment cSMonthFragment, int i, double d) {
        return ej2.i().format(d / 3600000.0f) + cSMonthFragment.getHourUnit();
    }

    public static final String U1(CSBarChart cSBarChart, CSMonthFragment cSMonthFragment, int i, double d) {
        long unit = (long) (d * cSBarChart.getXAxisTimeUnit().getUnit());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(unit));
        return i == 0 ? op9.d(unit, "MMMd") : op9.b(unit, System.currentTimeMillis()) ? cSMonthFragment.getString(R$string.lib_base_chart_today) : c3d.h(calendar.get(5));
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public long M0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDatePlusDays = date.with(TemporalAdjusters.lastDayOfMonth()).plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return x45.b(localDatePlusDays) - 1;
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public long P0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDateWith = date.with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return x45.b(localDateWith);
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void R0() {
        b1(new CSChartTouchListener(getActivity(), p0(), p0().getViewPortHandler().getMatrixTouch(), 3.0f, 1));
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
        cSBarChartP0.setRadius(2.0f);
        cSBarChartP0.getXAxis().setLabelCount(5, true);
        cSBarChartP0.setForceGranularity(true);
        cSBarChartP0.getXAxis().setGranularity(3.0f);
        cSBarChartP0.enableFormatXLabelFromLowX();
        cSBarChartP0.setLstBarNotEnabled(true, -7829368);
        cSBarChartP0.setMarker(commonMarkerView);
        cSBarChartP0.getXAxis().setYOffset(8.0f);
        cSBarChartP0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.lj2
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return CSMonthFragment.S1(this.a, i, d);
            }
        });
        cSBarChartP0.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.mj2
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return CSMonthFragment.U1(cSBarChartP0, this, i, d);
            }
        });
        cSBarChartP0.setOnChartGestureListener(new b(cSBarChartP0, this));
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void V0() {
        boolean z;
        super.V0();
        vv8 vv8Var = vv8.a;
        if (vv8Var.b(getLastStartTime())) {
            this.chartLowestVisibleTime = getLastStartTime();
            long jA = vv8Var.a(getLastStartTime());
            this.chartHighestVisibleTime = jA;
            k1(jA);
            z = true;
        } else {
            z = false;
        }
        X1(getLastStartTime(), getLastEndTime(), z);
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
        LocalDate localDateMinusMonths = x45.c(getLastStartTime()).minusMonths(1L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
        long jB = x45.b(localDateMinusMonths);
        long lastStartTime2 = getLastStartTime() - 1000;
        List<CSData> listF02 = F0();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listF02) {
            long date2 = ((CSData) obj2).getDate();
            if (jB <= date2 && date2 <= lastStartTime2) {
                arrayList2.add(obj2);
            }
        }
        f2b.o("CSMonthFragment", "lastStartTime " + x45.c(getLastStartTime()) + " , lastStartTime " + x45.c(getLastEndTime()) + ", lastDataStartTime " + x45.c(jB) + ", lastDataEndTime " + x45.c(lastStartTime2));
        this.csHeadDownRatioCard.y(jB, lastStartTime2, arrayList2, getLastStartTime(), getLastEndTime(), arrayList);
        this.csWeightBearingCard.O(arrayList2, arrayList, ej2.q(jB, lastStartTime2, arrayList2), ej2.q(getLastStartTime(), getLastEndTime(), arrayList));
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void W0() {
        super.W0();
        this.csWeightBearingCard.x();
        this.csHeadDownRatioCard.s();
    }

    public final void X1(long startTime, long endTime, boolean naturalMonth) {
        if (naturalMonth) {
            e1(startTime, endTime, vv8.a.c(startTime, "yyyMMM"));
            return;
        }
        if (x45.c(startTime).getYear() == x45.c(System.currentTimeMillis()).getYear()) {
            vv8 vv8Var = vv8.a;
            e1(startTime, endTime, vv8Var.c(startTime, "MMM-dd") + "-" + vv8Var.c(endTime, "MMM-dd"));
            return;
        }
        vv8 vv8Var2 = vv8.a;
        e1(startTime, endTime, vv8Var2.c(startTime, "yyy-MMM-dd") + "-" + vv8Var2.c(endTime, "yyy-MMM-dd"));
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
