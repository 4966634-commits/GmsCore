package com.heytap.health.watch.watchface.business.view;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.fw8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.view.ColorPickerView$onEyedropperClick$1", f = "ColorPickerView.kt", i = {0}, l = {439}, m = "invokeSuspend", n = {"appCtx"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class ColorPickerView$onEyedropperClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    Object L$0;
    int label;
    final /* synthetic */ ColorPickerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPickerView$onEyedropperClick$1(ColorPickerView colorPickerView, Bitmap bitmap, Continuation<? super ColorPickerView$onEyedropperClick$1> continuation) {
        super(2, continuation);
        this.this$0 = colorPickerView;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ColorPickerView$onEyedropperClick$1(this.this$0, this.$bitmap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context applicationContext = this.this$0.getContext().getApplicationContext();
            CoroutineContext coroutineContextA = fw8.a.a("ColorPicker");
            ColorPickerView$onEyedropperClick$1$color$1 colorPickerView$onEyedropperClick$1$color$1 = new ColorPickerView$onEyedropperClick$1$color$1(this.$bitmap, this.this$0, applicationContext, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(applicationContext);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineContextA, colorPickerView$onEyedropperClick$1$color$1, this);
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
        this.this$0.K(num.intValue(), 1);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ColorPickerView$onEyedropperClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
