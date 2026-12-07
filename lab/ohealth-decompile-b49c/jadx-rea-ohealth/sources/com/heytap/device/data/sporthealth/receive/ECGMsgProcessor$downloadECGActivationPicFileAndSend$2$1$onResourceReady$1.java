package com.heytap.device.data.sporthealth.receive;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hp7;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.ECGMsgProcessor$downloadECGActivationPicFileAndSend$2$1$onResourceReady$1", f = "ECGMsgProcessor.kt", i = {0, 0, 1}, l = {221, 224}, m = "invokeSuspend", n = {"ecgActivationPic", "img", "ecgActivationPic"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes8.dex */
public final class ECGMsgProcessor$downloadECGActivationPicFileAndSend$2$1$onResourceReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CancellableContinuation<Boolean> $block;
    final /* synthetic */ String $extension;
    final /* synthetic */ String $fileName;
    final /* synthetic */ String $filePath;
    final /* synthetic */ File $resource;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ECGMsgProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ECGMsgProcessor$downloadECGActivationPicFileAndSend$2$1$onResourceReady$1(String str, File file, ECGMsgProcessor eCGMsgProcessor, String str2, String str3, CancellableContinuation<? super Boolean> cancellableContinuation, Continuation<? super ECGMsgProcessor$downloadECGActivationPicFileAndSend$2$1$onResourceReady$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$resource = file;
        this.this$0 = eCGMsgProcessor;
        this.$extension = str2;
        this.$fileName = str3;
        this.$block = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECGMsgProcessor$downloadECGActivationPicFileAndSend$2$1$onResourceReady$1(this.$filePath, this.$resource, this.this$0, this.$extension, this.$fileName, this.$block, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00c3, code lost:
    
        if (r8 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00e1, code lost:
    
        if (r8 == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            File file = new File(this.$filePath);
            if (file.exists()) {
                f2b.o("ECGMsgProcessor", "ecg activation pic is already exist ");
                ECGMsgProcessor eCGMsgProcessor = this.this$0;
                String str = this.$fileName;
                this.L$0 = SpillingKt.nullOutSpilledVariable(file);
                this.label = 2;
                obj = eCGMsgProcessor.s(file, str, this);
            } else {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.$resource.getPath());
                Intrinsics.checkNotNullExpressionValue(bitmapDecodeFile, "decodeFile(...)");
                File fileT = hp7.t(bitmapDecodeFile, this.this$0.l(this.$extension), ECGMsgProcessor.INSTANCE.a(), this.$fileName, 100);
                if (fileT == null) {
                    CancellableContinuation<Boolean> cancellableContinuation = this.$block;
                    f2b.o("ECGMsgProcessor", "ecg activation pic save fail SD card not available");
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalArgumentException(""))));
                    bitmapDecodeFile.recycle();
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
                    return Unit.INSTANCE;
                }
                bitmapDecodeFile.recycle();
                f2b.o("ECGMsgProcessor", "download ecg activation pic success " + fileT.getAbsolutePath());
                ECGMsgProcessor eCGMsgProcessor2 = this.this$0;
                String str2 = this.$fileName;
                this.L$0 = SpillingKt.nullOutSpilledVariable(fileT);
                this.L$1 = SpillingKt.nullOutSpilledVariable(bitmapDecodeFile);
                this.label = 1;
                obj = eCGMsgProcessor2.s(fileT, str2, this);
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            ((Boolean) obj).getClass();
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((Boolean) obj).getClass();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ECGMsgProcessor$downloadECGActivationPicFileAndSend$2$1$onResourceReady$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
