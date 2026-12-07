package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.jb7;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "frameIndex", "", "<unused var>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.NormalSdrThumbnailExtractor$extractInOrder$6", f = "NormalSdrThumbnailExtractor.kt", i = {0, 0}, l = {121}, m = "invokeSuspend", n = {"bitmap", "frameIndex"}, s = {"L$0", "I$0"})
/* loaded from: classes10.dex */
public final class NormalSdrThumbnailExtractor$extractInOrder$6 extends SuspendLambda implements Function4<Integer, Long, Boolean, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Function3<Integer, Bitmap, Continuation<? super Boolean>, Object> $onFrame;
    final /* synthetic */ jb7 $runHandle;
    /* synthetic */ int I$0;
    Object L$0;
    int label;
    final /* synthetic */ NormalSdrThumbnailExtractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NormalSdrThumbnailExtractor$extractInOrder$6(NormalSdrThumbnailExtractor normalSdrThumbnailExtractor, Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function3, jb7 jb7Var, Continuation<? super NormalSdrThumbnailExtractor$extractInOrder$6> continuation) {
        super(4, continuation);
        this.this$0 = normalSdrThumbnailExtractor;
        this.$onFrame = function3;
        this.$runHandle = jb7Var;
    }

    public final Object invoke(int i, long j, boolean z, Continuation<? super Boolean> continuation) {
        NormalSdrThumbnailExtractor$extractInOrder$6 normalSdrThumbnailExtractor$extractInOrder$6 = new NormalSdrThumbnailExtractor$extractInOrder$6(this.this$0, this.$onFrame, this.$runHandle, continuation);
        normalSdrThumbnailExtractor$extractInOrder$6.I$0 = i;
        return normalSdrThumbnailExtractor$extractInOrder$6.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmapO0 = this.this$0.i.O0();
            Function3<Integer, Bitmap, Continuation<? super Boolean>, Object> function3 = this.$onFrame;
            Integer numBoxInt = Boxing.boxInt(i);
            this.L$0 = SpillingKt.nullOutSpilledVariable(bitmapO0);
            this.I$0 = i;
            this.label = 1;
            obj = function3.invoke(numBoxInt, bitmapO0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            this.$runHandle.c();
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Long l, Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(num.intValue(), l.longValue(), bool.booleanValue(), continuation);
    }
}
