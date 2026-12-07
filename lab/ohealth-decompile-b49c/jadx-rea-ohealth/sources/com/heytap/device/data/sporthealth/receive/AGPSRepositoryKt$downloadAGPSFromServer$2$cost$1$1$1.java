package com.heytap.device.data.sporthealth.receive;

import com.heytap.device.data.api.AGPSFileResponse;
import java.io.File;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.AGPSRepositoryKt$downloadAGPSFromServer$2$cost$1$1$1", f = "AGPSRepository.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class AGPSRepositoryKt$downloadAGPSFromServer$2$cost$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ AGPSFileResponse.AGPSFileItem $it;
    final /* synthetic */ File $saveDIR;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AGPSRepositoryKt$downloadAGPSFromServer$2$cost$1$1$1(AGPSFileResponse.AGPSFileItem aGPSFileItem, File file, Continuation<? super AGPSRepositoryKt$downloadAGPSFromServer$2$cost$1$1$1> continuation) {
        super(2, continuation);
        this.$it = aGPSFileItem;
        this.$saveDIR = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AGPSRepositoryKt$downloadAGPSFromServer$2$cost$1$1$1(this.$it, this.$saveDIR, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        AGPSFileResponse.AGPSFileItem aGPSFileItem = this.$it;
        String absolutePath = this.$saveDIR.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        this.label = 1;
        Object objC = AGPSRepositoryKt.c(aGPSFileItem, absolutePath, this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((AGPSRepositoryKt$downloadAGPSFromServer$2$cost$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
