package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.heytap.health.videosdk.utils.FFMpegUtils;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.ControlBarView;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.qio;
import com.oplus.aiunit.vision.u51;
import com.support.dialog.R$id;
import java.io.File;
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
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1", f = "VideoEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ u51 $dataManager;
    int label;
    final /* synthetic */ VideoEditActivity this$0;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0004¨\u0006\u000e"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1$a", "Lcom/heytap/health/videosdk/utils/FFMpegUtils$VideoCuttingInterface;", "", "onDone", "()V", "", "resultCode", "onFail", "(I)V", "", "progress", "onProgress", "(D)V", "onStart", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements FFMpegUtils.VideoCuttingInterface {
        public final /* synthetic */ VideoEditActivity a;

        public a(VideoEditActivity videoEditActivity) {
            this.a = videoEditActivity;
        }

        public static final void e(VideoEditActivity videoEditActivity) {
            f2b.o("VideoEditActivity", "onDone");
            AlertDialog alertDialog = videoEditActivity.mCompileDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            videoEditActivity.setResult(-1);
            videoEditActivity.finish();
        }

        public static final void f(int i, VideoEditActivity videoEditActivity) {
            f2b.o("VideoEditActivity", "onFail: " + i);
            AlertDialog alertDialog = videoEditActivity.mCompileDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            iin.e(videoEditActivity.getString(R$string.watch_face_video_save_fail));
        }

        public static final void g(double d, VideoEditActivity videoEditActivity) {
            COUIHorizontalProgressBar cOUIHorizontalProgressBar;
            f2b.o("VideoEditActivity", "onProgress: " + d);
            AlertDialog alertDialog = videoEditActivity.mCompileDialog;
            if (alertDialog == null || (cOUIHorizontalProgressBar = (COUIHorizontalProgressBar) alertDialog.findViewById(R$id.progress)) == null) {
                return;
            }
            cOUIHorizontalProgressBar.setProgress((int) d);
        }

        public static final void h(VideoEditActivity videoEditActivity) {
            f2b.o("VideoEditActivity", "onStart");
            if (videoEditActivity.mCompileDialog == null) {
                videoEditActivity.Fa();
            }
            AlertDialog alertDialog = videoEditActivity.mCompileDialog;
            if (alertDialog != null) {
                alertDialog.show();
            }
        }

        @Override // com.heytap.health.videosdk.utils.FFMpegUtils.VideoCuttingInterface
        public void onDone() {
            final VideoEditActivity videoEditActivity = this.a;
            videoEditActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.efo
                @Override // java.lang.Runnable
                public final void run() {
                    VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1.a.e(videoEditActivity);
                }
            });
        }

        @Override // com.heytap.health.videosdk.utils.FFMpegUtils.VideoCuttingInterface
        public void onFail(final int resultCode) {
            final VideoEditActivity videoEditActivity = this.a;
            videoEditActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ffo
                @Override // java.lang.Runnable
                public final void run() {
                    VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1.a.f(resultCode, videoEditActivity);
                }
            });
        }

        @Override // com.heytap.health.videosdk.utils.FFMpegUtils.VideoCuttingInterface
        public void onProgress(final double progress) {
            final VideoEditActivity videoEditActivity = this.a;
            videoEditActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.cfo
                @Override // java.lang.Runnable
                public final void run() {
                    VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1.a.g(progress, videoEditActivity);
                }
            });
        }

        @Override // com.heytap.health.videosdk.utils.FFMpegUtils.VideoCuttingInterface
        public void onStart() {
            final VideoEditActivity videoEditActivity = this.a;
            videoEditActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dfo
                @Override // java.lang.Runnable
                public final void run() {
                    VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1.a.h(videoEditActivity);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1(u51 u51Var, VideoEditActivity videoEditActivity, Continuation<? super VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1> continuation) {
        super(2, continuation);
        this.$dataManager = u51Var;
        this.this$0 = videoEditActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1(this.$dataManager, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        File file = new File(qio.a.b(this.$dataManager));
        f2b.o("VideoEditActivity", "cutting file: " + file.getAbsolutePath());
        ControlBarView controlBarView = this.this$0.mControllerView;
        if (controlBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControllerView");
            controlBarView = null;
        }
        String str = this.this$0.mPath;
        Intrinsics.checkNotNull(str);
        controlBarView.t(str, file, this.this$0.Ea(), new a(this.this$0));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoEditActivity$mCancelDoneClickListener$1$onDoneClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
