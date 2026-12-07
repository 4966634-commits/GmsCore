package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.heytap.health.videosdk.PlayManager;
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
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity$initView$1$surfaceCreated$1", f = "VideoEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoEditActivity$initView$1$surfaceCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SurfaceHolder $holder;
    int label;
    final /* synthetic */ VideoEditActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditActivity$initView$1$surfaceCreated$1(VideoEditActivity videoEditActivity, SurfaceHolder surfaceHolder, Continuation<? super VideoEditActivity$initView$1$surfaceCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = videoEditActivity;
        this.$holder = surfaceHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditActivity$initView$1$surfaceCreated$1(this.this$0, this.$holder, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.mPlayManager == null) {
            VideoEditActivity videoEditActivity = this.this$0;
            Surface surface = this.$holder.getSurface();
            Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
            videoEditActivity.Ka(surface);
        } else {
            PlayManager playManager = this.this$0.mPlayManager;
            if (playManager != null) {
                Surface surface2 = this.$holder.getSurface();
                Intrinsics.checkNotNullExpressionValue(surface2, "getSurface(...)");
                playManager.surfaceReCreate(surface2);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoEditActivity$initView$1$surfaceCreated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
