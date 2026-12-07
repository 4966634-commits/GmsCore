package com.heytap.health.watch.watchface.business.view;

import com.heytap.health.watch.watchface.business.view.ColorPickerView;
import com.oplus.aiunit.vision.fw8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.view.ColorPickerView$onInvertClick$1", f = "ColorPickerView.kt", i = {}, l = {478}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ColorPickerView$onInvertClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ColorPickerView.InvertSamplingSource $source;
    int label;
    final /* synthetic */ ColorPickerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPickerView$onInvertClick$1(ColorPickerView colorPickerView, ColorPickerView.InvertSamplingSource invertSamplingSource, Continuation<? super ColorPickerView$onInvertClick$1> continuation) {
        super(2, continuation);
        this.this$0 = colorPickerView;
        this.$source = invertSamplingSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ColorPickerView$onInvertClick$1(this.this$0, this.$source, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineContext coroutineContextA = fw8.a.a("ColorPicker");
            ColorPickerView$onInvertClick$1$invertColor$1 colorPickerView$onInvertClick$1$invertColor$1 = new ColorPickerView$onInvertClick$1$invertColor$1(this.this$0, this.$source, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineContextA, colorPickerView$onInvertClick$1$invertColor$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return Unit.INSTANCE;
        }
        this.this$0.K(num.intValue(), 3);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ColorPickerView$onInvertClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
