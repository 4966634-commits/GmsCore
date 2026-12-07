package com.heytap.health.sunshine.viewmodel;

import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.sunshine.constant.VitaminLevel;
import com.oplus.aiunit.vision.AnalyzeData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SunshineStatAnalyzeVM$analyze$1", f = "SunshineStatAnalyzeVM.kt", i = {0, 0, 0, 0}, l = {88}, m = "invokeSuspend", n = {"analyzeData", "currentViewData", "hasSunshineData", "reachGoalCount"}, s = {"L$0", "L$1", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nSunshineStatAnalyzeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineStatAnalyzeVM.kt\ncom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM$analyze$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,280:1\n774#2:281\n865#2,2:282\n774#2:284\n865#2,2:285\n*S KotlinDebug\n*F\n+ 1 SunshineStatAnalyzeVM.kt\ncom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM$analyze$1\n*L\n67#1:281\n67#1:282,2\n117#1:284\n117#1:285,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SunshineStatAnalyzeVM$analyze$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $dateUnit;
    final /* synthetic */ List<SunshineStat> $dayStatList;
    final /* synthetic */ int $endDate;
    final /* synthetic */ int $startDate;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SunshineStatAnalyzeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SunshineStatAnalyzeVM$analyze$1(List<SunshineStat> list, SunshineStatAnalyzeVM sunshineStatAnalyzeVM, int i, int i2, int i3, Continuation<? super SunshineStatAnalyzeVM$analyze$1> continuation) {
        super(2, continuation);
        this.$dayStatList = list;
        this.this$0 = sunshineStatAnalyzeVM;
        this.$startDate = i;
        this.$endDate = i2;
        this.$dateUnit = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SunshineStatAnalyzeVM$analyze$1(this.$dayStatList, this.this$0, this.$startDate, this.$endDate, this.$dateUnit, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01fe  */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, java.util.ArrayList, java.util.Collection] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AnalyzeData analyzeData;
        Ref.ObjectRef objectRef;
        int i;
        int iIntValue;
        Object objC;
        int i2;
        LocalDate localDateT;
        LocalDate localDateT2;
        int i3;
        int i4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            analyzeData = new AnalyzeData(0, null, 0, null, 0, null, 0, 127, null);
            objectRef = new Ref.ObjectRef();
            List<SunshineStat> list = this.$dayStatList;
            int i6 = this.$startDate;
            int i7 = this.$endDate;
            SunshineStatAnalyzeVM sunshineStatAnalyzeVM = this.this$0;
            ?? arrayList = new ArrayList();
            for (Object obj2 : list) {
                SunshineStat sunshineStat = (SunshineStat) obj2;
                int date = sunshineStat.getDate();
                if (i6 <= date && date <= i7 && sunshineStatAnalyzeVM.I(sunshineStat)) {
                    arrayList.add(obj2);
                }
            }
            objectRef.element = arrayList;
            f2b.c("SunshineStatAnalyzeVM", "currentViewData size=" + ((List) arrayList).size());
            int i8 = this.this$0.E((List) objectRef.element) > 0 ? 1 : 0;
            analyzeData.h(i8 != 0 ? this.this$0.z((List) objectRef.element) : Integer.MIN_VALUE);
            int iD = this.this$0.D((List) objectRef.element);
            analyzeData.m(((List) objectRef.element).isEmpty() ? "--" : String.valueOf(iD));
            analyzeData.i(i8 != 0 ? this.this$0.A((List) objectRef.element) : VitaminLevel.NONE);
            if (i8 == 0) {
                i = i8;
                iIntValue = Integer.MIN_VALUE;
                analyzeData.l(iIntValue != Integer.MIN_VALUE ? iIntValue + "-" + (iIntValue + 1) : "--");
                analyzeData.n(i == 0 ? this.this$0.F(iIntValue) : 0);
                analyzeData.j(this.this$0.B((List) objectRef.element));
                int i9 = this.$dateUnit;
                i2 = i9 == 5 ? i9 != 6 ? 365 : 30 : 7;
                localDateT = z45.t(h55.a(this.$startDate));
                localDateT2 = z45.t(h55.a(this.$endDate));
                if (this.$dateUnit == 6 || localDateT.getDayOfMonth() != 1) {
                    long j = i2;
                    LocalDate localDateMinusDays = localDateT.minusDays(j);
                    Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
                    i3 = h55.i(z45.x(localDateMinusDays));
                    LocalDate localDateMinusDays2 = localDateT2.minusDays(j);
                    Intrinsics.checkNotNullExpressionValue(localDateMinusDays2, "minusDays(...)");
                    i4 = h55.i(z45.x(localDateMinusDays2));
                } else {
                    LocalDate localDateMinusMonths = localDateT.minusMonths(1L);
                    Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
                    i3 = h55.i(z45.x(localDateMinusMonths));
                    LocalDate localDateMinusDays3 = localDateT.minusDays(1L);
                    Intrinsics.checkNotNullExpressionValue(localDateMinusDays3, "minusDays(...)");
                    i4 = h55.i(z45.x(localDateMinusDays3));
                }
                List<SunshineStat> list2 = this.$dayStatList;
                SunshineStatAnalyzeVM sunshineStatAnalyzeVM2 = this.this$0;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list2) {
                    SunshineStat sunshineStat2 = (SunshineStat) obj3;
                    int date2 = sunshineStat2.getDate();
                    if (i3 <= date2 && date2 <= i4 && sunshineStatAnalyzeVM2.I(sunshineStat2)) {
                        arrayList2.add(obj3);
                    }
                }
                f2b.c("SunshineStatAnalyzeVM", "lastViewData: " + arrayList2);
                analyzeData.k((((List) objectRef.element).isEmpty() || !arrayList2.isEmpty()) ? this.this$0.E((List) objectRef.element) - this.this$0.E(arrayList2) : Integer.MIN_VALUE);
                this.this$0._analyzeDataLD.postValue(analyzeData);
                return Unit.INSTANCE;
            }
            SunshineStatAnalyzeVM sunshineStatAnalyzeVM3 = this.this$0;
            int i10 = this.$startDate;
            int i11 = this.$endDate;
            this.L$0 = analyzeData;
            this.L$1 = objectRef;
            this.I$0 = i8;
            this.I$1 = iD;
            this.label = 1;
            objC = sunshineStatAnalyzeVM3.C(i10, i11, this);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = i8;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            objectRef = (Ref.ObjectRef) this.L$1;
            analyzeData = (AnalyzeData) this.L$0;
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        iIntValue = ((Number) objC).intValue();
        if (iIntValue != Integer.MIN_VALUE) {
        }
        analyzeData.l(iIntValue != Integer.MIN_VALUE ? iIntValue + "-" + (iIntValue + 1) : "--");
        analyzeData.n(i == 0 ? this.this$0.F(iIntValue) : 0);
        analyzeData.j(this.this$0.B((List) objectRef.element));
        int i92 = this.$dateUnit;
        if (i92 == 5) {
        }
        localDateT = z45.t(h55.a(this.$startDate));
        localDateT2 = z45.t(h55.a(this.$endDate));
        if (this.$dateUnit == 6) {
            long j2 = i2;
            LocalDate localDateMinusDays4 = localDateT.minusDays(j2);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays4, "minusDays(...)");
            i3 = h55.i(z45.x(localDateMinusDays4));
            LocalDate localDateMinusDays22 = localDateT2.minusDays(j2);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays22, "minusDays(...)");
            i4 = h55.i(z45.x(localDateMinusDays22));
        }
        List<SunshineStat> list22 = this.$dayStatList;
        SunshineStatAnalyzeVM sunshineStatAnalyzeVM22 = this.this$0;
        ArrayList arrayList22 = new ArrayList();
        while (r4.hasNext()) {
        }
        f2b.c("SunshineStatAnalyzeVM", "lastViewData: " + arrayList22);
        analyzeData.k((((List) objectRef.element).isEmpty() || !arrayList22.isEmpty()) ? this.this$0.E((List) objectRef.element) - this.this$0.E(arrayList22) : Integer.MIN_VALUE);
        this.this$0._analyzeDataLD.postValue(analyzeData);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SunshineStatAnalyzeVM$analyze$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
