package com.oplus.aisubsystem.core.client;

import com.oplus.aisubsystem.sdk.common.utils.SDKLog;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IInferenceCallback;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.oplus.aisubsystem.core.client.AiClient$onInferenceCallback$2", f = "AiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class AiClient$onInferenceCallback$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FramePackage $framePackage;
    final /* synthetic */ String $requestId;
    int label;
    final /* synthetic */ AiClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiClient$onInferenceCallback$2(AiClient aiClient, String str, FramePackage framePackage, Continuation<? super AiClient$onInferenceCallback$2> continuation) {
        super(2, continuation);
        this.$requestId = str;
        this.$framePackage = framePackage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AiClient$onInferenceCallback$2(null, this.$requestId, this.$framePackage, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String requestId = this.$requestId;
        Intrinsics.checkNotNullExpressionValue(requestId, "$requestId");
        IInferenceCallback iInferenceCallbackB = AiClient.b(null, requestId);
        if (iInferenceCallbackB != null) {
            iInferenceCallbackB.onInferenceCallback(this.$framePackage);
        }
        int intErrorCode = this.$framePackage.getIntErrorCode();
        if (intErrorCode != ErrorCode.kErrorBusy.value()) {
            SDKLog.b("AiClient", "onInferenceCallback: errCode=" + intErrorCode + ", removeFramePackageCache=" + this.$requestId);
            String requestId2 = this.$requestId;
            Intrinsics.checkNotNullExpressionValue(requestId2, "$requestId");
            AiClient.g(null, requestId2);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AiClient$onInferenceCallback$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
