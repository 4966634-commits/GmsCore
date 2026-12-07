package com.heytap.health.settings.me.minev2;

import com.heytap.health.settings.me.minev2.WatchFaceRequestHelper;
import com.oplus.aiunit.vision.ayo;
import com.oplus.aiunit.vision.gp4;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.me.minev2.WatchFaceRequestHelper$request$1", f = "WatchFaceRequestHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class WatchFaceRequestHelper$request$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $reason;
    int label;
    final /* synthetic */ WatchFaceRequestHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchFaceRequestHelper$request$1(WatchFaceRequestHelper watchFaceRequestHelper, String str, Continuation<? super WatchFaceRequestHelper$request$1> continuation) {
        super(2, continuation);
        this.this$0 = watchFaceRequestHelper;
        this.$reason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchFaceRequestHelper$request$1(this.this$0, this.$reason, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        gp4.d(this.this$0.TAG, "request wfRequestFlag:" + this.this$0.wfRequestFlag + " reason:" + this.$reason);
        WatchFaceRequestHelper.a aVar = this.this$0.wfRequestFlag;
        WatchFaceRequestHelper.a.C0374a c0374a = WatchFaceRequestHelper.a.C0374a.a;
        ayo.e(Intrinsics.areEqual(aVar, c0374a) ^ true);
        this.this$0.wfRequestFlag = c0374a;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchFaceRequestHelper$request$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
