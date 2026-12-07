package com.heytap.health.watch.records.ui;

import com.heytap.health.watch.records.bean.BtnStatus;
import com.oplus.aiunit.vision.RecordFileInfoWrap;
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
@DebugMetadata(c = "com.heytap.health.watch.records.ui.WatchFileListFragment$updateItemProcessStatus$1", f = "WatchFileListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class WatchFileListFragment$updateItemProcessStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $btnStr;
    final /* synthetic */ int $position;
    final /* synthetic */ int $process;
    final /* synthetic */ String $taskId;
    final /* synthetic */ RecordFileInfoWrap $wrap;
    int label;
    final /* synthetic */ WatchFileListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchFileListFragment$updateItemProcessStatus$1(WatchFileListFragment watchFileListFragment, int i, RecordFileInfoWrap recordFileInfoWrap, int i2, String str, String str2, Continuation<? super WatchFileListFragment$updateItemProcessStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = watchFileListFragment;
        this.$position = i;
        this.$wrap = recordFileInfoWrap;
        this.$process = i2;
        this.$btnStr = str;
        this.$taskId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchFileListFragment$updateItemProcessStatus$1(this.this$0, this.$position, this.$wrap, this.$process, this.$btnStr, this.$taskId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.n3(this.$position, this.$wrap, BtnStatus.PROCESS, this.$process, this.$btnStr, "", this.$taskId);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchFileListFragment$updateItemProcessStatus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
