package com.heytap.sporthealth.blib.basic;

import com.heytap.accessory.constant.Constants;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sporthealth.blib.basic.BasicStateViewModel", f = "BasicStateViewModel.kt", i = {0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE}, m = "doWithLoadingDialogSuspend", n = {"onError", Constants.EXTRA_INTENT_ACTION}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class BasicStateViewModel$doWithLoadingDialogSuspend$1<D> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BasicStateViewModel<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicStateViewModel$doWithLoadingDialogSuspend$1(BasicStateViewModel<T> basicStateViewModel, Continuation<? super BasicStateViewModel$doWithLoadingDialogSuspend$1> continuation) {
        super(continuation);
        this.this$0 = basicStateViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.B(null, null, this);
    }
}
