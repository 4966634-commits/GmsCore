package com.heytap.health.cardiovascular.ui;

import androidx.compose.runtime.MutableState;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.health.cardiovascular.model.CardiovascularRepository;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity$initData$1", f = "QuicklyCheckupDetailActivity.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class QuicklyCheckupDetailActivity$initData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ QuicklyCheckupDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuicklyCheckupDetailActivity$initData$1(QuicklyCheckupDetailActivity quicklyCheckupDetailActivity, Continuation<? super QuicklyCheckupDetailActivity$initData$1> continuation) {
        super(2, continuation);
        this.this$0 = quicklyCheckupDetailActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuicklyCheckupDetailActivity$initData$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String clientDataId;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CardiovascularRepository cardiovascularRepository = new CardiovascularRepository();
            AssessmentRecord mRecordData = this.this$0.getMRecordData();
            Intrinsics.checkNotNull(mRecordData);
            String ecgId = mRecordData.getEcgId();
            Intrinsics.checkNotNullExpressionValue(ecgId, "getEcgId(...)");
            this.label = 1;
            obj = cardiovascularRepository.d(ecgId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MutableState mutableState = this.this$0.mEcgDataId;
        ECGRecord eCGRecord = (ECGRecord) CollectionsKt.getOrNull((List) obj, 0);
        if (eCGRecord == null || (clientDataId = eCGRecord.getClientDataId()) == null) {
            clientDataId = "";
        }
        mutableState.setValue(clientDataId);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((QuicklyCheckupDetailActivity$initData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
