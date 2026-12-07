package com.heytap.health.cardiovascular.ui;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.health.cardiovascular.model.CardiovascularRepository;
import com.oplus.aiunit.vision.f2b;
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
@DebugMetadata(c = "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity$initData$1", f = "QuicklyCheckupDetailV2Activity.kt", i = {}, l = {Opcodes.LCMP}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class QuicklyCheckupDetailV2Activity$initData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ QuicklyCheckupDetailV2Activity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuicklyCheckupDetailV2Activity$initData$1(QuicklyCheckupDetailV2Activity quicklyCheckupDetailV2Activity, Continuation<? super QuicklyCheckupDetailV2Activity$initData$1> continuation) {
        super(2, continuation);
        this.this$0 = quicklyCheckupDetailV2Activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuicklyCheckupDetailV2Activity$initData$1(this.this$0, continuation);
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
        ECGRecord eCGRecord = (ECGRecord) CollectionsKt.getOrNull((List) obj, 0);
        if (eCGRecord == null || (clientDataId = eCGRecord.getClientDataId()) == null) {
            clientDataId = "";
        }
        this.this$0.mEcgData.setValue(eCGRecord);
        if (eCGRecord != null && clientDataId.length() > 0) {
            f2b.c("QuicklyCheckupDetailV2Activity", "initData() save ecgId to record = " + clientDataId);
            AssessmentRecord mRecordData2 = this.this$0.getMRecordData();
            if (mRecordData2 != null) {
                mRecordData2.setEcgId(clientDataId);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((QuicklyCheckupDetailV2Activity$initData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
