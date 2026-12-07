package com.heytap.sporthealth.blib.basic;

import androidx.lifecycle.SavedStateHandle;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.sporthealth.blib.helper.NetDataErrorException;
import com.heytap.sporthealth.blib.helper.UIStateException;
import com.oplus.aiunit.vision.r42;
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
@DebugMetadata(c = "com.heytap.sporthealth.blib.basic.BasicStateViewModel$request$1", f = "BasicStateViewModel.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class BasicStateViewModel$request$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $showLoading;
    int label;
    final /* synthetic */ BasicStateViewModel<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicStateViewModel$request$1(boolean z, BasicStateViewModel<T> basicStateViewModel, Continuation<? super BasicStateViewModel$request$1> continuation) {
        super(2, continuation);
        this.$showLoading = z;
        this.this$0 = basicStateViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasicStateViewModel$request$1(this.$showLoading, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$showLoading) {
                    this.this$0.S();
                }
                BasicStateViewModel<T> basicStateViewModel = this.this$0;
                SavedStateHandle stateHandle = basicStateViewModel.getStateHandle();
                this.label = 1;
                obj = basicStateViewModel.I(stateHandle, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            r42.a(e);
            if (e instanceof NetDataErrorException) {
                DevicePageType devicePageType = DevicePageType.SERVER_INTERNAL_ERROR;
                devicePageType.setMsg(((NetDataErrorException) e).getMessage());
                this.this$0.P(devicePageType);
            } else if (e instanceof UIStateException) {
                this.this$0.P(((UIStateException) e).getState());
            } else {
                BasicStateViewModel.Q(this.this$0, null, 1, null);
            }
        }
        if (obj == null) {
            this.this$0.P(DevicePageType.SERVER_INTERNAL_ERROR);
            return Unit.INSTANCE;
        }
        this.this$0.V(obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BasicStateViewModel$request$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
