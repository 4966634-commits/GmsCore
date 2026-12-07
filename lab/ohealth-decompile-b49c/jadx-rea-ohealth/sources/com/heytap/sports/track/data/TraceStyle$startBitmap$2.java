package com.heytap.sports.track.data;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.heytap.sports.R$drawable;
import com.heytap.sports.track.e;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.gzg;
import com.oplus.aiunit.vision.hsl;
import com.oplus.aiunit.vision.ln1;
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

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.track.data.TraceStyle$startBitmap$2", f = "StyleConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class TraceStyle$startBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    int label;
    final /* synthetic */ TraceStyle this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TraceStyle$startBitmap$2(TraceStyle traceStyle, Continuation<? super TraceStyle$startBitmap$2> continuation) {
        super(2, continuation);
        this.this$0 = traceStyle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TraceStyle$startBitmap$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Bitmap startBitmap = this.this$0.getStartBitmap();
        if (startBitmap != null) {
            return startBitmap;
        }
        if (this.this$0.getId() == 0) {
            return bfk.m(e.a().getSportMode()) ? ln1.h(R$drawable.ic_line_start_walk, hsl.a) : bfk.i(e.a().getSportMode()) ? ln1.h(R$drawable.ic_line_start_ride, hsl.a) : bfk.j(e.a().getSportMode()) ? ln1.h(R$drawable.ic_line_start_run, hsl.a) : ln1.h(R$drawable.ic_line_start_run, hsl.a);
        }
        TraceStyle traceStyle = this.this$0;
        Integer num = gzg.a().get(this.this$0.getStartMarker());
        Intrinsics.checkNotNull(num);
        Drawable drawableD = xt7.d(num.intValue());
        Intrinsics.checkNotNullExpressionValue(drawableD, "findDrawable(...)");
        Bitmap bitmapO = traceStyle.o(drawableD);
        this.this$0.m(bitmapO);
        return bitmapO;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((TraceStyle$startBitmap$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
