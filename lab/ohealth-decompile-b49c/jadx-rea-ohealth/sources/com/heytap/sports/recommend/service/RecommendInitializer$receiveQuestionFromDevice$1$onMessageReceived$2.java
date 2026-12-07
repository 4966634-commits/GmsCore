package com.heytap.sports.recommend.service;

import com.heytap.sports.recommend.ui.UploadSelectedData;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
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
@DebugMetadata(c = "com.heytap.sports.recommend.service.RecommendInitializer$receiveQuestionFromDevice$1$onMessageReceived$2", f = "RecommendInitializer.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RecommendInitializer$receiveQuestionFromDevice$1$onMessageReceived$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MessageEvent $event;
    final /* synthetic */ String $mac;
    final /* synthetic */ UploadSelectedData $uploadSelectedData;
    int label;
    final /* synthetic */ RecommendInitializer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendInitializer$receiveQuestionFromDevice$1$onMessageReceived$2(RecommendInitializer recommendInitializer, UploadSelectedData uploadSelectedData, String str, MessageEvent messageEvent, Continuation<? super RecommendInitializer$receiveQuestionFromDevice$1$onMessageReceived$2> continuation) {
        super(2, continuation);
        this.this$0 = recommendInitializer;
        this.$uploadSelectedData = uploadSelectedData;
        this.$mac = str;
        this.$event = messageEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendInitializer$receiveQuestionFromDevice$1$onMessageReceived$2(this.this$0, this.$uploadSelectedData, this.$mac, this.$event, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecommendInitializer recommendInitializer = this.this$0;
            UploadSelectedData uploadSelectedData = this.$uploadSelectedData;
            this.label = 1;
            obj = recommendInitializer.uploadQuestion2Cloud(uploadSelectedData, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.deviceCallReturn(this.$mac, this.$event);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendInitializer$receiveQuestionFromDevice$1$onMessageReceived$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
