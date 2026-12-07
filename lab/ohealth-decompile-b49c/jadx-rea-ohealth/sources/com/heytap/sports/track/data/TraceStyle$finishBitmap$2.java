package com.heytap.sports.track.data;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.gzg;
import com.oplus.aiunit.vision.xt7;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.track.data.TraceStyle$finishBitmap$2", f = "StyleConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class TraceStyle$finishBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    int label;
    final /* synthetic */ TraceStyle this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TraceStyle$finishBitmap$2(TraceStyle traceStyle, Continuation<? super TraceStyle$finishBitmap$2> continuation) {
        super(2, continuation);
        this.this$0 = traceStyle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TraceStyle$finishBitmap$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Bitmap finishBitmap = this.this$0.getFinishBitmap();
        if (finishBitmap != null) {
            return finishBitmap;
        }
        TraceStyle traceStyle = this.this$0;
        Integer num = gzg.a().get(this.this$0.getEndMarker());
        Intrinsics.checkNotNull(num);
        Drawable drawableD = xt7.d(num.intValue());
        Intrinsics.checkNotNullExpressionValue(drawableD, "findDrawable(...)");
        Bitmap bitmapO = traceStyle.o(drawableD);
        this.this$0.l(bitmapO);
        return bitmapO;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((TraceStyle$finishBitmap$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
