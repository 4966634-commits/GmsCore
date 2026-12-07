package com.heytap.device.data.sporthealth.receive;

import com.oplus.aiunit.vision.f2b;
import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.AGPSTransferTask$run$1", f = "AGPSMsgProcessor.kt", i = {1, 2}, l = {117, 121, 123}, m = "invokeSuspend", n = {"files", "files"}, s = {"L$0", "L$0"})
/* loaded from: classes8.dex */
public final class AGPSTransferTask$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ AGPSTransferTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AGPSTransferTask$run$1(AGPSTransferTask aGPSTransferTask, Continuation<? super AGPSTransferTask$run$1> continuation) {
        super(2, continuation);
        this.this$0 = aGPSTransferTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AGPSTransferTask$run$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
    
        if (r7 != r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        File[] fileArr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = this.this$0.fileType;
            String str = this.this$0.deviceId;
            this.label = 1;
            obj = AGPSRepositoryKt.d(i2, str, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                f2b.o("AGPSDownload", "Send all AGPS file complete, isSuccess=" + ((Boolean) obj).booleanValue());
                this.this$0.completeHandler.invoke();
                return Unit.INSTANCE;
            }
            fileArr = (File[]) this.L$0;
            ResultKt.throwOnFailure(obj);
            Arrays.sort(fileArr);
            String str2 = "agps-uri-" + this.this$0.fileType;
            this.L$0 = SpillingKt.nullOutSpilledVariable(fileArr);
            this.label = 3;
            obj = AGPSRepositoryKt.i(fileArr, str2, this);
        }
        fileArr = (File[]) obj;
        AGPSRepositoryKt.h(fileArr, this.this$0.pbFileType);
        if (fileArr.length == 0) {
            f2b.o("AGPSDownload", "Download AGPS file fail, file count is 0");
            this.this$0.completeHandler.invoke();
            return Unit.INSTANCE;
        }
        this.L$0 = fileArr;
        this.label = 2;
        if (DelayKt.delay(300L, this) != coroutine_suspended) {
            Arrays.sort(fileArr);
            String str22 = "agps-uri-" + this.this$0.fileType;
            this.L$0 = SpillingKt.nullOutSpilledVariable(fileArr);
            this.label = 3;
            obj = AGPSRepositoryKt.i(fileArr, str22, this);
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AGPSTransferTask$run$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
