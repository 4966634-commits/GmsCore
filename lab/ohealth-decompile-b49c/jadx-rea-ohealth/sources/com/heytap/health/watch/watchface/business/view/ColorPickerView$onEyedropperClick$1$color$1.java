package com.heytap.health.watch.watchface.business.view;

import android.content.Context;
import android.graphics.Bitmap;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.view.ColorPickerView$onEyedropperClick$1$color$1", f = "ColorPickerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ColorPickerView$onEyedropperClick$1$color$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ Context $appCtx;
    final /* synthetic */ Bitmap $bitmap;
    int label;
    final /* synthetic */ ColorPickerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPickerView$onEyedropperClick$1$color$1(Bitmap bitmap, ColorPickerView colorPickerView, Context context, Continuation<? super ColorPickerView$onEyedropperClick$1$color$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.this$0 = colorPickerView;
        this.$appCtx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ColorPickerView$onEyedropperClick$1$color$1(this.$bitmap, this.this$0, this.$appCtx, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$bitmap.isRecycled()) {
            return null;
        }
        ColorPickerView colorPickerView = this.this$0;
        Context context = this.$appCtx;
        Intrinsics.checkNotNull(context);
        return colorPickerView.h0(context, this.$bitmap);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((ColorPickerView$onEyedropperClick$1$color$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
