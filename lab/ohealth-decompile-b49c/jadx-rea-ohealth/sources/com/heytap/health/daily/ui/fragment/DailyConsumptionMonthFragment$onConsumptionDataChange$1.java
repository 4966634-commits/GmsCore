package com.heytap.health.daily.ui.fragment;

import androidx.fragment.app.FragmentActivity;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.ui.ConsumptionHistoryActivity;
import com.heytap.health.daily.ui.fragment.DailyConsumptionMonthFragment$onConsumptionDataChange$1;
import com.heytap.health.daily.view.DailyCustBarChart;
import com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchServiceId;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pen;
import com.oplus.aiunit.vision.u45;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.daily.ui.fragment.DailyConsumptionMonthFragment$onConsumptionDataChange$1", f = "DailyConsumptionMonthFragment.kt", i = {}, l = {FindWatchProto$FindWatchServiceId.SERVICE_ID_FIND_WATCH_VALUE}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDailyConsumptionMonthFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyConsumptionMonthFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment$onConsumptionDataChange$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,375:1\n1869#2,2:376\n*S KotlinDebug\n*F\n+ 1 DailyConsumptionMonthFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionMonthFragment$onConsumptionDataChange$1\n*L\n264#1:376,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DailyConsumptionMonthFragment$onConsumptionDataChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ConsumptionCompareData> $tempList;
    final /* synthetic */ pen $timeStampedData;
    int label;
    final /* synthetic */ DailyConsumptionMonthFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.daily.ui.fragment.DailyConsumptionMonthFragment$onConsumptionDataChange$1$2", f = "DailyConsumptionMonthFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.daily.ui.fragment.DailyConsumptionMonthFragment$onConsumptionDataChange$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ DailyConsumptionMonthFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DailyConsumptionMonthFragment dailyConsumptionMonthFragment, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = dailyConsumptionMonthFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(DailyConsumptionMonthFragment dailyConsumptionMonthFragment) {
            dailyConsumptionMonthFragment.M0().moveToIndex(dailyConsumptionMonthFragment.r1().size() - 1);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.M0().getXAxis().getAxisMaximum() > 0.0f) {
                f2b.o("DailyConsumptionMonthFragment", "set chart Data change");
                this.this$0.M0().setConsumptionData(this.this$0.r1());
            } else {
                this.this$0.M0().setXStart(this.this$0.M0().getXAxisTimeUnit().timeStampToUnitDouble(((ConsumptionCompareData) CollectionsKt.first((List) this.this$0.r1())).getTimestamp()));
                this.this$0.M0().setXAxisMinimum(0.0f);
                this.this$0.M0().setXAxisMaximum((this.this$0.r1().size() + 30) - u45.INSTANCE.j(this.this$0.r1().get(this.this$0.r1().size() - 1).getTimestamp()).getDayOfMonth());
                this.this$0.M0().setForceGranularity(true);
                this.this$0.M0().setVisibleXRange(30.0f, 30.0f);
                this.this$0.M0().setConsumptionData(this.this$0.r1());
                if (!this.this$0.getMSelected()) {
                    ChartAnimator animator = this.this$0.M0().getAnimator();
                    if (animator instanceof CustomChartAnimator) {
                        ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
                    }
                }
                this.this$0.h2();
                DailyCustBarChart dailyCustBarChartM0 = this.this$0.M0();
                final DailyConsumptionMonthFragment dailyConsumptionMonthFragment = this.this$0;
                dailyCustBarChartM0.postDelayed(new Runnable() { // from class: com.heytap.health.daily.ui.fragment.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        DailyConsumptionMonthFragment$onConsumptionDataChange$1.AnonymousClass2.invokeSuspend$lambda$0(dailyConsumptionMonthFragment);
                    }
                }, 150L);
                if (this.this$0.getMSelected()) {
                    this.this$0.M0().animateWaveY();
                } else {
                    ChartAnimator animator2 = this.this$0.M0().getAnimator();
                    if (animator2 instanceof CustomChartAnimator) {
                        ((CustomChartAnimator) animator2).resetChartYAxisToZeroState();
                    }
                }
            }
            this.this$0.c3();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyConsumptionMonthFragment$onConsumptionDataChange$1(DailyConsumptionMonthFragment dailyConsumptionMonthFragment, pen penVar, List<ConsumptionCompareData> list, Continuation<? super DailyConsumptionMonthFragment$onConsumptionDataChange$1> continuation) {
        super(2, continuation);
        this.this$0 = dailyConsumptionMonthFragment;
        this.$timeStampedData = penVar;
        this.$tempList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DailyConsumptionMonthFragment$onConsumptionDataChange$1(this.this$0, this.$timeStampedData, this.$tempList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.K2(this.$timeStampedData.c());
            this.this$0.b3(this.$tempList);
            this.this$0.L2(this.$tempList);
            this.this$0.L0().clear();
            this.this$0.L0().addAll(this.this$0.r1());
            DailyConsumptionMonthFragment dailyConsumptionMonthFragment = this.this$0;
            dailyConsumptionMonthFragment.J2(u45.INSTANCE.x(((ConsumptionCompareData) CollectionsKt.first((List) dailyConsumptionMonthFragment.L0())).getTimestamp()));
            if (this.this$0.getActivity() instanceof ConsumptionHistoryActivity) {
                FragmentActivity activity = this.this$0.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.daily.ui.ConsumptionHistoryActivity");
                Map<Long, ConsumptionCompareData> mapRa = ((ConsumptionHistoryActivity) activity).ra();
                for (ConsumptionCompareData consumptionCompareData : this.this$0.L0()) {
                    mapRa.put(Boxing.boxLong(u45.INSTANCE.x(consumptionCompareData.getTimestamp())), consumptionCompareData);
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DailyConsumptionMonthFragment$onConsumptionDataChange$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
