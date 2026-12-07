package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.oplus.aiunit.vision.VideoBean;
import java.nio.ByteBuffer;
import java.util.List;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity$initGetVideoFrames$1$1$onProgress$1", f = "VideoEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoEditActivity$initGetVideoFrames$1$1$onProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ByteBuffer $frame;
    final /* synthetic */ int $height;
    final /* synthetic */ int $index;
    final /* synthetic */ int $rotate;
    final /* synthetic */ int $width;
    int label;
    final /* synthetic */ VideoEditActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditActivity$initGetVideoFrames$1$1$onProgress$1(VideoEditActivity videoEditActivity, int i, int i2, int i3, ByteBuffer byteBuffer, int i4, Continuation<? super VideoEditActivity$initGetVideoFrames$1$1$onProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = videoEditActivity;
        this.$index = i;
        this.$width = i2;
        this.$height = i3;
        this.$frame = byteBuffer;
        this.$rotate = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditActivity$initGetVideoFrames$1$1$onProgress$1(this.this$0, this.$index, this.$width, this.$height, this.$frame, this.$rotate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List list = (List) this.this$0.mVideoList.getValue();
        if (list != null) {
            int i = this.$index;
            int i2 = this.$width;
            int i3 = this.$height;
            ByteBuffer byteBuffer = this.$frame;
            int i4 = this.$rotate;
            VideoEditActivity videoEditActivity = this.this$0;
            VideoBean videoBean = (VideoBean) list.get(i);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
            if (i4 != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(i4);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            }
            videoBean.c(bitmapCreateBitmap);
            videoEditActivity.mVideoList.postValue(list);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoEditActivity$initGetVideoFrames$1$1$onProgress$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
