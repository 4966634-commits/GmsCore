package com.heytap.health.sunshine.ui.compose;

import androidx.compose.runtime.MutableState;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.sunshine.bean.VitaminIntakeRecord;
import com.oplus.aiunit.vision.VitaminAnalyzeData;
import com.oplus.aiunit.vision.mmo;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.ui.compose.VitaminDetailKt$VitaminDetail$1$1", f = "VitaminDetail.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VitaminDetailKt$VitaminDetail$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<VitaminIntakeRecord> $allVitaminRecords;
    final /* synthetic */ MutableState<VitaminAnalyzeData> $analyzeData;
    final /* synthetic */ int $currentDate;
    final /* synthetic */ List<SunshineStat> $sunshineStats;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VitaminDetailKt$VitaminDetail$1$1(MutableState<VitaminAnalyzeData> mutableState, List<VitaminIntakeRecord> list, List<SunshineStat> list2, int i, Continuation<? super VitaminDetailKt$VitaminDetail$1$1> continuation) {
        super(2, continuation);
        this.$analyzeData = mutableState;
        this.$allVitaminRecords = list;
        this.$sunshineStats = list2;
        this.$currentDate = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VitaminDetailKt$VitaminDetail$1$1(this.$analyzeData, this.$allVitaminRecords, this.$sunshineStats, this.$currentDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$analyzeData.setValue(new mmo().a(this.$allVitaminRecords, this.$sunshineStats, this.$currentDate));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VitaminDetailKt$VitaminDetail$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
