package com.heytap.health.device_app_store.impl.service;

import com.glyphix.mas.Glyphix;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.lo4;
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
@DebugMetadata(c = "com.heytap.health.device_app_store.impl.service.GlyphixService$onDestroy$destroyJob$1", f = "GlyphixService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class GlyphixService$onDestroy$destroyJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ GlyphixService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlyphixService$onDestroy$destroyJob$1(GlyphixService glyphixService, Continuation<? super GlyphixService$onDestroy$destroyJob$1> continuation) {
        super(2, continuation);
        this.this$0 = glyphixService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GlyphixService$onDestroy$destroyJob$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws SecurityException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.r(this.this$0.SID, this.this$0.CID, this.this$0);
        d26Var.nodeApi.e(this.this$0);
        Glyphix.setWriteCallback(null);
        Glyphix.uninit();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GlyphixService$onDestroy$destroyJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
