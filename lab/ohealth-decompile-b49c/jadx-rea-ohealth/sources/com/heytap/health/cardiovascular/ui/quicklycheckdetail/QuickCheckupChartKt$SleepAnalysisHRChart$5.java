package com.heytap.health.cardiovascular.ui.quicklycheckdetail;

import androidx.compose.runtime.MutableState;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.health.health.insight.InsightService;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuickCheckupChartKt$SleepAnalysisHRChart$5", f = "QuickCheckupChart.kt", i = {0, 1}, l = {359, LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE}, m = "invokeSuspend", n = {"serviceInsight", "serviceInsight"}, s = {"L$0", "L$0"})
/* loaded from: classes8.dex */
public final class QuickCheckupChartKt$SleepAnalysisHRChart$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.LongRef $lastDayHrTime;
    final /* synthetic */ Ref.ObjectRef<MutableState<List<Float>>> $lastDayReserveHrList;
    final /* synthetic */ Ref.LongRef $olderDayHrTime;
    final /* synthetic */ Ref.ObjectRef<MutableState<List<Float>>> $olderDayReserveHrList;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickCheckupChartKt$SleepAnalysisHRChart$5(Ref.ObjectRef<MutableState<List<Float>>> objectRef, Ref.LongRef longRef, Ref.ObjectRef<MutableState<List<Float>>> objectRef2, Ref.LongRef longRef2, Continuation<? super QuickCheckupChartKt$SleepAnalysisHRChart$5> continuation) {
        super(2, continuation);
        this.$lastDayReserveHrList = objectRef;
        this.$lastDayHrTime = longRef;
        this.$olderDayReserveHrList = objectRef2;
        this.$olderDayHrTime = longRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuickCheckupChartKt$SleepAnalysisHRChart$5(this.$lastDayReserveHrList, this.$lastDayHrTime, this.$olderDayReserveHrList, this.$olderDayHrTime, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InsightService insightService;
        MutableState<List<Float>> mutableState;
        InsightService insightService2;
        List<Float> listEmptyList;
        MutableState<List<Float>> mutableState2;
        MutableState<List<Float>> mutableState3;
        List<Float> listEmptyList2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object objNavigation = u1.c().a("/insight/InsightService").navigation();
            insightService = objNavigation instanceof InsightService ? (InsightService) objNavigation : null;
            mutableState = this.$lastDayReserveHrList.element;
            if (insightService != null) {
                long j = this.$lastDayHrTime.element;
                this.L$0 = insightService;
                this.L$1 = mutableState;
                this.label = 1;
                Object objJ1 = insightService.J1(j, this);
                if (objJ1 != coroutine_suspended) {
                    insightService2 = insightService;
                    obj = objJ1;
                }
                return coroutine_suspended;
            }
            insightService2 = insightService;
            listEmptyList = CollectionsKt.emptyList();
            mutableState.setValue(listEmptyList);
            mutableState2 = this.$olderDayReserveHrList.element;
            if (insightService2 != null) {
                long j2 = this.$olderDayHrTime.element;
                this.L$0 = SpillingKt.nullOutSpilledVariable(insightService2);
                this.L$1 = mutableState2;
                this.label = 2;
                Object objJ12 = insightService2.J1(j2, this);
                if (objJ12 != coroutine_suspended) {
                    mutableState3 = mutableState2;
                    obj = objJ12;
                    listEmptyList2 = (List) obj;
                    if (listEmptyList2 == null) {
                    }
                    mutableState3.setValue(listEmptyList2);
                    f2b.c("SleepAnalysisHRChart", "launch reserveHrList lastDay=" + this.$lastDayReserveHrList.element.getValue() + "; olderDay=" + this.$olderDayReserveHrList.element.getValue());
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            mutableState3 = mutableState2;
            listEmptyList2 = CollectionsKt.emptyList();
            mutableState3.setValue(listEmptyList2);
            f2b.c("SleepAnalysisHRChart", "launch reserveHrList lastDay=" + this.$lastDayReserveHrList.element.getValue() + "; olderDay=" + this.$olderDayReserveHrList.element.getValue());
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState3 = (MutableState) this.L$1;
            ResultKt.throwOnFailure(obj);
            listEmptyList2 = (List) obj;
            if (listEmptyList2 == null) {
                mutableState2 = mutableState3;
                mutableState3 = mutableState2;
                listEmptyList2 = CollectionsKt.emptyList();
            }
            mutableState3.setValue(listEmptyList2);
            f2b.c("SleepAnalysisHRChart", "launch reserveHrList lastDay=" + this.$lastDayReserveHrList.element.getValue() + "; olderDay=" + this.$olderDayReserveHrList.element.getValue());
            return Unit.INSTANCE;
        }
        mutableState = (MutableState) this.L$1;
        insightService2 = (InsightService) this.L$0;
        ResultKt.throwOnFailure(obj);
        listEmptyList = (List) obj;
        if (listEmptyList == null) {
            insightService = insightService2;
            insightService2 = insightService;
            listEmptyList = CollectionsKt.emptyList();
        }
        mutableState.setValue(listEmptyList);
        mutableState2 = this.$olderDayReserveHrList.element;
        if (insightService2 != null) {
        }
        mutableState3 = mutableState2;
        listEmptyList2 = CollectionsKt.emptyList();
        mutableState3.setValue(listEmptyList2);
        f2b.c("SleepAnalysisHRChart", "launch reserveHrList lastDay=" + this.$lastDayReserveHrList.element.getValue() + "; olderDay=" + this.$olderDayReserveHrList.element.getValue());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((QuickCheckupChartKt$SleepAnalysisHRChart$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
