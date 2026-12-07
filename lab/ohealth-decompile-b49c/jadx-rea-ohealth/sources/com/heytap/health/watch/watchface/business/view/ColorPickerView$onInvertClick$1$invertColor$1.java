package com.heytap.health.watch.watchface.business.view;

import android.graphics.Bitmap;
import com.heytap.health.watch.watchface.business.view.ColorPickerView;
import com.oplus.aiunit.vision.cga;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.view.ColorPickerView$onInvertClick$1$invertColor$1", f = "ColorPickerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ColorPickerView$onInvertClick$1$invertColor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ ColorPickerView.InvertSamplingSource $source;
    int label;
    final /* synthetic */ ColorPickerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPickerView$onInvertClick$1$invertColor$1(ColorPickerView colorPickerView, ColorPickerView.InvertSamplingSource invertSamplingSource, Continuation<? super ColorPickerView$onInvertClick$1$invertColor$1> continuation) {
        super(2, continuation);
        this.this$0 = colorPickerView;
        this.$source = invertSamplingSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ColorPickerView$onInvertClick$1$invertColor$1(this.this$0, this.$source, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Bitmap bitmapQ = this.this$0.Q(this.$source);
        if (bitmapQ == null) {
            return null;
        }
        try {
            return Boxing.boxInt(cga.a.f(bitmapQ));
        } finally {
            if (bitmapQ != this.$source.getBitmap() && !bitmapQ.isRecycled()) {
                bitmapQ.recycle();
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((ColorPickerView$onInvertClick$1$invertColor$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
