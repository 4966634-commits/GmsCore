package com.heytap.health.hrv.viewmodel;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.oplus.aiunit.vision.AnalyzeData;
import com.oplus.aiunit.vision.StressDetailData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.StressStatAnalyzeVM$analyze$1", f = "StressStatAnalyzeVM.kt", i = {0, 0, 0, 0, 0}, l = {96}, m = "invokeSuspend", n = {"analyzeData", "currentViewData", "workWeekendAvgPair", "currentAvgValue", "noticeCount"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nStressStatAnalyzeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressStatAnalyzeVM.kt\ncom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM$analyze$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,353:1\n774#2:354\n865#2,2:355\n774#2:357\n865#2,2:358\n*S KotlinDebug\n*F\n+ 1 StressStatAnalyzeVM.kt\ncom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM$analyze$1\n*L\n76#1:354\n76#1:355,2\n118#1:357\n118#1:358,2\n*E\n"})
/* loaded from: classes10.dex */
public final class StressStatAnalyzeVM$analyze$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $dateUnit;
    final /* synthetic */ List<PhysicalMentalStat> $dayStatList;
    final /* synthetic */ int $endDate;
    final /* synthetic */ int $startDate;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StressStatAnalyzeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressStatAnalyzeVM$analyze$1(List<PhysicalMentalStat> list, StressStatAnalyzeVM stressStatAnalyzeVM, int i, int i2, int i3, Continuation<? super StressStatAnalyzeVM$analyze$1> continuation) {
        super(2, continuation);
        this.$dayStatList = list;
        this.this$0 = stressStatAnalyzeVM;
        this.$dateUnit = i;
        this.$startDate = i2;
        this.$endDate = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressStatAnalyzeVM$analyze$1(this.$dayStatList, this.this$0, this.$dateUnit, this.$startDate, this.$endDate, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, java.lang.Object, java.util.ArrayList, java.util.Collection] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnalyzeData analyzeData;
        Object objG;
        int i;
        int i2;
        int i3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            analyzeData = new AnalyzeData(0, 0, null, null, 0, 0, 0, 0, 0, 511, null);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            List<PhysicalMentalStat> list = this.$dayStatList;
            int i5 = this.$startDate;
            int i6 = this.$endDate;
            ?? arrayList = new ArrayList();
            for (Object obj2 : list) {
                int date = ((PhysicalMentalStat) obj2).getDate();
                if (i5 <= date && date <= i6) {
                    arrayList.add(obj2);
                }
            }
            objectRef.element = arrayList;
            f2b.c("StressStatAnalyzeVM", "currentViewData: " + ((Object) arrayList));
            int iX = this.this$0.x((List) objectRef.element);
            analyzeData.l(iX);
            int iY = this.this$0.y((List) objectRef.element);
            analyzeData.k(iY);
            Pair pairZ = this.this$0.z((List) objectRef.element);
            analyzeData.r(((Number) pairZ.getFirst()).intValue());
            analyzeData.q(((Number) pairZ.getSecond()).intValue());
            StressStatAnalyzeVM stressStatAnalyzeVM = this.this$0;
            List list2 = (List) objectRef.element;
            this.L$0 = analyzeData;
            this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef);
            this.L$2 = SpillingKt.nullOutSpilledVariable(pairZ);
            this.I$0 = iX;
            this.I$1 = iY;
            this.label = 1;
            objG = stressStatAnalyzeVM.G(list2, this);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = iX;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            AnalyzeData analyzeData2 = (AnalyzeData) this.L$0;
            ResultKt.throwOnFailure(obj);
            analyzeData = analyzeData2;
            objG = obj;
        }
        Pair pair = (Pair) objG;
        analyzeData.o((StressDetailData) pair.getFirst());
        analyzeData.p((StressDetailData) pair.getSecond());
        int i7 = this.$dateUnit;
        int i8 = i7 != 5 ? i7 != 6 ? 365 : 30 : 7;
        LocalDate localDateT = z45.t(h55.a(this.$startDate));
        LocalDate localDateT2 = z45.t(h55.a(this.$endDate));
        if (this.$dateUnit == 6 && localDateT.getDayOfMonth() == 1) {
            LocalDate localDateMinusMonths = localDateT.minusMonths(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
            i2 = h55.i(z45.x(localDateMinusMonths));
            LocalDate localDateMinusDays = localDateT.minusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            i3 = h55.i(z45.x(localDateMinusDays));
        } else {
            long j = i8;
            LocalDate localDateMinusDays2 = localDateT.minusDays(j);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays2, "minusDays(...)");
            i2 = h55.i(z45.x(localDateMinusDays2));
            LocalDate localDateMinusDays3 = localDateT2.minusDays(j);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays3, "minusDays(...)");
            i3 = h55.i(z45.x(localDateMinusDays3));
        }
        List<PhysicalMentalStat> list3 = this.$dayStatList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list3) {
            int date2 = ((PhysicalMentalStat) obj3).getDate();
            if (i2 <= date2 && date2 <= i3) {
                arrayList2.add(obj3);
            }
        }
        f2b.c("StressStatAnalyzeVM", "lastViewData: " + arrayList2);
        int iX2 = this.this$0.x(arrayList2);
        analyzeData.m(this.this$0.y(arrayList2));
        analyzeData.n(iX2);
        analyzeData.j((iX2 == 0 || i == 0) ? Integer.MIN_VALUE : ((i - iX2) * 100) / iX2);
        this.this$0._analyzeDataLD.postValue(analyzeData);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StressStatAnalyzeVM$analyze$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
