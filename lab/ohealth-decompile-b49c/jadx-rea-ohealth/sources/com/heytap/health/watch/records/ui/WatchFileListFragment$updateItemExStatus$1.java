package com.heytap.health.watch.records.ui;

import com.heytap.health.watch.records.R$string;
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
@DebugMetadata(c = "com.heytap.health.watch.records.ui.WatchFileListFragment$updateItemExStatus$1", f = "WatchFileListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class WatchFileListFragment$updateItemExStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $exceptionStr;
    final /* synthetic */ int $position;
    final /* synthetic */ RecordFileInfoWrap $wrap;
    int label;
    final /* synthetic */ WatchFileListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchFileListFragment$updateItemExStatus$1(WatchFileListFragment watchFileListFragment, int i, RecordFileInfoWrap recordFileInfoWrap, String str, Continuation<? super WatchFileListFragment$updateItemExStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = watchFileListFragment;
        this.$position = i;
        this.$wrap = recordFileInfoWrap;
        this.$exceptionStr = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchFileListFragment$updateItemExStatus$1(this.this$0, this.$position, this.$wrap, this.$exceptionStr, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WatchFileListFragment watchFileListFragment = this.this$0;
        watchFileListFragment.n3(this.$position, this.$wrap, BtnStatus.EXCEPTION, 0, watchFileListFragment.getString(R$string.record_manager_task_retry), this.$exceptionStr, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchFileListFragment$updateItemExStatus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
