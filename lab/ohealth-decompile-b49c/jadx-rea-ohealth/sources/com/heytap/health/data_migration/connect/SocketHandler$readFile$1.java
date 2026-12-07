package com.heytap.health.data_migration.connect;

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
@DebugMetadata(c = "com.heytap.health.data_migration.connect.SocketHandler$readFile$1", f = "SocketHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SocketHandler$readFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $fileLength;
    final /* synthetic */ long $innerTotalRead;
    int label;
    final /* synthetic */ SocketHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketHandler$readFile$1(SocketHandler socketHandler, long j, long j2, Continuation<? super SocketHandler$readFile$1> continuation) {
        super(2, continuation);
        this.this$0 = socketHandler;
        this.$innerTotalRead = j;
        this.$fileLength = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocketHandler$readFile$1(this.this$0, this.$innerTotalRead, this.$fileLength, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.listener.c(this.$innerTotalRead, this.$fileLength);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SocketHandler$readFile$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
