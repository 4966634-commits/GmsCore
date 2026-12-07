package com.heytap.health.video.internal.editor;

import com.oplus.aiunit.vision.aio;
import com.oplus.aiunit.vision.mq8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DefaultVideoEditor$awaitExportReadiness$2", f = "DefaultVideoEditor.kt", i = {}, l = {375, 376}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DefaultVideoEditor$awaitExportReadiness$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ DefaultVideoEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultVideoEditor$awaitExportReadiness$2(DefaultVideoEditor defaultVideoEditor, Continuation<? super DefaultVideoEditor$awaitExportReadiness$2> continuation) {
        super(2, continuation);
        this.this$0 = defaultVideoEditor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultVideoEditor$awaitExportReadiness$2(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (r2.z(r5) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            aio aioVar = this.this$0.videoPlayer;
            mq8 mq8Var = aioVar instanceof mq8 ? (mq8) aioVar : null;
            if (mq8Var != null) {
                this.label = 1;
                if (mq8Var.y(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(true);
            }
            ResultKt.throwOnFailure(obj);
        }
        aio aioVar2 = this.this$0.videoPlayer;
        mq8 mq8Var2 = aioVar2 instanceof mq8 ? (mq8) aioVar2 : null;
        if (mq8Var2 != null) {
            this.label = 2;
        }
        return Boxing.boxBoolean(true);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((DefaultVideoEditor$awaitExportReadiness$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
